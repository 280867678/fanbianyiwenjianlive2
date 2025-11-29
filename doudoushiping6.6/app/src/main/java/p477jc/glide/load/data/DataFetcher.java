package p477jc.glide.load.data;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.Priority;
import p477jc.glide.load.DataSource;

/* renamed from: jc.glide.load.data.DataFetcher */
/* loaded from: classes.dex */
public interface DataFetcher<T> {

    /* renamed from: jc.glide.load.data.DataFetcher$DataCallback */
    /* loaded from: classes.dex */
    public interface DataCallback<T> {
        void onDataReady(@AbstractC0209ag T t);

        void onLoadFailed(@AbstractC0208af Exception exc);
    }

    void cancel();

    void cleanup();

    @AbstractC0208af
    Class<T> getDataClass();

    @AbstractC0208af
    DataSource getDataSource();

    void loadData(@AbstractC0208af Priority priority, @AbstractC0208af DataCallback<? super T> dataCallback);
}
