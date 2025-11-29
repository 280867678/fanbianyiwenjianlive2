package com.huantansheng.easyphotos.p336ui.p337a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5189d;
import com.huantansheng.easyphotos.models.puzzle.SquarePuzzleView;
import com.huantansheng.easyphotos.models.puzzle.p333i.p334a.AbstractC5206a;
import com.huantansheng.easyphotos.models.puzzle.p333i.p335b.AbstractC5215e;
import java.util.ArrayList;
import java.util.List;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;

/* renamed from: com.huantansheng.easyphotos.ui.a.e */
/* loaded from: classes.dex */
public class C5275e extends RecyclerView.AbstractC0679h<C5278c> {

    /* renamed from: b */
    private AbstractC5277b f20377b;

    /* renamed from: a */
    private List<AbstractC5189d> f20376a = new ArrayList();

    /* renamed from: c */
    private int f20378c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.e$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5276a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20379a;

        /* renamed from: b */
        final /* synthetic */ AbstractC5189d f20380b;

        View$OnClickListenerC5276a(int i, AbstractC5189d abstractC5189d) {
            this.f20379a = i;
            this.f20380b = abstractC5189d;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            if (C5275e.this.f20378c == this.f20379a || C5275e.this.f20377b == null) {
                return;
            }
            AbstractC5189d abstractC5189d = this.f20380b;
            int i2 = 0;
            if (abstractC5189d instanceof AbstractC5206a) {
                i = ((AbstractC5206a) abstractC5189d).m9050v();
            } else if (abstractC5189d instanceof AbstractC5215e) {
                i2 = 1;
                i = ((AbstractC5215e) abstractC5189d).m9047x();
            } else {
                i = 0;
            }
            C5275e.this.f20378c = this.f20379a;
            C5275e.this.f20377b.mo8837U(i2, i);
            C5275e.this.notifyDataSetChanged();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC5277b {
        /* renamed from: U */
        void mo8837U(int i, int i2);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.e$c */
    /* loaded from: classes.dex */
    public static class C5278c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        SquarePuzzleView f20382a;

        /* renamed from: b */
        View f20383b;

        public C5278c(View view) {
            super(view);
            this.f20382a = (SquarePuzzleView) view.findViewById(C3132f.f12930W);
            this.f20383b = view.findViewById(C3132f.f12924Q);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: d */
    public void onBindViewHolder(C5278c c5278c, int i) {
        AbstractC5189d abstractC5189d = this.f20376a.get(i);
        if (this.f20378c == i) {
            c5278c.f20383b.setVisibility(0);
        } else {
            c5278c.f20383b.setVisibility(8);
        }
        c5278c.f20382a.setNeedDrawLine(true);
        c5278c.f20382a.setNeedDrawOuterLine(true);
        c5278c.f20382a.setTouchEnable(false);
        c5278c.f20382a.setPuzzleLayout(abstractC5189d);
        c5278c.itemView.setOnClickListener(new View$OnClickListenerC5276a(i, abstractC5189d));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: e */
    public C5278c mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5278c(LayoutInflater.from(viewGroup.getContext()).inflate(C3134h.f12995l, viewGroup, false));
    }

    /* renamed from: f */
    public void m8839f(List<AbstractC5189d> list) {
        this.f20376a = list;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void m8838g(AbstractC5277b abstractC5277b) {
        this.f20377b = abstractC5277b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        List<AbstractC5189d> list = this.f20376a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
