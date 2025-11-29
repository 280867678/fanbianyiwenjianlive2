package d.e.d.e1;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.s;
import com.duoduo.data.model.v;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.ui.widgets.RoundImageView;
import com.duoduo.ui.widgets.g;
import com.duoduo.util.i0;
import com.duoduo.util.j;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.p0;
import com.duoduo.util.w;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import d.b.a.k;
import d.b.a.u.k.l;
import d.e.a.a.c;
import d.e.b.f.t;
import d.e.b.g.q;
import d.e.d.e1.h;
import d.e.d.h1.m;
import d.e.d.h1.r;
import d.e.d.h1.u;
import d.e.d.o;
import d.e.d.v0.a.b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: SongMenuDetailFragment.java */
/* loaded from: classes.dex */
public class i extends r implements View.OnClickListener {
    public static final String PARAM_KEY_DATA = "ParamKeyData";
    private static final String s1 = "SongMenuDetailFragment";
    private RoundImageView d1;
    private RoundImageView e1;
    private TextView f1;
    private TextView g1;
    private TextView h1;
    private AppBarLayout i1;
    private CollapsingToolbarLayout j1;
    private View k1;
    private View l1;
    private TextView m1;
    private TextView n1;
    private s o1;
    private d.e.d.e1.h p1;
    private final int q1 = i0.a((Context) App.d());
    private final int r1 = j.a(45.0f);

    /* compiled from: SongMenuDetailFragment.java */
    /* loaded from: classes.dex */
    class a implements b.c {
        a() {
        }

        @Override // d.e.d.v0.a.b.c
        public void a(View view, RecyclerView.d0 d0Var, int i2) {
            d.e.d.u0.c.a((Activity) i.this.b(), i.this.o1.f3707j, ((m) i.this).H0.c(), i.this.p1.f(), i2, String.valueOf(((m) i.this).H0.f3678b), String.valueOf(((m) i.this).H0.f3679c));
            i.this.p1.d();
        }

        @Override // d.e.d.v0.a.b.c
        public boolean b(View view, RecyclerView.d0 d0Var, int i2) {
            return false;
        }
    }

    /* compiled from: SongMenuDetailFragment.java */
    /* loaded from: classes.dex */
    class b implements h.b {
        b() {
        }

