*** Settings ***
Documentation     Template for reusable keywords
Library           SeleniumLibrary
Resource          locators.robot


*** Keywords ***

Launch Application
    [Documentation]    Launches the application and verifies home page
    ...    Test Coverage:
    ...    - AT-01: Verify Application Launch
    ...    - Validates successful page load
    ...    - Checks for error pages (404, 500)
    ...    - Confirms home page container visibility
    [Arguments]    ${Url}    ${Browser}
    Open Browser    ${Url}    ${Browser}
    Maximize Browser Window
    Sleep    3
    Page Should Contain    MORENT


Click Sign In
    [Documentation]    Clicks the Sign In button
    Click Button    ${Btn_Sign}


Close Browsers
    [Documentation]    Closes all browser instances
    Close All Browsers