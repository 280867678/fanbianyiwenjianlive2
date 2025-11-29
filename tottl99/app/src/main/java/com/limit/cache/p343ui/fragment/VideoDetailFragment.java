package com.limit.cache.p343ui.fragment;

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
import com.basics.frame.widget.C3323f;
import com.basics.frame.widget.DialogC3324g;
import com.blankj.utilcode.util.C3364g;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.load.p281q.p282d.C3762j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.AbstractC5265d;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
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
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p337d.C5361n;
import com.limit.cache.p337d.C5366o;
import com.limit.cache.p337d.C5377v;
import com.limit.cache.p340g.C5477h;
import com.limit.cache.p341h.C5507j;
import com.limit.cache.p342i.AbstractC5532d;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.limit.cache.p343ui.page.mine.MySheetFolderActivity;
import com.limit.cache.p343ui.widget.SmartPickVideo;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.shuyu.gsyvideoplayer.C6196c;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1449m;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p426c0.C7082f;
import p423f.p426c0.C7095p;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.cache.ui.fragment.VideoDetailFragment */
/* loaded from: classes.dex */
public final class VideoDetailFragment extends BaseFragment implements View.OnClickListener, AbstractC5265d, AbstractC5532d, AbstractC6174e {

    /* renamed from: c */
    public static final C5580a f21240c = new C5580a(null);

    /* renamed from: d */
    private static AbstractC7198a<C7118r> f21241d;

    /* renamed from: e */
    private MoviesDetail f21242e;

    /* renamed from: f */
    private MovieAdapter f21243f;

    /* renamed from: g */
    private boolean f21244g;

    /* renamed from: h */
    private BtAdapter f21245h;

    /* renamed from: i */
    private CreateSheetDialog f21246i;

    /* renamed from: j */
    private int f21247j = 1;

    /* renamed from: k */
    private C5477h f21248k;

    /* renamed from: com.limit.cache.ui.fragment.VideoDetailFragment$a */
    /* loaded from: classes.dex */
    public static final class C5580a {
        private C5580a() {
        }

        public /* synthetic */ C5580a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final VideoDetailFragment mo21281a(MoviesDetail moviesDetail, AbstractC7198a<C7118r> abstractC7198a) {
            C7234l.m30617e(abstractC7198a, "buyMovieInterface");
            VideoDetailFragment.f21241d = abstractC7198a;
            VideoDetailFragment videoDetailFragment = new VideoDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("detail", moviesDetail);
            videoDetailFragment.setArguments(bundle);
            return videoDetailFragment;
        }
    }

    /* renamed from: L */
    private final void m24908L() {
        C5366o c5366o = C5366o.f20750a;
        MoviesDetail moviesDetail = this.f21242e;
        View view = null;
        if (c5366o.mo20843c(moviesDetail == null ? null : moviesDetail.getId())) {
            C5352i.m23838p(this.f13543b);
            return;
        }
        C5477h c5477h = this.f21248k;
        if (c5477h == null) {
            return;
        }
        MoviesDetail moviesDetail2 = this.f21242e;
        String id = moviesDetail2 == null ? null : moviesDetail2.getId();
        Activity activity = this.f13543b;
        View view2 = getView();
        if (view2 != null) {
            view = view2.findViewById(R$id.iv_cache);
        }
        c5477h.mo21120b(id, activity, (ImageView) view);
    }

