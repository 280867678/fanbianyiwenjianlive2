package com.beloo.widget.chipslayoutmanager;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p.g;
import com.beloo.widget.chipslayoutmanager.p.m;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DisappearingViewsManager.java */
/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: a  reason: collision with root package name */
    private g f3245a;

    /* renamed from: b  reason: collision with root package name */
    private b f3246b;

    /* renamed from: c  reason: collision with root package name */
    private m f3247c;

    /* renamed from: d  reason: collision with root package name */
    private int f3248d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DisappearingViewsManager.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        private SparseArray<View> f3249a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        private SparseArray<View> f3250b = new SparseArray<>();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int c() {
            return this.f3249a.size() + this.f3250b.size();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public SparseArray<View> a() {
            return this.f3249a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public SparseArray<View> b() {
            return this.f3250b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(g gVar, b bVar, m mVar) {
        this.f3245a = gVar;
        this.f3246b = bVar;
        this.f3247c = mVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.g
    public int a(RecyclerView.s sVar) {
        int a2;
        Integer num = Integer.MAX_VALUE;
        Integer num2 = Integer.MIN_VALUE;
        Iterator<View> it = this.f3246b.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) next.getLayoutParams();
            if (!layoutParams.g() && ((a2 = sVar.a(layoutParams.d())) < this.f3245a.g().intValue() || a2 > this.f3245a.m().intValue())) {
                z = true;
            }
            if (layoutParams.g() || z) {
                this.f3248d++;
                num = Integer.valueOf(Math.min(num.intValue(), this.f3247c.b(next)));
                num2 = Integer.valueOf(Math.max(num2.intValue(), this.f3247c.a(next)));
            }
        }
        if (num.intValue() != Integer.MAX_VALUE) {
            return num2.intValue() - num.intValue();
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.g
    public a b(RecyclerView.s sVar) {
        List<RecyclerView.a0> f = sVar.f();
        a aVar = new a();
        for (RecyclerView.a0 a0Var : f) {
            View view = a0Var.itemView;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (!layoutParams.g()) {
                if (layoutParams.c() < this.f3245a.g().intValue()) {
                    aVar.f3249a.put(layoutParams.c(), view);
                } else if (layoutParams.c() > this.f3245a.m().intValue()) {
                    aVar.f3250b.put(layoutParams.c(), view);
                }
            }
        }
        return aVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.g
    public int b() {
        return this.f3248d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.g
    public void a() {
        this.f3248d = 0;
    }
}
