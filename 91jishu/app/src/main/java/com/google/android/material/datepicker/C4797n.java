package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C0760l;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.google.android.material.datepicker.n */
/* loaded from: classes.dex */
class C4797n extends LinearLayoutManager {

    /* renamed from: com.google.android.material.datepicker.n$a */
    /* loaded from: classes.dex */
    class C4798a extends C0760l {
        C4798a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0760l
        /* renamed from: v */
        protected float mo9684v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4797n(Context context, int i, boolean z) {
        super(context, i, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo5317T1(RecyclerView recyclerView, RecyclerView.C0669a0 c0669a0, int i) {
        C4798a c4798a = new C4798a(recyclerView.getContext());
        c4798a.m23461p(i);
        m23636U1(c4798a);
    }
}
