package com.limit.cache.p348ui.fragment;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.bean.Advertisment;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.PromoLink;
import com.basics.frame.widget.C3412i;
import com.basics.frame.widget.DialogC3413j;
import com.bumptech.glide.load.p285q.p286d.C3853j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.AbstractC5363d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.BtAdapter;
import com.limit.cache.adapter.MovieAdapter;
import com.limit.cache.adapter.PreviewMovieAdapter;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.MoviesBt;
import com.limit.cache.bean.MoviesDetail;
import com.limit.cache.bean.MoviesPreview;
import com.limit.cache.bean.VideoCacheEvent;
import com.limit.cache.bean.VideoLikeEvent;
import com.limit.cache.dialog.CreateSheetDialog;
import com.limit.cache.p341d.C5462a0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p341d.C5487o;
import com.limit.cache.p341d.C5492p;
import com.limit.cache.p345g.C5630j;
import com.limit.cache.p346h.C5676o;
import com.limit.cache.p347i.AbstractC5696f;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.page.mine.MySheetFolderActivity;
import com.limit.cache.p348ui.widget.SmartPickVideo;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.shuyu.gsyvideoplayer.C6565c;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1498z;
import p426f.C7487r;
import p426f.p429c0.C7451f;
import p426f.p429c0.C7464p;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.VideoDetailFragment */
/* loaded from: classes.dex */
public final class VideoDetailFragment extends BaseFragment implements View.OnClickListener, AbstractC5363d, AbstractC5696f, AbstractC6543e {

    /* renamed from: c */
    public static final C5768a f23803c = new C5768a(null);

    /* renamed from: d */
    private static AbstractC7567a<C7487r> f23804d;

    /* renamed from: e */
    private MoviesDetail f23805e;

    /* renamed from: f */
    private MovieAdapter f23806f;

    /* renamed from: g */
    private boolean f23807g;

    /* renamed from: h */
    private BtAdapter f23808h;

    /* renamed from: i */
    private CreateSheetDialog f23809i;

    /* renamed from: j */
    private int f23810j = 1;

    /* renamed from: k */
    private C5630j f23811k;

    /* renamed from: com.limit.cache.ui.fragment.VideoDetailFragment$a */
    /* loaded from: classes.dex */
    public static final class C5768a {
        private C5768a() {
        }

        public /* synthetic */ C5768a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final VideoDetailFragment m7191a(MoviesDetail moviesDetail, AbstractC7567a<C7487r> abstractC7567a) {
            C7603l.m1980e(abstractC7567a, "buyMovieInterface");
            VideoDetailFragment.f23804d = abstractC7567a;
            VideoDetailFragment videoDetailFragment = new VideoDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("detail", moviesDetail);
            videoDetailFragment.setArguments(bundle);
            return videoDetailFragment;
        }
    }

