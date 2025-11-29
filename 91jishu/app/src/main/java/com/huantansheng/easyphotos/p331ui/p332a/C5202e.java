package com.huantansheng.easyphotos.p331ui.p332a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5116d;
import com.huantansheng.easyphotos.models.puzzle.SquarePuzzleView;
import com.huantansheng.easyphotos.models.puzzle.p328i.p329a.AbstractC5133a;
import com.huantansheng.easyphotos.models.puzzle.p328i.p330b.AbstractC5142e;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;

/* renamed from: com.huantansheng.easyphotos.ui.a.e */
/* loaded from: classes.dex */
public class C5202e extends RecyclerView.AbstractC0679h<C5205c> {

    /* renamed from: b */
    private AbstractC5204b f20204b;

    /* renamed from: a */
    private List<AbstractC5116d> f20203a = new ArrayList();

    /* renamed from: c */
    private int f20205c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.e$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5203a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20206a;

        /* renamed from: b */
        final /* synthetic */ AbstractC5116d f20207b;

        View$OnClickListenerC5203a(int i, AbstractC5116d abstractC5116d) {
            this.f20206a = i;
            this.f20207b = abstractC5116d;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            if (C5202e.this.f20205c == this.f20206a || C5202e.this.f20204b == null) {
                return;
            }
            AbstractC5116d abstractC5116d = this.f20207b;
            int i2 = 0;
            if (abstractC5116d instanceof AbstractC5133a) {
                i = ((AbstractC5133a) abstractC5116d).m8140v();
            } else if (abstractC5116d instanceof AbstractC5142e) {
                i2 = 1;
                i = ((AbstractC5142e) abstractC5116d).m8137x();
            } else {
                i = 0;
            }
            C5202e.this.f20205c = this.f20206a;
            C5202e.this.f20204b.mo7927K(i2, i);
            C5202e.this.notifyDataSetChanged();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC5204b {
        /* renamed from: K */
        void mo7927K(int i, int i2);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.e$c */
    /* loaded from: classes.dex */
    public static class C5205c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        SquarePuzzleView f20209a;

        /* renamed from: b */
        View f20210b;

        public C5205c(View view) {
            super(view);
            this.f20209a = (SquarePuzzleView) view.findViewById(C3108f.f12902W);
            this.f20210b = view.findViewById(C3108f.f12896Q);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: d */
    public void onBindViewHolder(C5205c c5205c, int i) {
        AbstractC5116d abstractC5116d = this.f20203a.get(i);
        if (this.f20205c == i) {
            c5205c.f20210b.setVisibility(0);
        } else {
            c5205c.f20210b.setVisibility(8);
        }
        c5205c.f20209a.setNeedDrawLine(true);
        c5205c.f20209a.setNeedDrawOuterLine(true);
        c5205c.f20209a.setTouchEnable(false);
        c5205c.f20209a.setPuzzleLayout(abstractC5116d);
        c5205c.itemView.setOnClickListener(new View$OnClickListenerC5203a(i, abstractC5116d));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: e */
    public C5205c mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5205c(LayoutInflater.from(viewGroup.getContext()).inflate(C3110h.f12967l, viewGroup, false));
    }

    /* renamed from: f */
    public void m7929f(List<AbstractC5116d> list) {
        this.f20203a = list;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void m7928g(AbstractC5204b abstractC5204b) {
        this.f20204b = abstractC5204b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        List<AbstractC5116d> list = this.f20203a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
