class Main {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
    }
}// ─────────────────────────────────────────────────────────────
// Login.java  —  The brain of the whole app.
// This class does all the checking and remembering.
// No windows here — just logic.
// ─────────────────────────────────────────────────────────────

 class Login {

    // These variables store the registered user's details.
    // "private" means only this class can read or change them — 
    // which is exactly what we want.
    private String username;
    private String password;
    private String cellPhone;
    private String firstName;
    private String lastName;


    // ── METHOD 1 ─────────────────────────────────────────────────
    // checkUserName()
    // Rule 1: must contain an underscore  _
    // Rule 2: must be 5 characters or fewer
    // Returns true if BOTH rules pass, false if either fails.
    public boolean checkUserName(String username) {
        boolean hasUnderscore = username.contains("_");
        boolean shortEnough   = username.length() <= 5;
        return hasUnderscore && shortEnough;
    }


    // ── METHOD 2 ─────────────────────────────────────────────────
    // checkPasswordComplexity()
    // A password passes only if ALL of these are true:
    //   • at least 8 characters long
    //   • contains at least one CAPITAL letter
    //   • contains at least one digit (0-9)
    //   • contains at least one special character (like @ ! # $)
    // We loop through every character to check.
    public boolean checkPasswordComplexity(String password) {

        // Fail immediately if it's too short
        if (password.length() < 8) return false;

        boolean hasUpper   = false;
        boolean hasDigit   = false;
        boolean hasSpecial = false;

        // Go through each character one at a time
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c))        hasUpper   = true;
            if (Character.isDigit(c))            hasDigit   = true;
            if (!Character.isLetterOrDigit(c))   hasSpecial = true;
        }

        // Only passes if ALL three flags are true
        return hasUpper && hasDigit && hasSpecial;
    }


    // ── METHOD 3 ─────────────────────────────────────────────────
    // checkCellPhoneNumber()
    // Must start with +27 (SA international code)
    // followed by exactly 9 more digits.
    // Total example: +27838968976
    //
    // We use REGEX here — regex is a pattern that describes
    // what a valid string should look like.
    //   \\+27   = must start with +27 (the \\ escapes the + sign)
    //   [0-9]   = any digit 0 through 9
    //   {9}     = exactly 9 of those digits
    //
    // Regex pattern adapted from:
    // https://stackoverflow.com/questions/18900606/regex-for-south-african-phone-numbers
    public boolean checkCellPhoneNumber(String cellPhone) {
        return cellPhone.matches("\\+27[0-9]{9}");
    }


    // ── METHOD 4 ─────────────────────────────────────────────────
    // registerUser()
    // Runs all three checks. If anything fails, it returns the
    // exact error message required by the assignment.
    // If everything is fine, it SAVES the details and returns
    // a success message.
    public String registerUser(String firstName, String lastName,
                                  String username, String password,
                                  String cellPhone) {

        // Check 1 — username
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that your "
                 + "username contains an underscore and is no more than five characters in length.";
        }

        // Check 2 — password
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password "
                 + "contains at least eight characters, a capital letter, a number, and a special character.";
        }

        // Check 3 — cell number
        if (!checkCellPhoneNumber(cellPhone)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        // All checks passed — save everything
        this.firstName = firstName;
        this.lastName  = lastName;
        this.username  = username;
        this.password  = password;
        this.cellPhone = cellPhone;

        return "Account created! Welcome, " + firstName + ".";
    }


    // ── METHOD 5 ─────────────────────────────────────────────────
    // loginUser()
    // Simple: does the entered username match what was saved?
    // And does the entered password match too?
    // Returns true only if BOTH match.
    public boolean loginUser(String username, String password) {
        if (this.username == null) return false; // nobody registered yet
        return this.username.equals(username) && this.password.equals(password);
    }


    // ── METHOD 6 ─────────────────────────────────────────────────
    // returnLoginStatus()
    // Calls loginUser() to check, then returns the correct message.
    // This is what the assignment's exact wording requires.
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + ", " + lastName
                 + " it is great to see you again.";
        }
        return "Username or password incorrect, please try again.";
    }


    // ── GETTERS ──────────────────────────────────────────────────
    // These let the WelcomeFrame read the saved first and last name.
    // Because the variables are private, we need these helper methods.
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }

}

