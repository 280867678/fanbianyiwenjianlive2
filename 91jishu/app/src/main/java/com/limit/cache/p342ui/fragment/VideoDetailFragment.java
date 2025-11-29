package com.limit.cache.p342ui.fragment;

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
import com.basics.frame.widget.C3341f;
import com.basics.frame.widget.DialogC3342g;
import com.blankj.utilcode.util.C3382g;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.load.p280q.p281d.C3780j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.AbstractC5290d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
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
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p336d.C5386n;
import com.limit.cache.p336d.C5391o;
import com.limit.cache.p336d.C5402v;
import com.limit.cache.p339g.C5503h;
import com.limit.cache.p340h.C5533j;
import com.limit.cache.p341i.AbstractC5558d;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.limit.cache.p342ui.page.mine.MySheetFolderActivity;
import com.limit.cache.p342ui.widget.SmartPickVideo;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.shuyu.gsyvideoplayer.C6223c;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1467m;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p424c0.C7109f;
import p421f.p424c0.C7122p;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.ui.fragment.VideoDetailFragment */
/* loaded from: classes.dex */
public final class VideoDetailFragment extends BaseFragment implements View.OnClickListener, AbstractC5290d, AbstractC5558d, AbstractC6201e {

    /* renamed from: c */
    public static final C5606a f23392c = new C5606a(null);

    /* renamed from: d */
    private static AbstractC7225a<C7145r> f23393d;

    /* renamed from: e */
    private MoviesDetail f23394e;

    /* renamed from: f */
    private MovieAdapter f23395f;

    /* renamed from: g */
    private boolean f23396g;

    /* renamed from: h */
    private BtAdapter f23397h;

    /* renamed from: i */
    private CreateSheetDialog f23398i;

    /* renamed from: j */
    private int f23399j = 1;

    /* renamed from: k */
    private C5503h f23400k;

    /* renamed from: com.limit.cache.ui.fragment.VideoDetailFragment$a */
    /* loaded from: classes.dex */
    public static final class C5606a {
        private C5606a() {
        }

        public /* synthetic */ C5606a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final VideoDetailFragment m6637a(MoviesDetail moviesDetail, AbstractC7225a<C7145r> abstractC7225a) {
            C7261l.m1863e(abstractC7225a, "buyMovieInterface");
            VideoDetailFragment.f23393d = abstractC7225a;
            VideoDetailFragment videoDetailFragment = new VideoDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("detail", moviesDetail);
            videoDetailFragment.setArguments(bundle);
            return videoDetailFragment;
        }
    }

