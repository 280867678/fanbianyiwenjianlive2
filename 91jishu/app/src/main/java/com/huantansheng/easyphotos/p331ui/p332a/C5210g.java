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

/* renamed from: com.huantansheng.easyphotos.ui.a.g */
/* loaded from: classes.dex */
public class C5210g extends RecyclerView.AbstractC0679h {

    /* renamed from: a */
    private ArrayList<C3124c> f20219a;

    /* renamed from: b */
    private LayoutInflater f20220b;

    /* renamed from: c */
    private AbstractC5212b f20221c;

    /* renamed from: com.huantansheng.easyphotos.ui.a.g$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5211a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20222a;

        View$OnClickListenerC5211a(int i) {
            this.f20222a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5210g.this.f20221c.mo7923C(this.f20222a);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC5212b {
        /* renamed from: C */
        void mo7923C(int i);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.g$c */
    /* loaded from: classes.dex */
    public class C5213c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        ImageView f20224a;

        /* renamed from: b */
        ImageView f20225b;

        /* renamed from: c */
        TextView f20226c;

        public C5213c(View view) {
            super(view);
            this.f20224a = (ImageView) view.findViewById(C3108f.f12953y);
            this.f20225b = (ImageView) view.findViewById(C3108f.f12938q);
            this.f20226c = (TextView) view.findViewById(C3108f.f12949v0);
        }
    }

    public C5210g(Context context, ArrayList<C3124c> arrayList, AbstractC5212b abstractC5212b) {
        this.f20219a = arrayList;
        this.f20221c = abstractC5212b;
        this.f20220b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        ArrayList<C3124c> arrayList = this.f20219a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        C5213c c5213c;
        C3124c c3124c = this.f20219a.get(i);
        String str = c3124c.f13095c;
        String str2 = c3124c.f13096d;
        Uri uri = c3124c.f13093a;
        long j = c3124c.f13100h;
        boolean z = str.endsWith("gif") || str2.endsWith("gif");
        if (C3132a.f13137v && z) {
            c5213c = (C5213c) abstractC0675d0;
            C3132a.f13115A.mo15041d(c5213c.f20224a.getContext(), uri, c5213c.f20224a);
            c5213c.f20226c.setText(C3112j.f12976c);
        } else if (!C3132a.f13138w || !str2.contains("video")) {
            C5213c c5213c2 = (C5213c) abstractC0675d0;
            C3132a.f13115A.mo15042c(c5213c2.f20224a.getContext(), uri, c5213c2.f20224a);
            c5213c2.f20226c.setVisibility(8);
            ((C5213c) abstractC0675d0).f20225b.setOnClickListener(new View$OnClickListenerC5211a(i));
        } else {
            c5213c = (C5213c) abstractC0675d0;
            C3132a.f13115A.mo15042c(c5213c.f20224a.getContext(), uri, c5213c.f20224a);
            c5213c.f20226c.setText(C3144a.m14985a(j));
        }
        c5213c.f20226c.setVisibility(0);
        ((C5213c) abstractC0675d0).f20225b.setOnClickListener(new View$OnClickListenerC5211a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0675d0 mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5213c(this.f20220b.inflate(C3110h.f12969n, viewGroup, false));
    }
}
