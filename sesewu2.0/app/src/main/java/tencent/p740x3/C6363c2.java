package tencent.p740x3;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* renamed from: tencent.x3.c2 */
/* loaded from: classes.dex */
public final class C6363c2<T> implements AbstractC6380d2<List<T>> {

    /* renamed from: a */
    public AbstractC6380d2<T> f24150a;

    /* renamed from: tencent.x3.c2$a */
    /* loaded from: classes.dex */
    public class C6364a extends DataOutputStream {
        public C6364a(C6363c2 c2Var, OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    /* renamed from: tencent.x3.c2$b */
    /* loaded from: classes.dex */
    public class C6365b extends DataInputStream {
        public C6365b(C6363c2 c2Var, InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    public C6363c2(AbstractC6380d2<T> d2Var) {
        this.f24150a = d2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: a */
    public final /* synthetic */ void mo1468a(OutputStream outputStream, Object obj) {
        List list = (List) obj;
        if (outputStream != null) {
            C6364a aVar = new C6364a(this, outputStream);
            int size = list != null ? list.size() : 0;
            aVar.writeInt(size);
            for (int i = 0; i < size; i++) {
                this.f24150a.mo1468a(outputStream, list.get(i));
            }
            aVar.flush();
        }
    }

    @Override // tencent.p740x3.AbstractC6380d2
    /* renamed from: b */
    public final /* synthetic */ Object mo1467b(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        int readInt = new C6365b(this, inputStream).readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            T b = this.f24150a.mo1467b(inputStream);
            if (b != null) {
                arrayList.add(b);
            } else {
                throw new IOException("Missing record.");
            }
        }
        return arrayList;
    }
}
