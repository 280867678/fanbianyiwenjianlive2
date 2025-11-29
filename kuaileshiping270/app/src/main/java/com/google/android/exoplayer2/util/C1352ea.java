package com.google.android.exoplayer2.util;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.util.ea */
/* loaded from: classes6.dex */
public final class C1352ea {
    public String OooO00o;
    public byte[] OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.ea$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements AbstractC1635mb<C1352ea> {
        @Override // com.google.android.exoplayer2.util.AbstractC1635mb
        /* renamed from: a */
        public final AbstractC1529jb<C1352ea> mo944a(int i) {
            return new OooO0O0(i);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.ea$OooO0O0 */
    /* loaded from: classes6.dex */
    public static class OooO0O0 implements AbstractC1529jb<C1352ea> {
        public int OooO00o;

        /* renamed from: com.google.android.exoplayer2.util.ea$OooO0O0$OooO00o */
        /* loaded from: classes6.dex */
        public class OooO00o extends DataOutputStream {
            public OooO00o(OooO0O0 oooO0O0, OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.ea$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C3016OooO0O0 extends DataInputStream {
            public C3016OooO0O0(OooO0O0 oooO0O0, InputStream inputStream) {
                super(inputStream);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        public OooO0O0(int i) {
            this.OooO00o = 1;
            this.OooO00o = i;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1529jb
        public final /* synthetic */ C1352ea OooO00o(InputStream inputStream) throws IOException {
            int i;
            if (inputStream == null) {
                return null;
            }
            C3016OooO0O0 oooO0O0 = new C3016OooO0O0(this, inputStream);
            C1352ea eaVar = new C1352ea((byte) 0);
            if (this.OooO00o == 1) {
                i = oooO0O0.readShort();
            } else {
                i = oooO0O0.readInt();
            }
            if (i == 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            eaVar.OooO0O0 = bArr;
            oooO0O0.readFully(bArr);
            oooO0O0.readUnsignedShort();
            return eaVar;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1529jb
        public final /* synthetic */ void OooO0O0(OutputStream outputStream, C1352ea eaVar) throws IOException {
            C1352ea eaVar2 = eaVar;
            if (outputStream != null && eaVar2 != null) {
                OooO00o oooO00o = new OooO00o(this, outputStream);
                int length = eaVar2.OooO0O0.length;
                if (this.OooO00o == 1) {
                    oooO00o.writeShort(length);
                } else {
                    oooO00o.writeInt(length);
                }
                oooO00o.write(eaVar2.OooO0O0);
                oooO00o.writeShort(0);
                oooO00o.flush();
            }
        }
    }

    public /* synthetic */ C1352ea(byte b) {
        this();
    }

    public static String OooO00o(String str) {
        return ".yflurrydatasenderblock.".concat(String.valueOf(str));
    }

    public static C1785qg<C1352ea> OooO0O0(String str) {
        return new C1785qg<>(C1742p9.OooO00o().getFileStreamPath(OooO00o(str)), ".yflurrydatasenderblock.", 2, new OooO00o());
    }

    public C1352ea() {
        this.OooO00o = null;
        this.OooO0O0 = null;
    }

    public C1352ea(byte[] bArr) {
        this.OooO00o = null;
        this.OooO0O0 = null;
        this.OooO00o = UUID.randomUUID().toString();
        this.OooO0O0 = bArr;
    }
}
