package com.google.android.exoplayer2.util;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;

/* loaded from: classes3.dex */
public abstract class oO0O0Oo0 implements Closeable {
    public static final String[] OooOO0 = new String[128];
    public boolean OooO;
    public int OooO0Oo;
    public boolean OooO0oo;
    public int[] OooO0o0 = new int[32];
    public String[] OooO0o = new String[32];
    public int[] OooO0oO = new int[32];

    /* loaded from: classes3.dex */
    public static final class OooO00o {
        public final String[] OooO00o;
        public final Options OooO0O0;

        public OooO00o(String[] strArr, Options options) {
            this.OooO00o = strArr;
            this.OooO0O0 = options;
        }

        public static OooO00o OooO00o(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i = 0; i < strArr.length; i++) {
                    oO0O0Oo0.OooOo0O(buffer, strArr[i]);
                    buffer.readByte();
                    byteStringArr[i] = buffer.readByteString();
                }
                return new OooO00o((String[]) strArr.clone(), Options.m10of(byteStringArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* loaded from: classes3.dex */
    public enum OooO0O0 {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i = 0; i <= 31; i++) {
            OooOO0[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = OooOO0;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public static oO0O0Oo0 OooOOOo(BufferedSource bufferedSource) {
        return new ooOOO0Oo(bufferedSource);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void OooOo0O(okio.BufferedSink r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String[] r0 = com.google.android.exoplayer2.util.oO0O0Oo0.OooOO0
            r1 = 34
            r7.writeByte(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = 0
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.writeUtf8(r8, r4, r3)
        L2e:
            r7.writeUtf8(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.writeUtf8(r8, r4, r2)
        L3b:
            r7.writeByte(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.oO0O0Oo0.OooOo0O(okio.BufferedSink, java.lang.String):void");
    }

    public abstract void OooO0O0() throws IOException;

    public abstract void OooO0OO() throws IOException;

    public abstract void OooO0Oo() throws IOException;

    public abstract void OooO0o0() throws IOException;

    public abstract boolean OooO0oo() throws IOException;

    public abstract boolean OooOO0() throws IOException;

    public abstract double OooOO0o() throws IOException;

    public abstract String OooOOO() throws IOException;

    public abstract int OooOOO0() throws IOException;

    public abstract String OooOOOO() throws IOException;

    public final void OooOOo(int i) {
        int i2 = this.OooO0Oo;
        int[] iArr = this.OooO0o0;
        if (i2 == iArr.length) {
            if (i2 != 256) {
                this.OooO0o0 = Arrays.copyOf(iArr, iArr.length * 2);
                String[] strArr = this.OooO0o;
                this.OooO0o = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                int[] iArr2 = this.OooO0oO;
                this.OooO0oO = Arrays.copyOf(iArr2, iArr2.length * 2);
            } else {
                throw new oO0O0O0o("Nesting too deep at " + getPath());
            }
        }
        int[] iArr3 = this.OooO0o0;
        int i3 = this.OooO0Oo;
        this.OooO0Oo = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract OooO0O0 OooOOo0() throws IOException;

    public abstract int OooOOoo(OooO00o oooO00o) throws IOException;

    public abstract void OooOo0() throws IOException;

    public abstract void OooOo00() throws IOException;

    public final oOo0oooO OooOo0o(String str) throws oOo0oooO {
        throw new oOo0oooO(str + " at path " + getPath());
    }

    public final String getPath() {
        return oOo0o0oO.OooO00o(this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO0oO);
    }
}
