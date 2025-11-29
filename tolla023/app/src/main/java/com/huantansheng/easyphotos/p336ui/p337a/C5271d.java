package com.huantansheng.easyphotos.p336ui.p337a;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p336ui.widget.PressedImageView;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p233o.C3155a;
import p063c.p221k.p222a.p234p.C3156a;
import p063c.p221k.p222a.p235q.p239d.C3168a;

/* renamed from: com.huantansheng.easyphotos.ui.a.d */
/* loaded from: classes.dex */
public class C5271d extends RecyclerView.AbstractC0679h<C5274c> {

    /* renamed from: a */
    private LayoutInflater f20367a;

    /* renamed from: b */
    private AbstractC5273b f20368b;

    /* renamed from: c */
    private int f20369c = -1;

    /* renamed from: com.huantansheng.easyphotos.ui.a.d$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5272a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f20370a;

        View$OnClickListenerC5272a(int i) {
            C5271d.this = r1;
            this.f20370a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5271d.this.f20368b.mo8845b(this.f20370a);
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC5273b {
        /* renamed from: b */
        void mo8845b(int i);
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.d$c */
    /* loaded from: classes.dex */
    public class C5274c extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        PressedImageView f20372a;

        /* renamed from: b */
        View f20373b;

        /* renamed from: c */
        TextView f20374c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5274c(View view) {
            super(view);
            C5271d.this = r1;
            this.f20372a = (PressedImageView) view.findViewById(C3132f.f12981y);
            this.f20373b = view.findViewById(C3132f.f12979w0);
            this.f20374c = (TextView) view.findViewById(C3132f.f12977v0);
        }
    }

    public C5271d(Context context, AbstractC5273b abstractC5273b) {
        this.f20367a = LayoutInflater.from(context);
        this.f20368b = abstractC5273b;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBindViewHolder(C5274c c5274c, int i) {
        String m16012e = C3155a.m16012e(i);
        String m16011f = C3155a.m16011f(i);
        Uri m16010g = C3155a.m16010g(i);
        long m16013d = C3155a.m16013d(i);
        boolean z = m16012e.endsWith("gif") || m16011f.endsWith("gif");
        if (C3156a.f13165v && z) {
            C3156a.f13143A.mo16042d(c5274c.f20372a.getContext(), m16010g, c5274c.f20372a);
            c5274c.f20374c.setText(C3136j.f13004c);
        } else if (!C3156a.f13166w || !m16011f.contains("video")) {
            C3156a.f13143A.mo16043c(c5274c.f20372a.getContext(), m16010g, c5274c.f20372a);
            c5274c.f20374c.setVisibility(8);
            if (this.f20369c != i) {
                c5274c.f20373b.setVisibility(0);
            } else {
                c5274c.f20373b.setVisibility(8);
            }
            c5274c.f20372a.setOnClickListener(new View$OnClickListenerC5272a(i));
        } else {
            C3156a.f13143A.mo16043c(c5274c.f20372a.getContext(), m16010g, c5274c.f20372a);
            c5274c.f20374c.setText(C3168a.m15986a(m16013d));
        }
        c5274c.f20374c.setVisibility(0);
        if (this.f20369c != i) {
        }
        c5274c.f20372a.setOnClickListener(new View$OnClickListenerC5272a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: c */
    public C5274c mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5274c(this.f20367a.inflate(C3134h.f12994k, viewGroup, false));
    }

    /* renamed from: d */
    public void m8846d(int i) {
        if (this.f20369c == i) {
            return;
        }
        this.f20369c = i;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return C3155a.m16014c();
    }
}
