package com.google.android.exoplayer2.util;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.ga */
/* loaded from: classes6.dex */
public final class C1424ga {
    public String OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.ga$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements AbstractC1529jb<C1424ga> {

        /* renamed from: com.google.android.exoplayer2.util.ga$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3020OooO00o extends DataOutputStream {
            public C3020OooO00o(OooO00o oooO00o, OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.ga$OooO00o$OooO0O0 */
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
        public final /* synthetic */ C1424ga OooO00o(InputStream inputStream) throws IOException {
            if (inputStream == null) {
                return null;
            }
            OooO0O0 oooO0O0 = new OooO0O0(this, inputStream);
            C1424ga gaVar = new C1424ga((byte) 0);
            gaVar.OooO00o = oooO0O0.readUTF();
            return gaVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1529jb
        public final /* synthetic */ void OooO0O0(OutputStream outputStream, C1424ga gaVar) throws IOException {
            C1424ga gaVar2 = gaVar;
            if (outputStream != null && gaVar2 != null) {
                C3020OooO00o oooO00o = new C3020OooO00o(this, outputStream);
                oooO00o.writeUTF(gaVar2.OooO00o);
                oooO00o.flush();
            }
        }
    }

    public /* synthetic */ C1424ga(byte b) {
        this();
    }

    public C1424ga() {
    }

    public C1424ga(String str) {
        this.OooO00o = str;
    }
}
