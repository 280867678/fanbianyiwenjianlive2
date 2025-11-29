package com.huantansheng.easyphotos.p332ui.p333a;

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
import com.github.chrisbanes.photoview.AbstractC4199g;
import com.github.chrisbanes.photoview.PhotoView;
import java.util.ArrayList;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p063c.p219j.p220a.p232p.C3114a;

/* renamed from: com.huantansheng.easyphotos.ui.a.c */
/* loaded from: classes.dex */
public class C5165c extends RecyclerView.AbstractC0662h<C5172g> {

    /* renamed from: a */
    private ArrayList<C3106c> f20167a;

    /* renamed from: b */
    private AbstractC5171f f20168b;

    /* renamed from: c */
    private LayoutInflater f20169c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5166a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Uri f20170a;

        /* renamed from: b */
        final /* synthetic */ String f20171b;

        View$OnClickListenerC5166a(Uri uri, String str) {
            this.f20170a = uri;
            this.f20171b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5165c.this.m23291e(view, this.f20170a, this.f20171b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5167b implements View.OnClickListener {
        View$OnClickListenerC5167b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5165c.this.f20168b.mo18699i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$c */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC5168c implements View.OnClickListener {
        View$OnClickListenerC5168c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5165c.this.f20168b.mo18699i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$d */
    /* loaded from: classes.dex */
    public class C5169d implements SubsamplingScaleImageView.OnStateChangedListener {
        C5169d() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onCenterChanged(PointF pointF, int i) {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onScaleChanged(float f, int i) {
            C5165c.this.f20168b.mo18698B();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.ui.a.c$e */
    /* loaded from: classes.dex */
    public class C5170e implements AbstractC4199g {
        C5170e() {
        }

        @Override // com.github.chrisbanes.photoview.AbstractC4199g
        /* renamed from: a */
        public void mo14948a(float f, float f2, float f3) {
            C5165c.this.f20168b.mo18698B();
        }
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.c$f */
    /* loaded from: classes.dex */
    public interface AbstractC5171f {
        /* renamed from: B */
        void mo18698B();

        /* renamed from: i */
        void mo18699i();
    }

    /* renamed from: com.huantansheng.easyphotos.ui.a.c$g */
    /* loaded from: classes.dex */
    public class C5172g extends RecyclerView.AbstractC0658d0 {

        /* renamed from: a */
        public SubsamplingScaleImageView f20177a;

        /* renamed from: b */
        ImageView f20178b;

        /* renamed from: c */
        PhotoView f20179c;

        C5172g(View view) {
            super(view);
            this.f20177a = (SubsamplingScaleImageView) view.findViewById(C3090f.f12940u);
            this.f20179c = (PhotoView) view.findViewById(C3090f.f12948z);
            this.f20178b = (ImageView) view.findViewById(C3090f.f12874A);
        }
    }

    public C5165c(Context context, ArrayList<C3106c> arrayList, AbstractC5171f abstractC5171f) {
        this.f20167a = arrayList;
        this.f20169c = LayoutInflater.from(context);
        this.f20168b = abstractC5171f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m23291e(View view, Uri uri, String str) {
        Context context = view.getContext();
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
            intent.addFlags(2);
        }
        intent.setDataAndType(uri, str);
        context.startActivity(intent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: c */
    public void onBindViewHolder(C5172g c5172g, int i) {
        Uri uri = this.f20167a.get(i).f13087a;
        String str = this.f20167a.get(i).f13089c;
        String str2 = this.f20167a.get(i).f13090d;
        double d = this.f20167a.get(i).f13092f / this.f20167a.get(i).f13091e;
        c5172g.f20178b.setVisibility(8);
        c5172g.f20179c.setVisibility(8);
        c5172g.f20177a.setVisibility(8);
        if (str2.contains("video")) {
            c5172g.f20179c.setVisibility(0);
            C3114a.f13109A.mo6773c(c5172g.f20179c.getContext(), uri, c5172g.f20179c);
            c5172g.f20178b.setVisibility(0);
            c5172g.f20178b.setOnClickListener(new View$OnClickListenerC5166a(uri, str2));
        } else if (str.endsWith("gif") || str2.endsWith("gif")) {
            c5172g.f20179c.setVisibility(0);
            C3114a.f13109A.mo6772b(c5172g.f20179c.getContext(), uri, c5172g.f20179c);
        } else if (d > 2.3d) {
            c5172g.f20177a.setVisibility(0);
            c5172g.f20177a.setImage(ImageSource.uri(str));
        } else {
            c5172g.f20179c.setVisibility(0);
            C3114a.f13109A.mo6773c(c5172g.f20179c.getContext(), uri, c5172g.f20179c);
        }
        c5172g.f20177a.setOnClickListener(new View$OnClickListenerC5167b());
        c5172g.f20179c.setOnClickListener(new View$OnClickListenerC5168c());
        c5172g.f20177a.setOnStateChangedListener(new C5169d());
        c5172g.f20179c.setScale(1.0f);
        c5172g.f20179c.setOnScaleChangeListener(new C5170e());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    /* renamed from: d */
    public C5172g mo33103onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C5172g(this.f20169c.inflate(C3092h.f12959j, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0662h
    public int getItemCount() {
        return this.f20167a.size();
    }
}
