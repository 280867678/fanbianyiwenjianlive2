package tencent.p740x3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: tencent.x3.f2 */
/* loaded from: classes.dex */
public final class C6405f2<T> implements AbstractC6380d2<T> {

    /* renamed from: a */
    public final String f24227a;

    /* renamed from: b */
    public final int f24228b;

    /* renamed from: c */
    public final AbstractC6418g2<T> f24229c;

    /* renamed from: tencent.x3.f2$a */
    /* loaded from: classes.dex */
    public class C6406a extends DataOutputStream {
        public C6406a(C6405f2 f2Var, OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    /* renamed from: tencent.x3.f2$b */
    /* loaded from: classes.dex */
    public class C6407b extends DataInputStream {
        public C6407b(C6405f2 f2Var, InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    public C6405f2(String str, int i, AbstractC6418g2<T> g2Var) {
        this.f24227a = str;
        this.f24228b = i;
        this.f24229c = g2Var;
    }

    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: a */
    public final void mo1468a(OutputStream outputStream, T t) {
        if (outputStream != null && this.f24229c != null) {
            C6406a aVar = new C6406a(this, outputStream);
            aVar.writeUTF(this.f24227a);
            aVar.writeInt(this.f24228b);
            this.f24229c.mo1469a(this.f24228b).mo1468a(aVar, t);
            aVar.flush();
        }
    }

    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: b */
    public final T mo1467b(InputStream inputStream) {
        if (inputStream == null || this.f24229c == null) {
            return null;
        }
        C6407b bVar = new C6407b(this, inputStream);
        String readUTF = bVar.readUTF();
        if (this.f24227a.equals(readUTF)) {
            return this.f24229c.mo1469a(bVar.readInt()).mo1467b(bVar);
        }
        throw new IOException("Signature: " + readUTF + " is invalid");
    }
}
