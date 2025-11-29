package com.limit.cache.p343ui.page.shortVideo;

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
import com.basics.frame.base.ApplicationC3307b;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.ClickNum;
import com.basics.frame.bean.ShortVideoBean;
import com.basics.frame.bean.ShortVideoHomeEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.VideoLocalBean;
import com.basics.frame.widget.C3323f;
import com.bumptech.glide.load.p281q.p282d.C3785r;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.like.LikeButton;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ShortVideoAdapter;
import com.limit.cache.bean.VideoPauseEvent;
import com.limit.cache.dialog.ShortVideoCommentDialog;
import com.limit.cache.dialog.VipPayTipsDialog;
import com.limit.cache.p337d.AbstractC5378w;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p339f.C5446d;
import com.limit.cache.p341h.C5504h;
import com.limit.cache.p341h.C5508k;
import com.limit.cache.p341h.C5514q;
import com.limit.cache.p343ui.fragment.ImmersionFragment;
import com.limit.cache.p343ui.page.main.MainActivity;
import com.limit.cache.p343ui.page.shortVideo.ShortVideoFragment;
import com.limit.cache.p343ui.widget.AbstractC6116g;
import com.limit.cache.p343ui.widget.CustomGSYVideoPlayer;
import com.limit.cache.p343ui.widget.MarqueeView;
import com.limit.cache.p343ui.widget.ViewPagerLayoutManager;
import com.limit.shortvideo.p348dc.ActionStatus;
import com.limit.shortvideo.p348dc.FansEvent;
import com.limit.shortvideo.p348dc.LikeVideo;
import com.limit.shortvideo.p348dc.PersonFollowEvent;
import com.limit.shortvideo.p348dc.ShortVideoIsPlay;
import com.limit.shortvideo.p348dc.ShortVideoShare;
import com.limit.shortvideo.p348dc.UpLoadLimit;
import com.limit.shortvideo.p348dc.VideoInfo;
import com.limit.shortvideo.p348dc.VideoShortAd;
import com.limit.shortvideo.p348dc.VideoShortAdItem;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.shuyu.gsyvideoplayer.C6196c;
import com.shuyu.gsyvideoplayer.p359m.C6211b;
import com.shuyu.gsyvideoplayer.p361o.C6227e;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1425a;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p092k.C1430a;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.AbstractC3142e;
import p063c.p242k.p243a.p244e.C3140c;
import p423f.p426c0.C7086i;
import p423f.p426c0.C7095p;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p478me.bakumon.library.view.BulletinView;
import p485tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import p485tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import p485tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

@Route(path = "/app/ShortVideoFragment")
/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment */
/* loaded from: classes.dex */
public final class ShortVideoFragment extends ImmersionFragment implements BaseQuickAdapter.OnItemChildClickListener, AbstractC5378w {

    /* renamed from: d */
    public static final C6025a f22158d = new C6025a(null);

    /* renamed from: e */
    private View f22159e;

    /* renamed from: f */
    private int f22160f;

    /* renamed from: g */
    private ViewPagerLayoutManager f22161g;

    /* renamed from: h */
    private ShortVideoAdapter f22162h;

    /* renamed from: i */
    private ShortVideoCommentDialog f22163i;

    /* renamed from: j */
    private int f22164j;

    /* renamed from: k */
    private int f22165k;

    /* renamed from: m */
    private boolean f22167m;

    /* renamed from: o */
    private IjkExo2MediaPlayer f22169o;

    /* renamed from: l */
    private Boolean f22166l = Boolean.TRUE;

