Sauce Demo Automation

Tools Used:

Java
selenium WebDriver
Eclipse IDE
Chrome Browser

Test Scenarios

Flow 1 - Valid Login and Checkout

1. Login with standard_user / secret_sauce
2. Add two products to cart
3. Verify products in cart
4. Checkout with user details
5. Complete order
6. Verify success message

Flow 2 - Locked User Login

1. Login with locked_out_user / secret_sauce
2. Verify locked user error message

How to Run

1. Open project in Eclipse
2. Run ValidLoginandCheckout.java
3. Run lockedUserLogin.java

Expected Results

1. Order should complete successfully.
2. Locked user error message should be displayed.
