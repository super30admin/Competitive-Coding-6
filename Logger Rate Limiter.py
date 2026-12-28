#Problem 2

# First time seeing message, No cooldown exists yet, so it sets the next allowed time to timestamp + 10 and returns True.
# Seen before and still on cooldown (timestamp < self.hmap[message]): Fewer than 10 time units have passed since the last printed occurrence, so it returns False without changing the stored threshold.
# Seen before and cooldown expired (timestamp >= self.hmap[message]): The 10-unit window has elapsed, so it updates self.hmap[message] = timestamp + 10 and returns True.

#T: O(1)
#S: O(n), where n is the number of unique messages.

class Logger:

    def __init__(self):
        self.hmap = {}

    def shouldPrintMessage(self, timestamp: int, message: str) -> bool:
        if message not in self.hmap:
            self.hmap[message] = timestamp + 10
            return True

        else:
            if timestamp < self.hmap[message]:
                return False

            else:
                self.hmap[message] = timestamp + 10
                return True


# Your Logger object will be instantiated and called as such:
# obj = Logger()
# param_1 = obj.shouldPrintMessage(timestamp,message)