package com.huantansheng.easyphotos.p332ui.p333a;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p232p.C3114a;
import p063c.p219j.p220a.p233q.p237d.C3126a;

/* renamed from: com.huantansheng.easyphotos.ui.a.g */
/* loaded from: classes.dex */
public class C5185g extends RecyclerView.AbstractC0662h {

    /* renamed from: a */
    private ArrayList<C3106c> f20206a;

    /* renamed from: b */
    private LayoutInflater f20207b;

    /* renamed from: c */
    private AbstractC5187b f20208c;

    /* renamed from: com.huantansheng.easyphotos.ui.a.g$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5186a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20209a;

        View$OnClickListenerC5186a(int i) {
            this.f20209a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5185g.this.f20208c.mo18721C(this.f20209a);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC5187b {
        /* renamed from: C */
        void mo18721C(int i);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.g$c */
    /* loaded from: classes.dex */
    public class C5188c extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        ImageView f20211a;

        /* renamed from: b */
        ImageView f20212b;

        /* renamed from: c */
        TextView f20213c;

        public C5188c(View view) {
            super(view);
            this.f20211a = (ImageView) view.findViewById(C3090f.f12947y);
            this.f20212b = (ImageView) view.findViewById(C3090f.f12932q);
            this.f20213c = (TextView) view.findViewById(C3090f.f12943v0);
        }
    }

    public C5185g(Context context, ArrayList<C3106c> arrayList, AbstractC5187b abstractC5187b) {
        this.f20206a = arrayList;
        this.f20208c = abstractC5187b;
        this.f20207b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        ArrayList<C3106c> arrayList = this.f20206a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public void onBindViewHolder(RecyclerView.AbstractC0658d0 abstractC0658d0, int i) {
        C5188c c5188c;
        C3106c c3106c = this.f20206a.get(i);
        String str = c3106c.f13089c;
        String str2 = c3106c.f13090d;
        Uri uri = c3106c.f13087a;
        long j = c3106c.f13094h;
        boolean z = str.endsWith("gif") || str2.endsWith("gif");
        if (C3114a.f13131v && z) {
            c5188c = (C5188c) abstractC0658d0;
            C3114a.f13109A.mo6774d(c5188c.f20211a.getContext(), uri, c5188c.f20211a);
            c5188c.f20213c.setText(C3094j.f12970c);
        } else if (!C3114a.f13132w || !str2.contains("video")) {
            C5188c c5188c2 = (C5188c) abstractC0658d0;
            C3114a.f13109A.mo6773c(c5188c2.f20211a.getContext(), uri, c5188c2.f20211a);
            c5188c2.f20213c.setVisibility(8);
            ((C5188c) abstractC0658d0).f20212b.setOnClickListener(new View$OnClickListenerC5186a(i));
        } else {
            c5188c = (C5188c) abstractC0658d0;
            C3114a.f13109A.mo6773c(c5188c.f20211a.getContext(), uri, c5188c.f20211a);
            c5188c.f20213c.setText(C3126a.m14782a(j));
        }
        c5188c.f20213c.setVisibility(0);
        ((C5188c) abstractC0658d0).f20212b.setOnClickListener(new View$OnClickListenerC5186a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0658d0 mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5188c(this.f20207b.inflate(C3092h.f12963n, viewGroup, false));
    }
}
