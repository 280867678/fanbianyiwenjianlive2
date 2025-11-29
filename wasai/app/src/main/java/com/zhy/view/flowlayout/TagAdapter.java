package com.zhy.view.flowlayout;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.List;

/* renamed from: com.zhy.view.flowlayout.c */
/* loaded from: classes2.dex */
public abstract class TagAdapter<T> {

    /* renamed from: a */
    private List<T> f26208a;

    /* renamed from: b */
    private AbstractC6824a f26209b;
    @Deprecated

    /* renamed from: c */
    private HashSet<Integer> f26210c = new HashSet<>();

    /* compiled from: TagAdapter.java */
    /* renamed from: com.zhy.view.flowlayout.c$a */
    /* loaded from: classes2.dex */
    interface AbstractC6824a {
    }

    /* renamed from: a */
    public abstract View mo328a(FlowLayout aVar, int i, T t);

    /* renamed from: a */
    public boolean m329a(int i, T t) {
        return false;
    }

    public TagAdapter(List<T> list) {
        this.f26208a = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m327a(AbstractC6824a aVar) {
        this.f26209b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    /* renamed from: a */
    public HashSet<Integer> m332a() {
        return this.f26210c;
    }

    /* renamed from: b */
    public int m326b() {
        List<T> list = this.f26208a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public T m331a(int i) {
        return this.f26208a.get(i);
    }

    /* renamed from: a */
    public void m330a(int i, View view) {
        Log.d("zhy", "onSelected " + i);
    }

    /* renamed from: b */
    public void m325b(int i, View view) {
        Log.d("zhy", "unSelected " + i);
    }
}
