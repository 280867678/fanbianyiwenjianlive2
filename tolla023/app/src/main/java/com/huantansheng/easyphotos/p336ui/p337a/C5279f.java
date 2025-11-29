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

/* renamed from: com.huantansheng.easyphotos.ui.a.f */
/* loaded from: classes.dex */
public class C5279f extends RecyclerView.AbstractC0679h {

    /* renamed from: a */
    private ArrayList<C3148c> f20384a;

    /* renamed from: b */
    private LayoutInflater f20385b;

    /* renamed from: c */
    private AbstractC5281b f20386c;

    /* renamed from: com.huantansheng.easyphotos.ui.a.f$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5280a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20387a;

        View$OnClickListenerC5280a(int i) {
            this.f20387a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5279f.this.f20386c.mo8835b(this.f20387a);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC5281b {
        /* renamed from: b */
        void mo8835b(int i);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.f$c */
    /* loaded from: classes.dex */
    public class C5282c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        ImageView f20389a;

        /* renamed from: b */
        TextView f20390b;

        public C5282c(View view) {
            super(view);
            this.f20389a = (ImageView) view.findViewById(C3132f.f12981y);
            this.f20390b = (TextView) view.findViewById(C3132f.f12977v0);
        }
    }

    public C5279f(Context context, ArrayList<C3148c> arrayList, AbstractC5281b abstractC5281b) {
        this.f20384a = arrayList;
        this.f20386c = abstractC5281b;
        this.f20385b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        ArrayList<C3148c> arrayList = this.f20384a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public void onBindViewHolder(RecyclerView.AbstractC0675d0 abstractC0675d0, int i) {
        C5282c c5282c;
        C3148c c3148c = this.f20384a.get(i);
        String str = c3148c.f13123c;
        String str2 = c3148c.f13124d;
        Uri uri = c3148c.f13121a;
        long j = c3148c.f13128h;
        boolean z = str.endsWith("gif") || str2.endsWith("gif");
        if (C3156a.f13165v && z) {
            c5282c = (C5282c) abstractC0675d0;
            C3156a.f13143A.mo16042d(c5282c.f20389a.getContext(), uri, c5282c.f20389a);
            c5282c.f20390b.setText(C3136j.f13004c);
        } else if (!C3156a.f13166w || !str2.contains("video")) {
            C5282c c5282c2 = (C5282c) abstractC0675d0;
            C3156a.f13143A.mo16043c(c5282c2.f20389a.getContext(), uri, c5282c2.f20389a);
            c5282c2.f20390b.setVisibility(8);
            ((C5282c) abstractC0675d0).f20389a.setOnClickListener(new View$OnClickListenerC5280a(i));
        } else {
            c5282c = (C5282c) abstractC0675d0;
            C3156a.f13143A.mo16043c(c5282c.f20389a.getContext(), uri, c5282c.f20389a);
            c5282c.f20390b.setText(C3168a.m15986a(j));
        }
        c5282c.f20390b.setVisibility(0);
        ((C5282c) abstractC0675d0).f20389a.setOnClickListener(new View$OnClickListenerC5280a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0675d0 mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5282c(this.f20385b.inflate(C3134h.f12996m, viewGroup, false));
    }
}
