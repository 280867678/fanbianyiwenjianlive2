package com.huantansheng.easyphotos.p336ui.p337a;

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
import com.github.chrisbanes.photoview.AbstractC4294g;
import com.github.chrisbanes.photoview.PhotoView;
import java.util.ArrayList;
import p063c.p221k.p222a.C3132f;
import p063c.p221k.p222a.C3134h;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p063c.p221k.p222a.p234p.C3156a;

/* renamed from: com.huantansheng.easyphotos.ui.a.c */
/* loaded from: classes.dex */
public class C5263c extends RecyclerView.AbstractC0679h<C5270g> {

    /* renamed from: a */
    private ArrayList<C3148c> f20353a;

    /* renamed from: b */
    private AbstractC5269f f20354b;

    /* renamed from: c */
    private LayoutInflater f20355c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5264a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Uri f20356a;

        /* renamed from: b */
        final /* synthetic */ String f20357b;

        View$OnClickListenerC5264a(Uri uri, String str) {
            this.f20356a = uri;
            this.f20357b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5263c.this.m8853e(view, this.f20356a, this.f20357b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5265b implements View.OnClickListener {
        View$OnClickListenerC5265b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5263c.this.f20354b.mo8850j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5266c implements View.OnClickListener {
        View$OnClickListenerC5266c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5263c.this.f20354b.mo8850j();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$d */
    /* loaded from: classes.dex */
    public class C5267d implements SubsamplingScaleImageView.OnStateChangedListener {
        C5267d() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onCenterChanged(PointF pointF, int i) {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onScaleChanged(float f, int i) {
            C5263c.this.f20354b.mo8851I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$e */
    /* loaded from: classes.dex */
    public class C5268e implements AbstractC4294g {
        C5268e() {
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4294g
        /* renamed from: a */
        public void mo8852a(float f, float f2, float f3) {
            C5263c.this.f20354b.mo8851I();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.c$f */
    /* loaded from: classes.dex */
    public interface AbstractC5269f {
        /* renamed from: I */
        void mo8851I();

        /* renamed from: j */
        void mo8850j();
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.c$g */
    /* loaded from: classes.dex */
    public class C5270g extends RecyclerView.AbstractC0675d0 {

        /* renamed from: a */
        public SubsamplingScaleImageView f20363a;

        /* renamed from: b */
        ImageView f20364b;

        /* renamed from: c */
        PhotoView f20365c;

        C5270g(View view) {
            super(view);
            this.f20363a = (SubsamplingScaleImageView) view.findViewById(C3132f.f12974u);
            this.f20365c = (PhotoView) view.findViewById(C3132f.f12982z);
            this.f20364b = (ImageView) view.findViewById(C3132f.f12908A);
        }
    }

    public C5263c(Context context, ArrayList<C3148c> arrayList, AbstractC5269f abstractC5269f) {
        this.f20353a = arrayList;
        this.f20355c = LayoutInflater.from(context);
        this.f20354b = abstractC5269f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m8853e(View view, Uri uri, String str) {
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
    public void onBindViewHolder(C5270g c5270g, int i) {
        Uri uri = this.f20353a.get(i).f13121a;
        String str = this.f20353a.get(i).f13123c;
        String str2 = this.f20353a.get(i).f13124d;
        double d = this.f20353a.get(i).f13126f / this.f20353a.get(i).f13125e;
        c5270g.f20364b.setVisibility(8);
        c5270g.f20365c.setVisibility(8);
        c5270g.f20363a.setVisibility(8);
        if (str2.contains("video")) {
            c5270g.f20365c.setVisibility(0);
            C3156a.f13143A.mo16043c(c5270g.f20365c.getContext(), uri, c5270g.f20365c);
            c5270g.f20364b.setVisibility(0);
            c5270g.f20364b.setOnClickListener(new View$OnClickListenerC5264a(uri, str2));
        } else if (str.endsWith("gif") || str2.endsWith("gif")) {
            c5270g.f20365c.setVisibility(0);
            C3156a.f13143A.mo16044b(c5270g.f20365c.getContext(), uri, c5270g.f20365c);
        } else if (d > 2.3d) {
            c5270g.f20363a.setVisibility(0);
            c5270g.f20363a.setImage(ImageSource.uri(str));
        } else {
            c5270g.f20365c.setVisibility(0);
            C3156a.f13143A.mo16043c(c5270g.f20365c.getContext(), uri, c5270g.f20365c);
        }
        c5270g.f20363a.setOnClickListener(new View$OnClickListenerC5265b());
        c5270g.f20365c.setOnClickListener(new View$OnClickListenerC5266c());
        c5270g.f20363a.setOnStateChangedListener(new C5267d());
        c5270g.f20365c.setScale(1.0f);
        c5270g.f20365c.setOnScaleChangeListener(new C5268e());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    /* renamed from: d */
    public C5270g mo27673onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5270g(this.f20355c.inflate(C3134h.f12993j, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0679h
    public int getItemCount() {
        return this.f20353a.size();
    }
}
