package tencent.p740x3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.UUID;

/* renamed from: tencent.x3.z0 */
/* loaded from: classes.dex */
public final class C6672z0 {

    /* renamed from: a */
    public String f24877a;

    /* renamed from: b */
    public byte[] f24878b;

    /* renamed from: tencent.x3.z0$a */
    /* loaded from: classes.dex */
    public static class C6673a implements AbstractC6418g2<C6672z0> {
        @Override // tencent.p740x3.AbstractC6418g2
        /* renamed from: a */
        public final AbstractC6380d2<C6672z0> mo1469a(int i) {
            return new C6674b(i);
        }
    }

    /* renamed from: tencent.x3.z0$b */
    /* loaded from: classes.dex */
    public static class C6674b implements AbstractC6380d2<C6672z0> {

        /* renamed from: a */
        public int f24879a;

        /* renamed from: tencent.x3.z0$b$a */
        /* loaded from: classes.dex */
        public class C6675a extends DataOutputStream {
            public C6675a(C6674b bVar, OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        /* renamed from: tencent.x3.z0$b$b */
        /* loaded from: classes.dex */
        public class C6676b extends DataInputStream {
            public C6676b(C6674b bVar, InputStream inputStream) {
                super(inputStream);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        public C6674b(int i) {
            this.f24879a = 1;
            this.f24879a = i;
        }

        @Override // tencent.p740x3.AbstractC6380d2
        /* renamed from: a */
        public final /* synthetic */ void mo1468a(OutputStream outputStream, C6672z0 z0Var) {
            C6672z0 z0Var2 = z0Var;
            if (outputStream != null && z0Var2 != null) {
                C6675a aVar = new C6675a(this, outputStream);
                int length = z0Var2.f24878b.length;
                if (this.f24879a == 1) {
                    aVar.writeShort(length);
                } else {
                    aVar.writeInt(length);
                }
                aVar.write(z0Var2.f24878b);
                aVar.writeShort(0);
                aVar.flush();
            }
        }

        @Override // tencent.p740x3.AbstractC6380d2
        /* renamed from: b */
        public final /* synthetic */ C6672z0 mo1467b(InputStream inputStream) {
            int i;
            if (inputStream == null) {
                return null;
            }
            C6676b bVar = new C6676b(this, inputStream);
            C6672z0 z0Var = new C6672z0((byte) 0);
            if (this.f24879a == 1) {
                i = bVar.readShort();
            } else {
                i = bVar.readInt();
            }
            if (i == 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            z0Var.f24878b = bArr;
            bVar.readFully(bArr);
            bVar.readUnsignedShort();
            return z0Var;
        }
    }

    public C6672z0() {
        this.f24877a = null;
        this.f24878b = null;
    }

    /* renamed from: a */
    public static String m1471a(String str) {
        return ".yflurrydatasenderblock.".concat(String.valueOf(str));
    }

    /* renamed from: b */
    public static C6413f7<C6672z0> m1470b(String str) {
        return new C6413f7<>(C6431h0.f24264a.getFileStreamPath(m1471a(str)), ".yflurrydatasenderblock.", 2, new C6673a());
    }

    public C6672z0(byte b) {
        this.f24877a = null;
        this.f24878b = null;
    }

    public C6672z0(byte[] bArr) {
        this.f24877a = null;
        this.f24878b = null;
        this.f24877a = UUID.randomUUID().toString();
        this.f24878b = bArr;
    }
}
