package com.bumptech.glide.load.model;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.signature.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class DataUrlLoader<Model, Data> implements ModelLoader<Model, Data> {

    /* renamed from: a */
    public final DataDecoder<Data> f11821a;

    /* loaded from: classes.dex */
    public interface DataDecoder<Data> {
        /* renamed from: a */
        Class<Data> mo32680a();

        /* renamed from: a */
        Data mo32677a(String str) throws IllegalArgumentException;

        /* renamed from: a */
        void mo32678a(Data data) throws IOException;
    }

    /* loaded from: classes.dex */
    public static final class StreamFactory<Model> implements ModelLoaderFactory<Model, InputStream> {

        /* renamed from: a */
        public final DataDecoder<InputStream> f11825a = new DataDecoder<InputStream>() { // from class: com.bumptech.glide.load.model.DataUrlLoader.StreamFactory.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bumptech.glide.load.model.DataUrlLoader.DataDecoder
            /* renamed from: a */
            public InputStream mo32677a(String str) {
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
            public void mo32678a(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.model.DataUrlLoader.DataDecoder
            /* renamed from: a */
            public Class<InputStream> mo32680a() {
                return InputStream.class;
            }
        };

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Model, InputStream> mo14521a(@NonNull MultiModelLoaderFactory multiModelLoaderFactory) {
            return new DataUrlLoader(this.f11825a);
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }
    }

    public DataUrlLoader(DataDecoder<Data> dataDecoder) {
        this.f11821a = dataDecoder;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: a */
    public ModelLoader.LoadData<Data> mo14525a(@NonNull Model model, int i, int i2, @NonNull Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(model), new DataUriFetcher(model.toString(), this.f11821a));
    }

    /* loaded from: classes.dex */
    private static final class DataUriFetcher<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        public final String f11822a;

        /* renamed from: b */
        public final DataDecoder<Data> f11823b;

        /* renamed from: c */
        public Data f11824c;

        public DataUriFetcher(String str, DataDecoder<Data> dataDecoder) {
            this.f11822a = str;
            this.f11823b = dataDecoder;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: a */
        public void mo14518a(@NonNull Priority priority, @NonNull DataFetcher.DataCallback<? super Data> dataCallback) {
            try {
                this.f11824c = this.f11823b.mo32677a(this.f11822a);
                dataCallback.mo32635a((DataFetcher.DataCallback<? super Data>) ((Data) this.f11824c));
            } catch (IllegalArgumentException e) {
                dataCallback.mo32636a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        /* renamed from: b */
        public void mo14517b() {
            try {
                this.f11823b.mo32678a((DataDecoder<Data>) this.f11824c);
            } catch (IOException unused) {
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
            return this.f11823b.mo32680a();
        }
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    /* renamed from: a */
    public boolean mo14526a(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }
}
