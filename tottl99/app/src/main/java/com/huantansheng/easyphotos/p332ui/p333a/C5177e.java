package com.huantansheng.easyphotos.p332ui.p333a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.models.puzzle.AbstractC5091d;
import com.huantansheng.easyphotos.models.puzzle.SquarePuzzleView;
import com.huantansheng.easyphotos.models.puzzle.p329i.p330a.AbstractC5108a;
import com.huantansheng.easyphotos.models.puzzle.p329i.p331b.AbstractC5117e;
import java.util.ArrayList;
import java.util.List;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;

/* renamed from: com.huantansheng.easyphotos.ui.a.e */
/* loaded from: classes.dex */
public class C5177e extends RecyclerView.AbstractC0662h<C5180c> {

    /* renamed from: b */
    private AbstractC5179b f20191b;

    /* renamed from: a */
    private List<AbstractC5091d> f20190a = new ArrayList();

    /* renamed from: c */
    private int f20192c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.e$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5178a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20193a;

        /* renamed from: b */
        final /* synthetic */ AbstractC5091d f20194b;

        View$OnClickListenerC5178a(int i, AbstractC5091d abstractC5091d) {
            this.f20193a = i;
            this.f20194b = abstractC5091d;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i;
            if (C5177e.this.f20192c == this.f20193a || C5177e.this.f20191b == null) {
                return;
            }
            AbstractC5091d abstractC5091d = this.f20194b;
            int i2 = 0;
            if (abstractC5091d instanceof AbstractC5108a) {
                i = ((AbstractC5108a) abstractC5091d).mo18646v();
            } else if (abstractC5091d instanceof AbstractC5117e) {
                i2 = 1;
                i = ((AbstractC5117e) abstractC5091d).mo18649x();
            } else {
                i = 0;
            }
            C5177e.this.f20192c = this.f20193a;
            C5177e.this.f20191b.mo18711K(i2, i);
            C5177e.this.notifyDataSetChanged();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC5179b {
        /* renamed from: K */
        void mo18711K(int i, int i2);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.e$c */
    /* loaded from: classes.dex */
    public static class C5180c extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        SquarePuzzleView f20196a;

        /* renamed from: b */
        View f20197b;

        public C5180c(View view) {
            super(view);
            this.f20196a = (SquarePuzzleView) view.findViewById(C3090f.f12896W);
            this.f20197b = view.findViewById(C3090f.f12890Q);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: d */
    public void onBindViewHolder(C5180c c5180c, int i) {
        AbstractC5091d abstractC5091d = this.f20190a.get(i);
        if (this.f20192c == i) {
            c5180c.f20197b.setVisibility(0);
        } else {
            c5180c.f20197b.setVisibility(8);
        }
        c5180c.f20196a.setNeedDrawLine(true);
        c5180c.f20196a.setNeedDrawOuterLine(true);
        c5180c.f20196a.setTouchEnable(false);
        c5180c.f20196a.setPuzzleLayout(abstractC5091d);
        c5180c.itemView.setOnClickListener(new View$OnClickListenerC5178a(i, abstractC5091d));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: e */
    public C5180c mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5180c(LayoutInflater.from(viewGroup.getContext()).inflate(C3092h.f12961l, viewGroup, false));
    }

    /* renamed from: f */
    public void mo18744f(List<AbstractC5091d> list) {
        this.f20190a = list;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void mo18745g(AbstractC5179b abstractC5179b) {
        this.f20191b = abstractC5179b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        List<AbstractC5091d> list = this.f20190a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
