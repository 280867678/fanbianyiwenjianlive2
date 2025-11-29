package com.bumptech.glide.load.p144b;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.p141d.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.e */
/* loaded from: classes.dex */
public final class DataUrlLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    private static final String f13310a = "data:image";

    /* renamed from: b */
    private static final String f13311b = ";base64";

    /* renamed from: c */
    private final AbstractC2080a<Data> f13312c;

    /* compiled from: DataUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2080a<Data> {
        /* renamed from: a */
        Class<Data> mo28365a();

        /* renamed from: a */
        Data mo28362a(String str) throws IllegalArgumentException;

        /* renamed from: a */
        void mo28363a(Data data) throws IOException;
    }

    public DataUrlLoader(AbstractC2080a<Data> aVar) {
        this.f13312c = aVar;
    }

    @Override // com.bumptech.glide.load.p144b.ModelLoader
    /* renamed from: a */
    public ModelLoader.C2098a<Data> mo11769a(@NonNull Model model, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C2098a<>(new ObjectKey(model), new C2081b(model.toString(), this.f13312c));
    }

    @Override // com.bumptech.glide.load.p144b.ModelLoader
    /* renamed from: a */
    public boolean mo11770a(@NonNull Model model) {
        return model.toString().startsWith(f13310a);
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.e$b */
    /* loaded from: classes.dex */
    private static final class C2081b<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        private final String f13313a;

        /* renamed from: b */
        private final AbstractC2080a<Data> f13314b;

        /* renamed from: c */
        private Data f13315c;

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: c */
        public void mo11774c() {
        }

        C2081b(String str, AbstractC2080a<Data> aVar) {
            this.f13313a = str;
            this.f13314b = aVar;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: a */
        public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super Data> aVar) {
            try {
                this.f13315c = this.f13314b.mo28362a(this.f13313a);
                aVar.mo27925a((DataFetcher.AbstractC2044a<? super Data>) ((Data) this.f13315c));
            } catch (IllegalArgumentException e) {
                aVar.mo27926a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: b */
        public void mo11775b() {
            try {
                this.f13314b.mo28363a((AbstractC2080a<Data>) this.f13315c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo11777a() {
            return this.f13314b.mo28365a();
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo11773d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.e$c */
    /* loaded from: classes.dex */
    public static final class C2082c<Model> implements ModelLoaderFactory<Model, InputStream> {

        /* renamed from: a */
        private final AbstractC2080a<InputStream> f13316a = new AbstractC2080a<InputStream>() { // from class: com.bumptech.glide.load.b.e.c.1
            /* renamed from: b */
            public InputStream mo28362a(String str) {
                if (str.startsWith(DataUrlLoader.f13310a)) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(DataUrlLoader.f13311b)) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo28363a(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.p144b.DataUrlLoader.AbstractC2080a
            /* renamed from: a */
            public Class<InputStream> mo28365a() {
                return InputStream.class;
            }
        };

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Model, InputStream> mo11767a(@NonNull MultiModelLoaderFactory rVar) {
            return new DataUrlLoader(this.f13316a);
        }
    }
}
