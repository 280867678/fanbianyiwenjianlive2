package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ResourceDecoderRegistry {

    /* renamed from: a */
    public final List<String> f12163a = new ArrayList();

    /* renamed from: b */
    public final Map<String, List<Entry<?, ?>>> f12164b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Entry<T, R> {

        /* renamed from: a */
        public final Class<T> f12165a;

        /* renamed from: b */
        public final Class<R> f12166b;

        /* renamed from: c */
        public final ResourceDecoder<T, R> f12167c;

        public Entry(@NonNull Class<T> cls, @NonNull Class<R> cls2, ResourceDecoder<T, R> resourceDecoder) {
            this.f12165a = cls;
            this.f12166b = cls2;
            this.f12167c = resourceDecoder;
        }

        /* renamed from: a */
        public boolean m32278a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f12165a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f12166b);
        }
    }

    /* renamed from: a */
    public synchronized void m32280a(@NonNull List<String> list) {
        ArrayList<String> arrayList = new ArrayList(this.f12163a);
        this.f12163a.clear();
        for (String str : list) {
            this.f12163a.add(str);
        }
        for (String str2 : arrayList) {
            if (!list.contains(str2)) {
                this.f12163a.add(str2);
            }
        }
    }

    @NonNull
    /* renamed from: b */
    public synchronized <T, R> List<Class<R>> m32279b(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f12163a) {
            List<Entry<?, ?>> list = this.f12164b.get(str);
            if (list != null) {
                for (Entry<?, ?> entry : list) {
                    if (entry.m32278a(cls, cls2) && !arrayList.contains(entry.f12166b)) {
                        arrayList.add(entry.f12166b);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: a */
    public synchronized <T, R> List<ResourceDecoder<T, R>> m32283a(@NonNull Class<T> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f12163a) {
            List<Entry<?, ?>> list = this.f12164b.get(str);
            if (list != null) {
                for (Entry<?, ?> entry : list) {
                    if (entry.m32278a(cls, cls2)) {
                        arrayList.add(entry.f12167c);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized <T, R> void m32281a(@NonNull String str, @NonNull ResourceDecoder<T, R> resourceDecoder, @NonNull Class<T> cls, @NonNull Class<R> cls2) {
        m32282a(str).add(new Entry<>(cls, cls2, resourceDecoder));
    }

    @NonNull
    /* renamed from: a */
    public final synchronized List<Entry<?, ?>> m32282a(@NonNull String str) {
        List<Entry<?, ?>> list;
        if (!this.f12163a.contains(str)) {
            this.f12163a.add(str);
        }
        list = this.f12164b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f12164b.put(str, list);
        }
        return list;
    }
}
