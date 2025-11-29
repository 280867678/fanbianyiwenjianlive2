package com.google.android.exoplayer2.util;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.lb */
/* loaded from: classes6.dex */
public final class C1600lb<T> implements AbstractC1529jb<T> {
    public final String OooO00o;
    public final int OooO0O0;
    public final AbstractC1635mb<T> OooO0OO;

    /* renamed from: com.google.android.exoplayer2.util.lb$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends DataOutputStream {
        public OooO00o(C1600lb lbVar, OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.lb$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends DataInputStream {
        public OooO0O0(C1600lb lbVar, InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    public C1600lb(String str, int i, AbstractC1635mb<T> mbVar) {
        this.OooO00o = str;
        this.OooO0O0 = i;
        this.OooO0OO = mbVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public final T OooO00o(InputStream inputStream) throws IOException {
        if (inputStream == null || this.OooO0OO == null) {
            return null;
        }
        OooO0O0 oooO0O0 = new OooO0O0(this, inputStream);
        String readUTF = oooO0O0.readUTF();
        if (this.OooO00o.equals(readUTF)) {
            return this.OooO0OO.mo944a(oooO0O0.readInt()).OooO00o(oooO0O0);
        }
        throw new IOException("Signature: " + readUTF + " is invalid");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public final void OooO0O0(OutputStream outputStream, T t) throws IOException {
        if (outputStream != null && this.OooO0OO != null) {
            OooO00o oooO00o = new OooO00o(this, outputStream);
            oooO00o.writeUTF(this.OooO00o);
            oooO00o.writeInt(this.OooO0O0);
            this.OooO0OO.mo944a(this.OooO0O0).OooO0O0(oooO00o, t);
            oooO00o.flush();
        }
    }
}
