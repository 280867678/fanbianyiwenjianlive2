package tencent.p740x3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: tencent.x3.i */
/* loaded from: classes.dex */
public final class C6441i {

    /* renamed from: a */
    public final boolean f24303a;

    /* renamed from: b */
    public final byte[] f24304b;

    /* renamed from: c */
    public final byte[] f24305c;

    /* renamed from: d */
    public final int f24306d;

    /* renamed from: tencent.x3.i$a */
    /* loaded from: classes.dex */
    public static class C6442a implements AbstractC6380d2<C6441i> {

        /* renamed from: tencent.x3.i$a$a */
        /* loaded from: classes.dex */
        public class C6443a extends DataOutputStream {
            public C6443a(C6442a aVar, OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        /* renamed from: tencent.x3.i$a$b */
        /* loaded from: classes.dex */
        public class C6444b extends DataInputStream {
            public C6444b(C6442a aVar, InputStream inputStream) {
                super(inputStream);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        @Override // tencent.p740x3.AbstractC6380d2
        /* renamed from: a */
        public final /* synthetic */ void mo1468a(OutputStream outputStream, C6441i iVar) {
            C6441i iVar2 = iVar;
            if (outputStream != null && iVar2 != null) {
                C6443a aVar = new C6443a(this, outputStream);
                aVar.writeBoolean(iVar2.f24303a);
                byte[] bArr = iVar2.f24304b;
                if (bArr == null) {
                    aVar.writeInt(0);
                } else {
                    aVar.writeInt(bArr.length);
                    aVar.write(iVar2.f24304b);
                }
                byte[] bArr2 = iVar2.f24305c;
                if (bArr2 == null) {
                    aVar.writeInt(0);
                } else {
                    aVar.writeInt(bArr2.length);
                    aVar.write(iVar2.f24305c);
                }
                aVar.writeInt(iVar2.f24306d);
                aVar.flush();
            }
        }

        @Override // tencent.p740x3.AbstractC6380d2
        /* renamed from: b */
        public final /* synthetic */ C6441i mo1467b(InputStream inputStream) {
            byte[] bArr;
            byte[] bArr2 = null;
            if (inputStream == null) {
                return null;
            }
            C6444b bVar = new C6444b(this, inputStream);
            boolean readBoolean = bVar.readBoolean();
            int readInt = bVar.readInt();
            if (readInt > 0) {
                bArr = new byte[readInt];
                bVar.read(bArr, 0, readInt);
            } else {
                bArr = null;
            }
            int readInt2 = bVar.readInt();
            if (readInt2 > 0) {
                bArr2 = new byte[readInt2];
                bVar.read(bArr2, 0, readInt2);
            }
            return new C6441i(bArr2, bArr, readBoolean, bVar.readInt());
        }
    }

    public C6441i(byte[] bArr, byte[] bArr2, boolean z, int i) {
        this.f24304b = bArr2;
        this.f24305c = bArr;
        this.f24303a = z;
        this.f24306d = i;
    }
}
