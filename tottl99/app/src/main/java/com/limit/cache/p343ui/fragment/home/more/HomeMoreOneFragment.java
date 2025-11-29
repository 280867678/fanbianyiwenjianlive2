package com.limit.cache.p343ui.fragment.home.more;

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
import com.basics.frame.widget.C3323f;
import com.basics.frame.widget.DialogC3324g;
import com.blankj.utilcode.util.C3364g;
import com.blankj.utilcode.util.C3385p;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.LikeMovieAdapter;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MovieBuyEvent;
import com.limit.cache.bean.MovieBuyResult;
import com.limit.cache.bean.VideoCacheEvent;
import com.limit.cache.dialog.CreateSheetDialog;
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p337d.AbstractC5378w;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p337d.C5357l;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p337d.C5361n;
import com.limit.cache.p337d.C5366o;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5507j;
import com.limit.cache.p343ui.fragment.home.more.HomeMoreOneFragment;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.limit.cache.p343ui.page.mine.MySheetFolderActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.shuyu.gsyvideoplayer.C6196c;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1449m;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p426c0.C7082f;
import p423f.p427s.C7143l;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7256c;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment */
/* loaded from: classes.dex */
public final class HomeMoreOneFragment extends LazyFragment implements AbstractC6177h, BaseQuickAdapter.OnItemChildClickListener, AbstractC5378w, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5640a f21400f = new C5640a(null);

    /* renamed from: g */
    private View f21401g;

    /* renamed from: h */
    private SmartRefreshLayout f21402h;

    /* renamed from: i */
    private LikeMovieAdapter f21403i;

    /* renamed from: j */
    private RecyclerView f21404j;

    /* renamed from: n */
    private LoadService<?> f21408n;

    /* renamed from: o */
    private boolean f21409o;

    /* renamed from: k */
    private int f21405k = 1;

    /* renamed from: l */
    private String f21406l = "";

    /* renamed from: m */
    private String f21407m = "";

    /* renamed from: p */
    private final AbstractC5445c<ListEntity<Movies>> f21410p = new C5645e(getActivity());

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$a */
    /* loaded from: classes.dex */
    public static final class C5640a {
        private C5640a() {
        }

        public /* synthetic */ C5640a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final HomeMoreOneFragment mo21349a(String str, String str2) {
            C7234l.m30617e(str, "id");
            C7234l.m30617e(str2, "type");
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
    public static final class C5641b extends AbstractC5445c<MovieBuyResult> {

        /* renamed from: e */
        final /* synthetic */ Movies f21412e;

        /* renamed from: f */
        final /* synthetic */ View f21413f;

        /* renamed from: g */
        final /* synthetic */ int f21414g;

        /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C5642a extends AbstractC7236m implements AbstractC7198a<C7118r> {

            /* renamed from: b */
            final /* synthetic */ HomeMoreOneFragment f21415b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5642a(HomeMoreOneFragment homeMoreOneFragment) {
                super(0);
                this.f21415b = homeMoreOneFragment;
            }

            @Override // p423f.p437x.p438b.AbstractC7198a
            /* renamed from: b */
            public /* bridge */ /* synthetic */ C7118r mo21221b() {
                mo21351d();
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21351d() {
                C5352i.m23816R(this.f21415b.getContext());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5641b(Movies movies, View view, int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            HomeMoreOneFragment.this = r1;
            this.f21412e = movies;
            this.f21413f = view;
            this.f21414g = i;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MovieBuyResult movieBuyResult) {
            String str = null;
            Integer valueOf = movieBuyResult == null ? null : Integer.valueOf(movieBuyResult.getMovie_code());
            if (valueOf != null && valueOf.intValue() == 1) {
                C5358m.f20746a.mo20837n(HomeMoreOneFragment.this.getContext(), "陌币余额不足", new C5642a(HomeMoreOneFragment.this));
            } else if (valueOf == null || valueOf.intValue() != 3) {
            } else {
                HomeMoreOneFragment.this.m25105S(this.f21412e, this.f21413f, this.f21414g);
                Movies movies = this.f21412e;
                if (movies != null) {
                    movies.setIs_buy(1);
                }
                C1465z.m7463e(HomeMoreOneFragment.this.getContext(), "购买成功,开始下载");
                C7759c m32683c = C7759c.m32683c();
                Movies movies2 = this.f21412e;
                if (movies2 != null) {
                    str = movies2.getId();
                }
                m32683c.mo26425l(new MovieBuyEvent(str));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$c */
    /* loaded from: classes.dex */
    public static final class C5643c implements C3385p.AbstractC3387b {

        /* renamed from: a */
        final /* synthetic */ Context f21416a;

        /* renamed from: b */
        final /* synthetic */ HomeMoreOneFragment f21417b;

        /* renamed from: c */
        final /* synthetic */ Movies f21418c;

        /* renamed from: d */
        final /* synthetic */ View f21419d;

        /* renamed from: e */
        final /* synthetic */ int f21420e;

        C5643c(Context context, HomeMoreOneFragment homeMoreOneFragment, Movies movies, View view, int i) {
            this.f21416a = context;
            this.f21417b = homeMoreOneFragment;
            this.f21418c = movies;
            this.f21419d = view;
            this.f21420e = i;
        }

        /* renamed from: e */
        public static final void m25132e(CheckBox checkBox, HomeMoreOneFragment homeMoreOneFragment, Context context, Movies movies, View view, int i, DialogInterface dialogInterface, int i2) {
            C7234l.m30617e(checkBox, "$checkBox");
            C7234l.m30617e(homeMoreOneFragment, "this$0");
            C7234l.m30617e(context, "$mActivity");
            C7234l.m30617e(view, "$view");
            C5354k.m23862I(checkBox.isChecked());
            homeMoreOneFragment.m25114b0(context, movies, view, i);
        }

        /* renamed from: f */
        public static final void m25133f(DialogInterface dialogInterface, int i) {
            C7234l.m30617e(dialogInterface, "dialog");
            dialogInterface.dismiss();
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: a */
        public void mo12682a(List<String> list) {
            C7234l.m30617e(list, "permissionsGranted");
            if (NetworkUtils.isWifiConnected(this.f21416a) || C5354k.m23875o()) {
                this.f21417b.m25114b0(this.f21416a, this.f21418c, this.f21419d, this.f21420e);
                return;
            }
            final CheckBox checkBox = new CheckBox(this.f21416a);
            checkBox.setText(R.string.remember_choice);
            AlertDialog.Builder view = new AlertDialog.Builder(this.f21416a).setMessage(this.f21416a.getResources().getString(R.string.tips_not_wifi)).setView(checkBox);
            String string = this.f21416a.getResources().getString(R.string.download_confirm);
            final HomeMoreOneFragment homeMoreOneFragment = this.f21417b;
            final Context context = this.f21416a;
            final Movies movies = this.f21418c;
            final View view2 = this.f21419d;
            final int i = this.f21420e;
            view.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.limit.cache.ui.fragment.home.more.c
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    HomeMoreOneFragment.C5643c.m25132e(checkBox, homeMoreOneFragment, context, movies, view2, i, dialogInterface, i2);
                }
            }).setNegativeButton(this.f21416a.getResources().getString(R.string.download_cancel), DialogInterface$OnClickListenerC5652b.f21451a).create().show();
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: b */
        public void mo12683b(List<String> list, List<String> list2) {
            C7234l.m30617e(list, "deniedForever");
            C7234l.m30617e(list2, NetworkUtil.NETWORK_CLASS_DENIED);
            C1465z.m7463e(this.f21416a, this.f21417b.getString(R.string.nocache_tips));
            this.f21419d.setEnabled(true);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$d */
    /* loaded from: classes.dex */
    public static final class C5644d extends RecyclerView.AbstractC0678t {

        /* renamed from: a */
        private int f21421a;

        /* renamed from: b */
        private int f21422b;

        /* renamed from: c */
        final /* synthetic */ LinearLayoutManager f21423c;

        /* renamed from: d */
        final /* synthetic */ HomeMoreOneFragment f21424d;

        C5644d(LinearLayoutManager linearLayoutManager, HomeMoreOneFragment homeMoreOneFragment) {
            this.f21423c = linearLayoutManager;
            this.f21424d = homeMoreOneFragment;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
        /* renamed from: b */
        public void mo4200b(RecyclerView recyclerView, int i, int i2) {
            C7234l.m30617e(recyclerView, "recyclerView");
            super.mo4200b(recyclerView, i, i2);
            this.f21421a = this.f21423c.mo3713k2();
            this.f21422b = this.f21423c.mo3717n2();
            if (C6196c.m26995r().getPlayPosition() >= 0) {
                int playPosition = C6196c.m26995r().getPlayPosition();
                if ((playPosition >= this.f21421a && playPosition <= this.f21422b) || C6196c.m26996s(this.f21424d.f13543b)) {
                    return;
                }
                C6196c.m26999v();
                LikeMovieAdapter likeMovieAdapter = this.f21424d.f21403i;
                if (likeMovieAdapter == null) {
                    return;
                }
                likeMovieAdapter.notifyItemChanged(playPosition);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$e */
    /* loaded from: classes.dex */
    public static final class C5645e extends AbstractC5445c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5645e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            HomeMoreOneFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            super.mo10572a(th);
            HomeMoreOneFragment.this.m25115c0();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            HomeMoreOneFragment.this.m25116d0(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$f */
    /* loaded from: classes.dex */
    public static final class C5646f extends AbstractC5445c<PromoLink> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5646f(Activity activity) {
            super(activity, true);
            HomeMoreOneFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(PromoLink promoLink) {
            ApplicationC5319b.f20658h.mo12214p(promoLink);
            C1464y.m7450c(ApplicationC5319b.f20658h.mo12203f().getLink(), HomeMoreOneFragment.this.f13543b);
            HomeMoreOneFragment homeMoreOneFragment = HomeMoreOneFragment.this;
            C1465z.m7463e(homeMoreOneFragment.f13543b, homeMoreOneFragment.getString(R.string.copy_success));
            Context context = HomeMoreOneFragment.this.getContext();
            if (context == null) {
                return;
            }
            C5352i.m23821W(context, ApplicationC5319b.f20658h.mo12203f().getLink());
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$g */
    /* loaded from: classes.dex */
    public static final class C5647g extends AbstractC5445c<CacheUrl> {

        /* renamed from: d */
        final /* synthetic */ View f21427d;

        /* renamed from: e */
        final /* synthetic */ Context f21428e;

        /* renamed from: f */
        final /* synthetic */ Movies f21429f;

        /* renamed from: g */
        final /* synthetic */ HomeMoreOneFragment f21430g;

        /* renamed from: h */
        final /* synthetic */ int f21431h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5647g(View view, Context context, Movies movies, HomeMoreOneFragment homeMoreOneFragment, int i) {
            super((Activity) context, true);
            this.f21427d = view;
            this.f21428e = context;
            this.f21429f = movies;
            this.f21430g = homeMoreOneFragment;
            this.f21431h = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            this.f21427d.setEnabled(true);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(CacheUrl cacheUrl) {
            this.f21427d.setEnabled(false);
            long m15443e = C3364g.m15443e(C1449m.m7391b());
            C1441g.f6854a.mo6765a(C7234l.m30623k("availablesize:", Long.valueOf(m15443e)));
            if (m15443e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
                ToastUtils.m15311s("空间不足！！！", new Object[0]);
                this.f21427d.setEnabled(true);
                return;
            }
            C1465z.m7463e(this.f21428e, "已添加到下载队列");
            this.f21427d.setEnabled(true);
            Movies movies = this.f21429f;
            if (movies != null) {
                movies.setIs_cache(1);
            }
            LikeMovieAdapter likeMovieAdapter = this.f21430g.f21403i;
            if (likeMovieAdapter != null) {
                likeMovieAdapter.notifyItemChanged(this.f21431h, "down");
            }
            Movies movies2 = this.f21429f;
            String str = null;
            long m23918c = C5361n.m23918c(movies2 == null ? null : movies2.getTitle(), cacheUrl == null ? null : cacheUrl.getUrl(), this.f21428e);
            C5366o c5366o = C5366o.f20750a;
            Movies movies3 = this.f21429f;
            String id = movies3 == null ? null : movies3.getId();
            String m30623k = C7234l.m30623k(cacheUrl == null ? null : cacheUrl.getUrl(), "");
            Movies movies4 = this.f21429f;
            String title = movies4 == null ? null : movies4.getTitle();
            Movies movies5 = this.f21429f;
            String cover = movies5 == null ? null : movies5.getCover();
            Movies movies6 = this.f21429f;
            if (movies6 != null) {
                str = movies6.getDuration();
            }
            c5366o.mo20842b(id, m30623k, title, cover, String.valueOf(str), m23918c);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.home.more.HomeMoreOneFragment$h */
    /* loaded from: classes.dex */
    public static final class C5648h extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ Movies f21432d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f21433e;

        /* renamed from: f */
        final /* synthetic */ HomeMoreOneFragment f21434f;

        /* renamed from: g */
        final /* synthetic */ int f21435g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5648h(Movies movies, LikeButton likeButton, HomeMoreOneFragment homeMoreOneFragment, int i, Activity activity) {
            super(activity, false);
            this.f21432d = movies;
            this.f21433e = likeButton;
            this.f21434f = homeMoreOneFragment;
            this.f21435g = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            this.f21433e.setLiked(Boolean.FALSE);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            HomeMoreOneFragment homeMoreOneFragment;
            Activity activity;
            int i;
            Movies movies = this.f21432d;
            if (movies != null && movies.getIs_like() == 0) {
                this.f21432d.setIs_like(1);
                Movies movies2 = this.f21432d;
                movies2.setUp_num(movies2.getUp_num() + 1);
                this.f21433e.setLiked(Boolean.TRUE);
                LikeMovieAdapter likeMovieAdapter = this.f21434f.f21403i;
                if (likeMovieAdapter != null) {
                    likeMovieAdapter.notifyItemChanged(this.f21435g, "like");
                }
                homeMoreOneFragment = this.f21434f;
                activity = homeMoreOneFragment.f13543b;
                i = R.string.like_success;
            } else {
                Movies movies3 = this.f21432d;
                if (movies3 != null) {
                    movies3.setIs_like(0);
                }
                this.f21433e.setLiked(Boolean.FALSE);
                homeMoreOneFragment = this.f21434f;
                activity = homeMoreOneFragment.f13543b;
                i = R.string.unlike_success;
            }
            C1465z.m7463e(activity, homeMoreOneFragment.getString(i));
        }
    }

    /* renamed from: R */
    private final void m25104R(Movies movies, View view, int i) {
        C5456i.m24297b().mo21019V(movies == null ? null : movies.getId()).mo24599k(C1459v.m7425g(this)).mo24598d(new C5641b(movies, view, i, getActivity()));
    }

    /* renamed from: S */
    public final void m25105S(Movies movies, View view, int i) {
        if (C5366o.f20750a.mo20843c(movies == null ? null : movies.getId())) {
            C5352i.m23838p(this.f13543b);
            return;
        }
        Activity activity = this.f13543b;
        C7234l.m30616d(activity, "mActivity");
        m25106T(activity, movies, view, i);
    }

    /* renamed from: T */
    private final void m25106T(Context context, Movies movies, View view, int i) {
        view.setEnabled(false);
        C3385p.m15561x("STORAGE").mo12680n(new C5643c(context, this, movies, view, i)).mo12681z();
    }

    /* renamed from: U */
    private final C7118r m25107U() {
        m25110X();
        return C7118r.f26294a;
    }

    /* renamed from: V */
    private final void m25108V() {
        this.f21406l = requireArguments().getString("id");
        this.f21407m = requireArguments().getString("type");
    }

    /* renamed from: X */
    private final void m25110X() {
        C5456i.m24297b().mo21015S0(this.f21406l, this.f21407m, this.f21405k, 16).mo24599k(C1459v.m7425g(this)).mo24598d(this.f21410p);
    }

    /* renamed from: Y */
    public static final void m25111Y(DialogC3324g dialogC3324g, HomeMoreOneFragment homeMoreOneFragment, Movies movies, View view, int i) {
        C7234l.m30617e(dialogC3324g, "$dialog");
        C7234l.m30617e(homeMoreOneFragment, "this$0");
        C7234l.m30617e(view, "$view");
        dialogC3324g.dismiss();
        homeMoreOneFragment.m25104R(movies, view, i);
    }

    /* renamed from: Z */
    private final void m25112Z() {
        C5456i.m24297b().mo21009P0().mo24599k(C1459v.m7425g(this)).mo24598d(new C5646f(this.f13543b));
    }

    /* renamed from: a0 */
    private final void m25113a0(Intent intent) {
        ArrayList<String> stringArrayListExtra = intent == null ? null : intent.getStringArrayListExtra("listSheetFolder");
        LikeMovieAdapter likeMovieAdapter = this.f21403i;
        List<Movies> data = likeMovieAdapter == null ? null : likeMovieAdapter.getData();
        C7256c m30486g = data == null ? null : C7143l.m30486g(data);
        C7234l.m30615c(m30486g);
        int mo25046b = m30486g.mo25046b();
        int mo25047c = m30486g.mo25047c();
        if (mo25046b <= mo25047c) {
            while (true) {
                int i = mo25046b + 1;
                data.get(mo25046b).setIs_folder(0);
                int i2 = 0;
                while (true) {
                    Integer valueOf = stringArrayListExtra == null ? null : Integer.valueOf(stringArrayListExtra.size());
                    C7234l.m30615c(valueOf);
                    if (i2 >= valueOf.intValue()) {
                        break;
                    }
                    Object[] array = new C7082f(",").mo24813c(stringArrayListExtra.get(i2), 0).toArray(new String[0]);
                    Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                    String[] strArr = (String[]) array;
                    while (i2 < strArr.length) {
                        if (C7234l.m30613a(strArr[0], data.get(mo25046b).getId())) {
                            data.get(mo25046b).setIs_folder(1);
                        }
                        i2++;
                    }
                    i2++;
                }
                if (mo25046b == mo25047c) {
                    break;
                }
                mo25046b = i;
            }
        }
        LikeMovieAdapter likeMovieAdapter2 = this.f21403i;
        if (likeMovieAdapter2 == null) {
            return;
        }
        likeMovieAdapter2.setNewData(data);
    }

    /* renamed from: b0 */
    public final void m25114b0(Context context, Movies movies, View view, int i) {
        C5456i.m24297b().mo21010Q(movies == null ? null : movies.getId()).mo24599k(C1459v.m7424f((RxAppCompatActivity) context)).mo24598d(new C5647g(view, context, movies, this, i));
    }

    /* renamed from: c0 */
    public final void m25115c0() {
        LoadService<?> loadService;
        List<Movies> data;
        SmartRefreshLayout smartRefreshLayout = this.f21402h;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo22393w();
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f21402h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22382r();
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f21402h;
        boolean z = false;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.mo22350I(false);
        }
        if (this.f21405k == 1) {
            LikeMovieAdapter likeMovieAdapter = this.f21403i;
            if (likeMovieAdapter != null && (data = likeMovieAdapter.getData()) != null && data.isEmpty()) {
                z = true;
            }
            if (!z || (loadService = this.f21408n) == null) {
                return;
            }
            loadService.showCallback(C5329b.class);
        }
    }

    /* renamed from: d0 */
    public final void m25116d0(ListEntity<Movies> listEntity) {
        List<Movies> list;
        LikeMovieAdapter likeMovieAdapter;
        List<Movies> list2;
        List<Movies> data;
        LoadService<?> loadService;
        SmartRefreshLayout smartRefreshLayout;
        SmartRefreshLayout smartRefreshLayout2 = this.f21402h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22393w();
        }
        SmartRefreshLayout smartRefreshLayout3 = this.f21402h;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.mo22382r();
        }
        SmartRefreshLayout smartRefreshLayout4 = this.f21402h;
        boolean z = true;
        if (smartRefreshLayout4 != null) {
            smartRefreshLayout4.mo22350I(true);
        }
        LoadService<?> loadService2 = this.f21408n;
        if (loadService2 != null) {
            loadService2.showSuccess();
        }
        if (this.f21405k == 1) {
            LikeMovieAdapter likeMovieAdapter2 = this.f21403i;
            if (likeMovieAdapter2 != null) {
                likeMovieAdapter2.setNewData(listEntity == null ? null : listEntity.getList());
            }
        } else if (listEntity != null && (list = listEntity.getList()) != null && (likeMovieAdapter = this.f21403i) != null) {
            likeMovieAdapter.addData((Collection) list);
        }
        if (((listEntity == null || (list2 = listEntity.getList()) == null) ? 0 : list2.size()) < 16 && (smartRefreshLayout = this.f21402h) != null) {
            smartRefreshLayout.mo22392v();
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f21403i;
        if (likeMovieAdapter3 == null || (data = likeMovieAdapter3.getData()) == null || !data.isEmpty()) {
            z = false;
        }
        if (!z || (loadService = this.f21408n) == null) {
            return;
        }
        loadService.showCallback(C5328a.class);
    }

    /* renamed from: e0 */
    private final void m25117e0(LikeButton likeButton, Movies movies, int i) {
        C5456i.m24297b().mo21045k0(movies == null ? null : movies.getId(), 1).mo24599k(C1459v.m7425g(this)).mo24598d(new C5648h(movies, likeButton, this, i, this.f13543b));
    }

    @Override // com.limit.cache.p337d.AbstractC5378w
    /* renamed from: C */
    public void mo20871C(LikeButton likeButton, int i) {
        C7234l.m30617e(likeButton, "likeButton");
        Activity activity = this.f13543b;
        C1465z.m7463e(activity, activity.getString(R.string.already_liked));
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void CoverPlayerDurationEvent() {
        m25107U();
    }

    @Override // com.limit.cache.p337d.AbstractC5378w
    /* renamed from: D */
    public void mo20872D(LikeButton likeButton, int i) {
        C7234l.m30617e(likeButton, "likeButton");
        LikeMovieAdapter likeMovieAdapter = this.f21403i;
        m25117e0(likeButton, likeMovieAdapter == null ? null : likeMovieAdapter.getItem(i), i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        m25108V();
        View view = this.f21401g;
        SmartRefreshLayout smartRefreshLayout = null;
        this.f21404j = view == null ? null : (RecyclerView) view.findViewById(R.id.recyclerView);
        View view2 = this.f21401g;
        if (view2 != null) {
            smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        }
        this.f21402h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo22350I(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13543b);
        RecyclerView recyclerView = this.f21404j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        LikeMovieAdapter likeMovieAdapter = new LikeMovieAdapter();
        this.f21403i = likeMovieAdapter;
        if (likeMovieAdapter != null) {
            likeMovieAdapter.bindToRecyclerView(this.f21404j);
        }
        LikeMovieAdapter likeMovieAdapter2 = this.f21403i;
        if (likeMovieAdapter2 != null) {
            likeMovieAdapter2.setOnItemChildClickListener(this);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f21402h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22356O(this);
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f21403i;
        if (likeMovieAdapter3 != null) {
            likeMovieAdapter3.mo19260K(this);
        }
        RecyclerView recyclerView2 = this.f21404j;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.mo3847l(new C5644d(linearLayoutManager, this));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m25107U();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21405k = 1;
        C6196c.m26999v();
        LikeMovieAdapter likeMovieAdapter = this.f21403i;
        if (likeMovieAdapter != null) {
            likeMovieAdapter.removeAllFooterView();
        }
        m25107U();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            m25113a0(intent);
        }
    }

    @AbstractC7775m
    public final void onCollectEvent(C5357l c5357l) {
        C7234l.m30617e(c5357l, "collectEvent");
        LikeMovieAdapter likeMovieAdapter = this.f21403i;
        List<Movies> data = likeMovieAdapter == null ? null : likeMovieAdapter.getData();
        C7234l.m30615c(data);
        for (Movies movies : data) {
            String id = movies.getId();
            if (C7234l.m30613a(id, c5357l.mo20835a() + "")) {
                movies.setIs_folder(1);
                LikeMovieAdapter likeMovieAdapter2 = this.f21403i;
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
        C7234l.m30617e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        LikeMovieAdapter likeMovieAdapter2 = this.f21403i;
        if (likeMovieAdapter2 != null) {
            Boolean valueOf = likeMovieAdapter2 == null ? null : Boolean.valueOf(likeMovieAdapter2.mo19263t());
            C7234l.m30615c(valueOf);
            if (!valueOf.booleanValue() || this.f21409o || (likeMovieAdapter = this.f21403i) == null) {
                return;
            }
            likeMovieAdapter.mo19257E(requireActivity(), configuration);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        this.f21401g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f21408n = LoadSir.getDefault().register(this.f21401g, this);
        if (!C7759c.m32683c().mo26424j(this)) {
            C7759c.m32683c().mo26426p(this);
        }
        LoadService<?> loadService = this.f21408n;
        if (loadService == null) {
            return null;
        }
        return loadService.getLoadLayout();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
        C6196c.m26999v();
        LikeMovieAdapter likeMovieAdapter = this.f21403i;
        if (likeMovieAdapter == null || likeMovieAdapter == null) {
            return;
        }
        likeMovieAdapter.mo19258F();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, final View view, final int i) {
        Movies item;
        C7234l.m30617e(view, "view");
        LikeMovieAdapter likeMovieAdapter = this.f21403i;
        String str = null;
        String str2 = null;
        Integer num = null;
        str = null;
        final Movies item2 = likeMovieAdapter == null ? null : likeMovieAdapter.getItem(i);
        if (!C3323f.m15249a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.cl_content /* 2131361986 */:
                MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
                FragmentActivity activity = getActivity();
                LikeMovieAdapter likeMovieAdapter2 = this.f21403i;
                if (likeMovieAdapter2 != null && (item = likeMovieAdapter2.getItem(i)) != null) {
                    str = item.getId();
                }
                c5763a.mo21475a(activity, str);
                return;
            case R.id.iv_cache /* 2131362261 */:
            case R.id.tv_down /* 2131362882 */:
                if (!C5507j.f21042a.mo21154a(item2 == null ? null : item2.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    if (item2 != null) {
                        num = Integer.valueOf(item2.getType());
                    }
                    if (num != null && num.intValue() == 2) {
                        if (item2.getIs_buy() != 1) {
                            final DialogC3324g dialogC3324g = new DialogC3324g(requireContext(), Html.fromHtml("确认支付<font color='#FF940E'>" + ((Object) item2.getPrice()) + "</font>元?"));
                            dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.ui.fragment.home.more.a
                                @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                                /* renamed from: a */
                                public final void mo12564a() {
                                    HomeMoreOneFragment.m25111Y(dialogC3324g, this, item2, view, i);
                                }
                            });
                            dialogC3324g.show();
                            return;
                        }
                    } else if (((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) && !ApplicationC5319b.f20658h.mo12206i()) {
                        C5358m.m23908q(getContext());
                        return;
                    }
                    m25105S(item2, view, i);
                    return;
                }
                break;
            case R.id.iv_favor /* 2131362275 */:
            case R.id.ll_collect /* 2131362358 */:
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    boolean z = false;
                    if (item2 != null && item2.getIs_folder() == 1) {
                        z = true;
                    }
                    if (z) {
                        startActivityForResult(new Intent(this.f13543b, MySheetFolderActivity.class), 2);
                        return;
                    }
                    Activity activity2 = this.f13543b;
                    if (item2 != null) {
                        str2 = item2.getId();
                    }
                    new CreateSheetDialog(activity2, str2, true).show(getChildFragmentManager(), "sheetDialog");
                    return;
                }
                break;
            case R.id.iv_shares /* 2131362317 */:
            case R.id.ll_share /* 2131362380 */:
                m25112Z();
                return;
            default:
                return;
        }
        C5352i.m23845w(this.f13543b);
    }

    @AbstractC7775m
    public final void onMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        List<Movies> data;
        List<Movies> data2;
        C7234l.m30617e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        LikeMovieAdapter likeMovieAdapter = this.f21403i;
        C7256c m30486g = (likeMovieAdapter == null || (data = likeMovieAdapter.getData()) == null) ? null : C7143l.m30486g(data);
        C7234l.m30615c(m30486g);
        int mo25046b = m30486g.mo25046b();
        int mo25047c = m30486g.mo25047c();
        if (mo25046b <= mo25047c) {
            while (true) {
                int i = mo25046b + 1;
                LikeMovieAdapter likeMovieAdapter2 = this.f21403i;
                Movies movies = (likeMovieAdapter2 == null || (data2 = likeMovieAdapter2.getData()) == null) ? null : data2.get(mo25046b);
                if (C7234l.m30613a(movies == null ? null : movies.getId(), id)) {
                    if (movies != null) {
                        movies.setIs_buy(1);
                    }
                    LikeMovieAdapter likeMovieAdapter3 = this.f21403i;
                    if (likeMovieAdapter3 != null) {
                        likeMovieAdapter3.notifyItemChanged(mo25046b);
                    }
                }
                if (mo25046b == mo25047c) {
                    return;
                }
                mo25046b = i;
            }
        }
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6196c.m26997t();
        this.f21409o = true;
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        m25107U();
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C6196c.m26998u();
        this.f21409o = false;
    }

    @AbstractC7775m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        C7234l.m30617e(videoCacheEvent, "event");
        if (videoCacheEvent.getType() == -1) {
            this.f21405k = 1;
            m25107U();
        }
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21405k++;
        m25107U();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: r */
    public void mo12196r() {
        super.mo12196r();
        C6196c.m26997t();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void updateUserLocalDataEvent(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        this.f21405k = 1;
        m25107U();
    }
}
