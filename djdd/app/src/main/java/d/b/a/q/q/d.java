package d.b.a.q.q;

import a.b.a.g0;
import android.util.Log;
import d.b.a.i;
import d.b.a.q.k;
import d.b.a.q.o.d;
import d.b.a.q.q.n;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferFileLoader.java */
/* loaded from: classes.dex */
public class d implements n<File, ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6825a = "ByteBufferFileLoader";

    /* compiled from: ByteBufferFileLoader.java */
    /* loaded from: classes.dex */
    public static class b implements o<File, ByteBuffer> {
        @Override // d.b.a.q.q.o
        @g0
        public n<File, ByteBuffer> a(@g0 r rVar) {
            return new d();
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public boolean a(@g0 File file) {
        return true;
    }

    public n.a<ByteBuffer> a(@g0 File file, int i2, int i3, @g0 k kVar) {
        return new n.a<>(new d.b.a.v.d(file), new a(file));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteBufferFileLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements d.b.a.q.o.d<ByteBuffer> {

        /* renamed from: a  reason: collision with root package name */
        private final File f6826a;

        a(File file) {
            this.f6826a = file;
        }

        @Override // d.b.a.q.o.d
        public void a(@g0 i iVar, @g0 d.a<? super ByteBuffer> aVar) {
            try {
                aVar.a((d.a<? super ByteBuffer>) d.b.a.w.a.a(this.f6826a));
            } catch (IOException e2) {
                if (Log.isLoggable(d.f6825a, 3)) {
                    Log.d(d.f6825a, "Failed to obtain ByteBuffer for file", e2);
                }
                aVar.a((Exception) e2);
            }
        }

        @Override // d.b.a.q.o.d
        public void b() {
        }

        @Override // d.b.a.q.o.d
        @g0
        public d.b.a.q.a c() {
            return d.b.a.q.a.LOCAL;
        }

        @Override // d.b.a.q.o.d
        public void cancel() {
        }

        @Override // d.b.a.q.o.d
        @g0
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }
    }
}
