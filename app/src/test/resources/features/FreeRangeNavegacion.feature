Feature: Navigation bar
    To see the subpages
    Without loggin in
    I can click the Navigation links

Scenario: I can access the subpages through the Navigation bar
    Given I navigate to www.freerangetesters.com
    When I try to access the free sections through the Navigation bar
    Then I am redirected to the right page 

    
