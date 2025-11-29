package tencent.p740x3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: tencent.x3.c1 */
/* loaded from: classes.dex */
public final class C6359c1 {

    /* renamed from: a */
    public String f24149a;

    /* renamed from: tencent.x3.c1$a */
    /* loaded from: classes.dex */
    public static class C6360a implements AbstractC6380d2<C6359c1> {

        /* renamed from: tencent.x3.c1$a$a */
        /* loaded from: classes.dex */
        public class C6361a extends DataOutputStream {
            public C6361a(C6360a aVar, OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        /* renamed from: tencent.x3.c1$a$b */
        /* loaded from: classes.dex */
        public class C6362b extends DataInputStream {
            public C6362b(C6360a aVar, InputStream inputStream) {
                super(inputStream);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }
        }

        @Override // tencent.p740x3.AbstractC6380d2
        /* renamed from: a */
        public final /* synthetic */ void mo1468a(OutputStream outputStream, C6359c1 c1Var) {
            C6359c1 c1Var2 = c1Var;
            if (outputStream != null && c1Var2 != null) {
                C6361a aVar = new C6361a(this, outputStream);
                aVar.writeUTF(c1Var2.f24149a);
                aVar.flush();
            }
        }

        @Override // tencent.p740x3.AbstractC6380d2
        /* renamed from: b */
        public final /* synthetic */ C6359c1 mo1467b(InputStream inputStream) {
            if (inputStream == null) {
                return null;
            }
            C6362b bVar = new C6362b(this, inputStream);
            C6359c1 c1Var = new C6359c1((byte) 0);
            c1Var.f24149a = bVar.readUTF();
            return c1Var;
        }
    }

    public C6359c1() {
    }

    public C6359c1(byte b) {
    }

    public C6359c1(String str) {
        this.f24149a = str;
    }
}
