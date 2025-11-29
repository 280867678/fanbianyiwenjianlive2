package p477jc.glide.load.model;

import android.support.annotation.AbstractC0208af;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p477jc.glide.Priority;
import p477jc.glide.load.DataSource;
import p477jc.glide.load.Options;
import p477jc.glide.load.data.DataFetcher;
import p477jc.glide.load.model.ModelLoader;
import p477jc.glide.signature.ObjectKey;

/* renamed from: jc.glide.load.model.ByteArrayLoader */
/* loaded from: classes.dex */
public class ByteArrayLoader<Data> implements ModelLoader<byte[], Data> {
    private final Converter<Data> converter;

    /* renamed from: jc.glide.load.model.ByteArrayLoader$Converter */
    /* loaded from: classes.dex */
    public interface Converter<Data> {
        Data convert(byte[] bArr);

        Class<Data> getDataClass();
    }

    public boolean handles(@AbstractC0208af byte[] bArr) {
        return true;
    }

    public ByteArrayLoader(Converter<Data> converter) {
        this.converter = converter;
    }

    public ModelLoader.LoadData<Data> buildLoadData(@AbstractC0208af byte[] bArr, int i, int i2, @AbstractC0208af Options options) {
        return new ModelLoader.LoadData<>(new ObjectKey(bArr), new Fetcher(bArr, this.converter));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.glide.load.model.ByteArrayLoader$Fetcher */
    /* loaded from: classes.dex */
    public static class Fetcher<Data> implements DataFetcher<Data> {
        private final Converter<Data> converter;
        private final byte[] model;

        @Override // p477jc.glide.load.data.DataFetcher
        public void cancel() {
        }

        @Override // p477jc.glide.load.data.DataFetcher
        public void cleanup() {
        }

        Fetcher(byte[] bArr, Converter<Data> converter) {
            this.model = bArr;
            this.converter = converter;
        }

        @Override // p477jc.glide.load.data.DataFetcher
        public void loadData(@AbstractC0208af Priority priority, @AbstractC0208af DataFetcher.DataCallback<? super Data> dataCallback) {
            dataCallback.onDataReady((Data) this.converter.convert(this.model));
        }

        @Override // p477jc.glide.load.data.DataFetcher
        @AbstractC0208af
        public Class<Data> getDataClass() {
            return this.converter.getDataClass();
        }

        @Override // p477jc.glide.load.data.DataFetcher
        @AbstractC0208af
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    /* renamed from: jc.glide.load.model.ByteArrayLoader$ByteBufferFactory */
    /* loaded from: classes.dex */
    public static class ByteBufferFactory implements ModelLoaderFactory<byte[], ByteBuffer> {
        @Override // p477jc.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        @AbstractC0208af
        public ModelLoader<byte[], ByteBuffer> build(@AbstractC0208af MultiModelLoaderFactory multiModelLoaderFactory) {
            return new ByteArrayLoader(new Converter<ByteBuffer>() { // from class: jc.glide.load.model.ByteArrayLoader.ByteBufferFactory.1
                @Override // p477jc.glide.load.model.ByteArrayLoader.Converter
                public ByteBuffer convert(byte[] bArr) {
                    return ByteBuffer.wrap(bArr);
                }

                @Override // p477jc.glide.load.model.ByteArrayLoader.Converter
                public Class<ByteBuffer> getDataClass() {
                    return ByteBuffer.class;
                }
            });
        }
    }

    /* renamed from: jc.glide.load.model.ByteArrayLoader$StreamFactory */
    /* loaded from: classes.dex */
    public static class StreamFactory implements ModelLoaderFactory<byte[], InputStream> {
        @Override // p477jc.glide.load.model.ModelLoaderFactory
        public void teardown() {
        }

        @Override // p477jc.glide.load.model.ModelLoaderFactory
        @AbstractC0208af
        public ModelLoader<byte[], InputStream> build(@AbstractC0208af MultiModelLoaderFactory multiModelLoaderFactory) {
            return new ByteArrayLoader(new Converter<InputStream>() { // from class: jc.glide.load.model.ByteArrayLoader.StreamFactory.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // p477jc.glide.load.model.ByteArrayLoader.Converter
                public InputStream convert(byte[] bArr) {
                    return new ByteArrayInputStream(bArr);
                }

                @Override // p477jc.glide.load.model.ByteArrayLoader.Converter
                public Class<InputStream> getDataClass() {
                    return InputStream.class;
                }
            });
        }
    }
}
