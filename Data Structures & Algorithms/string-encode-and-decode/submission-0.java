class Solution {

    public String encode(List<String> strs) {
        String encodedString = "";
        
        int numOfStrings = strs.size();
        for (int i = 0; i < numOfStrings; i++) {
            int lenOfString = strs.get(i).length();
            encodedString += lenOfString + "#" + strs.get(i);
        }

        return encodedString;
    }

    public List<String> decode(String str) {
        List<String> decodedStrings = new ArrayList<>();

        int mainPointer = 0;
        int lenOfInput = str.length();
        while (mainPointer < lenOfInput) {
            int lenPointer = mainPointer;
            while (str.charAt(lenPointer) != '#') {
                lenPointer++;
            }
            int readLength = Integer.parseInt(str.substring(mainPointer, lenPointer));
            mainPointer = lenPointer + 1;
            String currentString = str.substring(mainPointer, mainPointer + readLength);
            decodedStrings.add(currentString);
            mainPointer = mainPointer + readLength;
        }

        return decodedStrings;
    }

}
