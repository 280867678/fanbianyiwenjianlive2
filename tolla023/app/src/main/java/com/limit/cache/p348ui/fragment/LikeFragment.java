package com.limit.cache.p348ui.fragment;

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
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p346h.C5676o;
import com.limit.cache.p348ui.fragment.LikeFragment;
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
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.LikeFragment */
/* loaded from: classes.dex */
public final class LikeFragment extends LazyFragment implements AbstractC6546h, BaseQuickAdapter.OnItemChildClickListener, AbstractC5464b0, Callback.OnReloadListener {

    /* renamed from: f */
    public static final C5726a f23647f = new C5726a(null);

    /* renamed from: g */
    private View f23648g;

    /* renamed from: h */
    private SmartRefreshLayout f23649h;

    /* renamed from: i */
    private LikeMovieAdapter f23650i;

    /* renamed from: j */
    private RecyclerView f23651j;

    /* renamed from: n */
    private int f23655n;

    /* renamed from: o */
    private LoadService<?> f23656o;

    /* renamed from: p */
    private int f23657p;

    /* renamed from: k */
    private int f23652k = 1;

    /* renamed from: l */
    private String f23653l = "";

    /* renamed from: m */
    private int f23654m = 2;

    /* renamed from: q */
    private final AbstractC5583c<ListEntity<Movies>> f23658q = new C5731e(getActivity());

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$a */
    /* loaded from: classes.dex */
    public static final class C5726a {
        private C5726a() {
        }

        public /* synthetic */ C5726a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final LikeFragment m7460a(int i) {
            LikeFragment likeFragment = new LikeFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("typeVideo", i);
            likeFragment.setArguments(bundle);
            return likeFragment;
        }

