package p477jc.glide.load.model;

import android.support.annotation.AbstractC0208af;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p477jc.glide.Priority;
import p477jc.glide.load.DataSource;
import p477jc.glide.load.Options;
import p477jc.glide.load.data.DataFetcher;
import p477jc.glide.load.model.ModelLoader;
import p477jc.glide.signature.ObjectKey;

/* renamed from: jc.glide.load.model.DataUrlLoader */
/* loaded from: classes.dex */
public final class DataUrlLoader<Model, Data> implements ModelLoader<Model, Data> {
    private static final String BASE64_TAG = ";base64";
    private static final String DATA_SCHEME_IMAGE = "data:image";
    private final DataDecoder<Data> dataDecoder;

    /* renamed from: jc.glide.load.model.DataUrlLoader$DataDecoder */
    /* loaded from: classes.dex */
    public interface DataDecoder<Data> {
        void close(Data data) throws IOException;

        Data decode(String str) throws IllegalArgumentException;

        Class<Data> getDataClass();
    }

    public DataUrlLoader(DataDecoder<Data> dataDecoder) {
        this.dataDecoder = dataDecoder;
    }

    @Override // p477jc.glide.load.model.ModelLoader
    public ModelLoader.LoadData<Data> buildLoadData(@AbstractC0208af Model model, int i, int i2, @AbstractC0208af Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(model), new DataUriFetcher(model.toString(), this.dataDecoder));
    }

    @Override // p477jc.glide.load.model.ModelLoader
    public boolean handles(@AbstractC0208af Model model) {
        return model.toString().startsWith(DATA_SCHEME_IMAGE);
    }

    /* renamed from: jc.glide.load.model.DataUrlLoader$DataUriFetcher */
    /* loaded from: classes.dex */
    private static final class DataUriFetcher<Data> implements DataFetcher<Data> {
        private Data data;
        private final String dataUri;
        private final DataDecoder<Data> reader;

        @Override // p477jc.glide.load.data.DataFetcher
        public void cancel() {
        }

        DataUriFetcher(String str, DataDecoder<Data> dataDecoder) {
            this.dataUri = str;
            this.reader = dataDecoder;
        }

        @Override // p477jc.glide.load.data.DataFetcher
        public void loadData(@AbstractC0208af Priority priority, @AbstractC0208af DataFetcher.DataCallback<? super Data> dataCallback) {
            try {
                this.data = this.reader.decode(this.dataUri);
                dataCallback.onDataReady((Data) this.data);
            } catch (IllegalArgumentException e) {
                dataCallback.onLoadFailed(e);
            }
        }

        @Override // p477jc.glide.load.data.DataFetcher
        public void cleanup() {
            try {
                this.reader.close(this.data);
            } catch (IOException unused) {
            }
        }

        @Override // p477jc.glide.load.data.DataFetcher
        @AbstractC0208af
        public Class<Data> getDataClass() {
            return this.reader.getDataClass();
        }

        @Override // p477jc.glide.load.data.DataFetcher
        @AbstractC0208af
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    /* renamed from: jc.glide.load.model.DataUrlLoader$StreamFactory */
    /* loaded from: classes.dex */
    public static final class StreamFactory<Model> implements ModelLoaderFactory<Model, InputStream> {
        private final DataDecoder<InputStream> opener = new DataDecoder<InputStream>() { // from class: jc.glide.load.model.DataUrlLoader.StreamFactory.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p477jc.glide.load.model.DataUrlLoader.DataDecoder
            public InputStream decode(String str) {
                if (str.startsWith(DataUrlLoader.DATA_SCHEME_IMAGE)) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    } else if (str.substring(0, indexOf).endsWith(DataUrlLoader.BASE64_TAG)) {
                        return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                    } else {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                } else {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
            }

            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // p477jc.glide.load.model.DataUrlLoader.DataDecoder
            public Class<InputStream> getDataClass() {
                return InputStream.class;
            }
        };

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        @AbstractC0208af
        public ModelLoader<Model, InputStream> build(@AbstractC0208af MultiModelLoaderFactory multiModelLoaderFactory) {
            return new DataUrlLoader(this.opener);
        }
    }
}
