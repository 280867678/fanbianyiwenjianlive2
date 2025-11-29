package tencent.p429n2;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import tencent.p085c2.Priority;
import tencent.p086c3.ObjectKey;
import tencent.p212g2.DataSource;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.f */
/* loaded from: classes.dex */
public class FileLoader<Data> implements ModelLoader<File, Data> {

    /* renamed from: a */
    public final AbstractC3354d<Data> f14193a;

    /* compiled from: FileLoader.java */
    /* renamed from: tencent.n2.f$a */
    /* loaded from: classes.dex */
    public static class C3350a<Data> implements ModelLoaderFactory<File, Data> {

        /* renamed from: a */
        public final AbstractC3354d<Data> f14194a;

        public C3350a(AbstractC3354d<Data> dVar) {
            this.f14194a = dVar;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public final ModelLoader<File, Data> mo97b(MultiModelLoaderFactory rVar) {
            return new FileLoader(this.f14194a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public final void mo96c() {
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: tencent.n2.f$b */
    /* loaded from: classes.dex */
    public static class C3351b extends C3350a<ParcelFileDescriptor> {

        /* compiled from: FileLoader.java */
        /* renamed from: tencent.n2.f$b$a */
        /* loaded from: classes.dex */
        public class C3352a implements AbstractC3354d<ParcelFileDescriptor> {
            @Override // tencent.p429n2.FileLoader.AbstractC3354d
            /* renamed from: a */
            public Class<ParcelFileDescriptor> mo6899a() {
                return ParcelFileDescriptor.class;
            }

            @Override // tencent.p429n2.FileLoader.AbstractC3354d
            /* renamed from: b */
            public ParcelFileDescriptor mo6898b(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // tencent.p429n2.FileLoader.AbstractC3354d
            /* renamed from: c */
            public void mo6897c(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }
        }

        public C3351b() {
            super(new C3352a());
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: tencent.n2.f$c */
    /* loaded from: classes.dex */
    public static final class C3353c<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        public final File f14195a;

        /* renamed from: b */
        public final AbstractC3354d<Data> f14196b;

        /* renamed from: c */
        public Data f14197c;

        public C3353c(File file, AbstractC3354d<Data> dVar) {
            this.f14195a = file;
            this.f14196b = dVar;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: a */
        public Class<Data> mo102a() {
            return this.f14196b.mo6899a();
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: b */
        public void mo101b() {
            Data data = this.f14197c;
            if (data != null) {
                try {
                    this.f14196b.mo6897c(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // tencent.p243h2.DataFetcher
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, Data] */
        @Override // tencent.p243h2.DataFetcher
        /* renamed from: e */
        public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super Data> aVar) {
            try {
                Data b = this.f14196b.mo6898b(this.f14195a);
                this.f14197c = b;
                aVar.mo6886d(b);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                aVar.mo6887c(e);
            }
        }

        @Override // tencent.p243h2.DataFetcher
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: tencent.n2.f$d */
    /* loaded from: classes.dex */
    public interface AbstractC3354d<Data> {
        /* renamed from: a */
        Class<Data> mo6899a();

        /* renamed from: b */
        Data mo6898b(File file);

        /* renamed from: c */
        void mo6897c(Data data);
    }

    /* compiled from: FileLoader.java */
    /* renamed from: tencent.n2.f$e */
    /* loaded from: classes.dex */
    public static class C3355e extends C3350a<InputStream> {

        /* compiled from: FileLoader.java */
        /* renamed from: tencent.n2.f$e$a */
        /* loaded from: classes.dex */
        public class C3356a implements AbstractC3354d<InputStream> {
            @Override // tencent.p429n2.FileLoader.AbstractC3354d
            /* renamed from: a */
            public Class<InputStream> mo6899a() {
                return InputStream.class;
            }

            @Override // tencent.p429n2.FileLoader.AbstractC3354d
            /* renamed from: b */
            public InputStream mo6898b(File file) {
                return new FileInputStream(file);
            }

            @Override // tencent.p429n2.FileLoader.AbstractC3354d
            /* renamed from: c */
            public void mo6897c(InputStream inputStream) {
                inputStream.close();
            }
        }

        public C3355e() {
            super(new C3356a());
        }
    }

    public FileLoader(AbstractC3354d<Data> dVar) {
        this.f14193a = dVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a mo99a(File file, int i, int i2, Options oVar) {
        File file2 = file;
        return new ModelLoader.C3364a(new ObjectKey(file2), new C3353c(file2, this.f14193a));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo98b(File file) {
        return true;
    }
}
