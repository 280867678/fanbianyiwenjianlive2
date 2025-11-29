package com.google.android.exoplayer2.util;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.w8 */
/* loaded from: classes6.dex */
public final class C1993w8 {
    public final boolean OooO00o;
    public final byte[] OooO0O0;
    public final byte[] OooO0OO;
    public final int OooO0Oo;

    /* renamed from: com.google.android.exoplayer2.util.w8$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements AbstractC1529jb<C1993w8> {

        /* renamed from: com.google.android.exoplayer2.util.w8$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3039OooO00o extends DataOutputStream {
            public C3039OooO00o(OooO00o oooO00o, OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.w8$OooO00o$OooO0O0 */
        /* loaded from: classes6.dex */
        public class OooO0O0 extends DataInputStream {
            public OooO0O0(OooO00o oooO00o, InputStream inputStream) {
                super(inputStream);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1529jb
        public final /* synthetic */ C1993w8 OooO00o(InputStream inputStream) throws IOException {
            byte[] bArr;
            byte[] bArr2 = null;
            if (inputStream == null) {
                return null;
            }
            OooO0O0 oooO0O0 = new OooO0O0(this, inputStream);
            boolean readBoolean = oooO0O0.readBoolean();
            int readInt = oooO0O0.readInt();
            if (readInt > 0) {
                bArr = new byte[readInt];
                oooO0O0.read(bArr, 0, readInt);
            } else {
                bArr = null;
            }
            int readInt2 = oooO0O0.readInt();
            if (readInt2 > 0) {
                bArr2 = new byte[readInt2];
                oooO0O0.read(bArr2, 0, readInt2);
            }
            return new C1993w8(bArr2, bArr, readBoolean, oooO0O0.readInt());
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1529jb
        public final /* synthetic */ void OooO0O0(OutputStream outputStream, C1993w8 w8Var) throws IOException {
            C1993w8 w8Var2 = w8Var;
            if (outputStream != null && w8Var2 != null) {
                C3039OooO00o oooO00o = new C3039OooO00o(this, outputStream);
                oooO00o.writeBoolean(w8Var2.OooO00o);
                byte[] bArr = w8Var2.OooO0O0;
                if (bArr == null) {
                    oooO00o.writeInt(0);
                } else {
                    oooO00o.writeInt(bArr.length);
                    oooO00o.write(w8Var2.OooO0O0);
                }
                byte[] bArr2 = w8Var2.OooO0OO;
                if (bArr2 == null) {
                    oooO00o.writeInt(0);
                } else {
                    oooO00o.writeInt(bArr2.length);
                    oooO00o.write(w8Var2.OooO0OO);
                }
                oooO00o.writeInt(w8Var2.OooO0Oo);
                oooO00o.flush();
            }
        }
    }

    public C1993w8(byte[] bArr, byte[] bArr2, boolean z, int i) {
        this.OooO0O0 = bArr2;
        this.OooO0OO = bArr;
        this.OooO00o = z;
        this.OooO0Oo = i;
    }
}
