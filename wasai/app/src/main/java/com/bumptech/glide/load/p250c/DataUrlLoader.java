package com.bumptech.glide.load.p250c;

import android.util.Base64;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p240f.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.c.e */
/* loaded from: classes.dex */
public final class DataUrlLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    private final AbstractC2826a<Data> f14110a;

    /* compiled from: DataUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.c.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC2826a<Data> {
        /* renamed from: a */
        Class<Data> mo10771a();

        /* renamed from: a */
        Data mo10768a(String str) throws IllegalArgumentException;

        /* renamed from: a */
        void mo10769a(Data data) throws IOException;
    }

    public DataUrlLoader(AbstractC2826a<Data> aVar) {
        this.f14110a = aVar;
    }

    @Override // com.bumptech.glide.load.p250c.ModelLoader
    /* renamed from: a */
    public ModelLoader.C2845a<Data> mo10693a(Model model, int i, int i2, Options jVar) {
        return new ModelLoader.C2845a<>(new ObjectKey(model), new C2827b(model.toString(), this.f14110a));
    }

    @Override // com.bumptech.glide.load.p250c.ModelLoader
    /* renamed from: a */
    public boolean mo10694a(Model model) {
        return model.toString().startsWith("data:image");
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.c.e$b */
    /* loaded from: classes.dex */
    private static final class C2827b<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        private final String f14111a;

        /* renamed from: b */
        private final AbstractC2826a<Data> f14112b;

        /* renamed from: c */
        private Data f14113c;

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: c */
        public void mo10701c() {
        }

        C2827b(String str, AbstractC2826a<Data> aVar) {
            this.f14111a = str;
            this.f14112b = aVar;
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super Data> aVar) {
            try {
                this.f14113c = this.f14112b.mo10768a(this.f14111a);
                aVar.mo10726a((DataFetcher.AbstractC2739a<? super Data>) ((Data) this.f14113c));
            } catch (IllegalArgumentException e) {
                aVar.mo10727a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: b */
        public void mo10702b() {
            try {
                this.f14112b.mo10769a((AbstractC2826a<Data>) this.f14113c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public Class<Data> mo10704a() {
            return this.f14112b.mo10771a();
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: d */
        public DataSource mo10700d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: com.bumptech.glide.load.c.e$c */
    /* loaded from: classes.dex */
    public static final class C2828c<Model> implements ModelLoaderFactory<Model, InputStream> {

        /* renamed from: a */
        private final AbstractC2826a<InputStream> f14114a = new AbstractC2826a<InputStream>() { // from class: com.bumptech.glide.load.c.e.c.1
            /* renamed from: b */
            public InputStream mo10768a(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(";base64")) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo10769a(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.p250c.DataUrlLoader.AbstractC2826a
            /* renamed from: a */
            public Class<InputStream> mo10771a() {
                return InputStream.class;
            }
        };

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Model, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new DataUrlLoader(this.f14114a);
        }
    }
}
