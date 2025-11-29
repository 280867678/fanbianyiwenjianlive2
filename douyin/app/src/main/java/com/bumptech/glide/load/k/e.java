package com.bumptech.glide.load.k;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.n;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: DataUrlLoader.java */
/* loaded from: classes.dex */
public final class e<Model, Data> implements n<Model, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f3938b = "data:image";

    /* renamed from: c  reason: collision with root package name */
    private static final String f3939c = ";base64";

    /* renamed from: a  reason: collision with root package name */
    private final a<Data> f3940a;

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
        private final a<InputStream> f3941a = new a();

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Model, InputStream> a(@NonNull r rVar) {
            return new e(this.f3941a);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }

        /* compiled from: DataUrlLoader.java */
        /* loaded from: classes.dex */
        class a implements a<InputStream> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bumptech.glide.load.k.e.a
            public InputStream a(String str) {
                if (str.startsWith(e.f3938b)) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(e.f3939c)) {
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

            @Override // com.bumptech.glide.load.k.e.a
            public Class<InputStream> a() {
                return InputStream.class;
            }
        }
    }

    public e(a<Data> aVar) {
        this.f3940a = aVar;
    }

    @Override // com.bumptech.glide.load.k.n
    public n.a<Data> a(@NonNull Model model, int i, int i2, @NonNull f fVar) {
        return new n.a<>(new com.bumptech.glide.n.e(model), new b(model.toString(), this.f3940a));
    }

    /* compiled from: DataUrlLoader.java */
    /* loaded from: classes.dex */
    private static final class b<Data> implements d<Data> {
        private final String o0;
        private final a<Data> p0;
        private Data q0;

        b(String str, a<Data> aVar) {
            this.o0 = str;
            this.p0 = aVar;
        }

        @Override // com.bumptech.glide.load.j.d
        public void a(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            try {
                this.q0 = this.p0.a(this.o0);
                aVar.a((d.a<? super Data>) ((Data) this.q0));
            } catch (IllegalArgumentException e) {
                aVar.a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.j.d
        public void b() {
            try {
                this.p0.a((a<Data>) this.q0);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public DataSource c() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.j.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public Class<Data> a() {
            return this.p0.a();
        }
    }

    @Override // com.bumptech.glide.load.k.n
    public boolean a(@NonNull Model model) {
        return model.toString().startsWith(f3938b);
    }
}