    /* renamed from: P */
    private final void m7205P() {
        C5492p c5492p = C5492p.f23183a;
        MoviesDetail moviesDetail = this.f23805e;
        View view = null;
        if (c5492p.m8203c(moviesDetail == null ? null : moviesDetail.getId())) {
            C5477j.m8293t(this.f13691b);
            return;
        }
        C5630j c5630j = this.f23811k;
        if (c5630j == null) {
            return;
        }
        MoviesDetail moviesDetail2 = this.f23805e;
        String id = moviesDetail2 == null ? null : moviesDetail2.getId();
        Activity activity = this.f13691b;
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.iv_cache);
        }
        c5630j.m7749b(id, activity, (ImageView) view);
    }

    /* renamed from: Q */
    private final void m7204Q() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13691b);
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.btList))).setLayoutManager(linearLayoutManager);
        MoviesDetail moviesDetail = this.f23805e;
        BtAdapter btAdapter = new BtAdapter(R.layout.item_bt_url, moviesDetail == null ? null : moviesDetail.getBts());
        this.f23808h = btAdapter;
        if (btAdapter != null) {
            btAdapter.openLoadAnimation();
        }
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.btList);
        }
        ((RecyclerView) view2).setAdapter(this.f23808h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x02ea, code lost:
        if (r0 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0118, code lost:
        if (r2 == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0136, code lost:
        r2 = r2.findViewById(com.limit.cache.R$id.previewList);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0134, code lost:
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0132, code lost:
        if (r2 == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02d0, code lost:
        if (r0 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02ee, code lost:
        r0 = r0.findViewById(com.limit.cache.R$id.ll_all);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02ec, code lost:
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x025c  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m7203S() {
        boolean z;
        boolean m2271m;
        MovieAdapter movieAdapter;
        MoviesDetail moviesDetail;
        C5630j c5630j;
        View view;
        View view2;
        View view3;
        View view4;
        List<MoviesBt> bts;
        List<MoviesPreview> hots;
        boolean m2271m2;
        MoviesDetail moviesDetail2 = this.f23805e;
        String str = null;
        Advertisment middle_adv = moviesDetail2 == null ? null : moviesDetail2.getMiddle_adv();
        Activity activity = this.f13691b;
        MoviesDetail moviesDetail3 = this.f23805e;
        this.f23809i = new CreateSheetDialog(activity, moviesDetail3 == null ? null : moviesDetail3.getId(), true);
        String restriction = middle_adv == null ? null : middle_adv.getRestriction();
        if (!ApplicationC5437b.f23061h.m15537i()) {
            m2271m2 = C7464p.m2271m("4", restriction, true);
            if (m2271m2) {
                z = true;
                m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, restriction, true);
                if (!z || m2271m) {
                    if (!TextUtils.isEmpty(middle_adv != null ? null : middle_adv.getPic())) {
                        C1457d.C1458a c1458a = C1457d.f6844a;
                        View view5 = getView();
                        c1458a.m21747d((ImageView) (view5 == null ? null : view5.findViewById(R$id.iv_adv)), middle_adv == null ? null : middle_adv.getPic(), new C3853j());
                    }
                }
                GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f13691b, 2);
                View view6 = getView();
                ((RecyclerView) (view6 != null ? null : view6.findViewById(R$id.rv_guess_like))).setLayoutManager(gridLayoutManager);
                View view7 = getView();
                ((RecyclerView) (view7 != null ? null : view7.findViewById(R$id.rv_guess_like))).setNestedScrollingEnabled(false);
                View view8 = getView();
                ((RecyclerView) (view8 != null ? null : view8.findViewById(R$id.rv_guess_like))).setHasFixedSize(true);
                this.f23806f = new MovieAdapter();
                View view9 = getView();
                ((RecyclerView) (view9 != null ? null : view9.findViewById(R$id.rv_guess_like))).setAdapter(this.f23806f);
                movieAdapter = this.f23806f;
                if (movieAdapter != null) {
                    movieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.f1
                        {
                            VideoDetailFragment.this = this;
                        }

                        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                        public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view10, int i) {
                            VideoDetailFragment.m7202T(VideoDetailFragment.this, baseQuickAdapter, view10, i);
                        }
                    });
                }
                moviesDetail = this.f23805e;
                if (moviesDetail != null) {
                    if (moviesDetail.getHots() != null) {
                        C7603l.m1981d(moviesDetail.getHots(), "it.hots");
                        if (!hots.isEmpty()) {
                            m7201U();
                            String title = moviesDetail.getTitle();
                            View view10 = getView();
                            C1478j.m21679o(title, (TextView) (view10 != null ? null : view10.findViewById(R$id.tv_title)));
                            String m21727d = C1465a0.m21727d(moviesDetail.getUp_num());
                            View view11 = getView();
                            C1478j.m21679o(m21727d, (TextView) (view11 != null ? null : view11.findViewById(R$id.tv_view_num)));
                            String click_num_str = moviesDetail.getClick_num_str();
                            View view12 = getView();
                            C1478j.m21679o(click_num_str, (TextView) (view12 != null ? null : view12.findViewById(R$id.tv_all_viewcount)));
                            String m1974k = C7603l.m1974k(moviesDetail.getCreate_time(), "发布");
                            View view13 = getView();
                            C1478j.m21679o(m1974k, (TextView) (view13 != null ? null : view13.findViewById(R$id.tv_publish_time)));
                            if (TextUtils.isEmpty(moviesDetail.getNumber())) {
                                MoviesDetail moviesDetail4 = this.f23805e;
                                String m1974k2 = C7603l.m1974k("番号:", moviesDetail4 == null ? null : moviesDetail4.getNumber());
                                View view14 = getView();
                                C1478j.m21679o(m1974k2, (TextView) (view14 == null ? null : view14.findViewById(R$id.tv_serial)));
                            } else {
                                View view15 = getView();
                                ((TextView) (view15 == null ? null : view15.findViewById(R$id.tv_serial))).setVisibility(8);
                            }
                            View view16 = getView();
                            ((LikeButton) (view16 != null ? null : view16.findViewById(R$id.iv_zan))).setLiked(Boolean.valueOf(moviesDetail.getIs_like() != 1));
                            View view17 = getView();
                            ((ImageView) (view17 != null ? null : view17.findViewById(R$id.iv_favor))).setSelected(moviesDetail.getIs_folder() != 1);
                            C5676o c5676o = C5676o.f23539a;
                            String id = moviesDetail.getId();
                            C7603l.m1981d(id, "it.id");
                            String allow_download = moviesDetail.getAllow_download();
                            View view18 = getView();
                            ImageView imageView = (ImageView) (view18 != null ? null : view18.findViewById(R$id.iv_cache));
                            View view19 = getView();
                            c5676o.m7646b(id, allow_download, imageView, (TextView) (view19 != null ? null : view19.findViewById(R$id.tv_down)));
                            if (moviesDetail.getBts() == null) {
                                C7603l.m1981d(moviesDetail.getBts(), "it.bts");
                                if (!bts.isEmpty()) {
                                    String m1974k3 = C7603l.m1974k(getString(R.string.all), Integer.valueOf(moviesDetail.getBts().size()));
                                    View view20 = getView();
                                    C1478j.m21679o(m1974k3, (TextView) (view20 == null ? null : view20.findViewById(R$id.tv_all_bts)));
                                    m7204Q();
                                } else {
                                    View view21 = getView();
                                    ((RelativeLayout) (view21 == null ? null : view21.findViewById(R$id.rl_bt))).setVisibility(8);
                                }
                                if (moviesDetail.getBts().size() > 3) {
                                    View view22 = getView();
                                    ((LinearLayout) (view22 == null ? null : view22.findViewById(R$id.ll_all))).setVisibility(0);
                                } else {
                                    view3 = getView();
                                }
                            } else {
                                View view23 = getView();
                                ((RelativeLayout) (view23 == null ? null : view23.findViewById(R$id.rl_bt))).setVisibility(8);
                                view3 = getView();
                            }
                            ((LinearLayout) view4).setVisibility(8);
                        } else {
                            View view24 = getView();
                            ((TextView) (view24 == null ? null : view24.findViewById(R$id.tv_preview))).setVisibility(8);
                            view = getView();
                        }
                    } else {
                        View view25 = getView();
                        ((TextView) (view25 == null ? null : view25.findViewById(R$id.tv_preview))).setVisibility(8);
                        view = getView();
                    }
                    ((RecyclerView) view2).setVisibility(8);
                    String title2 = moviesDetail.getTitle();
                    View view102 = getView();
                    C1478j.m21679o(title2, (TextView) (view102 != null ? null : view102.findViewById(R$id.tv_title)));
                    String m21727d2 = C1465a0.m21727d(moviesDetail.getUp_num());
                    View view112 = getView();
                    C1478j.m21679o(m21727d2, (TextView) (view112 != null ? null : view112.findViewById(R$id.tv_view_num)));
                    String click_num_str2 = moviesDetail.getClick_num_str();
                    View view122 = getView();
                    C1478j.m21679o(click_num_str2, (TextView) (view122 != null ? null : view122.findViewById(R$id.tv_all_viewcount)));
                    String m1974k4 = C7603l.m1974k(moviesDetail.getCreate_time(), "发布");
                    View view132 = getView();
                    C1478j.m21679o(m1974k4, (TextView) (view132 != null ? null : view132.findViewById(R$id.tv_publish_time)));
                    if (TextUtils.isEmpty(moviesDetail.getNumber())) {
                    }
                    View view162 = getView();
                    ((LikeButton) (view162 != null ? null : view162.findViewById(R$id.iv_zan))).setLiked(Boolean.valueOf(moviesDetail.getIs_like() != 1));
                    View view172 = getView();
                    ((ImageView) (view172 != null ? null : view172.findViewById(R$id.iv_favor))).setSelected(moviesDetail.getIs_folder() != 1);
                    C5676o c5676o2 = C5676o.f23539a;
                    String id2 = moviesDetail.getId();
                    C7603l.m1981d(id2, "it.id");
                    String allow_download2 = moviesDetail.getAllow_download();
                    View view182 = getView();
                    ImageView imageView2 = (ImageView) (view182 != null ? null : view182.findViewById(R$id.iv_cache));
                    View view192 = getView();
                    c5676o2.m7646b(id2, allow_download2, imageView2, (TextView) (view192 != null ? null : view192.findViewById(R$id.tv_down)));
                    if (moviesDetail.getBts() == null) {
                    }
                    ((LinearLayout) view4).setVisibility(8);
                }
                c5630j = this.f23811k;
                if (c5630j != null) {
                    return;
                }
                int i = this.f23810j;
                MoviesDetail moviesDetail5 = this.f23805e;
                if (moviesDetail5 != null) {
                    str = moviesDetail5.getId();
                }
                c5630j.m7745f(i, str, false);
                return;
            }
        }
        z = false;
        m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, restriction, true);
        if (!z) {
        }
        if (!TextUtils.isEmpty(middle_adv != null ? null : middle_adv.getPic())) {
        }
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(this.f13691b, 2);
        View view62 = getView();
        ((RecyclerView) (view62 != null ? null : view62.findViewById(R$id.rv_guess_like))).setLayoutManager(gridLayoutManager2);
        View view72 = getView();
        ((RecyclerView) (view72 != null ? null : view72.findViewById(R$id.rv_guess_like))).setNestedScrollingEnabled(false);
        View view82 = getView();
        ((RecyclerView) (view82 != null ? null : view82.findViewById(R$id.rv_guess_like))).setHasFixedSize(true);
        this.f23806f = new MovieAdapter();
        View view92 = getView();
        ((RecyclerView) (view92 != null ? null : view92.findViewById(R$id.rv_guess_like))).setAdapter(this.f23806f);
        movieAdapter = this.f23806f;
        if (movieAdapter != null) {
        }
        moviesDetail = this.f23805e;
        if (moviesDetail != null) {
        }
        c5630j = this.f23811k;
        if (c5630j != null) {
        }
    }

    /* renamed from: T */
    public static final void m7202T(VideoDetailFragment videoDetailFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7603l.m1980e(videoDetailFragment, "this$0");
        Activity activity = videoDetailFragment.f13691b;
        Objects.requireNonNull(activity, "null cannot be cast to non-null type com.limit.cache.ui.page.main.MoviesDetailActivity");
        MoviesDetailActivity moviesDetailActivity = (MoviesDetailActivity) activity;
        C6565c.m5143v();
        MovieAdapter movieAdapter = videoDetailFragment.f23806f;
        String str = null;
        if (movieAdapter != null && (item = movieAdapter.getItem(i)) != null) {
            str = item.getId();
        }
        moviesDetailActivity.f24441P = C7603l.m1974k(str, "");
        ((SmartPickVideo) moviesDetailActivity.findViewById(R$id.video_player)).m5354A();
        moviesDetailActivity.m6528O1();
        moviesDetailActivity.f24440O = true;
        moviesDetailActivity.m6500r1();
    }

    /* renamed from: U */
    private final void m7201U() {
        MoviesDetail moviesDetail = this.f23805e;
        View view = null;
        List<MoviesPreview> hots = moviesDetail == null ? null : moviesDetail.getHots();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13691b, 0, false);
        View view2 = getView();
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.previewList))).setLayoutManager(linearLayoutManager);
        PreviewMovieAdapter previewMovieAdapter = new PreviewMovieAdapter(R.layout.item_preview_movie, hots);
        View view3 = getView();
        if (view3 != null) {
            view = view3.findViewById(R$id.previewList);
        }
        ((RecyclerView) view).setAdapter(previewMovieAdapter);
        previewMovieAdapter.setOnItemClickListener(C5820e1.f23929a);
    }

    /* renamed from: V */
    public static final void m7200V(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(baseQuickAdapter, "adapter");
        MoviesPreview moviesPreview = (MoviesPreview) baseQuickAdapter.getItem(i);
        C8162c.m177c().m168l(new C5462a0(moviesPreview == null ? null : moviesPreview.getHot_time()));
    }

    /* renamed from: a0 */
    public static final void m7195a0(DialogC3413j dialogC3413j) {
        C7603l.m1980e(dialogC3413j, "$dialog");
        dialogC3413j.dismiss();
        AbstractC7567a<C7487r> abstractC7567a = f23804d;
        if (abstractC7567a != null) {
            abstractC7567a.mo851b();
        } else {
            C7603l.m1968q("mBuyMovieInterface");
            throw null;
        }
    }

    /* renamed from: b0 */
    private final void m7194b0(Intent intent) {
        List<String> m2317c;
        Object[] objArr;
        int i;
        View view = null;
        ArrayList<String> stringArrayListExtra = intent == null ? null : intent.getStringArrayListExtra("listSheetFolder");
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (i2 >= (stringArrayListExtra == null ? 0 : stringArrayListExtra.size())) {
                break;
            }
            String str = stringArrayListExtra == null ? null : stringArrayListExtra.get(i2);
            if (str == null || (m2317c = new C7451f(",").m2317c(str, 0)) == null) {
                objArr = null;
            } else {
                Object[] array = m2317c.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                objArr = (String[]) array;
            }
            while (true) {
                if (i2 < (objArr == null ? 0 : objArr.length)) {
                    if (objArr == null || (i = objArr[0]) == null) {
                        i = 0;
                    }
                    MoviesDetail moviesDetail = this.f23805e;
                    if (C7603l.m1984a(i, moviesDetail == null ? null : moviesDetail.getId())) {
                        z = true;
                    }
                    i2++;
                }
            }
            i2++;
        }
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.iv_favor);
        }
        ((ImageView) view).setSelected(z);
        MoviesDetail moviesDetail2 = this.f23805e;
        if (moviesDetail2 == null) {
            return;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int i6 = z ? 1 : 0;
        moviesDetail2.setIs_like(i3);
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: C */
    public void mo7173C(int i) {
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: D */
    public void mo7172D(PromoLink promoLink) {
        C7603l.m1980e(promoLink, "promoLink");
        ApplicationC5437b.f23061h.m15530p(promoLink);
        C1465a0.m21728c(ApplicationC5437b.f23061h.m15540f().getLink(), this.f13691b);
        C1467b0.m21713e(this.f13691b, getString(R.string.copy_success));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", ApplicationC5437b.f23061h.m15540f().getLink());
        startActivity(Intent.createChooser(intent, "分享"));
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: J */
    public void mo7171J(List<? extends Movies> list) {
        SmartRefreshLayout smartRefreshLayout;
        C7603l.m1980e(list, "list");
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5247r();
        if (list.isEmpty()) {
            View view3 = getView();
            ((RelativeLayout) (view3 == null ? null : view3.findViewById(R$id.rl_guess_like))).setVisibility(8);
            View view4 = getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.mRefresh);
            }
            smartRefreshLayout = (SmartRefreshLayout) view2;
            if (smartRefreshLayout == null) {
                return;
            }
        } else {
            if (this.f23810j == 1) {
                MovieAdapter movieAdapter = this.f23806f;
                if (movieAdapter != null) {
                    movieAdapter.setNewData(list);
                }
            } else {
                MovieAdapter movieAdapter2 = this.f23806f;
                if (movieAdapter2 != null) {
                    movieAdapter2.addData((Collection) list);
                }
                MovieAdapter movieAdapter3 = this.f23806f;
                if (movieAdapter3 != null) {
                    movieAdapter3.notifyDataSetChanged();
                }
            }
            if (list.size() >= 10) {
                return;
            }
            View view5 = getView();
            if (view5 != null) {
                view2 = view5.findViewById(R$id.mRefresh);
            }
            smartRefreshLayout = (SmartRefreshLayout) view2;
            if (smartRefreshLayout == null) {
                return;
            }
        }
        smartRefreshLayout.m5243v();
    }

    /* renamed from: W */
    public void m7199W() {
        C8162c.m177c().m164p(this);
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.tv_change))).setOnClickListener(this);
        View view3 = getView();
        ((ImageView) (view3 == null ? null : view3.findViewById(R$id.iv_adv))).setOnClickListener(this);
        View view4 = getView();
        ((ImageView) (view4 == null ? null : view4.findViewById(R$id.iv_favor))).setOnClickListener(this);
        View view5 = getView();
        ((ImageView) (view5 == null ? null : view5.findViewById(R$id.iv_cache))).setOnClickListener(this);
        View view6 = getView();
        ((ImageView) (view6 == null ? null : view6.findViewById(R$id.iv_share))).setOnClickListener(this);
        View view7 = getView();
        ((LinearLayout) (view7 == null ? null : view7.findViewById(R$id.ll_all))).setOnClickListener(this);
        View view8 = getView();
        ((LikeButton) (view8 == null ? null : view8.findViewById(R$id.iv_zan))).setOnLikeListener(this);
        View view9 = getView();
        ((TextView) (view9 == null ? null : view9.findViewById(R$id.tv_down))).setOnClickListener(this);
        View view10 = getView();
        ((TextView) (view10 == null ? null : view10.findViewById(R$id.tv_collect))).setOnClickListener(this);
        View view11 = getView();
        ((TextView) (view11 == null ? null : view11.findViewById(R$id.tv_share))).setOnClickListener(this);
        View view12 = getView();
        if (view12 != null) {
            view2 = view12.findViewById(R$id.mRefresh);
        }
        ((SmartRefreshLayout) view2).m5265M(this);
    }

    /* renamed from: c0 */
    public final void m7193c0() {
        View view = getView();
        ((ImageView) (view == null ? null : view.findViewById(R$id.iv_favor))).setSelected(true);
    }

    /* renamed from: d0 */
    public void m7192d0(C5630j c5630j) {
        C7603l.m1980e(c5630j, "presenter");
        this.f23811k = c5630j;
    }

    @Override // com.like.AbstractC5363d
    /* renamed from: e */
    public void mo7155e(LikeButton likeButton) {
        C7603l.m1980e(likeButton, "likeButton");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(this.f13691b);
            likeButton.setLiked(Boolean.FALSE);
            return;
        }
        MoviesDetail moviesDetail = this.f23805e;
        boolean z = false;
        if (moviesDetail != null && moviesDetail.getUp_down() == 1) {
            z = true;
        }
        String str = null;
        if (!z) {
            C5630j c5630j = this.f23811k;
            if (c5630j != null) {
                MoviesDetail moviesDetail2 = this.f23805e;
                c5630j.m7743h(moviesDetail2 == null ? null : moviesDetail2.getId());
            }
        } else {
            C1467b0.m21713e(this.f13691b, getString(R.string.already_liked));
        }
        MoviesDetail moviesDetail3 = this.f23805e;
        String url = moviesDetail3 == null ? null : moviesDetail3.getUrl();
        MoviesDetail moviesDetail4 = this.f23805e;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f23805e;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getId();
        }
        C1498z.m21611j("video_long_detail_like", url, title, str);
    }

    @Override // com.like.AbstractC5363d
    /* renamed from: k */
    public void mo7153k(LikeButton likeButton) {
        C7603l.m1980e(likeButton, "likeButton");
        likeButton.setLiked(Boolean.TRUE);
        C1467b0.m21713e(this.f13691b, getString(R.string.already_liked));
        MoviesDetail moviesDetail = this.f23805e;
        String str = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f23805e;
        String title = moviesDetail2 == null ? null : moviesDetail2.getTitle();
        MoviesDetail moviesDetail3 = this.f23805e;
        if (moviesDetail3 != null) {
            str = moviesDetail3.getId();
        }
        C1498z.m21611j("video_long_detail_like_un", url, title, str);
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
    /* renamed from: l */
    public void mo5225l(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        int i = this.f23810j + 1;
        this.f23810j = i;
        C5630j c5630j = this.f23811k;
        if (c5630j == null) {
            return;
        }
        MoviesDetail moviesDetail = this.f23805e;
        c5630j.m7745f(i, moviesDetail == null ? null : moviesDetail.getId(), false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            m7194b0(intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01aa  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        String url;
        String title;
        MoviesDetail moviesDetail;
        String str;
        C7603l.m1980e(view, C6817am.f26895aE);
        if (!C3412i.m15482a()) {
            return;
        }
        boolean z = false;
        Advertisment advertisment = null;
        String str2 = null;
        View view2 = null;
        View view3 = null;
        r3 = null;
        r3 = null;
        String str3 = null;
        switch (view.getId()) {
            case R.id.iv_adv /* 2131362335 */:
                MoviesDetail moviesDetail2 = this.f23805e;
                if (moviesDetail2 == null) {
                    return;
                }
                if ((moviesDetail2 == null ? null : moviesDetail2.getMiddle_adv()) == null) {
                    return;
                }
                Activity activity = this.f13691b;
                MoviesDetail moviesDetail3 = this.f23805e;
                C5477j.m8316a(activity, moviesDetail3 == null ? null : moviesDetail3.getMiddle_adv());
                C1498z c1498z = C1498z.f6887a;
                MoviesDetail moviesDetail4 = this.f23805e;
                if (moviesDetail4 != null) {
                    advertisment = moviesDetail4.getMiddle_adv();
                }
                c1498z.m21613h("video_detail_fragment_ad", String.valueOf(advertisment));
                return;
            case R.id.iv_cache /* 2131362349 */:
            case R.id.tv_down /* 2131363091 */:
                C5676o c5676o = C5676o.f23539a;
                MoviesDetail moviesDetail5 = this.f23805e;
                if (!c5676o.m7647a(moviesDetail5 == null ? null : moviesDetail5.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    MoviesDetail moviesDetail6 = this.f23805e;
                    Integer valueOf = moviesDetail6 == null ? null : Integer.valueOf(moviesDetail6.getType());
                    if (valueOf != null && valueOf.intValue() == 2) {
                        MoviesDetail moviesDetail7 = this.f23805e;
                        if (moviesDetail7 != null && moviesDetail7.getIs_buy() == 1) {
                            z = true;
                        }
                        if (!z && !ApplicationC5437b.f23061h.m15536j()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("确认支付<font color='#FF940E'>");
                            MoviesDetail moviesDetail8 = this.f23805e;
                            sb.append((Object) (moviesDetail8 == null ? null : moviesDetail8.getPrice()));
                            sb.append("</font>元?");
                            final DialogC3413j dialogC3413j = new DialogC3413j(requireContext(), Html.fromHtml(sb.toString()));
                            dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.fragment.g1
                                @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                                /* renamed from: a */
                                public final void mo5478a() {
                                    VideoDetailFragment.m7195a0(dialogC3413j);
                                }
                            });
                            dialogC3413j.show();
                            MoviesDetail moviesDetail9 = this.f23805e;
                            url = moviesDetail9 != null ? null : moviesDetail9.getUrl();
                            MoviesDetail moviesDetail10 = this.f23805e;
                            title = moviesDetail10 != null ? null : moviesDetail10.getTitle();
                            moviesDetail = this.f23805e;
                            if (moviesDetail != null) {
                                str3 = moviesDetail.getId();
                            }
                            str = "video_long_detail_download";
                        }
                        m7205P();
                        MoviesDetail moviesDetail92 = this.f23805e;
                        if (moviesDetail92 != null) {
                        }
                        MoviesDetail moviesDetail102 = this.f23805e;
                        if (moviesDetail102 != null) {
                        }
                        moviesDetail = this.f23805e;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    } else {
                        if (((valueOf != null && valueOf.intValue() == 3) || (valueOf != null && valueOf.intValue() == 1)) && !ApplicationC5437b.f23061h.m15537i()) {
                            C5484n.m8218q(getContext());
                            MoviesDetail moviesDetail922 = this.f23805e;
                            if (moviesDetail922 != null) {
                            }
                            MoviesDetail moviesDetail1022 = this.f23805e;
                            if (moviesDetail1022 != null) {
                            }
                            moviesDetail = this.f23805e;
                            if (moviesDetail != null) {
                            }
                            str = "video_long_detail_download";
                        }
                        m7205P();
                        MoviesDetail moviesDetail9222 = this.f23805e;
                        if (moviesDetail9222 != null) {
                        }
                        MoviesDetail moviesDetail10222 = this.f23805e;
                        if (moviesDetail10222 != null) {
                        }
                        moviesDetail = this.f23805e;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    }
                    C1498z.m21611j(str, url, title, str3);
                    return;
                }
                C5477j.m8341B(this.f13691b);
                return;
            case R.id.iv_favor /* 2131362365 */:
            case R.id.tv_collect /* 2131363071 */:
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    MoviesDetail moviesDetail11 = this.f23805e;
                    if (moviesDetail11 != null && moviesDetail11.getIs_like() == 1) {
                        z = true;
                    }
                    if (z) {
                        startActivityForResult(new Intent(this.f13691b, MySheetFolderActivity.class), 2);
                    } else {
                        CreateSheetDialog createSheetDialog = this.f23809i;
                        if (createSheetDialog != null) {
                            createSheetDialog.show(getChildFragmentManager(), "sheetDialog");
                        }
                    }
                    MoviesDetail moviesDetail12 = this.f23805e;
                    url = moviesDetail12 == null ? null : moviesDetail12.getUrl();
                    MoviesDetail moviesDetail13 = this.f23805e;
                    title = moviesDetail13 == null ? null : moviesDetail13.getTitle();
                    MoviesDetail moviesDetail14 = this.f23805e;
                    if (moviesDetail14 != null) {
                        str3 = moviesDetail14.getId();
                    }
                    str = "video_long_detail_favorites";
                    C1498z.m21611j(str, url, title, str3);
                    return;
                }
                C5477j.m8341B(this.f13691b);
                return;
            case R.id.iv_share /* 2131362420 */:
            case R.id.tv_share /* 2131363193 */:
                C5630j c5630j = this.f23811k;
                if (c5630j != null) {
                    c5630j.m7744g();
                }
                MoviesDetail moviesDetail15 = this.f23805e;
                url = moviesDetail15 == null ? null : moviesDetail15.getUrl();
                MoviesDetail moviesDetail16 = this.f23805e;
                title = moviesDetail16 == null ? null : moviesDetail16.getTitle();
                MoviesDetail moviesDetail17 = this.f23805e;
                if (moviesDetail17 != null) {
                    str3 = moviesDetail17.getId();
                }
                str = "video_long_detail_share";
                C1498z.m21611j(str, url, title, str3);
                return;
            case R.id.ll_all /* 2131362467 */:
                if (this.f23807g) {
                    View view4 = getView();
                    if (view4 != null) {
                        view2 = view4.findViewById(R$id.iv_arrow);
                    }
                    ((ImageView) view2).setImageResource(R.drawable.arrow_down);
                    BtAdapter btAdapter = this.f23808h;
                    if (btAdapter != null) {
                        btAdapter.m8754b(false);
                    }
                } else {
                    View view5 = getView();
                    if (view5 != null) {
                        view3 = view5.findViewById(R$id.iv_arrow);
                    }
                    ((ImageView) view3).setImageResource(R.drawable.arrow_up);
                    BtAdapter btAdapter2 = this.f23808h;
                    if (btAdapter2 != null) {
                        btAdapter2.m8754b(true);
                    }
                }
                this.f23807g = !this.f23807g;
                return;
            case R.id.tv_change /* 2131363066 */:
                int i = this.f23810j + 1;
                this.f23810j = i;
                C5630j c5630j2 = this.f23811k;
                if (c5630j2 == null) {
                    return;
                }
                MoviesDetail moviesDetail18 = this.f23805e;
                if (moviesDetail18 != null) {
                    str2 = moviesDetail18.getId();
                }
                c5630j2.m7745f(i, str2, true);
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_video_detail, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @AbstractC8178m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        C7603l.m1980e(videoCacheEvent, "event");
        View view = null;
        if (videoCacheEvent.getType() == 0) {
            View view2 = getView();
            ((ImageView) (view2 == null ? null : view2.findViewById(R$id.iv_cache))).setImageResource(R.drawable.download_press);
        }
        if (videoCacheEvent.getType() == -1) {
            View view3 = getView();
            if (view3 != null) {
                view = view3.findViewById(R$id.iv_cache);
            }
            ((ImageView) view).setImageResource(R.drawable.download_nopress);
        }
    }

    @AbstractC8178m
    public final void onVideoLikeEvent(VideoLikeEvent videoLikeEvent) {
        C7603l.m1980e(videoLikeEvent, "event");
        if (videoLikeEvent.getType() == 1) {
            View view = getView();
            View view2 = null;
            ((LikeButton) (view == null ? null : view.findViewById(R$id.iv_zan))).setLiked(Boolean.TRUE);
            String m21727d = C1465a0.m21727d(videoLikeEvent.getUpNum());
            View view3 = getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.tv_view_num);
            }
            C1478j.m21679o(m21727d, (TextView) view2);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        this.f23805e = (MoviesDetail) requireArguments().getSerializable("detail");
        m7192d0(new C5630j(this));
        m7199W();
        m7203S();
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: r */
    public void mo7152r() {
        Activity activity;
        int i;
        MoviesDetail moviesDetail = this.f23805e;
        View view = null;
        Integer num = null;
        if (!(moviesDetail != null && moviesDetail.getUp_down() == 1)) {
            MoviesDetail moviesDetail2 = this.f23805e;
            if (moviesDetail2 != null) {
                moviesDetail2.setUp_down(1);
            }
            View view2 = getView();
            ((LikeButton) (view2 == null ? null : view2.findViewById(R$id.iv_zan))).setLiked(Boolean.TRUE);
            MoviesDetail moviesDetail3 = this.f23805e;
            if (moviesDetail3 != null) {
                Integer valueOf = moviesDetail3 == null ? null : Integer.valueOf(moviesDetail3.getUp_num() + 1);
                C7603l.m1982c(valueOf);
                moviesDetail3.setUp_num(valueOf.intValue());
            }
            MoviesDetail moviesDetail4 = this.f23805e;
            Integer valueOf2 = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getUp_num());
            C7603l.m1982c(valueOf2);
            String m21727d = C1465a0.m21727d(valueOf2.intValue());
            View view3 = getView();
            C1478j.m21679o(m21727d, (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_view_num)));
            C8162c m177c = C8162c.m177c();
            MoviesDetail moviesDetail5 = this.f23805e;
            if (moviesDetail5 != null) {
                num = Integer.valueOf(moviesDetail5.getUp_num());
            }
            C7603l.m1982c(num);
            m177c.m168l(new VideoLikeEvent(num.intValue(), 0));
            activity = this.f13691b;
            i = R.string.like_success;
        } else {
            MoviesDetail moviesDetail6 = this.f23805e;
            if (moviesDetail6 != null) {
                moviesDetail6.setUp_down(0);
            }
            View view4 = getView();
            if (view4 != null) {
                view = view4.findViewById(R$id.iv_zan);
            }
            ((LikeButton) view).setLiked(Boolean.FALSE);
            activity = this.f13691b;
            i = R.string.unlike_success;
        }
        C1467b0.m21713e(activity, getString(i));
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: v */
    public void mo7151v(CacheUrl cacheUrl) {
        C7603l.m1980e(cacheUrl, "cacheUrl");
        C1467b0.m21713e(this.f13691b, "已添加到下载队列");
        View view = getView();
        String str = null;
        ((ImageView) (view == null ? null : view.findViewById(R$id.iv_cache))).setEnabled(true);
        MoviesDetail moviesDetail = this.f23805e;
        if (moviesDetail != null) {
            moviesDetail.setIs_cache(1);
        }
        View view2 = getView();
        ((ImageView) (view2 == null ? null : view2.findViewById(R$id.iv_cache))).setImageResource(R.drawable.download_press);
        MoviesDetail moviesDetail2 = this.f23805e;
        long m8211c = C5487o.m8211c(moviesDetail2 == null ? null : moviesDetail2.getTitle(), cacheUrl.getUrl(), this.f13691b);
        C5492p c5492p = C5492p.f23183a;
        MoviesDetail moviesDetail3 = this.f23805e;
        String id = moviesDetail3 == null ? null : moviesDetail3.getId();
        String url = cacheUrl.getUrl();
        C7603l.m1981d(url, "cacheUrl.url");
        MoviesDetail moviesDetail4 = this.f23805e;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f23805e;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getCover();
        }
        c5492p.m8204b(id, url, title, str, "00:00:00", m8211c);
        C8162c.m177c().m168l(new VideoCacheEvent(1));
    }

    @Override // com.limit.cache.p347i.AbstractC5696f
    /* renamed from: z */
    public void mo7150z() {
    }
}
