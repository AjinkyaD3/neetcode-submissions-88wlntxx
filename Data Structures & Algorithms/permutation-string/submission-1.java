// class Solution {
//     public boolean checkInclusion(String s1, String s2) {
//         int[] counts=new int[26];
//         int l =0;
//         int[] arr1 = new int[26];
//         for(char c : s1.toCharArray()){
//             arr1[c - 'a'] ++;
//         }

//         for(int r =0;r<s2.length();r++){
//             counts[s2.charAt(r) - 'a']++;

//             if(r - l + 1 > s1.length()){
//                 counts[s2.charAt(l) - 'a']--;
//                 l++;
//             }
//             if(r - l + 1 == s1.length()){
//                 if(check(arr1,counts)) return true;
//             }


//         }
//         return false;
        
//     }
//     public boolean check(int[] arr1, int[] arr2){
//         for(int i = 0; i<26;i++){
//             if(arr1[i]!=arr2[i]) return false;
//         }      
//         return true; 

//     }
// }

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) return false;

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        // Build frequency of s1 and first window of s2
        for (int i = 0; i < n; i++) {
            freq1[s1.charAt(i) - 'a']++;
            freq2[s2.charAt(i) - 'a']++;
        }

        // Check first window
        if (Arrays.equals(freq1, freq2)) return true;

        // Slide the window
        for (int r = n; r < m; r++) {

            // Add new character
            freq2[s2.charAt(r) - 'a']++;

            // Remove outgoing character
            freq2[s2.charAt(r - n) - 'a']--;

            // Compare frequencies
            if (Arrays.equals(freq1, freq2)) {
                return true;
            }
        }

        return false;
    }
}