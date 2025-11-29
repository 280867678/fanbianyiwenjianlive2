package com.beloo.widget.chipslayoutmanager;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.p117b.ICanvas;
import com.beloo.widget.chipslayoutmanager.p117b.IStateFactory;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.beloo.widget.chipslayoutmanager.c */
/* loaded from: classes.dex */
public class DisappearingViewsManager implements IDisappearingViewsManager {

    /* renamed from: a */
    private ICanvas f10345a;

    /* renamed from: b */
    private ChildViewsIterable f10346b;

    /* renamed from: c */
    private IStateFactory f10347c;

    /* renamed from: d */
    private int f10348d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DisappearingViewsManager(ICanvas gVar, ChildViewsIterable bVar, IStateFactory mVar) {
        this.f10345a = gVar;
        this.f10346b = bVar;
        this.f10347c = mVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DisappearingViewsManager.java */
    /* renamed from: com.beloo.widget.chipslayoutmanager.c$a */
    /* loaded from: classes.dex */
    public class C1576a {

        /* renamed from: b */
        private SparseArray<View> f10350b = new SparseArray<>();

        /* renamed from: c */
        private SparseArray<View> f10351c = new SparseArray<>();

        C1576a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public int m28210a() {
            return this.f10350b.size() + this.f10351c.size();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public SparseArray<View> m28203b() {
            return this.f10350b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public SparseArray<View> m28201c() {
            return this.f10351c;
        }
    }

    @Override // com.beloo.widget.chipslayoutmanager.IDisappearingViewsManager
    /* renamed from: a */
    public C1576a mo28138a(RecyclerView.C0822m mVar) {
        List<RecyclerView.AbstractC0832u> c = mVar.m32678c();
        C1576a aVar = new C1576a();
        for (RecyclerView.AbstractC0832u uVar : c) {
            View view = uVar.f6243a;
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            if (!layoutParams.m32852e()) {
                if (layoutParams.m32848i() < this.f10345a.mo28302k().intValue()) {
                    aVar.f10350b.put(layoutParams.m32848i(), view);
                } else if (layoutParams.m32848i() > this.f10345a.mo28301l().intValue()) {
                    aVar.f10351c.put(layoutParams.m32848i(), view);
                }
            }
        }
        return aVar;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IDisappearingViewsManager
    /* renamed from: b */
    public int mo28136b(RecyclerView.C0822m mVar) {
        int b;
        Integer num = Integer.MAX_VALUE;
        Integer num2 = Integer.MIN_VALUE;
        Iterator<View> it = this.f10346b.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) next.getLayoutParams();
            if (!layoutParams.m32852e() && ((b = mVar.m32683b(layoutParams.m32849h())) < this.f10345a.mo28302k().intValue() || b > this.f10345a.mo28301l().intValue())) {
                z = true;
            }
            if (layoutParams.m32852e() || z) {
                this.f10348d++;
                num = Integer.valueOf(Math.min(num.intValue(), this.f10347c.mo28285a(next)));
                num2 = Integer.valueOf(Math.max(num2.intValue(), this.f10347c.mo28281b(next)));
            }
        }
        if (num.intValue() != Integer.MAX_VALUE) {
            return num2.intValue() - num.intValue();
        }
        return 0;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IDisappearingViewsManager
    /* renamed from: a */
    public int mo28139a() {
        return this.f10348d;
    }

    @Override // com.beloo.widget.chipslayoutmanager.IDisappearingViewsManager
    /* renamed from: b */
    public void mo28137b() {
        this.f10348d = 0;
    }
}
