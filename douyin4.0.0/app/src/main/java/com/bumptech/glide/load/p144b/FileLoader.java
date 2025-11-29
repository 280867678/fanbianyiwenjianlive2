package com.bumptech.glide.load.p144b;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.p141d.ObjectKey;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.f */
/* loaded from: classes.dex */
public class FileLoader<Data> implements ModelLoader<File, Data> {

    /* renamed from: a */
    private static final String f13318a = "FileLoader";

    /* renamed from: b */
    private final AbstractC2088d<Data> f13319b;

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$d */
    /* loaded from: classes.dex */
    public interface AbstractC2088d<Data> {
        /* renamed from: a */
        Class<Data> mo28356a();

        /* renamed from: a */
        void mo28353a(Data data) throws IOException;

        /* renamed from: b */
        Data mo28352b(File file) throws FileNotFoundException;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull File file) {
        return true;
    }

    public FileLoader(AbstractC2088d<Data> dVar) {
        this.f13319b = dVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<Data> mo11769a(@NonNull File file, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C2098a<>(new ObjectKey(file), new C2087c(file, this.f13319b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$c */
    /* loaded from: classes.dex */
    public static final class C2087c<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        private final File f13321a;

        /* renamed from: b */
        private final AbstractC2088d<Data> f13322b;

        /* renamed from: c */
        private Data f13323c;

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: c */
        public void mo11774c() {
        }

        C2087c(File file, AbstractC2088d<Data> dVar) {
            this.f13321a = file;
            this.f13322b = dVar;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: a */
        public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super Data> aVar) {
            try {
                this.f13323c = this.f13322b.mo28352b(this.f13321a);
                aVar.mo27925a((DataFetcher.AbstractC2044a<? super Data>) ((Data) this.f13323c));
            } catch (FileNotFoundException e) {
                if (Log.isLoggable(FileLoader.f13318a, 3)) {
                    Log.d(FileLoader.f13318a, "Failed to open file", e);
                }
                aVar.mo27926a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: b */
        public void mo11775b() {
            Data data = this.f13323c;
            if (data != null) {
                try {
                    this.f13322b.mo28353a(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo11777a() {
            return this.f13322b.mo28356a();
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo11773d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$a */
    /* loaded from: classes.dex */
    public static class C2084a<Data> implements ModelLoaderFactory<File, Data> {

        /* renamed from: a */
        private final AbstractC2088d<Data> f13320a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public final void mo11768a() {
        }

        public C2084a(AbstractC2088d<Data> dVar) {
            this.f13320a = dVar;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public final ModelLoader<File, Data> mo11767a(@NonNull MultiModelLoaderFactory rVar) {
            return new FileLoader(this.f13320a);
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$e */
    /* loaded from: classes.dex */
    public static class C2089e extends C2084a<InputStream> {
        public C2089e() {
            super(new AbstractC2088d<InputStream>() { // from class: com.bumptech.glide.load.b.f.e.1
                /* renamed from: a */
                public InputStream mo28352b(File file) throws FileNotFoundException {
                    return new FileInputStream(file);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo28353a(InputStream inputStream) throws IOException {
                    inputStream.close();
                }

                @Override // com.bumptech.glide.load.p144b.FileLoader.AbstractC2088d
                /* renamed from: a */
                public Class<InputStream> mo28356a() {
                    return InputStream.class;
                }
            });
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$b */
    /* loaded from: classes.dex */
    public static class C2085b extends C2084a<ParcelFileDescriptor> {
        public C2085b() {
            super(new AbstractC2088d<ParcelFileDescriptor>() { // from class: com.bumptech.glide.load.b.f.b.1
                /* renamed from: a */
                public ParcelFileDescriptor mo28352b(File file) throws FileNotFoundException {
                    return ParcelFileDescriptor.open(file, 268435456);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo28353a(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                    parcelFileDescriptor.close();
                }

                @Override // com.bumptech.glide.load.p144b.FileLoader.AbstractC2088d
                /* renamed from: a */
                public Class<ParcelFileDescriptor> mo28356a() {
                    return ParcelFileDescriptor.class;
                }
            });
        }
    }
}
