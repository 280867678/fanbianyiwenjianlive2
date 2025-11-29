package p477jc.glide.load.engine;

import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.DataSource;
import p477jc.glide.load.Key;
import p477jc.glide.load.data.DataFetcher;

/* renamed from: jc.glide.load.engine.DataFetcherGenerator */
/* loaded from: classes.dex */
interface DataFetcherGenerator {

    /* renamed from: jc.glide.load.engine.DataFetcherGenerator$FetcherReadyCallback */
    /* loaded from: classes.dex */
    public interface FetcherReadyCallback {
        void onDataFetcherFailed(Key key, Exception exc, DataFetcher<?> dataFetcher, DataSource dataSource);

        void onDataFetcherReady(Key key, @AbstractC0209ag Object obj, DataFetcher<?> dataFetcher, DataSource dataSource, Key key2);

        void reschedule();
    }

    void cancel();

    boolean startNext();
}
