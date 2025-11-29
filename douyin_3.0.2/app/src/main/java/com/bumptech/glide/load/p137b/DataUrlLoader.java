package com.bumptech.glide.load.p137b;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.p134d.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.e */
/* loaded from: classes.dex */
public final class DataUrlLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    private static final String f11566a = "data:image";

    /* renamed from: b */
    private static final String f11567b = ";base64";

    /* renamed from: c */
    private final AbstractC1796a<Data> f11568c;

    /* compiled from: DataUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC1796a<Data> {
        /* renamed from: a */
        Class<Data> mo25232a();

        /* renamed from: a */
        Data mo25229a(String str) throws IllegalArgumentException;

        /* renamed from: a */
        void mo25230a(Data data) throws IOException;
    }

    public DataUrlLoader(AbstractC1796a<Data> aVar) {
        this.f11568c = aVar;
    }

    @Override // com.bumptech.glide.load.p137b.ModelLoader
    /* renamed from: a */
    public ModelLoader.C1814a<Data> mo9389a(@NonNull Model model, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C1814a<>(new ObjectKey(model), new C1797b(model.toString(), this.f11568c));
    }

    @Override // com.bumptech.glide.load.p137b.ModelLoader
    /* renamed from: a */
    public boolean mo9390a(@NonNull Model model) {
        return model.toString().startsWith(f11566a);
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.e$b */
    /* loaded from: classes.dex */
    private static final class C1797b<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        private final String f11569a;

        /* renamed from: b */
        private final AbstractC1796a<Data> f11570b;

        /* renamed from: c */
        private Data f11571c;

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: c */
        public void mo9394c() {
        }

        C1797b(String str, AbstractC1796a<Data> aVar) {
            this.f11569a = str;
            this.f11570b = aVar;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: a */
        public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super Data> aVar) {
            try {
                this.f11571c = this.f11570b.mo25229a(this.f11569a);
                aVar.mo24792a((DataFetcher.AbstractC1760a<? super Data>) ((Data) this.f11571c));
            } catch (IllegalArgumentException e) {
                aVar.mo24793a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: b */
        public void mo9395b() {
            try {
                this.f11570b.mo25230a((AbstractC1796a<Data>) this.f11571c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo9397a() {
            return this.f11570b.mo25232a();
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo9393d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.b.e$c */
    /* loaded from: classes.dex */
    public static final class C1798c<Model> implements ModelLoaderFactory<Model, InputStream> {

        /* renamed from: a */
        private final AbstractC1796a<InputStream> f11572a = new AbstractC1796a<InputStream>() { // from class: com.bumptech.glide.load.b.e.c.1
            /* renamed from: b */
            public InputStream mo25229a(String str) {
                if (str.startsWith(DataUrlLoader.f11566a)) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(DataUrlLoader.f11567b)) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo25230a(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.p137b.DataUrlLoader.AbstractC1796a
            /* renamed from: a */
            public Class<InputStream> mo25232a() {
                return InputStream.class;
            }
        };

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Model, InputStream> mo9387a(@NonNull MultiModelLoaderFactory rVar) {
            return new DataUrlLoader(this.f11572a);
        }
    }
}
