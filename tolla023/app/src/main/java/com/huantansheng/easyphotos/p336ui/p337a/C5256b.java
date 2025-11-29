package com.huantansheng.easyphotos.p336ui.p337a;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p336ui.widget.PressedImageView;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p063c.p221k.p222a.C3131e;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p226n.p227a.C3142b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p233o.C3155a;
import p063c.p221k.p222a.p234p.C3156a;
import p063c.p221k.p222a.p235q.p239d.C3168a;

/* renamed from: com.huantansheng.easyphotos.ui.a.b */
/* loaded from: classes.dex */
public class C5256b extends RecyclerView.AbstractC0679h {

    /* renamed from: a */
    private ArrayList<Object> f20332a;

    /* renamed from: b */
    private LayoutInflater f20333b;

    /* renamed from: c */
    private AbstractC5261e f20334c;

    /* renamed from: d */
    private boolean f20335d;

    /* renamed from: e */
    private boolean f20336e;

    /* renamed from: f */
    private int f20337f;

    /* renamed from: g */
    private boolean f20338g = false;

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5257a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20339a;

        View$OnClickListenerC5257a(int i) {
            this.f20339a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.f20339a;
            if (C3156a.m16000c()) {
                i--;
            }
            if (C3156a.f13160q && !C3156a.m15999d()) {
                i--;
            }
            C5256b.this.f20334c.mo8859b0(this.f20339a, i);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5258b implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C3148c f20341a;

        /* renamed from: b */
        final /* synthetic */ int f20342b;

        /* renamed from: c */
        final /* synthetic */ RecyclerView.AbstractC0675d0 f20343c;

        View$OnClickListenerC5258b(C3148c c3148c, int i, RecyclerView.AbstractC0675d0 abstractC0675d0) {
            this.f20341a = c3148c;
            this.f20342b = i;
            this.f20343c = abstractC0675d0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C5256b.this.f20336e) {
                C5256b.this.m8863h(this.f20341a, this.f20342b);
            } else if (C5256b.this.f20335d) {
                C3148c c3148c = this.f20341a;
                if (!c3148c.f13130j) {
                    C5256b.this.f20334c.mo8858o(null);
                    return;
                }
                C3155a.m16003n(c3148c);
                if (C5256b.this.f20335d) {
                    C5256b.this.f20335d = false;
                }
                C5256b.this.f20334c.mo8861S();
                C5256b.this.notifyDataSetChanged();
            } else {
                C3148c c3148c2 = this.f20341a;
                boolean z = !c3148c2.f13130j;
                c3148c2.f13130j = z;
                if (z) {
                    int m16016a = C3155a.m16016a(c3148c2);
                    if (m16016a != 0) {
                        C5256b.this.f20334c.mo8858o(Integer.valueOf(m16016a));
                        this.f20341a.f13130j = false;
                        return;
                    }
                    ((C5262f) this.f20343c).f20349b.setBackgroundResource(C3131e.f12903c);
                    ((C5262f) this.f20343c).f20349b.setText(String.valueOf(C3155a.m16014c()));
                    if (C3155a.m16014c() == C3156a.f13147d) {
                        C5256b.this.f20335d = true;
                    }
                    C5256b.this.f20334c.mo8861S();
                }
                C3155a.m16003n(c3148c2);
                if (C5256b.this.f20335d) {
                    C5256b.this.f20335d = false;
                }
                C5256b.this.notifyDataSetChanged();
                C5256b.this.f20334c.mo8861S();
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$c */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5259c implements View.OnClickListener {
        View$OnClickListenerC5259c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5256b.this.f20334c.mo8860X();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$d */
    /* loaded from: classes.dex */
    private class C5260d extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        final FrameLayout f20346a;

        C5260d(View view) {
            super(view);
            this.f20346a = (FrameLayout) view.findViewById(C3132f.f12944f);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$e */
    /* loaded from: classes.dex */
    public interface AbstractC5261e {
        /* renamed from: S */
        void mo8861S();

        /* renamed from: X */
        void mo8860X();

        /* renamed from: b0 */
        void mo8859b0(int i, int i2);

        /* renamed from: o */
        void mo8858o(Integer num);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$f */
    /* loaded from: classes.dex */
    public class C5262f extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        final PressedImageView f20348a;

        /* renamed from: b */
        final TextView f20349b;

        /* renamed from: c */
        final View f20350c;

        /* renamed from: d */
        final TextView f20351d;

        C5262f(View view) {
            super(view);
            this.f20348a = (PressedImageView) view.findViewById(C3132f.f12981y);
            this.f20349b = (TextView) view.findViewById(C3132f.f12969r0);
            this.f20350c = view.findViewById(C3132f.f12979w0);
            this.f20351d = (TextView) view.findViewById(C3132f.f12977v0);
        }
    }

    public C5256b(Context context, ArrayList<Object> arrayList, AbstractC5261e abstractC5261e) {
        boolean z = false;
        this.f20332a = arrayList;
        this.f20334c = abstractC5261e;
        this.f20333b = LayoutInflater.from(context);
        int m16014c = C3155a.m16014c();
        int i = C3156a.f13147d;
        this.f20335d = m16014c == i;
        this.f20336e = i == 1 ? true : z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m8863h(C3148c c3148c, int i) {
        if (C3155a.m16007j()) {
            C3155a.m16016a(c3148c);
        } else if (C3155a.m16012e(0).equals(c3148c.f13123c)) {
            C3155a.m16003n(c3148c);
        } else {
            C3155a.m16004m(0);
            C3155a.m16016a(c3148c);
            notifyItemChanged(this.f20337f);
        }
        notifyItemChanged(i);
        this.f20334c.mo8861S();
    }

    /* renamed from: i */
    private void m8862i(TextView textView, boolean z, C3148c c3148c, int i) {
        if (!z) {
            textView.setBackgroundResource(this.f20335d ? C3131e.f12902b : C3131e.f12901a);
            textView.setText((CharSequence) null);
            return;
        }
        String m16009h = C3155a.m16009h(c3148c);
        if (m16009h.equals("0")) {
            textView.setBackgroundResource(C3131e.f12901a);
            textView.setText((CharSequence) null);
            return;
        }
        textView.setText(m16009h);
        textView.setBackgroundResource(C3131e.f12903c);
        if (!this.f20336e) {
            return;
        }
        this.f20337f = i;
        textView.setText(SdkVersion.MINI_VERSION);
    }

    /* renamed from: f */
    public void m8865f() {
        this.f20335d = C3155a.m16014c() == C3156a.f13147d;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void m8864g() {
        this.f20338g = true;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f20332a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemViewType(int i) {
        if (i == 0) {
            if (C3156a.m16000c()) {
                return 0;
            }
            if (C3156a.f13160q && !C3156a.m15999d()) {
                return 1;
            }
        }
        return (1 != i || C3156a.m15999d() || !C3156a.m16000c() || !C3156a.f13160q) ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        View view;
        if (!(abstractC0675d0 instanceof C5262f)) {
            if (abstractC0675d0 instanceof C3142b) {
                if (this.f20338g) {
                    C3142b c3142b = (C3142b) abstractC0675d0;
                    c3142b.f13107a.removeAllViews();
                    c3142b.f13107a.setVisibility(8);
                    return;
                } else if (!C3156a.f13152i) {
                    ((C3142b) abstractC0675d0).f13107a.setVisibility(8);
                    return;
                } else {
                    WeakReference weakReference = (WeakReference) this.f20332a.get(i);
                    if (weakReference != null && (view = (View) weakReference.get()) != null) {
                        if (view.getParent() != null && (view.getParent() instanceof FrameLayout)) {
                            ((FrameLayout) view.getParent()).removeAllViews();
                        }
                        C3142b c3142b2 = (C3142b) abstractC0675d0;
                        c3142b2.f13107a.setVisibility(0);
                        c3142b2.f13107a.removeAllViews();
                        c3142b2.f13107a.addView(view);
                    }
                }
            }
            if (!(abstractC0675d0 instanceof C5260d)) {
                return;
            }
            ((C5260d) abstractC0675d0).f20346a.setOnClickListener(new View$OnClickListenerC5259c());
            return;
        }
        C3148c c3148c = (C3148c) this.f20332a.get(i);
        if (c3148c == null) {
            return;
        }
        C5262f c5262f = (C5262f) abstractC0675d0;
        m8862i(c5262f.f20349b, c3148c.f13130j, c3148c, i);
        String str = c3148c.f13123c;
        Uri uri = c3148c.f13121a;
        String str2 = c3148c.f13124d;
        long j = c3148c.f13128h;
        boolean z = str.endsWith("gif") || str2.endsWith("gif");
        if (C3156a.f13165v && z) {
            C3156a.f13143A.mo16042d(c5262f.f20348a.getContext(), uri, c5262f.f20348a);
            c5262f.f20351d.setText(C3136j.f13004c);
        } else if (!C3156a.f13166w || !str2.contains("video")) {
            C3156a.f13143A.mo16043c(c5262f.f20348a.getContext(), uri, c5262f.f20348a);
            c5262f.f20351d.setVisibility(8);
            c5262f.f20350c.setVisibility(0);
            c5262f.f20349b.setVisibility(0);
            c5262f.f20348a.setOnClickListener(new View$OnClickListenerC5257a(i));
            c5262f.f20350c.setOnClickListener(new View$OnClickListenerC5258b(c3148c, i, abstractC0675d0));
        } else {
            C3156a.f13143A.mo16043c(c5262f.f20348a.getContext(), uri, c5262f.f20348a);
            c5262f.f20351d.setText(C3168a.m15986a(j));
        }
        c5262f.f20351d.setVisibility(0);
        c5262f.f20350c.setVisibility(0);
        c5262f.f20349b.setVisibility(0);
        c5262f.f20348a.setOnClickListener(new View$OnClickListenerC5257a(i));
        c5262f.f20350c.setOnClickListener(new View$OnClickListenerC5258b(c3148c, i, abstractC0675d0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0675d0 mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        return i != 0 ? i != 1 ? new C5262f(this.f20333b.inflate(C3134h.f12998o, viewGroup, false)) : new C5260d(this.f20333b.inflate(C3134h.f12991h, viewGroup, false)) : new C3142b(this.f20333b.inflate(C3134h.f12990g, viewGroup, false));
    }
}
