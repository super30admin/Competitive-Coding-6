// Time Complexity : O(1) average per call
// Space Complexity : O(N), where N is the number of unique messages stored in the HashMap
// Did this code successfully run on Leetcode : Yes
// Any problem you faced while coding this : HashMap syntax while putting and checking

// Approach: Use a HashMap with the message as the key and its last printed timestamp as the value.
// Print and update the timestamp if the message is new or at least 10 seconds have passed since
// it was last printed; otherwise, return false.

class Logger {

    Map<String, Integer> map;
    public Logger() {
        this.map = new HashMap<>();
    }

    public boolean shouldPrintMessage(int timestamp, String message) {
        if(!map.containsKey(message)){
            map.put(message, timestamp);
            return true;
        }else{
            int prevTimestamp = map.get(message);
            if(timestamp >= prevTimestamp + 10){
                map.put(message, timestamp);
                return true;
            }
        }
        return false;
    }
}

/**
 * Your Logger object will be instantiated and called as such:
 * Logger obj = new Logger();
 * boolean param_1 = obj.shouldPrintMessage(timestamp,message);
 */