    /* renamed from: M */
    private final void m24909M() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13543b);
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.btList))).setLayoutManager(linearLayoutManager);
        MoviesDetail moviesDetail = this.f21242e;
        BtAdapter btAdapter = new BtAdapter(R.layout.item_bt_url, moviesDetail == null ? null : moviesDetail.getBts());
        this.f21245h = btAdapter;
        if (btAdapter != null) {
            btAdapter.openLoadAnimation();
        }
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.btList);
        }
        ((RecyclerView) view2).setAdapter(this.f21245h);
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
    private final void m24910N() {
        boolean z;
        boolean m30315m;
        MovieAdapter movieAdapter;
        MoviesDetail moviesDetail;
        C5477h c5477h;
        View view;
        View view2;
        View view3;
        View view4;
        List<MoviesBt> bts;
        List<MoviesPreview> hots;
        boolean m30315m2;
        MoviesDetail moviesDetail2 = this.f21242e;
        String str = null;
        Advertisment middle_adv = moviesDetail2 == null ? null : moviesDetail2.getMiddle_adv();
        Activity activity = this.f13543b;
        MoviesDetail moviesDetail3 = this.f21242e;
        this.f21246i = new CreateSheetDialog(activity, moviesDetail3 == null ? null : moviesDetail3.getId(), true);
        String restriction = middle_adv == null ? null : middle_adv.getRestriction();
        if (!ApplicationC5319b.f20658h.mo12206i()) {
            m30315m2 = C7095p.m30315m("4", restriction, true);
            if (m30315m2) {
                z = true;
                m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, restriction, true);
                if (!z || m30315m) {
                    if (!TextUtils.isEmpty(middle_adv != null ? null : middle_adv.getPic())) {
                        C1427c.C1428a c1428a = C1427c.f6839a;
                        View view5 = getView();
                        c1428a.mo6740d((ImageView) (view5 == null ? null : view5.findViewById(R$id.iv_adv)), middle_adv == null ? null : middle_adv.getPic(), new C3762j());
                    }
                }
                GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f13543b, 2);
                View view6 = getView();
                ((RecyclerView) (view6 != null ? null : view6.findViewById(R$id.rv_guess_like))).setLayoutManager(gridLayoutManager);
                View view7 = getView();
                ((RecyclerView) (view7 != null ? null : view7.findViewById(R$id.rv_guess_like))).setNestedScrollingEnabled(false);
                View view8 = getView();
                ((RecyclerView) (view8 != null ? null : view8.findViewById(R$id.rv_guess_like))).setHasFixedSize(true);
                this.f21243f = new MovieAdapter();
                View view9 = getView();
                ((RecyclerView) (view9 != null ? null : view9.findViewById(R$id.rv_guess_like))).setAdapter(this.f21243f);
                movieAdapter = this.f21243f;
                if (movieAdapter != null) {
                    movieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.l0
                        {
                            VideoDetailFragment.this = this;
                        }

                        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                        public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view10, int i) {
                            VideoDetailFragment.m24911O(VideoDetailFragment.this, baseQuickAdapter, view10, i);
                        }
                    });
                }
                moviesDetail = this.f21242e;
                if (moviesDetail != null) {
                    if (moviesDetail.getHots() != null) {
                        C7234l.m30616d(moviesDetail.getHots(), "it.hots");
                        if (!hots.isEmpty()) {
                            m24912P();
                            String title = moviesDetail.getTitle();
                            View view10 = getView();
                            C1444i.m7378k(title, (TextView) (view10 != null ? null : view10.findViewById(R$id.tv_title)));
                            String m7451d = C1464y.m7451d(moviesDetail.getUp_num());
                            View view11 = getView();
                            C1444i.m7378k(m7451d, (TextView) (view11 != null ? null : view11.findViewById(R$id.tv_view_num)));
                            String click_num_str = moviesDetail.getClick_num_str();
                            View view12 = getView();
                            C1444i.m7378k(click_num_str, (TextView) (view12 != null ? null : view12.findViewById(R$id.tv_all_viewcount)));
                            String m30623k = C7234l.m30623k(moviesDetail.getCreate_time(), "发布");
                            View view13 = getView();
                            C1444i.m7378k(m30623k, (TextView) (view13 != null ? null : view13.findViewById(R$id.tv_publish_time)));
                            if (TextUtils.isEmpty(moviesDetail.getNumber())) {
                                MoviesDetail moviesDetail4 = this.f21242e;
                                String m30623k2 = C7234l.m30623k("番号:", moviesDetail4 == null ? null : moviesDetail4.getNumber());
                                View view14 = getView();
                                C1444i.m7378k(m30623k2, (TextView) (view14 == null ? null : view14.findViewById(R$id.tv_serial)));
                            } else {
                                View view15 = getView();
                                ((TextView) (view15 == null ? null : view15.findViewById(R$id.tv_serial))).setVisibility(8);
                            }
                            View view16 = getView();
                            ((LikeButton) (view16 != null ? null : view16.findViewById(R$id.iv_zan))).setLiked(Boolean.valueOf(moviesDetail.getIs_like() != 1));
                            View view17 = getView();
                            ((ImageView) (view17 != null ? null : view17.findViewById(R$id.iv_favor))).setSelected(moviesDetail.getIs_folder() != 1);
                            C5507j c5507j = C5507j.f21042a;
                            String id = moviesDetail.getId();
                            C7234l.m30616d(id, "it.id");
                            String allow_download = moviesDetail.getAllow_download();
                            View view18 = getView();
                            ImageView imageView = (ImageView) (view18 != null ? null : view18.findViewById(R$id.iv_cache));
                            View view19 = getView();
                            c5507j.mo21155b(id, allow_download, imageView, (TextView) (view19 != null ? null : view19.findViewById(R$id.tv_down)));
                            if (moviesDetail.getBts() == null) {
                                C7234l.m30616d(moviesDetail.getBts(), "it.bts");
                                if (!bts.isEmpty()) {
                                    String m30623k3 = C7234l.m30623k(getString(R.string.all), Integer.valueOf(moviesDetail.getBts().size()));
                                    View view20 = getView();
                                    C1444i.m7378k(m30623k3, (TextView) (view20 == null ? null : view20.findViewById(R$id.tv_all_bts)));
                                    m24909M();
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
                    C1444i.m7378k(title2, (TextView) (view102 != null ? null : view102.findViewById(R$id.tv_title)));
                    String m7451d2 = C1464y.m7451d(moviesDetail.getUp_num());
                    View view112 = getView();
                    C1444i.m7378k(m7451d2, (TextView) (view112 != null ? null : view112.findViewById(R$id.tv_view_num)));
                    String click_num_str2 = moviesDetail.getClick_num_str();
                    View view122 = getView();
                    C1444i.m7378k(click_num_str2, (TextView) (view122 != null ? null : view122.findViewById(R$id.tv_all_viewcount)));
                    String m30623k4 = C7234l.m30623k(moviesDetail.getCreate_time(), "发布");
                    View view132 = getView();
                    C1444i.m7378k(m30623k4, (TextView) (view132 != null ? null : view132.findViewById(R$id.tv_publish_time)));
                    if (TextUtils.isEmpty(moviesDetail.getNumber())) {
                    }
                    View view162 = getView();
                    ((LikeButton) (view162 != null ? null : view162.findViewById(R$id.iv_zan))).setLiked(Boolean.valueOf(moviesDetail.getIs_like() != 1));
                    View view172 = getView();
                    ((ImageView) (view172 != null ? null : view172.findViewById(R$id.iv_favor))).setSelected(moviesDetail.getIs_folder() != 1);
                    C5507j c5507j2 = C5507j.f21042a;
                    String id2 = moviesDetail.getId();
                    C7234l.m30616d(id2, "it.id");
                    String allow_download2 = moviesDetail.getAllow_download();
                    View view182 = getView();
                    ImageView imageView2 = (ImageView) (view182 != null ? null : view182.findViewById(R$id.iv_cache));
                    View view192 = getView();
                    c5507j2.mo21155b(id2, allow_download2, imageView2, (TextView) (view192 != null ? null : view192.findViewById(R$id.tv_down)));
                    if (moviesDetail.getBts() == null) {
                    }
                    ((LinearLayout) view4).setVisibility(8);
                }
                c5477h = this.f21248k;
                if (c5477h != null) {
                    return;
                }
                int i = this.f21247j;
                MoviesDetail moviesDetail5 = this.f21242e;
                if (moviesDetail5 != null) {
                    str = moviesDetail5.getId();
                }
                c5477h.mo21124f(i, str, false);
                return;
            }
        }
        z = false;
        m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, restriction, true);
        if (!z) {
        }
        if (!TextUtils.isEmpty(middle_adv != null ? null : middle_adv.getPic())) {
        }
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(this.f13543b, 2);
        View view62 = getView();
        ((RecyclerView) (view62 != null ? null : view62.findViewById(R$id.rv_guess_like))).setLayoutManager(gridLayoutManager2);
        View view72 = getView();
        ((RecyclerView) (view72 != null ? null : view72.findViewById(R$id.rv_guess_like))).setNestedScrollingEnabled(false);
        View view82 = getView();
        ((RecyclerView) (view82 != null ? null : view82.findViewById(R$id.rv_guess_like))).setHasFixedSize(true);
        this.f21243f = new MovieAdapter();
        View view92 = getView();
        ((RecyclerView) (view92 != null ? null : view92.findViewById(R$id.rv_guess_like))).setAdapter(this.f21243f);
        movieAdapter = this.f21243f;
        if (movieAdapter != null) {
        }
        moviesDetail = this.f21242e;
        if (moviesDetail != null) {
        }
        c5477h = this.f21248k;
        if (c5477h != null) {
        }
    }

    /* renamed from: O */
    public static final void m24911O(VideoDetailFragment videoDetailFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item;
        C7234l.m30617e(videoDetailFragment, "this$0");
        Activity activity = videoDetailFragment.f13543b;
        Objects.requireNonNull(activity, "null cannot be cast to non-null type com.limit.cache.ui.page.main.MoviesDetailActivity");
        MoviesDetailActivity moviesDetailActivity = (MoviesDetailActivity) activity;
        C6196c.m26999v();
        MovieAdapter movieAdapter = videoDetailFragment.f21243f;
        String str = null;
        if (movieAdapter != null && (item = movieAdapter.getItem(i)) != null) {
            str = item.getId();
        }
        moviesDetailActivity.f21672P = C7234l.m30623k(str, "");
        ((SmartPickVideo) moviesDetailActivity.findViewById(R$id.video_player)).mo21926A();
        moviesDetailActivity.mo21464E1();
        moviesDetailActivity.f21671O = true;
        moviesDetailActivity.mo21466h1();
    }

    /* renamed from: P */
    private final void m24912P() {
        MoviesDetail moviesDetail = this.f21242e;
        View view = null;
        List<MoviesPreview> hots = moviesDetail == null ? null : moviesDetail.getHots();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f13543b, 0, false);
        View view2 = getView();
        ((RecyclerView) (view2 == null ? null : view2.findViewById(R$id.previewList))).setLayoutManager(linearLayoutManager);
        PreviewMovieAdapter previewMovieAdapter = new PreviewMovieAdapter(R.layout.item_preview_movie, hots);
        View view3 = getView();
        if (view3 != null) {
            view = view3.findViewById(R$id.previewList);
        }
        ((RecyclerView) view).setAdapter(previewMovieAdapter);
        previewMovieAdapter.setOnItemClickListener(C5660k0.f21464a);
    }

    /* renamed from: Q */
    public static final void m24913Q(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(baseQuickAdapter, "adapter");
        MoviesPreview moviesPreview = (MoviesPreview) baseQuickAdapter.getItem(i);
        C7759c.m32683c().mo26425l(new C5377v(moviesPreview == null ? null : moviesPreview.getHot_time()));
    }

    /* renamed from: V */
    public static final void m24917V(DialogC3324g dialogC3324g) {
        C7234l.m30617e(dialogC3324g, "$dialog");
        dialogC3324g.dismiss();
        AbstractC7198a<C7118r> abstractC7198a = f21241d;
        if (abstractC7198a != null) {
            abstractC7198a.mo21221b();
        } else {
            C7234l.m30629q("mBuyMovieInterface");
            throw null;
        }
    }

    /* renamed from: W */
    private final void m24918W(Intent intent) {
        List<String> mo24813c;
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
            if (str == null || (mo24813c = new C7082f(",").mo24813c(str, 0)) == null) {
                objArr = null;
            } else {
                Object[] array = mo24813c.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                objArr = (String[]) array;
            }
            while (true) {
                if (i2 < (objArr == null ? 0 : objArr.length)) {
                    if (objArr == null || (i = objArr[0]) == null) {
                        i = 0;
                    }
                    MoviesDetail moviesDetail = this.f21242e;
                    if (C7234l.m30613a(i, moviesDetail == null ? null : moviesDetail.getId())) {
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
        MoviesDetail moviesDetail2 = this.f21242e;
        if (moviesDetail2 == null) {
            return;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int i6 = z ? 1 : 0;
        moviesDetail2.setIs_like(i3);
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: A */
    public void mo21192A(int i) {
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: B */
    public void mo21193B(PromoLink promoLink) {
        C7234l.m30617e(promoLink, "promoLink");
        ApplicationC5319b.f20658h.mo12214p(promoLink);
        C1464y.m7450c(ApplicationC5319b.f20658h.mo12203f().getLink(), this.f13543b);
        C1465z.m7463e(this.f13543b, getString(R.string.copy_success));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", ApplicationC5319b.f20658h.mo12203f().getLink());
        startActivity(Intent.createChooser(intent, "分享"));
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: G */
    public void mo21194G(List<? extends Movies> list) {
        SmartRefreshLayout smartRefreshLayout;
        C7234l.m30617e(list, "list");
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22382r();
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
            if (this.f21247j == 1) {
                MovieAdapter movieAdapter = this.f21243f;
                if (movieAdapter != null) {
                    movieAdapter.setNewData(list);
                }
            } else {
                MovieAdapter movieAdapter2 = this.f21243f;
                if (movieAdapter2 != null) {
                    movieAdapter2.addData((Collection) list);
                }
                MovieAdapter movieAdapter3 = this.f21243f;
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
        smartRefreshLayout.mo22392v();
    }

    /* renamed from: R */
    public void mo21275R() {
        C7759c.m32683c().mo26426p(this);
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
        ((SmartRefreshLayout) view2).mo22354M(this);
    }

    /* renamed from: X */
    public final void mo21276X() {
        View view = getView();
        ((ImageView) (view == null ? null : view.findViewById(R$id.iv_favor))).setSelected(true);
    }

    /* renamed from: Y */
    public void mo21277Y(C5477h c5477h) {
        C7234l.m30617e(c5477h, "presenter");
        this.f21248k = c5477h;
    }

    @Override // com.like.AbstractC5265d
    /* renamed from: e */
    public void mo19218e(LikeButton likeButton) {
        C7234l.m30617e(likeButton, "likeButton");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(this.f13543b);
            likeButton.setLiked(Boolean.FALSE);
            return;
        }
        MoviesDetail moviesDetail = this.f21242e;
        boolean z = false;
        if (moviesDetail != null && moviesDetail.getUp_down() == 1) {
            z = true;
        }
        String str = null;
        if (!z) {
            C5477h c5477h = this.f21248k;
            if (c5477h != null) {
                MoviesDetail moviesDetail2 = this.f21242e;
                c5477h.mo21126h(moviesDetail2 == null ? null : moviesDetail2.getId());
            }
        } else {
            C1465z.m7463e(this.f13543b, getString(R.string.already_liked));
        }
        MoviesDetail moviesDetail3 = this.f21242e;
        String url = moviesDetail3 == null ? null : moviesDetail3.getUrl();
        MoviesDetail moviesDetail4 = this.f21242e;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f21242e;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getId();
        }
        C1463x.m7437j("video_long_detail_like", url, title, str);
    }

    @Override // com.like.AbstractC5265d
    /* renamed from: o */
    public void mo19219o(LikeButton likeButton) {
        C7234l.m30617e(likeButton, "likeButton");
        likeButton.setLiked(Boolean.TRUE);
        C1465z.m7463e(this.f13543b, getString(R.string.already_liked));
        MoviesDetail moviesDetail = this.f21242e;
        String str = null;
        String url = moviesDetail == null ? null : moviesDetail.getUrl();
        MoviesDetail moviesDetail2 = this.f21242e;
        String title = moviesDetail2 == null ? null : moviesDetail2.getTitle();
        MoviesDetail moviesDetail3 = this.f21242e;
        if (moviesDetail3 != null) {
            str = moviesDetail3.getId();
        }
        C1463x.m7437j("video_long_detail_like_un", url, title, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            m24918W(intent);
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
        C7234l.m30617e(view, C6448am.f23976aE);
        if (!C3323f.m15249a()) {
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
                MoviesDetail moviesDetail2 = this.f21242e;
                if (moviesDetail2 == null) {
                    return;
                }
                if ((moviesDetail2 == null ? null : moviesDetail2.getMiddle_adv()) == null) {
                    return;
                }
                Activity activity = this.f13543b;
                MoviesDetail moviesDetail3 = this.f21242e;
                C5352i.m23823a(activity, moviesDetail3 == null ? null : moviesDetail3.getMiddle_adv());
                C1463x c1463x = C1463x.f6874a;
                MoviesDetail moviesDetail4 = this.f21242e;
                if (moviesDetail4 != null) {
                    advertisment = moviesDetail4.getMiddle_adv();
                }
                c1463x.mo6791h("video_detail_fragment_ad", String.valueOf(advertisment));
                return;
            case R.id.iv_cache /* 2131362261 */:
            case R.id.tv_down /* 2131362882 */:
                C5507j c5507j = C5507j.f21042a;
                MoviesDetail moviesDetail5 = this.f21242e;
                if (!c5507j.mo21154a(moviesDetail5 == null ? null : moviesDetail5.getAllow_download())) {
                    return;
                }
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    MoviesDetail moviesDetail6 = this.f21242e;
                    Integer valueOf = moviesDetail6 == null ? null : Integer.valueOf(moviesDetail6.getType());
                    if (valueOf != null && valueOf.intValue() == 2) {
                        MoviesDetail moviesDetail7 = this.f21242e;
                        if (moviesDetail7 != null && moviesDetail7.getIs_buy() == 1) {
                            z = true;
                        }
                        if (!z && !ApplicationC5319b.f20658h.mo12207j()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("确认支付<font color='#FF940E'>");
                            MoviesDetail moviesDetail8 = this.f21242e;
                            sb.append((Object) (moviesDetail8 == null ? null : moviesDetail8.getPrice()));
                            sb.append("</font>元?");
                            final DialogC3324g dialogC3324g = new DialogC3324g(requireContext(), Html.fromHtml(sb.toString()));
                            dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.ui.fragment.m0
                                @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                                /* renamed from: a */
                                public final void mo12564a() {
                                    VideoDetailFragment.m24917V(dialogC3324g);
                                }
                            });
                            dialogC3324g.show();
                            MoviesDetail moviesDetail9 = this.f21242e;
                            url = moviesDetail9 != null ? null : moviesDetail9.getUrl();
                            MoviesDetail moviesDetail10 = this.f21242e;
                            title = moviesDetail10 != null ? null : moviesDetail10.getTitle();
                            moviesDetail = this.f21242e;
                            if (moviesDetail != null) {
                                str3 = moviesDetail.getId();
                            }
                            str = "video_long_detail_download";
                        }
                        m24908L();
                        MoviesDetail moviesDetail92 = this.f21242e;
                        if (moviesDetail92 != null) {
                        }
                        MoviesDetail moviesDetail102 = this.f21242e;
                        if (moviesDetail102 != null) {
                        }
                        moviesDetail = this.f21242e;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    } else {
                        if (((valueOf != null && valueOf.intValue() == 3) || (valueOf != null && valueOf.intValue() == 1)) && !ApplicationC5319b.f20658h.mo12206i()) {
                            C5358m.m23908q(getContext());
                            MoviesDetail moviesDetail922 = this.f21242e;
                            if (moviesDetail922 != null) {
                            }
                            MoviesDetail moviesDetail1022 = this.f21242e;
                            if (moviesDetail1022 != null) {
                            }
                            moviesDetail = this.f21242e;
                            if (moviesDetail != null) {
                            }
                            str = "video_long_detail_download";
                        }
                        m24908L();
                        MoviesDetail moviesDetail9222 = this.f21242e;
                        if (moviesDetail9222 != null) {
                        }
                        MoviesDetail moviesDetail10222 = this.f21242e;
                        if (moviesDetail10222 != null) {
                        }
                        moviesDetail = this.f21242e;
                        if (moviesDetail != null) {
                        }
                        str = "video_long_detail_download";
                    }
                    C1463x.m7437j(str, url, title, str3);
                    return;
                }
                C5352i.m23845w(this.f13543b);
                return;
            case R.id.iv_favor /* 2131362275 */:
            case R.id.tv_collect /* 2131362867 */:
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    MoviesDetail moviesDetail11 = this.f21242e;
                    if (moviesDetail11 != null && moviesDetail11.getIs_like() == 1) {
                        z = true;
                    }
                    if (z) {
                        startActivityForResult(new Intent(this.f13543b, MySheetFolderActivity.class), 2);
                    } else {
                        CreateSheetDialog createSheetDialog = this.f21246i;
                        if (createSheetDialog != null) {
                            createSheetDialog.show(getChildFragmentManager(), "sheetDialog");
                        }
                    }
                    MoviesDetail moviesDetail12 = this.f21242e;
                    url = moviesDetail12 == null ? null : moviesDetail12.getUrl();
                    MoviesDetail moviesDetail13 = this.f21242e;
                    title = moviesDetail13 == null ? null : moviesDetail13.getTitle();
                    MoviesDetail moviesDetail14 = this.f21242e;
                    if (moviesDetail14 != null) {
                        str3 = moviesDetail14.getId();
                    }
                    str = "video_long_detail_favorites";
                    C1463x.m7437j(str, url, title, str3);
                    return;
                }
                C5352i.m23845w(this.f13543b);
                return;
            case R.id.iv_share /* 2131362316 */:
            case R.id.tv_share /* 2131362958 */:
                C5477h c5477h = this.f21248k;
                if (c5477h != null) {
                    c5477h.mo21125g();
                }
                MoviesDetail moviesDetail15 = this.f21242e;
                url = moviesDetail15 == null ? null : moviesDetail15.getUrl();
                MoviesDetail moviesDetail16 = this.f21242e;
                title = moviesDetail16 == null ? null : moviesDetail16.getTitle();
                MoviesDetail moviesDetail17 = this.f21242e;
                if (moviesDetail17 != null) {
                    str3 = moviesDetail17.getId();
                }
                str = "video_long_detail_share";
                C1463x.m7437j(str, url, title, str3);
                return;
            case R.id.ll_all /* 2131362356 */:
                if (this.f21244g) {
                    View view4 = getView();
                    if (view4 != null) {
                        view2 = view4.findViewById(R$id.iv_arrow);
                    }
                    ((ImageView) view2).setImageResource(R.drawable.arrow_down);
                    BtAdapter btAdapter = this.f21245h;
                    if (btAdapter != null) {
                        btAdapter.mo19229b(false);
                    }
                } else {
                    View view5 = getView();
                    if (view5 != null) {
                        view3 = view5.findViewById(R$id.iv_arrow);
                    }
                    ((ImageView) view3).setImageResource(R.drawable.arrow_up);
                    BtAdapter btAdapter2 = this.f21245h;
                    if (btAdapter2 != null) {
                        btAdapter2.mo19229b(true);
                    }
                }
                this.f21244g = !this.f21244g;
                return;
            case R.id.tv_change /* 2131362861 */:
                int i = this.f21247j + 1;
                this.f21247j = i;
                C5477h c5477h2 = this.f21248k;
                if (c5477h2 == null) {
                    return;
                }
                MoviesDetail moviesDetail18 = this.f21242e;
                if (moviesDetail18 != null) {
                    str2 = moviesDetail18.getId();
                }
                c5477h2.mo21124f(i, str2, true);
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_video_detail, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @AbstractC7775m
    public final void onVideoCacheEvent(VideoCacheEvent videoCacheEvent) {
        C7234l.m30617e(videoCacheEvent, "event");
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

    @AbstractC7775m
    public final void onVideoLikeEvent(VideoLikeEvent videoLikeEvent) {
        C7234l.m30617e(videoLikeEvent, "event");
        if (videoLikeEvent.getType() == 1) {
            View view = getView();
            View view2 = null;
            ((LikeButton) (view == null ? null : view.findViewById(R$id.iv_zan))).setLiked(Boolean.TRUE);
            String m7451d = C1464y.m7451d(videoLikeEvent.getUpNum());
            View view3 = getView();
            if (view3 != null) {
                view2 = view3.findViewById(R$id.tv_view_num);
            }
            C1444i.m7378k(m7451d, (TextView) view2);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        this.f21242e = (MoviesDetail) requireArguments().getSerializable("detail");
        mo21277Y(new C5477h(this));
        mo21275R();
        m24910N();
    }

    @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
    /* renamed from: p */
    public void mo20881p(AbstractC6163f abstractC6163f) {
        C7234l.m30617e(abstractC6163f, "refreshLayout");
        int i = this.f21247j + 1;
        this.f21247j = i;
        C5477h c5477h = this.f21248k;
        if (c5477h == null) {
            return;
        }
        MoviesDetail moviesDetail = this.f21242e;
        c5477h.mo21124f(i, moviesDetail == null ? null : moviesDetail.getId(), false);
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: s */
    public void mo21195s() {
        Activity activity;
        int i;
        MoviesDetail moviesDetail = this.f21242e;
        View view = null;
        Integer num = null;
        if (!(moviesDetail != null && moviesDetail.getUp_down() == 1)) {
            MoviesDetail moviesDetail2 = this.f21242e;
            if (moviesDetail2 != null) {
                moviesDetail2.setUp_down(1);
            }
            View view2 = getView();
            ((LikeButton) (view2 == null ? null : view2.findViewById(R$id.iv_zan))).setLiked(Boolean.TRUE);
            MoviesDetail moviesDetail3 = this.f21242e;
            if (moviesDetail3 != null) {
                Integer valueOf = moviesDetail3 == null ? null : Integer.valueOf(moviesDetail3.getUp_num() + 1);
                C7234l.m30615c(valueOf);
                moviesDetail3.setUp_num(valueOf.intValue());
            }
            MoviesDetail moviesDetail4 = this.f21242e;
            Integer valueOf2 = moviesDetail4 == null ? null : Integer.valueOf(moviesDetail4.getUp_num());
            C7234l.m30615c(valueOf2);
            String m7451d = C1464y.m7451d(valueOf2.intValue());
            View view3 = getView();
            C1444i.m7378k(m7451d, (TextView) (view3 == null ? null : view3.findViewById(R$id.tv_view_num)));
            C7759c m32683c = C7759c.m32683c();
            MoviesDetail moviesDetail5 = this.f21242e;
            if (moviesDetail5 != null) {
                num = Integer.valueOf(moviesDetail5.getUp_num());
            }
            C7234l.m30615c(num);
            m32683c.mo26425l(new VideoLikeEvent(num.intValue(), 0));
            activity = this.f13543b;
            i = R.string.like_success;
        } else {
            MoviesDetail moviesDetail6 = this.f21242e;
            if (moviesDetail6 != null) {
                moviesDetail6.setUp_down(0);
            }
            View view4 = getView();
            if (view4 != null) {
                view = view4.findViewById(R$id.iv_zan);
            }
            ((LikeButton) view).setLiked(Boolean.FALSE);
            activity = this.f13543b;
            i = R.string.unlike_success;
        }
        C1465z.m7463e(activity, getString(i));
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: u */
    public void mo21196u(CacheUrl cacheUrl) {
        C7234l.m30617e(cacheUrl, "cacheUrl");
        long m15443e = C3364g.m15443e(C1449m.m7391b());
        C1441g.f6854a.mo6765a(C7234l.m30623k("availablesize:", Long.valueOf(m15443e)));
        String str = null;
        View view = null;
        if (m15443e < IjkMediaMeta.AV_CH_STEREO_RIGHT) {
            ToastUtils.m15311s("空间不足！！！", new Object[0]);
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.iv_cache);
            }
            ((ImageView) view).setEnabled(true);
            return;
        }
        C1465z.m7463e(this.f13543b, "已添加到下载队列");
        View view3 = getView();
        ((ImageView) (view3 == null ? null : view3.findViewById(R$id.iv_cache))).setEnabled(true);
        MoviesDetail moviesDetail = this.f21242e;
        if (moviesDetail != null) {
            moviesDetail.setIs_cache(1);
        }
        View view4 = getView();
        ((ImageView) (view4 == null ? null : view4.findViewById(R$id.iv_cache))).setImageResource(R.drawable.download_press);
        MoviesDetail moviesDetail2 = this.f21242e;
        long m23918c = C5361n.m23918c(moviesDetail2 == null ? null : moviesDetail2.getTitle(), cacheUrl.getUrl(), this.f13543b);
        C5366o c5366o = C5366o.f20750a;
        MoviesDetail moviesDetail3 = this.f21242e;
        String id = moviesDetail3 == null ? null : moviesDetail3.getId();
        String url = cacheUrl.getUrl();
        C7234l.m30616d(url, "cacheUrl.url");
        MoviesDetail moviesDetail4 = this.f21242e;
        String title = moviesDetail4 == null ? null : moviesDetail4.getTitle();
        MoviesDetail moviesDetail5 = this.f21242e;
        if (moviesDetail5 != null) {
            str = moviesDetail5.getCover();
        }
        c5366o.mo20842b(id, url, title, str, "00:00:00", m23918c);
        C7759c.m32683c().mo26425l(new VideoCacheEvent(1));
    }

    @Override // com.limit.cache.p342i.AbstractC5532d
    /* renamed from: z */
    public void mo21197z() {
    }
}
