package com.android.databinding.library.baseAdapters;

import android.databinding.AbstractC0177j;
import android.databinding.DataBindingComponent;
import android.databinding.ViewDataBinding;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class DataBinderMapperImpl extends AbstractC0177j {

    /* renamed from: a */
    private static final SparseIntArray f9249a = new SparseIntArray(0);

    @Override // android.databinding.AbstractC0177j
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        if (f9249a.get(i) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // android.databinding.AbstractC0177j
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || f9249a.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // android.databinding.AbstractC0177j
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = C3089b.f9251a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // android.databinding.AbstractC0177j
    public String convertBrIdToString(int i) {
        return C3088a.f9250a.get(i);
    }

    @Override // android.databinding.AbstractC0177j
    public List<AbstractC0177j> collectDependencies() {
        return new ArrayList(0);
    }

    /* renamed from: com.android.databinding.library.baseAdapters.DataBinderMapperImpl$a */
    /* loaded from: classes2.dex */
    private static class C3088a {

        /* renamed from: a */
        static final SparseArray<String> f9250a = new SparseArray<>(2);

        private C3088a() {
        }

        static {
            f9250a.put(0, "_all");
        }
    }

    /* renamed from: com.android.databinding.library.baseAdapters.DataBinderMapperImpl$b */
    /* loaded from: classes2.dex */
    private static class C3089b {

        /* renamed from: a */
        static final HashMap<String, Integer> f9251a = new HashMap<>(0);

        private C3089b() {
        }
    }
}