        @Override // d.e.d.e1.h.b
        public void a(com.duoduo.data.model.r rVar, int i2) {
            i.this.a(rVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongMenuDetailFragment.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Bitmap f8363a;

        /* compiled from: SongMenuDetailFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bitmap f8365e;

            a(Bitmap bitmap) {
                this.f8365e = bitmap;
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f8365e);
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.f8365e);
                i.this.k1.setBackground(bitmapDrawable);
                i.this.i1.setBackground(bitmapDrawable2);
            }
        }

        c(Bitmap bitmap) {
            this.f8363a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.e.a.a.c.b().a(new a(com.duoduo.util.u0.b.a(this.f8363a, 65)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongMenuDetailFragment.java */
    /* loaded from: classes.dex */
    public class d extends l<Bitmap> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SongMenuDetailFragment.java */
        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Bitmap f8368a;

            /* compiled from: SongMenuDetailFragment.java */
            /* renamed from: d.e.d.e1.i$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0226a extends c.d {

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ Bitmap f8370e;

                C0226a(Bitmap bitmap) {
                    this.f8370e = bitmap;
                }

                @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
                public void a() {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f8370e);
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.f8370e);
                    i.this.k1.setBackground(bitmapDrawable);
                    i.this.i1.setBackground(bitmapDrawable2);
                }
            }

            a(Bitmap bitmap) {
                this.f8368a = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.e.a.a.c.b().a(new C0226a(com.duoduo.util.u0.b.a(this.f8368a, 25)));
            }
        }

        d() {
        }

        @Override // d.b.a.u.k.n
        public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 d.b.a.u.l.f fVar) {
            a((Bitmap) obj, (d.b.a.u.l.f<? super Bitmap>) fVar);
        }

        public void a(@g0 Bitmap bitmap, @h0 d.b.a.u.l.f<? super Bitmap> fVar) {
            w.a(w.b.NORMAL, new a(bitmap));
        }

        @Override // d.b.a.u.k.b, d.b.a.u.k.n
        public void a(@h0 Drawable drawable) {
            super.a(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongMenuDetailFragment.java */
    /* loaded from: classes.dex */
    public class e implements AppBarLayout.c {
        e() {
        }

        public void a(AppBarLayout appBarLayout, int i2) {
            float height = (-i2) / ((i.this.j1.getHeight() - i.this.r1) - i.this.q1);
            com.duoduo.util.v0.a.b(i.s1, "alpha=" + height);
            i.this.k1.setAlpha(height != 1.0f ? height : CropImageView.DEFAULT_ASPECT_RATIO);
            i.this.l1.setAlpha(1.0f - height);
            if (height > 0.5d) {
                i.this.n1.setText(i.this.o1.f3701d);
            } else {
                i.this.n1.setText("歌单");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongMenuDetailFragment.java */
    /* loaded from: classes.dex */
    public class f implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f8373a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.r f8374b;

        f(Dialog dialog, com.duoduo.data.model.r rVar) {
            this.f8373a = dialog;
            this.f8374b = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f8373a;
            if (dialog != null) {
                dialog.dismiss();
            }
            d.e.d.u0.c.a(i.this.o1.f3707j, Integer.valueOf(this.f8374b.f3687a));
            o0.d(o0.EVENT_SONG_LIST, "Delete");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongMenuDetailFragment.java */
    /* loaded from: classes.dex */
    public class g implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f8376a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.r f8377b;

        g(Dialog dialog, com.duoduo.data.model.r rVar) {
            this.f8376a = dialog;
            this.f8377b = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f8376a;
            if (dialog != null) {
                dialog.dismiss();
            }
            d.e.d.u0.c.a(i.this.b(), this.f8377b, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) i.this).H0.f3678b, "" + ((m) i.this).H0.f3679c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongMenuDetailFragment.java */
    /* loaded from: classes.dex */
    public class h implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f8379a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.r f8380b;

        h(Dialog dialog, com.duoduo.data.model.r rVar) {
            this.f8379a = dialog;
            this.f8380b = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f8379a;
            if (dialog != null) {
                dialog.dismiss();
            }
            FragmentActivity b2 = i.this.b();
            d.e.d.u0.c.a((Activity) b2, this.f8380b, String.valueOf(d.e.b.a.CUR_SRC_TYPE), "" + ((m) i.this).H0.f3678b, "" + ((m) i.this).H0.f3679c);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public i() {
        this.L0 = true;
        this.M0 = true;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [android.content.Context, com.duoduo.dj.App] */
    private void M0() {
        TextView textView = this.m1;
        textView.setText("(共" + this.o1.f3706i + "首)");
        if (k0.e(this.o1.f3704g)) {
            this.h1.setText("该歌单暂无简介");
        } else {
            this.h1.setText(this.o1.f3704g);
        }
        this.g1.setText(this.o1.f3702e);
        this.f1.setText(this.o1.f3701d);
        s sVar = this.o1;
        com.duoduo.util.u0.b.a(v.a(sVar.f3705h, sVar.f3703f, 80), this.e1);
        if (k0.e(this.o1.f3700c)) {
            w.a(w.b.NORMAL, new c(BitmapFactory.decodeResource(x(), R.drawable.icon_default_song_menu)));
            return;
        }
        com.duoduo.util.u0.b.a(this.o1.a(), this.d1);
        d.b.a.c.f(App.d()).d().a(this.o1.c()).b((k<Bitmap>) new d());
    }

    @Override // d.e.d.h1.m
    protected com.duoduo.util.w0.f A0() {
        return d.e.b.c.f(this.o1.f3707j, q.k().c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
        super.C0();
        this.E0.setVisibility(0);
    }

    @Override // d.e.d.h1.m
    protected boolean E0() {
        return false;
    }

    public void g0() {
        i.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        i.super.h0();
        i.b.a.c.e().g(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_back /* 2131296694 */:
                o.b(b());
                return;
            case R.id.iv_batch_edit /* 2131296695 */:
                List<com.duoduo.data.model.r> f2 = this.p1.f();
                if (f2 != null && f2.size() != 0) {
                    o.a(b(), this.o1, (ArrayList) f2);
                    return;
                }
                return;
            case R.id.iv_cover /* 2131296706 */:
            case R.id.tv_recommend /* 2131297447 */:
            case R.id.tv_title /* 2131297473 */:
                if (this.o1.f3705h == q.k().c()) {
                    o.a(b(), this.o1);
                    return;
                } else {
                    o.b(b(), this.o1);
                    return;
                }
            case R.id.iv_play /* 2131296725 */:
            case R.id.tv_play /* 2131297440 */:
                if (!com.duoduo.media.e.x().q() || this.o1.f3707j != d.e.b.a.CUR_SONG_LIST_ID || !String.valueOf(q.c.Songlist).equals(d.e.b.a.CUR_SONG_TYPE)) {
                    List<com.duoduo.data.model.r> f3 = this.p1.f();
                    if (f3 == null || f3.size() == 0) {
                        n0.a("该歌单还没有歌曲");
                        return;
                    }
                    d.e.d.u0.c.a((Activity) b(), this.o1.f3707j, this.H0.c(), f3, 0, String.valueOf(this.H0.f3678b), String.valueOf(this.H0.f3679c));
                    this.p1.d();
                    return;
                }
                return;
            case R.id.iv_user /* 2131296742 */:
            case R.id.tv_user /* 2131297481 */:
                a(this.o1);
                return;
            default:
                return;
        }
    }

    @i.b.a.j(threadMode = i.b.a.o.MAIN)
    public void onEventSongMenu(t tVar) {
        t.a aVar = tVar.f7866b;
        if (aVar == t.a.UpdateMenu || aVar == t.a.RemoveSong) {
            H0();
        }
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return R.layout.fragment_song_menu;
    }

    private void e(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.header_view);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.height = this.r1 + this.q1;
            frameLayout.setLayoutParams(layoutParams);
        }
        this.k1 = view.findViewById(R.id.view_header_bg);
        this.k1.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
        this.d1 = (RoundImageView) view.findViewById(R.id.iv_cover);
        this.e1 = (RoundImageView) view.findViewById(R.id.iv_user);
        this.f1 = (TextView) view.findViewById(R.id.tv_title);
        this.g1 = (TextView) view.findViewById(R.id.tv_user);
        this.m1 = (TextView) view.findViewById(R.id.tv_cnt);
        this.n1 = (TextView) view.findViewById(R.id.tv_header_title);
        this.h1 = (TextView) view.findViewById(R.id.tv_recommend);
        this.l1 = view.findViewById(R.id.rl_header_info);
        this.i1 = view.findViewById(R.id.layout_app_abr);
        this.j1 = view.findViewById(R.id.collapsingLayout);
        this.d1.setOnClickListener(this);
        this.f1.setOnClickListener(this);
        view.findViewById(R.id.iv_back).setOnClickListener(this);
        view.findViewById(R.id.iv_play).setOnClickListener(this);
        view.findViewById(R.id.tv_play).setOnClickListener(this);
        view.findViewById(R.id.iv_user).setOnClickListener(this);
        view.findViewById(R.id.tv_user).setOnClickListener(this);
        view.findViewById(R.id.iv_batch_edit).setOnClickListener(this);
        this.i1.a(new e());
        this.h1.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        super.b(i2, jSONObject);
        this.o1 = s.a(jSONObject);
        List<com.duoduo.data.model.r> a2 = com.duoduo.data.model.r.a(jSONObject, "List");
        if (a2 != null) {
            this.z0 = true;
            this.p1.b(a2);
        } else {
            this.z0 = false;
            this.p1.e();
        }
        if (this.p1.a() == 0) {
            i(0);
        } else {
            i(8);
        }
        M0();
    }

    public void c(@h0 Bundle bundle) {
        i.super.c(bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = (com.duoduo.data.model.q) g2.getSerializable("request");
            this.o1 = (s) g2.getSerializable("ParamKeyData");
        }
        o0.d(o0.EVENT_SONG_LIST, "SonglistView");
        p0.a("songlist_view", this.o1.f3707j, d.e.b.a.CUR_SRC, String.valueOf(this.H0.f3678b), String.valueOf(this.H0.f3679c));
    }

    @Override // d.e.d.h1.r, d.e.d.h1.m
    protected void d(View view) {
        super.d(view);
        e(view);
        M0();
        this.p1 = new d.e.d.e1.h(b());
        this.p1.a(new a());
        this.p1.a(new b());
        this.S0.setLayoutManager(new LinearLayoutManager(i()));
        this.S0.setAdapter(this.p1);
        u.a(h(), (int) R.id.layout_controller, (u.b) null);
        RootActivity.a(view);
    }

    public static i a(com.duoduo.data.model.q qVar, s sVar) {
        i iVar = new i();
        Bundle bundle = new Bundle();
        bundle.putSerializable("request", qVar);
        bundle.putSerializable("ParamKeyData", sVar);
        iVar.m(bundle);
        return iVar;
    }

    private void a(s sVar) {
        if (sVar != null && sVar.f3705h != 0) {
            v vVar = new v();
            vVar.f3717a = sVar.f3705h;
            vVar.f3720d = sVar.f3702e;
            o.b(b(), vVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public void a(com.duoduo.data.model.r rVar) {
        View inflate = LayoutInflater.from(App.d()).inflate(R.layout.comment_click_choice, (ViewGroup) null, false);
        com.duoduo.ui.widgets.g a2 = new g.a(b()).a(inflate).a();
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_0);
        textView.setVisibility(0);
        textView.setText(com.duoduo.util.g.CONTEXT_MENU_DELETE);
        textView.setOnClickListener(new f(a2, rVar));
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_action_more_1);
        textView2.setText(com.duoduo.util.g.CONTEXT_MENU_DOWNLOAD);
        textView2.setVisibility(0);
        textView2.setOnClickListener(new g(a2, rVar));
        TextView textView3 = (TextView) inflate.findViewById(R.id.tv_action_more_2);
        textView3.setText(com.duoduo.util.g.CONTEXT_MENU_SHARE);
        textView3.setVisibility(0);
        textView3.setOnClickListener(new h(a2, rVar));
        a2.show();
    }
}
