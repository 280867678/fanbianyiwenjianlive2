package com.bumptech.glide.load.model;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.signature.ObjectKey;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class FileLoader<Data> implements ModelLoader<File, Data> {

    /* renamed from: a */
    public final FileOpener<Data> f11826a;

    /* loaded from: classes.dex */
    public static class Factory<Data> implements ModelLoaderFactory<File, Data> {

        /* renamed from: a */
        public final FileOpener<Data> f11827a;

        public Factory(FileOpener<Data> fileOpener) {
            this.f11827a = fileOpener;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public final ModelLoader<File, Data> mo14521a(@NonNull MultiModelLoaderFactory multiModelLoaderFactory) {
            return new FileLoader(this.f11827a);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public final void mo14522a() {
        }
    }

    /* loaded from: classes.dex */
    public static class FileDescriptorFactory extends Factory<ParcelFileDescriptor> {
        public FileDescriptorFactory() {
            super(new FileOpener<ParcelFileDescriptor>() { // from class: com.bumptech.glide.load.model.FileLoader.FileDescriptorFactory.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bumptech.glide.load.model.FileLoader.FileOpener
                /* renamed from: a */
                public ParcelFileDescriptor mo32672a(File file) throws FileNotFoundException {
                    return ParcelFileDescriptor.open(file, InstalledAppInfo.FLAG_XPOSED_MODULE);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo32670a(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                    parcelFileDescriptor.close();
                }

                @Override // com.bumptech.glide.load.model.FileLoader.FileOpener
                /* renamed from: a */
                public Class<ParcelFileDescriptor> mo32673a() {
                    return ParcelFileDescriptor.class;
                }
            });
        }
    }

    /* loaded from: classes.dex */
    public interface FileOpener<Data> {
        /* renamed from: a */
        Class<Data> mo32673a();

        /* renamed from: a */
        Data mo32672a(File file) throws FileNotFoundException;

        /* renamed from: a */
        void mo32670a(Data data) throws IOException;
    }

    /* loaded from: classes.dex */
    public static class StreamFactory extends Factory<InputStream> {
        public StreamFactory() {
            super(new FileOpener<InputStream>() { // from class: com.bumptech.glide.load.model.FileLoader.StreamFactory.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.bumptech.glide.load.model.FileLoader.FileOpener
                /* renamed from: a */
                public InputStream mo32672a(File file) throws FileNotFoundException {
                    return new FileInputStream(file);
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo32670a(InputStream inputStream) throws IOException {
                    inputStream.close();
                }

                @Override // com.bumptech.glide.load.model.FileLoader.FileOpener
                /* renamed from: a */
                public Class<InputStream> mo32673a() {
                    return InputStream.class;
                }
            });
        }
    }

    public FileLoader(FileOpener<Data> fileOpener) {
        this.f11826a = fileOpener;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo14526a(@NonNull File file) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<Data> mo14525a(@NonNull File file, int i, int i2, @NonNull Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(file), new FileFetcher(file, this.f11826a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class FileFetcher<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        public final File f11828a;

        /* renamed from: b */
        public final FileOpener<Data> f11829b;

        /* renamed from: c */
        public Data f11830c;

        public FileFetcher(File file, FileOpener<Data> fileOpener) {
            this.f11828a = file;
            this.f11829b = fileOpener;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: a */
        public void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super Data> dataCallback) {
            try {
                this.f11830c = this.f11829b.mo32672a(this.f11828a);
                dataCallback.mo32635a((DataFetcher.DataCallback<? super Data>) ((Data) this.f11830c));
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                dataCallback.mo32636a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: b */
        public void mo14517b() {
            Data data = this.f11830c;
            if (data != null) {
                try {
                    this.f11829b.mo32670a((FileOpener<Data>) data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo14519a() {
            return this.f11829b.mo32673a();
        }
    }
}
