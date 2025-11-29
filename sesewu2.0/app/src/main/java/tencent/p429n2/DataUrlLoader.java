package tencent.p429n2;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import tencent.p085c2.Priority;
import tencent.p086c3.ObjectKey;
import tencent.p212g2.DataSource;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.e */
/* loaded from: classes.dex */
public final class DataUrlLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    public final AbstractC3346a<Data> f14188a;

    /* compiled from: DataUrlLoader.java */
    /* renamed from: tencent.n2.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC3346a<Data> {
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: tencent.n2.e$b */
    /* loaded from: classes.dex */
    public static final class C3347b<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        public final String f14189a;

        /* renamed from: b */
        public final AbstractC3346a<Data> f14190b;

        /* renamed from: c */
        public Data f14191c;

        public C3347b(String str, AbstractC3346a<Data> aVar) {
            this.f14189a = str;
            this.f14190b = aVar;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: a */
        public Class<Data> mo102a() {
            Objects.requireNonNull((C3348c.C3349a) this.f14190b);
            return InputStream.class;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: b */
        public void mo101b() {
            try {
                AbstractC3346a<Data> aVar = this.f14190b;
                Data data = this.f14191c;
                Objects.requireNonNull((C3348c.C3349a) aVar);
                ((InputStream) data).close();
            } catch (IOException unused) {
            }
        }

        @Override // tencent.p243h2.DataFetcher
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, Data] */
        @Override // tencent.p243h2.DataFetcher
        /* renamed from: e */
        public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super Data> aVar) {
            try {
                ?? r2 = (Data) ((C3348c.C3349a) this.f14190b).m6900a(this.f14189a);
                this.f14191c = r2;
                aVar.mo6886d(r2);
            } catch (IllegalArgumentException e) {
                aVar.mo6887c(e);
            }
        }

        @Override // tencent.p243h2.DataFetcher
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: DataUrlLoader.java */
    /* renamed from: tencent.n2.e$c */
    /* loaded from: classes.dex */
    public static final class C3348c<Model> implements ModelLoaderFactory<Model, InputStream> {

        /* renamed from: a */
        public final AbstractC3346a<InputStream> f14192a = new C3349a(this);

        /* compiled from: DataUrlLoader.java */
        /* renamed from: tencent.n2.e$c$a */
        /* loaded from: classes.dex */
        public class C3349a implements AbstractC3346a<InputStream> {
            public C3349a(C3348c cVar) {
            }

            /* renamed from: a */
            public Object m6900a(String str) {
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
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Model, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new DataUrlLoader(this.f14192a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public DataUrlLoader(AbstractC3346a<Data> aVar) {
        this.f14188a = aVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<Data> mo99a(Model model, int i, int i2, Options oVar) {
        return new ModelLoader.C3364a<>(new ObjectKey(model), new C3347b(model.toString(), this.f14188a));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public boolean mo98b(Model model) {
        return model.toString().startsWith("data:image");
    }
}
