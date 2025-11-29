package com.beloo.widget.chipslayoutmanager;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p124b.ICanvas;
import com.beloo.widget.chipslayoutmanager.p124b.IStateFactory;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.c */
/* loaded from: classes.dex */
public class DisappearingViewsManager implements IDisappearingViewsManager {

    /* renamed from: a */
    private ICanvas f11875a;

    /* renamed from: b */
    private ChildViewsIterable f11876b;

    /* renamed from: c */
    private IStateFactory f11877c;

    /* renamed from: d */
    private int f11878d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DisappearingViewsManager(ICanvas gVar, ChildViewsIterable bVar, IStateFactory mVar) {
        this.f11875a = gVar;
        this.f11876b = bVar;
        this.f11877c = mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DisappearingViewsManager.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.c$a */
    /* loaded from: classes.dex */
    public class C1788a {

        /* renamed from: b */
        private SparseArray<View> f11880b = new SparseArray<>();

        /* renamed from: c */
        private SparseArray<View> f11881c = new SparseArray<>();

        C1788a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m32059a() {
            return this.f11880b.size() + this.f11881c.size();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public SparseArray<View> m32052b() {
            return this.f11880b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public SparseArray<View> m32050c() {
            return this.f11881c;
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.IDisappearingViewsManager
    /* renamed from: a */
    public C1788a mo31987a(RecyclerView.C0949l lVar) {
        List<RecyclerView.AbstractC0959t> c = lVar.m36674c();
        C1788a aVar = new C1788a();
        for (RecyclerView.AbstractC0959t tVar : c) {
            View view = tVar.itemView;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (!layoutParams.m36731e()) {
                if (layoutParams.m36727i() < this.f11875a.mo32150k().intValue()) {
                    aVar.f11880b.put(layoutParams.m36727i(), view);
                } else if (layoutParams.m36727i() > this.f11875a.mo32149l().intValue()) {
                    aVar.f11881c.put(layoutParams.m36727i(), view);
                }
            }
        }
        return aVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IDisappearingViewsManager
    /* renamed from: b */
    public int mo31985b(RecyclerView.C0949l lVar) {
        int b;
        Integer num = Integer.MAX_VALUE;
        Integer num2 = Integer.MIN_VALUE;
        Iterator<View> it = this.f11876b.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) next.getLayoutParams();
            if (!layoutParams.m36731e() && ((b = lVar.m36679b(layoutParams.m36728h())) < this.f11875a.mo32150k().intValue() || b > this.f11875a.mo32149l().intValue())) {
                z = true;
            }
            if (layoutParams.m36731e() || z) {
                this.f11878d++;
                num = Integer.valueOf(Math.min(num.intValue(), this.f11877c.mo32133a(next)));
                num2 = Integer.valueOf(Math.max(num2.intValue(), this.f11877c.mo32129b(next)));
            }
        }
        if (num.intValue() != Integer.MAX_VALUE) {
            return num2.intValue() - num.intValue();
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IDisappearingViewsManager
    /* renamed from: a */
    public int mo31988a() {
        return this.f11878d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IDisappearingViewsManager
    /* renamed from: b */
    public void mo31986b() {
        this.f11878d = 0;
    }
}
