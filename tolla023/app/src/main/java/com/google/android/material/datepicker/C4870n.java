package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C0767l;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.google.android.material.datepicker.n */
/* loaded from: classes.dex */
class C4870n extends LinearLayoutManager {

    /* renamed from: com.google.android.material.datepicker.n$a */
    /* loaded from: classes.dex */
    class C4871a extends C0767l {
        C4871a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0767l
        /* renamed from: v */
        protected float mo10594v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4870n(Context context, int i, boolean z) {
        super(context, i, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5448T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        C4871a c4871a = new C4871a(recyclerView.getContext());
        c4871a.m24495p(i);
        m24670U1(c4871a);
    }
}
