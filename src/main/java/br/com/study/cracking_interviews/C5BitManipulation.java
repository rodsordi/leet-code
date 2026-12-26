package br.com.study.cracking_interviews;

public class C5BitManipulation {

    public boolean getBit(int num, int i) {
        var target = 1 << i - 1;
        return (num & target) != 0;
    }

    public int setBit(int num, int i) {
        var target = 1 << i - 1;
        return num | target;
    }

    public int clearBit(int num, int i) {
        var target = ~(1 << i - 1);
        return num & target;
    }

    public int updateBit(int num, int i, boolean bit) {
        var mask = (bit ? 1 : 0) << i - 1;
        var target = ~(1 << i - 1);
        return (num & target) | mask;
    }

    /**
     * Insertion: You are given two 32-bit numbers, N and M, and two bit positions, i and j. Write a method to insert M into N such that M starts at bit j and ends at bit i. You can assume that the bits j through i have enough space to fit all of M. That is, if M = 10011, you can assume that there are at least 5 bits between j and i. You would not, for example, have j = 3 and i = 2, because M could not fully fit between bit 3 and bit 2.
     * EXAMPLE
     * Input: N = 10000000000 M = 10011, i = 2, j = 6
     * Output: N = 10001001100
     * problem: 127
     * solution: 288
     */
    public int insertion(int n, int m, int i, int j) {
        int removalMask = 0;
        for (var a = i; a <= j; a++)
            removalMask = ~(removalMask + 1 << 1);
        removalMask = removalMask << i;
        removalMask = ~removalMask;
        n = n & removalMask;
        int mMask = m << i;
        return n | mMask;
    }

    /**
     *  Binary to String: Given a real number between 0 and 1 (e.g., 0.72) that is passed in as a double, print the binary representation. If the number cannot be represented accurately in binary with at most 32 characters, print "ERROR."
     * problem: 128
     * solution: 289
     */
    public String binaryToString(double d) {
        var sb = new StringBuilder();
        sb.append("0.");
        double frac = 0.5d;
        while (d > 0) {
            if (sb.length() > 34)
                return "ERROR";

            if (d >= frac) {
                sb.append(1);
                d -= frac;
            } else {
                sb.append(0);
            }
            frac /= 2;
        }
        return sb.toString();
    }

    /**
     * Flip Bit to Win: You have an integer and you can flip exactly one bit from a 0 to a 1. Write code to find the length of the longest sequence of 1 s you could create.
     * EXAMPLE
     * Input: 1775 (or: 11011101111)
     * Output: 8
     * problem: 128
     * solution:
     */
    public int flipBitToWin(int input) {
        var max1seqCount = 0;
        var prev1seqCount = 0;
        var cur1seqCount = 0;
        while (input != 0) {
            if ((input & 0b1) == 1) {
                cur1seqCount++;
            } else {
                prev1seqCount = (input & 0b10) == 0 ? 0 : cur1seqCount;
                cur1seqCount = 0;
            }
            max1seqCount = Math.max(max1seqCount, prev1seqCount + cur1seqCount + 1);
            input >>= 1;
        }
        return max1seqCount;
    }
}
