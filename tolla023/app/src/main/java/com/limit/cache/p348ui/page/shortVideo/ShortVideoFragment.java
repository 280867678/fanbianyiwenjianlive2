package com.limit.cache.p348ui.page.shortVideo;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.activity.SingleFragmentActivity;
import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.ShortVideoHomeEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.VideoLocalBean;
import com.basics.frame.widget.C3412i;
import com.bumptech.glide.load.p285q.p286d.C3876r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ShortVideoAdapter;
import com.limit.cache.bean.VideoPauseEvent;
import com.limit.cache.dialog.ShortVideoCommentDialog;
import com.limit.cache.dialog.VipPayTipsDialog;
import com.limit.cache.p341d.AbstractC5464b0;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p343f.C5584d;
import com.limit.cache.p346h.C5662g0;
import com.limit.cache.p346h.C5671m;
import com.limit.cache.p346h.C5677p;
import com.limit.cache.p346h.C5683v;
import com.limit.cache.p348ui.fragment.ImmersionFragment;
import com.limit.cache.p348ui.page.main.MainActivity;
import com.limit.cache.p348ui.page.shortVideo.ShortVideoFragment;
import com.limit.cache.p348ui.widget.AbstractC6485g;
import com.limit.cache.p348ui.widget.CustomGSYVideoPlayer;
import com.limit.cache.p348ui.widget.MarqueeView;
import com.limit.cache.p348ui.widget.ViewPagerLayoutManager;
import com.limit.shortvideo.p352dc.ActionStatus;
import com.limit.shortvideo.p352dc.FansEvent;
import com.limit.shortvideo.p352dc.LikeVideo;
import com.limit.shortvideo.p352dc.PersonFollowEvent;
import com.limit.shortvideo.p352dc.ShortVideoIsPlay;
import com.limit.shortvideo.p352dc.ShortVideoShare;
import com.limit.shortvideo.p352dc.UpLoadConfig;
import com.limit.shortvideo.p352dc.UpLoadLimit;
import com.limit.shortvideo.p352dc.VideoInfo;
import com.limit.shortvideo.p352dc.VideoShortAd;
import com.limit.shortvideo.p352dc.VideoShortAdItem;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.shuyu.gsyvideoplayer.C6565c;
import com.shuyu.gsyvideoplayer.p363m.C6580b;
import com.shuyu.gsyvideoplayer.p365o.C6596e;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import me.bakumon.library.view.BulletinView;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1452a;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p092k.C1461a;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.AbstractC3184e;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.p429c0.C7455i;
import p426f.p429c0.C7464p;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@Route(path = "/app/ShortVideoFragment")
/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment */
/* loaded from: classes.dex */
public final class ShortVideoFragment extends ImmersionFragment implements BaseQuickAdapter.OnItemChildClickListener, AbstractC5464b0 {

    /* renamed from: d */
    public static final C6354a f24979d = new C6354a(null);

    /* renamed from: e */
    private View f24980e;

    /* renamed from: f */
    private int f24981f;

    /* renamed from: g */
    private ViewPagerLayoutManager f24982g;

    /* renamed from: h */
    private ShortVideoAdapter f24983h;

    /* renamed from: i */
    private ShortVideoCommentDialog f24984i;

    /* renamed from: j */
    private int f24985j;

    /* renamed from: k */
    private int f24986k;

    /* renamed from: m */
    private boolean f24988m;

    /* renamed from: o */
    private IjkExo2MediaPlayer f24990o;

    /* renamed from: l */
    private Boolean f24987l = Boolean.TRUE;

