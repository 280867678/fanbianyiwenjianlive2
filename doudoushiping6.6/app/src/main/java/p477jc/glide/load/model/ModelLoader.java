package p477jc.glide.load.model;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.util.Collections;
import java.util.List;
import p477jc.glide.load.Key;
import p477jc.glide.load.Options;
import p477jc.glide.load.data.DataFetcher;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.model.ModelLoader */
/* loaded from: classes.dex */
public interface ModelLoader<Model, Data> {
    @AbstractC0209ag
    LoadData<Data> buildLoadData(@AbstractC0208af Model model, int i, int i2, @AbstractC0208af Options options);

    boolean handles(@AbstractC0208af Model model);

    /* renamed from: jc.glide.load.model.ModelLoader$LoadData */
    /* loaded from: classes.dex */
    public static class LoadData<Data> {
        public final List<Key> alternateKeys;
        public final DataFetcher<Data> fetcher;
        public final Key sourceKey;

        public LoadData(@AbstractC0208af Key key, @AbstractC0208af DataFetcher<Data> dataFetcher) {
            this(key, Collections.emptyList(), dataFetcher);
        }

        public LoadData(@AbstractC0208af Key key, @AbstractC0208af List<Key> list, @AbstractC0208af DataFetcher<Data> dataFetcher) {
            this.sourceKey = (Key) Preconditions.checkNotNull(key);
            this.alternateKeys = (List) Preconditions.checkNotNull(list);
            this.fetcher = (DataFetcher) Preconditions.checkNotNull(dataFetcher);
        }
    }
}
