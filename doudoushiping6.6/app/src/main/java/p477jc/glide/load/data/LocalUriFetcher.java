package p477jc.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import p477jc.glide.Priority;
import p477jc.glide.load.DataSource;
import p477jc.glide.load.data.DataFetcher;

/* renamed from: jc.glide.load.data.LocalUriFetcher */
/* loaded from: classes.dex */
public abstract class LocalUriFetcher<T> implements DataFetcher<T> {
    private static final String TAG = "LocalUriFetcher";
    private final ContentResolver contentResolver;
    private T data;
    private final Uri uri;

    @Override // p477jc.glide.load.data.DataFetcher
    public void cancel() {
    }

    protected abstract void close(T t) throws IOException;

    protected abstract T loadResource(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    public LocalUriFetcher(ContentResolver contentResolver, Uri uri) {
        this.contentResolver = contentResolver;
        this.uri = uri;
    }

    @Override // p477jc.glide.load.data.DataFetcher
    public final void loadData(@AbstractC0208af Priority priority, @AbstractC0208af DataFetcher.DataCallback<? super T> dataCallback) {
        try {
            this.data = loadResource(this.uri, this.contentResolver);
            dataCallback.onDataReady((T) this.data);
        } catch (FileNotFoundException e) {
            Log.isLoggable(TAG, 3);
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
