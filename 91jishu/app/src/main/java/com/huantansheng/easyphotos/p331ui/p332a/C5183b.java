package com.huantansheng.easyphotos.p331ui.p332a;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p331ui.widget.PressedImageView;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p063c.p219j.p220a.C3107e;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p224n.p225a.C3118b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p231o.C3131a;
import p063c.p219j.p220a.p232p.C3132a;
import p063c.p219j.p220a.p233q.p237d.C3144a;

/* renamed from: com.huantansheng.easyphotos.ui.a.b */
/* loaded from: classes.dex */
public class C5183b extends RecyclerView.AbstractC0679h {

    /* renamed from: a */
    private ArrayList<Object> f20159a;

    /* renamed from: b */
    private LayoutInflater f20160b;

    /* renamed from: c */
    private AbstractC5188e f20161c;

    /* renamed from: d */
    private boolean f20162d;

    /* renamed from: e */
    private boolean f20163e;

    /* renamed from: f */
    private int f20164f;

    /* renamed from: g */
    private boolean f20165g = false;

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5184a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20166a;

        View$OnClickListenerC5184a(int i) {
            this.f20166a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.f20166a;
            if (C3132a.m14999c()) {
                i--;
            }
            if (C3132a.f13132q && !C3132a.m14998d()) {
                i--;
            }
            C5183b.this.f20161c.mo7949R(this.f20166a, i);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5185b implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C3124c f20168a;

        /* renamed from: b */
        final /* synthetic */ int f20169b;

        /* renamed from: c */
        final /* synthetic */ RecyclerView.AbstractC0675d0 f20170c;

        View$OnClickListenerC5185b(C3124c c3124c, int i, RecyclerView.AbstractC0675d0 abstractC0675d0) {
            this.f20168a = c3124c;
            this.f20169b = i;
            this.f20170c = abstractC0675d0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C5183b.this.f20163e) {
                C5183b.this.m7953h(this.f20168a, this.f20169b);
            } else if (C5183b.this.f20162d) {
                C3124c c3124c = this.f20168a;
                if (!c3124c.f13102j) {
                    C5183b.this.f20161c.mo7948m(null);
                    return;
                }
                C3131a.m15002n(c3124c);
                if (C5183b.this.f20162d) {
                    C5183b.this.f20162d = false;
                }
                C5183b.this.f20161c.mo7951I();
                C5183b.this.notifyDataSetChanged();
            } else {
                C3124c c3124c2 = this.f20168a;
                boolean z = !c3124c2.f13102j;
                c3124c2.f13102j = z;
                if (z) {
                    int m15015a = C3131a.m15015a(c3124c2);
                    if (m15015a != 0) {
                        C5183b.this.f20161c.mo7948m(Integer.valueOf(m15015a));
                        this.f20168a.f13102j = false;
                        return;
                    }
                    ((C5189f) this.f20170c).f20176b.setBackgroundResource(C3107e.f12875c);
                    ((C5189f) this.f20170c).f20176b.setText(String.valueOf(C3131a.m15013c()));
                    if (C3131a.m15013c() == C3132a.f13119d) {
                        C5183b.this.f20162d = true;
                    }
                    C5183b.this.f20161c.mo7951I();
                }
                C3131a.m15002n(c3124c2);
                if (C5183b.this.f20162d) {
                    C5183b.this.f20162d = false;
                }
                C5183b.this.notifyDataSetChanged();
                C5183b.this.f20161c.mo7951I();
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$c */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5186c implements View.OnClickListener {
        View$OnClickListenerC5186c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5183b.this.f20161c.mo7950N();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$d */
    /* loaded from: classes.dex */
    private class C5187d extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        final FrameLayout f20173a;

        C5187d(View view) {
            super(view);
            this.f20173a = (FrameLayout) view.findViewById(C3108f.f12916f);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$e */
    /* loaded from: classes.dex */
    public interface AbstractC5188e {
        /* renamed from: I */
        void mo7951I();

        /* renamed from: N */
        void mo7950N();

        /* renamed from: R */
        void mo7949R(int i, int i2);

        /* renamed from: m */
        void mo7948m(Integer num);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$f */
    /* loaded from: classes.dex */
    public class C5189f extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        final PressedImageView f20175a;

        /* renamed from: b */
        final TextView f20176b;

        /* renamed from: c */
        final View f20177c;

        /* renamed from: d */
        final TextView f20178d;

        C5189f(View view) {
            super(view);
            this.f20175a = (PressedImageView) view.findViewById(C3108f.f12953y);
            this.f20176b = (TextView) view.findViewById(C3108f.f12941r0);
            this.f20177c = view.findViewById(C3108f.f12951w0);
            this.f20178d = (TextView) view.findViewById(C3108f.f12949v0);
        }
    }

    public C5183b(Context context, ArrayList<Object> arrayList, AbstractC5188e abstractC5188e) {
        boolean z = false;
        this.f20159a = arrayList;
        this.f20161c = abstractC5188e;
        this.f20160b = LayoutInflater.from(context);
        int m15013c = C3131a.m15013c();
        int i = C3132a.f13119d;
        this.f20162d = m15013c == i;
        this.f20163e = i == 1 ? true : z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m7953h(C3124c c3124c, int i) {
        if (C3131a.m15006j()) {
            C3131a.m15015a(c3124c);
        } else if (C3131a.m15011e(0).equals(c3124c.f13095c)) {
            C3131a.m15002n(c3124c);
        } else {
            C3131a.m15003m(0);
            C3131a.m15015a(c3124c);
            notifyItemChanged(this.f20164f);
        }
        notifyItemChanged(i);
        this.f20161c.mo7951I();
    }

    /* renamed from: i */
    private void m7952i(TextView textView, boolean z, C3124c c3124c, int i) {
        if (!z) {
            textView.setBackgroundResource(this.f20162d ? C3107e.f12874b : C3107e.f12873a);
            textView.setText((CharSequence) null);
            return;
        }
        String m15008h = C3131a.m15008h(c3124c);
        if (m15008h.equals("0")) {
            textView.setBackgroundResource(C3107e.f12873a);
            textView.setText((CharSequence) null);
            return;
        }
        textView.setText(m15008h);
        textView.setBackgroundResource(C3107e.f12875c);
        if (!this.f20163e) {
            return;
        }
        this.f20164f = i;
        textView.setText(SdkVersion.MINI_VERSION);
    }

    /* renamed from: f */
    public void m7955f() {
        this.f20162d = C3131a.m15013c() == C3132a.f13119d;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void m7954g() {
        this.f20165g = true;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f20159a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemViewType(int i) {
        if (i == 0) {
            if (C3132a.m14999c()) {
                return 0;
            }
            if (C3132a.f13132q && !C3132a.m14998d()) {
                return 1;
            }
        }
        return (1 != i || C3132a.m14998d() || !C3132a.m14999c() || !C3132a.f13132q) ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        View view;
        if (!(abstractC0675d0 instanceof C5189f)) {
            if (abstractC0675d0 instanceof C3118b) {
                if (this.f20165g) {
                    C3118b c3118b = (C3118b) abstractC0675d0;
                    c3118b.f13079a.removeAllViews();
                    c3118b.f13079a.setVisibility(8);
                    return;
                } else if (!C3132a.f13124i) {
                    ((C3118b) abstractC0675d0).f13079a.setVisibility(8);
                    return;
                } else {
                    WeakReference weakReference = (WeakReference) this.f20159a.get(i);
                    if (weakReference != null && (view = (View) weakReference.get()) != null) {
                        if (view.getParent() != null && (view.getParent() instanceof FrameLayout)) {
                            ((FrameLayout) view.getParent()).removeAllViews();
                        }
                        C3118b c3118b2 = (C3118b) abstractC0675d0;
                        c3118b2.f13079a.setVisibility(0);
                        c3118b2.f13079a.removeAllViews();
                        c3118b2.f13079a.addView(view);
                    }
                }
            }
            if (!(abstractC0675d0 instanceof C5187d)) {
                return;
            }
            ((C5187d) abstractC0675d0).f20173a.setOnClickListener(new View$OnClickListenerC5186c());
            return;
        }
        C3124c c3124c = (C3124c) this.f20159a.get(i);
        if (c3124c == null) {
            return;
        }
        C5189f c5189f = (C5189f) abstractC0675d0;
        m7952i(c5189f.f20176b, c3124c.f13102j, c3124c, i);
        String str = c3124c.f13095c;
        Uri uri = c3124c.f13093a;
        String str2 = c3124c.f13096d;
        long j = c3124c.f13100h;
        boolean z = str.endsWith("gif") || str2.endsWith("gif");
        if (C3132a.f13137v && z) {
            C3132a.f13115A.mo15041d(c5189f.f20175a.getContext(), uri, c5189f.f20175a);
            c5189f.f20178d.setText(C3112j.f12976c);
        } else if (!C3132a.f13138w || !str2.contains("video")) {
            C3132a.f13115A.mo15042c(c5189f.f20175a.getContext(), uri, c5189f.f20175a);
            c5189f.f20178d.setVisibility(8);
            c5189f.f20177c.setVisibility(0);
            c5189f.f20176b.setVisibility(0);
            c5189f.f20175a.setOnClickListener(new View$OnClickListenerC5184a(i));
            c5189f.f20177c.setOnClickListener(new View$OnClickListenerC5185b(c3124c, i, abstractC0675d0));
        } else {
            C3132a.f13115A.mo15042c(c5189f.f20175a.getContext(), uri, c5189f.f20175a);
            c5189f.f20178d.setText(C3144a.m14985a(j));
        }
        c5189f.f20178d.setVisibility(0);
        c5189f.f20177c.setVisibility(0);
        c5189f.f20176b.setVisibility(0);
        c5189f.f20175a.setOnClickListener(new View$OnClickListenerC5184a(i));
        c5189f.f20177c.setOnClickListener(new View$OnClickListenerC5185b(c3124c, i, abstractC0675d0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0675d0 mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        return i != 0 ? i != 1 ? new C5189f(this.f20160b.inflate(C3110h.f12970o, viewGroup, false)) : new C5187d(this.f20160b.inflate(C3110h.f12963h, viewGroup, false)) : new C3118b(this.f20160b.inflate(C3110h.f12962g, viewGroup, false));
    }
}
