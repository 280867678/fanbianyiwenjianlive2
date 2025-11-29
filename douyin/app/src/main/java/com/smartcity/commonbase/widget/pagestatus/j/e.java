package com.smartcity.commonbase.widget.pagestatus.j;

import android.view.View;
import android.view.ViewGroup;
import com.smartcity.commonbase.widget.pagestatus.d;
import com.smartcity.commonbase.widget.pagestatus.i;

/* compiled from: ViewGroupViewStatusImp.java */
/* loaded from: classes2.dex */
public abstract class e implements f {
    private static final String h = "ViewGroupViewStatusImp";

    /* renamed from: b  reason: collision with root package name */
    protected View f9602b;

    /* renamed from: c  reason: collision with root package name */
    protected View f9603c;

    /* renamed from: d  reason: collision with root package name */
    protected View f9604d;
    private int e = -1;
    private int f = -1;
    private Runnable g = null;

    /* compiled from: ViewGroupViewStatusImp.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        final /* synthetic */ View o0;
        final /* synthetic */ View p0;

        a(View view, View view2) {
            this.o0 = view;
            this.p0 = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = e.this;
            if (eVar.f9602b == this.o0) {
                if (eVar.e == -1) {
                    int[] b2 = i.b(this.p0);
                    e.this.e = b2[0];
                    e.this.f = b2[1];
                }
                int width = this.o0.getWidth();
                int height = this.o0.getHeight();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.o0.getLayoutParams();
                marginLayoutParams.setMargins((e.this.e - width) / 2, (e.this.f - height) / 2, 0, 0);
                e.this.a(marginLayoutParams);
                this.o0.setTag(f.f9605a);
                View view = this.o0;
                view.setLayoutParams(view.getLayoutParams());
                this.o0.setVisibility(0);
            }
        }
    }

    protected abstract void a(ViewGroup.LayoutParams layoutParams);

    @Override // com.smartcity.commonbase.widget.pagestatus.j.f
    public void a(View view, View view2, d dVar) {
        this.f9602b = view2;
        this.f9603c = view;
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        View view3 = this.f9604d;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        this.f9604d = view2;
        if (view2.getTag() == null) {
            if (dVar.k) {
                this.g = new a(view2, view);
                view2.post(this.g);
            } else {
                view2.setPadding(dVar.f9596a, dVar.f9597b, dVar.f9598c, dVar.f9599d);
            }
            if (view2.getId() == -1) {
                view2.setId(View.generateViewId());
            }
            if (view2.getParent() == null) {
                viewGroup.addView(view2);
            }
            a(view);
            return;
        }
        this.f9604d = view2;
        view2.setVisibility(0);
        a(view);
    }

    public void a(View view) {
        view.setVisibility(4);
    }

    @Override // com.smartcity.commonbase.widget.pagestatus.j.f
    public void a() {
        this.f9603c.setVisibility(0);
        this.f9602b.removeCallbacks(this.g);
        this.f9602b.setVisibility(8);
    }
}
