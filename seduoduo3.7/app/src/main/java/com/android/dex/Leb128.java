package com.android.dex;

import com.android.dex.util.ByteInput;
import com.android.dex.util.ByteOutput;

/* loaded from: classes.dex */
public final class Leb128 {
    /* renamed from: a */
    public static int m35162a(int i) {
        int i2 = i >> 7;
        int i3 = 0;
        while (i2 != 0) {
            i2 >>= 7;
            i3++;
        }
        return i3 + 1;
    }

    /* renamed from: a */
    public static int m35161a(ByteInput byteInput) {
        int i;
        int i2 = 0;
        int i3 = 0;
        do {
            int readByte = byteInput.readByte() & 255;
            i2 |= (readByte & 127) << (i3 * 7);
            i3++;
            i = readByte & 128;
            if (i != 128) {
                break;
            }
        } while (i3 < 5);
        if (i != 128) {
            return i2;
        }
        throw new DexException("invalid LEB128 sequence");
    }

    /* renamed from: b */
    public static void m35159b(ByteOutput byteOutput, int i) {
        while (true) {
            int i2 = i;
            i >>>= 7;
            if (i != 0) {
                byteOutput.writeByte((byte) ((i2 & 127) | 128));
            } else {
                byteOutput.writeByte((byte) (i2 & 127));
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m35160a(ByteOutput byteOutput, int i) {
        int i2 = i >> 7;
        int i3 = (Integer.MIN_VALUE & i) == 0 ? 0 : -1;
        int i4 = i;
        boolean z = true;
        while (z) {
            z = (i2 == i3 && (i2 & 1) == ((i4 >> 6) & 1)) ? false : true;
            byteOutput.writeByte((byte) ((i4 & 127) | (z ? 128 : 0)));
            i2 >>= 7;
            i4 = i2;
        }
    }
}
