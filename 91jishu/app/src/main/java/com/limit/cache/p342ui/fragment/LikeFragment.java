package com.limit.cache.p342ui.fragment;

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
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5533j;
import com.limit.cache.p342ui.fragment.LikeFragment;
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
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.ui.fragment.LikeFragment */
/* loaded from: classes.dex */
public final class LikeFragment extends LazyFragment implements AbstractC6204h, BaseQuickAdapter.OnItemChildClickListener, AbstractC5403w, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5566a f23260f = new C5566a(null);

    /* renamed from: g */
    private View f23261g;

    /* renamed from: h */
    private SmartRefreshLayout f23262h;

    /* renamed from: i */
    private LikeMovieAdapter f23263i;

    /* renamed from: j */
    private RecyclerView f23264j;

    /* renamed from: n */
    private int f23268n;

    /* renamed from: o */
    private LoadService<?> f23269o;

    /* renamed from: p */
    private int f23270p;

    /* renamed from: k */
    private int f23265k = 1;

    /* renamed from: l */
    private String f23266l = "";

    /* renamed from: m */
    private int f23267m = 2;

    /* renamed from: q */
    private final AbstractC5471c<ListEntity<Movies>> f23271q = new C5571e(getActivity());

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$a */
    /* loaded from: classes.dex */
    public static final class C5566a {
        private C5566a() {
        }

        public /* synthetic */ C5566a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final LikeFragment m6854a(int i) {
            LikeFragment likeFragment = new LikeFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("typeVideo", i);
            likeFragment.setArguments(bundle);
            return likeFragment;
        }

        /* renamed from: b */
        public final LikeFragment m6853b(int i, String str, int i2) {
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
    public static final class C5567b extends AbstractC5471c<MovieBuyResult> {

        /* renamed from: e */
        final /* synthetic */ Movies f23273e;

        /* renamed from: f */
        final /* synthetic */ View f23274f;

        /* renamed from: g */
        final /* synthetic */ int f23275g;

        /* renamed from: com.limit.cache.ui.fragment.LikeFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C5568a extends AbstractC7263m implements AbstractC7225a<C7145r> {

            /* renamed from: b */
            final /* synthetic */ LikeFragment f23276b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5568a(LikeFragment likeFragment) {
                super(0);
                this.f23276b = likeFragment;
            }

            @Override // p421f.p435x.p436b.AbstractC7225a
            /* renamed from: b */
            public /* bridge */ /* synthetic */ C7145r mo803b() {
                m6851d();
                return C7145r.f29143a;
            }

            /* renamed from: d */
            public final void m6851d() {
                C5377i.m7520R(this.f23276b.getContext());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5567b(Movies movies, View view, int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            LikeFragment.this = r1;
            this.f23273e = movies;
            this.f23274f = view;
            this.f23275g = i;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MovieBuyResult movieBuyResult) {
            Integer valueOf = movieBuyResult == null ? null : Integer.valueOf(movieBuyResult.getMovie_code());
            if (valueOf != null && valueOf.intValue() == 1) {
                C5383m.f22899a.m7429n(LikeFragment.this.getContext(), "陌币余额不足", new C5568a(LikeFragment.this));
            } else if (valueOf == null || valueOf.intValue() != 3) {
            } else {
                LikeFragment.this.m6869S(this.f23273e, this.f23274f, this.f23275g);
                this.f23273e.setIs_buy(1);
                C1483z.m20581e(LikeFragment.this.getContext(), "购买成功,开始下载");
                C7786c.m177c().m168l(new MovieBuyEvent(this.f23273e.getId()));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$c */
    /* loaded from: classes.dex */
    public static final class C5569c implements C3403p.AbstractC3405b {

        /* renamed from: a */
        final /* synthetic */ Context f23277a;

        /* renamed from: b */
        final /* synthetic */ LikeFragment f23278b;

        /* renamed from: c */
        final /* synthetic */ Movies f23279c;

        /* renamed from: d */
        final /* synthetic */ View f23280d;

        /* renamed from: e */
        final /* synthetic */ int f23281e;

        C5569c(Context context, LikeFragment likeFragment, Movies movies, View view, int i) {
            this.f23277a = context;
            this.f23278b = likeFragment;
            this.f23279c = movies;
            this.f23280d = view;
            this.f23281e = i;
        }

        /* renamed from: e */
        public static final void m6848e(CheckBox checkBox, LikeFragment likeFragment, Context context, Movies movies, View view, int i, DialogInterface dialogInterface, int i2) {
            C7261l.m1863e(checkBox, "$checkBox");
            C7261l.m1863e(likeFragment, "this$0");
            C7261l.m1863e(context, "$mActivity");
            C7261l.m1863e(view, "$view");
            C5379k.m7470I(checkBox.isChecked());
            likeFragment.m6858d0(context, movies, view, i);
        }

        /* renamed from: f */
        public static final void m6847f(DialogInterface dialogInterface, int i) {
            C7261l.m1863e(dialogInterface, "dialog");
            dialogInterface.dismiss();
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: a */
        public void mo5806a(List<String> list) {
            C7261l.m1863e(list, "permissionsGranted");
            if (NetworkUtils.isWifiConnected(this.f23277a) || C5379k.m7455o()) {
                this.f23278b.m6858d0(this.f23277a, this.f23279c, this.f23280d, this.f23281e);
                return;
            }
            final CheckBox checkBox = new CheckBox(this.f23277a);
            checkBox.setText(R.string.remember_choice);
            AlertDialog.Builder view = new AlertDialog.Builder(this.f23277a).setMessage(this.f23277a.getResources().getString(R.string.tips_not_wifi)).setView(checkBox);
            String string = this.f23277a.getResources().getString(R.string.download_confirm);
            final LikeFragment likeFragment = this.f23278b;
            final Context context = this.f23277a;
            final Movies movies = this.f23279c;
            final View view2 = this.f23280d;
            final int i = this.f23281e;
            view.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.limit.cache.ui.fragment.g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    LikeFragment.C5569c.m6848e(checkBox, likeFragment, context, movies, view2, i, dialogInterface, i2);
                }
            }).setNegativeButton(this.f23277a.getResources().getString(R.string.download_cancel), DialogInterface$OnClickListenerC5636f.f23483a).create().show();
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: b */
        public void mo5805b(List<String> list, List<String> list2) {
            C7261l.m1863e(list, "deniedForever");
            C7261l.m1863e(list2, NetworkUtil.NETWORK_CLASS_DENIED);
            C1483z.m20581e(this.f23277a, this.f23278b.getString(R.string.nocache_tips));
            this.f23280d.setEnabled(true);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$d */
    /* loaded from: classes.dex */
    public static final class C5570d extends RecyclerView.AbstractC0695t {

        /* renamed from: a */
        private int f23282a;

        /* renamed from: b */
        private int f23283b;

        /* renamed from: c */
        final /* synthetic */ LinearLayoutManager f23284c;

        /* renamed from: d */
        final /* synthetic */ LikeFragment f23285d;

        C5570d(LinearLayoutManager linearLayoutManager, LikeFragment likeFragment) {
            this.f23284c = linearLayoutManager;
            this.f23285d = likeFragment;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: b */
        public void mo6483b(RecyclerView recyclerView, int i, int i2) {
            C7261l.m1863e(recyclerView, "recyclerView");
            super.mo6483b(recyclerView, i, i2);
            this.f23282a = this.f23284c.m23837k2();
            this.f23283b = this.f23284c.m23834n2();
            if (C6223c.m5020r().getPlayPosition() >= 0) {
                int playPosition = C6223c.m5020r().getPlayPosition();
                if ((playPosition >= this.f23282a && playPosition <= this.f23283b) || C6223c.m5019s(this.f23285d.f13549b)) {
                    return;
                }
                C6223c.m5016v();
                LikeMovieAdapter likeMovieAdapter = this.f23285d.f23263i;
                C7261l.m1865c(likeMovieAdapter);
                likeMovieAdapter.notifyItemChanged(playPosition);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$e */
    /* loaded from: classes.dex */
    public static final class C5571e extends AbstractC5471c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5571e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            LikeFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c, p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            C7261l.m1863e(th, "e");
            super.mo216a(th);
            LikeFragment.this.m6857e0();
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            LikeFragment.this.m6856f0(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$f */
    /* loaded from: classes.dex */
    public static final class C5572f extends AbstractC5471c<PromoLink> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5572f(Activity activity) {
            super(activity, true);
            LikeFragment.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(PromoLink promoLink) {
            ApplicationC5344b.f22811h.m14593p(promoLink);
            C1482y.m20595c(ApplicationC5344b.f22811h.m14603f().getLink(), LikeFragment.this.f13549b);
            LikeFragment likeFragment = LikeFragment.this;
            C1483z.m20581e(likeFragment.f13549b, likeFragment.getString(R.string.copy_success));
            Context context = LikeFragment.this.getContext();
            C7261l.m1865c(context);
            C7261l.m1864d(context, "context!!");
            C5377i.m7515W(context, ApplicationC5344b.f22811h.m14603f().getLink());
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$g */
    /* loaded from: classes.dex */
    public static final class C5573g extends AbstractC5471c<CacheUrl> {

        /* renamed from: d */
        final /* synthetic */ View f23288d;

        /* renamed from: e */
        final /* synthetic */ Context f23289e;

        /* renamed from: f */
        final /* synthetic */ Movies f23290f;

        /* renamed from: g */
        final /* synthetic */ LikeFragment f23291g;

        /* renamed from: h */
        final /* synthetic */ int f23292h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5573g(View view, Context context, Movies movies, LikeFragment likeFragment, int i) {
            super((Activity) context, true);
            this.f23288d = view;
            this.f23289e = context;
            this.f23290f = movies;
            this.f23291g = likeFragment;
            this.f23292h = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            this.f23288d.setEnabled(true);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(CacheUrl cacheUrl) {
            this.f23288d.setEnabled(false);
            long m14381e = C3382g.m14381e(C1467m.m20649b());
            C1459g.f6860a.m20683a(C7261l.m1857k("availablesize:", Long.valueOf(m14381e)));
            if (m14381e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
                ToastUtils.m14501s("空间不足！！！", new Object[0]);
                this.f23288d.setEnabled(true);
                return;
            }
            C1483z.m20581e(this.f23289e, "已添加到下载队列");
            this.f23288d.setEnabled(true);
            this.f23290f.setIs_cache(1);
            LikeMovieAdapter likeMovieAdapter = this.f23291g.f23263i;
            C7261l.m1865c(likeMovieAdapter);
            likeMovieAdapter.notifyItemChanged(this.f23292h, "down");
            String str = null;
            long m7419c = C5386n.m7419c(this.f23290f.getTitle(), cacheUrl == null ? null : cacheUrl.getUrl(), this.f23289e);
            C5391o c5391o = C5391o.f22903a;
            String id = this.f23290f.getId();
            if (cacheUrl != null) {
                str = cacheUrl.getUrl();
            }
            String m1857k = C7261l.m1857k(str, "");
            String title = this.f23290f.getTitle();
            String cover = this.f23290f.getCover();
            String duration = this.f23290f.getDuration();
            C7261l.m1864d(duration, "movie.duration");
            c5391o.m7412b(id, m1857k, title, cover, duration, m7419c);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$h */
    /* loaded from: classes.dex */
    public static final class C5574h extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ Movies f23293d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f23294e;

        /* renamed from: f */
        final /* synthetic */ LikeFragment f23295f;

        /* renamed from: g */
        final /* synthetic */ int f23296g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5574h(Movies movies, LikeButton likeButton, LikeFragment likeFragment, int i, Activity activity) {
            super(activity, false);
            this.f23293d = movies;
            this.f23294e = likeButton;
            this.f23295f = likeFragment;
            this.f23296g = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            super.mo5405f(str);
            this.f23294e.setLiked(Boolean.FALSE);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            LikeFragment likeFragment;
            Activity activity;
            int i;
            if (this.f23293d.getIs_like() == 0) {
                this.f23293d.setIs_like(1);
                Movies movies = this.f23293d;
                movies.setUp_num(movies.getUp_num() + 1);
                this.f23294e.setLiked(Boolean.TRUE);
                LikeMovieAdapter likeMovieAdapter = this.f23295f.f23263i;
                C7261l.m1865c(likeMovieAdapter);
                likeMovieAdapter.notifyItemChanged(this.f23296g, "like");
                likeFragment = this.f23295f;
                activity = likeFragment.f13549b;
                i = R.string.like_success;
            } else {
                this.f23293d.setIs_like(0);
                this.f23294e.setLiked(Boolean.FALSE);
                likeFragment = this.f23295f;
                activity = likeFragment.f13549b;
                i = R.string.unlike_success;
            }
            C1483z.m20581e(activity, likeFragment.getString(i));
        }
    }

    /* renamed from: R */
    private final void m6870R(Movies movies, View view, int i) {
        AbstractC5470b m7101b = C5482i.m7101b();
        C7261l.m1865c(movies);
        m7101b.m7172V(movies.getId()).m2454k(C1477v.m20620g(this)).mo2376d(new C5567b(movies, view, i, getActivity()));
    }

    /* renamed from: S */
    public final void m6869S(Movies movies, View view, int i) {
        C5391o c5391o = C5391o.f22903a;
        C7261l.m1865c(movies);
        if (c5391o.m7411c(movies.getId())) {
            C5377i.m7498p(this.f13549b);
            return;
        }
        Activity activity = this.f13549b;
        C7261l.m1864d(activity, "mActivity");
        m6868T(activity, movies, view, i);
    }

    /* renamed from: T */
    private final void m6868T(Context context, Movies movies, View view, int i) {
        view.setEnabled(false);
        C3403p.m14262x("STORAGE").m14272n(new C5569c(context, this, movies, view, i)).m14260z();
    }

    /* renamed from: U */
    private final C7145r m6867U() {
        C5482i.m7101b().m7200G0(this.f23265k, 16).m2454k(C1477v.m20620g(this)).mo2376d(this.f23271q);
        return C7145r.f29143a;
    }

    /* renamed from: V */
    private final C7145r m6866V() {
        C5482i.m7101b().m7149j(this.f23265k, 16).m2454k(C1477v.m20620g(this)).mo2376d(this.f23271q);
        return C7145r.f29143a;
    }

    /* renamed from: W */
    private final C7145r m6865W() {
        int i = this.f23270p;
        if (i == 0) {
            m6862Z();
        } else if (1 == i) {
            m6866V();
        } else if (2 == i) {
            m6867U();
        }
        return C7145r.f29143a;
    }

    /* renamed from: X */
    private final void m6864X() {
        this.f23267m = requireArguments().getInt("subCategoryId");
        this.f23266l = requireArguments().getString("categoryId");
        this.f23268n = requireArguments().getInt("typeId");
        this.f23270p = requireArguments().getInt("typeVideo", 0);
    }

    /* renamed from: Z */
    private final void m6862Z() {
        C5482i.m7101b().m7138o0(this.f23266l, this.f23268n + "", this.f23267m + "", "", this.f23265k, 16).m2454k(C1477v.m20620g(this)).mo2376d(this.f23271q);
    }

    /* renamed from: a0 */
    public static final void m6861a0(DialogC3342g dialogC3342g, LikeFragment likeFragment, Movies movies, View view, int i) {
        C7261l.m1863e(dialogC3342g, "$dialog");
        C7261l.m1863e(likeFragment, "this$0");
        C7261l.m1863e(view, "$view");
        dialogC3342g.dismiss();
        likeFragment.m6870R(movies, view, i);
    }

    /* renamed from: b0 */
    private final void m6860b0() {
        C5482i.m7101b().m7182P0().m2454k(C1477v.m20620g(this)).mo2376d(new C5572f(this.f13549b));
    }

    /* renamed from: c0 */
    private final void m6859c0(Intent intent) {
        C7261l.m1865c(intent);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("listSheetFolder");
        LikeMovieAdapter likeMovieAdapter = this.f23263i;
        C7261l.m1865c(likeMovieAdapter);
        List<Movies> data = likeMovieAdapter.getData();
        C7261l.m1864d(data, "movieAdapter!!.data");
        int size = data.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                data.get(i).setIs_folder(0);
                int i3 = 0;
                while (true) {
                    C7261l.m1865c(stringArrayListExtra);
                    if (i3 >= stringArrayListExtra.size()) {
                        break;
                    }
                    Object[] array = new C7109f(",").m2188c(stringArrayListExtra.get(i3), 0).toArray(new String[0]);
                    Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                    String[] strArr = (String[]) array;
                    while (i3 < strArr.length) {
                        if (C7261l.m1867a(strArr[0], data.get(i).getId())) {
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
        LikeMovieAdapter likeMovieAdapter2 = this.f23263i;
        C7261l.m1865c(likeMovieAdapter2);
        likeMovieAdapter2.setNewData(data);
    }

    /* renamed from: d0 */
    public final void m6858d0(Context context, Movies movies, View view, int i) {
        AbstractC5470b m7101b = C5482i.m7101b();
        C7261l.m1865c(movies);
        m7101b.m7181Q(movies.getId()).m2454k(C1477v.m20621f((RxAppCompatActivity) context)).mo2376d(new C5573g(view, context, movies, this, i));
    }

    /* renamed from: e0 */
    public final void m6857e0() {
        SmartRefreshLayout smartRefreshLayout = this.f23262h;
        C7261l.m1865c(smartRefreshLayout);
        smartRefreshLayout.m5115w();
        SmartRefreshLayout smartRefreshLayout2 = this.f23262h;
        C7261l.m1865c(smartRefreshLayout2);
        smartRefreshLayout2.m5120r();
        SmartRefreshLayout smartRefreshLayout3 = this.f23262h;
        C7261l.m1865c(smartRefreshLayout3);
        smartRefreshLayout3.m5142I(false);
        if (this.f23265k == 1) {
            LikeMovieAdapter likeMovieAdapter = this.f23263i;
            C7261l.m1865c(likeMovieAdapter);
            if (!likeMovieAdapter.getData().isEmpty()) {
                return;
            }
            LoadService<?> loadService = this.f23269o;
            C7261l.m1865c(loadService);
            loadService.showCallback(C5354b.class);
        }
    }

    /* renamed from: f0 */
    public final void m6856f0(ListEntity<Movies> listEntity) {
        List<Movies> list;
        SmartRefreshLayout smartRefreshLayout = this.f23262h;
        C7261l.m1865c(smartRefreshLayout);
        smartRefreshLayout.m5115w();
        SmartRefreshLayout smartRefreshLayout2 = this.f23262h;
        C7261l.m1865c(smartRefreshLayout2);
        smartRefreshLayout2.m5120r();
        SmartRefreshLayout smartRefreshLayout3 = this.f23262h;
        C7261l.m1865c(smartRefreshLayout3);
        smartRefreshLayout3.m5142I(true);
        LoadService<?> loadService = this.f23269o;
        C7261l.m1865c(loadService);
        loadService.showSuccess();
        Integer num = null;
        if (this.f23265k == 1) {
            LikeMovieAdapter likeMovieAdapter = this.f23263i;
            C7261l.m1865c(likeMovieAdapter);
            likeMovieAdapter.setNewData(listEntity == null ? null : listEntity.getList());
        } else {
            LikeMovieAdapter likeMovieAdapter2 = this.f23263i;
            C7261l.m1865c(likeMovieAdapter2);
            List<Movies> list2 = listEntity == null ? null : listEntity.getList();
            C7261l.m1865c(list2);
            likeMovieAdapter2.addData((Collection) list2);
        }
        if (listEntity != null && (list = listEntity.getList()) != null) {
            num = Integer.valueOf(list.size());
        }
        C7261l.m1865c(num);
        if (num.intValue() < 16) {
            SmartRefreshLayout smartRefreshLayout4 = this.f23262h;
            C7261l.m1865c(smartRefreshLayout4);
            smartRefreshLayout4.m5116v();
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f23263i;
        C7261l.m1865c(likeMovieAdapter3);
        if (likeMovieAdapter3.getData().isEmpty()) {
            LoadService<?> loadService2 = this.f23269o;
            C7261l.m1865c(loadService2);
            loadService2.showCallback(C5353a.class);
        }
    }

    /* renamed from: g0 */
    private final void m6855g0(LikeButton likeButton, Movies movies, int i) {
        AbstractC5470b m7101b = C5482i.m7101b();
        C7261l.m1865c(movies);
        m7101b.m7146k0(movies.getId(), 1).m2454k(C1477v.m20620g(this)).mo2376d(new C5574h(movies, likeButton, this, i, this.f13549b));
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
        m6865W();
    }

    @Override // com.limit.cache.p336d.AbstractC5403w
    /* renamed from: D */
    public void mo5535D(LikeButton likeButton, int i) {
        C7261l.m1863e(likeButton, "likeButton");
        LikeMovieAdapter likeMovieAdapter = this.f23263i;
        C7261l.m1865c(likeMovieAdapter);
        m6855g0(likeButton, likeMovieAdapter.getItem(i), i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: K */
    public void mo5551K() {
        m6864X();
        View view = this.f23261g;
        C7261l.m1865c(view);
        this.f23264j = (RecyclerView) view.findViewById(R.id.recyclerView);
        View view2 = this.f23261g;
        C7261l.m1865c(view2);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        this.f23262h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5142I(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13549b);
        RecyclerView recyclerView = this.f23264j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        LikeMovieAdapter likeMovieAdapter = new LikeMovieAdapter();
        this.f23263i = likeMovieAdapter;
        C7261l.m1865c(likeMovieAdapter);
        likeMovieAdapter.bindToRecyclerView(this.f23264j);
        LikeMovieAdapter likeMovieAdapter2 = this.f23263i;
        C7261l.m1865c(likeMovieAdapter2);
        likeMovieAdapter2.setOnItemChildClickListener(this);
        SmartRefreshLayout smartRefreshLayout2 = this.f23262h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5136O(this);
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f23263i;
        C7261l.m1865c(likeMovieAdapter3);
        likeMovieAdapter3.m7805K(this);
        RecyclerView recyclerView2 = this.f23264j;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.m23721l(new C5570d(linearLayoutManager, this));
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: L */
    public void mo5550L() {
        super.mo5550L();
        m6865W();
    }

    @AbstractC7802m
    public final void OnMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        C7261l.m1863e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        LikeMovieAdapter likeMovieAdapter = this.f23263i;
        C7261l.m1865c(likeMovieAdapter);
        int size = likeMovieAdapter.getData().size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                LikeMovieAdapter likeMovieAdapter2 = this.f23263i;
                C7261l.m1865c(likeMovieAdapter2);
                Movies movies = likeMovieAdapter2.getData().get(i);
                if (C7261l.m1867a(movies.getId(), id)) {
                    movies.setIs_buy(1);
                    LikeMovieAdapter likeMovieAdapter3 = this.f23263i;
                    C7261l.m1865c(likeMovieAdapter3);
                    likeMovieAdapter3.notifyItemChanged(i);
                }
                if (i2 > size) {
                    return;
                }
                i = i2;
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
    /* renamed from: g */
    public void mo5089g(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23265k = 1;
        C6223c.m5016v();
        LikeMovieAdapter likeMovieAdapter = this.f23263i;
        C7261l.m1865c(likeMovieAdapter);
        likeMovieAdapter.removeAllFooterView();
        m6865W();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            m6859c0(intent);
        }
    }

    @AbstractC7802m
    public final void onCollectEvent(C5382l c5382l) {
        C7261l.m1863e(c5382l, "collectEvent");
        LikeMovieAdapter likeMovieAdapter = this.f23263i;
        C7261l.m1865c(likeMovieAdapter);
        for (Movies movies : likeMovieAdapter.getData()) {
            String id = movies.getId();
            if (C7261l.m1867a(id, c5382l.m7443a() + "")) {
                movies.setIs_folder(1);
                LikeMovieAdapter likeMovieAdapter2 = this.f23263i;
                C7261l.m1865c(likeMovieAdapter2);
                likeMovieAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        this.f23261g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f23269o = LoadSir.getDefault().register(this.f23261g, this);
        if (!C7786c.m177c().m170j(this)) {
            C7786c.m177c().m164p(this);
        }
        LoadService<?> loadService = this.f23269o;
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
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, final View view, final int i) {
        C7261l.m1863e(view, "view");
        LikeMovieAdapter likeMovieAdapter = this.f23263i;
        C7261l.m1865c(likeMovieAdapter);
        final Movies item = likeMovieAdapter.getItem(i);
        if (!C3341f.m14558a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.cl_content /* 2131361986 */:
                MoviesDetailActivity.C5789a c5789a = MoviesDetailActivity.f23811A;
                FragmentActivity activity = getActivity();
                LikeMovieAdapter likeMovieAdapter2 = this.f23263i;
                C7261l.m1865c(likeMovieAdapter2);
                Movies item2 = likeMovieAdapter2.getItem(i);
                C7261l.m1865c(item2);
                c5789a.m6184a(activity, item2.getId());
                return;
            case R.id.iv_cache /* 2131362261 */:
            case R.id.tv_down /* 2131362882 */:
                Integer num = null;
                if (!C5533j.f23194a.m6992a(item == null ? null : item.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    if (item != null) {
                        num = Integer.valueOf(item.getType());
                    }
                    if (num != null && num.intValue() == 2) {
                        if (item.getIs_buy() != 1 && !ApplicationC5344b.f22811h.m14599j()) {
                            final DialogC3342g dialogC3342g = new DialogC3342g(requireContext(), Html.fromHtml("确认支付<font color='#FF940E'>" + ((Object) item.getPrice()) + "</font>元?"));
                            dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.ui.fragment.h
                                @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                                /* renamed from: a */
                                public final void mo5347a() {
                                    LikeFragment.m6861a0(dialogC3342g, this, item, view, i);
                                }
                            });
                            dialogC3342g.show();
                            return;
                        }
                    } else if (((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) && !ApplicationC5344b.f22811h.m14600i()) {
                        C5383m.m7426q(getContext());
                        return;
                    }
                    m6869S(item, view, i);
                    return;
                }
                break;
            case R.id.iv_favor /* 2131362275 */:
            case R.id.ll_collect /* 2131362358 */:
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    C7261l.m1865c(item);
                    if (item.getIs_folder() != 1) {
                        new CreateSheetDialog(this.f13549b, item.getId(), true).show(getChildFragmentManager(), "sheetDialog");
                        return;
                    } else {
                        startActivityForResult(new Intent(this.f13549b, MySheetFolderActivity.class), 2);
                        return;
                    }
                }
                break;
            case R.id.iv_shares /* 2131362317 */:
            case R.id.ll_share /* 2131362380 */:
                m6860b0();
                return;
            default:
                return;
        }
        C5377i.m7491w(this.f13549b);
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6223c.m5018t();
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7261l.m1863e(updateUserLocalDataEvent, "e");
        this.f23265k = 1;
        m6865W();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7261l.m1863e(view, C6475am.f26137aE);
        m6865W();
    }

    @AbstractC7802m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        C7261l.m1863e(videoCacheEvent, "event");
        if (videoCacheEvent.getType() == -1) {
            this.f23265k = 1;
            m6865W();
        }
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        this.f23265k++;
        m6865W();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: r */
    public void mo6491r() {
        super.mo6491r();
        C6223c.m5018t();
    }
}
