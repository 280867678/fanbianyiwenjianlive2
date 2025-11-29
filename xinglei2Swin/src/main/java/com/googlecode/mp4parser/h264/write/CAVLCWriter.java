package com.googlecode.mp4parser.h264.write;

import com.googlecode.mp4parser.h264.Debug;
import java.io.IOException;
import java.io.OutputStream;

public class CAVLCWriter extends BitstreamWriter {
    public CAVLCWriter(OutputStream outputStream) {
        super(outputStream);
    }

    public void writeU(int i, int i2, String str) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = "\t";
        stringBuilder.append(str);
        Debug.print(stringBuilder.toString());
        writeNBit((long) i, i2);
        i2 = new StringBuilder();
        i2.append(str);
        i2.append(i);
        Debug.println(i2.toString());
    }

    public void writeUE(int i) throws IOException {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < 15) {
            int i5 = (1 << i3) + i4;
            if (i < i5) {
                i2 = i3;
                break;
            } else {
                i3++;
                i4 = i5;
            }
        }
        writeNBit(0, i2);
        write1Bit(1);
        writeNBit((long) (i - i4), i2);
    }

    public void writeUE(int i, String str) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = "\t";
        stringBuilder.append(str);
        Debug.print(stringBuilder.toString());
        writeUE(i);
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(i);
        Debug.println(stringBuilder.toString());
    }

    public void writeSE(int i, String str) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = "\t";
        stringBuilder.append(str);
        Debug.print(stringBuilder.toString());
        int i2 = 1;
        int i3 = (i << 1) * (i < 0 ? -1 : 1);
        if (i <= 0) {
            i2 = 0;
        }
        writeUE(i3 + i2);
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(i);
        Debug.println(stringBuilder.toString());
    }

    public void writeBool(boolean z, String str) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = "\t";
        stringBuilder.append(str);
        Debug.print(stringBuilder.toString());
        write1Bit(z);
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(z);
        Debug.println(stringBuilder.toString());
    }

    public void writeU(int i, int i2) throws IOException {
        writeNBit((long) i, i2);
    }

    public void writeNBit(long j, int i, String str) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = "\t";
        stringBuilder.append(str);
        Debug.print(stringBuilder.toString());
        for (int i2 = 0; i2 < i; i2++) {
            write1Bit(((int) (j >> ((i - i2) - 1))) & 1);
        }
        i = new StringBuilder();
        i.append(str);
        i.append(j);
        Debug.println(i.toString());
    }

    public void writeTrailingBits() throws IOException {
        write1Bit(1);
        writeRemainingZero();
        flush();
    }

    public void writeSliceTrailingBits() {
        throw new IllegalStateException("todo");
    }
}
