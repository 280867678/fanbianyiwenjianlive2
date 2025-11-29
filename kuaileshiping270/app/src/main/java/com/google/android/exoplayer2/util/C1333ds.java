package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.ds */
/* loaded from: classes5.dex */
public class C1333ds extends OutputStream {
    public OutputStream OooO0Oo;
    public int OooO0oo;
    public int OooO0o0 = 0;
    public int OooO0o = 0;
    public int OooO0oO = 0;

    public C1333ds(OutputStream outputStream, int i) {
        this.OooO0Oo = null;
        this.OooO0oo = 0;
        this.OooO0Oo = outputStream;
        this.OooO0oo = i;
    }

    public void OooO00o() throws IOException {
        if (this.OooO0o > 0) {
            int i = this.OooO0oo;
            if (i > 0 && this.OooO0oO == i) {
                this.OooO0Oo.write("\r\n".getBytes());
                this.OooO0oO = 0;
            }
            char charAt = C1370es.OooO00o.charAt((this.OooO0o0 << 8) >>> 26);
            char charAt2 = C1370es.OooO00o.charAt((this.OooO0o0 << 14) >>> 26);
            char charAt3 = this.OooO0o < 2 ? C1370es.OooO0O0 : C1370es.OooO00o.charAt((this.OooO0o0 << 20) >>> 26);
            char charAt4 = this.OooO0o < 3 ? C1370es.OooO0O0 : C1370es.OooO00o.charAt((this.OooO0o0 << 26) >>> 26);
            this.OooO0Oo.write(charAt);
            this.OooO0Oo.write(charAt2);
            this.OooO0Oo.write(charAt3);
            this.OooO0Oo.write(charAt4);
            this.OooO0oO += 4;
            this.OooO0o = 0;
            this.OooO0o0 = 0;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OooO00o();
        this.OooO0Oo.close();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        int i2 = this.OooO0o;
        this.OooO0o0 = ((i & 255) << (16 - (i2 * 8))) | this.OooO0o0;
        int i3 = i2 + 1;
        this.OooO0o = i3;
        if (i3 == 3) {
            OooO00o();
        }
    }
}
