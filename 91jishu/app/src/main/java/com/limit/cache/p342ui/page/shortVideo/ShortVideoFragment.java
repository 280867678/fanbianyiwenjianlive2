package com.limit.cache.p342ui.page.shortVideo;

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
import com.basics.frame.base.ApplicationC3325b;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.ShortVideoHomeEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.VideoLocalBean;
import com.basics.frame.widget.C3341f;
import com.bumptech.glide.load.p280q.p281d.C3803r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ShortVideoAdapter;
import com.limit.cache.bean.VideoPauseEvent;
import com.limit.cache.dialog.ShortVideoCommentDialog;
import com.limit.cache.dialog.VipPayTipsDialog;
import com.limit.cache.p336d.AbstractC5403w;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p338f.C5472d;
import com.limit.cache.p340h.C5530h;
import com.limit.cache.p340h.C5534k;
import com.limit.cache.p340h.C5540q;
import com.limit.cache.p342ui.fragment.ImmersionFragment;
import com.limit.cache.p342ui.page.main.MainActivity;
import com.limit.cache.p342ui.page.shortVideo.ShortVideoFragment;
import com.limit.cache.p342ui.widget.AbstractC6143g;
import com.limit.cache.p342ui.widget.CustomGSYVideoPlayer;
import com.limit.cache.p342ui.widget.MarqueeView;
import com.limit.cache.p342ui.widget.ViewPagerLayoutManager;
import com.limit.shortvideo.p347dc.ActionStatus;
import com.limit.shortvideo.p347dc.FansEvent;
import com.limit.shortvideo.p347dc.LikeVideo;
import com.limit.shortvideo.p347dc.PersonFollowEvent;
import com.limit.shortvideo.p347dc.ShortVideoIsPlay;
import com.limit.shortvideo.p347dc.ShortVideoShare;
import com.limit.shortvideo.p347dc.UpLoadLimit;
import com.limit.shortvideo.p347dc.VideoInfo;
import com.limit.shortvideo.p347dc.VideoShortAd;
import com.limit.shortvideo.p347dc.VideoShortAdItem;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.shuyu.gsyvideoplayer.C6223c;
import com.shuyu.gsyvideoplayer.p358m.C6238b;
import com.shuyu.gsyvideoplayer.p360o.C6254e;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import me.bakumon.library.view.BulletinView;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1443a;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p092k.C1448a;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.AbstractC3160e;
import p063c.p242k.p243a.p244e.C3158c;
import p421f.p424c0.C7113i;
import p421f.p424c0.C7122p;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@Route(path = "/app/ShortVideoFragment")
/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment */
/* loaded from: classes.dex */
public final class ShortVideoFragment extends ImmersionFragment implements BaseQuickAdapter.OnItemChildClickListener, AbstractC5403w {

    /* renamed from: d */
    public static final C6052a f24310d = new C6052a(null);

    /* renamed from: e */
    private View f24311e;

    /* renamed from: f */
    private int f24312f;

    /* renamed from: g */
    private ViewPagerLayoutManager f24313g;

    /* renamed from: h */
    private ShortVideoAdapter f24314h;

    /* renamed from: i */
    private ShortVideoCommentDialog f24315i;

    /* renamed from: j */
    private int f24316j;

    /* renamed from: k */
    private int f24317k;

    /* renamed from: m */
    private boolean f24319m;

    /* renamed from: o */
    private IjkExo2MediaPlayer f24321o;

    /* renamed from: l */
    private Boolean f24318l = Boolean.TRUE;

