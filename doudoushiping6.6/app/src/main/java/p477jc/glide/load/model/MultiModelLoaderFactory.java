package p477jc.glide.load.model;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0225au;
import android.support.p019v4.util.Pools;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p477jc.glide.Registry;
import p477jc.glide.load.Options;
import p477jc.glide.load.model.ModelLoader;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.model.MultiModelLoaderFactory */
/* loaded from: classes.dex */
public class MultiModelLoaderFactory {
    private static final Factory DEFAULT_FACTORY = new Factory();
    private static final ModelLoader<Object, Object> EMPTY_MODEL_LOADER = new EmptyModelLoader();
    private final Set<Entry<?, ?>> alreadyUsedEntries;
    private final List<Entry<?, ?>> entries;
    private final Factory factory;
    private final Pools.Pool<List<Throwable>> throwableListPool;

    public MultiModelLoaderFactory(@AbstractC0208af Pools.Pool<List<Throwable>> pool) {
        this(pool, DEFAULT_FACTORY);
    }

    @AbstractC0225au
    MultiModelLoaderFactory(@AbstractC0208af Pools.Pool<List<Throwable>> pool, @AbstractC0208af Factory factory) {
        this.entries = new ArrayList();
        this.alreadyUsedEntries = new HashSet();
        this.throwableListPool = pool;
        this.factory = factory;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <Model, Data> void append(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2, @AbstractC0208af ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        add(cls, cls2, modelLoaderFactory, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized <Model, Data> void prepend(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2, @AbstractC0208af ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        add(cls, cls2, modelLoaderFactory, false);
    }

    private <Model, Data> void add(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2, @AbstractC0208af ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory, boolean z) {
        Entry<?, ?> entry = new Entry<>(cls, cls2, modelLoaderFactory);
        List<Entry<?, ?>> list = this.entries;
        list.add(z ? list.size() : 0, entry);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    public synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> replace(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2, @AbstractC0208af ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
        List<ModelLoaderFactory<? extends Model, ? extends Data>> remove;
        remove = remove(cls, cls2);
        append(cls, cls2, modelLoaderFactory);
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    public synchronized <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> remove(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<Entry<?, ?>> it2 = this.entries.iterator();
        while (it2.hasNext()) {
            Entry<?, ?> next = it2.next();
            if (next.handles(cls, cls2)) {
                it2.remove();
                arrayList.add(getFactory(next));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    public synchronized <Model> List<ModelLoader<Model, ?>> build(@AbstractC0208af Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Entry<?, ?> entry : this.entries) {
                if (!this.alreadyUsedEntries.contains(entry) && entry.handles(cls)) {
                    this.alreadyUsedEntries.add(entry);
                    arrayList.add(build(entry));
                    this.alreadyUsedEntries.remove(entry);
                }
            }
        } finally {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    public synchronized List<Class<?>> getDataClasses(@AbstractC0208af Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (Entry<?, ?> entry : this.entries) {
            if (!arrayList.contains(entry.dataClass) && entry.handles(cls)) {
                arrayList.add(entry.dataClass);
            }
        }
        return arrayList;
    }

    @AbstractC0208af
    public synchronized <Model, Data> ModelLoader<Model, Data> build(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (Entry<?, ?> entry : this.entries) {
                if (this.alreadyUsedEntries.contains(entry)) {
                    z = true;
                } else if (entry.handles(cls, cls2)) {
                    this.alreadyUsedEntries.add(entry);
                    arrayList.add(build(entry));
                    this.alreadyUsedEntries.remove(entry);
                }
            }
            if (arrayList.size() > 1) {
                return this.factory.build(arrayList, this.throwableListPool);
            } else if (arrayList.size() == 1) {
                return (ModelLoader) arrayList.get(0);
            } else if (z) {
                return emptyModelLoader();
            } else {
                throw new Registry.NoModelLoaderAvailableException(cls, cls2);
            }
        } finally {
        }
    }

    @AbstractC0208af
    private <Model, Data> ModelLoaderFactory<Model, Data> getFactory(@AbstractC0208af Entry<?, ?> entry) {
        return (ModelLoaderFactory<Model, Data>) entry.factory;
    }

    @AbstractC0208af
    private <Model, Data> ModelLoader<Model, Data> build(@AbstractC0208af Entry<?, ?> entry) {
        return (ModelLoader) Preconditions.checkNotNull(entry.factory.build(this));
    }

    @AbstractC0208af
    private static <Model, Data> ModelLoader<Model, Data> emptyModelLoader() {
        return (ModelLoader<Model, Data>) EMPTY_MODEL_LOADER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.glide.load.model.MultiModelLoaderFactory$Entry */
    /* loaded from: classes.dex */
    public static class Entry<Model, Data> {
        final Class<Data> dataClass;
        final ModelLoaderFactory<? extends Model, ? extends Data> factory;
        private final Class<Model> modelClass;

        public Entry(@AbstractC0208af Class<Model> cls, @AbstractC0208af Class<Data> cls2, @AbstractC0208af ModelLoaderFactory<? extends Model, ? extends Data> modelLoaderFactory) {
            this.modelClass = cls;
            this.dataClass = cls2;
            this.factory = modelLoaderFactory;
        }

        public boolean handles(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2) {
            return handles(cls) && this.dataClass.isAssignableFrom(cls2);
        }

        public boolean handles(@AbstractC0208af Class<?> cls) {
            return this.modelClass.isAssignableFrom(cls);
        }
    }

    /* renamed from: jc.glide.load.model.MultiModelLoaderFactory$Factory */
    /* loaded from: classes.dex */
    static class Factory {
        Factory() {
        }

        @AbstractC0208af
        public <Model, Data> MultiModelLoader<Model, Data> build(@AbstractC0208af List<ModelLoader<Model, Data>> list, @AbstractC0208af Pools.Pool<List<Throwable>> pool) {
            return new MultiModelLoader<>(list, pool);
        }
    }

    /* renamed from: jc.glide.load.model.MultiModelLoaderFactory$EmptyModelLoader */
    /* loaded from: classes.dex */
    private static class EmptyModelLoader implements ModelLoader<Object, Object> {
        @Override // p477jc.glide.load.model.ModelLoader
        @AbstractC0209ag
        public ModelLoader.LoadData<Object> buildLoadData(@AbstractC0208af Object obj, int i, int i2, @AbstractC0208af Options options) {
            return null;
        }

        @Override // p477jc.glide.load.model.ModelLoader
        public boolean handles(@AbstractC0208af Object obj) {
            return false;
        }

        EmptyModelLoader() {
        }
    }
}
