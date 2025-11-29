package p477jc.glide.load.data;

import android.content.res.AssetManager;
import android.support.annotation.AbstractC0208af;
import android.util.Log;
import java.io.IOException;
import p477jc.glide.Priority;
import p477jc.glide.load.DataSource;
import p477jc.glide.load.data.DataFetcher;

/* renamed from: jc.glide.load.data.AssetPathFetcher */
/* loaded from: classes.dex */
public abstract class AssetPathFetcher<T> implements DataFetcher<T> {
    private static final String TAG = "AssetPathFetcher";
    private final AssetManager assetManager;
    private final String assetPath;
    private T data;

    @Override // p477jc.glide.load.data.DataFetcher
    public void cancel() {
    }

    protected abstract void close(T t) throws IOException;

    protected abstract T loadResource(AssetManager assetManager, String str) throws IOException;

    public AssetPathFetcher(AssetManager assetManager, String str) {
        this.assetManager = assetManager;
        this.assetPath = str;
    }

    @Override // p477jc.glide.load.data.DataFetcher
    public void loadData(@AbstractC0208af Priority priority, @AbstractC0208af DataFetcher.DataCallback<? super T> dataCallback) {
        try {
            this.data = loadResource(this.assetManager, this.assetPath);
            dataCallback.onDataReady((T) this.data);
        } catch (IOException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to load data from asset manager", e);
            }
            dataCallback.onLoadFailed(e);
        }
    }

    @Override // p477jc.glide.load.data.DataFetcher
    public void cleanup() {
        T t = this.data;
        if (t != null) {
            try {
                close(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // p477jc.glide.load.data.DataFetcher
    @AbstractC0208af
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }
}
