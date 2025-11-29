package com.huantansheng.easyphotos.p336ui.p337a;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p234p.C3156a;
import p063c.p221k.p222a.p235q.p239d.C3168a;

/* renamed from: com.huantansheng.easyphotos.ui.a.g */
/* loaded from: classes.dex */
public class C5283g extends RecyclerView.AbstractC0679h {

    /* renamed from: a */
    private ArrayList<C3148c> f20392a;

    /* renamed from: b */
    private LayoutInflater f20393b;

    /* renamed from: c */
    private AbstractC5285b f20394c;

    /* renamed from: com.huantansheng.easyphotos.ui.a.g$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5284a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20395a;

        View$OnClickListenerC5284a(int i) {
            this.f20395a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5283g.this.f20394c.mo8833J(this.f20395a);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC5285b {
        /* renamed from: J */
        void mo8833J(int i);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.g$c */
    /* loaded from: classes.dex */
    public class C5286c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        ImageView f20397a;

        /* renamed from: b */
        ImageView f20398b;

        /* renamed from: c */
        TextView f20399c;

        public C5286c(View view) {
            super(view);
            this.f20397a = (ImageView) view.findViewById(C3132f.f12981y);
            this.f20398b = (ImageView) view.findViewById(C3132f.f12966q);
            this.f20399c = (TextView) view.findViewById(C3132f.f12977v0);
        }
    }

    public C5283g(Context context, ArrayList<C3148c> arrayList, AbstractC5285b abstractC5285b) {
        this.f20392a = arrayList;
        this.f20394c = abstractC5285b;
        this.f20393b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        ArrayList<C3148c> arrayList = this.f20392a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        C5286c c5286c;
        C3148c c3148c = this.f20392a.get(i);
        String str = c3148c.f13123c;
        String str2 = c3148c.f13124d;
        Uri uri = c3148c.f13121a;
        long j = c3148c.f13128h;
        boolean z = str.endsWith("gif") || str2.endsWith("gif");
        if (C3156a.f13165v && z) {
            c5286c = (C5286c) abstractC0675d0;
            C3156a.f13143A.mo16042d(c5286c.f20397a.getContext(), uri, c5286c.f20397a);
            c5286c.f20399c.setText(C3136j.f13004c);
        } else if (!C3156a.f13166w || !str2.contains("video")) {
            C5286c c5286c2 = (C5286c) abstractC0675d0;
            C3156a.f13143A.mo16043c(c5286c2.f20397a.getContext(), uri, c5286c2.f20397a);
            c5286c2.f20399c.setVisibility(8);
            ((C5286c) abstractC0675d0).f20398b.setOnClickListener(new View$OnClickListenerC5284a(i));
        } else {
            c5286c = (C5286c) abstractC0675d0;
            C3156a.f13143A.mo16043c(c5286c.f20397a.getContext(), uri, c5286c.f20397a);
            c5286c.f20399c.setText(C3168a.m15986a(j));
        }
        c5286c.f20399c.setVisibility(0);
        ((C5286c) abstractC0675d0).f20398b.setOnClickListener(new View$OnClickListenerC5284a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0675d0 mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5286c(this.f20393b.inflate(C3134h.f12997n, viewGroup, false));
    }
}
