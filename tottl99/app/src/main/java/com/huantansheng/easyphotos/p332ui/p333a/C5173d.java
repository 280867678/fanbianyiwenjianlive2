package com.huantansheng.easyphotos.p332ui.p333a;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p332ui.widget.PressedImageView;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p231o.C3113a;
import p063c.p219j.p220a.p232p.C3114a;
import p063c.p219j.p220a.p233q.p237d.C3126a;

/* renamed from: com.huantansheng.easyphotos.ui.a.d */
/* loaded from: classes.dex */
public class C5173d extends RecyclerView.AbstractC0662h<C5176c> {

    /* renamed from: a */
    private LayoutInflater f20181a;

    /* renamed from: b */
    private AbstractC5175b f20182b;

    /* renamed from: c */
    private int f20183c = -1;

    /* renamed from: com.huantansheng.easyphotos.ui.a.d$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5174a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20184a;

        View$OnClickListenerC5174a(int i) {
            C5173d.this = r1;
            this.f20184a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5173d.this.f20182b.mo18709b(this.f20184a);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC5175b {
        /* renamed from: b */
        void mo18709b(int i);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.d$c */
    /* loaded from: classes.dex */
    public class C5176c extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        PressedImageView f20186a;

        /* renamed from: b */
        View f20187b;

        /* renamed from: c */
        TextView f20188c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5176c(View view) {
            super(view);
            C5173d.this = r1;
            this.f20186a = (PressedImageView) view.findViewById(C3090f.f12947y);
            this.f20187b = view.findViewById(C3090f.f12945w0);
            this.f20188c = (TextView) view.findViewById(C3090f.f12943v0);
        }
    }

    public C5173d(Context context, AbstractC5175b abstractC5175b) {
        this.f20181a = LayoutInflater.from(context);
        this.f20182b = abstractC5175b;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBindViewHolder(C5176c c5176c, int i) {
        String m14753e = C3113a.m14753e(i);
        String m14754f = C3113a.m14754f(i);
        Uri m14755g = C3113a.m14755g(i);
        long m14752d = C3113a.m14752d(i);
        boolean z = m14753e.endsWith("gif") || m14754f.endsWith("gif");
        if (C3114a.f13131v && z) {
            C3114a.f13109A.mo6774d(c5176c.f20186a.getContext(), m14755g, c5176c.f20186a);
            c5176c.f20188c.setText(C3094j.f12970c);
        } else if (!C3114a.f13132w || !m14754f.contains("video")) {
            C3114a.f13109A.mo6773c(c5176c.f20186a.getContext(), m14755g, c5176c.f20186a);
            c5176c.f20188c.setVisibility(8);
            if (this.f20183c != i) {
                c5176c.f20187b.setVisibility(0);
            } else {
                c5176c.f20187b.setVisibility(8);
            }
            c5176c.f20186a.setOnClickListener(new View$OnClickListenerC5174a(i));
        } else {
            C3114a.f13109A.mo6773c(c5176c.f20186a.getContext(), m14755g, c5176c.f20186a);
            c5176c.f20188c.setText(C3126a.m14782a(m14752d));
        }
        c5176c.f20188c.setVisibility(0);
        if (this.f20183c != i) {
        }
        c5176c.f20186a.setOnClickListener(new View$OnClickListenerC5174a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: c */
    public C5176c mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5176c(this.f20181a.inflate(C3092h.f12960k, viewGroup, false));
    }

    /* renamed from: d */
    public void mo18740d(int i) {
        if (this.f20183c == i) {
            return;
        }
        this.f20183c = i;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        return C3113a.m14751c();
    }
}
