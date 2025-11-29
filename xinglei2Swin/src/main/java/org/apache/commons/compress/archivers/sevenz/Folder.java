package org.apache.commons.compress.archivers.sevenz;

import java.util.LinkedList;

class Folder {
    BindPair[] bindPairs;
    Coder[] coders;
    long crc;
    boolean hasCrc;
    int numUnpackSubStreams;
    long[] packedStreams;
    long totalInputStreams;
    long totalOutputStreams;
    long[] unpackSizes;

    Folder() {
    }

    Iterable<Coder> getOrderedCoders() {
        Iterable linkedList = new LinkedList();
        int i = (int) this.packedStreams[0];
        while (i != -1) {
            linkedList.addLast(this.coders[i]);
            i = findBindPairForOutStream(i);
            i = i != -1 ? (int) this.bindPairs[i].inIndex : -1;
        }
        return linkedList;
    }

    int findBindPairForInStream(int i) {
        int i2 = 0;
        while (true) {
            BindPair[] bindPairArr = this.bindPairs;
            if (i2 >= bindPairArr.length) {
                return -1;
            }
            if (bindPairArr[i2].inIndex == ((long) i)) {
                return i2;
            }
            i2++;
        }
    }

    int findBindPairForOutStream(int i) {
        int i2 = 0;
        while (true) {
            BindPair[] bindPairArr = this.bindPairs;
            if (i2 >= bindPairArr.length) {
                return -1;
            }
            if (bindPairArr[i2].outIndex == ((long) i)) {
                return i2;
            }
            i2++;
        }
    }

    long getUnpackSize() {
        long j = this.totalOutputStreams;
        if (j == 0) {
            return 0;
        }
        for (int i = ((int) j) - 1; i >= 0; i--) {
            if (findBindPairForOutStream(i) < 0) {
                return this.unpackSizes[i];
            }
        }
        return 0;
    }
}
