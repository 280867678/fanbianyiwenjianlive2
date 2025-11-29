package com.huantansheng.easyphotos.p331ui.p332a;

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
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.p224n.p225a.C3118b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3123b;
import p063c.p219j.p220a.p232p.C3132a;

/* renamed from: com.huantansheng.easyphotos.ui.a.a */
/* loaded from: classes.dex */
public class C5179a extends RecyclerView.AbstractC0679h {

    /* renamed from: a */
    private ArrayList<Object> f20144a;

    /* renamed from: b */
    private LayoutInflater f20145b;

    /* renamed from: c */
    private int f20146c;

    /* renamed from: d */
    private AbstractC5182c f20147d;

    /* renamed from: e */
    private int f20148e = 0;

    /* renamed from: f */
    private int f20149f = 0;

    /* renamed from: g */
    private boolean f20150g = false;

    /* renamed from: com.huantansheng.easyphotos.ui.a.a$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5180a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20151a;

        View$OnClickListenerC5180a(int i) {
            this.f20151a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.f20151a;
            if (C3132a.m15000b() && this.f20151a > C5179a.this.f20148e) {
                i--;
            }
            int i2 = C5179a.this.f20146c;
            C5179a.this.f20146c = this.f20151a;
            C5179a.this.notifyItemChanged(i2);
            C5179a.this.notifyItemChanged(this.f20151a);
            C5179a.this.f20147d.mo7961Q(this.f20151a, i);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.a$b */
    /* loaded from: classes.dex */
    public class C5181b extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        ImageView f20153a;

        /* renamed from: b */
        TextView f20154b;

        /* renamed from: c */
        TextView f20155c;

        /* renamed from: d */
        ImageView f20156d;

        /* renamed from: e */
        ConstraintLayout f20157e;

        C5181b(View view) {
            super(view);
            this.f20153a = (ImageView) view.findViewById(C3108f.f12922i);
            this.f20154b = (TextView) view.findViewById(C3108f.f12917f0);
            this.f20155c = (TextView) view.findViewById(C3108f.f12919g0);
            this.f20156d = (ImageView) view.findViewById(C3108f.f12886G);
            this.f20157e = (ConstraintLayout) view.findViewById(C3108f.f12893N);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC5182c {
        /* renamed from: Q */
        void mo7961Q(int i, int i2);
    }

    public C5179a(Context context, ArrayList<Object> arrayList, int i, AbstractC5182c abstractC5182c) {
        this.f20144a = arrayList;
        this.f20145b = LayoutInflater.from(context);
        this.f20147d = abstractC5182c;
        this.f20146c = i;
    }

    /* renamed from: e */
    public void m7963e() {
        this.f20150g = true;
        notifyDataSetChanged();
    }

    /* renamed from: f */
    public void m7962f(int i) {
        int i2 = (!C3132a.m15000b() || i <= this.f20148e) ? i : i - 1;
        int i3 = this.f20146c;
        this.f20146c = i;
        notifyItemChanged(i3);
        notifyItemChanged(i);
        this.f20147d.mo7961Q(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f20144a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemViewType(int i) {
        Object obj = this.f20144a.get(i);
        return (obj == null || (obj instanceof WeakReference)) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        View view;
        ImageView imageView;
        int i2 = 0;
        if (abstractC0675d0 instanceof C5181b) {
            if (this.f20149f == 0) {
                this.f20149f = ((C5181b) abstractC0675d0).f20157e.getPaddingLeft();
            }
            if (i == getItemCount() - 1) {
                ConstraintLayout constraintLayout = ((C5181b) abstractC0675d0).f20157e;
                int i3 = this.f20149f;
                constraintLayout.setPadding(i3, i3, i3, i3);
            } else {
                ConstraintLayout constraintLayout2 = ((C5181b) abstractC0675d0).f20157e;
                int i4 = this.f20149f;
                constraintLayout2.setPadding(i4, i4, i4, 0);
            }
            C3123b c3123b = (C3123b) this.f20144a.get(i);
            C5181b c5181b = (C5181b) abstractC0675d0;
            C3132a.f13115A.mo15042c(c5181b.f20153a.getContext(), c3123b.f13091d, c5181b.f20153a);
            c5181b.f20154b.setText(c3123b.f13088a);
            c5181b.f20155c.setText(String.valueOf(c3123b.f13092e.size()));
            if (this.f20146c == i) {
                imageView = c5181b.f20156d;
            } else {
                imageView = c5181b.f20156d;
                i2 = 4;
            }
            imageView.setVisibility(i2);
            abstractC0675d0.itemView.setOnClickListener(new View$OnClickListenerC5180a(i));
        } else if (!(abstractC0675d0 instanceof C3118b)) {
        } else {
            if (this.f20150g) {
                C3118b c3118b = (C3118b) abstractC0675d0;
                c3118b.f13079a.removeAllViews();
                c3118b.f13079a.setVisibility(8);
                return;
            }
            this.f20148e = i;
            if (!C3132a.f13125j) {
                ((C3118b) abstractC0675d0).f13079a.setVisibility(8);
                return;
            }
            WeakReference weakReference = (WeakReference) this.f20144a.get(i);
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                return;
            }
            if (view.getParent() != null && (view.getParent() instanceof FrameLayout)) {
                ((FrameLayout) view.getParent()).removeAllViews();
            }
            C3118b c3118b2 = (C3118b) abstractC0675d0;
            c3118b2.f13079a.setVisibility(0);
            c3118b2.f13079a.removeAllViews();
            c3118b2.f13079a.addView(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0675d0 mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        return i != 0 ? new C5181b(this.f20145b.inflate(C3110h.f12964i, viewGroup, false)) : new C3118b(this.f20145b.inflate(C3110h.f12962g, viewGroup, false));
    }
}