    /* renamed from: n */
    private int f24320n = 1;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C6052a {
        private C6052a() {
        }

        public /* synthetic */ C6052a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C6053b extends AbstractC3159d<ShortVideoIsPlay> {

        /* renamed from: d */
        final /* synthetic */ CustomGSYVideoPlayer f24322d;

        /* renamed from: e */
        final /* synthetic */ ShortVideoFragment f24323e;

        /* renamed from: f */
        final /* synthetic */ ShortVideoBean f24324f;

        /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C6054a implements VipPayTipsDialog.AbstractC5428b {

            /* renamed from: a */
            final /* synthetic */ ShortVideoFragment f24325a;

            C6054a(ShortVideoFragment shortVideoFragment) {
                this.f24325a = shortVideoFragment;
            }

            @Override // com.limit.cache.dialog.VipPayTipsDialog.AbstractC5428b
            /* renamed from: a */
            public void mo5483a() {
                C5377i.m7531G(this.f24325a.getContext());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6053b(CustomGSYVideoPlayer customGSYVideoPlayer, ShortVideoFragment shortVideoFragment, ShortVideoBean shortVideoBean, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f24322d = customGSYVideoPlayer;
            this.f24323e = shortVideoFragment;
            this.f24324f = shortVideoBean;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            C7261l.m1863e(str, "msg");
            this.f24322d.release();
            this.f24322d.setVideoEnable(false);
            C1481x c1481x = C1481x.f6880a;
            ShortVideoBean shortVideoBean = this.f24324f;
            String str2 = null;
            String video_path = shortVideoBean == null ? null : shortVideoBean.getVideo_path();
            ShortVideoBean shortVideoBean2 = this.f24324f;
            if (shortVideoBean2 != null) {
                str2 = shortVideoBean2.getVideo_name();
            }
            c1481x.m20600i("key_long_interface_error", video_path, str2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: f */
        public void mo5485f(Throwable th, String str) {
            String m2154f;
            Auth m14607b;
            super.mo5485f(th, str);
            StringBuilder sb = new StringBuilder();
            sb.append("短视频播放错误，\n接口报错：");
            sb.append((Object) C5379k.m7462h());
            sb.append("/api/movie/addPlay,\n参数id=");
            sb.append(this.f24323e.getId());
            sb.append("  \nmsg=+");
            sb.append((Object) str);
            sb.append(" userId=+");
            ApplicationC3325b applicationC3325b = ApplicationC3325b.f13554a;
            String str2 = null;
            if (applicationC3325b != null && (m14607b = applicationC3325b.m14607b()) != null) {
                str2 = m14607b.getUser_id();
            }
            sb.append((Object) str2);
            m2154f = C7113i.m2154f(sb.toString());
            C1481x c1481x = C1481x.f6880a;
            ApplicationC3325b applicationC3325b2 = ApplicationC3325b.f13554a;
            C7261l.m1864d(applicationC3325b2, "appContext");
            c1481x.m20603f(applicationC3325b2, m2154f);
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(ShortVideoIsPlay shortVideoIsPlay) {
            C7261l.m1863e(shortVideoIsPlay, C6475am.f26140aH);
            boolean z = false;
            if (shortVideoIsPlay.getVideoNum() == 0) {
                this.f24322d.release();
                this.f24322d.setVideoEnable(false);
                ShortVideoFragment shortVideoFragment = this.f24323e;
                C5383m.m7425r(shortVideoFragment.f13549b, new C6054a(shortVideoFragment));
            } else {
                ShortVideoBean shortVideoBean = this.f24324f;
                if (shortVideoBean != null) {
                    shortVideoBean.setNotAddPlay(true);
                }
            }
            if (shortVideoIsPlay.is_comment() == 1) {
                z = true;
            }
            C1443a.f6843h = z;
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C6055c extends AbstractC3159d<ActionStatus> {

        /* renamed from: e */
        final /* synthetic */ ShortVideoBean f24327e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6055c(ShortVideoBean shortVideoBean, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            ShortVideoFragment.this = r1;
            this.f24327e = shortVideoBean;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(ActionStatus actionStatus) {
            C7261l.m1863e(actionStatus, "status");
            ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            ShortVideoBean shortVideoBean = this.f24327e;
            shortVideoFragment.m5534D0(shortVideoBean == null ? null : shortVideoBean.getUser_id(), actionStatus.getStatus());
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C6056d extends AbstractC3159d<ShortVideoShare> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6056d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            ShortVideoFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(ShortVideoShare shortVideoShare) {
            C7261l.m1863e(shortVideoShare, C6475am.f26140aH);
            C1482y.m20596b(shortVideoShare.getShare_desc() + ' ' + shortVideoShare.getShare_describe(), ShortVideoFragment.this.f13549b);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$e */
    /* loaded from: classes.dex */
    public static final class C6057e extends AbstractC3159d<VideoShortAd> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6057e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(VideoShortAd videoShortAd) {
            List<VideoShortAdItem> list;
            boolean m2145m;
            View view;
            int i;
            boolean m2145m2;
            boolean m2145m3;
            boolean m2145m4;
            if (videoShortAd == null || (list = videoShortAd.getList()) == null) {
                return;
            }
            ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            for (VideoShortAdItem videoShortAdItem : list) {
                m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, videoShortAdItem.getPlace(), true);
                View view2 = null;
                if (m2145m) {
                    view = shortVideoFragment.getView();
                    if (view != null) {
                        i = R$id.ivAdShortTop2;
                        view2 = view.findViewById(i);
                    }
                    shortVideoFragment.m5531G0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                } else {
                    m2145m2 = C7122p.m2145m("2", videoShortAdItem.getPlace(), true);
                    if (m2145m2) {
                        view = shortVideoFragment.getView();
                        if (view != null) {
                            i = R$id.ivAdShortTop3;
                            view2 = view.findViewById(i);
                        }
                        shortVideoFragment.m5531G0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                    } else {
                        m2145m3 = C7122p.m2145m("3", videoShortAdItem.getPlace(), true);
                        if (m2145m3) {
                            view = shortVideoFragment.getView();
                            if (view != null) {
                                i = R$id.ivAdShortTop1;
                                view2 = view.findViewById(i);
                            }
                            shortVideoFragment.m5531G0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                        } else {
                            m2145m4 = C7122p.m2145m("4", videoShortAdItem.getPlace(), true);
                            if (m2145m4) {
                                view = shortVideoFragment.getView();
                                if (view != null) {
                                    i = R$id.ivAdShortRight;
                                    view2 = view.findViewById(i);
                                }
                                shortVideoFragment.m5531G0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$f */
    /* loaded from: classes.dex */
    public static final class C6058f extends AbstractC3159d<VideoInfo> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6058f(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
        }

        /* renamed from: j */
        public static final void m5478j(ShortVideoFragment shortVideoFragment, View view) {
            C7261l.m1863e(shortVideoFragment, "this$0");
            shortVideoFragment.f24320n = 1;
            shortVideoFragment.m5507g0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            View emptyView;
            LinearLayout linearLayout;
            ShortVideoFragment.this.f24319m = false;
            View view = ShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            View view3 = ShortVideoFragment.this.getView();
            ((ProgressBar) (view3 == null ? null : view3.findViewById(R$id.progressBar))).setVisibility(8);
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24314h;
            if (shortVideoAdapter != null) {
                View view4 = ShortVideoFragment.this.getView();
                if (view4 != null) {
                    view2 = view4.findViewById(R$id.recyclerView);
                }
                shortVideoAdapter.setEmptyView(R.layout.layout_empty2, (ViewGroup) view2);
            }
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f24314h;
            if (shortVideoAdapter2 == null || (emptyView = shortVideoAdapter2.getEmptyView()) == null || (linearLayout = (LinearLayout) emptyView.findViewById(R.id.ll_error)) == null) {
                return;
            }
            final ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ShortVideoFragment.C6058f.m5478j(shortVideoFragment, view5);
                }
            });
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: k */
        public void mo5436g(VideoInfo videoInfo) {
            C7261l.m1863e(videoInfo, "info");
            ShortVideoFragment.this.f24319m = false;
            ShortVideoFragment.this.m5538B0(videoInfo.getVideo());
            View view = ShortVideoFragment.this.getView();
            View view2 = null;
            ((ProgressBar) (view == null ? null : view.findViewById(R$id.progressBar))).setVisibility(8);
            List<ShortVideoBean> video = videoInfo.getVideo();
            View view3 = ShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.m5115w();
            }
            if (ShortVideoFragment.this.f24320n != 1) {
                ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24314h;
                if (shortVideoAdapter == null) {
                    return;
                }
                shortVideoAdapter.addData((Collection) video);
                return;
            }
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f24314h;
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
    public static final class C6059g implements AbstractC6143g {
        C6059g() {
            ShortVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p342ui.widget.AbstractC6143g
        /* renamed from: a */
        public void mo5183a(boolean z, int i) {
            int i2 = !z ? 1 : 0;
            if (ShortVideoFragment.this.f24317k + 1 != i) {
                C1459g.C1460a c1460a = C1459g.f6860a;
                c1460a.m20681c("ShortVideoFragment", "释放位置:" + i + " 下一页:" + z);
                ShortVideoFragment.this.m5533E0(i2);
            }
        }

        @Override // com.limit.cache.p342ui.widget.AbstractC6143g
        /* renamed from: b */
        public void mo5182b() {
            C1459g.f6860a.m20681c("ShortVideoFragment", "onInitComplete");
            if (C7261l.m1867a(ShortVideoFragment.this.f24318l, Boolean.TRUE)) {
                ShortVideoFragment.this.m5487y0(0);
            }
        }

        @Override // com.limit.cache.p342ui.widget.AbstractC6143g
        /* renamed from: c */
        public void mo5181c(int i, boolean z, boolean z2) {
            Integer valueOf;
            C1459g.C1460a c1460a = C1459g.f6860a;
            c1460a.m20681c("ShortVideoFragment", "选中位置:" + i + "  是否是滑动到底部:" + z + "   是否是滑动到顶部" + z2);
            ShortVideoFragment.this.f24317k = i;
            if (C7261l.m1867a(ShortVideoFragment.this.f24318l, Boolean.TRUE)) {
                ShortVideoFragment.this.m5487y0(i);
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer = ShortVideoFragment.this.f24321o;
            if (ijkExo2MediaPlayer != null) {
                ijkExo2MediaPlayer.release();
            }
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24314h;
            C7261l.m1865c(shortVideoAdapter == null ? null : Integer.valueOf(shortVideoAdapter.getItemCount()));
            if (i == valueOf.intValue() - 10 && !ShortVideoFragment.this.f24319m) {
                c1460a.m20681c("ShortVideoFragment", "加载下一页数据");
            } else if (!z || ShortVideoFragment.this.f24319m) {
                return;
            }
            ShortVideoFragment.this.f24320n++;
            ShortVideoFragment.this.f24319m = true;
            ShortVideoFragment.this.m5507g0();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$h */
    /* loaded from: classes.dex */
    public static final class C6060h extends AbstractC3159d<LikeVideo> {

        /* renamed from: e */
        final /* synthetic */ ShortVideoBean f24333e;

        /* renamed from: f */
        final /* synthetic */ int f24334f;

        /* renamed from: g */
        final /* synthetic */ LikeButton f24335g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6060h(ShortVideoBean shortVideoBean, int i, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
            this.f24333e = shortVideoBean;
            this.f24334f = i;
            this.f24335g = likeButton;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            ShortVideoBean item;
            ClickNum clickNum;
            C7261l.m1863e(str, "msg");
            super.mo5438e(str);
            ClickNum clickNum2 = this.f24333e.getClickNum();
            boolean z = false;
            if (clickNum2 != null) {
                ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24314h;
                clickNum2.setLike((shortVideoAdapter == null || (item = shortVideoAdapter.getItem(ShortVideoFragment.this.f24317k)) == null || (clickNum = item.getClickNum()) == null) ? 0 : clickNum.getLike());
            }
            LikeButton likeButton = this.f24335g;
            if (ShortVideoFragment.this.f24312f != 1) {
                z = true;
            }
            likeButton.setLiked(Boolean.valueOf(z));
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(LikeVideo likeVideo) {
            ClickNum clickNum;
            int like;
            C7261l.m1863e(likeVideo, C6475am.f26140aH);
            if (ShortVideoFragment.this.f24312f == 1) {
                this.f24333e.set_like(1);
                clickNum = this.f24333e.getClickNum();
                if (clickNum != null) {
                    String.valueOf(clickNum.getLike() + 1);
                    if (clickNum.getLike() >= 0) {
                        like = clickNum.getLike() + 1;
                        clickNum.setLike(like);
                    }
                }
            } else {
                this.f24333e.set_like(0);
                clickNum = this.f24333e.getClickNum();
                if (clickNum != null && clickNum.getLike() > 0) {
                    like = clickNum.getLike() - 1;
                    clickNum.setLike(like);
                }
            }
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24314h;
            if (shortVideoAdapter != null) {
                shortVideoAdapter.notifyItemChanged(this.f24334f, 1);
            }
            if (ShortVideoFragment.this.getActivity() instanceof SingleFragmentActivity) {
                C7786c m177c = C7786c.m177c();
                String video_id = this.f24333e.getVideo_id();
                ClickNum clickNum2 = this.f24333e.getClickNum();
                Integer num = null;
                Integer valueOf = clickNum2 == null ? null : Integer.valueOf(clickNum2.getLike());
                C7261l.m1865c(valueOf);
                int intValue = valueOf.intValue();
                ClickNum clickNum3 = this.f24333e.getClickNum();
                if (clickNum3 != null) {
                    num = Integer.valueOf(clickNum3.getComment());
                }
                C7261l.m1865c(num);
                m177c.m168l(new ShortVideoHomeEvent(video_id, intValue, num.intValue(), this.f24333e.is_like()));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$i */
    /* loaded from: classes.dex */
    public static final class C6061i extends C6238b {

        /* renamed from: b */
        final /* synthetic */ int f24337b;

        C6061i(int i) {
            ShortVideoFragment.this = r1;
            this.f24337b = i;
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
        /* renamed from: F */
        public void mo4997F(String str, Object... objArr) {
            ShortVideoBean item;
            ShortVideoBean item2;
            List<ShortVideoBean> data;
            C7261l.m1863e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7261l.m1863e(objArr, "objects");
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24314h;
            String str2 = null;
            C5379k.m7471H((shortVideoAdapter == null || (item = shortVideoAdapter.getItem(this.f24337b)) == null) ? null : item.getVideo_id());
            int i = this.f24337b;
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f24314h;
            int i2 = 0;
            if (shortVideoAdapter2 != null && (data = shortVideoAdapter2.getData()) != null) {
                i2 = data.size() - 1;
            }
            if (i < i2) {
                ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
                ShortVideoAdapter shortVideoAdapter3 = shortVideoFragment.f24314h;
                if (shortVideoAdapter3 != null && (item2 = shortVideoAdapter3.getItem(this.f24337b + 1)) != null) {
                    str2 = item2.getVideo_path();
                }
                shortVideoFragment.m5486z0(str2);
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p358m.C6238b, com.shuyu.gsyvideoplayer.p358m.AbstractC6245i
        /* renamed from: o */
        public void mo4979o(String str, Object... objArr) {
            ShortVideoBean item;
            ShortVideoBean item2;
            C7261l.m1863e(objArr, "objects");
            super.mo4979o(str, Arrays.copyOf(objArr, objArr.length));
            C1481x c1481x = C1481x.f6880a;
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f24314h;
            String str2 = null;
            String video_path = (shortVideoAdapter == null || (item = shortVideoAdapter.getItem(this.f24337b)) == null) ? null : item.getVideo_path();
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f24314h;
            if (shortVideoAdapter2 != null && (item2 = shortVideoAdapter2.getItem(this.f24337b)) != null) {
                str2 = item2.getVideo_name();
            }
            c1481x.m20600i("key_short_play_error", video_path, str2);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$j */
    /* loaded from: classes.dex */
    public static final class C6062j extends AbstractC3159d<UpLoadLimit> {
        C6062j(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            C7261l.m1863e(str, "msg");
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(UpLoadLimit upLoadLimit) {
            C5379k.f22897a.m7474E(upLoadLimit);
        }
    }

    /* renamed from: A0 */
    public static final boolean m5539A0(IMediaPlayer iMediaPlayer, int i, int i2) {
        C1459g.C1460a c1460a;
        Integer valueOf;
        String str;
        if (i == 701) {
            c1460a = C1459g.f6860a;
            valueOf = Integer.valueOf(i2);
            str = "缓存开始:";
        } else if (i != 702) {
            return false;
        } else {
            c1460a = C1459g.f6860a;
            valueOf = Integer.valueOf(i2);
            str = "缓存结束:";
        }
        c1460a.m20681c("ShortVideoFragment", C7261l.m1857k(str, valueOf));
        return false;
    }

    /* renamed from: B0 */
    public final void m5538B0(final List<ShortVideoBean> list) {
        new Thread(new Runnable() { // from class: com.limit.cache.ui.page.shortVideo.f
            @Override // java.lang.Runnable
            public final void run() {
                ShortVideoFragment.m5536C0(list, this);
            }
        }).start();
    }

    /* renamed from: C0 */
    public static final void m5536C0(List list, ShortVideoFragment shortVideoFragment) {
        C7261l.m1863e(shortVideoFragment, "this$0");
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortVideoBean shortVideoBean = (ShortVideoBean) it.next();
            String str = null;
            if (!TextUtils.isEmpty(shortVideoBean == null ? null : shortVideoBean.getVideo_img())) {
                C1445c.C1446a c1446a = C1445c.f6845a;
                Context context = shortVideoFragment.getContext();
                if (shortVideoBean != null) {
                    str = shortVideoBean.getVideo_img();
                }
                c1446a.m20696l(context, str);
            }
        }
    }

    /* renamed from: D0 */
    public final void m5534D0(String str, int i) {
        List<ShortVideoBean> data;
        ShortVideoAdapter shortVideoAdapter = this.f24314h;
        if (shortVideoAdapter != null && (data = shortVideoAdapter.getData()) != null) {
            for (ShortVideoBean shortVideoBean : data) {
                if (C7261l.m1867a(str, shortVideoBean.getUser_id())) {
                    if (i == 1) {
                        shortVideoBean.set_attention(1);
                    } else {
                        shortVideoBean.set_attention(0);
                    }
                }
            }
        }
        C7786c.m177c().m168l(new FansEvent());
        ShortVideoAdapter shortVideoAdapter2 = this.f24314h;
        if (shortVideoAdapter2 == null) {
            return;
        }
        shortVideoAdapter2.notifyItemChanged(this.f24317k, 0);
    }

    /* renamed from: E0 */
    public final void m5533E0(int i) {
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

    /* renamed from: F0 */
    private final void m5532F0() {
        C3158c.m14947c().m14924s().m2454k(C1477v.m20620g(this)).mo2376d(new C6062j(getActivity()));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* renamed from: G0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5531G0(final ImageView imageView, String str, String str2, final String str3, final String str4) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean m2145m;
        boolean m2145m2;
        boolean m2145m3;
        boolean m2145m4;
        if (!ApplicationC5344b.f22811h.m14600i()) {
            m2145m4 = C7122p.m2145m("4", str, true);
            if (m2145m4) {
                z = true;
                if (!ApplicationC5344b.f22811h.m14597l()) {
                    m2145m3 = C7122p.m2145m("3", str, true);
                    if (m2145m3) {
                        z2 = true;
                        if (ApplicationC5344b.f22811h.m14597l()) {
                            m2145m2 = C7122p.m2145m("2", str, true);
                            if (m2145m2) {
                                z3 = true;
                                m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, str, true);
                                if (z2 && !z && !z3 && !m2145m) {
                                    if (imageView == null) {
                                        return;
                                    }
                                    imageView.setVisibility(8);
                                    return;
                                }
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                }
                                C1445c.f6845a.m20705c(imageView, str2, R.drawable.default_image_oval, new C3803r());
                                if (imageView != null) {
                                    return;
                                }
                                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.g
                                    {
                                        ShortVideoFragment.this = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ShortVideoFragment.m5530H0(ShortVideoFragment.this, str4, imageView, str3, view);
                                    }
                                });
                                return;
                            }
                        }
                        z3 = false;
                        m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, str, true);
                        if (z2) {
                        }
                        if (imageView != null) {
                        }
                        C1445c.f6845a.m20705c(imageView, str2, R.drawable.default_image_oval, new C3803r());
                        if (imageView != null) {
                        }
                    }
                }
                z2 = false;
                if (ApplicationC5344b.f22811h.m14597l()) {
                }
                z3 = false;
                m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, str, true);
                if (z2) {
                }
                if (imageView != null) {
                }
                C1445c.f6845a.m20705c(imageView, str2, R.drawable.default_image_oval, new C3803r());
                if (imageView != null) {
                }
            }
        }
        z = false;
        if (!ApplicationC5344b.f22811h.m14597l()) {
        }
        z2 = false;
        if (ApplicationC5344b.f22811h.m14597l()) {
        }
        z3 = false;
        m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, str, true);
        if (z2) {
        }
        if (imageView != null) {
        }
        C1445c.f6845a.m20705c(imageView, str2, R.drawable.default_image_oval, new C3803r());
        if (imageView != null) {
        }
    }

    /* renamed from: H0 */
    public static final void m5530H0(ShortVideoFragment shortVideoFragment, String str, ImageView imageView, String str2, View view) {
        C7261l.m1863e(shortVideoFragment, "this$0");
        C5472d.f23102a.m7110c((Activity) shortVideoFragment.getContext(), str);
        int id = imageView.getId();
        View view2 = shortVideoFragment.getView();
        if (id == ((ImageView) (view2 == null ? null : view2.findViewById(R$id.ivAdShortTop1))).getId()) {
            C5377i.m7531G(shortVideoFragment.getContext());
        } else if (str2 == null) {
        } else {
            C5377i.m7503k(shortVideoFragment.requireContext(), str2, "抖阴极速版");
        }
    }

    /* renamed from: b0 */
    private final void m5512b0(CustomGSYVideoPlayer customGSYVideoPlayer, ShortVideoBean shortVideoBean) {
        C3158c.m14947c().m14941b(String.valueOf(shortVideoBean == null ? null : shortVideoBean.getVideo_id())).m2454k(C1477v.m20620g(this)).mo2376d(new C6053b(customGSYVideoPlayer, this, shortVideoBean, getActivity()));
    }

    /* renamed from: c0 */
    private final void m5511c0(ShortVideoBean shortVideoBean) {
        String user_id;
        AbstractC3160e m14947c = C3158c.m14947c();
        String str = "";
        if (shortVideoBean != null && (user_id = shortVideoBean.getUser_id()) != null) {
            str = user_id;
        }
        m14947c.m14930m(str).m2454k(C1477v.m20620g(this)).mo2376d(new C6055c(shortVideoBean, getActivity()));
    }

    /* renamed from: d0 */
    private final void m5510d0() {
        Bundle arguments = getArguments();
        View view = null;
        VideoLocalBean videoLocalBean = arguments == null ? null : (VideoLocalBean) arguments.getParcelable("data");
        if (videoLocalBean == null) {
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.progressBar);
            }
            ((ProgressBar) view).setVisibility(0);
            m5507g0();
            m5498p0();
            return;
        }
        View view3 = getView();
        ((TextView) (view3 == null ? null : view3.findViewById(R$id.tvBtnCollect))).setVisibility(8);
        View view4 = getView();
        ((TextView) (view4 == null ? null : view4.findViewById(R$id.tvBtnHotVideo))).setVisibility(8);
        View view5 = getView();
        ((ImageView) (view5 == null ? null : view5.findViewById(R$id.iv_close))).setVisibility(0);
        View view6 = getView();
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view6 == null ? null : view6.findViewById(R$id.mRefresh));
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5140K(false);
        }
        List<ShortVideoBean> videoList = videoLocalBean.getVideoList();
        ShortVideoAdapter shortVideoAdapter = this.f24314h;
        if (shortVideoAdapter != null) {
            shortVideoAdapter.setNewData(videoList);
        }
        this.f24319m = true;
        View view7 = getView();
        if (view7 != null) {
            view = view7.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view).m23719l1(videoLocalBean.getPosition());
    }

    /* renamed from: e0 */
    private final void m5509e0(String str) {
        AbstractC3160e m14947c = C3158c.m14947c();
        C7261l.m1865c(str);
        m14947c.m14942a(str).m2454k(C1477v.m20620g(this)).mo2376d(new C6056d(getActivity()));
    }

    /* renamed from: f0 */
    private final void m5508f0() {
        C3158c.m14947c().m14923t().m2454k(C1477v.m20620g(this)).mo2376d(new C6057e(getActivity()));
    }

    /* renamed from: g0 */
    public final void m5507g0() {
        m5502l0();
        C3158c.m14947c().m14938e(this.f24320n, 20).m2454k(C1477v.m20620g(this)).mo2376d(new C6058f(getActivity()));
    }

    /* renamed from: h0 */
    private final void m5506h0() {
        ViewPagerLayoutManager viewPagerLayoutManager = this.f24313g;
        if (viewPagerLayoutManager != null) {
            viewPagerLayoutManager.m5189b3(new C6059g());
        }
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.page.shortVideo.c
            {
                ShortVideoFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
            /* renamed from: g */
            public final void mo5089g(AbstractC6190f abstractC6190f) {
                ShortVideoFragment.m5505i0(ShortVideoFragment.this, abstractC6190f);
            }
        });
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.iv_close);
        }
        ((ImageView) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.h
            {
                ShortVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ShortVideoFragment.m5504j0(ShortVideoFragment.this, view4);
            }
        });
    }

    /* renamed from: i0 */
    public static final void m5505i0(ShortVideoFragment shortVideoFragment, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(shortVideoFragment, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        shortVideoFragment.f24320n = 1;
        shortVideoFragment.m5507g0();
    }

    /* renamed from: j0 */
    public static final void m5504j0(ShortVideoFragment shortVideoFragment, View view) {
        FragmentActivity activity;
        C7261l.m1863e(shortVideoFragment, "this$0");
        if (!(shortVideoFragment.getActivity() instanceof SingleFragmentActivity) || (activity = shortVideoFragment.getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    /* renamed from: l0 */
    private final void m5502l0() {
        if (!ApplicationC5344b.f22811h.m14600i()) {
            if (C7261l.m1867a(this.f24318l, Boolean.TRUE)) {
                m5503k0();
            }
            m5508f0();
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

    /* renamed from: m0 */
    private final void m5501m0() {
        this.f24313g = new ViewPagerLayoutManager(this.f13549b, 1);
        this.f24314h = new ShortVideoAdapter();
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.f24313g);
        }
        ShortVideoAdapter shortVideoAdapter = this.f24314h;
        if (shortVideoAdapter != null) {
            View view3 = getView();
            shortVideoAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
            shortVideoAdapter.setOnItemChildClickListener(this);
            shortVideoAdapter.m7734g(this);
        }
        C6254e.m4957b(Exo2PlayerManager.class);
        C7786c.m177c().m164p(this);
        View view4 = getView();
        ((TextView) (view4 == null ? null : view4.findViewById(R$id.tvBtnHotVideo))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.b
            {
                ShortVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ShortVideoFragment.m5500n0(ShortVideoFragment.this, view5);
            }
        });
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.tvBtnCollect);
        }
        ((TextView) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.a
            {
                ShortVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                ShortVideoFragment.m5499o0(ShortVideoFragment.this, view6);
            }
        });
    }

    /* renamed from: n0 */
    public static final void m5500n0(ShortVideoFragment shortVideoFragment, View view) {
        C7261l.m1863e(shortVideoFragment, "this$0");
        C5377i.m7493u(shortVideoFragment.getContext());
    }

    /* renamed from: o0 */
    public static final void m5499o0(ShortVideoFragment shortVideoFragment, View view) {
        C7261l.m1863e(shortVideoFragment, "this$0");
        C5377i.m7532F(shortVideoFragment.getContext());
    }

    /* renamed from: p0 */
    private final void m5498p0() {
        BulletinView bulletinView = (BulletinView) requireView().findViewById(R.id.bulletin_view);
        CardView cardView = (CardView) requireView().findViewById(R.id.cv_view_win);
        if (!ApplicationC5344b.f22811h.m14600i()) {
            C5383m.m7434i(cardView, bulletinView, "4");
        } else if (cardView == null) {
        } else {
            cardView.setVisibility(8);
        }
    }

    /* renamed from: x0 */
    private final void m5488x0(ShortVideoBean shortVideoBean, LikeButton likeButton, int i) {
        C3158c.m14947c().m14939d(shortVideoBean.getVideo_id()).m2454k(C1477v.m20620g(this)).mo2376d(new C6060h(shortVideoBean, i, likeButton, getActivity()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
        return;
     */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5487y0(int i) {
        try {
            View view = getView();
            String str = null;
            RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
            boolean z = false;
            View childAt = recyclerView == null ? null : recyclerView.getChildAt(0);
            CustomGSYVideoPlayer customGSYVideoPlayer = childAt == null ? null : (CustomGSYVideoPlayer) childAt.findViewById(R.id.video_player);
            C7261l.m1865c(customGSYVideoPlayer);
            if (customGSYVideoPlayer.isInPlayingState()) {
                return;
            }
            if (!customGSYVideoPlayer.m5281b() && !ApplicationC5344b.f22811h.m14600i()) {
                customGSYVideoPlayer.release();
                C5383m.m7426q(getContext());
                return;
            }
            customGSYVideoPlayer.startPlayLogic();
            ShortVideoAdapter shortVideoAdapter = this.f24314h;
            ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
            String video_path = item == null ? null : item.getVideo_path();
            String video_name = item == null ? null : item.getVideo_name();
            if (item != null) {
                str = item.getVideo_id();
            }
            C1481x.m20599j("video_short", video_path, video_name, str);
            if (item != null && item.isNotAddPlay()) {
                z = true;
            }
            m5512b0(customGSYVideoPlayer, item);
            customGSYVideoPlayer.setVideoAllCallBack(new C6061i(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: z0 */
    public final void m5486z0(String str) {
        try {
            C1459g.f6860a.m20681c("ShortVideoFragment", C7261l.m1857k("缓存:", str));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ExoPlayerCacheManager exoPlayerCacheManager = new ExoPlayerCacheManager();
            IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f24321o;
            if (ijkExo2MediaPlayer != null) {
                ijkExo2MediaPlayer.release();
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer2 = new IjkExo2MediaPlayer(this.f13549b);
            this.f24321o = ijkExo2MediaPlayer2;
            exoPlayerCacheManager.doCacheLogic(this.f13549b, ijkExo2MediaPlayer2, str, C5534k.m6984g(), null);
            IjkExo2MediaPlayer ijkExo2MediaPlayer3 = this.f24321o;
            if (ijkExo2MediaPlayer3 != null) {
                ijkExo2MediaPlayer3.prepareAsync();
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer4 = this.f24321o;
            if (ijkExo2MediaPlayer4 == null) {
                return;
            }
            ijkExo2MediaPlayer4.setOnInfoListener(C6071d.f24352a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.limit.cache.p336d.AbstractC5403w
    /* renamed from: C */
    public void mo5537C(LikeButton likeButton, int i) {
        C7261l.m1863e(likeButton, "likeButton");
        this.f24312f = 0;
        ShortVideoAdapter shortVideoAdapter = this.f24314h;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
        C7261l.m1865c(item);
        C7261l.m1864d(item, "mAdapter?.getItem(position)!!");
        m5488x0(item, likeButton, i);
    }

    @Override // com.limit.cache.p336d.AbstractC5403w
    /* renamed from: D */
    public void mo5535D(LikeButton likeButton, int i) {
        C7261l.m1863e(likeButton, "likeButton");
        this.f24312f = 1;
        ShortVideoAdapter shortVideoAdapter = this.f24314h;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
        C7261l.m1865c(item);
        C7261l.m1864d(item, "mAdapter?.getItem(position)!!");
        m5488x0(item, likeButton, i);
    }

    /* renamed from: k0 */
    public final void m5503k0() {
        if (ApplicationC5344b.f22811h.m14600i()) {
            C5540q.f23205a.m6964e();
            return;
        }
        View view = getView();
        View view2 = null;
        ((MarqueeView) (view == null ? null : view.findViewById(R$id.mMarquee))).setVisibility(0);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.mMarquee);
        }
        C7261l.m1864d(view2, "mMarquee");
        C5540q.m6963f((MarqueeView) view2, false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_video, viewGroup, false);
        this.f24311e = inflate;
        return inflate;
    }

    @Override // com.limit.cache.p342ui.fragment.ImmersionFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C6223c.m5016v();
        C7786c.m177c().m162r(this);
    }

    @Override // com.limit.cache.p342ui.fragment.ImmersionFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            C5540q.f23205a.m6964e();
        } else {
            m5503k0();
        }
    }

    @AbstractC7802m
    public final void onHomeLikeEvent(ShortVideoHomeEvent shortVideoHomeEvent) {
        ShortVideoAdapter shortVideoAdapter;
        List<ShortVideoBean> data;
        C7261l.m1863e(shortVideoHomeEvent, "event");
        if (!(getActivity() instanceof MainActivity) || (shortVideoAdapter = this.f24314h) == null || (data = shortVideoAdapter.getData()) == null) {
            return;
        }
        int i = 0;
        for (Object obj : data) {
            int i2 = i + 1;
            if (i < 0) {
                C7170l.m1972o();
            }
            ShortVideoBean shortVideoBean = (ShortVideoBean) obj;
            if (C7261l.m1867a(shortVideoBean.getVideo_id(), shortVideoHomeEvent.getVideoId())) {
                shortVideoBean.set_like(shortVideoHomeEvent.is_like());
                ClickNum clickNum = shortVideoBean.getClickNum();
                if (clickNum != null) {
                    clickNum.setLike(shortVideoHomeEvent.getLikeCount());
                }
                ClickNum clickNum2 = shortVideoBean.getClickNum();
                if (clickNum2 != null) {
                    clickNum2.setComment(shortVideoHomeEvent.getComment());
                }
                ShortVideoAdapter shortVideoAdapter2 = this.f24314h;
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
        C7261l.m1863e(view, "view");
        ShortVideoAdapter shortVideoAdapter = this.f24314h;
        String str2 = null;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
        if (!C3341f.m14558a()) {
            return;
        }
        if (ApplicationC5344b.f22811h.m14597l()) {
            C5377i.m7491w(this.f13549b);
            return;
        }
        switch (view.getId()) {
            case R.id.ivAdd /* 2131362238 */:
                if (!C5530h.m6999b()) {
                    return;
                }
                m5511c0(item);
                return;
            case R.id.iv_avatar /* 2131362254 */:
                if (item == null) {
                    return;
                }
                Context requireContext = requireContext();
                C7261l.m1864d(requireContext, "requireContext()");
                C5377i.m7525M(requireContext, item.getUser_id());
                return;
            case R.id.iv_share /* 2131362316 */:
                m5509e0(item == null ? null : item.getVideo_id());
                video_path = item == null ? null : item.getVideo_path();
                video_name = item == null ? null : item.getVideo_name();
                if (item != null) {
                    str2 = item.getVideo_id();
                }
                str = "video_short_share";
                break;
            case R.id.ll_comment /* 2131362360 */:
                if (this.f24316j != i) {
                    this.f24315i = null;
                }
                if (this.f24315i == null) {
                    String video_id = item == null ? null : item.getVideo_id();
                    String video_name2 = item == null ? null : item.getVideo_name();
                    int i2 = 0;
                    if (item != null && (clickNum = item.getClickNum()) != null) {
                        i2 = clickNum.getComment();
                    }
                    this.f24315i = new ShortVideoCommentDialog(video_id, video_name2, String.valueOf(i2));
                }
                ShortVideoCommentDialog shortVideoCommentDialog2 = this.f24315i;
                Boolean valueOf = shortVideoCommentDialog2 == null ? null : Boolean.valueOf(shortVideoCommentDialog2.isAdded());
                C7261l.m1865c(valueOf);
                if (!valueOf.booleanValue() && (shortVideoCommentDialog = this.f24315i) != null) {
                    shortVideoCommentDialog.show(getChildFragmentManager(), "inputDialog");
                }
                this.f24316j = i;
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
        C1481x.m20599j(str, video_path, video_name, str2);
    }

    @Override // com.limit.cache.p342ui.fragment.ImmersionFragment, com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6223c.m5018t();
        this.f24318l = Boolean.FALSE;
    }

    @AbstractC7802m
    public final void onPersonFollowEvent(PersonFollowEvent personFollowEvent) {
        C7261l.m1863e(personFollowEvent, "status");
        m5534D0(personFollowEvent.getUserId(), personFollowEvent.getStatus());
    }

    @AbstractC7802m
    public final void onSendCommentEvent(C1448a c1448a) {
        ClickNum clickNum;
        ShortVideoAdapter shortVideoAdapter = this.f24314h;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(this.f24316j);
        if (item == null || (clickNum = item.getClickNum()) == null) {
            return;
        }
        clickNum.setComment(clickNum.getComment() + 1);
        ShortVideoAdapter shortVideoAdapter2 = this.f24314h;
        if (shortVideoAdapter2 == null) {
            return;
        }
        shortVideoAdapter2.notifyItemChanged(this.f24316j, 2);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        m5501m0();
        m5506h0();
        m5510d0();
    }

    @Override // com.limit.cache.p342ui.fragment.ImmersionFragment, com.limit.cache.p336d.AbstractC5399s
    /* renamed from: q */
    public void mo5497q() {
        super.mo5497q();
        this.f24318l = Boolean.TRUE;
        C7786c.m177c().m168l(new VideoPauseEvent(0));
    }

    @Override // com.limit.cache.p342ui.fragment.ImmersionFragment, com.limit.cache.p336d.AbstractC5399s
    /* renamed from: r */
    public void mo5495r() {
        super.mo5495r();
        this.f24318l = Boolean.FALSE;
        C6223c.m5018t();
        C7786c.m177c().m168l(new VideoPauseEvent(1));
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        m5532F0();
        m5502l0();
        m5498p0();
    }
}
