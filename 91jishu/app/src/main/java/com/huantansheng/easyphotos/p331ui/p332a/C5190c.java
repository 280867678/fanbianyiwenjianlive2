package com.huantansheng.easyphotos.p331ui.p332a;

import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.github.chrisbanes.photoview.AbstractC4221g;
import com.github.chrisbanes.photoview.PhotoView;
import java.util.ArrayList;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p063c.p219j.p220a.p232p.C3132a;

/* renamed from: com.huantansheng.easyphotos.ui.a.c */
/* loaded from: classes.dex */
public class C5190c extends RecyclerView.AbstractC0679h<C5197g> {

    /* renamed from: a */
    private ArrayList<C3124c> f20180a;

    /* renamed from: b */
    private AbstractC5196f f20181b;

    /* renamed from: c */
    private LayoutInflater f20182c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5191a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Uri f20183a;

        /* renamed from: b */
        final /* synthetic */ String f20184b;

        View$OnClickListenerC5191a(Uri uri, String str) {
            this.f20183a = uri;
            this.f20184b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5190c.this.m7943e(view, this.f20183a, this.f20184b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5192b implements View.OnClickListener {
        View$OnClickListenerC5192b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5190c.this.f20181b.mo7940i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5193c implements View.OnClickListener {
        View$OnClickListenerC5193c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5190c.this.f20181b.mo7940i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$d */
    /* loaded from: classes.dex */
    public class C5194d implements SubsamplingScaleImageView.OnStateChangedListener {
        C5194d() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onCenterChanged(PointF pointF, int i) {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onScaleChanged(float f, int i) {
            C5190c.this.f20181b.mo7941B();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$e */
    /* loaded from: classes.dex */
    public class C5195e implements AbstractC4221g {
        C5195e() {
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4221g
        /* renamed from: a */
        public void mo7942a(float f, float f2, float f3) {
            C5190c.this.f20181b.mo7941B();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.c$f */
    /* loaded from: classes.dex */
    public interface AbstractC5196f {
        /* renamed from: B */
        void mo7941B();

        /* renamed from: i */
        void mo7940i();
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.c$g */
    /* loaded from: classes.dex */
    public class C5197g extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        public SubsamplingScaleImageView f20190a;

        /* renamed from: b */
        ImageView f20191b;

        /* renamed from: c */
        PhotoView f20192c;

        C5197g(View view) {
            super(view);
            this.f20190a = (SubsamplingScaleImageView) view.findViewById(C3108f.f12946u);
            this.f20192c = (PhotoView) view.findViewById(C3108f.f12954z);
            this.f20191b = (ImageView) view.findViewById(C3108f.f12880A);
        }
    }

    public C5190c(Context context, ArrayList<C3124c> arrayList, AbstractC5196f abstractC5196f) {
        this.f20180a = arrayList;
        this.f20182c = LayoutInflater.from(context);
        this.f20181b = abstractC5196f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m7943e(View view, Uri uri, String str) {
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
            intent.addFlags(2);
        }
        intent.setDataAndType(uri, str);
        context.startActivity(intent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: c */
    public void onBindViewHolder(C5197g c5197g, int i) {
        Uri uri = this.f20180a.get(i).f13093a;
        String str = this.f20180a.get(i).f13095c;
        String str2 = this.f20180a.get(i).f13096d;
        double d = this.f20180a.get(i).f13098f / this.f20180a.get(i).f13097e;
        c5197g.f20191b.setVisibility(8);
        c5197g.f20192c.setVisibility(8);
        c5197g.f20190a.setVisibility(8);
        if (str2.contains("video")) {
            c5197g.f20192c.setVisibility(0);
            C3132a.f13115A.mo15042c(c5197g.f20192c.getContext(), uri, c5197g.f20192c);
            c5197g.f20191b.setVisibility(0);
            c5197g.f20191b.setOnClickListener(new View$OnClickListenerC5191a(uri, str2));
        } else if (str.endsWith("gif") || str2.endsWith("gif")) {
            c5197g.f20192c.setVisibility(0);
            C3132a.f13115A.mo15043b(c5197g.f20192c.getContext(), uri, c5197g.f20192c);
        } else if (d > 2.3d) {
            c5197g.f20190a.setVisibility(0);
            c5197g.f20190a.setImage(ImageSource.uri(str));
        } else {
            c5197g.f20192c.setVisibility(0);
            C3132a.f13115A.mo15042c(c5197g.f20192c.getContext(), uri, c5197g.f20192c);
        }
        c5197g.f20190a.setOnClickListener(new View$OnClickListenerC5192b());
        c5197g.f20192c.setOnClickListener(new View$OnClickListenerC5193c());
        c5197g.f20190a.setOnStateChangedListener(new C5194d());
        c5197g.f20192c.setScale(1.0f);
        c5197g.f20192c.setOnScaleChangeListener(new C5195e());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: d */
    public C5197g mo26638onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5197g(this.f20182c.inflate(C3110h.f12965j, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f20180a.size();
    }
}
