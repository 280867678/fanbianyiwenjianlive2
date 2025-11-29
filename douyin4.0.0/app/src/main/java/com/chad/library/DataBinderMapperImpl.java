package com.chad.library;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.chad.library.b */
/* loaded from: classes.dex */
public class DataBinderMapperImpl extends DataBinderMapper {

    /* renamed from: a */
    private static final SparseIntArray f14563a = new SparseIntArray(0);

    /* renamed from: a */
    public ViewDataBinding m26830a(DataBindingComponent dataBindingComponent, View view, int i) {
        if (f14563a.get(i) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    /* renamed from: a */
    public ViewDataBinding m26829a(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || f14563a.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    /* renamed from: a */
    public int m26828a(String str) {
        Integer num;
        if (str == null || (num = C2346b.f14565a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: a */
    public String m26831a(int i) {
        return C2345a.f14564a.get(i);
    }

    /* renamed from: a */
    public List<DataBinderMapper> m26832a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    /* compiled from: DataBinderMapperImpl.java */
    /* renamed from: com.chad.library.b$a */
    /* loaded from: classes.dex */
    private static class C2345a {

        /* renamed from: a */
        static final SparseArray<String> f14564a = new SparseArray<>(1);

        private C2345a() {
        }

        static {
            f14564a.put(0, "_all");
        }
    }

    /* compiled from: DataBinderMapperImpl.java */
    /* renamed from: com.chad.library.b$b */
    /* loaded from: classes.dex */
    private static class C2346b {

        /* renamed from: a */
        static final HashMap<String, Integer> f14565a = new HashMap<>(0);

        private C2346b() {
        }
    }
}
