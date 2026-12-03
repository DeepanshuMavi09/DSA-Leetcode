class Solution {
    public boolean isPalindrome(int x) {
        // Negative numbers are not palindromes.
        // Also if the last digit is 0, the first digit must also be 0 for a palindrome (only 0 itself qualifies).
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int revertedNumber = 0;
        while (x > revertedNumber) {
            revertedNumber = revertedNumber * 10 + x % 10;
            x /= 10;
        }

        // When the length is an odd number, we can get rid of the middle digit by revertedNumber / 10.
        // For example, when input is 121, at the end of the while loop x = 1 and revertedNumber = 12,
        // since the middle digit doesn't matter in palidrome (it will always equal to itself), we can simply get rid of it.
        return x == revertedNumber || x == revertedNumber / 10;
    }
}