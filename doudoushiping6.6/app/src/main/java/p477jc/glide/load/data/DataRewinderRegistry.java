package p477jc.glide.load.data;

import android.support.annotation.AbstractC0208af;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p477jc.glide.load.data.DataRewinder;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.data.DataRewinderRegistry */
/* loaded from: classes.dex */
public class DataRewinderRegistry {
    private static final DataRewinder.Factory<?> DEFAULT_FACTORY = new DataRewinder.Factory<Object>() { // from class: jc.glide.load.data.DataRewinderRegistry.1
        @Override // p477jc.glide.load.data.DataRewinder.Factory
        @AbstractC0208af
        public DataRewinder<Object> build(@AbstractC0208af Object obj) {
            return new DefaultRewinder(obj);
        }

        @Override // p477jc.glide.load.data.DataRewinder.Factory
        @AbstractC0208af
        public Class<Object> getDataClass() {
            throw new UnsupportedOperationException("Not implemented");
        }
    };
    private final Map<Class<?>, DataRewinder.Factory<?>> rewinders = new HashMap();

    public synchronized void register(@AbstractC0208af DataRewinder.Factory<?> factory) {
        this.rewinders.put(factory.getDataClass(), factory);
    }

    @AbstractC0208af
    public synchronized <T> DataRewinder<T> build(@AbstractC0208af T t) {
        DataRewinder.Factory<?> factory;
        Preconditions.checkNotNull(t);
        factory = this.rewinders.get(t.getClass());
        if (factory == null) {
            Iterator<DataRewinder.Factory<?>> it2 = this.rewinders.values().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                DataRewinder.Factory<?> next = it2.next();
                if (next.getDataClass().isAssignableFrom(t.getClass())) {
                    factory = next;
                    break;
                }
            }
        }
        if (factory == null) {
            factory = DEFAULT_FACTORY;
        }
        return (DataRewinder<T>) factory.build(t);
    }

    /* renamed from: jc.glide.load.data.DataRewinderRegistry$DefaultRewinder */
    /* loaded from: classes.dex */
    private static final class DefaultRewinder implements DataRewinder<Object> {
        private final Object data;

        @Override // p477jc.glide.load.data.DataRewinder
        public void cleanup() {
        }

        DefaultRewinder(@AbstractC0208af Object obj) {
            this.data = obj;
        }

        @Override // p477jc.glide.load.data.DataRewinder
        @AbstractC0208af
        public Object rewindAndGet() {
            return this.data;
        }
    }
}
