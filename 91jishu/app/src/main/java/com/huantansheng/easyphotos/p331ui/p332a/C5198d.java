package com.huantansheng.easyphotos.p331ui.p332a;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p331ui.widget.PressedImageView;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p231o.C3131a;
import p063c.p219j.p220a.p232p.C3132a;
import p063c.p219j.p220a.p233q.p237d.C3144a;

/* renamed from: com.huantansheng.easyphotos.ui.a.d */
/* loaded from: classes.dex */
public class C5198d extends RecyclerView.AbstractC0679h<C5201c> {

    /* renamed from: a */
    private LayoutInflater f20194a;

    /* renamed from: b */
    private AbstractC5200b f20195b;

    /* renamed from: c */
    private int f20196c = -1;

    /* renamed from: com.huantansheng.easyphotos.ui.a.d$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5199a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20197a;

        View$OnClickListenerC5199a(int i) {
            C5198d.this = r1;
            this.f20197a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5198d.this.f20195b.mo7935b(this.f20197a);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC5200b {
        /* renamed from: b */
        void mo7935b(int i);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.d$c */
    /* loaded from: classes.dex */
    public class C5201c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        PressedImageView f20199a;

        /* renamed from: b */
        View f20200b;

        /* renamed from: c */
        TextView f20201c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5201c(View view) {
            super(view);
            C5198d.this = r1;
            this.f20199a = (PressedImageView) view.findViewById(C3108f.f12953y);
            this.f20200b = view.findViewById(C3108f.f12951w0);
            this.f20201c = (TextView) view.findViewById(C3108f.f12949v0);
        }
    }

    public C5198d(Context context, AbstractC5200b abstractC5200b) {
        this.f20194a = LayoutInflater.from(context);
        this.f20195b = abstractC5200b;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBindViewHolder(C5201c c5201c, int i) {
        String m15011e = C3131a.m15011e(i);
        String m15010f = C3131a.m15010f(i);
        Uri m15009g = C3131a.m15009g(i);
        long m15012d = C3131a.m15012d(i);
        boolean z = m15011e.endsWith("gif") || m15010f.endsWith("gif");
        if (C3132a.f13137v && z) {
            C3132a.f13115A.mo15041d(c5201c.f20199a.getContext(), m15009g, c5201c.f20199a);
            c5201c.f20201c.setText(C3112j.f12976c);
        } else if (!C3132a.f13138w || !m15010f.contains("video")) {
            C3132a.f13115A.mo15042c(c5201c.f20199a.getContext(), m15009g, c5201c.f20199a);
            c5201c.f20201c.setVisibility(8);
            if (this.f20196c != i) {
                c5201c.f20200b.setVisibility(0);
            } else {
                c5201c.f20200b.setVisibility(8);
            }
            c5201c.f20199a.setOnClickListener(new View$OnClickListenerC5199a(i));
        } else {
            C3132a.f13115A.mo15042c(c5201c.f20199a.getContext(), m15009g, c5201c.f20199a);
            c5201c.f20201c.setText(C3144a.m14985a(m15012d));
        }
        c5201c.f20201c.setVisibility(0);
        if (this.f20196c != i) {
        }
        c5201c.f20199a.setOnClickListener(new View$OnClickListenerC5199a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: c */
    public C5201c mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5201c(this.f20194a.inflate(C3110h.f12966k, viewGroup, false));
    }

    /* renamed from: d */
    public void m7936d(int i) {
        if (this.f20196c == i) {
            return;
        }
        this.f20196c = i;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return C3131a.m15013c();
    }
}
