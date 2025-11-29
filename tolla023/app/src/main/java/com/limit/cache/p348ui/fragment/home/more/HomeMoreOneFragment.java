package com.limit.cache.p348ui.fragment.home.more;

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
import com.basics.frame.widget.C3412i;
import com.basics.frame.widget.DialogC3413j;
import com.blankj.utilcode.util.C3476p;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.LikeMovieAdapter;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MovieBuyEvent;
import com.limit.cache.bean.MovieBuyResult;
import com.limit.cache.bean.VideoCacheEvent;
import com.limit.cache.dialog.CreateSheetDialog;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.AbstractC5464b0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p341d.C5483m;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p341d.C5487o;
import com.limit.cache.p341d.C5492p;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5676o;
import com.limit.cache.p348ui.fragment.home.more.HomeMoreOneFragment;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.page.mine.MySheetFolderActivity;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.shuyu.gsyvideoplayer.C6565c;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p429c0.C7451f;
import p426f.p430s.C7512l;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7626c;

/* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment */
/* loaded from: classes.dex */
public final class HomeMoreOneFragment extends LazyFragment implements AbstractC6546h, BaseQuickAdapter.OnItemChildClickListener, AbstractC5464b0, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5868a f24024f = new C5868a(null);

    /* renamed from: g */
    private View f24025g;

    /* renamed from: h */
    private SmartRefreshLayout f24026h;

    /* renamed from: i */
    private LikeMovieAdapter f24027i;

    /* renamed from: j */
    private RecyclerView f24028j;

    /* renamed from: n */
    private LoadService<?> f24032n;

    /* renamed from: o */
    private boolean f24033o;

    /* renamed from: k */
    private int f24029k = 1;

    /* renamed from: l */
    private String f24030l = "";

    /* renamed from: m */
    private String f24031m = "";

    /* renamed from: p */
    private final AbstractC5583c<ListEntity<Movies>> f24034p = new C5873e(getActivity());

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$a */
    /* loaded from: classes.dex */
    public static final class C5868a {
        private C5868a() {
        }

        public /* synthetic */ C5868a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final HomeMoreOneFragment m6977a(String str, String str2) {
            C7603l.m1980e(str, "id");
            C7603l.m1980e(str2, "type");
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
    public static final class C5869b extends AbstractC5583c<MovieBuyResult> {

        /* renamed from: e */
        final /* synthetic */ Movies f24036e;

        /* renamed from: f */
        final /* synthetic */ View f24037f;

        /* renamed from: g */
        final /* synthetic */ int f24038g;

        /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C5870a extends AbstractC7605m implements AbstractC7567a<C7487r> {

            /* renamed from: b */
            final /* synthetic */ HomeMoreOneFragment f24039b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5870a(HomeMoreOneFragment homeMoreOneFragment) {
                super(0);
                this.f24039b = homeMoreOneFragment;
            }

            @Override // p426f.p440x.p441b.AbstractC7567a
            /* renamed from: b */
            public /* bridge */ /* synthetic */ C7487r mo851b() {
                m6975d();
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m6975d() {
                C5477j.m8318Y(this.f24039b.getContext());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5869b(Movies movies, View view, int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            HomeMoreOneFragment.this = r1;
            this.f24036e = movies;
            this.f24037f = view;
            this.f24038g = i;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MovieBuyResult movieBuyResult) {
            String str = null;
            Integer valueOf = movieBuyResult == null ? null : Integer.valueOf(movieBuyResult.getMovie_code());
            if (valueOf != null && valueOf.intValue() == 1) {
                C5484n.f23179a.m8221n(HomeMoreOneFragment.this.getContext(), "萝莉币余额不足", new C5870a(HomeMoreOneFragment.this));
            } else if (valueOf == null || valueOf.intValue() != 3) {
            } else {
                HomeMoreOneFragment.this.m6991X(this.f24036e, this.f24037f, this.f24038g);
                Movies movies = this.f24036e;
                if (movies != null) {
                    movies.setIs_buy(1);
                }
                C1467b0.m21713e(HomeMoreOneFragment.this.getContext(), "购买成功,开始下载");
                C8162c m177c = C8162c.m177c();
                Movies movies2 = this.f24036e;
                if (movies2 != null) {
                    str = movies2.getId();
                }
                m177c.m168l(new MovieBuyEvent(str));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$c */
    /* loaded from: classes.dex */
    public static final class C5871c implements C3476p.AbstractC3478b {

        /* renamed from: a */
        final /* synthetic */ Context f24040a;

        /* renamed from: b */
        final /* synthetic */ HomeMoreOneFragment f24041b;

        /* renamed from: c */
        final /* synthetic */ Movies f24042c;

        /* renamed from: d */
        final /* synthetic */ View f24043d;

        /* renamed from: e */
        final /* synthetic */ int f24044e;

        C5871c(Context context, HomeMoreOneFragment homeMoreOneFragment, Movies movies, View view, int i) {
            this.f24040a = context;
            this.f24041b = homeMoreOneFragment;
            this.f24042c = movies;
            this.f24043d = view;
            this.f24044e = i;
        }

        /* renamed from: e */
        public static final void m6972e(CheckBox checkBox, HomeMoreOneFragment homeMoreOneFragment, Context context, Movies movies, View view, int i, DialogInterface dialogInterface, int i2) {
            C7603l.m1980e(checkBox, "$checkBox");
            C7603l.m1980e(homeMoreOneFragment, "this$0");
            C7603l.m1980e(context, "$mActivity");
            C7603l.m1980e(view, "$view");
            C5479l.m8262P(checkBox.isChecked());
            homeMoreOneFragment.m6982g0(context, movies, view, i);
        }

        /* renamed from: f */
        public static final void m6971f(DialogInterface dialogInterface, int i) {
            C7603l.m1980e(dialogInterface, "dialog");
            dialogInterface.dismiss();
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            C7603l.m1980e(list, "permissionsGranted");
            if (NetworkUtils.isWifiConnected(this.f24040a) || C5479l.m8243s()) {
                this.f24041b.m6982g0(this.f24040a, this.f24042c, this.f24043d, this.f24044e);
                return;
            }
            final CheckBox checkBox = new CheckBox(this.f24040a);
            checkBox.setText(R.string.remember_choice);
            AlertDialog.Builder view = new AlertDialog.Builder(this.f24040a).setMessage(this.f24040a.getResources().getString(R.string.tips_not_wifi)).setView(checkBox);
            String string = this.f24040a.getResources().getString(R.string.download_confirm);
            final HomeMoreOneFragment homeMoreOneFragment = this.f24041b;
            final Context context = this.f24040a;
            final Movies movies = this.f24042c;
            final View view2 = this.f24043d;
            final int i = this.f24044e;
            view.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.limit.cache.ui.fragment.home.more.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    HomeMoreOneFragment.C5871c.m6972e(checkBox, homeMoreOneFragment, context, movies, view2, i, dialogInterface, i2);
                }
            }).setNegativeButton(this.f24040a.getResources().getString(R.string.download_cancel), DialogInterface$OnClickListenerC5880b.f24075a).create().show();
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C7603l.m1980e(list, "deniedForever");
            C7603l.m1980e(list2, NetworkUtil.NETWORK_CLASS_DENIED);
            C1467b0.m21713e(this.f24040a, this.f24041b.getString(R.string.nocache_tips));
            this.f24043d.setEnabled(true);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$d */
    /* loaded from: classes.dex */
    public static final class C5872d extends RecyclerView.AbstractC0695t {

        /* renamed from: a */
        private int f24045a;

        /* renamed from: b */
        private int f24046b;

        /* renamed from: c */
        final /* synthetic */ LinearLayoutManager f24047c;

        /* renamed from: d */
        final /* synthetic */ HomeMoreOneFragment f24048d;

        C5872d(LinearLayoutManager linearLayoutManager, HomeMoreOneFragment homeMoreOneFragment) {
            this.f24047c = linearLayoutManager;
            this.f24048d = homeMoreOneFragment;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: b */
        public void mo6970b(RecyclerView recyclerView, int i, int i2) {
            C7603l.m1980e(recyclerView, "recyclerView");
            super.mo6970b(recyclerView, i, i2);
            this.f24045a = this.f24047c.m24872k2();
            this.f24046b = this.f24047c.m24869n2();
            if (C6565c.m5147r().getPlayPosition() >= 0) {
                int playPosition = C6565c.m5147r().getPlayPosition();
                if ((playPosition >= this.f24045a && playPosition <= this.f24046b) || C6565c.m5146s(this.f24048d.f13691b)) {
                    return;
                }
                C6565c.m5143v();
                LikeMovieAdapter likeMovieAdapter = this.f24048d.f24027i;
                if (likeMovieAdapter == null) {
                    return;
                }
                likeMovieAdapter.notifyItemChanged(playPosition);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$e */
    /* loaded from: classes.dex */
    public static final class C5873e extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5873e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            HomeMoreOneFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            super.mo248a(th);
            HomeMoreOneFragment.this.m6981h0();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            HomeMoreOneFragment.this.m6980i0(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$f */
    /* loaded from: classes.dex */
    public static final class C5874f extends AbstractC5583c<PromoLink> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5874f(Activity activity) {
            super(activity, true);
            HomeMoreOneFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PromoLink promoLink) {
            ApplicationC5437b.f23061h.m15530p(promoLink);
            C1465a0.m21728c(ApplicationC5437b.f23061h.m15540f().getLink(), HomeMoreOneFragment.this.f13691b);
            HomeMoreOneFragment homeMoreOneFragment = HomeMoreOneFragment.this;
            C1467b0.m21713e(homeMoreOneFragment.f13691b, homeMoreOneFragment.getString(R.string.copy_success));
            Context context = HomeMoreOneFragment.this.getContext();
            if (context == null) {
                return;
            }
            C5477j.m8311c0(context, ApplicationC5437b.f23061h.m15540f().getLink());
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$g */
    /* loaded from: classes.dex */
    public static final class C5875g extends AbstractC5583c<CacheUrl> {

        /* renamed from: d */
        final /* synthetic */ View f24051d;

        /* renamed from: e */
        final /* synthetic */ Context f24052e;

        /* renamed from: f */
        final /* synthetic */ Movies f24053f;

        /* renamed from: g */
        final /* synthetic */ HomeMoreOneFragment f24054g;

        /* renamed from: h */
        final /* synthetic */ int f24055h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5875g(View view, Context context, Movies movies, HomeMoreOneFragment homeMoreOneFragment, int i) {
            super((Activity) context, true);
            this.f24051d = view;
            this.f24052e = context;
            this.f24053f = movies;
            this.f24054g = homeMoreOneFragment;
            this.f24055h = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            this.f24051d.setEnabled(true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(CacheUrl cacheUrl) {
            this.f24051d.setEnabled(false);
            C1467b0.m21713e(this.f24052e, "已添加到下载队列");
            this.f24051d.setEnabled(true);
            Movies movies = this.f24053f;
            if (movies != null) {
                movies.setIs_cache(1);
            }
            LikeMovieAdapter likeMovieAdapter = this.f24054g.f24027i;
            if (likeMovieAdapter != null) {
                likeMovieAdapter.notifyItemChanged(this.f24055h, "down");
            }
            Movies movies2 = this.f24053f;
            String str = null;
            long m8211c = C5487o.m8211c(movies2 == null ? null : movies2.getTitle(), cacheUrl == null ? null : cacheUrl.getUrl(), this.f24052e);
            C5492p c5492p = C5492p.f23183a;
            Movies movies3 = this.f24053f;
            String id = movies3 == null ? null : movies3.getId();
            String m1974k = C7603l.m1974k(cacheUrl == null ? null : cacheUrl.getUrl(), "");
            Movies movies4 = this.f24053f;
            String title = movies4 == null ? null : movies4.getTitle();
            Movies movies5 = this.f24053f;
            String cover = movies5 == null ? null : movies5.getCover();
            Movies movies6 = this.f24053f;
            if (movies6 != null) {
                str = movies6.getDuration();
            }
            c5492p.m8204b(id, m1974k, title, cover, String.valueOf(str), m8211c);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$h */
    /* loaded from: classes.dex */
    public static final class C5876h extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ Movies f24056d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f24057e;

        /* renamed from: f */
        final /* synthetic */ HomeMoreOneFragment f24058f;

        /* renamed from: g */
        final /* synthetic */ int f24059g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5876h(Movies movies, LikeButton likeButton, HomeMoreOneFragment homeMoreOneFragment, int i, Activity activity) {
            super(activity, false);
            this.f24056d = movies;
            this.f24057e = likeButton;
            this.f24058f = homeMoreOneFragment;
            this.f24059g = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            this.f24057e.setLiked(Boolean.FALSE);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            HomeMoreOneFragment homeMoreOneFragment;
            Activity activity;
            int i;
            Movies movies = this.f24056d;
            if (movies != null && movies.getIs_like() == 0) {
                this.f24056d.setIs_like(1);
                Movies movies2 = this.f24056d;
                movies2.setUp_num(movies2.getUp_num() + 1);
                this.f24057e.setLiked(Boolean.TRUE);
                LikeMovieAdapter likeMovieAdapter = this.f24058f.f24027i;
                if (likeMovieAdapter != null) {
                    likeMovieAdapter.notifyItemChanged(this.f24059g, "like");
                }
                homeMoreOneFragment = this.f24058f;
                activity = homeMoreOneFragment.f13691b;
                i = R.string.like_success;
            } else {
                Movies movies3 = this.f24056d;
                if (movies3 != null) {
                    movies3.setIs_like(0);
                }
                this.f24057e.setLiked(Boolean.FALSE);
                homeMoreOneFragment = this.f24058f;
                activity = homeMoreOneFragment.f13691b;
                i = R.string.unlike_success;
            }
            C1467b0.m21713e(activity, homeMoreOneFragment.getString(i));
        }
    }

    /* renamed from: W */
    private final void m6992W(Movies movies, View view, int i) {
        C5594i.m7839b().m7894j0(movies == null ? null : movies.getId()).m2583k(C1493w.m21633g(this)).mo2505d(new C5869b(movies, view, i, getActivity()));
    }

    /* renamed from: X */
    public final void m6991X(Movies movies, View view, int i) {
        if (C5492p.f23183a.m8203c(movies == null ? null : movies.getId())) {
            C5477j.m8293t(this.f13691b);
            return;
        }
        Activity activity = this.f13691b;
        C7603l.m1981d(activity, "mActivity");
        m6990Y(activity, movies, view, i);
    }

    /* renamed from: Y */
    private final void m6990Y(Context context, Movies movies, View view, int i) {
        view.setEnabled(false);
        C3476p.m15173x("STORAGE").m15183n(new C5871c(context, this, movies, view, i)).m15171z();
    }

    /* renamed from: Z */
    private final C7487r m6989Z() {
        m6986c0();
        return C7487r.f29901a;
    }

    /* renamed from: a0 */
    private final void m6988a0() {
        this.f24030l = requireArguments().getString("id");
        this.f24031m = requireArguments().getString("type");
    }

    /* renamed from: c0 */
    private final void m6986c0() {
        C5594i.m7839b().m7875p1(this.f24030l, this.f24031m, this.f24029k, 16).m2583k(C1493w.m21633g(this)).mo2505d(this.f24034p);
    }

    /* renamed from: d0 */
    public static final void m6985d0(DialogC3413j dialogC3413j, HomeMoreOneFragment homeMoreOneFragment, Movies movies, View view, int i) {
        C7603l.m1980e(dialogC3413j, "$dialog");
        C7603l.m1980e(homeMoreOneFragment, "this$0");
        C7603l.m1980e(view, "$view");
        dialogC3413j.dismiss();
        homeMoreOneFragment.m6992W(movies, view, i);
    }

    /* renamed from: e0 */
    private final void m6984e0() {
        C5594i.m7839b().m7884m1().m2583k(C1493w.m21633g(this)).mo2505d(new C5874f(this.f13691b));
    }

    /* renamed from: f0 */
    private final void m6983f0(Intent intent) {
        ArrayList<String> stringArrayListExtra = intent == null ? null : intent.getStringArrayListExtra("listSheetFolder");
        LikeMovieAdapter likeMovieAdapter = this.f24027i;
        List<Movies> data = likeMovieAdapter == null ? null : likeMovieAdapter.getData();
        C7626c m2099h = data == null ? null : C7512l.m2099h(data);
        C7603l.m1982c(m2099h);
        int m1937b = m2099h.m1937b();
        int m1936c = m2099h.m1936c();
        if (m1937b <= m1936c) {
            while (true) {
                int i = m1937b + 1;
                data.get(m1937b).setIs_folder(0);
                int i2 = 0;
                while (true) {
                    Integer valueOf = stringArrayListExtra == null ? null : Integer.valueOf(stringArrayListExtra.size());
                    C7603l.m1982c(valueOf);
                    if (i2 >= valueOf.intValue()) {
                        break;
                    }
                    Object[] array = new C7451f(",").m2317c(stringArrayListExtra.get(i2), 0).toArray(new String[0]);
                    Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                    String[] strArr = (String[]) array;
                    while (i2 < strArr.length) {
                        if (C7603l.m1984a(strArr[0], data.get(m1937b).getId())) {
                            data.get(m1937b).setIs_folder(1);
                        }
                        i2++;
                    }
                    i2++;
                }
                if (m1937b == m1936c) {
                    break;
                }
                m1937b = i;
            }
        }
        LikeMovieAdapter likeMovieAdapter2 = this.f24027i;
        if (likeMovieAdapter2 == null) {
            return;
        }
        likeMovieAdapter2.setNewData(data);
    }

    /* renamed from: g0 */
    public final void m6982g0(Context context, Movies movies, View view, int i) {
        C5594i.m7839b().m7918b0(movies == null ? null : movies.getId()).m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5875g(view, context, movies, this, i));
    }

    /* renamed from: h0 */
    public final void m6981h0() {
        LoadService<?> loadService;
        List<Movies> data;
        SmartRefreshLayout smartRefreshLayout = this.f24026h;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5242w();
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f24026h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5247r();
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f24026h;
        boolean z = false;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5269I(false);
        }
        if (this.f24029k == 1) {
            LikeMovieAdapter likeMovieAdapter = this.f24027i;
            if (likeMovieAdapter != null && (data = likeMovieAdapter.getData()) != null && data.isEmpty()) {
                z = true;
            }
            if (!z || (loadService = this.f24032n) == null) {
                return;
            }
            loadService.showCallback(C5447b.class);
        }
    }

    /* renamed from: i0 */
    public final void m6980i0(ListEntity<Movies> listEntity) {
        List<Movies> list;
        LikeMovieAdapter likeMovieAdapter;
        List<Movies> list2;
        List<Movies> data;
        LoadService<?> loadService;
        SmartRefreshLayout smartRefreshLayout;
        SmartRefreshLayout smartRefreshLayout2 = this.f24026h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5242w();
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f24026h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.m5247r();
        }
        SmartRefreshLayout smartRefreshLayout4 = this.f24026h;
        boolean z = true;
        if (smartRefreshLayout4 != null) {
            smartRefreshLayout4.m5269I(true);
        }
        LoadService<?> loadService2 = this.f24032n;
        if (loadService2 != null) {
            loadService2.showSuccess();
        }
        if (this.f24029k == 1) {
            LikeMovieAdapter likeMovieAdapter2 = this.f24027i;
            if (likeMovieAdapter2 != null) {
                likeMovieAdapter2.setNewData(listEntity == null ? null : listEntity.getList());
            }
        } else if (listEntity != null && (list = listEntity.getList()) != null && (likeMovieAdapter = this.f24027i) != null) {
            likeMovieAdapter.addData((Collection) list);
        }
        if (((listEntity == null || (list2 = listEntity.getList()) == null) ? 0 : list2.size()) < 16 && (smartRefreshLayout = this.f24026h) != null) {
            smartRefreshLayout.m5243v();
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f24027i;
        if (likeMovieAdapter3 == null || (data = likeMovieAdapter3.getData()) == null || !data.isEmpty()) {
            z = false;
        }
        if (!z || (loadService = this.f24032n) == null) {
            return;
        }
        loadService.showCallback(C5446a.class);
    }

    /* renamed from: j0 */
    private final void m6979j0(LikeButton likeButton, Movies movies, int i) {
        C5594i.m7839b().m7973A0(movies == null ? null : movies.getId(), 1).m2583k(C1493w.m21633g(this)).mo2505d(new C5876h(movies, likeButton, this, i, this.f13691b));
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void CoverPlayerDurationEvent() {
        m6989Z();
    }

    @Override // com.limit.cache.p341d.AbstractC5464b0
    /* renamed from: E */
    public void mo5609E(LikeButton likeButton, int i) {
        C7603l.m1980e(likeButton, "likeButton");
        Activity activity = this.f13691b;
        C1467b0.m21713e(activity, activity.getString(R.string.already_liked));
    }

    @Override // com.limit.cache.p341d.AbstractC5464b0
    /* renamed from: G */
    public void mo5608G(LikeButton likeButton, int i) {
        C7603l.m1980e(likeButton, "likeButton");
        LikeMovieAdapter likeMovieAdapter = this.f24027i;
        m6979j0(likeButton, likeMovieAdapter == null ? null : likeMovieAdapter.getItem(i), i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        m6988a0();
        View view = this.f24025g;
        SmartRefreshLayout smartRefreshLayout = null;
        this.f24028j = view == null ? null : (RecyclerView) view.findViewById(R.id.recyclerView);
        View view2 = this.f24025g;
        if (view2 != null) {
            smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        }
        this.f24026h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5269I(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13691b);
        RecyclerView recyclerView = this.f24028j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        LikeMovieAdapter likeMovieAdapter = new LikeMovieAdapter();
        this.f24027i = likeMovieAdapter;
        if (likeMovieAdapter != null) {
            likeMovieAdapter.bindToRecyclerView(this.f24028j);
        }
        LikeMovieAdapter likeMovieAdapter2 = this.f24027i;
        if (likeMovieAdapter2 != null) {
            likeMovieAdapter2.setOnItemChildClickListener(this);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f24026h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5263O(this);
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f24027i;
        if (likeMovieAdapter3 != null) {
            likeMovieAdapter3.m8695K(this);
        }
        RecyclerView recyclerView2 = this.f24028j;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.m24755l(new C5872d(linearLayoutManager, this));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m6989Z();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24029k++;
        m6989Z();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            m6983f0(intent);
        }
    }

    @AbstractC8178m
    public final void onCollectEvent(C5483m c5483m) {
        C7603l.m1980e(c5483m, "collectEvent");
        LikeMovieAdapter likeMovieAdapter = this.f24027i;
        List<Movies> data = likeMovieAdapter == null ? null : likeMovieAdapter.getData();
        C7603l.m1982c(data);
        for (Movies movies : data) {
            String id = movies.getId();
            if (C7603l.m1984a(id, c5483m.m8235a() + "")) {
                movies.setIs_folder(1);
                LikeMovieAdapter likeMovieAdapter2 = this.f24027i;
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
        C7603l.m1980e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        LikeMovieAdapter likeMovieAdapter2 = this.f24027i;
        if (likeMovieAdapter2 != null) {
            Boolean valueOf = likeMovieAdapter2 == null ? null : Boolean.valueOf(likeMovieAdapter2.m8675t());
            C7603l.m1982c(valueOf);
            if (!valueOf.booleanValue() || this.f24033o || (likeMovieAdapter = this.f24027i) == null) {
                return;
            }
            likeMovieAdapter.m8701E(requireActivity(), configuration);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f24025g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f24032n = LoadSir.getDefault().register(this.f24025g, this);
        if (!C8162c.m177c().m170j(this)) {
            C8162c.m177c().m164p(this);
        }
        LoadService<?> loadService = this.f24032n;
        if (loadService == null) {
            return null;
        }
        return loadService.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
        C6565c.m5143v();
        LikeMovieAdapter likeMovieAdapter = this.f24027i;
        if (likeMovieAdapter == null || likeMovieAdapter == null) {
            return;
        }
        likeMovieAdapter.m8700F();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, final View view, final int i) {
        Movies item;
        C7603l.m1980e(view, "view");
        LikeMovieAdapter likeMovieAdapter = this.f24027i;
        String str = null;
        String str2 = null;
        Integer num = null;
        str = null;
        final Movies item2 = likeMovieAdapter == null ? null : likeMovieAdapter.getItem(i);
        if (!C3412i.m15482a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.cl_content /* 2131362012 */:
                MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
                FragmentActivity activity = getActivity();
                LikeMovieAdapter likeMovieAdapter2 = this.f24027i;
                if (likeMovieAdapter2 != null && (item = likeMovieAdapter2.getItem(i)) != null) {
                    str = item.getId();
                }
                c6067a.m6491a(activity, str);
                return;
            case R.id.iv_cache /* 2131362349 */:
            case R.id.tv_down /* 2131363091 */:
                if (!C5676o.f23539a.m7647a(item2 == null ? null : item2.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    if (item2 != null) {
                        num = Integer.valueOf(item2.getType());
                    }
                    if (num != null && num.intValue() == 2) {
                        if (item2.getIs_buy() != 1) {
                            final DialogC3413j dialogC3413j = new DialogC3413j(requireContext(), Html.fromHtml("确认支付<font color='#FF940E'>" + ((Object) item2.getPrice()) + "</font>元?"));
                            dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.fragment.home.more.a
                                @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                                /* renamed from: a */
                                public final void mo5478a() {
                                    HomeMoreOneFragment.m6985d0(dialogC3413j, this, item2, view, i);
                                }
                            });
                            dialogC3413j.show();
                            return;
                        }
                    } else if (((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) && !ApplicationC5437b.f23061h.m15537i()) {
                        C5484n.m8218q(getContext());
                        return;
                    }
                    m6991X(item2, view, i);
                    return;
                }
                break;
            case R.id.iv_favor /* 2131362365 */:
            case R.id.ll_collect /* 2131362470 */:
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    boolean z = false;
                    if (item2 != null && item2.getIs_folder() == 1) {
                        z = true;
                    }
                    if (z) {
                        startActivityForResult(new Intent(this.f13691b, MySheetFolderActivity.class), 2);
                        return;
                    }
                    Activity activity2 = this.f13691b;
                    if (item2 != null) {
                        str2 = item2.getId();
                    }
                    new CreateSheetDialog(activity2, str2, true).show(getChildFragmentManager(), "sheetDialog");
                    return;
                }
                break;
            case R.id.iv_shares /* 2131362421 */:
            case R.id.ll_share /* 2131362497 */:
                m6984e0();
                return;
            default:
                return;
        }
        C5477j.m8341B(this.f13691b);
    }

    @AbstractC8178m
    public final void onMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        List<Movies> data;
        List<Movies> data2;
        C7603l.m1980e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        LikeMovieAdapter likeMovieAdapter = this.f24027i;
        C7626c m2099h = (likeMovieAdapter == null || (data = likeMovieAdapter.getData()) == null) ? null : C7512l.m2099h(data);
        C7603l.m1982c(m2099h);
        int m1937b = m2099h.m1937b();
        int m1936c = m2099h.m1936c();
        if (m1937b <= m1936c) {
            while (true) {
                int i = m1937b + 1;
                LikeMovieAdapter likeMovieAdapter2 = this.f24027i;
                Movies movies = (likeMovieAdapter2 == null || (data2 = likeMovieAdapter2.getData()) == null) ? null : data2.get(m1937b);
                if (C7603l.m1984a(movies == null ? null : movies.getId(), id)) {
                    if (movies != null) {
                        movies.setIs_buy(1);
                    }
                    LikeMovieAdapter likeMovieAdapter3 = this.f24027i;
                    if (likeMovieAdapter3 != null) {
                        likeMovieAdapter3.notifyItemChanged(m1937b);
                    }
                }
                if (m1937b == m1936c) {
                    return;
                }
                m1937b = i;
            }
        }
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6565c.m5145t();
        this.f24033o = true;
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        m6989Z();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C6565c.m5144u();
        this.f24033o = false;
    }

    @AbstractC8178m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        C7603l.m1980e(videoCacheEvent, "event");
        if (videoCacheEvent.getType() == -1) {
            this.f24029k = 1;
            m6989Z();
        }
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f24029k = 1;
        C6565c.m5143v();
        LikeMovieAdapter likeMovieAdapter = this.f24027i;
        if (likeMovieAdapter != null) {
            likeMovieAdapter.removeAllFooterView();
        }
        m6989Z();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: q */
    public void mo6978q() {
        super.mo6978q();
        C6565c.m5145t();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f24029k = 1;
        m6989Z();
    }
}
