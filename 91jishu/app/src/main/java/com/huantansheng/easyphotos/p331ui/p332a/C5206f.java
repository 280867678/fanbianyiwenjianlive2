package com.huantansheng.easyphotos.p331ui.p332a;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p232p.C3132a;
import p063c.p219j.p220a.p233q.p237d.C3144a;

/* renamed from: com.huantansheng.easyphotos.ui.a.f */
/* loaded from: classes.dex */
public class C5206f extends RecyclerView.AbstractC0679h {

    /* renamed from: a */
    private ArrayList<C3124c> f20211a;

    /* renamed from: b */
    private LayoutInflater f20212b;

    /* renamed from: c */
    private AbstractC5208b f20213c;

    /* renamed from: com.huantansheng.easyphotos.ui.a.f$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5207a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20214a;

        View$OnClickListenerC5207a(int i) {
            this.f20214a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5206f.this.f20213c.mo7925b(this.f20214a);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC5208b {
        /* renamed from: b */
        void mo7925b(int i);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.f$c */
    /* loaded from: classes.dex */
    public class C5209c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        ImageView f20216a;

        /* renamed from: b */
        TextView f20217b;

        public C5209c(View view) {
            super(view);
            this.f20216a = (ImageView) view.findViewById(C3108f.f12953y);
            this.f20217b = (TextView) view.findViewById(C3108f.f12949v0);
        }
    }

    public C5206f(Context context, ArrayList<C3124c> arrayList, AbstractC5208b abstractC5208b) {
        this.f20211a = arrayList;
        this.f20213c = abstractC5208b;
        this.f20212b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        ArrayList<C3124c> arrayList = this.f20211a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        C5209c c5209c;
        C3124c c3124c = this.f20211a.get(i);
        String str = c3124c.f13095c;
        String str2 = c3124c.f13096d;
        Uri uri = c3124c.f13093a;
        long j = c3124c.f13100h;
        boolean z = str.endsWith("gif") || str2.endsWith("gif");
        if (C3132a.f13137v && z) {
            c5209c = (C5209c) abstractC0675d0;
            C3132a.f13115A.mo15041d(c5209c.f20216a.getContext(), uri, c5209c.f20216a);
            c5209c.f20217b.setText(C3112j.f12976c);
        } else if (!C3132a.f13138w || !str2.contains("video")) {
            C5209c c5209c2 = (C5209c) abstractC0675d0;
            C3132a.f13115A.mo15042c(c5209c2.f20216a.getContext(), uri, c5209c2.f20216a);
            c5209c2.f20217b.setVisibility(8);
            ((C5209c) abstractC0675d0).f20216a.setOnClickListener(new View$OnClickListenerC5207a(i));
        } else {
            c5209c = (C5209c) abstractC0675d0;
            C3132a.f13115A.mo15042c(c5209c.f20216a.getContext(), uri, c5209c.f20216a);
            c5209c.f20217b.setText(C3144a.m14985a(j));
        }
        c5209c.f20217b.setVisibility(0);
        ((C5209c) abstractC0675d0).f20216a.setOnClickListener(new View$OnClickListenerC5207a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0675d0 mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5209c(this.f20212b.inflate(C3110h.f12968m, viewGroup, false));
    }
}
