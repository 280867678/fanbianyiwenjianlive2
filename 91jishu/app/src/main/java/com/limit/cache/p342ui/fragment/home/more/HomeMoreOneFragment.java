package com.limit.cache.p342ui.fragment.home.more;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.PromoLink;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.widget.C3341f;
import com.basics.frame.widget.DialogC3342g;
import com.blankj.utilcode.util.C3382g;
import com.blankj.utilcode.util.C3403p;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.LikeMovieAdapter;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MovieBuyEvent;
import com.limit.cache.bean.MovieBuyResult;
import com.limit.cache.bean.VideoCacheEvent;
import com.limit.cache.dialog.CreateSheetDialog;
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p336d.AbstractC5403w;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p336d.C5382l;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p336d.C5386n;
import com.limit.cache.p336d.C5391o;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5533j;
import com.limit.cache.p342ui.fragment.home.more.HomeMoreOneFragment;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.limit.cache.p342ui.page.mine.MySheetFolderActivity;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.shuyu.gsyvideoplayer.C6223c;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1467m;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p424c0.C7109f;
import p421f.p425s.C7170l;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7283c;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment */
/* loaded from: classes.dex */
public final class HomeMoreOneFragment extends LazyFragment implements AbstractC6204h, BaseQuickAdapter.OnItemChildClickListener, AbstractC5403w, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5666a f23552f = new C5666a(null);

    /* renamed from: g */
    private View f23553g;

    /* renamed from: h */
    private SmartRefreshLayout f23554h;

    /* renamed from: i */
    private LikeMovieAdapter f23555i;

    /* renamed from: j */
    private RecyclerView f23556j;

    /* renamed from: n */
    private LoadService<?> f23560n;

    /* renamed from: o */
    private boolean f23561o;

    /* renamed from: k */
    private int f23557k = 1;

    /* renamed from: l */
    private String f23558l = "";

    /* renamed from: m */
    private String f23559m = "";

    /* renamed from: p */
    private final AbstractC5471c<ListEntity<Movies>> f23562p = new C5671e(getActivity());

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$a */
    /* loaded from: classes.dex */
    public static final class C5666a {
        private C5666a() {
        }

        public /* synthetic */ C5666a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final HomeMoreOneFragment m6490a(String str, String str2) {
            C7261l.m1863e(str, "id");
            C7261l.m1863e(str2, "type");
            HomeMoreOneFragment homeMoreOneFragment = new HomeMoreOneFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putString("type", str2);
            homeMoreOneFragment.setArguments(bundle);
            return homeMoreOneFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$b */
    /* loaded from: classes.dex */
    public static final class C5667b extends AbstractC5471c<MovieBuyResult> {

        /* renamed from: e */
        final /* synthetic */ Movies f23564e;

        /* renamed from: f */
        final /* synthetic */ View f23565f;

        /* renamed from: g */
        final /* synthetic */ int f23566g;

        /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C5668a extends AbstractC7263m implements AbstractC7225a<C7145r> {

            /* renamed from: b */
            final /* synthetic */ HomeMoreOneFragment f23567b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5668a(HomeMoreOneFragment homeMoreOneFragment) {
                super(0);
                this.f23567b = homeMoreOneFragment;
            }

            @Override // p421f.p435x.p436b.AbstractC7225a
            /* renamed from: b */
            public /* bridge */ /* synthetic */ C7145r mo803b() {
                m6488d();
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m6488d() {
                C5377i.m7520R(this.f23567b.getContext());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5667b(Movies movies, View view, int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            HomeMoreOneFragment.this = r1;
            this.f23564e = movies;
            this.f23565f = view;
            this.f23566g = i;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MovieBuyResult movieBuyResult) {
            String str = null;
            Integer valueOf = movieBuyResult == null ? null : Integer.valueOf(movieBuyResult.getMovie_code());
            if (valueOf != null && valueOf.intValue() == 1) {
                C5383m.f22899a.m7429n(HomeMoreOneFragment.this.getContext(), "陌币余额不足", new C5668a(HomeMoreOneFragment.this));
            } else if (valueOf == null || valueOf.intValue() != 3) {
            } else {
                HomeMoreOneFragment.this.m6504S(this.f23564e, this.f23565f, this.f23566g);
                Movies movies = this.f23564e;
                if (movies != null) {
                    movies.setIs_buy(1);
                }
                C1483z.m20581e(HomeMoreOneFragment.this.getContext(), "购买成功,开始下载");
                C7786c m177c = C7786c.m177c();
                Movies movies2 = this.f23564e;
                if (movies2 != null) {
                    str = movies2.getId();
                }
                m177c.m168l(new MovieBuyEvent(str));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$c */
    /* loaded from: classes.dex */
    public static final class C5669c implements C3403p.AbstractC3405b {

        /* renamed from: a */
        final /* synthetic */ Context f23568a;

        /* renamed from: b */
        final /* synthetic */ HomeMoreOneFragment f23569b;

        /* renamed from: c */
        final /* synthetic */ Movies f23570c;

        /* renamed from: d */
        final /* synthetic */ View f23571d;

        /* renamed from: e */
        final /* synthetic */ int f23572e;

        C5669c(Context context, HomeMoreOneFragment homeMoreOneFragment, Movies movies, View view, int i) {
            this.f23568a = context;
            this.f23569b = homeMoreOneFragment;
            this.f23570c = movies;
            this.f23571d = view;
            this.f23572e = i;
        }

        /* renamed from: e */
        public static final void m6485e(CheckBox checkBox, HomeMoreOneFragment homeMoreOneFragment, Context context, Movies movies, View view, int i, DialogInterface dialogInterface, int i2) {
            C7261l.m1863e(checkBox, "$checkBox");
            C7261l.m1863e(homeMoreOneFragment, "this$0");
            C7261l.m1863e(context, "$mActivity");
            C7261l.m1863e(view, "$view");
            C5379k.m7470I(checkBox.isChecked());
            homeMoreOneFragment.m6495b0(context, movies, view, i);
        }

        /* renamed from: f */
        public static final void m6484f(DialogInterface dialogInterface, int i) {
            C7261l.m1863e(dialogInterface, "dialog");
            dialogInterface.dismiss();
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: a */
        public void mo5806a(List<String> list) {
            C7261l.m1863e(list, "permissionsGranted");
            if (NetworkUtils.isWifiConnected(this.f23568a) || C5379k.m7455o()) {
                this.f23569b.m6495b0(this.f23568a, this.f23570c, this.f23571d, this.f23572e);
                return;
            }
            final CheckBox checkBox = new CheckBox(this.f23568a);
            checkBox.setText(R.string.remember_choice);
            AlertDialog.Builder view = new AlertDialog.Builder(this.f23568a).setMessage(this.f23568a.getResources().getString(R.string.tips_not_wifi)).setView(checkBox);
            String string = this.f23568a.getResources().getString(R.string.download_confirm);
            final HomeMoreOneFragment homeMoreOneFragment = this.f23569b;
            final Context context = this.f23568a;
            final Movies movies = this.f23570c;
            final View view2 = this.f23571d;
            final int i = this.f23572e;
            view.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.limit.cache.ui.fragment.home.more.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    HomeMoreOneFragment.C5669c.m6485e(checkBox, homeMoreOneFragment, context, movies, view2, i, dialogInterface, i2);
                }
            }).setNegativeButton(this.f23568a.getResources().getString(R.string.download_cancel), DialogInterface$OnClickListenerC5678b.f23603a).create().show();
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: b */
        public void mo5805b(List<String> list, List<String> list2) {
            C7261l.m1863e(list, "deniedForever");
            C7261l.m1863e(list2, NetworkUtil.NETWORK_CLASS_DENIED);
            C1483z.m20581e(this.f23568a, this.f23569b.getString(R.string.nocache_tips));
            this.f23571d.setEnabled(true);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$d */
    /* loaded from: classes.dex */
    public static final class C5670d extends RecyclerView.AbstractC0695t {

        /* renamed from: a */
        private int f23573a;

        /* renamed from: b */
        private int f23574b;

        /* renamed from: c */
        final /* synthetic */ LinearLayoutManager f23575c;

        /* renamed from: d */
        final /* synthetic */ HomeMoreOneFragment f23576d;

        C5670d(LinearLayoutManager linearLayoutManager, HomeMoreOneFragment homeMoreOneFragment) {
            this.f23575c = linearLayoutManager;
            this.f23576d = homeMoreOneFragment;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: b */
        public void mo6483b(RecyclerView recyclerView, int i, int i2) {
            C7261l.m1863e(recyclerView, "recyclerView");
            super.mo6483b(recyclerView, i, i2);
            this.f23573a = this.f23575c.m23837k2();
            this.f23574b = this.f23575c.m23834n2();
            if (C6223c.m5020r().getPlayPosition() >= 0) {
                int playPosition = C6223c.m5020r().getPlayPosition();
                if ((playPosition >= this.f23573a && playPosition <= this.f23574b) || C6223c.m5019s(this.f23576d.f13549b)) {
                    return;
                }
                C6223c.m5016v();
                LikeMovieAdapter likeMovieAdapter = this.f23576d.f23555i;
                if (likeMovieAdapter == null) {
                    return;
                }
                likeMovieAdapter.notifyItemChanged(playPosition);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$e */
    /* loaded from: classes.dex */
    public static final class C5671e extends AbstractC5471c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5671e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            HomeMoreOneFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            super.mo216a(th);
            HomeMoreOneFragment.this.m6494c0();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            HomeMoreOneFragment.this.m6493d0(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$f */
    /* loaded from: classes.dex */
    public static final class C5672f extends AbstractC5471c<PromoLink> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5672f(Activity activity) {
            super(activity, true);
            HomeMoreOneFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(PromoLink promoLink) {
            ApplicationC5344b.f22811h.m14593p(promoLink);
            C1482y.m20595c(ApplicationC5344b.f22811h.m14603f().getLink(), HomeMoreOneFragment.this.f13549b);
            HomeMoreOneFragment homeMoreOneFragment = HomeMoreOneFragment.this;
            C1483z.m20581e(homeMoreOneFragment.f13549b, homeMoreOneFragment.getString(R.string.copy_success));
            Context context = HomeMoreOneFragment.this.getContext();
            if (context == null) {
                return;
            }
            C5377i.m7515W(context, ApplicationC5344b.f22811h.m14603f().getLink());
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$g */
    /* loaded from: classes.dex */
    public static final class C5673g extends AbstractC5471c<CacheUrl> {

        /* renamed from: d */
        final /* synthetic */ View f23579d;

        /* renamed from: e */
        final /* synthetic */ Context f23580e;

        /* renamed from: f */
        final /* synthetic */ Movies f23581f;

        /* renamed from: g */
        final /* synthetic */ HomeMoreOneFragment f23582g;

        /* renamed from: h */
        final /* synthetic */ int f23583h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5673g(View view, Context context, Movies movies, HomeMoreOneFragment homeMoreOneFragment, int i) {
            super((Activity) context, true);
            this.f23579d = view;
            this.f23580e = context;
            this.f23581f = movies;
            this.f23582g = homeMoreOneFragment;
            this.f23583h = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            this.f23579d.setEnabled(true);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(CacheUrl cacheUrl) {
            this.f23579d.setEnabled(false);
            long m14381e = C3382g.m14381e(C1467m.m20649b());
            C1459g.f6860a.m20683a(C7261l.m1857k("availablesize:", Long.valueOf(m14381e)));
            if (m14381e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
                ToastUtils.m14501s("空间不足！！！", new Object[0]);
                this.f23579d.setEnabled(true);
                return;
            }
            C1483z.m20581e(this.f23580e, "已添加到下载队列");
            this.f23579d.setEnabled(true);
            Movies movies = this.f23581f;
            if (movies != null) {
                movies.setIs_cache(1);
            }
            LikeMovieAdapter likeMovieAdapter = this.f23582g.f23555i;
            if (likeMovieAdapter != null) {
                likeMovieAdapter.notifyItemChanged(this.f23583h, "down");
            }
            Movies movies2 = this.f23581f;
            String str = null;
            long m7419c = C5386n.m7419c(movies2 == null ? null : movies2.getTitle(), cacheUrl == null ? null : cacheUrl.getUrl(), this.f23580e);
            C5391o c5391o = C5391o.f22903a;
            Movies movies3 = this.f23581f;
            String id = movies3 == null ? null : movies3.getId();
            String m1857k = C7261l.m1857k(cacheUrl == null ? null : cacheUrl.getUrl(), "");
            Movies movies4 = this.f23581f;
            String title = movies4 == null ? null : movies4.getTitle();
            Movies movies5 = this.f23581f;
            String cover = movies5 == null ? null : movies5.getCover();
            Movies movies6 = this.f23581f;
            if (movies6 != null) {
                str = movies6.getDuration();
            }
            c5391o.m7412b(id, m1857k, title, cover, String.valueOf(str), m7419c);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$h */
    /* loaded from: classes.dex */
    public static final class C5674h extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ Movies f23584d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f23585e;

        /* renamed from: f */
        final /* synthetic */ HomeMoreOneFragment f23586f;

        /* renamed from: g */
        final /* synthetic */ int f23587g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5674h(Movies movies, LikeButton likeButton, HomeMoreOneFragment homeMoreOneFragment, int i, Activity activity) {
            super(activity, false);
            this.f23584d = movies;
            this.f23585e = likeButton;
            this.f23586f = homeMoreOneFragment;
            this.f23587g = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            this.f23585e.setLiked(Boolean.FALSE);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            HomeMoreOneFragment homeMoreOneFragment;
            Activity activity;
            int i;
            Movies movies = this.f23584d;
            if (movies != null && movies.getIs_like() == 0) {
                this.f23584d.setIs_like(1);
                Movies movies2 = this.f23584d;
                movies2.setUp_num(movies2.getUp_num() + 1);
                this.f23585e.setLiked(Boolean.TRUE);
                LikeMovieAdapter likeMovieAdapter = this.f23586f.f23555i;
                if (likeMovieAdapter != null) {
                    likeMovieAdapter.notifyItemChanged(this.f23587g, "like");
                }
                homeMoreOneFragment = this.f23586f;
                activity = homeMoreOneFragment.f13549b;
                i = R.string.like_success;
            } else {
                Movies movies3 = this.f23584d;
                if (movies3 != null) {
                    movies3.setIs_like(0);
                }
                this.f23585e.setLiked(Boolean.FALSE);
                homeMoreOneFragment = this.f23586f;
                activity = homeMoreOneFragment.f13549b;
                i = R.string.unlike_success;
            }
            C1483z.m20581e(activity, homeMoreOneFragment.getString(i));
        }
    }

    /* renamed from: R */
    private final void m6505R(Movies movies, View view, int i) {
        C5482i.m7101b().m7172V(movies == null ? null : movies.getId()).m2454k(C1477v.m20620g(this)).mo2376d(new C5667b(movies, view, i, getActivity()));
    }

    /* renamed from: S */
    public final void m6504S(Movies movies, View view, int i) {
        if (C5391o.f22903a.m7411c(movies == null ? null : movies.getId())) {
            C5377i.m7498p(this.f13549b);
            return;
        }
        Activity activity = this.f13549b;
        C7261l.m1864d(activity, "mActivity");
        m6503T(activity, movies, view, i);
    }

    /* renamed from: T */
    private final void m6503T(Context context, Movies movies, View view, int i) {
        view.setEnabled(false);
        C3403p.m14262x("STORAGE").m14272n(new C5669c(context, this, movies, view, i)).m14260z();
    }

    /* renamed from: U */
    private final C7145r m6502U() {
        m6499X();
        return C7145r.f29143a;
    }

    /* renamed from: V */
    private final void m6501V() {
        this.f23558l = requireArguments().getString("id");
        this.f23559m = requireArguments().getString("type");
    }

    /* renamed from: X */
    private final void m6499X() {
        C5482i.m7101b().m7176S0(this.f23558l, this.f23559m, this.f23557k, 16).m2454k(C1477v.m20620g(this)).mo2376d(this.f23562p);
    }

    /* renamed from: Y */
    public static final void m6498Y(DialogC3342g dialogC3342g, HomeMoreOneFragment homeMoreOneFragment, Movies movies, View view, int i) {
        C7261l.m1863e(dialogC3342g, "$dialog");
        C7261l.m1863e(homeMoreOneFragment, "this$0");
        C7261l.m1863e(view, "$view");
        dialogC3342g.dismiss();
        homeMoreOneFragment.m6505R(movies, view, i);
    }

    /* renamed from: Z */
    private final void m6497Z() {
        C5482i.m7101b().m7182P0().m2454k(C1477v.m20620g(this)).mo2376d(new C5672f(this.f13549b));
    }

    /* renamed from: a0 */
    private final void m6496a0(Intent intent) {
        ArrayList<String> stringArrayListExtra = intent == null ? null : intent.getStringArrayListExtra("listSheetFolder");
        LikeMovieAdapter likeMovieAdapter = this.f23555i;
        List<Movies> data = likeMovieAdapter == null ? null : likeMovieAdapter.getData();
        C7283c m1980g = data == null ? null : C7170l.m1980g(data);
        C7261l.m1865c(m1980g);
        int m1820b = m1980g.m1820b();
        int m1819c = m1980g.m1819c();
        if (m1820b <= m1819c) {
            while (true) {
                int i = m1820b + 1;
                data.get(m1820b).setIs_folder(0);
                int i2 = 0;
                while (true) {
                    Integer valueOf = stringArrayListExtra == null ? null : Integer.valueOf(stringArrayListExtra.size());
                    C7261l.m1865c(valueOf);
                    if (i2 >= valueOf.intValue()) {
                        break;
                    }
                    Object[] array = new C7109f(",").m2188c(stringArrayListExtra.get(i2), 0).toArray(new String[0]);
                    Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                    String[] strArr = (String[]) array;
                    while (i2 < strArr.length) {
                        if (C7261l.m1867a(strArr[0], data.get(m1820b).getId())) {
                            data.get(m1820b).setIs_folder(1);
                        }
                        i2++;
                    }
                    i2++;
                }
                if (m1820b == m1819c) {
                    break;
                }
                m1820b = i;
            }
        }
        LikeMovieAdapter likeMovieAdapter2 = this.f23555i;
        if (likeMovieAdapter2 == null) {
            return;
        }
        likeMovieAdapter2.setNewData(data);
    }

    /* renamed from: b0 */
    public final void m6495b0(Context context, Movies movies, View view, int i) {
        C5482i.m7101b().m7181Q(movies == null ? null : movies.getId()).m2454k(C1477v.m20621f((RxAppCompatActivity) context)).mo2376d(new C5673g(view, context, movies, this, i));
    }

    /* renamed from: c0 */
    public final void m6494c0() {
        LoadService<?> loadService;
        List<Movies> data;
        SmartRefreshLayout smartRefreshLayout = this.f23554h;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5115w();
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23554h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5120r();
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f23554h;
        boolean z = false;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5142I(false);
        }
        if (this.f23557k == 1) {
            LikeMovieAdapter likeMovieAdapter = this.f23555i;
            if (likeMovieAdapter != null && (data = likeMovieAdapter.getData()) != null && data.isEmpty()) {
                z = true;
            }
            if (!z || (loadService = this.f23560n) == null) {
                return;
            }
            loadService.showCallback(C5354b.class);
        }
    }

    /* renamed from: d0 */
    public final void m6493d0(ListEntity<Movies> listEntity) {
        List<Movies> list;
        LikeMovieAdapter likeMovieAdapter;
        List<Movies> list2;
        List<Movies> data;
        LoadService<?> loadService;
        SmartRefreshLayout smartRefreshLayout;
        SmartRefreshLayout smartRefreshLayout2 = this.f23554h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5115w();
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f23554h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5120r();
        }
        SmartRefreshLayout smartRefreshLayout4 = this.f23554h;
        boolean z = true;
        if (smartRefreshLayout4 != null) {
            smartRefreshLayout4.m5142I(true);
        }
        LoadService<?> loadService2 = this.f23560n;
        if (loadService2 != null) {
            loadService2.showSuccess();
        }
        if (this.f23557k == 1) {
            LikeMovieAdapter likeMovieAdapter2 = this.f23555i;
            if (likeMovieAdapter2 != null) {
                likeMovieAdapter2.setNewData(listEntity == null ? null : listEntity.getList());
            }
        } else if (listEntity != null && (list = listEntity.getList()) != null && (likeMovieAdapter = this.f23555i) != null) {
            likeMovieAdapter.addData((Collection) list);
        }
        if (((listEntity == null || (list2 = listEntity.getList()) == null) ? 0 : list2.size()) < 16 && (smartRefreshLayout = this.f23554h) != null) {
            smartRefreshLayout.m5116v();
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f23555i;
        if (likeMovieAdapter3 == null || (data = likeMovieAdapter3.getData()) == null || !data.isEmpty()) {
            z = false;
        }
        if (!z || (loadService = this.f23560n) == null) {
            return;
        }
        loadService.showCallback(C5353a.class);
    }

    /* renamed from: e0 */
    private final void m6492e0(LikeButton likeButton, Movies movies, int i) {
        C5482i.m7101b().m7146k0(movies == null ? null : movies.getId(), 1).m2454k(C1477v.m20620g(this)).mo2376d(new C5674h(movies, likeButton, this, i, this.f13549b));
    }

    @Override // com.limit.cache.p336d.AbstractC5403w
    /* renamed from: C */
    public void mo5537C(LikeButton likeButton, int i) {
        C7261l.m1863e(likeButton, "likeButton");
        Activity activity = this.f13549b;
        C1483z.m20581e(activity, activity.getString(R.string.already_liked));
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void CoverPlayerDurationEvent() {
        m6502U();
    }

    @Override // com.limit.cache.p336d.AbstractC5403w
    /* renamed from: D */
    public void mo5535D(LikeButton likeButton, int i) {
        C7261l.m1863e(likeButton, "likeButton");
        LikeMovieAdapter likeMovieAdapter = this.f23555i;
        m6492e0(likeButton, likeMovieAdapter == null ? null : likeMovieAdapter.getItem(i), i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        m6501V();
        View view = this.f23553g;
        SmartRefreshLayout smartRefreshLayout = null;
        this.f23556j = view == null ? null : (RecyclerView) view.findViewById(R.id.recyclerView);
        View view2 = this.f23553g;
        if (view2 != null) {
            smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        }
        this.f23554h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5142I(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13549b);
        RecyclerView recyclerView = this.f23556j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        LikeMovieAdapter likeMovieAdapter = new LikeMovieAdapter();
        this.f23555i = likeMovieAdapter;
        if (likeMovieAdapter != null) {
            likeMovieAdapter.bindToRecyclerView(this.f23556j);
        }
        LikeMovieAdapter likeMovieAdapter2 = this.f23555i;
        if (likeMovieAdapter2 != null) {
            likeMovieAdapter2.setOnItemChildClickListener(this);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23554h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5136O(this);
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f23555i;
        if (likeMovieAdapter3 != null) {
            likeMovieAdapter3.m7805K(this);
        }
        RecyclerView recyclerView2 = this.f23556j;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.m23721l(new C5670d(linearLayoutManager, this));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6502U();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23557k = 1;
        C6223c.m5016v();
        LikeMovieAdapter likeMovieAdapter = this.f23555i;
        if (likeMovieAdapter != null) {
            likeMovieAdapter.removeAllFooterView();
        }
        m6502U();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            m6496a0(intent);
        }
    }

    @AbstractC7802m
    public final void onCollectEvent(C5382l c5382l) {
        C7261l.m1863e(c5382l, "collectEvent");
        LikeMovieAdapter likeMovieAdapter = this.f23555i;
        List<Movies> data = likeMovieAdapter == null ? null : likeMovieAdapter.getData();
        C7261l.m1865c(data);
        for (Movies movies : data) {
            String id = movies.getId();
            if (C7261l.m1867a(id, c5382l.m7443a() + "")) {
                movies.setIs_folder(1);
                LikeMovieAdapter likeMovieAdapter2 = this.f23555i;
                if (likeMovieAdapter2 == null) {
                    return;
                }
                likeMovieAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        LikeMovieAdapter likeMovieAdapter;
        C7261l.m1863e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        LikeMovieAdapter likeMovieAdapter2 = this.f23555i;
        if (likeMovieAdapter2 != null) {
            Boolean valueOf = likeMovieAdapter2 == null ? null : Boolean.valueOf(likeMovieAdapter2.m7785t());
            C7261l.m1865c(valueOf);
            if (!valueOf.booleanValue() || this.f23561o || (likeMovieAdapter = this.f23555i) == null) {
                return;
            }
            likeMovieAdapter.m7811E(requireActivity(), configuration);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        this.f23553g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f23560n = LoadSir.getDefault().register(this.f23553g, this);
        if (!C7786c.m177c().m170j(this)) {
            C7786c.m177c().m164p(this);
        }
        LoadService<?> loadService = this.f23560n;
        if (loadService == null) {
            return null;
        }
        return loadService.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
        C6223c.m5016v();
        LikeMovieAdapter likeMovieAdapter = this.f23555i;
        if (likeMovieAdapter == null || likeMovieAdapter == null) {
            return;
        }
        likeMovieAdapter.m7810F();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, final View view, final int i) {
        Movies item;
        C7261l.m1863e(view, "view");
        LikeMovieAdapter likeMovieAdapter = this.f23555i;
        String str = null;
        String str2 = null;
        Integer num = null;
        str = null;
        final Movies item2 = likeMovieAdapter == null ? null : likeMovieAdapter.getItem(i);
        if (!C3341f.m14558a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.cl_content /* 2131361986 */:
                MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
                FragmentActivity activity = getActivity();
                LikeMovieAdapter likeMovieAdapter2 = this.f23555i;
                if (likeMovieAdapter2 != null && (item = likeMovieAdapter2.getItem(i)) != null) {
                    str = item.getId();
                }
                c5789a.m6184a(activity, str);
                return;
            case R.id.iv_cache /* 2131362261 */:
            case R.id.tv_down /* 2131362882 */:
                if (!C5533j.f23194a.m6992a(item2 == null ? null : item2.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    if (item2 != null) {
                        num = Integer.valueOf(item2.getType());
                    }
                    if (num != null && num.intValue() == 2) {
                        if (item2.getIs_buy() != 1) {
                            final DialogC3342g dialogC3342g = new DialogC3342g(requireContext(), Html.fromHtml("确认支付<font color='#FF940E'>" + ((Object) item2.getPrice()) + "</font>元?"));
                            dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.ui.fragment.home.more.a
                                @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                                /* renamed from: a */
                                public final void mo5347a() {
                                    HomeMoreOneFragment.m6498Y(dialogC3342g, this, item2, view, i);
                                }
                            });
                            dialogC3342g.show();
                            return;
                        }
                    } else if (((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) && !ApplicationC5344b.f22811h.m14600i()) {
                        C5383m.m7426q(getContext());
                        return;
                    }
                    m6504S(item2, view, i);
                    return;
                }
                break;
            case R.id.iv_favor /* 2131362275 */:
            case R.id.ll_collect /* 2131362358 */:
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    boolean z = false;
                    if (item2 != null && item2.getIs_folder() == 1) {
                        z = true;
                    }
                    if (z) {
                        startActivityForResult(new Intent(this.f13549b, MySheetFolderActivity.class), 2);
                        return;
                    }
                    Activity activity2 = this.f13549b;
                    if (item2 != null) {
                        str2 = item2.getId();
                    }
                    new CreateSheetDialog(activity2, str2, true).show(getChildFragmentManager(), "sheetDialog");
                    return;
                }
                break;
            case R.id.iv_shares /* 2131362317 */:
            case R.id.ll_share /* 2131362380 */:
                m6497Z();
                return;
            default:
                return;
        }
        C5377i.m7491w(this.f13549b);
    }

    @AbstractC7802m
    public final void onMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        List<Movies> data;
        List<Movies> data2;
        C7261l.m1863e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        LikeMovieAdapter likeMovieAdapter = this.f23555i;
        C7283c m1980g = (likeMovieAdapter == null || (data = likeMovieAdapter.getData()) == null) ? null : C7170l.m1980g(data);
        C7261l.m1865c(m1980g);
        int m1820b = m1980g.m1820b();
        int m1819c = m1980g.m1819c();
        if (m1820b <= m1819c) {
            while (true) {
                int i = m1820b + 1;
                LikeMovieAdapter likeMovieAdapter2 = this.f23555i;
                Movies movies = (likeMovieAdapter2 == null || (data2 = likeMovieAdapter2.getData()) == null) ? null : data2.get(m1820b);
                if (C7261l.m1867a(movies == null ? null : movies.getId(), id)) {
                    if (movies != null) {
                        movies.setIs_buy(1);
                    }
                    LikeMovieAdapter likeMovieAdapter3 = this.f23555i;
                    if (likeMovieAdapter3 != null) {
                        likeMovieAdapter3.notifyItemChanged(m1820b);
                    }
                }
                if (m1820b == m1819c) {
                    return;
                }
                m1820b = i;
            }
        }
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6223c.m5018t();
        this.f23561o = true;
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        m6502U();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C6223c.m5017u();
        this.f23561o = false;
    }

    @AbstractC7802m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        C7261l.m1863e(videoCacheEvent, "event");
        if (videoCacheEvent.getType() == -1) {
            this.f23557k = 1;
            m6502U();
        }
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23557k++;
        m6502U();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: r */
    public void mo6491r() {
        super.mo6491r();
        C6223c.m5018t();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f23557k = 1;
        m6502U();
    }
}
