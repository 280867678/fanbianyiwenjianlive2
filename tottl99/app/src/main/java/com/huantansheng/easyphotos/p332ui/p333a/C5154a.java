package com.huantansheng.easyphotos.p332ui.p333a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.p224n.p225a.C3100b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3105b;
import p063c.p219j.p220a.p232p.C3114a;

/* renamed from: com.huantansheng.easyphotos.ui.a.a */
/* loaded from: classes.dex */
public class C5154a extends RecyclerView.AbstractC0662h {

    /* renamed from: a */
    private ArrayList<Object> f20131a;

    /* renamed from: b */
    private LayoutInflater f20132b;

    /* renamed from: c */
    private int f20133c;

    /* renamed from: d */
    private AbstractC5157c f20134d;

    /* renamed from: e */
    private int f20135e = 0;

    /* renamed from: f */
    private int f20136f = 0;

    /* renamed from: g */
    private boolean f20137g = false;

    /* renamed from: com.huantansheng.easyphotos.ui.a.a$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5155a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20138a;

        View$OnClickListenerC5155a(int i) {
            this.f20138a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.f20138a;
            if (C3114a.m14764b() && this.f20138a > C5154a.this.f20135e) {
                i--;
            }
            int i2 = C5154a.this.f20133c;
            C5154a.this.f20133c = this.f20138a;
            C5154a.this.notifyItemChanged(i2);
            C5154a.this.notifyItemChanged(this.f20138a);
            C5154a.this.f20134d.mo18688Q(this.f20138a, i);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.a$b */
    /* loaded from: classes.dex */
    public class C5156b extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        ImageView f20140a;

        /* renamed from: b */
        TextView f20141b;

        /* renamed from: c */
        TextView f20142c;

        /* renamed from: d */
        ImageView f20143d;

        /* renamed from: e */
        ConstraintLayout f20144e;

        C5156b(View view) {
            super(view);
            this.f20140a = (ImageView) view.findViewById(C3090f.f12916i);
            this.f20141b = (TextView) view.findViewById(C3090f.f12911f0);
            this.f20142c = (TextView) view.findViewById(C3090f.f12913g0);
            this.f20143d = (ImageView) view.findViewById(C3090f.f12880G);
            this.f20144e = (ConstraintLayout) view.findViewById(C3090f.f12887N);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC5157c {
        /* renamed from: Q */
        void mo18688Q(int i, int i2);
    }

    public C5154a(Context context, ArrayList<Object> arrayList, int i, AbstractC5157c abstractC5157c) {
        this.f20131a = arrayList;
        this.f20132b = LayoutInflater.from(context);
        this.f20134d = abstractC5157c;
        this.f20133c = i;
    }

    /* renamed from: e */
    public void mo18725e() {
        this.f20137g = true;
        notifyDataSetChanged();
    }

    /* renamed from: f */
    public void mo18726f(int i) {
        int i2 = (!C3114a.m14764b() || i <= this.f20135e) ? i : i - 1;
        int i3 = this.f20133c;
        this.f20133c = i;
        notifyItemChanged(i3);
        notifyItemChanged(i);
        this.f20134d.mo18688Q(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        return this.f20131a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemViewType(int i) {
        Object obj = this.f20131a.get(i);
        return (obj == null || (obj instanceof WeakReference)) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public void onBindViewHolder(RecyclerView.AbstractC0658d0 abstractC0658d0, int i) {
        View view;
        ImageView imageView;
        int i2 = 0;
        if (abstractC0658d0 instanceof C5156b) {
            if (this.f20136f == 0) {
                this.f20136f = ((C5156b) abstractC0658d0).f20144e.getPaddingLeft();
            }
            if (i == getItemCount() - 1) {
                ConstraintLayout constraintLayout = ((C5156b) abstractC0658d0).f20144e;
                int i3 = this.f20136f;
                constraintLayout.setPadding(i3, i3, i3, i3);
            } else {
                ConstraintLayout constraintLayout2 = ((C5156b) abstractC0658d0).f20144e;
                int i4 = this.f20136f;
                constraintLayout2.setPadding(i4, i4, i4, 0);
            }
            C3105b c3105b = (C3105b) this.f20131a.get(i);
            C5156b c5156b = (C5156b) abstractC0658d0;
            C3114a.f13109A.mo6773c(c5156b.f20140a.getContext(), c3105b.f13085d, c5156b.f20140a);
            c5156b.f20141b.setText(c3105b.f13082a);
            c5156b.f20142c.setText(String.valueOf(c3105b.f13086e.size()));
            if (this.f20133c == i) {
                imageView = c5156b.f20143d;
            } else {
                imageView = c5156b.f20143d;
                i2 = 4;
            }
            imageView.setVisibility(i2);
            abstractC0658d0.itemView.setOnClickListener(new View$OnClickListenerC5155a(i));
        } else if (!(abstractC0658d0 instanceof C3100b)) {
        } else {
            if (this.f20137g) {
                C3100b c3100b = (C3100b) abstractC0658d0;
                c3100b.f13073a.removeAllViews();
                c3100b.f13073a.setVisibility(8);
                return;
            }
            this.f20135e = i;
            if (!C3114a.f13119j) {
                ((C3100b) abstractC0658d0).f13073a.setVisibility(8);
                return;
            }
            WeakReference weakReference = (WeakReference) this.f20131a.get(i);
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                return;
            }
            if (view.getParent() != null && (view.getParent() instanceof FrameLayout)) {
                ((FrameLayout) view.getParent()).removeAllViews();
            }
            C3100b c3100b2 = (C3100b) abstractC0658d0;
            c3100b2.f13073a.setVisibility(0);
            c3100b2.f13073a.removeAllViews();
            c3100b2.f13073a.addView(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0658d0 mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        return i != 0 ? new C5156b(this.f20132b.inflate(C3092h.f12958i, viewGroup, false)) : new C3100b(this.f20132b.inflate(C3092h.f12956g, viewGroup, false));
    }
}
