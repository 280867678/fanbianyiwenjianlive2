package com.tomatolive.library;

import android.databinding.AbstractC0177j;
import android.databinding.DataBindingComponent;
import android.databinding.ViewDataBinding;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes5.dex */
public class DataBinderMapperImpl extends AbstractC0177j {

    /* renamed from: a */
    private static final SparseIntArray f48897a = new SparseIntArray(0);

    @Override // android.databinding.AbstractC0177j
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        if (f48897a.get(i) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // android.databinding.AbstractC0177j
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || f48897a.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // android.databinding.AbstractC0177j
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = C14374b.f48899a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // android.databinding.AbstractC0177j
    public String convertBrIdToString(int i) {
        return C14373a.f48898a.get(i);
    }

    @Override // android.databinding.AbstractC0177j
    public List<AbstractC0177j> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new com.android.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    /* renamed from: com.tomatolive.library.DataBinderMapperImpl$a */
    /* loaded from: classes5.dex */
    private static class C14373a {

        /* renamed from: a */
        static final SparseArray<String> f48898a = new SparseArray<>(2);

        private C14373a() {
        }

        static {
            f48898a.put(0, "_all");
        }
    }

    /* renamed from: com.tomatolive.library.DataBinderMapperImpl$b */
    /* loaded from: classes5.dex */
    private static class C14374b {

        /* renamed from: a */
        static final HashMap<String, Integer> f48899a = new HashMap<>(0);

        private C14374b() {
        }
    }
}
