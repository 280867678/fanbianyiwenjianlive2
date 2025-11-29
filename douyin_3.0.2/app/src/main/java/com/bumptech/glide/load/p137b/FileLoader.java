package com.bumptech.glide.load.p137b;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.p134d.ObjectKey;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.f */
/* loaded from: classes.dex */
public class FileLoader<Data> implements ModelLoader<File, Data> {

    /* renamed from: a */
    private static final String f11574a = "FileLoader";

    /* renamed from: b */
    private final AbstractC1804d<Data> f11575b;

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$d */
    /* loaded from: classes.dex */
    public interface AbstractC1804d<Data> {
        /* renamed from: a */
        Class<Data> mo25223a();

        /* renamed from: a */
        void mo25220a(Data data) throws IOException;

        /* renamed from: b */
        Data mo25219b(File file) throws FileNotFoundException;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull File file) {
        return true;
    }

    public FileLoader(AbstractC1804d<Data> dVar) {
        this.f11575b = dVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<Data> mo9389a(@NonNull File file, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C1814a<>(new ObjectKey(file), new C1803c(file, this.f11575b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$c */
    /* loaded from: classes.dex */
    public static final class C1803c<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        private final File f11577a;

        /* renamed from: b */
        private final AbstractC1804d<Data> f11578b;

        /* renamed from: c */
        private Data f11579c;

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: c */
        public void mo9394c() {
        }

        C1803c(File file, AbstractC1804d<Data> dVar) {
            this.f11577a = file;
            this.f11578b = dVar;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: a */
        public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super Data> aVar) {
            try {
                this.f11579c = this.f11578b.mo25219b(this.f11577a);
                aVar.mo24792a((DataFetcher.AbstractC1760a<? super Data>) ((Data) this.f11579c));
            } catch (FileNotFoundException e) {
                if (Log.isLoggable(FileLoader.f11574a, 3)) {
                    Log.d(FileLoader.f11574a, "Failed to open file", e);
                }
                aVar.mo24793a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: b */
        public void mo9395b() {
            Data data = this.f11579c;
            if (data != null) {
                try {
                    this.f11578b.mo25220a(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo9397a() {
            return this.f11578b.mo25223a();
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo9393d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$a */
    /* loaded from: classes.dex */
    public static class C1800a<Data> implements ModelLoaderFactory<File, Data> {

        /* renamed from: a */
        private final AbstractC1804d<Data> f11576a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public final void mo9388a() {
        }

        public C1800a(AbstractC1804d<Data> dVar) {
            this.f11576a = dVar;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public final ModelLoader<File, Data> mo9387a(@NonNull MultiModelLoaderFactory rVar) {
            return new FileLoader(this.f11576a);
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$e */
    /* loaded from: classes.dex */
    public static class C1805e extends C1800a<InputStream> {
        public C1805e() {
            super(new AbstractC1804d<InputStream>() { // from class: com.bumptech.glide.load.b.f.e.1
                /* renamed from: a */
                public InputStream mo25219b(File file) throws FileNotFoundException {
                    return new FileInputStream(file);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo25220a(InputStream inputStream) throws IOException {
                    inputStream.close();
                }

                @Override // com.bumptech.glide.load.p137b.FileLoader.AbstractC1804d
                /* renamed from: a */
                public Class<InputStream> mo25223a() {
                    return InputStream.class;
                }
            });
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.f$b */
    /* loaded from: classes.dex */
    public static class C1801b extends C1800a<ParcelFileDescriptor> {
        public C1801b() {
            super(new AbstractC1804d<ParcelFileDescriptor>() { // from class: com.bumptech.glide.load.b.f.b.1
                /* renamed from: a */
                public ParcelFileDescriptor mo25219b(File file) throws FileNotFoundException {
                    return ParcelFileDescriptor.open(file, 268435456);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo25220a(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                    parcelFileDescriptor.close();
                }

                @Override // com.bumptech.glide.load.p137b.FileLoader.AbstractC1804d
                /* renamed from: a */
                public Class<ParcelFileDescriptor> mo25223a() {
                    return ParcelFileDescriptor.class;
                }
            });
        }
    }
}
