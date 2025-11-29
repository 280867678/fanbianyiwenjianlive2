package e.n.a;

import android.content.Context;
import android.support.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;

/* compiled from: MyModelLoader.java */
/* loaded from: classes.dex */
public class h implements ModelLoader<g, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    public Context f11464a;

    /* compiled from: MyModelLoader.java */
    /* loaded from: classes.dex */
    public static class a implements ModelLoaderFactory<g, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public Context f11465a;

        public a(Context context) {
            this.f11465a = context;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public ModelLoader<g, InputStream> build(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new h(this.f11465a);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }
    }

    /* compiled from: MyModelLoader.java */
    /* loaded from: classes.dex */
    public static class b implements DataFetcher<InputStream> {

        /* renamed from: b  reason: collision with root package name */
        public g f11466b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f11467c;

        /* renamed from: d  reason: collision with root package name */
        public InputStream f11468d = null;

        /* renamed from: e  reason: collision with root package name */
        public String f11469e;

        public b(g gVar, Context context) {
            this.f11466b = gVar;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            this.f11467c = true;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cleanup() {
            InputStream inputStream = this.f11468d;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class<InputStream> getDataClass() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public DataSource getDataSource() {
            return DataSource.REMOTE;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void loadData(Priority priority, DataFetcher.DataCallback<? super InputStream> dataCallback) {
            if (!this.f11467c) {
                if (!e.n.a.a.b().a()) {
                    this.f11469e = this.f11466b.a();
                } else {
                    try {
                        this.f11469e = e.n.a.a.b().a(new File(this.f11466b.a()));
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        this.f11469e = this.f11466b.a();
                    }
                }
                try {
                    this.f11468d = new FileInputStream(this.f11469e);
                } catch (FileNotFoundException e3) {
                    e3.printStackTrace();
                }
            }
            dataCallback.onDataReady(this.f11468d);
        }
    }

    /* compiled from: MyModelLoader.java */
    /* loaded from: classes.dex */
    public static class c implements Key {

        /* renamed from: a  reason: collision with root package name */
        public g f11470a;

        public c(g gVar) {
            this.f11470a = gVar;
        }

        @Override // com.bumptech.glide.load.Key
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            g gVar = this.f11470a;
            g gVar2 = ((c) obj).f11470a;
            return gVar != null ? gVar.equals(gVar2) : gVar2 == null;
        }

        @Override // com.bumptech.glide.load.Key
        public int hashCode() {
            g gVar = this.f11470a;
            if (gVar != null) {
                return gVar.hashCode();
            }
            return 0;
        }

        @Override // com.bumptech.glide.load.Key
        public void updateDiskCacheKey(MessageDigest messageDigest) {
            messageDigest.update(this.f11470a.a().getBytes(Key.CHARSET));
        }
    }

    public h(Context context) {
        this.f11464a = context;
    }

    @Nullable
    /* renamed from: a */
    public ModelLoader.LoadData<InputStream> buildLoadData(g gVar, int i2, int i3, Options options) {
        return new ModelLoader.LoadData<>(new c(gVar), new b(gVar, this.f11464a));
    }

    /* renamed from: a */
    public boolean handles(g gVar) {
        return true;
    }
}