        /* renamed from: b */
        public final LikeFragment m7459b(int i, String str, int i2) {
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
    public static final class C5727b extends AbstractC5583c<MovieBuyResult> {

        /* renamed from: e */
        final /* synthetic */ Movies f23660e;

        /* renamed from: f */
        final /* synthetic */ View f23661f;

        /* renamed from: g */
        final /* synthetic */ int f23662g;

        /* renamed from: com.limit.cache.ui.fragment.LikeFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C5728a extends AbstractC7605m implements AbstractC7567a<C7487r> {

            /* renamed from: b */
            final /* synthetic */ LikeFragment f23663b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C5728a(LikeFragment likeFragment) {
                super(0);
                this.f23663b = likeFragment;
            }

            @Override // p426f.p440x.p441b.AbstractC7567a
            /* renamed from: b */
            public /* bridge */ /* synthetic */ C7487r mo851b() {
                m7457d();
                return C7487r.f29901a;
            }

            /* renamed from: d */
            public final void m7457d() {
                C5477j.m8318Y(this.f23663b.getContext());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5727b(Movies movies, View view, int i, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            LikeFragment.this = r1;
            this.f23660e = movies;
            this.f23661f = view;
            this.f23662g = i;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MovieBuyResult movieBuyResult) {
            Integer valueOf = movieBuyResult == null ? null : Integer.valueOf(movieBuyResult.getMovie_code());
            if (valueOf != null && valueOf.intValue() == 1) {
                C5484n.f23179a.m8221n(LikeFragment.this.getContext(), "萝莉币余额不足", new C5728a(LikeFragment.this));
            } else if (valueOf == null || valueOf.intValue() != 3) {
            } else {
                LikeFragment.this.m7475X(this.f23660e, this.f23661f, this.f23662g);
                this.f23660e.setIs_buy(1);
                C1467b0.m21713e(LikeFragment.this.getContext(), "购买成功,开始下载");
                C8162c.m177c().m168l(new MovieBuyEvent(this.f23660e.getId()));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$c */
    /* loaded from: classes.dex */
    public static final class C5729c implements C3476p.AbstractC3478b {

        /* renamed from: a */
        final /* synthetic */ Context f23664a;

        /* renamed from: b */
        final /* synthetic */ LikeFragment f23665b;

        /* renamed from: c */
        final /* synthetic */ Movies f23666c;

        /* renamed from: d */
        final /* synthetic */ View f23667d;

        /* renamed from: e */
        final /* synthetic */ int f23668e;

        C5729c(Context context, LikeFragment likeFragment, Movies movies, View view, int i) {
            this.f23664a = context;
            this.f23665b = likeFragment;
            this.f23666c = movies;
            this.f23667d = view;
            this.f23668e = i;
        }

        /* renamed from: e */
        public static final void m7454e(CheckBox checkBox, LikeFragment likeFragment, Context context, Movies movies, View view, int i, DialogInterface dialogInterface, int i2) {
            C7603l.m1980e(checkBox, "$checkBox");
            C7603l.m1980e(likeFragment, "this$0");
            C7603l.m1980e(context, "$mActivity");
            C7603l.m1980e(view, "$view");
            C5479l.m8262P(checkBox.isChecked());
            likeFragment.m7464i0(context, movies, view, i);
        }

        /* renamed from: f */
        public static final void m7453f(DialogInterface dialogInterface, int i) {
            C7603l.m1980e(dialogInterface, "dialog");
            dialogInterface.dismiss();
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            C7603l.m1980e(list, "permissionsGranted");
            if (NetworkUtils.isWifiConnected(this.f23664a) || C5479l.m8243s()) {
                this.f23665b.m7464i0(this.f23664a, this.f23666c, this.f23667d, this.f23668e);
                return;
            }
            final CheckBox checkBox = new CheckBox(this.f23664a);
            checkBox.setText(R.string.remember_choice);
            AlertDialog.Builder view = new AlertDialog.Builder(this.f23664a).setMessage(this.f23664a.getResources().getString(R.string.tips_not_wifi)).setView(checkBox);
            String string = this.f23664a.getResources().getString(R.string.download_confirm);
            final LikeFragment likeFragment = this.f23665b;
            final Context context = this.f23664a;
            final Movies movies = this.f23666c;
            final View view2 = this.f23667d;
            final int i = this.f23668e;
            view.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.limit.cache.ui.fragment.l
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    LikeFragment.C5729c.m7454e(checkBox, likeFragment, context, movies, view2, i, dialogInterface, i2);
                }
            }).setNegativeButton(this.f23664a.getResources().getString(R.string.download_cancel), DialogInterface$OnClickListenerC5889k.f24090a).create().show();
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C7603l.m1980e(list, "deniedForever");
            C7603l.m1980e(list2, NetworkUtil.NETWORK_CLASS_DENIED);
            C1467b0.m21713e(this.f23664a, this.f23665b.getString(R.string.nocache_tips));
            this.f23667d.setEnabled(true);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$d */
    /* loaded from: classes.dex */
    public static final class C5730d extends RecyclerView.AbstractC0695t {

        /* renamed from: a */
        private int f23669a;

        /* renamed from: b */
        private int f23670b;

        /* renamed from: c */
        final /* synthetic */ LinearLayoutManager f23671c;

        /* renamed from: d */
        final /* synthetic */ LikeFragment f23672d;

        C5730d(LinearLayoutManager linearLayoutManager, LikeFragment likeFragment) {
            this.f23671c = linearLayoutManager;
            this.f23672d = likeFragment;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0695t
        /* renamed from: b */
        public void mo6970b(RecyclerView recyclerView, int i, int i2) {
            C7603l.m1980e(recyclerView, "recyclerView");
            super.mo6970b(recyclerView, i, i2);
            this.f23669a = this.f23671c.m24872k2();
            this.f23670b = this.f23671c.m24869n2();
            if (C6565c.m5147r().getPlayPosition() >= 0) {
                int playPosition = C6565c.m5147r().getPlayPosition();
                if ((playPosition >= this.f23669a && playPosition <= this.f23670b) || C6565c.m5146s(this.f23672d.f13691b)) {
                    return;
                }
                C6565c.m5143v();
                LikeMovieAdapter likeMovieAdapter = this.f23672d.f23650i;
                C7603l.m1982c(likeMovieAdapter);
                likeMovieAdapter.notifyItemChanged(playPosition);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$e */
    /* loaded from: classes.dex */
    public static final class C5731e extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5731e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            LikeFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c, p397d.p398a.AbstractC7256j
        /* renamed from: a */
        public void mo248a(Throwable th) {
            C7603l.m1980e(th, "e");
            super.mo248a(th);
            LikeFragment.this.m7463j0();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            LikeFragment.this.m7462k0(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$f */
    /* loaded from: classes.dex */
    public static final class C5732f extends AbstractC5583c<PromoLink> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5732f(Activity activity) {
            super(activity, true);
            LikeFragment.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PromoLink promoLink) {
            ApplicationC5437b.f23061h.m15530p(promoLink);
            C1465a0.m21728c(ApplicationC5437b.f23061h.m15540f().getLink(), LikeFragment.this.f13691b);
            LikeFragment likeFragment = LikeFragment.this;
            C1467b0.m21713e(likeFragment.f13691b, likeFragment.getString(R.string.copy_success));
            Context context = LikeFragment.this.getContext();
            C7603l.m1982c(context);
            C7603l.m1981d(context, "context!!");
            C5477j.m8311c0(context, ApplicationC5437b.f23061h.m15540f().getLink());
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$g */
    /* loaded from: classes.dex */
    public static final class C5733g extends AbstractC5583c<CacheUrl> {

        /* renamed from: d */
        final /* synthetic */ View f23675d;

        /* renamed from: e */
        final /* synthetic */ Context f23676e;

        /* renamed from: f */
        final /* synthetic */ Movies f23677f;

        /* renamed from: g */
        final /* synthetic */ LikeFragment f23678g;

        /* renamed from: h */
        final /* synthetic */ int f23679h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5733g(View view, Context context, Movies movies, LikeFragment likeFragment, int i) {
            super((Activity) context, true);
            this.f23675d = view;
            this.f23676e = context;
            this.f23677f = movies;
            this.f23678g = likeFragment;
            this.f23679h = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            this.f23675d.setEnabled(true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(CacheUrl cacheUrl) {
            this.f23675d.setEnabled(false);
            C1467b0.m21713e(this.f23676e, "已添加到下载队列");
            this.f23675d.setEnabled(true);
            this.f23677f.setIs_cache(1);
            LikeMovieAdapter likeMovieAdapter = this.f23678g.f23650i;
            C7603l.m1982c(likeMovieAdapter);
            likeMovieAdapter.notifyItemChanged(this.f23679h, "down");
            String str = null;
            long m8211c = C5487o.m8211c(this.f23677f.getTitle(), cacheUrl == null ? null : cacheUrl.getUrl(), this.f23676e);
            C5492p c5492p = C5492p.f23183a;
            String id = this.f23677f.getId();
            if (cacheUrl != null) {
                str = cacheUrl.getUrl();
            }
            String m1974k = C7603l.m1974k(str, "");
            String title = this.f23677f.getTitle();
            String cover = this.f23677f.getCover();
            String duration = this.f23677f.getDuration();
            C7603l.m1981d(duration, "movie.duration");
            c5492p.m8204b(id, m1974k, title, cover, duration, m8211c);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.LikeFragment$h */
    /* loaded from: classes.dex */
    public static final class C5734h extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ Movies f23680d;

        /* renamed from: e */
        final /* synthetic */ LikeButton f23681e;

        /* renamed from: f */
        final /* synthetic */ LikeFragment f23682f;

        /* renamed from: g */
        final /* synthetic */ int f23683g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5734h(Movies movies, LikeButton likeButton, LikeFragment likeFragment, int i, Activity activity) {
            super(activity, false);
            this.f23680d = movies;
            this.f23681e = likeButton;
            this.f23682f = likeFragment;
            this.f23683g = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            this.f23681e.setLiked(Boolean.FALSE);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            LikeFragment likeFragment;
            Activity activity;
            int i;
            if (this.f23680d.getIs_like() == 0) {
                this.f23680d.setIs_like(1);
                Movies movies = this.f23680d;
                movies.setUp_num(movies.getUp_num() + 1);
                this.f23681e.setLiked(Boolean.TRUE);
                LikeMovieAdapter likeMovieAdapter = this.f23682f.f23650i;
                C7603l.m1982c(likeMovieAdapter);
                likeMovieAdapter.notifyItemChanged(this.f23683g, "like");
                likeFragment = this.f23682f;
                activity = likeFragment.f13691b;
                i = R.string.like_success;
            } else {
                this.f23680d.setIs_like(0);
                this.f23681e.setLiked(Boolean.FALSE);
                likeFragment = this.f23682f;
                activity = likeFragment.f13691b;
                i = R.string.unlike_success;
            }
            C1467b0.m21713e(activity, likeFragment.getString(i));
        }
    }

    /* renamed from: W */
    private final void m7476W(Movies movies, View view, int i) {
        AbstractC5582b m7839b = C5594i.m7839b();
        C7603l.m1982c(movies);
        m7839b.m7894j0(movies.getId()).m2583k(C1493w.m21633g(this)).mo2505d(new C5727b(movies, view, i, getActivity()));
    }

    /* renamed from: X */
    public final void m7475X(Movies movies, View view, int i) {
        C5492p c5492p = C5492p.f23183a;
        C7603l.m1982c(movies);
        if (c5492p.m8203c(movies.getId())) {
            C5477j.m8293t(this.f13691b);
            return;
        }
        Activity activity = this.f13691b;
        C7603l.m1981d(activity, "mActivity");
        m7474Y(activity, movies, view, i);
    }

    /* renamed from: Y */
    private final void m7474Y(Context context, Movies movies, View view, int i) {
        view.setEnabled(false);
        C3476p.m15173x("STORAGE").m15183n(new C5729c(context, this, movies, view, i)).m15171z();
    }

    /* renamed from: Z */
    private final C7487r m7473Z() {
        C5594i.m7839b().m7914c1(this.f23652k, 16).m2583k(C1493w.m21633g(this)).mo2505d(this.f23658q);
        return C7487r.f29901a;
    }

    /* renamed from: a0 */
    private final C7487r m7472a0() {
        C5594i.m7839b().m7895j(this.f23652k, 16).m2583k(C1493w.m21633g(this)).mo2505d(this.f23658q);
        return C7487r.f29901a;
    }

    /* renamed from: b0 */
    private final C7487r m7471b0() {
        int i = this.f23657p;
        if (i == 0) {
            m7468e0();
        } else if (1 == i) {
            m7472a0();
        } else if (2 == i) {
            m7473Z();
        }
        return C7487r.f29901a;
    }

    /* renamed from: c0 */
    private final void m7470c0() {
        this.f23654m = requireArguments().getInt("subCategoryId");
        this.f23653l = requireArguments().getString("categoryId");
        this.f23655n = requireArguments().getInt("typeId");
        this.f23657p = requireArguments().getInt("typeVideo", 0);
    }

    /* renamed from: e0 */
    private final void m7468e0() {
        C5594i.m7839b().m7963F0(this.f23653l, this.f23655n + "", this.f23654m + "", "", this.f23652k, 16).m2583k(C1493w.m21633g(this)).mo2505d(this.f23658q);
    }

    /* renamed from: f0 */
    public static final void m7467f0(DialogC3413j dialogC3413j, LikeFragment likeFragment, Movies movies, View view, int i) {
        C7603l.m1980e(dialogC3413j, "$dialog");
        C7603l.m1980e(likeFragment, "this$0");
        C7603l.m1980e(view, "$view");
        dialogC3413j.dismiss();
        likeFragment.m7476W(movies, view, i);
    }

    /* renamed from: g0 */
    private final void m7466g0() {
        C5594i.m7839b().m7884m1().m2583k(C1493w.m21633g(this)).mo2505d(new C5732f(this.f13691b));
    }

    /* renamed from: h0 */
    private final void m7465h0(Intent intent) {
        C7603l.m1982c(intent);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("listSheetFolder");
        LikeMovieAdapter likeMovieAdapter = this.f23650i;
        C7603l.m1982c(likeMovieAdapter);
        List<Movies> data = likeMovieAdapter.getData();
        C7603l.m1981d(data, "movieAdapter!!.data");
        int size = data.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                data.get(i).setIs_folder(0);
                int i3 = 0;
                while (true) {
                    C7603l.m1982c(stringArrayListExtra);
                    if (i3 >= stringArrayListExtra.size()) {
                        break;
                    }
                    Object[] array = new C7451f(",").m2317c(stringArrayListExtra.get(i3), 0).toArray(new String[0]);
                    Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                    String[] strArr = (String[]) array;
                    while (i3 < strArr.length) {
                        if (C7603l.m1984a(strArr[0], data.get(i).getId())) {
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
        LikeMovieAdapter likeMovieAdapter2 = this.f23650i;
        C7603l.m1982c(likeMovieAdapter2);
        likeMovieAdapter2.setNewData(data);
    }

    /* renamed from: i0 */
    public final void m7464i0(Context context, Movies movies, View view, int i) {
        AbstractC5582b m7839b = C5594i.m7839b();
        C7603l.m1982c(movies);
        m7839b.m7918b0(movies.getId()).m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5733g(view, context, movies, this, i));
    }

    /* renamed from: j0 */
    public final void m7463j0() {
        SmartRefreshLayout smartRefreshLayout = this.f23649h;
        C7603l.m1982c(smartRefreshLayout);
        smartRefreshLayout.m5242w();
        SmartRefreshLayout smartRefreshLayout2 = this.f23649h;
        C7603l.m1982c(smartRefreshLayout2);
        smartRefreshLayout2.m5247r();
        SmartRefreshLayout smartRefreshLayout3 = this.f23649h;
        C7603l.m1982c(smartRefreshLayout3);
        smartRefreshLayout3.m5269I(false);
        if (this.f23652k == 1) {
            LikeMovieAdapter likeMovieAdapter = this.f23650i;
            C7603l.m1982c(likeMovieAdapter);
            if (!likeMovieAdapter.getData().isEmpty()) {
                return;
            }
            LoadService<?> loadService = this.f23656o;
            C7603l.m1982c(loadService);
            loadService.showCallback(C5447b.class);
        }
    }

    /* renamed from: k0 */
    public final void m7462k0(ListEntity<Movies> listEntity) {
        List<Movies> list;
        SmartRefreshLayout smartRefreshLayout = this.f23649h;
        C7603l.m1982c(smartRefreshLayout);
        smartRefreshLayout.m5242w();
        SmartRefreshLayout smartRefreshLayout2 = this.f23649h;
        C7603l.m1982c(smartRefreshLayout2);
        smartRefreshLayout2.m5247r();
        SmartRefreshLayout smartRefreshLayout3 = this.f23649h;
        C7603l.m1982c(smartRefreshLayout3);
        smartRefreshLayout3.m5269I(true);
        LoadService<?> loadService = this.f23656o;
        C7603l.m1982c(loadService);
        loadService.showSuccess();
        Integer num = null;
        if (this.f23652k == 1) {
            LikeMovieAdapter likeMovieAdapter = this.f23650i;
            C7603l.m1982c(likeMovieAdapter);
            likeMovieAdapter.setNewData(listEntity == null ? null : listEntity.getList());
        } else {
            LikeMovieAdapter likeMovieAdapter2 = this.f23650i;
            C7603l.m1982c(likeMovieAdapter2);
            List<Movies> list2 = listEntity == null ? null : listEntity.getList();
            C7603l.m1982c(list2);
            likeMovieAdapter2.addData((Collection) list2);
        }
        if (listEntity != null && (list = listEntity.getList()) != null) {
            num = Integer.valueOf(list.size());
        }
        C7603l.m1982c(num);
        if (num.intValue() < 16) {
            SmartRefreshLayout smartRefreshLayout4 = this.f23649h;
            C7603l.m1982c(smartRefreshLayout4);
            smartRefreshLayout4.m5243v();
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f23650i;
        C7603l.m1982c(likeMovieAdapter3);
        if (likeMovieAdapter3.getData().isEmpty()) {
            LoadService<?> loadService2 = this.f23656o;
            C7603l.m1982c(loadService2);
            loadService2.showCallback(C5446a.class);
        }
    }

    /* renamed from: l0 */
    private final void m7461l0(LikeButton likeButton, Movies movies, int i) {
        AbstractC5582b m7839b = C5594i.m7839b();
        C7603l.m1982c(movies);
        m7839b.m7973A0(movies.getId(), 1).m2583k(C1493w.m21633g(this)).mo2505d(new C5734h(movies, likeButton, this, i, this.f13691b));
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void CoverPlayerDurationEvent() {
        m7471b0();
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
        LikeMovieAdapter likeMovieAdapter = this.f23650i;
        C7603l.m1982c(likeMovieAdapter);
        m7461l0(likeButton, likeMovieAdapter.getItem(i), i);
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        m7470c0();
        View view = this.f23648g;
        C7603l.m1982c(view);
        this.f23651j = (RecyclerView) view.findViewById(R.id.recyclerView);
        View view2 = this.f23648g;
        C7603l.m1982c(view2);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view2.findViewById(R.id.mRefresh);
        this.f23649h = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5269I(true);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13691b);
        RecyclerView recyclerView = this.f23651j;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        LikeMovieAdapter likeMovieAdapter = new LikeMovieAdapter();
        this.f23650i = likeMovieAdapter;
        C7603l.m1982c(likeMovieAdapter);
        likeMovieAdapter.bindToRecyclerView(this.f23651j);
        LikeMovieAdapter likeMovieAdapter2 = this.f23650i;
        C7603l.m1982c(likeMovieAdapter2);
        likeMovieAdapter2.setOnItemChildClickListener(this);
        SmartRefreshLayout smartRefreshLayout2 = this.f23649h;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5263O(this);
        }
        LikeMovieAdapter likeMovieAdapter3 = this.f23650i;
        C7603l.m1982c(likeMovieAdapter3);
        likeMovieAdapter3.m8695K(this);
        RecyclerView recyclerView2 = this.f23651j;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.m24755l(new C5730d(linearLayoutManager, this));
    }

    @AbstractC8178m
    public final void OnMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        C7603l.m1980e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        LikeMovieAdapter likeMovieAdapter = this.f23650i;
        C7603l.m1982c(likeMovieAdapter);
        int size = likeMovieAdapter.getData().size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                LikeMovieAdapter likeMovieAdapter2 = this.f23650i;
                C7603l.m1982c(likeMovieAdapter2);
                Movies movies = likeMovieAdapter2.getData().get(i);
                if (C7603l.m1984a(movies.getId(), id)) {
                    movies.setIs_buy(1);
                    LikeMovieAdapter likeMovieAdapter3 = this.f23650i;
                    C7603l.m1982c(likeMovieAdapter3);
                    likeMovieAdapter3.notifyItemChanged(i);
                }
                if (i2 > size) {
                    return;
                }
                i = i2;
            }
        }
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m7471b0();
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23652k++;
        m7471b0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            m7465h0(intent);
        }
    }

    @AbstractC8178m
    public final void onCollectEvent(C5483m c5483m) {
        C7603l.m1980e(c5483m, "collectEvent");
        LikeMovieAdapter likeMovieAdapter = this.f23650i;
        C7603l.m1982c(likeMovieAdapter);
        for (Movies movies : likeMovieAdapter.getData()) {
            String id = movies.getId();
            if (C7603l.m1984a(id, c5483m.m8235a() + "")) {
                movies.setIs_folder(1);
                LikeMovieAdapter likeMovieAdapter2 = this.f23650i;
                C7603l.m1982c(likeMovieAdapter2);
                likeMovieAdapter2.notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f23648g = layoutInflater.inflate(R.layout.layout_refresh_list, viewGroup, false);
        this.f23656o = LoadSir.getDefault().register(this.f23648g, this);
        if (!C8162c.m177c().m170j(this)) {
            C8162c.m177c().m164p(this);
        }
        LoadService<?> loadService = this.f23656o;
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
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    @SuppressLint({"NonConstantResourceId"})
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, final View view, final int i) {
        C7603l.m1980e(view, "view");
        LikeMovieAdapter likeMovieAdapter = this.f23650i;
        C7603l.m1982c(likeMovieAdapter);
        final Movies item = likeMovieAdapter.getItem(i);
        if (!C3412i.m15482a()) {
            return;
        }
        switch (view.getId()) {
            case R.id.cl_content /* 2131362012 */:
                MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
                FragmentActivity activity = getActivity();
                LikeMovieAdapter likeMovieAdapter2 = this.f23650i;
                C7603l.m1982c(likeMovieAdapter2);
                Movies item2 = likeMovieAdapter2.getItem(i);
                C7603l.m1982c(item2);
                c6067a.m6491a(activity, item2.getId());
                return;
            case R.id.iv_cache /* 2131362349 */:
            case R.id.tv_down /* 2131363091 */:
                Integer num = null;
                if (!C5676o.f23539a.m7647a(item == null ? null : item.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    if (item != null) {
                        num = Integer.valueOf(item.getType());
                    }
                    if (num != null && num.intValue() == 2) {
                        if (item.getIs_buy() != 1 && !ApplicationC5437b.f23061h.m15536j()) {
                            final DialogC3413j dialogC3413j = new DialogC3413j(requireContext(), Html.fromHtml("确认支付<font color='#FF940E'>" + ((Object) item.getPrice()) + "</font>元?"));
                            dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.fragment.m
                                @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                                /* renamed from: a */
                                public final void mo5478a() {
                                    LikeFragment.m7467f0(dialogC3413j, this, item, view, i);
                                }
                            });
                            dialogC3413j.show();
                            return;
                        }
                    } else if (((num != null && num.intValue() == 3) || (num != null && num.intValue() == 1)) && !ApplicationC5437b.f23061h.m15537i()) {
                        C5484n.m8218q(getContext());
                        return;
                    }
                    m7475X(item, view, i);
                    return;
                }
                break;
            case R.id.iv_favor /* 2131362365 */:
            case R.id.ll_collect /* 2131362470 */:
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    C7603l.m1982c(item);
                    if (item.getIs_folder() != 1) {
                        new CreateSheetDialog(this.f13691b, item.getId(), true).show(getChildFragmentManager(), "sheetDialog");
                        return;
                    } else {
                        startActivityForResult(new Intent(this.f13691b, MySheetFolderActivity.class), 2);
                        return;
                    }
                }
                break;
            case R.id.iv_shares /* 2131362421 */:
            case R.id.ll_share /* 2131362497 */:
                m7466g0();
                return;
            default:
                return;
        }
        C5477j.m8341B(this.f13691b);
    }

    @Override // com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6565c.m5145t();
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onRefreshUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        C7603l.m1980e(updateUserLocalDataEvent, "e");
        this.f23652k = 1;
        m7471b0();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        m7471b0();
    }

    @AbstractC8178m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        C7603l.m1980e(videoCacheEvent, "event");
        if (videoCacheEvent.getType() == -1) {
            this.f23652k = 1;
            m7471b0();
        }
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        this.f23652k = 1;
        C6565c.m5143v();
        LikeMovieAdapter likeMovieAdapter = this.f23650i;
        C7603l.m1982c(likeMovieAdapter);
        likeMovieAdapter.removeAllFooterView();
        m7471b0();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: q */
    public void mo6978q() {
        super.mo6978q();
        C6565c.m5145t();
    }
}
