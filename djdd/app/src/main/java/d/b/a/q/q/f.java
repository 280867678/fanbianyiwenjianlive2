package d.b.a.q.q;

import a.b.a.g0;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import d.b.a.i;
import d.b.a.q.k;
import d.b.a.q.o.d;
import d.b.a.q.q.n;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: FileLoader.java */
/* loaded from: classes.dex */
public class f<Data> implements n<File, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6835b = "FileLoader";

    /* renamed from: a  reason: collision with root package name */
    private final d<Data> f6836a;

    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public static class a<Data> implements o<File, Data> {

        /* renamed from: a  reason: collision with root package name */
        private final d<Data> f6837a;

        public a(d<Data> dVar) {
            this.f6837a = dVar;
        }

        @Override // d.b.a.q.q.o
        @g0
        public final n<File, Data> a(@g0 r rVar) {
            return new f(this.f6837a);
        }

        @Override // d.b.a.q.q.o
        public final void a() {
        }
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public static class b extends a<ParcelFileDescriptor> {
        public b() {
            super(new a());
        }

        /* compiled from: FileLoader.java */
        /* loaded from: classes.dex */
        class a implements d<ParcelFileDescriptor> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // d.b.a.q.q.f.d
            public ParcelFileDescriptor a(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            public void a(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // d.b.a.q.q.f.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }
        }
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public interface d<Data> {
        Class<Data> a();

        Data a(File file) throws FileNotFoundException;

        void a(Data data) throws IOException;
    }

    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public static class e extends a<InputStream> {
        public e() {
            super(new a());
        }

        /* compiled from: FileLoader.java */
        /* loaded from: classes.dex */
        class a implements d<InputStream> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // d.b.a.q.q.f.d
            public InputStream a(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }

            public void a(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // d.b.a.q.q.f.d
            public Class<InputStream> a() {
                return InputStream.class;
            }
        }
    }

    public f(d<Data> dVar) {
        this.f6836a = dVar;
    }

    public boolean a(@g0 File file) {
        return true;
    }

    public n.a<Data> a(@g0 File file, int i2, int i3, @g0 k kVar) {
        return new n.a<>(new d.b.a.v.d(file), new c(file, this.f6836a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileLoader.java */
    /* loaded from: classes.dex */
    public static final class c<Data> implements d.b.a.q.o.d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final File f6838a;

        /* renamed from: b  reason: collision with root package name */
        private final d<Data> f6839b;

        /* renamed from: c  reason: collision with root package name */
        private Data f6840c;

        c(File file, d<Data> dVar) {
            this.f6838a = file;
            this.f6839b = dVar;
        }

        @Override // d.b.a.q.o.d
        public void a(@g0 i iVar, @g0 d.a<? super Data> aVar) {
            try {
                this.f6840c = this.f6839b.a(this.f6838a);
                aVar.a((d.a<? super Data>) ((Data) this.f6840c));
            } catch (FileNotFoundException e2) {
                if (Log.isLoggable(f.f6835b, 3)) {
                    Log.d(f.f6835b, "Failed to open file", e2);
                }
                aVar.a((Exception) e2);
            }
        }

        @Override // d.b.a.q.o.d
        public void b() {
            Data data = this.f6840c;
            if (data != null) {
                try {
                    this.f6839b.a((d<Data>) data);
                } catch (IOException unused) {
                }
            }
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
        public Class<Data> a() {
            return this.f6839b.a();
        }
    }
}
