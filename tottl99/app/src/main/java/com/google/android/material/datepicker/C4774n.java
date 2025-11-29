package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C0743l;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: com.google.android.material.datepicker.n */
/* loaded from: classes.dex */
class C4774n extends LinearLayoutManager {

    /* renamed from: com.google.android.material.datepicker.n$a */
    /* loaded from: classes.dex */
    class C4775a extends C0743l {
        C4775a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C0743l
        /* renamed from: v */
        protected float mo4525v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4774n(Context context, int i, boolean z) {
        super(context, i, z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /* renamed from: T1 */
    public void mo3702T1(RecyclerView recyclerView, RecyclerView.C0652a0 c0652a0, int i) {
        C4775a c4775a = new C4775a(recyclerView.getContext());
        c4775a.mo4271p(i);
        mo3958U1(c4775a);
    }
}
