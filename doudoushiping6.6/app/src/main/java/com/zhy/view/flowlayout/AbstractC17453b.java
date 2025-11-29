package com.zhy.view.flowlayout;

import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.zhy.view.flowlayout.b */
/* loaded from: classes5.dex */
public abstract class AbstractC17453b<T> {

    /* renamed from: a */
    private AbstractC17454a f55583a;

    /* renamed from: b */
    private HashSet<Integer> f55584b = new HashSet<>();

    /* renamed from: e */
    public List<T> f55585e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.zhy.view.flowlayout.b$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17454a {
        /* renamed from: a */
        void mo18224a();
    }

    /* renamed from: a */
    public abstract View mo18231a(FlowLayout flowLayout, int i, T t);

    /* renamed from: a */
    public void mo18233a(int i, View view) {
    }

    /* renamed from: a */
    public boolean m18232a(int i, T t) {
        return false;
    }

    /* renamed from: b */
    public void mo18227b(int i, View view) {
    }

    public AbstractC17453b(List<T> list) {
        this.f55585e = list;
    }

    public AbstractC17453b(T[] tArr) {
        this.f55585e = new ArrayList(Arrays.asList(tArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnDataChangedListener(AbstractC17454a aVar) {
        this.f55583a = aVar;
    }

    /* renamed from: a */
    public void m18229a(int... iArr) {
        HashSet hashSet = new HashSet();
        for (int i : iArr) {
            hashSet.add(Integer.valueOf(i));
        }
        m18230a(hashSet);
    }

    /* renamed from: a */
    public void m18230a(Set<Integer> set) {
        this.f55584b.clear();
        if (set != null) {
            this.f55584b.addAll(set);
        }
        m18226c();
    }

    /* renamed from: a */
    public HashSet<Integer> m18235a() {
        return this.f55584b;
    }

    /* renamed from: b */
    public int m18228b() {
        List<T> list = this.f55585e;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: c */
    public void m18226c() {
        AbstractC17454a aVar = this.f55583a;
        if (aVar != null) {
            aVar.mo18224a();
        }
    }

    /* renamed from: d */
    public void m18225d() {
        this.f55585e.clear();
        m18226c();
    }

    /* renamed from: a */
    public T m18234a(int i) {
        return this.f55585e.get(i);
    }
}
