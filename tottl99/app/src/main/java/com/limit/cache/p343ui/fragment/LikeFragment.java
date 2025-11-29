package com.limit.cache.p343ui.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5507j;
import com.limit.cache.p343ui.fragment.LikeFragment;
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
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.ui.fragment.LikeFragment */
/* loaded from: classes.dex */
public final class LikeFragment extends LazyFragment implements AbstractC6177h, BaseQuickAdapter.OnItemChildClickListener, AbstractC5378w, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5540a f21108f = new C5540a(null);

    /* renamed from: g */
    private View f21109g;

    /* renamed from: h */
    private SmartRefreshLayout f21110h;

    /* renamed from: i */
    private LikeMovieAdapter f21111i;

    /* renamed from: j */
    private RecyclerView f21112j;

    /* renamed from: n */
    private int f21116n;

    /* renamed from: o */
    private LoadService<?> f21117o;

    /* renamed from: p */
    private int f21118p;

    /* renamed from: k */
    private int f21113k = 1;

    /* renamed from: l */
    private String f21114l = "";

    /* renamed from: m */
    private int f21115m = 2;

    /* renamed from: q */
    private final AbstractC5445c<ListEntity<Movies>> f21119q = new C5545e(getActivity());

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$a */
    /* loaded from: classes.dex */
    public static final class C5540a {
        private C5540a() {
        }

        public /* synthetic */ C5540a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final LikeFragment mo21218a(int i) {
            LikeFragment likeFragment = new LikeFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("typeVideo", i);
            likeFragment.setArguments(bundle);
            return likeFragment;
        }

        /* renamed from: b */
        public final LikeFragment mo21219b(int i, String str, int i2) {
            LikeFragment likeFragment = new LikeFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("subCategoryId", i);
            bundle.putInt("typeId", i2);
            bundle.putString("categoryId", str);
            likeFragment.setArguments(bundle);
            return likeFragment;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$b */
    /* loaded from: classes.dex */
    public static final class C5541b extends AbstractC5445c<MovieBuyResult> {

        /* renamed from: e */
        final /* synthetic */ Movies f21121e;

        /* renamed from: f */
        final /* synthetic */ View f21122f;

        /* renamed from: g */
        final /* synthetic */ int f21123g;

        /* renamed from: com.limit.cache.ui.fragment.LikeFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C5542a extends AbstractC7236m implements AbstractC7198a<C7118r> {

            /* renamed from: b */
            final /* synthetic */ LikeFragment f21124b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5542a(LikeFragment likeFragment) {
                super(0);
                this.f21124b = likeFragment;
            }

            @Override // p423f.p437x.p438b.AbstractC7198a
            /* renamed from: b */
            public /* bridge */ /* synthetic */ C7118r mo21221b() {
                mo21222d();
                return C7118r.f26294a;
            }

            /* renamed from: d */
            public final void mo21222d() {
                C5352i.m23816R(this.f21124b.getContext());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5541b(Movies movies, View view, int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            LikeFragment.this = r1;
            this.f21121e = movies;
            this.f21122f = view;
            this.f21123g = i;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MovieBuyResult movieBuyResult) {
            Integer valueOf = movieBuyResult == null ? null : Integer.valueOf(movieBuyResult.getMovie_code());
            if (valueOf != null && valueOf.intValue() == 1) {
                C5358m.f20746a.mo20837n(LikeFragment.this.getContext(), "陌币余额不足", new C5542a(LikeFragment.this));
            } else if (valueOf == null || valueOf.intValue() != 3) {
            } else {
                LikeFragment.this.m24612S(this.f21121e, this.f21122f, this.f21123g);
                this.f21121e.setIs_buy(1);
                C1465z.m7463e(LikeFragment.this.getContext(), "购买成功,开始下载");
                C7759c.m32683c().mo26425l(new MovieBuyEvent(this.f21121e.getId()));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$c */
    /* loaded from: classes.dex */
    public static final class C5543c implements C3385p.AbstractC3387b {

        /* renamed from: a */
        final /* synthetic */ Context f21125a;

        /* renamed from: b */
        final /* synthetic */ LikeFragment f21126b;

        /* renamed from: c */
        final /* synthetic */ Movies f21127c;

        /* renamed from: d */
        final /* synthetic */ View f21128d;

        /* renamed from: e */
        final /* synthetic */ int f21129e;

        C5543c(Context context, LikeFragment likeFragment, Movies movies, View view, int i) {
            this.f21125a = context;
            this.f21126b = likeFragment;
            this.f21127c = movies;
            this.f21128d = view;
            this.f21129e = i;
        }

        /* renamed from: e */
        public static final void m24642e(CheckBox checkBox, LikeFragment likeFragment, Context context, Movies movies, View view, int i, DialogInterface dialogInterface, int i2) {
            C7234l.m30617e(checkBox, "$checkBox");
            C7234l.m30617e(likeFragment, "this$0");
            C7234l.m30617e(context, "$mActivity");
            C7234l.m30617e(view, "$view");
            C5354k.m23862I(checkBox.isChecked());
            likeFragment.m24623d0(context, movies, view, i);
        }

        /* renamed from: f */
        public static final void m24643f(DialogInterface dialogInterface, int i) {
            C7234l.m30617e(dialogInterface, "dialog");
            dialogInterface.dismiss();
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: a */
        public void mo12682a(List<String> list) {
            C7234l.m30617e(list, "permissionsGranted");
            if (NetworkUtils.isWifiConnected(this.f21125a) || C5354k.m23875o()) {
                this.f21126b.m24623d0(this.f21125a, this.f21127c, this.f21128d, this.f21129e);
                return;
            }
            final CheckBox checkBox = new CheckBox(this.f21125a);
            checkBox.setText(R.string.remember_choice);
            AlertDialog.Builder view = new AlertDialog.Builder(this.f21125a).setMessage(this.f21125a.getResources().getString(R.string.tips_not_wifi)).setView(checkBox);
            String string = this.f21125a.getResources().getString(R.string.download_confirm);
            final LikeFragment likeFragment = this.f21126b;
            final Context context = this.f21125a;
            final Movies movies = this.f21127c;
            final View view2 = this.f21128d;
            final int i = this.f21129e;
            view.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.limit.cache.ui.fragment.g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    LikeFragment.C5543c.m24642e(checkBox, likeFragment, context, movies, view2, i, dialogInterface, i2);
                }
            }).setNegativeButton(this.f21125a.getResources().getString(R.string.download_cancel), DialogInterface$OnClickListenerC5610f.f21331a).create().show();
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: b */
        public void mo12683b(List<String> list, List<String> list2) {
            C7234l.m30617e(list, "deniedForever");
            C7234l.m30617e(list2, NetworkUtil.NETWORK_CLASS_DENIED);
            C1465z.m7463e(this.f21125a, this.f21126b.getString(R.string.nocache_tips));
            this.f21128d.setEnabled(true);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$d */
    /* loaded from: classes.dex */
    public static final class C5544d extends RecyclerView.AbstractC0678t {

        /* renamed from: a */
        private int f21130a;

        /* renamed from: b */
        private int f21131b;

        /* renamed from: c */
        final /* synthetic */ LinearLayoutManager f21132c;

        /* renamed from: d */
        final /* synthetic */ LikeFragment f21133d;

        C5544d(LinearLayoutManager linearLayoutManager, LikeFragment likeFragment) {
            this.f21132c = linearLayoutManager;
            this.f21133d = likeFragment;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0678t
        /* renamed from: b */
        public void mo4200b(RecyclerView recyclerView, int i, int i2) {
            C7234l.m30617e(recyclerView, "recyclerView");
            super.mo4200b(recyclerView, i, i2);
            this.f21130a = this.f21132c.mo3713k2();
            this.f21131b = this.f21132c.mo3717n2();
            if (C6196c.m26995r().getPlayPosition() >= 0) {
                int playPosition = C6196c.m26995r().getPlayPosition();
                if ((playPosition >= this.f21130a && playPosition <= this.f21131b) || C6196c.m26996s(this.f21133d.f13543b)) {
                    return;
                }
                C6196c.m26999v();
                LikeMovieAdapter likeMovieAdapter = this.f21133d.f21111i;
                C7234l.m30615c(likeMovieAdapter);
                likeMovieAdapter.notifyItemChanged(playPosition);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$e */
    /* loaded from: classes.dex */
    public static final class C5545e extends AbstractC5445c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5545e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            LikeFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c, p393d.p394a.AbstractC6887j
        /* renamed from: a */
        public void mo10572a(Throwable th) {
            C7234l.m30617e(th, "e");
            super.mo10572a(th);
            LikeFragment.this.m24624e0();
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            LikeFragment.this.m24625f0(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$f */
    /* loaded from: classes.dex */
    public static final class C5546f extends AbstractC5445c<PromoLink> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5546f(Activity activity) {
            super(activity, true);
            LikeFragment.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(PromoLink promoLink) {
            ApplicationC5319b.f20658h.mo12214p(promoLink);
            C1464y.m7450c(ApplicationC5319b.f20658h.mo12203f().getLink(), LikeFragment.this.f13543b);
            LikeFragment likeFragment = LikeFragment.this;
            C1465z.m7463e(likeFragment.f13543b, likeFragment.getString(R.string.copy_success));
            Context context = LikeFragment.this.getContext();
            C7234l.m30615c(context);
            C7234l.m30616d(context, "context!!");
            C5352i.m23821W(context, ApplicationC5319b.f20658h.mo12203f().getLink());
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$g */
    /* loaded from: classes.dex */
    public static final class C5547g extends AbstractC5445c<CacheUrl> {

        /* renamed from: d */
        final /* synthetic */ View f21136d;

        /* renamed from: e */
        final /* synthetic */ Context f21137e;

        /* renamed from: f */
        final /* synthetic */ Movies f21138f;

        /* renamed from: g */
        final /* synthetic */ LikeFragment f21139g;

        /* renamed from: h */
        final /* synthetic */ int f21140h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5547g(View view, Context context, Movies movies, LikeFragment likeFragment, int i) {
            super((Activity) context, true);
            this.f21136d = view;
            this.f21137e = context;
            this.f21138f = movies;
            this.f21139g = likeFragment;
            this.f21140h = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            this.f21136d.setEnabled(true);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(CacheUrl cacheUrl) {
            this.f21136d.setEnabled(false);
            long m15443e = C3364g.m15443e(C1449m.m7391b());
            C1441g.f6854a.mo6765a(C7234l.m30623k("availablesize:", Long.valueOf(m15443e)));
            if (m15443e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
                ToastUtils.m15311s("空间不足！！！", new Object[0]);
                this.f21136d.setEnabled(true);
                return;
            }
            C1465z.m7463e(this.f21137e, "已添加到下载队列");
            this.f21136d.setEnabled(true);
            this.f21138f.setIs_cache(1);
            LikeMovieAdapter likeMovieAdapter = this.f21139g.f21111i;
            C7234l.m30615c(likeMovieAdapter);
            likeMovieAdapter.notifyItemChanged(this.f21140h, "down");
            String str = null;
            long m23918c = C5361n.m23918c(this.f21138f.getTitle(), cacheUrl == null ? null : cacheUrl.getUrl(), this.f21137e);
            C5366o c5366o = C5366o.f20750a;
            String id = this.f21138f.getId();
            if (cacheUrl != null) {
                str = cacheUrl.getUrl();
            }
            String m30623k = C7234l.m30623k(str, "");
            String title = this.f21138f.getTitle();
            String cover = this.f21138f.getCover();
            String duration = this.f21138f.getDuration();
            C7234l.m30616d(duration, "movie.duration");
            c5366o.mo20842b(id, m30623k, title, cover, duration, m23918c);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$h */
    /* loaded from: classes.dex */
    public static final class C5548h extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ Movies f21141d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f21142e;

        /* renamed from: f */
        final /* synthetic */ LikeFragment f21143f;

        /* renamed from: g */
        final /* synthetic */ int f21144g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5548h(Movies movies, LikeButton likeButton, LikeFragment likeFragment, int i, Activity activity) {
            super(activity, false);
            this.f21141d = movies;
            this.f21142e = likeButton;
            this.f21143f = likeFragment;
            this.f21144g = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            super.mo19353f(str);
            this.f21142e.setLiked(Boolean.FALSE);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            LikeFragment likeFragment;
            Activity activity;
            int i;
            if (this.f21141d.getIs_like() == 0) {
                this.f21141d.setIs_like(1);
                Movies movies = this.f21141d;
                movies.setUp_num(movies.getUp_num() + 1);
                this.f21142e.setLiked(Boolean.TRUE);
                LikeMovieAdapter likeMovieAdapter = this.f21143f.f21111i;
                C7234l.m30615c(likeMovieAdapter);
                likeMovieAdapter.notifyItemChanged(this.f21144g, "like");
                likeFragment = this.f21143f;
                activity = likeFragment.f13543b;
                i = R.string.like_success;
            } else {
                this.f21141d.setIs_like(0);
                this.f21142e.setLiked(Boolean.FALSE);
                likeFragment = this.f21143f;
                activity = likeFragment.f13543b;
                i = R.string.unlike_success;
            }
            C1465z.m7463e(activity, likeFragment.getString(i));
        }
    }

    /* renamed from: R */
    private final void m24611R(Movies movies, View view, int i) {
        AbstractC5444b m24297b = C5456i.m24297b();
        C7234l.m30615c(movies);
        m24297b.mo21019V(movies.getId()).mo24599k(C1459v.m7425g(this)).mo24598d(new C5541b(movies, view, i, getActivity()));
    }

    /* renamed from: S */
    public final void m24612S(Movies movies, View view, int i) {
        C5366o c5366o = C5366o.f20750a;
        C7234l.m30615c(movies);
        if (c5366o.mo20843c(movies.getId())) {
            C5352i.m23838p(this.f13543b);
            return;
        }
        Activity activity = this.f13543b;
        C7234l.m30616d(activity, "mActivity");
        m24613T(activity, movies, view, i);
    }

    /* renamed from: T */
    private final void m24613T(Context context, Movies movies, View view, int i) {
        view.setEnabled(false);
        C3385p.m15561x("STORAGE").mo12680n(new C5543c(context, this, movies, view, i)).mo12681z();
    }

    /* renamed from: U */
    private final C7118r m24614U() {
        C5456i.m24297b().mo20991G0(this.f21113k, 16).mo24599k(C1459v.m7425g(this)).mo24598d(this.f21119q);
        return C7118r.f26294a;
    }

    /* renamed from: V */
    private final C7118r m24615V() {
        C5456i.m24297b().mo21042j(this.f21113k, 16).mo24599k(C1459v.m7425g(this)).mo24598d(this.f21119q);
        return C7118r.f26294a;
    }

    /* renamed from: W */
    private final C7118r m24616W() {
        int i = this.f21118p;
        if (i == 0) {
            m24619Z();
        } else if (1 == i) {
            m24615V();
        } else if (2 == i) {
            m24614U();
        }
        return C7118r.f26294a;
    }

    /* renamed from: X */
    private final void m24617X() {
        this.f21115m = requireArguments().getInt("subCategoryId");
        this.f21114l = requireArguments().getString("categoryId");
        this.f21116n = requireArguments().getInt("typeId");
        this.f21118p = requireArguments().getInt("typeVideo", 0);
    }

    /* renamed from: Z */
    private final void m24619Z() {
        C5456i.m24297b().mo21053o0(this.f21114l, this.f21116n + "", this.f21115m + "", "", this.f21113k, 16).mo24599k(C1459v.m7425g(this)).mo24598d(this.f21119q);
    }

    /* renamed from: a0 */
    public static final void m24620a0(DialogC3324g dialogC3324g, LikeFragment likeFragment, Movies movies, View view, int i) {
        C7234l.m30617e(dialogC3324g, "$dialog");
        C7234l.m30617e(likeFragment, "this$0");
        C7234l.m30617e(view, "$view");
        dialogC3324g.dismiss();
        likeFragment.m24611R(movies, view, i);
    }

    /* renamed from: b0 */
    private final void m24621b0() {
        C5456i.m24297b().mo21009P0().mo24599k(C1459v.m7425g(this)).mo24598d(new C5546f(this.f13543b));
    }

    /* renamed from: c0 */
    private final void m24622c0(Intent intent) {
        C7234l.m30615c(intent);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("listSheetFolder");
        LikeMovieAdapter likeMovieAdapter = this.f21111i;
        C7234l.m30615c(likeMovieAdapter);
        List<Movies> data = likeMovieAdapter.getData();
        C7234l.m30616d(data, "movieAdapter!!.data");
        int size = data.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                data.get(i).setIs_folder(0);
                int i3 = 0;
                while (true) {
                    C7234l.m30615c(stringArrayListExtra);
                    if (i3 >= stringArrayListExtra.size()) {
                        break;
                    }
                    Object[] array = new C7082f(",").mo24813c(stringArrayListExtra.get(i3), 0).toArray(new String[0]);
                    Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                    String[] strArr = (String[]) array;
                    while (i3 < strArr.length) {
                        if (C7234l.m30613a(strArr[0], data.get(i).getId())) {
                            data.get(i).setIs_folder(1);
                        }
                        i3++;
                    }
                    i3++;
                }
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        LikeMovieAdapter likeMovieAdapter2 = this.f21111i;
        C7234l.m30615c(likeMovieAdapter2);
        likeMovieAdapter2.setNewData(data);
    }

    /* renamed from: d0 */
    public final void m24623d0(Context context, Movies movies, View view, int i) {
        AbstractC5444b m24297b = C5456i.m24297b();
        C7234l.m30615c(movies);
        m24297b.mo21010Q(movies.getId()).mo24599k(C1459v.m7424f((RxAppCompatActivity) context)).mo24598d(new C5547g(view, context, movies, this, i));
    }

    /* renamed from: e0 */
    public final void m24624e0() {
        SmartRefreshLayout smartRefreshLayout = this.f21110h;
        C7234l.m30615c(smartRefreshLayout);
        smartRefreshLayout.mo22393w();
        SmartRefreshLayout smartRefreshLayout2 = this.f21110h;
        C7234l.m30615c(smartRefreshLayout2);
        smartRefreshLayout2.mo22382r();
        SmartRefreshLayout smartRefreshLayout3 = this.f21110h;
        C7234l.m30615c(smartRefreshLayout3);
        smartRefreshLayout3.mo22350I(false);
        if (this.f21113k == 1) {
            LikeMovieAdapter likeMovieAdapter = this.f21111i;
            C7234l.m30615c(likeMovieAdapter);
            if (!likeMovieAdapter.getData().isEmpty()) {
                return;
            }
            LoadService<?> loadService = this.f21117o;
            C7234l.m30615c(loadService);
            loadService.showCallback(C5329b.class);
        }
    }

    /* renamed from: f0 */
    public final void m24625f0(ListEntity<Movies> listEntity) {
        List<Movies> list;
        SmartRefreshLayout smartRefreshLayout = this.f21110h;
        C7234l.m30615c(smartRefreshLayout);
        smartRefreshLayout.mo22393w();
        SmartRefreshLayout smartRefreshLayout2 = this.f21110h;
        C7234l.m30615c(smartRefreshLayout2);
        smartRefreshLayout2.mo22382r();
        SmartRefreshLayout smartRefreshLayout3 = this.f21110h;
        C7234l.m30615c(smartRefreshLayout3);
        smartRefreshLayout3.mo22350I(true);
        LoadService<?> loadService = this.f21117o;
        C7234l.m30615c(loadService);
        loadService.showSuccess();
        Integer num = null;
        if (this.f21113k == 1) {
            LikeMovieAdapter likeMovieAdapter = this.f21111i;
            C7234l.m30615c(likeMovieAdapter);
            likeMovieAdapter.setNewData(listEntity == null ? null : listEntity.getList());
        } else {
            LikeMovieAdapter likeMovieAdapter2 = this.f21111i;
            C7234l.m30615c(likeMovieAdapter2);
            List<Movies> list2 = listEntity == null ? null : listEntity.getList();
            C7234l.m30615c(list2);
            likeMovieAdapter2.addData((Collection) list2);
        }
        if (listEntity != null && (list = listEntity.getList()) != null) {
            num = Integer.valueOf(list.size());
        }
        C7234l.m30615c(num);
        if (num.intValue() < 16) {
            SmartRefreshLayout smartRefreshLayout4 = this.f21110h;
            C7234l.m30615c(smartRefreshLayout4);
            smartRefreshLayout4.mo22392v();
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f21111i;
        C7234l.m30615c(likeMovieAdapter3);
        if (likeMovieAdapter3.getData().isEmpty()) {
            LoadService<?> loadService2 = this.f21117o;
            C7234l.m30615c(loadService2);
            loadService2.showCallback(C5328a.class);
        }
    }

    /* renamed from: g0 */
    private final void m24626g0(LikeButton likeButton, Movies movies, int i) {
        AbstractC5444b m24297b = C5456i.m24297b();
        C7234l.m30615c(movies);
        m24297b.mo21045k0(movies.getId(), 1).mo24599k(C1459v.m7425g(this)).mo24598d(new C5548h(movies, likeButton, this, i, this.f13543b));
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
        m24616W();
    }

    @Override // com.limit.cache.p337d.AbstractC5378w
    /* renamed from: D */
    public void mo20872D(LikeButton likeButton, int i) {
        C7234l.m30617e(likeButton, "likeButton");
        LikeMovieAdapter likeMovieAdapter = this.f21111i;
        C7234l.m30615c(likeMovieAdapter);
        m24626g0(likeButton, likeMovieAdapter.getItem(i), i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo12193K() {
        m24617X();
        View view = this.f21109g;
        C7234l.m30615c(view);
        this.f21112j = (RecyclerView) view.findViewById(R.id.recyclerView);
        View view2 = this.f21109g;
        C7234l.m30615c(view2);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        this.f21110h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo22350I(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13543b);
        RecyclerView recyclerView = this.f21112j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        LikeMovieAdapter likeMovieAdapter = new LikeMovieAdapter();
        this.f21111i = likeMovieAdapter;
        C7234l.m30615c(likeMovieAdapter);
        likeMovieAdapter.bindToRecyclerView(this.f21112j);
        LikeMovieAdapter likeMovieAdapter2 = this.f21111i;
        C7234l.m30615c(likeMovieAdapter2);
        likeMovieAdapter2.setOnItemChildClickListener(this);
        SmartRefreshLayout smartRefreshLayout2 = this.f21110h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.mo22356O(this);
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f21111i;
        C7234l.m30615c(likeMovieAdapter3);
        likeMovieAdapter3.mo19260K(this);
        RecyclerView recyclerView2 = this.f21112j;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.mo3847l(new C5544d(linearLayoutManager, this));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo12194L() {
        super.mo12194L();
        m24616W();
    }

    @AbstractC7775m
    public final void OnMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        C7234l.m30617e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        LikeMovieAdapter likeMovieAdapter = this.f21111i;
        C7234l.m30615c(likeMovieAdapter);
        int size = likeMovieAdapter.getData().size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                LikeMovieAdapter likeMovieAdapter2 = this.f21111i;
                C7234l.m30615c(likeMovieAdapter2);
                Movies movies = likeMovieAdapter2.getData().get(i);
                if (C7234l.m30613a(movies.getId(), id)) {
                    movies.setIs_buy(1);
                    LikeMovieAdapter likeMovieAdapter3 = this.f21111i;
                    C7234l.m30615c(likeMovieAdapter3);
                    likeMovieAdapter3.notifyItemChanged(i);
                }
                if (i2 > size) {
                    return;
                }
                i = i2;
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
    /* renamed from: g */
    public void mo20900g(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21113k = 1;
        C6196c.m26999v();
        LikeMovieAdapter likeMovieAdapter = this.f21111i;
        C7234l.m30615c(likeMovieAdapter);
        likeMovieAdapter.removeAllFooterView();
        m24616W();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            m24622c0(intent);
        }
    }

    @AbstractC7775m
    public final void onCollectEvent(C5357l c5357l) {
        C7234l.m30617e(c5357l, "collectEvent");
        LikeMovieAdapter likeMovieAdapter = this.f21111i;
        C7234l.m30615c(likeMovieAdapter);
        for (Movies movies : likeMovieAdapter.getData()) {
            String id = movies.getId();
            if (C7234l.m30613a(id, c5357l.mo20835a() + "")) {
                movies.setIs_folder(1);
                LikeMovieAdapter likeMovieAdapter2 = this.f21111i;
                C7234l.m30615c(likeMovieAdapter2);
                likeMovieAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        this.f21109g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f21117o = LoadSir.getDefault().register(this.f21109g, this);
        if (!C7759c.m32683c().mo26424j(this)) {
            C7759c.m32683c().mo26426p(this);
        }
        LoadService<?> loadService = this.f21117o;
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
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, final View view, final int i) {
        C7234l.m30617e(view, "view");
        LikeMovieAdapter likeMovieAdapter = this.f21111i;
        C7234l.m30615c(likeMovieAdapter);
        final Movies item = likeMovieAdapter.getItem(i);
        if (!C3323f.m15249a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.cl_content /* 2131361986 */:
                MoviesDetailActivity.C5763a c5763a = MoviesDetailActivity.f21659A;
                FragmentActivity activity = getActivity();
                LikeMovieAdapter likeMovieAdapter2 = this.f21111i;
                C7234l.m30615c(likeMovieAdapter2);
                Movies item2 = likeMovieAdapter2.getItem(i);
                C7234l.m30615c(item2);
                c5763a.mo21475a(activity, item2.getId());
                return;
            case R.id.iv_cache /* 2131362261 */:
            case R.id.tv_down /* 2131362882 */:
                Integer num = null;
                if (!C5507j.f21042a.mo21154a(item == null ? null : item.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    if (item != null) {
                        num = Integer.valueOf(item.getType());
                    }
                    if (num != null && num.intValue() == 2) {
                        if (item.getIs_buy() != 1 && !ApplicationC5319b.f20658h.mo12207j()) {
                            final DialogC3324g dialogC3324g = new DialogC3324g(requireContext(), Html.fromHtml("确认支付<font color='#FF940E'>" + ((Object) item.getPrice()) + "</font>元?"));
                            dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.ui.fragment.h
                                @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                                /* renamed from: a */
                                public final void mo12564a() {
                                    LikeFragment.m24620a0(dialogC3324g, this, item, view, i);
                                }
                            });
                            dialogC3324g.show();
                            return;
                        }
                    } else if (((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) && !ApplicationC5319b.f20658h.mo12206i()) {
                        C5358m.m23908q(getContext());
                        return;
                    }
                    m24612S(item, view, i);
                    return;
                }
                break;
            case R.id.iv_favor /* 2131362275 */:
            case R.id.ll_collect /* 2131362358 */:
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    C7234l.m30615c(item);
                    if (item.getIs_folder() != 1) {
                        new CreateSheetDialog(this.f13543b, item.getId(), true).show(getChildFragmentManager(), "sheetDialog");
                        return;
                    } else {
                        startActivityForResult(new Intent(this.f13543b, MySheetFolderActivity.class), 2);
                        return;
                    }
                }
                break;
            case R.id.iv_shares /* 2131362317 */:
            case R.id.ll_share /* 2131362380 */:
                m24621b0();
                return;
            default:
                return;
        }
        C5352i.m23845w(this.f13543b);
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6196c.m26997t();
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7234l.m30617e(updateUserLocalDataEvent, "e");
        this.f21113k = 1;
        m24616W();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7234l.m30617e(view, C6448am.f23976aE);
        m24616W();
    }

    @AbstractC7775m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        C7234l.m30617e(videoCacheEvent, "event");
        if (videoCacheEvent.getType() == -1) {
            this.f21113k = 1;
            m24616W();
        }
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        this.f21113k++;
        m24616W();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: r */
    public void mo12196r() {
        super.mo12196r();
        C6196c.m26997t();
    }
}
