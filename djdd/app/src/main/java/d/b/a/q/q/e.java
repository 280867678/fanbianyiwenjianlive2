package d.b.a.q.q;

import a.b.a.g0;
import android.util.Base64;
import d.b.a.i;
import d.b.a.q.k;
import d.b.a.q.o.d;
import d.b.a.q.q.n;
import d.b.a.v.d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DataUrlLoader.java */
/* loaded from: classes.dex */
public final class e<Model, Data> implements n<Model, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6827b = "data:image";

    /* renamed from: c  reason: collision with root package name */
    private static final String f6828c = ";base64";

    /* renamed from: a  reason: collision with root package name */
    private final a<Data> f6829a;

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    public interface a<Data> {
        Class<Data> a();

        Data a(String str) throws IllegalArgumentException;

        void a(Data data) throws IOException;
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    public static final class c<Model> implements o<Model, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final a<InputStream> f6833a = new a();

        @Override // d.b.a.q.q.o
        @g0
        public n<Model, InputStream> a(@g0 r rVar) {
            return new e(this.f6833a);
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }

        /* compiled from: DataUrlLoader.java */
        /* loaded from: classes.dex */
        class a implements a<InputStream> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // d.b.a.q.q.e.a
            public InputStream a(String str) {
                if (str.startsWith(e.f6827b)) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(e.f6828c)) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }

            public void a(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // d.b.a.q.q.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }
        }
    }

    public e(a<Data> aVar) {
        this.f6829a = aVar;
    }

    @Override // d.b.a.q.q.n
    public n.a<Data> a(@g0 Model model, int i2, int i3, @g0 k kVar) {
        return new n.a<>(new d(model), new b(model.toString(), this.f6829a));
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    private static final class b<Data> implements d.b.a.q.o.d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final String f6830a;

        /* renamed from: b  reason: collision with root package name */
        private final a<Data> f6831b;

        /* renamed from: c  reason: collision with root package name */
        private Data f6832c;

        b(String str, a<Data> aVar) {
            this.f6830a = str;
            this.f6831b = aVar;
        }

        @Override // d.b.a.q.o.d
        public void a(@g0 i iVar, @g0 d.a<? super Data> aVar) {
            try {
                this.f6832c = this.f6831b.a(this.f6830a);
                aVar.a((d.a<? super Data>) ((Data) this.f6832c));
            } catch (IllegalArgumentException e2) {
                aVar.a((Exception) e2);
            }
        }

        @Override // d.b.a.q.o.d
        public void b() {
            try {
                this.f6831b.a((a<Data>) this.f6832c);
            } catch (IOException unused) {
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
            return this.f6831b.a();
        }
    }

    @Override // d.b.a.q.q.n
    public boolean a(@g0 Model model) {
        return model.toString().startsWith(f6827b);
    }
}