    /* renamed from: n */
    private int f22168n = 1;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C6025a {
        private C6025a() {
        }

        public /* synthetic */ C6025a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C6026b extends AbstractC3141d<ShortVideoIsPlay> {

        /* renamed from: d */
        final /* synthetic */ CustomGSYVideoPlayer f22170d;

        /* renamed from: e */
        final /* synthetic */ ShortVideoFragment f22171e;

        /* renamed from: f */
        final /* synthetic */ ShortVideoBean f22172f;

        /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$b$a */
        /* loaded from: classes.dex */
        public static final class C6027a implements VipPayTipsDialog.AbstractC5402b {

            /* renamed from: a */
            final /* synthetic */ ShortVideoFragment f22173a;

            C6027a(ShortVideoFragment shortVideoFragment) {
                this.f22173a = shortVideoFragment;
            }

            @Override // com.limit.cache.dialog.VipPayTipsDialog.AbstractC5402b
            /* renamed from: a */
            public void mo20927a() {
                C5352i.m23805G(this.f22173a.getContext());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6026b(CustomGSYVideoPlayer customGSYVideoPlayer, ShortVideoFragment shortVideoFragment, ShortVideoBean shortVideoBean, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            this.f22170d = customGSYVideoPlayer;
            this.f22171e = shortVideoFragment;
            this.f22172f = shortVideoBean;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            C7234l.m30617e(str, "msg");
            this.f22170d.release();
            this.f22170d.setVideoEnable(false);
            C1463x c1463x = C1463x.f6874a;
            ShortVideoBean shortVideoBean = this.f22172f;
            String str2 = null;
            String video_path = shortVideoBean == null ? null : shortVideoBean.getVideo_path();
            ShortVideoBean shortVideoBean2 = this.f22172f;
            if (shortVideoBean2 != null) {
                str2 = shortVideoBean2.getVideo_name();
            }
            c1463x.mo6792i("key_long_interface_error", video_path, str2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: f */
        public void mo10576f(Throwable th, String str) {
            String m30304f;
            Auth mo12199b;
            super.mo10576f(th, str);
            StringBuilder sb = new StringBuilder();
            sb.append("短视频播放错误，\n接口报错：");
            sb.append((Object) C5354k.m23868h());
            sb.append("/api/movie/addPlay,\n参数id=");
            sb.append(this.f22171e.getId());
            sb.append("  \nmsg=+");
            sb.append((Object) str);
            sb.append(" userId=+");
            ApplicationC3307b applicationC3307b = ApplicationC3307b.f13548a;
            String str2 = null;
            if (applicationC3307b != null && (mo12199b = applicationC3307b.mo12199b()) != null) {
                str2 = mo12199b.getUser_id();
            }
            sb.append((Object) str2);
            m30304f = C7086i.m30304f(sb.toString());
            C1463x c1463x = C1463x.f6874a;
            ApplicationC3307b applicationC3307b2 = ApplicationC3307b.f13548a;
            C7234l.m30616d(applicationC3307b2, "appContext");
            c1463x.mo6789f(applicationC3307b2, m30304f);
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(ShortVideoIsPlay shortVideoIsPlay) {
            C7234l.m30617e(shortVideoIsPlay, C6448am.f23979aH);
            boolean z = false;
            if (shortVideoIsPlay.getVideoNum() == 0) {
                this.f22170d.release();
                this.f22170d.setVideoEnable(false);
                ShortVideoFragment shortVideoFragment = this.f22171e;
                C5358m.m23909r(shortVideoFragment.f13543b, new C6027a(shortVideoFragment));
            } else {
                ShortVideoBean shortVideoBean = this.f22172f;
                if (shortVideoBean != null) {
                    shortVideoBean.setNotAddPlay(true);
                }
            }
            if (shortVideoIsPlay.is_comment() == 1) {
                z = true;
            }
            C1425a.f6837h = z;
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C6028c extends AbstractC3141d<ActionStatus> {

        /* renamed from: e */
        final /* synthetic */ ShortVideoBean f22175e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6028c(ShortVideoBean shortVideoBean, FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            ShortVideoFragment.this = r1;
            this.f22175e = shortVideoBean;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(ActionStatus actionStatus) {
            C7234l.m30617e(actionStatus, "status");
            ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            ShortVideoBean shortVideoBean = this.f22175e;
            shortVideoFragment.m26355D0(shortVideoBean == null ? null : shortVideoBean.getUser_id(), actionStatus.getStatus());
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$d */
    /* loaded from: classes.dex */
    public static final class C6029d extends AbstractC3141d<ShortVideoShare> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6029d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
            ShortVideoFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(ShortVideoShare shortVideoShare) {
            C7234l.m30617e(shortVideoShare, C6448am.f23979aH);
            C1464y.m7449b(shortVideoShare.getShare_desc() + ' ' + shortVideoShare.getShare_describe(), ShortVideoFragment.this.f13543b);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$e */
    /* loaded from: classes.dex */
    public static final class C6030e extends AbstractC3141d<VideoShortAd> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6030e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(VideoShortAd videoShortAd) {
            List<VideoShortAdItem> list;
            boolean m30315m;
            View view;
            int i;
            boolean m30315m2;
            boolean m30315m3;
            boolean m30315m4;
            if (videoShortAd == null || (list = videoShortAd.getList()) == null) {
                return;
            }
            ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            for (VideoShortAdItem videoShortAdItem : list) {
                m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, videoShortAdItem.getPlace(), true);
                View view2 = null;
                if (m30315m) {
                    view = shortVideoFragment.getView();
                    if (view != null) {
                        i = R$id.ivAdShortTop2;
                        view2 = view.findViewById(i);
                    }
                    shortVideoFragment.m26358G0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                } else {
                    m30315m2 = C7095p.m30315m("2", videoShortAdItem.getPlace(), true);
                    if (m30315m2) {
                        view = shortVideoFragment.getView();
                        if (view != null) {
                            i = R$id.ivAdShortTop3;
                            view2 = view.findViewById(i);
                        }
                        shortVideoFragment.m26358G0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                    } else {
                        m30315m3 = C7095p.m30315m("3", videoShortAdItem.getPlace(), true);
                        if (m30315m3) {
                            view = shortVideoFragment.getView();
                            if (view != null) {
                                i = R$id.ivAdShortTop1;
                                view2 = view.findViewById(i);
                            }
                            shortVideoFragment.m26358G0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                        } else {
                            m30315m4 = C7095p.m30315m("4", videoShortAdItem.getPlace(), true);
                            if (m30315m4) {
                                view = shortVideoFragment.getView();
                                if (view != null) {
                                    i = R$id.ivAdShortRight;
                                    view2 = view.findViewById(i);
                                }
                                shortVideoFragment.m26358G0((ImageView) view2, videoShortAdItem.getRestriction(), videoShortAdItem.getImg_url(), videoShortAdItem.getLink(), videoShortAdItem.getId());
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$f */
    /* loaded from: classes.dex */
    public static final class C6031f extends AbstractC3141d<VideoInfo> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6031f(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
        }

        /* renamed from: j */
        public static final void m26419j(ShortVideoFragment shortVideoFragment, View view) {
            C7234l.m30617e(shortVideoFragment, "this$0");
            shortVideoFragment.f22168n = 1;
            shortVideoFragment.m26382g0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            View emptyView;
            LinearLayout linearLayout;
            ShortVideoFragment.this.f22167m = false;
            View view = ShortVideoFragment.this.getView();
            View view2 = null;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            View view3 = ShortVideoFragment.this.getView();
            ((ProgressBar) (view3 == null ? null : view3.findViewById(R$id.progressBar))).setVisibility(8);
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f22162h;
            if (shortVideoAdapter != null) {
                View view4 = ShortVideoFragment.this.getView();
                if (view4 != null) {
                    view2 = view4.findViewById(R$id.recyclerView);
                }
                shortVideoAdapter.setEmptyView(R.layout.layout_empty2, (ViewGroup) view2);
            }
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f22162h;
            if (shortVideoAdapter2 == null || (emptyView = shortVideoAdapter2.getEmptyView()) == null || (linearLayout = (LinearLayout) emptyView.findViewById(R.id.ll_error)) == null) {
                return;
            }
            final ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ShortVideoFragment.C6031f.m26419j(shortVideoFragment, view5);
                }
            });
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: k */
        public void mo10577g(VideoInfo videoInfo) {
            C7234l.m30617e(videoInfo, "info");
            ShortVideoFragment.this.f22167m = false;
            ShortVideoFragment.this.m26353B0(videoInfo.getVideo());
            View view = ShortVideoFragment.this.getView();
            View view2 = null;
            ((ProgressBar) (view == null ? null : view.findViewById(R$id.progressBar))).setVisibility(8);
            List<ShortVideoBean> video = videoInfo.getVideo();
            View view3 = ShortVideoFragment.this.getView();
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.mRefresh));
            if (smartRefreshLayout != null) {
                smartRefreshLayout.mo22393w();
            }
            if (ShortVideoFragment.this.f22168n != 1) {
                ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f22162h;
                if (shortVideoAdapter == null) {
                    return;
                }
                shortVideoAdapter.addData((Collection) video);
                return;
            }
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f22162h;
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
    public static final class C6032g implements AbstractC6116g {
        C6032g() {
            ShortVideoFragment.this = r1;
        }

        @Override // com.limit.cache.p343ui.widget.AbstractC6116g
        /* renamed from: a */
        public void mo21372a(boolean z, int i) {
            int i2 = !z ? 1 : 0;
            if (ShortVideoFragment.this.f22165k + 1 != i) {
                C1441g.C1442a c1442a = C1441g.f6854a;
                c1442a.mo6767c("ShortVideoFragment", "释放位置:" + i + " 下一页:" + z);
                ShortVideoFragment.this.m26356E0(i2);
            }
        }

        @Override // com.limit.cache.p343ui.widget.AbstractC6116g
        /* renamed from: b */
        public void mo21373b() {
            C1441g.f6854a.mo6767c("ShortVideoFragment", "onInitComplete");
            if (C7234l.m30613a(ShortVideoFragment.this.f22166l, Boolean.TRUE)) {
                ShortVideoFragment.this.m26399y0(0);
            }
        }

        @Override // com.limit.cache.p343ui.widget.AbstractC6116g
        /* renamed from: c */
        public void mo21374c(int i, boolean z, boolean z2) {
            Integer valueOf;
            C1441g.C1442a c1442a = C1441g.f6854a;
            c1442a.mo6767c("ShortVideoFragment", "选中位置:" + i + "  是否是滑动到底部:" + z + "   是否是滑动到顶部" + z2);
            ShortVideoFragment.this.f22165k = i;
            if (C7234l.m30613a(ShortVideoFragment.this.f22166l, Boolean.TRUE)) {
                ShortVideoFragment.this.m26399y0(i);
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer = ShortVideoFragment.this.f22169o;
            if (ijkExo2MediaPlayer != null) {
                ijkExo2MediaPlayer.release();
            }
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f22162h;
            C7234l.m30615c(shortVideoAdapter == null ? null : Integer.valueOf(shortVideoAdapter.getItemCount()));
            if (i == valueOf.intValue() - 10 && !ShortVideoFragment.this.f22167m) {
                c1442a.mo6767c("ShortVideoFragment", "加载下一页数据");
            } else if (!z || ShortVideoFragment.this.f22167m) {
                return;
            }
            ShortVideoFragment.this.f22168n++;
            ShortVideoFragment.this.f22167m = true;
            ShortVideoFragment.this.m26382g0();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$h */
    /* loaded from: classes.dex */
    public static final class C6033h extends AbstractC3141d<LikeVideo> {

        /* renamed from: e */
        final /* synthetic */ ShortVideoBean f22181e;

        /* renamed from: f */
        final /* synthetic */ int f22182f;

        /* renamed from: g */
        final /* synthetic */ LikeButton f22183g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6033h(ShortVideoBean shortVideoBean, int i, LikeButton likeButton, FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
            ShortVideoFragment.this = r1;
            this.f22181e = shortVideoBean;
            this.f22182f = i;
            this.f22183g = likeButton;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            ShortVideoBean item;
            ClickNum clickNum;
            C7234l.m30617e(str, "msg");
            super.mo10575e(str);
            ClickNum clickNum2 = this.f22181e.getClickNum();
            boolean z = false;
            if (clickNum2 != null) {
                ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f22162h;
                clickNum2.setLike((shortVideoAdapter == null || (item = shortVideoAdapter.getItem(ShortVideoFragment.this.f22165k)) == null || (clickNum = item.getClickNum()) == null) ? 0 : clickNum.getLike());
            }
            LikeButton likeButton = this.f22183g;
            if (ShortVideoFragment.this.f22160f != 1) {
                z = true;
            }
            likeButton.setLiked(Boolean.valueOf(z));
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(LikeVideo likeVideo) {
            ClickNum clickNum;
            int like;
            C7234l.m30617e(likeVideo, C6448am.f23979aH);
            if (ShortVideoFragment.this.f22160f == 1) {
                this.f22181e.set_like(1);
                clickNum = this.f22181e.getClickNum();
                if (clickNum != null) {
                    String.valueOf(clickNum.getLike() + 1);
                    if (clickNum.getLike() >= 0) {
                        like = clickNum.getLike() + 1;
                        clickNum.setLike(like);
                    }
                }
            } else {
                this.f22181e.set_like(0);
                clickNum = this.f22181e.getClickNum();
                if (clickNum != null && clickNum.getLike() > 0) {
                    like = clickNum.getLike() - 1;
                    clickNum.setLike(like);
                }
            }
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f22162h;
            if (shortVideoAdapter != null) {
                shortVideoAdapter.notifyItemChanged(this.f22182f, 1);
            }
            if (ShortVideoFragment.this.getActivity() instanceof SingleFragmentActivity) {
                C7759c m32683c = C7759c.m32683c();
                String video_id = this.f22181e.getVideo_id();
                ClickNum clickNum2 = this.f22181e.getClickNum();
                Integer num = null;
                Integer valueOf = clickNum2 == null ? null : Integer.valueOf(clickNum2.getLike());
                C7234l.m30615c(valueOf);
                int intValue = valueOf.intValue();
                ClickNum clickNum3 = this.f22181e.getClickNum();
                if (clickNum3 != null) {
                    num = Integer.valueOf(clickNum3.getComment());
                }
                C7234l.m30615c(num);
                m32683c.mo26425l(new ShortVideoHomeEvent(video_id, intValue, num.intValue(), this.f22181e.is_like()));
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$i */
    /* loaded from: classes.dex */
    public static final class C6034i extends C6211b {

        /* renamed from: b */
        final /* synthetic */ int f22185b;

        C6034i(int i) {
            ShortVideoFragment.this = r1;
            this.f22185b = i;
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
        /* renamed from: F */
        public void mo19266F(String str, Object... objArr) {
            ShortVideoBean item;
            ShortVideoBean item2;
            List<ShortVideoBean> data;
            C7234l.m30617e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
            C7234l.m30617e(objArr, "objects");
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f22162h;
            String str2 = null;
            C5354k.m23861H((shortVideoAdapter == null || (item = shortVideoAdapter.getItem(this.f22185b)) == null) ? null : item.getVideo_id());
            int i = this.f22185b;
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f22162h;
            int i2 = 0;
            if (shortVideoAdapter2 != null && (data = shortVideoAdapter2.getData()) != null) {
                i2 = data.size() - 1;
            }
            if (i < i2) {
                ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
                ShortVideoAdapter shortVideoAdapter3 = shortVideoFragment.f22162h;
                if (shortVideoAdapter3 != null && (item2 = shortVideoAdapter3.getItem(this.f22185b + 1)) != null) {
                    str2 = item2.getVideo_path();
                }
                shortVideoFragment.m26400z0(str2);
            }
        }

        @Override // com.shuyu.gsyvideoplayer.p359m.C6211b, com.shuyu.gsyvideoplayer.p359m.AbstractC6218i
        /* renamed from: o */
        public void mo19269o(String str, Object... objArr) {
            ShortVideoBean item;
            ShortVideoBean item2;
            C7234l.m30617e(objArr, "objects");
            super.mo19269o(str, Arrays.copyOf(objArr, objArr.length));
            C1463x c1463x = C1463x.f6874a;
            ShortVideoAdapter shortVideoAdapter = ShortVideoFragment.this.f22162h;
            String str2 = null;
            String video_path = (shortVideoAdapter == null || (item = shortVideoAdapter.getItem(this.f22185b)) == null) ? null : item.getVideo_path();
            ShortVideoAdapter shortVideoAdapter2 = ShortVideoFragment.this.f22162h;
            if (shortVideoAdapter2 != null && (item2 = shortVideoAdapter2.getItem(this.f22185b)) != null) {
                str2 = item2.getVideo_name();
            }
            c1463x.mo6792i("key_short_play_error", video_path, str2);
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoFragment$j */
    /* loaded from: classes.dex */
    public static final class C6035j extends AbstractC3141d<UpLoadLimit> {
        C6035j(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            C7234l.m30617e(str, "msg");
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(UpLoadLimit upLoadLimit) {
            C5354k.f20744a.mo20830E(upLoadLimit);
        }
    }

    /* renamed from: A0 */
    public static final boolean m26352A0(IMediaPlayer iMediaPlayer, int i, int i2) {
        C1441g.C1442a c1442a;
        Integer valueOf;
        String str;
        if (i == 701) {
            c1442a = C1441g.f6854a;
            valueOf = Integer.valueOf(i2);
            str = "缓存开始:";
        } else if (i != 702) {
            return false;
        } else {
            c1442a = C1441g.f6854a;
            valueOf = Integer.valueOf(i2);
            str = "缓存结束:";
        }
        c1442a.mo6767c("ShortVideoFragment", C7234l.m30623k(str, valueOf));
        return false;
    }

    /* renamed from: B0 */
    public final void m26353B0(final List<ShortVideoBean> list) {
        new Thread(new Runnable() { // from class: com.limit.cache.ui.page.shortVideo.f
            @Override // java.lang.Runnable
            public final void run() {
                ShortVideoFragment.m26354C0(list, this);
            }
        }).start();
    }

    /* renamed from: C0 */
    public static final void m26354C0(List list, ShortVideoFragment shortVideoFragment) {
        C7234l.m30617e(shortVideoFragment, "this$0");
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortVideoBean shortVideoBean = (ShortVideoBean) it.next();
            String str = null;
            if (!TextUtils.isEmpty(shortVideoBean == null ? null : shortVideoBean.getVideo_img())) {
                C1427c.C1428a c1428a = C1427c.f6839a;
                Context context = shortVideoFragment.getContext();
                if (shortVideoBean != null) {
                    str = shortVideoBean.getVideo_img();
                }
                c1428a.mo6746l(context, str);
            }
        }
    }

    /* renamed from: D0 */
    public final void m26355D0(String str, int i) {
        List<ShortVideoBean> data;
        ShortVideoAdapter shortVideoAdapter = this.f22162h;
        if (shortVideoAdapter != null && (data = shortVideoAdapter.getData()) != null) {
            for (ShortVideoBean shortVideoBean : data) {
                if (C7234l.m30613a(str, shortVideoBean.getUser_id())) {
                    if (i == 1) {
                        shortVideoBean.set_attention(1);
                    } else {
                        shortVideoBean.set_attention(0);
                    }
                }
            }
        }
        C7759c.m32683c().mo26425l(new FansEvent());
        ShortVideoAdapter shortVideoAdapter2 = this.f22162h;
        if (shortVideoAdapter2 == null) {
            return;
        }
        shortVideoAdapter2.notifyItemChanged(this.f22165k, 0);
    }

    /* renamed from: E0 */
    public final void m26356E0(int i) {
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
    private final void m26357F0() {
        C3140c.m14823c().mo10598s().mo24599k(C1459v.m7425g(this)).mo24598d(new C6035j(getActivity()));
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
    public final void m26358G0(final ImageView imageView, String str, String str2, final String str3, final String str4) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean m30315m;
        boolean m30315m2;
        boolean m30315m3;
        boolean m30315m4;
        if (!ApplicationC5319b.f20658h.mo12206i()) {
            m30315m4 = C7095p.m30315m("4", str, true);
            if (m30315m4) {
                z = true;
                if (!ApplicationC5319b.f20658h.mo12209l()) {
                    m30315m3 = C7095p.m30315m("3", str, true);
                    if (m30315m3) {
                        z2 = true;
                        if (ApplicationC5319b.f20658h.mo12209l()) {
                            m30315m2 = C7095p.m30315m("2", str, true);
                            if (m30315m2) {
                                z3 = true;
                                m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, str, true);
                                if (z2 && !z && !z3 && !m30315m) {
                                    if (imageView == null) {
                                        return;
                                    }
                                    imageView.setVisibility(8);
                                    return;
                                }
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                }
                                C1427c.f6839a.mo6739c(imageView, str2, R.drawable.default_image_oval, new C3785r());
                                if (imageView != null) {
                                    return;
                                }
                                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.g
                                    {
                                        ShortVideoFragment.this = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ShortVideoFragment.m26359H0(ShortVideoFragment.this, str4, imageView, str3, view);
                                    }
                                });
                                return;
                            }
                        }
                        z3 = false;
                        m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, str, true);
                        if (z2) {
                        }
                        if (imageView != null) {
                        }
                        C1427c.f6839a.mo6739c(imageView, str2, R.drawable.default_image_oval, new C3785r());
                        if (imageView != null) {
                        }
                    }
                }
                z2 = false;
                if (ApplicationC5319b.f20658h.mo12209l()) {
                }
                z3 = false;
                m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, str, true);
                if (z2) {
                }
                if (imageView != null) {
                }
                C1427c.f6839a.mo6739c(imageView, str2, R.drawable.default_image_oval, new C3785r());
                if (imageView != null) {
                }
            }
        }
        z = false;
        if (!ApplicationC5319b.f20658h.mo12209l()) {
        }
        z2 = false;
        if (ApplicationC5319b.f20658h.mo12209l()) {
        }
        z3 = false;
        m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, str, true);
        if (z2) {
        }
        if (imageView != null) {
        }
        C1427c.f6839a.mo6739c(imageView, str2, R.drawable.default_image_oval, new C3785r());
        if (imageView != null) {
        }
    }

    /* renamed from: H0 */
    public static final void m26359H0(ShortVideoFragment shortVideoFragment, String str, ImageView imageView, String str2, View view) {
        C7234l.m30617e(shortVideoFragment, "this$0");
        C5446d.f20950a.mo21080c((Activity) shortVideoFragment.getContext(), str);
        int id = imageView.getId();
        View view2 = shortVideoFragment.getView();
        if (id == ((ImageView) (view2 == null ? null : view2.findViewById(R$id.ivAdShortTop1))).getId()) {
            C5352i.m23805G(shortVideoFragment.getContext());
        } else if (str2 == null) {
        } else {
            C5352i.m23833k(shortVideoFragment.requireContext(), str2, "91探探");
        }
    }

    /* renamed from: b0 */
    private final void m26377b0(CustomGSYVideoPlayer customGSYVideoPlayer, ShortVideoBean shortVideoBean) {
        C3140c.m14823c().mo10581b(String.valueOf(shortVideoBean == null ? null : shortVideoBean.getVideo_id())).mo24599k(C1459v.m7425g(this)).mo24598d(new C6026b(customGSYVideoPlayer, this, shortVideoBean, getActivity()));
    }

    /* renamed from: c0 */
    private final void m26378c0(ShortVideoBean shortVideoBean) {
        String user_id;
        AbstractC3142e m14823c = C3140c.m14823c();
        String str = "";
        if (shortVideoBean != null && (user_id = shortVideoBean.getUser_id()) != null) {
            str = user_id;
        }
        m14823c.mo10592m(str).mo24599k(C1459v.m7425g(this)).mo24598d(new C6028c(shortVideoBean, getActivity()));
    }

    /* renamed from: d0 */
    private final void m26379d0() {
        Bundle arguments = getArguments();
        View view = null;
        VideoLocalBean videoLocalBean = arguments == null ? null : (VideoLocalBean) arguments.getParcelable("data");
        if (videoLocalBean == null) {
            View view2 = getView();
            if (view2 != null) {
                view = view2.findViewById(R$id.progressBar);
            }
            ((ProgressBar) view).setVisibility(0);
            m26382g0();
            m26390p0();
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
            smartRefreshLayout.mo22352K(false);
        }
        List<ShortVideoBean> videoList = videoLocalBean.getVideoList();
        ShortVideoAdapter shortVideoAdapter = this.f22162h;
        if (shortVideoAdapter != null) {
            shortVideoAdapter.setNewData(videoList);
        }
        this.f22167m = true;
        View view7 = getView();
        if (view7 != null) {
            view = view7.findViewById(R$id.recyclerView);
        }
        ((RecyclerView) view).mo3848l1(videoLocalBean.getPosition());
    }

    /* renamed from: e0 */
    private final void m26380e0(String str) {
        AbstractC3142e m14823c = C3140c.m14823c();
        C7234l.m30615c(str);
        m14823c.mo10580a(str).mo24599k(C1459v.m7425g(this)).mo24598d(new C6029d(getActivity()));
    }

    /* renamed from: f0 */
    private final void m26381f0() {
        C3140c.m14823c().mo10599t().mo24599k(C1459v.m7425g(this)).mo24598d(new C6030e(getActivity()));
    }

    /* renamed from: g0 */
    public final void m26382g0() {
        m26386l0();
        C3140c.m14823c().mo10584e(this.f22168n, 20).mo24599k(C1459v.m7425g(this)).mo24598d(new C6031f(getActivity()));
    }

    /* renamed from: h0 */
    private final void m26383h0() {
        ViewPagerLayoutManager viewPagerLayoutManager = this.f22161g;
        if (viewPagerLayoutManager != null) {
            viewPagerLayoutManager.mo21957b3(new C6032g());
        }
        View view = getView();
        View view2 = null;
        ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.mRefresh))).mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.page.shortVideo.c
            {
                ShortVideoFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
            /* renamed from: g */
            public final void mo20900g(AbstractC6163f abstractC6163f) {
                ShortVideoFragment.m26384i0(ShortVideoFragment.this, abstractC6163f);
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
                ShortVideoFragment.m26385j0(ShortVideoFragment.this, view4);
            }
        });
    }

    /* renamed from: i0 */
    public static final void m26384i0(ShortVideoFragment shortVideoFragment, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(shortVideoFragment, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        shortVideoFragment.f22168n = 1;
        shortVideoFragment.m26382g0();
    }

    /* renamed from: j0 */
    public static final void m26385j0(ShortVideoFragment shortVideoFragment, View view) {
        FragmentActivity activity;
        C7234l.m30617e(shortVideoFragment, "this$0");
        if (!(shortVideoFragment.getActivity() instanceof SingleFragmentActivity) || (activity = shortVideoFragment.getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    /* renamed from: l0 */
    private final void m26386l0() {
        if (!ApplicationC5319b.f20658h.mo12206i()) {
            if (C7234l.m30613a(this.f22166l, Boolean.TRUE)) {
                mo21712k0();
            }
            m26381f0();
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
    private final void m26387m0() {
        this.f22161g = new ViewPagerLayoutManager(this.f13543b, 1);
        this.f22162h = new ShortVideoAdapter();
        View view = getView();
        View view2 = null;
        RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.f22161g);
        }
        ShortVideoAdapter shortVideoAdapter = this.f22162h;
        if (shortVideoAdapter != null) {
            View view3 = getView();
            shortVideoAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
            shortVideoAdapter.setOnItemChildClickListener(this);
            shortVideoAdapter.mo19305g(this);
        }
        C6227e.m27079b(Exo2PlayerManager.class);
        C7759c.m32683c().mo26426p(this);
        View view4 = getView();
        ((TextView) (view4 == null ? null : view4.findViewById(R$id.tvBtnHotVideo))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.b
            {
                ShortVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ShortVideoFragment.m26388n0(ShortVideoFragment.this, view5);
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
                ShortVideoFragment.m26389o0(ShortVideoFragment.this, view6);
            }
        });
    }

    /* renamed from: n0 */
    public static final void m26388n0(ShortVideoFragment shortVideoFragment, View view) {
        C7234l.m30617e(shortVideoFragment, "this$0");
        C5352i.m23843u(shortVideoFragment.getContext());
    }

    /* renamed from: o0 */
    public static final void m26389o0(ShortVideoFragment shortVideoFragment, View view) {
        C7234l.m30617e(shortVideoFragment, "this$0");
        C5352i.m23804F(shortVideoFragment.getContext());
    }

    /* renamed from: p0 */
    private final void m26390p0() {
        BulletinView bulletinView = (BulletinView) requireView().findViewById(R.id.bulletin_view);
        CardView cardView = (CardView) requireView().findViewById(R.id.cv_view_win);
        if (!ApplicationC5319b.f20658h.mo12206i()) {
            C5358m.m23901i(cardView, bulletinView, "4");
        } else if (cardView == null) {
        } else {
            cardView.setVisibility(8);
        }
    }

    /* renamed from: x0 */
    private final void m26398x0(ShortVideoBean shortVideoBean, LikeButton likeButton, int i) {
        C3140c.m14823c().mo10583d(shortVideoBean.getVideo_id()).mo24599k(C1459v.m7425g(this)).mo24598d(new C6033h(shortVideoBean, i, likeButton, getActivity()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
        return;
     */
    /* renamed from: y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m26399y0(int i) {
        try {
            View view = getView();
            String str = null;
            RecyclerView recyclerView = (RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView));
            boolean z = false;
            View childAt = recyclerView == null ? null : recyclerView.getChildAt(0);
            CustomGSYVideoPlayer customGSYVideoPlayer = childAt == null ? null : (CustomGSYVideoPlayer) childAt.findViewById(R.id.video_player);
            C7234l.m30615c(customGSYVideoPlayer);
            if (customGSYVideoPlayer.isInPlayingState()) {
                return;
            }
            if (!customGSYVideoPlayer.mo21824b() && !ApplicationC5319b.f20658h.mo12206i()) {
                customGSYVideoPlayer.release();
                C5358m.m23908q(getContext());
                return;
            }
            customGSYVideoPlayer.startPlayLogic();
            ShortVideoAdapter shortVideoAdapter = this.f22162h;
            ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
            String video_path = item == null ? null : item.getVideo_path();
            String video_name = item == null ? null : item.getVideo_name();
            if (item != null) {
                str = item.getVideo_id();
            }
            C1463x.m7437j("video_short", video_path, video_name, str);
            if (item != null && item.isNotAddPlay()) {
                z = true;
            }
            m26377b0(customGSYVideoPlayer, item);
            customGSYVideoPlayer.setVideoAllCallBack(new C6034i(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: z0 */
    public final void m26400z0(String str) {
        try {
            C1441g.f6854a.mo6767c("ShortVideoFragment", C7234l.m30623k("缓存:", str));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ExoPlayerCacheManager exoPlayerCacheManager = new ExoPlayerCacheManager();
            IjkExo2MediaPlayer ijkExo2MediaPlayer = this.f22169o;
            if (ijkExo2MediaPlayer != null) {
                ijkExo2MediaPlayer.release();
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer2 = new IjkExo2MediaPlayer(this.f13543b);
            this.f22169o = ijkExo2MediaPlayer2;
            exoPlayerCacheManager.doCacheLogic(this.f13543b, ijkExo2MediaPlayer2, str, C5508k.m24457g(), null);
            IjkExo2MediaPlayer ijkExo2MediaPlayer3 = this.f22169o;
            if (ijkExo2MediaPlayer3 != null) {
                ijkExo2MediaPlayer3.prepareAsync();
            }
            IjkExo2MediaPlayer ijkExo2MediaPlayer4 = this.f22169o;
            if (ijkExo2MediaPlayer4 == null) {
                return;
            }
            ijkExo2MediaPlayer4.setOnInfoListener(C6044d.f22200a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.limit.cache.p337d.AbstractC5378w
    /* renamed from: C */
    public void mo20871C(LikeButton likeButton, int i) {
        C7234l.m30617e(likeButton, "likeButton");
        this.f22160f = 0;
        ShortVideoAdapter shortVideoAdapter = this.f22162h;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
        C7234l.m30615c(item);
        C7234l.m30616d(item, "mAdapter?.getItem(position)!!");
        m26398x0(item, likeButton, i);
    }

    @Override // com.limit.cache.p337d.AbstractC5378w
    /* renamed from: D */
    public void mo20872D(LikeButton likeButton, int i) {
        C7234l.m30617e(likeButton, "likeButton");
        this.f22160f = 1;
        ShortVideoAdapter shortVideoAdapter = this.f22162h;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
        C7234l.m30615c(item);
        C7234l.m30616d(item, "mAdapter?.getItem(position)!!");
        m26398x0(item, likeButton, i);
    }

    /* renamed from: k0 */
    public final void mo21712k0() {
        if (ApplicationC5319b.f20658h.mo12206i()) {
            C5514q.f21053a.mo21164e();
            return;
        }
        View view = getView();
        View view2 = null;
        ((MarqueeView) (view == null ? null : view.findViewById(R$id.mMarquee))).setVisibility(0);
        View view3 = getView();
        if (view3 != null) {
            view2 = view3.findViewById(R$id.mMarquee);
        }
        C7234l.m30616d(view2, "mMarquee");
        C5514q.m24477f((MarqueeView) view2, false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_video, viewGroup, false);
        this.f22159e = inflate;
        return inflate;
    }

    @Override // com.limit.cache.p343ui.fragment.ImmersionFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C6196c.m26999v();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // com.limit.cache.p343ui.fragment.ImmersionFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            C5514q.f21053a.mo21164e();
        } else {
            mo21712k0();
        }
    }

    @AbstractC7775m
    public final void onHomeLikeEvent(ShortVideoHomeEvent shortVideoHomeEvent) {
        ShortVideoAdapter shortVideoAdapter;
        List<ShortVideoBean> data;
        C7234l.m30617e(shortVideoHomeEvent, "event");
        if (!(getActivity() instanceof MainActivity) || (shortVideoAdapter = this.f22162h) == null || (data = shortVideoAdapter.getData()) == null) {
            return;
        }
        int i = 0;
        for (Object obj : data) {
            int i2 = i + 1;
            if (i < 0) {
                C7143l.m30494o();
            }
            ShortVideoBean shortVideoBean = (ShortVideoBean) obj;
            if (C7234l.m30613a(shortVideoBean.getVideo_id(), shortVideoHomeEvent.getVideoId())) {
                shortVideoBean.set_like(shortVideoHomeEvent.is_like());
                ClickNum clickNum = shortVideoBean.getClickNum();
                if (clickNum != null) {
                    clickNum.setLike(shortVideoHomeEvent.getLikeCount());
                }
                ClickNum clickNum2 = shortVideoBean.getClickNum();
                if (clickNum2 != null) {
                    clickNum2.setComment(shortVideoHomeEvent.getComment());
                }
                ShortVideoAdapter shortVideoAdapter2 = this.f22162h;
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
        C7234l.m30617e(view, "view");
        ShortVideoAdapter shortVideoAdapter = this.f22162h;
        String str2 = null;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(i);
        if (!C3323f.m15249a()) {
            return;
        }
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(this.f13543b);
            return;
        }
        switch (view.getId()) {
            case R.id.ivAdd /* 2131362238 */:
                if (!C5504h.m24442b()) {
                    return;
                }
                m26378c0(item);
                return;
            case R.id.iv_avatar /* 2131362254 */:
                if (item == null) {
                    return;
                }
                Context requireContext = requireContext();
                C7234l.m30616d(requireContext, "requireContext()");
                C5352i.m23811M(requireContext, item.getUser_id());
                return;
            case R.id.iv_share /* 2131362316 */:
                m26380e0(item == null ? null : item.getVideo_id());
                video_path = item == null ? null : item.getVideo_path();
                video_name = item == null ? null : item.getVideo_name();
                if (item != null) {
                    str2 = item.getVideo_id();
                }
                str = "video_short_share";
                break;
            case R.id.ll_comment /* 2131362360 */:
                if (this.f22164j != i) {
                    this.f22163i = null;
                }
                if (this.f22163i == null) {
                    String video_id = item == null ? null : item.getVideo_id();
                    String video_name2 = item == null ? null : item.getVideo_name();
                    int i2 = 0;
                    if (item != null && (clickNum = item.getClickNum()) != null) {
                        i2 = clickNum.getComment();
                    }
                    this.f22163i = new ShortVideoCommentDialog(video_id, video_name2, String.valueOf(i2));
                }
                ShortVideoCommentDialog shortVideoCommentDialog2 = this.f22163i;
                Boolean valueOf = shortVideoCommentDialog2 == null ? null : Boolean.valueOf(shortVideoCommentDialog2.isAdded());
                C7234l.m30615c(valueOf);
                if (!valueOf.booleanValue() && (shortVideoCommentDialog = this.f22163i) != null) {
                    shortVideoCommentDialog.show(getChildFragmentManager(), "inputDialog");
                }
                this.f22164j = i;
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
        C1463x.m7437j(str, video_path, video_name, str2);
    }

    @Override // com.limit.cache.p343ui.fragment.ImmersionFragment, com.basics.frame.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        C6196c.m26997t();
        this.f22166l = Boolean.FALSE;
    }

    @AbstractC7775m
    public final void onPersonFollowEvent(PersonFollowEvent personFollowEvent) {
        C7234l.m30617e(personFollowEvent, "status");
        m26355D0(personFollowEvent.getUserId(), personFollowEvent.getStatus());
    }

    @AbstractC7775m
    public final void onSendCommentEvent(C1430a c1430a) {
        ClickNum clickNum;
        ShortVideoAdapter shortVideoAdapter = this.f22162h;
        ShortVideoBean item = shortVideoAdapter == null ? null : shortVideoAdapter.getItem(this.f22164j);
        if (item == null || (clickNum = item.getClickNum()) == null) {
            return;
        }
        clickNum.setComment(clickNum.getComment() + 1);
        ShortVideoAdapter shortVideoAdapter2 = this.f22162h;
        if (shortVideoAdapter2 == null) {
            return;
        }
        shortVideoAdapter2.notifyItemChanged(this.f22164j, 2);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        m26387m0();
        m26383h0();
        m26379d0();
    }

    @Override // com.limit.cache.p343ui.fragment.ImmersionFragment, com.limit.cache.p337d.AbstractC5374s
    /* renamed from: q */
    public void mo20855q() {
        super.mo20855q();
        this.f22166l = Boolean.TRUE;
        C7759c.m32683c().mo26425l(new VideoPauseEvent(0));
    }

    @Override // com.limit.cache.p343ui.fragment.ImmersionFragment, com.limit.cache.p337d.AbstractC5374s
    /* renamed from: r */
    public void mo20856r() {
        super.mo20856r();
        this.f22166l = Boolean.FALSE;
        C6196c.m26997t();
        C7759c.m32683c().mo26425l(new VideoPauseEvent(1));
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void updateUserInfo(UpdateUserLocalDataEvent updateUserLocalDataEvent) {
        m26357F0();
        m26386l0();
        m26390p0();
    }
}
