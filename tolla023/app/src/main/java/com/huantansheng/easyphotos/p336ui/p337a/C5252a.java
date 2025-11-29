package com.huantansheng.easyphotos.p336ui.p337a;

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
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.p226n.p227a.C3142b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3147b;
import p063c.p221k.p222a.p234p.C3156a;

/* renamed from: com.huantansheng.easyphotos.ui.a.a */
/* loaded from: classes.dex */
public class C5252a extends RecyclerView.AbstractC0679h {

    /* renamed from: a */
    private ArrayList<Object> f20317a;

    /* renamed from: b */
    private LayoutInflater f20318b;

    /* renamed from: c */
    private int f20319c;

    /* renamed from: d */
    private AbstractC5255c f20320d;

    /* renamed from: e */
    private int f20321e = 0;

    /* renamed from: f */
    private int f20322f = 0;

    /* renamed from: g */
    private boolean f20323g = false;

    /* renamed from: com.huantansheng.easyphotos.ui.a.a$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5253a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20324a;

        View$OnClickListenerC5253a(int i) {
            this.f20324a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.f20324a;
            if (C3156a.m16001b() && this.f20324a > C5252a.this.f20321e) {
                i--;
            }
            int i2 = C5252a.this.f20319c;
            C5252a.this.f20319c = this.f20324a;
            C5252a.this.notifyItemChanged(i2);
            C5252a.this.notifyItemChanged(this.f20324a);
            C5252a.this.f20320d.mo8871a0(this.f20324a, i);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.a$b */
    /* loaded from: classes.dex */
    public class C5254b extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        ImageView f20326a;

        /* renamed from: b */
        TextView f20327b;

        /* renamed from: c */
        TextView f20328c;

        /* renamed from: d */
        ImageView f20329d;

        /* renamed from: e */
        ConstraintLayout f20330e;

        C5254b(View view) {
            super(view);
            this.f20326a = (ImageView) view.findViewById(C3132f.f12950i);
            this.f20327b = (TextView) view.findViewById(C3132f.f12945f0);
            this.f20328c = (TextView) view.findViewById(C3132f.f12947g0);
            this.f20329d = (ImageView) view.findViewById(C3132f.f12914G);
            this.f20330e = (ConstraintLayout) view.findViewById(C3132f.f12921N);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC5255c {
        /* renamed from: a0 */
        void mo8871a0(int i, int i2);
    }

    public C5252a(Context context, ArrayList<Object> arrayList, int i, AbstractC5255c abstractC5255c) {
        this.f20317a = arrayList;
        this.f20318b = LayoutInflater.from(context);
        this.f20320d = abstractC5255c;
        this.f20319c = i;
    }

    /* renamed from: e */
    public void m8873e() {
        this.f20323g = true;
        notifyDataSetChanged();
    }

    /* renamed from: f */
    public void m8872f(int i) {
        int i2 = (!C3156a.m16001b() || i <= this.f20321e) ? i : i - 1;
        int i3 = this.f20319c;
        this.f20319c = i;
        notifyItemChanged(i3);
        notifyItemChanged(i);
        this.f20320d.mo8871a0(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f20317a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemViewType(int i) {
        Object obj = this.f20317a.get(i);
        return (obj == null || (obj instanceof WeakReference)) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        View view;
        ImageView imageView;
        int i2 = 0;
        if (abstractC0675d0 instanceof C5254b) {
            if (this.f20322f == 0) {
                this.f20322f = ((C5254b) abstractC0675d0).f20330e.getPaddingLeft();
            }
            if (i == getItemCount() - 1) {
                ConstraintLayout constraintLayout = ((C5254b) abstractC0675d0).f20330e;
                int i3 = this.f20322f;
                constraintLayout.setPadding(i3, i3, i3, i3);
            } else {
                ConstraintLayout constraintLayout2 = ((C5254b) abstractC0675d0).f20330e;
                int i4 = this.f20322f;
                constraintLayout2.setPadding(i4, i4, i4, 0);
            }
            C3147b c3147b = (C3147b) this.f20317a.get(i);
            C5254b c5254b = (C5254b) abstractC0675d0;
            C3156a.f13143A.mo16043c(c5254b.f20326a.getContext(), c3147b.f13119d, c5254b.f20326a);
            c5254b.f20327b.setText(c3147b.f13116a);
            c5254b.f20328c.setText(String.valueOf(c3147b.f13120e.size()));
            if (this.f20319c == i) {
                imageView = c5254b.f20329d;
            } else {
                imageView = c5254b.f20329d;
                i2 = 4;
            }
            imageView.setVisibility(i2);
            abstractC0675d0.itemView.setOnClickListener(new View$OnClickListenerC5253a(i));
        } else if (!(abstractC0675d0 instanceof C3142b)) {
        } else {
            if (this.f20323g) {
                C3142b c3142b = (C3142b) abstractC0675d0;
                c3142b.f13107a.removeAllViews();
                c3142b.f13107a.setVisibility(8);
                return;
            }
            this.f20321e = i;
            if (!C3156a.f13153j) {
                ((C3142b) abstractC0675d0).f13107a.setVisibility(8);
                return;
            }
            WeakReference weakReference = (WeakReference) this.f20317a.get(i);
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                return;
            }
            if (view.getParent() != null && (view.getParent() instanceof FrameLayout)) {
                ((FrameLayout) view.getParent()).removeAllViews();
            }
            C3142b c3142b2 = (C3142b) abstractC0675d0;
            c3142b2.f13107a.setVisibility(0);
            c3142b2.f13107a.removeAllViews();
            c3142b2.f13107a.addView(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0675d0 mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        return i != 0 ? new C5254b(this.f20318b.inflate(C3134h.f12992i, viewGroup, false)) : new C3142b(this.f20318b.inflate(C3134h.f12990g, viewGroup, false));
    }
}
