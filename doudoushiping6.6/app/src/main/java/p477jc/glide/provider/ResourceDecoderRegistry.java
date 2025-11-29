package p477jc.glide.provider;

import android.support.annotation.AbstractC0208af;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p477jc.glide.load.ResourceDecoder;

/* renamed from: jc.glide.provider.ResourceDecoderRegistry */
/* loaded from: classes.dex */
public class ResourceDecoderRegistry {
    private final List<String> bucketPriorityList = new ArrayList();
    private final Map<String, List<Entry<?, ?>>> decoders = new HashMap();

    public synchronized void setBucketPriorityList(@AbstractC0208af List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.bucketPriorityList);
        this.bucketPriorityList.clear();
        this.bucketPriorityList.addAll(list);
        for (String str : arrayList) {
            if (!list.contains(str)) {
                this.bucketPriorityList.add(str);
            }
        }
    }

    @AbstractC0208af
    public synchronized <T, R> List<ResourceDecoder<T, R>> getDecoders(@AbstractC0208af Class<T> cls, @AbstractC0208af Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.bucketPriorityList) {
            List<Entry<?, ?>> list = this.decoders.get(str);
            if (list != null) {
                for (Entry<?, ?> entry : list) {
                    if (entry.handles(cls, cls2)) {
                        arrayList.add(entry.decoder);
                    }
                }
            }
        }
        return arrayList;
    }

    @AbstractC0208af
    public synchronized <T, R> List<Class<R>> getResourceClasses(@AbstractC0208af Class<T> cls, @AbstractC0208af Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.bucketPriorityList) {
            List<Entry<?, ?>> list = this.decoders.get(str);
            if (list != null) {
                for (Entry<?, ?> entry : list) {
                    if (entry.handles(cls, cls2) && !arrayList.contains(entry.resourceClass)) {
                        arrayList.add(entry.resourceClass);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> void append(@AbstractC0208af String str, @AbstractC0208af ResourceDecoder<T, R> resourceDecoder, @AbstractC0208af Class<T> cls, @AbstractC0208af Class<R> cls2) {
        getOrAddEntryList(str).add(new Entry<>(cls, cls2, resourceDecoder));
    }

    public synchronized <T, R> void prepend(@AbstractC0208af String str, @AbstractC0208af ResourceDecoder<T, R> resourceDecoder, @AbstractC0208af Class<T> cls, @AbstractC0208af Class<R> cls2) {
        getOrAddEntryList(str).add(0, new Entry<>(cls, cls2, resourceDecoder));
    }

    @AbstractC0208af
    private synchronized List<Entry<?, ?>> getOrAddEntryList(@AbstractC0208af String str) {
        List<Entry<?, ?>> list;
        if (!this.bucketPriorityList.contains(str)) {
            this.bucketPriorityList.add(str);
        }
        list = this.decoders.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.decoders.put(str, list);
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.glide.provider.ResourceDecoderRegistry$Entry */
    /* loaded from: classes.dex */
    public static class Entry<T, R> {
        private final Class<T> dataClass;
        final ResourceDecoder<T, R> decoder;
        final Class<R> resourceClass;

        public Entry(@AbstractC0208af Class<T> cls, @AbstractC0208af Class<R> cls2, ResourceDecoder<T, R> resourceDecoder) {
            this.dataClass = cls;
            this.resourceClass = cls2;
            this.decoder = resourceDecoder;
        }

        public boolean handles(@AbstractC0208af Class<?> cls, @AbstractC0208af Class<?> cls2) {
            return this.dataClass.isAssignableFrom(cls) && cls2.isAssignableFrom(this.resourceClass);
        }
    }
}
