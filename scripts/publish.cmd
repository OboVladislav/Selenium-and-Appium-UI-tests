@echo off
setlocal
cd /d "%~dp0.."
where git >nul || (echo Install Git for Windows & exit /b 1)
where gh >nul || (echo Install GitHub CLI & exit /b 1)
if exist .git (echo Use a fresh extraction. & exit /b 1)
gh auth status --hostname github.com
if errorlevel 1 (
  gh auth login --hostname github.com --git-protocol https --web --scopes workflow || exit /b 1
)
for /f "delims=" %%A in ('gh api user --jq .login') do set "LOGIN_NAME=%%A"
if not defined LOGIN_NAME exit /b 1
echo Creating public repository %LOGIN_NAME%/selenium-wikipedia-ui-tests
git init -b main || exit /b 1
git config --local credential.https://github.com.helper "!gh auth git-credential" || exit /b 1
git add README.md pom.xml src scripts .github .gitignore reports/web.html || exit /b 1
git -c "user.name=%LOGIN_NAME%" -c "user.email=%LOGIN_NAME%@users.noreply.github.com" commit -m "Add Selenium and Wikipedia Android UI tests" || exit /b 1
gh repo create selenium-wikipedia-ui-tests --public --source=. --remote=origin --push || exit /b 1
echo https://github.com/%LOGIN_NAME%/selenium-wikipedia-ui-tests
start "" "https://github.com/%LOGIN_NAME%/selenium-wikipedia-ui-tests/actions"
