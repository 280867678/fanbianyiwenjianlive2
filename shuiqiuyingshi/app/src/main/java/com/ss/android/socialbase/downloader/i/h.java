package com.ss.android.socialbase.downloader.i;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* loaded from: classes6.dex */
public class h<K, T> extends LinkedHashMap<K, T> {

    /* renamed from: a  reason: collision with root package name */
    private int f4771a;

    public h() {
        this(4, 4);
    }

    public h(int i, int i2) {
        this(i, i2, true);
    }

    public h(int i, int i2, boolean z) {
        super(i, 0.75f, z);
        a(i2);
    }

    public void a(int i) {
        this.f4771a = i;
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<K, T> entry) {
        return size() > this.f4771a;
    }
}
