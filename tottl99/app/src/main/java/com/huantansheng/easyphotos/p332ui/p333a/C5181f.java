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

/* renamed from: com.huantansheng.easyphotos.ui.a.f */
/* loaded from: classes.dex */
public class C5181f extends RecyclerView.AbstractC0662h {

    /* renamed from: a */
    private ArrayList<C3106c> f20198a;

    /* renamed from: b */
    private LayoutInflater f20199b;

    /* renamed from: c */
    private AbstractC5183b f20200c;

    /* renamed from: com.huantansheng.easyphotos.ui.a.f$a */
    /* loaded from: classes.dex */
    class View$OnClickListenerC5182a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20201a;

        View$OnClickListenerC5182a(int i) {
            this.f20201a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5181f.this.f20200c.mo18722b(this.f20201a);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC5183b {
        /* renamed from: b */
        void mo18722b(int i);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.f$c */
    /* loaded from: classes.dex */
    public class C5184c extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        ImageView f20203a;

        /* renamed from: b */
        TextView f20204b;

        public C5184c(View view) {
            super(view);
            this.f20203a = (ImageView) view.findViewById(C3090f.f12947y);
            this.f20204b = (TextView) view.findViewById(C3090f.f12943v0);
        }
    }

    public C5181f(Context context, ArrayList<C3106c> arrayList, AbstractC5183b abstractC5183b) {
        this.f20198a = arrayList;
        this.f20200c = abstractC5183b;
        this.f20199b = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        ArrayList<C3106c> arrayList = this.f20198a;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public void onBindViewHolder(RecyclerView.AbstractC0658d0 abstractC0658d0, int i) {
        C5184c c5184c;
        C3106c c3106c = this.f20198a.get(i);
        String str = c3106c.f13089c;
        String str2 = c3106c.f13090d;
        Uri uri = c3106c.f13087a;
        long j = c3106c.f13094h;
        boolean z = str.endsWith("gif") || str2.endsWith("gif");
        if (C3114a.f13131v && z) {
            c5184c = (C5184c) abstractC0658d0;
            C3114a.f13109A.mo6774d(c5184c.f20203a.getContext(), uri, c5184c.f20203a);
            c5184c.f20204b.setText(C3094j.f12970c);
        } else if (!C3114a.f13132w || !str2.contains("video")) {
            C5184c c5184c2 = (C5184c) abstractC0658d0;
            C3114a.f13109A.mo6773c(c5184c2.f20203a.getContext(), uri, c5184c2.f20203a);
            c5184c2.f20204b.setVisibility(8);
            ((C5184c) abstractC0658d0).f20203a.setOnClickListener(new View$OnClickListenerC5182a(i));
        } else {
            c5184c = (C5184c) abstractC0658d0;
            C3114a.f13109A.mo6773c(c5184c.f20203a.getContext(), uri, c5184c.f20203a);
            c5184c.f20204b.setText(C3126a.m14782a(j));
        }
        c5184c.f20204b.setVisibility(0);
        ((C5184c) abstractC0658d0).f20203a.setOnClickListener(new View$OnClickListenerC5182a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: onCreateViewHolder */
    public RecyclerView.AbstractC0658d0 mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5184c(this.f20199b.inflate(C3092h.f12962m, viewGroup, false));
    }
}
