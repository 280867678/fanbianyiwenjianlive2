package com.bumptech.glide.load.p250c;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p240f.ObjectKey;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.c.f */
/* loaded from: classes.dex */
public class FileLoader<Data> implements ModelLoader<File, Data> {

    /* renamed from: a */
    private final AbstractC2834d<Data> f14116a;

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.c.f$d */
    /* loaded from: classes.dex */
    public interface AbstractC2834d<Data> {
        /* renamed from: a */
        Class<Data> mo10762a();

        /* renamed from: a */
        void mo10759a(Data data) throws IOException;

        /* renamed from: b */
        Data mo10758b(File file) throws FileNotFoundException;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(File file) {
        return true;
    }

    public FileLoader(AbstractC2834d<Data> dVar) {
        this.f14116a = dVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<Data> mo10693a(File file, int i, int i2, Options jVar) {
        return new ModelLoader.C2845a<>(new ObjectKey(file), new C2833c(file, this.f14116a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.c.f$c */
    /* loaded from: classes.dex */
    public static final class C2833c<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        private final File f14118a;

        /* renamed from: b */
        private final AbstractC2834d<Data> f14119b;

        /* renamed from: c */
        private Data f14120c;

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: c */
        public void mo10701c() {
        }

        C2833c(File file, AbstractC2834d<Data> dVar) {
            this.f14118a = file;
            this.f14119b = dVar;
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super Data> aVar) {
            try {
                this.f14120c = this.f14119b.mo10758b(this.f14118a);
                aVar.mo10726a((DataFetcher.AbstractC2739a<? super Data>) ((Data) this.f14120c));
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                aVar.mo10727a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: b */
        public void mo10702b() {
            Data data = this.f14120c;
            if (data != null) {
                try {
                    this.f14119b.mo10759a(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public Class<Data> mo10704a() {
            return this.f14119b.mo10762a();
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: d */
        public DataSource mo10700d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.c.f$a */
    /* loaded from: classes.dex */
    public static class C2830a<Data> implements ModelLoaderFactory<File, Data> {

        /* renamed from: a */
        private final AbstractC2834d<Data> f14117a;

        public C2830a(AbstractC2834d<Data> dVar) {
            this.f14117a = dVar;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public final ModelLoader<File, Data> mo10692a(MultiModelLoaderFactory rVar) {
            return new FileLoader(this.f14117a);
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.c.f$e */
    /* loaded from: classes.dex */
    public static class C2835e extends C2830a<InputStream> {
        public C2835e() {
            super(new AbstractC2834d<InputStream>() { // from class: com.bumptech.glide.load.c.f.e.1
                /* renamed from: a */
                public InputStream mo10758b(File file) throws FileNotFoundException {
                    return new FileInputStream(file);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo10759a(InputStream inputStream) throws IOException {
                    inputStream.close();
                }

                @Override // com.bumptech.glide.load.p250c.FileLoader.AbstractC2834d
                /* renamed from: a */
                public Class<InputStream> mo10762a() {
                    return InputStream.class;
                }
            });
        }
    }

    /* compiled from: FileLoader.java */
    /* renamed from: com.bumptech.glide.load.c.f$b */
    /* loaded from: classes.dex */
    public static class C2831b extends C2830a<ParcelFileDescriptor> {
        public C2831b() {
            super(new AbstractC2834d<ParcelFileDescriptor>() { // from class: com.bumptech.glide.load.c.f.b.1
                /* renamed from: a */
                public ParcelFileDescriptor mo10758b(File file) throws FileNotFoundException {
                    return ParcelFileDescriptor.open(file, 268435456);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo10759a(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                    parcelFileDescriptor.close();
                }

                @Override // com.bumptech.glide.load.p250c.FileLoader.AbstractC2834d
                /* renamed from: a */
                public Class<ParcelFileDescriptor> mo10762a() {
                    return ParcelFileDescriptor.class;
                }
            });
        }
    }
}
