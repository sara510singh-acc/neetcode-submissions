class Solution {
    public boolean isPalindrome(String s) {
        if (s==null){
            return false;
        }

        int left=0;
        int right=s.length()-1;

        while(left<right) {
            while(left < right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }

            if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}

/*1. if s == null return false
2. take left and right pointer
3. Skip non-alphanumeric from the left and from the right 
4. Then compare them after converting into lower case*/