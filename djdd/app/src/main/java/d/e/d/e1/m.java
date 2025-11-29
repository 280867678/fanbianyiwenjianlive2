package d.e.d.e1;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.duoduo.data.model.s;
import com.duoduo.dj.App;
import com.duoduo.ui.widgets.RoundImageView;
import com.duoduo.util.k0;
import com.duoduo.util.w;
import com.shoujiduoduo.dj.R;
import d.b.a.k;
import d.b.a.u.k.l;
import d.b.a.u.l.f;
import d.e.a.a.c;
import d.e.d.o;

/* compiled from: SongMenuRecommendFragment.java */
/* loaded from: classes.dex */
public class m extends d.e.d.h1.c {
    public static final String PARAM_KEY_DATA = "ParamKeyData";
    private s v0;

    /* compiled from: SongMenuRecommendFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o.b(m.this.b());
        }
    }

    /* compiled from: SongMenuRecommendFragment.java */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bitmap f8388a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f8389b;

        /* compiled from: SongMenuRecommendFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bitmap f8391e;

            a(Bitmap bitmap) {
                this.f8391e = bitmap;
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                b.this.f8389b.setBackground(new BitmapDrawable(this.f8391e));
            }
        }

        b(Bitmap bitmap, View view) {
            this.f8388a = bitmap;
            this.f8389b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.e.a.a.c.b().a(new a(com.duoduo.util.u0.b.a(this.f8388a, 65)));
        }
    }

    /* compiled from: SongMenuRecommendFragment.java */
    /* loaded from: classes.dex */
    class c extends l<Bitmap> {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f8393d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SongMenuRecommendFragment.java */
        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bitmap f8395a;

            /* compiled from: SongMenuRecommendFragment.java */
            /* renamed from: d.e.d.e1.m$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0227a extends c.d {

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ Bitmap f8397e;

                C0227a(Bitmap bitmap) {
                    this.f8397e = bitmap;
                }

                @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
                public void a() {
                    c.this.f8393d.setBackground(new BitmapDrawable(this.f8397e));
                }
            }

            a(Bitmap bitmap) {
                this.f8395a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.e.a.a.c.b().a(new C0227a(com.duoduo.util.u0.b.a(this.f8395a, 25)));
            }
        }

        c(View view) {
            this.f8393d = view;
        }

        @Override // d.b.a.u.k.n
        public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 f fVar) {
            a((Bitmap) obj, (f<? super Bitmap>) fVar);
        }

        public void a(@g0 Bitmap bitmap, @h0 f<? super Bitmap> fVar) {
            w.a(w.b.NORMAL, new a(bitmap));
        }

        @Override // d.b.a.u.k.b, d.b.a.u.k.n
        public void a(@h0 Drawable drawable) {
            super.a(drawable);
        }
    }

    public static m a(s sVar) {
        m mVar = new m();
        Bundle bundle = new Bundle();
        bundle.putSerializable("ParamKeyData", sVar);
        mVar.m(bundle);
        return mVar;
    }

    public void c(@h0 Bundle bundle) {
        m.super.c(bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.v0 = (s) g2.getSerializable("ParamKeyData");
        }
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_song_menu_recommend, viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r6v11, types: [android.content.Context, com.duoduo.dj.App] */
    public void a(@g0 View view, @h0 Bundle bundle) {
        m.super.a(view, bundle);
        view.findViewById(R.id.iv_back).setOnClickListener(new a());
        com.duoduo.util.u0.b.b(this.v0.a(), (RoundImageView) view.findViewById(R.id.iv_cover), R.drawable.icon_default_song_menu);
        ((TextView) view.findViewById(R.id.tv_title)).setText(this.v0.f3701d);
        ((TextView) view.findViewById(R.id.tv_recommend)).setText(this.v0.f3704g);
        if (k0.e(this.v0.f3700c)) {
            w.a(w.b.NORMAL, new b(BitmapFactory.decodeResource(x(), R.drawable.icon_default_song_menu), view));
            return;
        }
        d.b.a.c.f(App.d()).d().a(this.v0.c()).b((k<Bitmap>) new c(view));
    }
}
