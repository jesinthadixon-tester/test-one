*** Settings    ***
Library           SeleniumLibrary
Resource          ../Uploads/locators.robot
Resource          ../Uploads/keywords.robot

*** Variables   ***
${Browser}  Chrome
${Url}  https://morent-car.archisacademy.com/


*** TestCase    ***
Login Test
    Launch Application  ${Browser}  ${Url}
    Click Sign In
Close Browsers