    /* renamed from: L */
    private final void m6651L() {
        C5391o c5391o = C5391o.f22903a;
        MoviesDetail moviesDetail = this.f23394e;
        View view = null;
        if (c5391o.m7411c(moviesDetail == null ? null : moviesDetail.getId())) {
            C5377i.m7498p(this.f13549b);
            return;
        }
        C5503h c5503h = this.f23400k;
        if (c5503h == null) {
            return;
        }
        MoviesDetail moviesDetail2 = this.f23394e;
        String id = moviesDetail2 == null ? null : moviesDetail2.getId();
        Activity activity = this.f13549b;
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.iv_cache);
        }
        c5503h.m7057b(id, activity, (ImageView) view);
    }

    /* renamed from: M */
    private final void m6650M() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13549b);
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.btList))).setLayoutManager(linearLayoutManager);
        MoviesDetail moviesDetail = this.f23394e;
        BtAdapter btAdapter = new BtAdapter(R.layout.item_bt_url, moviesDetail == null ? null : moviesDetail.getBts());
        this.f23397h = btAdapter;
        if (btAdapter != null) {
            btAdapter.openLoadAnimation();
        }
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.btList);
        }
        ((RecyclerView) view2).setAdapter(this.f23397h);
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
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m6649N() {
        boolean z;
        boolean m2145m;
        MovieAdapter movieAdapter;
        MoviesDetail moviesDetail;
        C5503h c5503h;
        View view;
        View view2;
        View view3;
        View view4;
        List<MoviesBt> bts;
        List<MoviesPreview> hots;
        boolean m2145m2;
        MoviesDetail moviesDetail2 = this.f23394e;
        String str = null;
        Advertisment middle_adv = moviesDetail2 == null ? null : moviesDetail2.getMiddle_adv();
        Activity activity = this.f13549b;
        MoviesDetail moviesDetail3 = this.f23394e;
        this.f23398i = new CreateSheetDialog(activity, moviesDetail3 == null ? null : moviesDetail3.getId(), true);
        String restriction = middle_adv == null ? null : middle_adv.getRestriction();
        if (!ApplicationC5344b.f22811h.m14600i()) {
            m2145m2 = C7122p.m2145m("4", restriction, true);
            if (m2145m2) {
                z = true;
                m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, restriction, true);
                if (!z || m2145m) {
                    if (!TextUtils.isEmpty(middle_adv != null ? null : middle_adv.getPic())) {
                        C1445c.C1446a c1446a = C1445c.f6845a;
                        View view5 = getView();
                        c1446a.m20704d((ImageView) (view5 == null ? null : view5.findViewById(R$id.iv_adv)), middle_adv == null ? null : middle_adv.getPic(), new C3780j());
                    }
                }
                GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f13549b, 2);
                View view6 = getView();
                ((RecyclerView) (view6 != null ? null : view6.findViewById(R$id.rv_guess_like))).setLayoutManager(gridLayoutManager);
                View view7 = getView();
                ((RecyclerView) (view7 != null ? null : view7.findViewById(R$id.rv_guess_like))).setNestedScrollingEnabled(false);
                View view8 = getView();
                ((RecyclerView) (view8 != null ? null : view8.findViewById(R$id.rv_guess_like))).setHasFixedSize(true);
                this.f23395f = new MovieAdapter();
                View view9 = getView();
                ((RecyclerView) (view9 != null ? null : view9.findViewById(R$id.rv_guess_like))).setAdapter(this.f23395f);
                movieAdapter = this.f23395f;
                if (movieAdapter != null) {
                    movieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.l0
                        {
                            VideoDetailFragment.this = this;
                        }

                        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                        public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view10, int i) {
                            VideoDetailFragment.m6648O(VideoDetailFragment.this, baseQuickAdapter, view10, i);
                        }
                    });
                }
                moviesDetail = this.f23394e;
                if (moviesDetail != null) {
                    if (moviesDetail.getHots() != null) {
                        C7261l.m1864d(moviesDetail.getHots(), "it.hots");
                        if (!hots.isEmpty()) {
                            m6647P();
                            String title = moviesDetail.getTitle();
                            View view10 = getView();
                            C1462i.m20662k(title, (TextView) (view10 != null ? null : view10.findViewById(R$id.tv_title)));
                            String m20594d = C1482y.m20594d(moviesDetail.getUp_num());
                            View view11 = getView();
                            C1462i.m20662k(m20594d, (TextView) (view11 != null ? null : view11.findViewById(R$id.tv_view_num)));
                            String click_num_str = moviesDetail.getClick_num_str();
                            View view12 = getView();
                            C1462i.m20662k(click_num_str, (TextView) (view12 != null ? null : view12.findViewById(R$id.tv_all_viewcount)));
                            String m1857k = C7261l.m1857k(moviesDetail.getCreate_time(), "发布");
                            View view13 = getView();
                            C1462i.m20662k(m1857k, (TextView) (view13 != null ? null : view13.findViewById(R$id.tv_publish_time)));
                            if (TextUtils.isEmpty(moviesDetail.getNumber())) {
                                MoviesDetail moviesDetail4 = this.f23394e;
                                String m1857k2 = C7261l.m1857k("番号:", moviesDetail4 == null ? null : moviesDetail4.getNumber());
                                View view14 = getView();
                                C1462i.m20662k(m1857k2, (TextView) (view14 == null ? null : view14.findViewById(R$id.tv_serial)));
                            } else {
                                View view15 = getView();
                                ((TextView) (view15 == null ? null : view15.findViewById(R$id.tv_serial))).setVisibility(8);
                            }
                            View view16 = getView();
                            ((LikeButton) (view16 != null ? null : view16.findViewById(R$id.iv_zan))).setLiked(Boolean.valueOf(moviesDetail.getIs_like() != 1));
                            View view17 = getView();
                            ((ImageView) (view17 != null ? null : view17.findViewById(R$id.iv_favor))).setSelected(moviesDetail.getIs_folder() != 1);
                            C5533j c5533j = C5533j.f23194a;
                            String id = moviesDetail.getId();
                            C7261l.m1864d(id, "it.id");
                            String allow_download = moviesDetail.getAllow_download();
                            View view18 = getView();
                            ImageView imageView = (ImageView) (view18 != null ? null : view18.findViewById(R$id.iv_cache));
                            View view19 = getView();
                            c5533j.m6991b(id, allow_download, imageView, (TextView) (view19 != null ? null : view19.findViewById(R$id.tv_down)));
                            if (moviesDetail.getBts() == null) {
                                C7261l.m1864d(moviesDetail.getBts(), "it.bts");
                                if (!bts.isEmpty()) {
                                    String m1857k3 = C7261l.m1857k(getString(R.string.all), Integer.valueOf(moviesDetail.getBts().size()));
                                    View view20 = getView();
                                    C1462i.m20662k(m1857k3, (TextView) (view20 == null ? null : view20.findViewById(R$id.tv_all_bts)));
                                    m6650M();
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
                    C1462i.m20662k(title2, (TextView) (view102 != null ? null : view102.findViewById(R$id.tv_title)));
                    String m20594d2 = C1482y.m20594d(moviesDetail.getUp_num());
                    View view112 = getView();
                    C1462i.m20662k(m20594d2, (TextView) (view112 != null ? null : view112.findViewById(R$id.tv_view_num)));
                    String click_num_str2 = moviesDetail.getClick_num_str();
                    View view122 = getView();
                    C1462i.m20662k(click_num_str2, (TextView) (view122 != null ? null : view122.findViewById(R$id.tv_all_viewcount)));
                    String m1857k4 = C7261l.m1857k(moviesDetail.getCreate_time(), "发布");
                    View view132 = getView();
                    C1462i.m20662k(m1857k4, (TextView) (view132 != null ? null : view132.findViewById(R$id.tv_publish_time)));
                    if (TextUtils.isEmpty(moviesDetail.getNumber())) {
                    }
                    View view162 = getView();
                    ((LikeButton) (view162 != null ? null : view162.findViewById(R$id.iv_zan))).setLiked(Boolean.valueOf(moviesDetail.getIs_like() != 1));
                    View view172 = getView();
                    ((ImageView) (view172 != null ? null : view172.findViewById(R$id.iv_favor))).setSelected(moviesDetail.getIs_folder() != 1);
                    C5533j c5533j2 = C5533j.f23194a;
                    String id2 = moviesDetail.getId();
                    C7261l.m1864d(id2, "it.id");
                    String allow_download2 = moviesDetail.getAllow_download();
                    View view182 = getView();
                    ImageView imageView2 = (ImageView) (view182 != null ? null : view182.findViewById(R$id.iv_cache));
                    View view192 = getView();
                    c5533j2.m6991b(id2, allow_download2, imageView2, (TextView) (view192 != null ? null : view192.findViewById(R$id.tv_down)));
                    if (moviesDetail.getBts() == null) {
                    }
                    ((LinearLayout) view4).setVisibility(8);
                }
                c5503h = this.f23400k;
                if (c5503h != null) {
                    return;
                }
                int i = this.f23399j;
                MoviesDetail moviesDetail5 = this.f23394e;
                if (moviesDetail5 != null) {
                    str = moviesDetail5.getId();
                }
                c5503h.m7053f(i, str, false);
                return;
            }
        }
        z = false;
        m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, restriction, true);
        if (!z) {
        }
        if (!TextUtils.isEmpty(middle_adv != null ? null : middle_adv.getPic())) {
        }
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(this.f13549b, 2);
        View view62 = getView();
        ((RecyclerView) (view62 != null ? null : view62.findViewById(R$id.rv_guess_like))).setLayoutManager(gridLayoutManager2);
        View view72 = getView();
        ((RecyclerView) (view72 != null ? null : view72.findViewById(R$id.rv_guess_like))).setNestedScrollingEnabled(false);
        View view82 = getView();
        ((RecyclerView) (view82 != null ? null : view82.findViewById(R$id.rv_guess_like))).setHasFixedSize(true);
        this.f23395f = new MovieAdapter();
        View view92 = getView();
        ((RecyclerView) (view92 != null ? null : view92.findViewById(R$id.rv_guess_like))).setAdapter(this.f23395f);
        movieAdapter = this.f23395f;
        if (movieAdapter != null) {
        }
        moviesDetail = this.f23394e;
        if (moviesDetail != null) {
        }
        c5503h = this.f23400k;
        if (c5503h != null) {
        }
    }

    /* renamed from: O */
    public static final void m6648O(VideoDetailFragment videoDetailFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7261l.m1863e(videoDetailFragment, "this$0");
        Activity activity = videoDetailFragment.f13549b;
        Objects.requireNonNull(activity, "null cannot be cast to non-null type com.limit.cache.ui.page.main.MoviesDetailActivity");
        MoviesDetailActivity moviesDetailActivity = (MoviesDetailActivity) activity;
        C6223c.m5016v();
        MovieAdapter movieAdapter = videoDetailFragment.f23395f;
        String str = null;
        if (movieAdapter != null && (item = movieAdapter.getItem(i)) != null) {
            str = item.getId();
        }
        moviesDetailActivity.f23824P = C7261l.m1857k(str, "");
        ((SmartPickVideo) moviesDetailActivity.findViewById(R$id.video_player)).m5225A();
        moviesDetailActivity.m6232E1();
        moviesDetailActivity.f23823O = true;
        moviesDetailActivity.m6204h1();
    }

    /* renamed from: P */
    private final void m6647P() {
        MoviesDetail moviesDetail = this.f23394e;
        View view = null;
        List<MoviesPreview> hots = moviesDetail == null ? null : moviesDetail.getHots();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13549b, 0, false);
        View view2 = getView();
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.previewList))).setLayoutManager(linearLayoutManager);
        PreviewMovieAdapter previewMovieAdapter = new PreviewMovieAdapter(R.layout.item_preview_movie, hots);
        View view3 = getView();
        if (view3 != null) {
            view = view3.findViewById(R$id.previewList);
        }
        ((RecyclerView) view).setAdapter(previewMovieAdapter);
        previewMovieAdapter.setOnItemClickListener(C5686k0.f23616a);
    }

    /* renamed from: Q */
    public static final void m6646Q(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(baseQuickAdapter, "adapter");
        MoviesPreview moviesPreview = (MoviesPreview) baseQuickAdapter.getItem(i);
        C7786c.m177c().m168l(new C5402v(moviesPreview == null ? null : moviesPreview.getHot_time()));
    }

    /* renamed from: V */
    public static final void m6641V(DialogC3342g dialogC3342g) {
        C7261l.m1863e(dialogC3342g, "$dialog");
        dialogC3342g.dismiss();
        AbstractC7225a<C7145r> abstractC7225a = f23393d;
        if (abstractC7225a != null) {
            abstractC7225a.mo803b();
        } else {
            C7261l.m1851q("mBuyMovieInterface");
            throw null;
        }
    }

    /* renamed from: W */
    private final void m6640W(Intent intent) {
        List<String> m2188c;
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
            if (str == null || (m2188c = new C7109f(",").m2188c(str, 0)) == null) {
                objArr = null;
            } else {
                Object[] array = m2188c.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                objArr = (String[]) array;
            }
            while (true) {
                if (i2 < (objArr == null ? 0 : objArr.length)) {
                    if (objArr == null || (i = objArr[0]) == null) {
                        i = 0;
                    }
                    MoviesDetail moviesDetail = this.f23394e;
                    if (C7261l.m1867a(i, moviesDetail == null ? null : moviesDetail.getId())) {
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
        MoviesDetail moviesDetail2 = this.f23394e;
        if (moviesDetail2 == null) {
            return;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int i6 = z ? 1 : 0;
        moviesDetail2.setIs_like(i3);
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: A */
    public void mo6619A(int i) {
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: B */
    public void mo6618B(PromoLink promoLink) {
        C7261l.m1863e(promoLink, "promoLink");
        ApplicationC5344b.f22811h.m14593p(promoLink);
        C1482y.m20595c(ApplicationC5344b.f22811h.m14603f().getLink(), this.f13549b);
        C1483z.m20581e(this.f13549b, getString(R.string.copy_success));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", ApplicationC5344b.f22811h.m14603f().getLink());
        startActivity(Intent.createChooser(intent, "分享"));
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: G */
    public void mo6617G(List<? extends Movies> list) {
        SmartRefreshLayout smartRefreshLayout;
        C7261l.m1863e(list, "list");
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5120r();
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
            if (this.f23399j == 1) {
                MovieAdapter movieAdapter = this.f23395f;
                if (movieAdapter != null) {
                    movieAdapter.setNewData(list);
                }
            } else {
                MovieAdapter movieAdapter2 = this.f23395f;
                if (movieAdapter2 != null) {
                    movieAdapter2.addData((Collection) list);
                }
                MovieAdapter movieAdapter3 = this.f23395f;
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
        smartRefreshLayout.m5116v();
    }

    /* renamed from: R */
    public void m6645R() {
        C7786c.m177c().m164p(this);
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
        ((SmartRefreshLayout) view2).m5138M(this);
    }

    /* renamed from: X */
    public final void m6639X() {
        View view = getView();
        ((ImageView) (view == null ? null : view.findViewById(R$id.iv_favor))).setSelected(true);
    }

    /* renamed from: Y */
    public void m6638Y(C5503h c5503h) {
        C7261l.m1863e(c5503h, "presenter");
        this.f23400k = c5503h;
    }

    @Override // com.like.AbstractC5290d
    /* renamed from: e */
    public void mo6600e(LikeButton likeButton) {
        C7261l.m1863e(likeButton, "likeButton");
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(this.f13549b);
            likeButton.setLiked(Boolean.FALSE);
            return;
        }
        MoviesDetail moviesDetail = this.f23394e;
        boolean z = false;
        if (moviesDetail != null && moviesDetail.getUp_down() == 1) {
            z = true;
        }
        String str = null;
        if (!z) {
            C5503h c5503h = this.f23400k;
            if (c5503h != null) {
                MoviesDetail moviesDetail2 = this.f23394e;
                c5503h.m7051h(moviesDetail2 == null ? null : moviesDetail2.getId());
            }
        } else {
            C1483z.m20581e(this.f13549b, getString(R.string.already_liked));
        }
        MoviesDetail moviesDetail3 = this.f23394e;
        String url = moviesDetail3 == null ? null : moviesDetail3.getUrl();
        MoviesDetail moviesDetail4 = this.f23394e;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f23394e;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getId();
        }
        C1481x.m20599j("video_long_detail_like", url, title, str);
    }

    @Override // com.like.AbstractC5290d
    /* renamed from: o */
    public void mo6599o(LikeButton likeButton) {
        C7261l.m1863e(likeButton, "likeButton");
        likeButton.setLiked(Boolean.TRUE);
        C1483z.m20581e(this.f13549b, getString(R.string.already_liked));
        MoviesDetail moviesDetail = this.f23394e;
        String str = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f23394e;
        String title = moviesDetail2 == null ? null : moviesDetail2.getTitle();
        MoviesDetail moviesDetail3 = this.f23394e;
        if (moviesDetail3 != null) {
            str = moviesDetail3.getId();
        }
        C1481x.m20599j("video_long_detail_like_un", url, title, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            m6640W(intent);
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
        C7261l.m1863e(view, C6475am.f26137aE);
        if (!C3341f.m14558a()) {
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
            case R.id.iv_adv /* 2131362250 */:
                MoviesDetail moviesDetail2 = this.f23394e;
                if (moviesDetail2 == null) {
                    return;
                }
                if ((moviesDetail2 == null ? null : moviesDetail2.getMiddle_adv()) == null) {
                    return;
                }
                Activity activity = this.f13549b;
                MoviesDetail moviesDetail3 = this.f23394e;
                C5377i.m7513a(activity, moviesDetail3 == null ? null : moviesDetail3.getMiddle_adv());
                C1481x c1481x = C1481x.f6880a;
                MoviesDetail moviesDetail4 = this.f23394e;
                if (moviesDetail4 != null) {
                    advertisment = moviesDetail4.getMiddle_adv();
                }
                c1481x.m20601h("video_detail_fragment_ad", String.valueOf(advertisment));
                return;
            case R.id.iv_cache /* 2131362261 */:
            case R.id.tv_down /* 2131362882 */:
                C5533j c5533j = C5533j.f23194a;
                MoviesDetail moviesDetail5 = this.f23394e;
                if (!c5533j.m6992a(moviesDetail5 == null ? null : moviesDetail5.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    MoviesDetail moviesDetail6 = this.f23394e;
                    Integer valueOf = moviesDetail6 == null ? null : Integer.valueOf(moviesDetail6.getType());
                    if (valueOf != null && valueOf.intValue() == 2) {
                        MoviesDetail moviesDetail7 = this.f23394e;
                        if (moviesDetail7 != null && moviesDetail7.getIs_buy() == 1) {
                            z = true;
                        }
                        if (!z && !ApplicationC5344b.f22811h.m14599j()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("确认支付<font color='#FF940E'>");
                            MoviesDetail moviesDetail8 = this.f23394e;
                            sb.append((Object) (moviesDetail8 == null ? null : moviesDetail8.getPrice()));
                            sb.append("</font>元?");
                            final DialogC3342g dialogC3342g = new DialogC3342g(requireContext(), Html.fromHtml(sb.toString()));
                            dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.ui.fragment.m0
                                @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                                /* renamed from: a */
                                public final void mo5347a() {
                                    VideoDetailFragment.m6641V(dialogC3342g);
                                }
                            });
                            dialogC3342g.show();
                            MoviesDetail moviesDetail9 = this.f23394e;
                            url = moviesDetail9 != null ? null : moviesDetail9.getUrl();
                            MoviesDetail moviesDetail10 = this.f23394e;
                            title = moviesDetail10 != null ? null : moviesDetail10.getTitle();
                            moviesDetail = this.f23394e;
                            if (moviesDetail != null) {
                                str3 = moviesDetail.getId();
                            }
                            str = "video_long_detail_download";
                        }
                        m6651L();
                        MoviesDetail moviesDetail92 = this.f23394e;
                        if (moviesDetail92 != null) {
                        }
                        MoviesDetail moviesDetail102 = this.f23394e;
                        if (moviesDetail102 != null) {
                        }
                        moviesDetail = this.f23394e;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    } else {
                        if (((valueOf != null && valueOf.intValue() == 3) || (valueOf != null && valueOf.intValue() == 1)) && !ApplicationC5344b.f22811h.m14600i()) {
                            C5383m.m7426q(getContext());
                            MoviesDetail moviesDetail922 = this.f23394e;
                            if (moviesDetail922 != null) {
                            }
                            MoviesDetail moviesDetail1022 = this.f23394e;
                            if (moviesDetail1022 != null) {
                            }
                            moviesDetail = this.f23394e;
                            if (moviesDetail != null) {
                            }
                            str = "video_long_detail_download";
                        }
                        m6651L();
                        MoviesDetail moviesDetail9222 = this.f23394e;
                        if (moviesDetail9222 != null) {
                        }
                        MoviesDetail moviesDetail10222 = this.f23394e;
                        if (moviesDetail10222 != null) {
                        }
                        moviesDetail = this.f23394e;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    }
                    C1481x.m20599j(str, url, title, str3);
                    return;
                }
                C5377i.m7491w(this.f13549b);
                return;
            case R.id.iv_favor /* 2131362275 */:
            case R.id.tv_collect /* 2131362867 */:
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    MoviesDetail moviesDetail11 = this.f23394e;
                    if (moviesDetail11 != null && moviesDetail11.getIs_like() == 1) {
                        z = true;
                    }
                    if (z) {
                        startActivityForResult(new Intent(this.f13549b, MySheetFolderActivity.class), 2);
                    } else {
                        CreateSheetDialog createSheetDialog = this.f23398i;
                        if (createSheetDialog != null) {
                            createSheetDialog.show(getChildFragmentManager(), "sheetDialog");
                        }
                    }
                    MoviesDetail moviesDetail12 = this.f23394e;
                    url = moviesDetail12 == null ? null : moviesDetail12.getUrl();
                    MoviesDetail moviesDetail13 = this.f23394e;
                    title = moviesDetail13 == null ? null : moviesDetail13.getTitle();
                    MoviesDetail moviesDetail14 = this.f23394e;
                    if (moviesDetail14 != null) {
                        str3 = moviesDetail14.getId();
                    }
                    str = "video_long_detail_favorites";
                    C1481x.m20599j(str, url, title, str3);
                    return;
                }
                C5377i.m7491w(this.f13549b);
                return;
            case R.id.iv_share /* 2131362316 */:
            case R.id.tv_share /* 2131362957 */:
                C5503h c5503h = this.f23400k;
                if (c5503h != null) {
                    c5503h.m7052g();
                }
                MoviesDetail moviesDetail15 = this.f23394e;
                url = moviesDetail15 == null ? null : moviesDetail15.getUrl();
                MoviesDetail moviesDetail16 = this.f23394e;
                title = moviesDetail16 == null ? null : moviesDetail16.getTitle();
                MoviesDetail moviesDetail17 = this.f23394e;
                if (moviesDetail17 != null) {
                    str3 = moviesDetail17.getId();
                }
                str = "video_long_detail_share";
                C1481x.m20599j(str, url, title, str3);
                return;
            case R.id.ll_all /* 2131362356 */:
                if (this.f23396g) {
                    View view4 = getView();
                    if (view4 != null) {
                        view2 = view4.findViewById(R$id.iv_arrow);
                    }
                    ((ImageView) view2).setImageResource(R.drawable.arrow_down);
                    BtAdapter btAdapter = this.f23397h;
                    if (btAdapter != null) {
                        btAdapter.m7851b(false);
                    }
                } else {
                    View view5 = getView();
                    if (view5 != null) {
                        view3 = view5.findViewById(R$id.iv_arrow);
                    }
                    ((ImageView) view3).setImageResource(R.drawable.arrow_up);
                    BtAdapter btAdapter2 = this.f23397h;
                    if (btAdapter2 != null) {
                        btAdapter2.m7851b(true);
                    }
                }
                this.f23396g = !this.f23396g;
                return;
            case R.id.tv_change /* 2131362861 */:
                int i = this.f23399j + 1;
                this.f23399j = i;
                C5503h c5503h2 = this.f23400k;
                if (c5503h2 == null) {
                    return;
                }
                MoviesDetail moviesDetail18 = this.f23394e;
                if (moviesDetail18 != null) {
                    str2 = moviesDetail18.getId();
                }
                c5503h2.m7053f(i, str2, true);
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_video_detail, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @AbstractC7802m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        C7261l.m1863e(videoCacheEvent, "event");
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

    @AbstractC7802m
    public final void onVideoLikeEvent(VideoLikeEvent videoLikeEvent) {
        C7261l.m1863e(videoLikeEvent, "event");
        if (videoLikeEvent.getType() == 1) {
            View view = getView();
            View view2 = null;
            ((LikeButton) (view == null ? null : view.findViewById(R$id.iv_zan))).setLiked(Boolean.TRUE);
            String m20594d = C1482y.m20594d(videoLikeEvent.getUpNum());
            View view3 = getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.tv_view_num);
            }
            C1462i.m20662k(m20594d, (TextView) view2);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        this.f23394e = (MoviesDetail) requireArguments().getSerializable("detail");
        m6638Y(new C5503h(this));
        m6645R();
        m6649N();
    }

    @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
    /* renamed from: p */
    public void mo5098p(AbstractC6190f abstractC6190f) {
        C7261l.m1863e(abstractC6190f, "refreshLayout");
        int i = this.f23399j + 1;
        this.f23399j = i;
        C5503h c5503h = this.f23400k;
        if (c5503h == null) {
            return;
        }
        MoviesDetail moviesDetail = this.f23394e;
        c5503h.m7053f(i, moviesDetail == null ? null : moviesDetail.getId(), false);
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: s */
    public void mo6598s() {
        Activity activity;
        int i;
        MoviesDetail moviesDetail = this.f23394e;
        View view = null;
        Integer num = null;
        if (!(moviesDetail != null && moviesDetail.getUp_down() == 1)) {
            MoviesDetail moviesDetail2 = this.f23394e;
            if (moviesDetail2 != null) {
                moviesDetail2.setUp_down(1);
            }
            View view2 = getView();
            ((LikeButton) (view2 == null ? null : view2.findViewById(R$id.iv_zan))).setLiked(Boolean.TRUE);
            MoviesDetail moviesDetail3 = this.f23394e;
            if (moviesDetail3 != null) {
                Integer valueOf = moviesDetail3 == null ? null : Integer.valueOf(moviesDetail3.getUp_num() + 1);
                C7261l.m1865c(valueOf);
                moviesDetail3.setUp_num(valueOf.intValue());
            }
            MoviesDetail moviesDetail4 = this.f23394e;
            Integer valueOf2 = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getUp_num());
            C7261l.m1865c(valueOf2);
            String m20594d = C1482y.m20594d(valueOf2.intValue());
            View view3 = getView();
            C1462i.m20662k(m20594d, (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_view_num)));
            C7786c m177c = C7786c.m177c();
            MoviesDetail moviesDetail5 = this.f23394e;
            if (moviesDetail5 != null) {
                num = Integer.valueOf(moviesDetail5.getUp_num());
            }
            C7261l.m1865c(num);
            m177c.m168l(new VideoLikeEvent(num.intValue(), 0));
            activity = this.f13549b;
            i = R.string.like_success;
        } else {
            MoviesDetail moviesDetail6 = this.f23394e;
            if (moviesDetail6 != null) {
                moviesDetail6.setUp_down(0);
            }
            View view4 = getView();
            if (view4 != null) {
                view = view4.findViewById(R$id.iv_zan);
            }
            ((LikeButton) view).setLiked(Boolean.FALSE);
            activity = this.f13549b;
            i = R.string.unlike_success;
        }
        C1483z.m20581e(activity, getString(i));
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: u */
    public void mo6597u(CacheUrl cacheUrl) {
        C7261l.m1863e(cacheUrl, "cacheUrl");
        long m14381e = C3382g.m14381e(C1467m.m20649b());
        C1459g.f6860a.m20683a(C7261l.m1857k("availablesize:", Long.valueOf(m14381e)));
        String str = null;
        View view = null;
        if (m14381e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
            ToastUtils.m14501s("空间不足！！！", new Object[0]);
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.iv_cache);
            }
            ((ImageView) view).setEnabled(true);
            return;
        }
        C1483z.m20581e(this.f13549b, "已添加到下载队列");
        View view3 = getView();
        ((ImageView) (view3 == null ? null : view3.findViewById(R$id.iv_cache))).setEnabled(true);
        MoviesDetail moviesDetail = this.f23394e;
        if (moviesDetail != null) {
            moviesDetail.setIs_cache(1);
        }
        View view4 = getView();
        ((ImageView) (view4 == null ? null : view4.findViewById(R$id.iv_cache))).setImageResource(R.drawable.download_press);
        MoviesDetail moviesDetail2 = this.f23394e;
        long m7419c = C5386n.m7419c(moviesDetail2 == null ? null : moviesDetail2.getTitle(), cacheUrl.getUrl(), this.f13549b);
        C5391o c5391o = C5391o.f22903a;
        MoviesDetail moviesDetail3 = this.f23394e;
        String id = moviesDetail3 == null ? null : moviesDetail3.getId();
        String url = cacheUrl.getUrl();
        C7261l.m1864d(url, "cacheUrl.url");
        MoviesDetail moviesDetail4 = this.f23394e;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f23394e;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getCover();
        }
        c5391o.m7412b(id, url, title, str, "00:00:00", m7419c);
        C7786c.m177c().m168l(new VideoCacheEvent(1));
    }

    @Override // com.limit.cache.p341i.AbstractC5558d
    /* renamed from: z */
    public void mo6596z() {
    }
}
