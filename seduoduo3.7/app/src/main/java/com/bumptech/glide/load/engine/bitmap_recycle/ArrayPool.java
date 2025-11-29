package com.bumptech.glide.load.engine.bitmap_recycle;

/* loaded from: classes.dex */
public interface ArrayPool {
    /* renamed from: a */
    <T> T mo32795a(int i, Class<T> cls);

    /* renamed from: a */
    void mo32797a();

    /* renamed from: b */
    <T> T mo32787b(int i, Class<T> cls);

    <T> void put(T t);

    void trimMemory(int i);
}
