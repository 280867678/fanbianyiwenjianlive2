package p477jc.glide.load.engine;

import android.support.annotation.AbstractC0208af;
import java.io.File;
import p477jc.glide.load.Encoder;
import p477jc.glide.load.Options;
import p477jc.glide.load.engine.cache.DiskCache;

/* renamed from: jc.glide.load.engine.DataCacheWriter */
/* loaded from: classes.dex */
class DataCacheWriter<DataType> implements DiskCache.Writer {
    private final DataType data;
    private final Encoder<DataType> encoder;
    private final Options options;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheWriter(Encoder<DataType> encoder, DataType datatype, Options options) {
        this.encoder = encoder;
        this.data = datatype;
        this.options = options;
    }

    @Override // p477jc.glide.load.engine.cache.DiskCache.Writer
    public boolean write(@AbstractC0208af File file) {
        return this.encoder.encode(this.data, file, this.options);
    }
}
