package p477jc.glide.load.model;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.util.Pools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p477jc.glide.Priority;
import p477jc.glide.load.DataSource;
import p477jc.glide.load.Key;
import p477jc.glide.load.Options;
import p477jc.glide.load.data.DataFetcher;
import p477jc.glide.load.engine.GlideException;
import p477jc.glide.load.model.ModelLoader;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.model.MultiModelLoader */
/* loaded from: classes.dex */
class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {
    private final Pools.Pool<List<Throwable>> exceptionListPool;
    private final List<ModelLoader<Model, Data>> modelLoaders;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiModelLoader(@AbstractC0208af List<ModelLoader<Model, Data>> list, @AbstractC0208af Pools.Pool<List<Throwable>> pool) {
        this.modelLoaders = list;
        this.exceptionListPool = pool;
    }

    @Override // p477jc.glide.load.model.ModelLoader
    public ModelLoader.LoadData<Data> buildLoadData(@AbstractC0208af Model model, int i, int i2, @AbstractC0208af Options options) {
        ModelLoader.LoadData<Data> buildLoadData;
        int size = this.modelLoaders.size();
        ArrayList arrayList = new ArrayList(size);
        Key key = null;
        for (int i3 = 0; i3 < size; i3++) {
            ModelLoader<Model, Data> modelLoader = this.modelLoaders.get(i3);
            if (modelLoader.handles(model) && (buildLoadData = modelLoader.buildLoadData(model, i, i2, options)) != null) {
                key = buildLoadData.sourceKey;
                arrayList.add(buildLoadData.fetcher);
            }
        }
        if (arrayList.isEmpty() || key == null) {
            return null;
        }
        return new ModelLoader.LoadData<>(key, new MultiFetcher(arrayList, this.exceptionListPool));
    }

    @Override // p477jc.glide.load.model.ModelLoader
    public boolean handles(@AbstractC0208af Model model) {
        for (ModelLoader<Model, Data> modelLoader : this.modelLoaders) {
            if (modelLoader.handles(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.modelLoaders.toArray()) + '}';
    }

    /* renamed from: jc.glide.load.model.MultiModelLoader$MultiFetcher */
    /* loaded from: classes.dex */
    static class MultiFetcher<Data> implements DataFetcher<Data>, DataFetcher.DataCallback<Data> {
        private DataFetcher.DataCallback<? super Data> callback;
        private int currentIndex = 0;
        @AbstractC0209ag
        private List<Throwable> exceptions;
        private final List<DataFetcher<Data>> fetchers;
        private Priority priority;
        private final Pools.Pool<List<Throwable>> throwableListPool;

        MultiFetcher(@AbstractC0208af List<DataFetcher<Data>> list, @AbstractC0208af Pools.Pool<List<Throwable>> pool) {
            this.throwableListPool = pool;
            Preconditions.checkNotEmpty(list);
            this.fetchers = list;
        }

        @Override // p477jc.glide.load.data.DataFetcher
        public void loadData(@AbstractC0208af Priority priority, @AbstractC0208af DataFetcher.DataCallback<? super Data> dataCallback) {
            this.priority = priority;
            this.callback = dataCallback;
            this.exceptions = this.throwableListPool.acquire();
            this.fetchers.get(this.currentIndex).loadData(priority, this);
        }

        @Override // p477jc.glide.load.data.DataFetcher
        public void cleanup() {
            List<Throwable> list = this.exceptions;
            if (list != null) {
                this.throwableListPool.release(list);
            }
            this.exceptions = null;
            for (DataFetcher<Data> dataFetcher : this.fetchers) {
                dataFetcher.cleanup();
            }
        }

        @Override // p477jc.glide.load.data.DataFetcher
        public void cancel() {
            for (DataFetcher<Data> dataFetcher : this.fetchers) {
                dataFetcher.cancel();
            }
        }

        @Override // p477jc.glide.load.data.DataFetcher
        @AbstractC0208af
        public Class<Data> getDataClass() {
            return this.fetchers.get(0).getDataClass();
        }

        @Override // p477jc.glide.load.data.DataFetcher
        @AbstractC0208af
        public DataSource getDataSource() {
            return this.fetchers.get(0).getDataSource();
        }

        @Override // p477jc.glide.load.data.DataFetcher.DataCallback
        public void onDataReady(@AbstractC0209ag Data data) {
            if (data != null) {
                this.callback.onDataReady(data);
            } else {
                startNextOrFail();
            }
        }

        @Override // p477jc.glide.load.data.DataFetcher.DataCallback
        public void onLoadFailed(@AbstractC0208af Exception exc) {
            ((List) Preconditions.checkNotNull(this.exceptions)).add(exc);
            startNextOrFail();
        }

        private void startNextOrFail() {
            if (this.currentIndex < this.fetchers.size() - 1) {
                this.currentIndex++;
                loadData(this.priority, this.callback);
                return;
            }
            Preconditions.checkNotNull(this.exceptions);
            this.callback.onLoadFailed(new GlideException("Fetch failed", new ArrayList(this.exceptions)));
        }
    }
}