    /* renamed from: n */
    private int f24989n = 1;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C6354a {
        private C6354a() {
        }

        public /* synthetic */ C6354a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C6355b extends AbstractC3183d<ShortVideoIsPlay> {

        /* renamed from: d */
        final /* synthetic */ CustomGSYVideoPlayer f24991d;

        /* renamed from: e */
        final /* synthetic */ ShortVideoFragment f24992e;

        /* renamed from: f */
        final /* synthetic */ ShortVideoBean f24993f;

        /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C6356a implements VipPayTipsDialog.AbstractC5533b {

            /* renamed from: a */
            final /* synthetic */ ShortVideoFragment f24994a;

            C6356a(ShortVideoFragment shortVideoFragment) {
                this.f24994a = shortVideoFragment;
            }

            @Override // com.limit.cache.dialog.VipPayTipsDialog.AbstractC5533b
            /* renamed from: a */
            public void mo5711a() {
                C5477j.m8330M(this.f24994a.getContext());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6355b(CustomGSYVideoPlayer customGSYVideoPlayer, ShortVideoFragment shortVideoFragment, ShortVideoBean shortVideoBean, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f24991d = customGSYVideoPlayer;
            this.f24992e = shortVideoFragment;
            this.f24993f = shortVideoBean;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            Auth m15544b;
            String m2281f;
            C7603l.m1980e(str, "msg");
            this.f24991d.release();
            this.f24991d.setVideoEnable(false);
            StringBuilder sb = new StringBuilder();
            sb.append("短视频播放错误，接口报错：");
            sb.append((Object) C5479l.m8254h());
            sb.append("/api/movie/addPlay,参数id=");
            sb.append(this.f24992e.getId());
            sb.append("  msg=+");
            sb.append(str);
            sb.append(" userId=+");
            ApplicationC3387b applicationC3387b = ApplicationC3387b.f13696a;
            String str2 = null;
            sb.append((Object) ((applicationC3387b == null || (m15544b = applicationC3387b.m15544b()) == null) ? null : m15544b.getUser_id()));
            m2281f = C7455i.m2281f(sb.toString());
            C1498z c1498z = C1498z.f6887a;
            ShortVideoBean shortVideoBean = this.f24993f;
            String video_path = shortVideoBean == null ? null : shortVideoBean.getVideo_path();
            ShortVideoBean shortVideoBean2 = this.f24993f;
            if (shortVideoBean2 != null) {
                str2 = shortVideoBean2.getVideo_name();
            }
            c1498z.m21612i("key_long_interface_error", video_path, C7603l.m1974k(str2, m2281f));
            ApplicationC3387b applicationC3387b2 = ApplicationC3387b.f13696a;
            C7603l.m1981d(applicationC3387b2, "appContext");
            c1498z.m21615f(applicationC3387b2, m2281f);
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(ShortVideoIsPlay shortVideoIsPlay) {
            C7603l.m1980e(shortVideoIsPlay, C6817am.f26898aH);
            boolean z = false;
            if (shortVideoIsPlay.getVideoNum() == 0) {
                this.f24991d.release();
                this.f24991d.setVideoEnable(false);
                ShortVideoFragment shortVideoFragment = this.f24992e;
                C5484n.m8217r(shortVideoFragment.f13691b, new C6356a(shortVideoFragment));
            } else {
                ShortVideoBean shortVideoBean = this.f24993f;
                if (shortVideoBean != null) {
                    shortVideoBean.setNotAddPlay(true);
                }
            }
            if (shortVideoIsPlay.is_comment() == 1) {
                z = true;
            }
            C1452a.f6837i = z;
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C6357c extends AbstractC3183d<ActionStatus> {

        /* renamed from: e */
        final /* synthetic */ ShortVideoBean f24996e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6357c(ShortVideoBean shortVideoBean, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            ShortVideoFragment.this = r1;
            this.f24996e = shortVideoBean;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(ActionStatus actionStatus) {
            C7603l.m1980e(actionStatus, "status");
            ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            ShortVideoBean shortVideoBean = this.f24996e;
            shortVideoFragment.m5755L0(shortVideoBean == null ? null : shortVideoBean.getUser_id(), actionStatus.getStatus());
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C6358d extends AbstractC3183d<ShortVideoShare> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6358d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            ShortVideoFragment.this = r1;
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(ShortVideoShare shortVideoShare) {
            C7603l.m1980e(shortVideoShare, C6817am.f26898aH);
            C1465a0.m21729b(shortVideoShare.getShare_desc() + ' ' + shortVideoShare.getShare_describe(), ShortVideoFragment.this.f13691b);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$e */
    /* loaded from: classes.dex */
    public static final class C6359e extends AbstractC3183d<VideoShortAd> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6359e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(VideoShortAd videoShortAd) {
            List<VideoShortAdItem> list;
            boolean m2271m;
            View view;
            int i;
            boolean m2271m2;
            boolean m2271m3;
            boolean m2271m4;
            if (videoShortAd == null || (list = videoShortAd.getList()) == null) {
                return;
            }
            ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            for (VideoShortAdItem videoShortAdItem : list) {
                m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, videoShortAdItem.getPlace(), true);
                View view2 = null;
                if (m2271m) {
                    view = shortVideoFragment.getView();
                    if (view != null) {
                        i = R$id.ivAdShortTop2;
                        view2 = view.findViewById(i);
                    }
                    shortVideoFragment.m5751O0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                } else {
                    m2271m2 = C7464p.m2271m("2", videoShortAdItem.getPlace(), true);
                    if (m2271m2) {
                        view = shortVideoFragment.getView();
                        if (view != null) {
                            i = R$id.ivAdShortTop3;
                            view2 = view.findViewById(i);
                        }
                        shortVideoFragment.m5751O0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                    } else {
                        m2271m3 = C7464p.m2271m("3", videoShortAdItem.getPlace(), true);
                        if (m2271m3) {
                            view = shortVideoFragment.getView();
                            if (view != null) {
                                i = R$id.ivAdShortTop1;
                                view2 = view.findViewById(i);
                            }
                            shortVideoFragment.m5751O0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                        } else {
                            m2271m4 = C7464p.m2271m("4", videoShortAdItem.getPlace(), true);
                            if (m2271m4) {
                                view = shortVideoFragment.getView();
                                if (view != null) {
                                    i = R$id.ivAdShortRight;
                                    view2 = view.findViewById(i);
                                }
                                shortVideoFragment.m5751O0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$f */
    /* loaded from: classes.dex */
    public static final class C6360f extends AbstractC3183d<VideoInfo> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6360f(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
        }

        /* renamed from: j */
        public static final void m5706j(ShortVideoFragment shortVideoFragment, View view) {
            C7603l.m1980e(shortVideoFragment, "this$0");
            shortVideoFragment.f24989n = 1;
            shortVideoFragment.m5726m0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            View emptyView;
            LinearLayout linearLayout;
            ShortVideoFragment.this.f24988m = false;
            View view = ShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            View view3 = ShortVideoFragment.this.getView();
            ((ProgressBar) (view3 == null ? null : view3.findViewById(R$id.progressBar))).setVisibility(8);
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24983h;
            if (shortVideoAdapter != null) {
                View view4 = ShortVideoFragment.this.getView();
                if (view4 != null) {
                    view2 = view4.findViewById(R$id.recyclerView);
                }
                shortVideoAdapter.setEmptyView(R.layout.layout_empty2, (ViewGroup) view2);
            }
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f24983h;
            if (shortVideoAdapter2 == null || (emptyView = shortVideoAdapter2.getEmptyView()) == null || (linearLayout = (LinearLayout) emptyView.findViewById(R.id.ll_error)) == null) {
                return;
            }
            final ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ShortVideoFragment.C6360f.m5706j(shortVideoFragment, view5);
                }
            });
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: k */
        public void mo5611g(VideoInfo videoInfo) {
            C7603l.m1980e(videoInfo, "info");
            ShortVideoFragment.this.f24988m = false;
            ShortVideoFragment.this.m5757J0(videoInfo.getVideo());
            View view = ShortVideoFragment.this.getView();
            View view2 = null;
            ((ProgressBar) (view == null ? null : view.findViewById(R$id.progressBar))).setVisibility(8);
            List<ShortVideoBean> video = videoInfo.getVideo();
            View view3 = ShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5242w();
            }
            if (ShortVideoFragment.this.f24989n != 1) {
                ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24983h;
                if (shortVideoAdapter == null) {
                    return;
                }
                shortVideoAdapter.addData((Collection) video);
                return;
            }
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f24983h;
            if (shortVideoAdapter2 != null) {
                shortVideoAdapter2.setNewData(video);
            }
            if (video.isEmpty()) {
                View view4 = ShortVideoFragment.this.getView();
                if (view4 != null) {
                    view2 = view4.findViewById(R$id.emptyView);
                }
                view2.setVisibility(0);
                return;
            }
            View view5 = ShortVideoFragment.this.getView();
            if (view5 != null) {
                view2 = view5.findViewById(R$id.emptyView);
            }
            view2.setVisibility(8);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$g */
    /* loaded from: classes.dex */
    public static final class C6361g implements AbstractC6485g {
        C6361g() {
            ShortVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p348ui.widget.AbstractC6485g
        /* renamed from: a */
        public void mo5311a(boolean z, int i) {
            int i2 = !z ? 1 : 0;
            if (ShortVideoFragment.this.f24986k + 1 != i) {
                C1474g.C1475a c1475a = C1474g.f6864a;
                c1475a.m21702c("ShortVideoFragment", "释放位置:" + i + " 下一页:" + z);
                ShortVideoFragment.this.m5754M0(i2);
            }
        }

        @Override // com.limit.cache.p348ui.widget.AbstractC6485g
        /* renamed from: b */
        public void mo5310b() {
            C1474g.f6864a.m21702c("ShortVideoFragment", "onInitComplete");
            if (C7603l.m1984a(ShortVideoFragment.this.f24987l, Boolean.TRUE)) {
                ShortVideoFragment.this.m5760G0(0);
            }
        }

        @Override // com.limit.cache.p348ui.widget.AbstractC6485g
        /* renamed from: c */
        public void mo5309c(int i, boolean z, boolean z2) {
            Integer valueOf;
            C1474g.C1475a c1475a = C1474g.f6864a;
            c1475a.m21702c("ShortVideoFragment", "选中位置:" + i + "  是否是滑动到底部:" + z + "   是否是滑动到顶部" + z2);
            ShortVideoFragment.this.f24986k = i;
            if (C7603l.m1984a(ShortVideoFragment.this.f24987l, Boolean.TRUE)) {
                ShortVideoFragment.this.m5760G0(i);
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer = ShortVideoFragment.this.f24990o;
            if (ijkExo2MediaPlayer != null) {
                ijkExo2MediaPlayer.release();
            }
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24983h;
            C7603l.m1982c(shortVideoAdapter == null ? null : Integer.valueOf(shortVideoAdapter.getItemCount()));
            if (i == valueOf.intValue() - 10 && !ShortVideoFragment.this.f24988m) {
                c1475a.m21702c("ShortVideoFragment", "加载下一页数据");
            } else if (!z || ShortVideoFragment.this.f24988m) {
                return;
            }
            ShortVideoFragment.this.f24989n++;
            ShortVideoFragment.this.f24988m = true;
            ShortVideoFragment.this.m5726m0();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$h */
    /* loaded from: classes.dex */
    public static final class C6362h extends AbstractC3183d<LikeVideo> {

        /* renamed from: e */
        final /* synthetic */ ShortVideoBean f25002e;

        /* renamed from: f */
        final /* synthetic */ int f25003f;

        /* renamed from: g */
        final /* synthetic */ LikeButton f25004g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6362h(ShortVideoBean shortVideoBean, int i, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
            this.f25002e = shortVideoBean;
            this.f25003f = i;
            this.f25004g = likeButton;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            ShortVideoBean item;
            ClickNum clickNum;
            C7603l.m1980e(str, "msg");
            super.mo5613e(str);
            ClickNum clickNum2 = this.f25002e.getClickNum();
            boolean z = false;
            if (clickNum2 != null) {
                ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24983h;
                clickNum2.setLike((shortVideoAdapter == null || (item = shortVideoAdapter.getItem(ShortVideoFragment.this.f24986k)) == null || (clickNum = item.getClickNum()) == null) ? 0 : clickNum.getLike());
            }
            LikeButton likeButton = this.f25004g;
            if (ShortVideoFragment.this.f24981f != 1) {
                z = true;
            }
            likeButton.setLiked(Boolean.valueOf(z));
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(LikeVideo likeVideo) {
            ClickNum clickNum;
            int like;
            C7603l.m1980e(likeVideo, C6817am.f26898aH);
            if (ShortVideoFragment.this.f24981f == 1) {
                this.f25002e.set_like(1);
                clickNum = this.f25002e.getClickNum();
                if (clickNum != null) {
                    String.valueOf(clickNum.getLike() + 1);
                    if (clickNum.getLike() >= 0) {
                        like = clickNum.getLike() + 1;
                        clickNum.setLike(like);
                    }
                }
            } else {
                this.f25002e.set_like(0);
                clickNum = this.f25002e.getClickNum();
                if (clickNum != null && clickNum.getLike() > 0) {
                    like = clickNum.getLike() - 1;
                    clickNum.setLike(like);
                }
            }
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24983h;
            if (shortVideoAdapter != null) {
                shortVideoAdapter.notifyItemChanged(this.f25003f, 1);
            }
            if (ShortVideoFragment.this.getActivity() instanceof SingleFragmentActivity) {
                C8162c m177c = C8162c.m177c();
                String video_id = this.f25002e.getVideo_id();
                ClickNum clickNum2 = this.f25002e.getClickNum();
                Integer num = null;
                Integer valueOf = clickNum2 == null ? null : Integer.valueOf(clickNum2.getLike());
                C7603l.m1982c(valueOf);
                int intValue = valueOf.intValue();
                ClickNum clickNum3 = this.f25002e.getClickNum();
                if (clickNum3 != null) {
                    num = Integer.valueOf(clickNum3.getComment());
                }
                C7603l.m1982c(num);
                m177c.m168l(new ShortVideoHomeEvent(video_id, intValue, num.intValue(), this.f25002e.is_like()));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$i */
    /* loaded from: classes.dex */
    public static final class C6363i extends C6580b {

        /* renamed from: b */
        final /* synthetic */ int f25006b;

        C6363i(int i) {
            ShortVideoFragment.this = r1;
            this.f25006b = i;
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: M */
        public void mo5124M(String str, Object... objArr) {
            ShortVideoBean item;
            ShortVideoBean item2;
            List<ShortVideoBean> data;
            C7603l.m1980e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7603l.m1980e(objArr, "objects");
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24983h;
            String str2 = null;
            C5479l.m8263O((shortVideoAdapter == null || (item = shortVideoAdapter.getItem(this.f25006b)) == null) ? null : item.getVideo_id());
            int i = this.f25006b;
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f24983h;
            int i2 = 0;
            if (shortVideoAdapter2 != null && (data = shortVideoAdapter2.getData()) != null) {
                i2 = data.size() - 1;
            }
            if (i < i2) {
                ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
                ShortVideoAdapter shortVideoAdapter3 = shortVideoFragment.f24983h;
                if (shortVideoAdapter3 != null && (item2 = shortVideoAdapter3.getItem(this.f25006b + 1)) != null) {
                    str2 = item2.getVideo_path();
                }
                shortVideoFragment.m5759H0(str2);
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p363m.C6580b, com.shuyu.gsyvideoplayer.p363m.AbstractC6587i
        /* renamed from: r */
        public void mo5106r(String str, Object... objArr) {
            ShortVideoBean item;
            ShortVideoBean item2;
            C7603l.m1980e(objArr, "objects");
            super.mo5106r(str, Arrays.copyOf(objArr, objArr.length));
            C1498z c1498z = C1498z.f6887a;
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24983h;
            String str2 = null;
            String video_path = (shortVideoAdapter == null || (item = shortVideoAdapter.getItem(this.f25006b)) == null) ? null : item.getVideo_path();
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f24983h;
            if (shortVideoAdapter2 != null && (item2 = shortVideoAdapter2.getItem(this.f25006b)) != null) {
                str2 = item2.getVideo_name();
            }
            c1498z.m21612i("key_short_play_error", video_path, str2);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$j */
    /* loaded from: classes.dex */
    public static final class C6364j extends AbstractC3183d<UpLoadLimit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6364j(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            C7603l.m1980e(str, "msg");
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(UpLoadLimit upLoadLimit) {
            C5479l.f23177a.m8267K(upLoadLimit);
            ShortVideoFragment.this.m5747Q0(upLoadLimit);
        }
    }

    /* renamed from: F0 */
    private final void m5761F0(ShortVideoBean shortVideoBean, LikeButton likeButton, int i) {
        C3182c.m15947d().m15933f(shortVideoBean.getVideo_id()).m2583k(C1493w.m21633g(this)).mo2505d(new C6362h(shortVideoBean, i, likeButton, getActivity()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
        return;
     */
    /* renamed from: G0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5760G0(int i) {
        try {
            View view = getView();
            String str = null;
            RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
            boolean z = false;
            View childAt = recyclerView == null ? null : recyclerView.getChildAt(0);
            CustomGSYVideoPlayer customGSYVideoPlayer = childAt == null ? null : (CustomGSYVideoPlayer) childAt.findViewById(R.id.video_player);
            C7603l.m1982c(customGSYVideoPlayer);
            if (customGSYVideoPlayer.isInPlayingState()) {
                return;
            }
            if (!customGSYVideoPlayer.m5411b() && !ApplicationC5437b.f23061h.m15537i()) {
                customGSYVideoPlayer.release();
                C5484n.m8218q(getContext());
                return;
            }
            customGSYVideoPlayer.startPlayLogic();
            ShortVideoAdapter shortVideoAdapter = this.f24983h;
            ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
            String video_path = item == null ? null : item.getVideo_path();
            String video_name = item == null ? null : item.getVideo_name();
            if (item != null) {
                str = item.getVideo_id();
            }
            C1498z.m21611j("video_short", video_path, video_name, str);
            if (item != null && item.isNotAddPlay()) {
                z = true;
            }
            m5731h0(customGSYVideoPlayer, item);
            customGSYVideoPlayer.setVideoAllCallBack(new C6363i(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: H0 */
    public final void m5759H0(String str) {
        try {
            C1474g.f6864a.m21702c("ShortVideoFragment", C7603l.m1974k("缓存:", str));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ExoPlayerCacheManager exoPlayerCacheManager = new ExoPlayerCacheManager();
            IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f24990o;
            if (ijkExo2MediaPlayer != null) {
                ijkExo2MediaPlayer.release();
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer2 = new IjkExo2MediaPlayer(this.f13691b);
            this.f24990o = ijkExo2MediaPlayer2;
            exoPlayerCacheManager.doCacheLogic(this.f13691b, ijkExo2MediaPlayer2, str, C5677p.m7639g(), null);
            IjkExo2MediaPlayer ijkExo2MediaPlayer3 = this.f24990o;
            if (ijkExo2MediaPlayer3 != null) {
                ijkExo2MediaPlayer3.prepareAsync();
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer4 = this.f24990o;
            if (ijkExo2MediaPlayer4 == null) {
                return;
            }
            ijkExo2MediaPlayer4.setOnInfoListener(C6409m.f25091a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: I0 */
    public static final boolean m5758I0(IMediaPlayer iMediaPlayer, int i, int i2) {
        C1474g.C1475a c1475a;
        Integer valueOf;
        String str;
        if (i == 701) {
            c1475a = C1474g.f6864a;
            valueOf = Integer.valueOf(i2);
            str = "缓存开始:";
        } else if (i != 702) {
            return false;
        } else {
            c1475a = C1474g.f6864a;
            valueOf = Integer.valueOf(i2);
            str = "缓存结束:";
        }
        c1475a.m21702c("ShortVideoFragment", C7603l.m1974k(str, valueOf));
        return false;
    }

    /* renamed from: J0 */
    public final void m5757J0(final List<ShortVideoBean> list) {
        new Thread(new Runnable() { // from class: com.limit.cache.ui.page.shortVideo.n
            @Override // java.lang.Runnable
            public final void run() {
                ShortVideoFragment.m5756K0(list, this);
            }
        }).start();
    }

    /* renamed from: K0 */
    public static final void m5756K0(List list, ShortVideoFragment shortVideoFragment) {
        C7603l.m1980e(shortVideoFragment, "this$0");
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortVideoBean shortVideoBean = (ShortVideoBean) it.next();
            String str = null;
            if (!TextUtils.isEmpty(shortVideoBean == null ? null : shortVideoBean.getVideo_img())) {
                C1457d.C1458a c1458a = C1457d.f6844a;
                Context context = shortVideoFragment.getContext();
                if (shortVideoBean != null) {
                    str = shortVideoBean.getVideo_img();
                }
                c1458a.m21737n(context, str);
            }
        }
    }

    /* renamed from: L0 */
    public final void m5755L0(String str, int i) {
        List<ShortVideoBean> data;
        ShortVideoAdapter shortVideoAdapter = this.f24983h;
        if (shortVideoAdapter != null && (data = shortVideoAdapter.getData()) != null) {
            for (ShortVideoBean shortVideoBean : data) {
                if (C7603l.m1984a(str, shortVideoBean.getUser_id())) {
                    if (i == 1) {
                        shortVideoBean.set_attention(1);
                    } else {
                        shortVideoBean.set_attention(0);
                    }
                }
            }
        }
        C8162c.m177c().m168l(new FansEvent());
        ShortVideoAdapter shortVideoAdapter2 = this.f24983h;
        if (shortVideoAdapter2 == null) {
            return;
        }
        shortVideoAdapter2.notifyItemChanged(this.f24986k, 0);
    }

    /* renamed from: M0 */
    public final void m5754M0(int i) {
        CustomGSYVideoPlayer customGSYVideoPlayer;
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            view2 = recyclerView.getChildAt(i);
        }
        if (view2 == null || (customGSYVideoPlayer = (CustomGSYVideoPlayer) view2.findViewById(R.id.video_player)) == null) {
            return;
        }
        customGSYVideoPlayer.release();
    }

    /* renamed from: N0 */
    private final void m5753N0() {
        C3182c.m15947d().m15940A().m2583k(C1493w.m21633g(this)).mo2505d(new C6364j(getActivity()));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5751O0(final ImageView imageView, String str, String str2, final String str3, final String str4) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean m2271m;
        boolean m2271m2;
        boolean m2271m3;
        boolean m2271m4;
        if (!ApplicationC5437b.f23061h.m15537i()) {
            m2271m4 = C7464p.m2271m("4", str, true);
            if (m2271m4) {
                z = true;
                if (!ApplicationC5437b.f23061h.m15534l()) {
                    m2271m3 = C7464p.m2271m("3", str, true);
                    if (m2271m3) {
                        z2 = true;
                        if (ApplicationC5437b.f23061h.m15534l()) {
                            m2271m2 = C7464p.m2271m("2", str, true);
                            if (m2271m2) {
                                z3 = true;
                                m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, str, true);
                                if (z2 && !z && !z3 && !m2271m) {
                                    if (imageView == null) {
                                        return;
                                    }
                                    imageView.setVisibility(8);
                                    return;
                                }
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                }
                                C1457d.f6844a.m21748c(imageView, str2, R.drawable.default_image_oval, new C3876r());
                                if (imageView != null) {
                                    return;
                                }
                                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.o
                                    {
                                        ShortVideoFragment.this = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ShortVideoFragment.m5749P0(ShortVideoFragment.this, str4, imageView, str3, view);
                                    }
                                });
                                return;
                            }
                        }
                        z3 = false;
                        m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, str, true);
                        if (z2) {
                        }
                        if (imageView != null) {
                        }
                        C1457d.f6844a.m21748c(imageView, str2, R.drawable.default_image_oval, new C3876r());
                        if (imageView != null) {
                        }
                    }
                }
                z2 = false;
                if (ApplicationC5437b.f23061h.m15534l()) {
                }
                z3 = false;
                m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, str, true);
                if (z2) {
                }
                if (imageView != null) {
                }
                C1457d.f6844a.m21748c(imageView, str2, R.drawable.default_image_oval, new C3876r());
                if (imageView != null) {
                }
            }
        }
        z = false;
        if (!ApplicationC5437b.f23061h.m15534l()) {
        }
        z2 = false;
        if (ApplicationC5437b.f23061h.m15534l()) {
        }
        z3 = false;
        m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, str, true);
        if (z2) {
        }
        if (imageView != null) {
        }
        C1457d.f6844a.m21748c(imageView, str2, R.drawable.default_image_oval, new C3876r());
        if (imageView != null) {
        }
    }

    /* renamed from: P0 */
    public static final void m5749P0(ShortVideoFragment shortVideoFragment, String str, ImageView imageView, String str2, View view) {
        C7603l.m1980e(shortVideoFragment, "this$0");
        C5584d.f23406a.m7848c((Activity) shortVideoFragment.getContext(), str);
        int id = imageView.getId();
        View view2 = shortVideoFragment.getView();
        if (id == ((ImageView) (view2 == null ? null : view2.findViewById(R$id.ivAdShortTop1))).getId()) {
            C5477j.m8330M(shortVideoFragment.getContext());
        } else if (str2 == null) {
        } else {
            C5477j.m8298o(shortVideoFragment.requireContext(), str2, "91萝莉");
        }
    }

    /* renamed from: Q0 */
    public final void m5747Q0(UpLoadLimit upLoadLimit) {
        UpLoadConfig uploading_config;
        View view = null;
        if (!((upLoadLimit == null || (uploading_config = upLoadLimit.getUploading_config()) == null || uploading_config.getStatus() != 1) ? false : true)) {
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.tvPublish);
            }
            ((TextView) view).setVisibility(8);
        } else if (upLoadLimit.is_uploading() != 1) {
        } else {
            View view3 = getView();
            if (view3 != null) {
                view = view3.findViewById(R$id.tvPublish);
            }
            ((TextView) view).setVisibility(0);
        }
    }

    /* renamed from: h0 */
    private final void m5731h0(CustomGSYVideoPlayer customGSYVideoPlayer, ShortVideoBean shortVideoBean) {
        C3182c.m15947d().m15937b(String.valueOf(shortVideoBean == null ? null : shortVideoBean.getVideo_id())).m2583k(C1493w.m21633g(this)).mo2505d(new C6355b(customGSYVideoPlayer, this, shortVideoBean, getActivity()));
    }

    /* renamed from: i0 */
    private final void m5730i0(ShortVideoBean shortVideoBean) {
        String user_id;
        AbstractC3184e m15947d = C3182c.m15947d();
        String str = "";
        if (shortVideoBean != null && (user_id = shortVideoBean.getUser_id()) != null) {
            str = user_id;
        }
        m15947d.m15920s(str).m2583k(C1493w.m21633g(this)).mo2505d(new C6357c(shortVideoBean, getActivity()));
    }

    /* renamed from: j0 */
    private final void m5729j0() {
        Bundle arguments = getArguments();
        View view = null;
        VideoLocalBean videoLocalBean = arguments == null ? null : (VideoLocalBean) arguments.getParcelable("data");
        if (videoLocalBean == null) {
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.progressBar);
            }
            ((ProgressBar) view).setVisibility(0);
            m5726m0();
            m5716w0();
            return;
        }
        View view3 = getView();
        ((TextView) (view3 == null ? null : view3.findViewById(R$id.tvPublish))).setVisibility(8);
        View view4 = getView();
        ((TextView) (view4 == null ? null : view4.findViewById(R$id.tvBtnCollect))).setVisibility(8);
        View view5 = getView();
        ((TextView) (view5 == null ? null : view5.findViewById(R$id.tvBtnHotVideo))).setVisibility(8);
        View view6 = getView();
        ((ImageView) (view6 == null ? null : view6.findViewById(R$id.iv_close))).setVisibility(0);
        View view7 = getView();
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view7 == null ? null : view7.findViewById(R$id.mRefresh));
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5267K(false);
        }
        List<ShortVideoBean> videoList = videoLocalBean.getVideoList();
        ShortVideoAdapter shortVideoAdapter = this.f24983h;
        if (shortVideoAdapter != null) {
            shortVideoAdapter.setNewData(videoList);
        }
        this.f24988m = true;
        View view8 = getView();
        if (view8 != null) {
            view = view8.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view).m24750m1(videoLocalBean.getPosition());
    }

    /* renamed from: k0 */
    private final void m5728k0(String str) {
        AbstractC3184e m15947d = C3182c.m15947d();
        C7603l.m1982c(str);
        m15947d.m15938a(str).m2583k(C1493w.m21633g(this)).mo2505d(new C6358d(getActivity()));
    }

    /* renamed from: l0 */
    private final void m5727l0() {
        C3182c.m15947d().m15939B().m2583k(C1493w.m21633g(this)).mo2505d(new C6359e(getActivity()));
    }

    /* renamed from: m0 */
    public final void m5726m0() {
        m5720s0();
        C3182c.m15947d().m15931h(this.f24989n, 20).m2583k(C1493w.m21633g(this)).mo2505d(new C6360f(getActivity()));
    }

    /* renamed from: n0 */
    private final void m5725n0() {
        ViewPagerLayoutManager viewPagerLayoutManager = this.f24982g;
        if (viewPagerLayoutManager != null) {
            viewPagerLayoutManager.m5318b3(new C6361g());
        }
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.page.shortVideo.j
            {
                ShortVideoFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                ShortVideoFragment.m5724o0(ShortVideoFragment.this, abstractC6532f);
            }
        });
        View view3 = getView();
        ((TextView) (view3 == null ? null : view3.findViewById(R$id.tvPublish))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.p
            {
                ShortVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ShortVideoFragment.m5723p0(ShortVideoFragment.this, view4);
            }
        });
        View view4 = getView();
        if (view4 != null) {
            view2 = view4.findViewById(R$id.iv_close);
        }
        ((ImageView) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.k
            {
                ShortVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ShortVideoFragment.m5722q0(ShortVideoFragment.this, view5);
            }
        });
    }

    /* renamed from: o0 */
    public static final void m5724o0(ShortVideoFragment shortVideoFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(shortVideoFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        shortVideoFragment.f24989n = 1;
        shortVideoFragment.m5726m0();
    }

    /* renamed from: p0 */
    public static final void m5723p0(ShortVideoFragment shortVideoFragment, View view) {
        C7603l.m1980e(shortVideoFragment, "this$0");
        C5477j.m8323T(shortVideoFragment.f13691b);
    }

    /* renamed from: q0 */
    public static final void m5722q0(ShortVideoFragment shortVideoFragment, View view) {
        FragmentActivity activity;
        C7603l.m1980e(shortVideoFragment, "this$0");
        if (!(shortVideoFragment.getActivity() instanceof SingleFragmentActivity) || (activity = shortVideoFragment.getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    /* renamed from: s0 */
    private final void m5720s0() {
        if (!ApplicationC5437b.f23061h.m15537i()) {
            if (C7603l.m1984a(this.f24987l, Boolean.TRUE)) {
                m5721r0();
            }
            m5727l0();
            return;
        }
        View view = getView();
        View view2 = null;
        ((ImageView) (view == null ? null : view.findViewById(R$id.ivAdShortTop1))).setVisibility(8);
        View view3 = getView();
        ((ImageView) (view3 == null ? null : view3.findViewById(R$id.ivAdShortTop2))).setVisibility(8);
        View view4 = getView();
        ((ImageView) (view4 == null ? null : view4.findViewById(R$id.ivAdShortTop3))).setVisibility(8);
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.ivAdShortRight);
        }
        ((ImageView) view2).setVisibility(8);
    }

    /* renamed from: t0 */
    private final void m5719t0() {
        this.f24982g = new ViewPagerLayoutManager(this.f13691b, 1);
        this.f24983h = new ShortVideoAdapter();
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.f24982g);
        }
        ShortVideoAdapter shortVideoAdapter = this.f24983h;
        if (shortVideoAdapter != null) {
            View view3 = getView();
            shortVideoAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
            shortVideoAdapter.setOnItemChildClickListener(this);
            shortVideoAdapter.m8603g(this);
        }
        C6596e.m5084b(Exo2PlayerManager.class);
        C8162c.m177c().m164p(this);
        m5747Q0(C5662g0.f23513a.m7672a());
        View view4 = getView();
        ((TextView) (view4 == null ? null : view4.findViewById(R$id.tvBtnHotVideo))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.i
            {
                ShortVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ShortVideoFragment.m5718u0(ShortVideoFragment.this, view5);
            }
        });
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.tvBtnCollect);
        }
        ((TextView) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.h
            {
                ShortVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                ShortVideoFragment.m5717v0(ShortVideoFragment.this, view6);
            }
        });
    }

    /* renamed from: u0 */
    public static final void m5718u0(ShortVideoFragment shortVideoFragment, View view) {
        C7603l.m1980e(shortVideoFragment, "this$0");
        C5477j.m8287z(shortVideoFragment.getContext());
    }

    /* renamed from: v0 */
    public static final void m5717v0(ShortVideoFragment shortVideoFragment, View view) {
        C7603l.m1980e(shortVideoFragment, "this$0");
        C5477j.m8332K(shortVideoFragment.getContext());
    }

    /* renamed from: w0 */
    private final void m5716w0() {
        BulletinView bulletinView = (BulletinView) requireView().findViewById(R.id.bulletin_view);
        CardView cardView = (CardView) requireView().findViewById(R.id.cv_view_win);
        if (!ApplicationC5437b.f23061h.m15537i()) {
            C5484n.m8226i(cardView, bulletinView, "4");
        } else if (cardView == null) {
        } else {
            cardView.setVisibility(8);
        }
    }

    @Override // com.limit.cache.p341d.AbstractC5464b0
    /* renamed from: E */
    public void mo5609E(LikeButton likeButton, int i) {
        C7603l.m1980e(likeButton, "likeButton");
        this.f24981f = 0;
        ShortVideoAdapter shortVideoAdapter = this.f24983h;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
        C7603l.m1982c(item);
        C7603l.m1981d(item, "mAdapter?.getItem(position)!!");
        m5761F0(item, likeButton, i);
    }

    @Override // com.limit.cache.p341d.AbstractC5464b0
    /* renamed from: G */
    public void mo5608G(LikeButton likeButton, int i) {
        C7603l.m1980e(likeButton, "likeButton");
        this.f24981f = 1;
        ShortVideoAdapter shortVideoAdapter = this.f24983h;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
        C7603l.m1982c(item);
        C7603l.m1981d(item, "mAdapter?.getItem(position)!!");
        m5761F0(item, likeButton, i);
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.limit.cache.p341d.AbstractC5503w
    /* renamed from: m */
    public void mo5584m() {
        super.mo5584m();
        this.f24987l = Boolean.TRUE;
        C8162c.m177c().m168l(new VideoPauseEvent(0));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_video, viewGroup, false);
        this.f24980e = inflate;
        return inflate;
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C6565c.m5143v();
        C8162c.m177c().m162r(this);
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            C5683v.f23550a.m7619e();
        } else {
            m5721r0();
        }
    }

    @AbstractC8178m
    public final void onHomeLikeEvent(ShortVideoHomeEvent shortVideoHomeEvent) {
        ShortVideoAdapter shortVideoAdapter;
        List<ShortVideoBean> data;
        C7603l.m1980e(shortVideoHomeEvent, "event");
        if (!(getActivity() instanceof MainActivity) || (shortVideoAdapter = this.f24983h) == null || (data = shortVideoAdapter.getData()) == null) {
            return;
        }
        int i = 0;
        for (Object obj : data) {
            int i2 = i + 1;
            if (i < 0) {
                C7512l.m2091p();
            }
            ShortVideoBean shortVideoBean = (ShortVideoBean) obj;
            if (C7603l.m1984a(shortVideoBean.getVideo_id(), shortVideoHomeEvent.getVideoId())) {
                shortVideoBean.set_like(shortVideoHomeEvent.is_like());
                ClickNum clickNum = shortVideoBean.getClickNum();
                if (clickNum != null) {
                    clickNum.setLike(shortVideoHomeEvent.getLikeCount());
                }
                ClickNum clickNum2 = shortVideoBean.getClickNum();
                if (clickNum2 != null) {
                    clickNum2.setComment(shortVideoHomeEvent.getComment());
                }
                ShortVideoAdapter shortVideoAdapter2 = this.f24983h;
                if (shortVideoAdapter2 != null) {
                    shortVideoAdapter2.notifyItemChanged(i, 1);
                }
            }
            i = i2;
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
    public void onItemChildClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        String video_path;
        String video_name;
        String str;
        ShortVideoCommentDialog shortVideoCommentDialog;
        ClickNum clickNum;
        C7603l.m1980e(view, "view");
        ShortVideoAdapter shortVideoAdapter = this.f24983h;
        String str2 = null;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
        if (!C3412i.m15482a()) {
            return;
        }
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(this.f13691b);
            return;
        }
        switch (view.getId()) {
            case R.id.ivAdd /* 2131362313 */:
                if (!C5671m.m7667b()) {
                    return;
                }
                m5730i0(item);
                return;
            case R.id.iv_avatar /* 2131362341 */:
                if (item == null) {
                    return;
                }
                Context requireContext = requireContext();
                C7603l.m1981d(requireContext, "requireContext()");
                C5477j.m8324S(requireContext, item.getUser_id());
                return;
            case R.id.iv_share /* 2131362420 */:
                m5728k0(item == null ? null : item.getVideo_id());
                video_path = item == null ? null : item.getVideo_path();
                video_name = item == null ? null : item.getVideo_name();
                if (item != null) {
                    str2 = item.getVideo_id();
                }
                str = "video_short_share";
                break;
            case R.id.ll_comment /* 2131362472 */:
                if (this.f24985j != i) {
                    this.f24984i = null;
                }
                if (this.f24984i == null) {
                    String video_id = item == null ? null : item.getVideo_id();
                    String video_name2 = item == null ? null : item.getVideo_name();
                    int i2 = 0;
                    if (item != null && (clickNum = item.getClickNum()) != null) {
                        i2 = clickNum.getComment();
                    }
                    this.f24984i = new ShortVideoCommentDialog(video_id, video_name2, String.valueOf(i2));
                }
                ShortVideoCommentDialog shortVideoCommentDialog2 = this.f24984i;
                Boolean valueOf = shortVideoCommentDialog2 == null ? null : Boolean.valueOf(shortVideoCommentDialog2.isAdded());
                C7603l.m1982c(valueOf);
                if (!valueOf.booleanValue() && (shortVideoCommentDialog = this.f24984i) != null) {
                    shortVideoCommentDialog.show(getChildFragmentManager(), "inputDialog");
                }
                this.f24985j = i;
                video_path = item == null ? null : item.getVideo_path();
                video_name = item == null ? null : item.getVideo_name();
                if (item != null) {
                    str2 = item.getVideo_id();
                }
                str = "video_short_comment";
                break;
            default:
                return;
        }
        C1498z.m21611j(str, video_path, video_name, str2);
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6565c.m5145t();
        this.f24987l = Boolean.FALSE;
    }

    @AbstractC8178m
    public final void onPersonFollowEvent(PersonFollowEvent personFollowEvent) {
        C7603l.m1980e(personFollowEvent, "status");
        m5755L0(personFollowEvent.getUserId(), personFollowEvent.getStatus());
    }

    @AbstractC8178m
    public final void onSendCommentEvent(C1461a c1461a) {
        ClickNum clickNum;
        ShortVideoAdapter shortVideoAdapter = this.f24983h;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(this.f24985j);
        if (item == null || (clickNum = item.getClickNum()) == null) {
            return;
        }
        clickNum.setComment(clickNum.getComment() + 1);
        ShortVideoAdapter shortVideoAdapter2 = this.f24983h;
        if (shortVideoAdapter2 == null) {
            return;
        }
        shortVideoAdapter2.notifyItemChanged(this.f24985j, 2);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m5719t0();
        m5725n0();
        m5729j0();
    }

    @Override // com.limit.cache.p348ui.fragment.ImmersionFragment, com.limit.cache.p341d.AbstractC5503w
    /* renamed from: q */
    public void mo5579q() {
        super.mo5579q();
        this.f24987l = Boolean.FALSE;
        C6565c.m5145t();
        C8162c.m177c().m168l(new VideoPauseEvent(1));
    }

    /* renamed from: r0 */
    public final void m5721r0() {
        if (ApplicationC5437b.f23061h.m15537i()) {
            C5683v.f23550a.m7619e();
            return;
        }
        View view = getView();
        View view2 = null;
        ((MarqueeView) (view == null ? null : view.findViewById(R$id.mMarquee))).setVisibility(0);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.mMarquee);
        }
        C7603l.m1981d(view2, "mMarquee");
        C5683v.m7618f((MarqueeView) view2, false);
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        m5753N0();
        m5720s0();
        m5716w0();
    }
}
