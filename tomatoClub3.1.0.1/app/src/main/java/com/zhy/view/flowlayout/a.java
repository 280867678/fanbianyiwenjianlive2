package com.zhy.view.flowlayout;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.List;

/* compiled from: TagAdapter.java */
/* loaded from: classes2.dex */
public abstract class a<T> {
    private List<T> a;
    private AbstractC0159a b;
    @Deprecated
    private HashSet<Integer> c = new HashSet<>();

    /* compiled from: TagAdapter.java */
    /* renamed from: com.zhy.view.flowlayout.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    interface AbstractC0159a {
        void a();
    }

    public a(List<T> list) {
        this.a = list;
    }

    public int a() {
        List<T> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public abstract View a(FlowLayout flowLayout, int i, T t);

    public boolean a(int i, T t) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public HashSet<Integer> b() {
        return this.c;
    }

    public void c() {
        AbstractC0159a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnDataChangedListener(AbstractC0159a aVar) {
        this.b = aVar;
    }

    public T a(int i) {
        return this.a.get(i);
    }

    public void b(int i, View view) {
        Log.d("zhy", "unSelected " + i);
    }

    public void a(int i, View view) {
        Log.d("zhy", "onSelected " + i);
    }
}
