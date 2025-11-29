package com.huantansheng.easyphotos.p332ui.p333a;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p332ui.widget.PressedImageView;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p063c.p219j.p220a.C3089e;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p224n.p225a.C3100b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p231o.C3113a;
import p063c.p219j.p220a.p232p.C3114a;
import p063c.p219j.p220a.p233q.p237d.C3126a;

/* renamed from: com.huantansheng.easyphotos.ui.a.b */
/* loaded from: classes.dex */
public class C5158b extends RecyclerView.AbstractC0662h {

    /* renamed from: a */
    private ArrayList<Object> f20146a;

    /* renamed from: b */
    private LayoutInflater f20147b;

    /* renamed from: c */
    private AbstractC5163e f20148c;

    /* renamed from: d */
    private boolean f20149d;

    /* renamed from: e */
    private boolean f20150e;

    /* renamed from: f */
    private int f20151f;

    /* renamed from: g */
    private boolean f20152g = false;

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5159a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20153a;

        View$OnClickListenerC5159a(int i) {
            this.f20153a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = this.f20153a;
            if (C3114a.m14765c()) {
                i--;
            }
            if (C3114a.f13126q && !C3114a.m14766d()) {
                i--;
            }
            C5158b.this.f20148c.mo18689R(this.f20153a, i);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$b */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5160b implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C3106c f20155a;

        /* renamed from: b */
        final /* synthetic */ int f20156b;

        /* renamed from: c */
        final /* synthetic */ RecyclerView.AbstractC0658d0 f20157c;

        View$OnClickListenerC5160b(C3106c c3106c, int i, RecyclerView.AbstractC0658d0 abstractC0658d0) {
            this.f20155a = c3106c;
            this.f20156b = i;
            this.f20157c = abstractC0658d0;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C5158b.this.f20150e) {
                C5158b.this.m23281h(this.f20155a, this.f20156b);
            } else if (C5158b.this.f20149d) {
                C3106c c3106c = this.f20155a;
                if (!c3106c.f13096j) {
                    C5158b.this.f20148c.mo18691m(null);
                    return;
                }
                C3113a.m14762n(c3106c);
                if (C5158b.this.f20149d) {
                    C5158b.this.f20149d = false;
                }
                C5158b.this.f20148c.mo18685I();
                C5158b.this.notifyDataSetChanged();
            } else {
                C3106c c3106c2 = this.f20155a;
                boolean z = !c3106c2.f13096j;
                c3106c2.f13096j = z;
                if (z) {
                    int m14749a = C3113a.m14749a(c3106c2);
                    if (m14749a != 0) {
                        C5158b.this.f20148c.mo18691m(Integer.valueOf(m14749a));
                        this.f20155a.f13096j = false;
                        return;
                    }
                    ((C5164f) this.f20157c).f20163b.setBackgroundResource(C3089e.f12869c);
                    ((C5164f) this.f20157c).f20163b.setText(String.valueOf(C3113a.m14751c()));
                    if (C3113a.m14751c() == C3114a.f13113d) {
                        C5158b.this.f20149d = true;
                    }
                    C5158b.this.f20148c.mo18685I();
                }
                C3113a.m14762n(c3106c2);
                if (C5158b.this.f20149d) {
                    C5158b.this.f20149d = false;
                }
                C5158b.this.notifyDataSetChanged();
                C5158b.this.f20148c.mo18685I();
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$c */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5161c implements View.OnClickListener {
        View$OnClickListenerC5161c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5158b.this.f20148c.mo18687N();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$d */
    /* loaded from: classes.dex */
    private class C5162d extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        final FrameLayout f20160a;

        C5162d(View view) {
            super(view);
            this.f20160a = (FrameLayout) view.findViewById(C3090f.f12910f);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$e */
    /* loaded from: classes.dex */
    public interface AbstractC5163e {
        /* renamed from: I */
        void mo18685I();

        /* renamed from: N */
        void mo18687N();

        /* renamed from: R */
        void mo18689R(int i, int i2);

        /* renamed from: m */
        void mo18691m(Integer num);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.b$f */
    /* loaded from: classes.dex */
    public class C5164f extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        final PressedImageView f20162a;

        /* renamed from: b */
        final TextView f20163b;

        /* renamed from: c */
        final View f20164c;

        /* renamed from: d */
        final TextView f20165d;

        C5164f(View view) {
            super(view);
            this.f20162a = (PressedImageView) view.findViewById(C3090f.f12947y);
            this.f20163b = (TextView) view.findViewById(C3090f.f12935r0);
            this.f20164c = view.findViewById(C3090f.f12945w0);
            this.f20165d = (TextView) view.findViewById(C3090f.f12943v0);
        }
    }

    public C5158b(Context context, ArrayList<Object> arrayList, AbstractC5163e abstractC5163e) {
        boolean z = false;
        this.f20146a = arrayList;
        this.f20148c = abstractC5163e;
        this.f20147b = LayoutInflater.from(context);
        int m14751c = C3113a.m14751c();
        int i = C3114a.f13113d;
        this.f20149d = m14751c == i;
        this.f20150e = i == 1 ? true : z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m23281h(C3106c c3106c, int i) {
        if (C3113a.m14758j()) {
            C3113a.m14749a(c3106c);
        } else if (C3113a.m14753e(0).equals(c3106c.f13089c)) {
            C3113a.m14762n(c3106c);
        } else {
            C3113a.m14761m(0);
            C3113a.m14749a(c3106c);
            notifyItemChanged(this.f20151f);
        }
        notifyItemChanged(i);
        this.f20148c.mo18685I();
    }

    /* renamed from: i */
    private void m23282i(TextView textView, boolean z, C3106c c3106c, int i) {
        if (!z) {
            textView.setBackgroundResource(this.f20149d ? C3089e.f12868b : C3089e.f12867a);
            textView.setText((CharSequence) null);
            return;
        }
        String m14756h = C3113a.m14756h(c3106c);
        if (m14756h.equals("0")) {
            textView.setBackgroundResource(C3089e.f12867a);
            textView.setText((CharSequence) null);
            return;
        }
        textView.setText(m14756h);
        textView.setBackgroundResource(C3089e.f12869c);
        if (!this.f20150e) {
            return;
        }
        this.f20151f = i;
        textView.setText(SdkVersion.MINI_VERSION);
    }

    /* renamed from: f */
    public void mo18728f() {
        this.f20149d = C3113a.m14751c() == C3114a.f13113d;
        notifyDataSetChanged();
    }

    /* renamed from: g */
    public void mo18729g() {
        this.f20152g = true;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        return this.f20146a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemViewType(int i) {
        if (i == 0) {
            if (C3114a.m14765c()) {
                return 0;
            }
            if (C3114a.f13126q && !C3114a.m14766d()) {
                return 1;
            }
        }
        return (1 != i || C3114a.m14766d() || !C3114a.m14765c() || !C3114a.f13126q) ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public void onBindViewHolder(RecyclerView.AbstractC0658d0 abstractC0658d0, int i) {
        View view;
        if (!(abstractC0658d0 instanceof C5164f)) {
            if (abstractC0658d0 instanceof C3100b) {
                if (this.f20152g) {
                    C3100b c3100b = (C3100b) abstractC0658d0;
                    c3100b.f13073a.removeAllViews();
                    c3100b.f13073a.setVisibility(8);
                    return;
                } else if (!C3114a.f13118i) {
                    ((C3100b) abstractC0658d0).f13073a.setVisibility(8);
                    return;
                } else {
                    WeakReference weakReference = (WeakReference) this.f20146a.get(i);
                    if (weakReference != null && (view = (View) weakReference.get()) != null) {
                        if (view.getParent() != null && (view.getParent() instanceof FrameLayout)) {
                            ((FrameLayout) view.getParent()).removeAllViews();
                        }
                        C3100b c3100b2 = (C3100b) abstractC0658d0;
                        c3100b2.f13073a.setVisibility(0);
                        c3100b2.f13073a.removeAllViews();
                        c3100b2.f13073a.addView(view);
                    }
                }
            }
            if (!(abstractC0658d0 instanceof C5162d)) {
                return;
            }
            ((C5162d) abstractC0658d0).f20160a.setOnClickListener(new View$OnClickListenerC5161c());
            return;
        }
        C3106c c3106c = (C3106c) this.f20146a.get(i);
        if (c3106c == null) {
            return;
        }
        C5164f c5164f = (C5164f) abstractC0658d0;
        m23282i(c5164f.f20163b, c3106c.f13096j, c3106c, i);
        String str = c3106c.f13089c;
        Uri uri = c3106c.f13087a;
        String str2 = c3106c.f13090d;
        long j = c3106c.f13094h;
        boolean z = str.endsWith("gif") || str2.endsWith("gif");
        if (C3114a.f13131v && z) {
            C3114a.f13109A.mo6774d(c5164f.f20162a.getContext(), uri, c5164f.f20162a);
            c5164f.f20165d.setText(C3094j.f12970c);
        } else if (!C3114a.f13132w || !str2.contains("video")) {
            C3114a.f13109A.mo6773c(c5164f.f20162a.getContext(), uri, c5164f.f20162a);
            c5164f.f20165d.setVisibility(8);
            c5164f.f20164c.setVisibility(0);
            c5164f.f20163b.setVisibility(0);
            c5164f.f20162a.setOnClickListener(new View$OnClickListenerC5159a(i));
            c5164f.f20164c.setOnClickListener(new View$OnClickListenerC5160b(c3106c, i, abstractC0658d0));
        } else {
            C3114a.f13109A.mo6773c(c5164f.f20162a.getContext(), uri, c5164f.f20162a);
            c5164f.f20165d.setText(C3126a.m14782a(j));
        }
        c5164f.f20165d.setVisibility(0);
        c5164f.f20164c.setVisibility(0);
        c5164f.f20163b.setVisibility(0);
        c5164f.f20162a.setOnClickListener(new View$OnClickListenerC5159a(i));
        c5164f.f20164c.setOnClickListener(new View$OnClickListenerC5160b(c3106c, i, abstractC0658d0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0658d0 mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        return i != 0 ? i != 1 ? new C5164f(this.f20147b.inflate(C3092h.f12964o, viewGroup, false)) : new C5162d(this.f20147b.inflate(C3092h.f12957h, viewGroup, false)) : new C3100b(this.f20147b.inflate(C3092h.f12956g, viewGroup, false));
    }
}
