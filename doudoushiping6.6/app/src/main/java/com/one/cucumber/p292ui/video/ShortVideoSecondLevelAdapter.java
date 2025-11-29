package com.one.cucumber.p292ui.video;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.alipay.sdk.util.C2794j;
import com.bumptech.glide.RequestManager;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.C8780h;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.StartUpCombine;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoRemainPlayCntBean;
import com.one.cucumber.entity.event.PayMovSuccessRefreshEvent;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshAttentionRedPointEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p286f.C8961a;
import com.one.cucumber.p286f.C8964d;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelAdapter;
import com.one.cucumber.service.TimerService;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.C10725y;
import com.one.cucumber.widget.GameDialog;
import com.one.cucumber.widget.LoadingDialog;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.View$OnTouchListenerC11010b;
import com.one.cucumber.widget.component.ADView;
import com.xiaomi.mipush.sdk.C16737c;
import com.zhy.view.flowlayout.TagFlowLayout;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter */
/* loaded from: classes4.dex */
public class ShortVideoSecondLevelAdapter extends RecyclerView.Adapter<VideoHolder> implements TimerService.TimeUp, C10725y.AbstractC10727a {

    /* renamed from: a */
    private static final String f35070a = "           ";

    /* renamed from: b */
    private static final String f35071b = "TikTokAdapter";
    private GameBean gameBean;
    private RequestManager glide;
    public Map<Integer, RecyclerView.ViewHolder> holderMap = new HashMap();
    protected LoadingDialog loadingDialog;
    private Activity mContext;
    public MyVideoBean mCurrentMyVideoBean;
    public VideoRemainPlayCntBean mCurrentPayMovInfo;
    public int mCurrentPlayerPosition;
    private VideoRemainPlayCntBean mCurrentVideoBean;
    private boolean mIsAllowLoadMore;
    private int mIsMostPlayerPage;
    private ADBean mTopLeftADBean;
    private ADBean mTopRightADBean;
    public AbstractC10556h mVideoClickListener;
    private AbstractC10363a onCommentClickListener;
    private List<MyVideoBean> videos;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10363a {
        /* renamed from: a */
        void mo37318a(MyVideoBean myVideoBean, int i);
    }

    public void setCurrentVideoBean(VideoRemainPlayCntBean videoRemainPlayCntBean) {
        this.mCurrentVideoBean = videoRemainPlayCntBean;
    }

    public ShortVideoSecondLevelAdapter(Activity activity, List<MyVideoBean> list, AbstractC10363a aVar, MyVideoBean myVideoBean, boolean z, int i) {
        int i2;
        int i3;
        NumberFormatException e;
        this.onCommentClickListener = aVar;
        this.videos = list;
        this.mContext = activity;
        this.mCurrentMyVideoBean = myVideoBean;
        this.mIsAllowLoadMore = z;
        this.mIsMostPlayerPage = i;
        StartUpCombine i4 = C10633an.m36595a().m36561i();
        String zhongjiang_second = i4.getParamList().getZhongjiang_second();
        String kaijiang_second = i4.getParamList().getKaijiang_second();
        try {
            i2 = Integer.parseInt(zhongjiang_second);
            try {
                i3 = Integer.parseInt(kaijiang_second);
                i2 = i2 <= 0 ? 120 : i2;
                if (i3 <= 0) {
                    i3 = 120;
                }
            } catch (NumberFormatException e2) {
                e = e2;
                e.printStackTrace();
                i3 = 100;
                TimerService.m40383a(TimerService.C9333a.f30990d, i2 * 1000, this);
                TimerService.m40383a(TimerService.C9333a.f30989c, i3 * 1000, this);
                this.mTopLeftADBean = C10606a.m36737a(13);
                this.mTopRightADBean = C10606a.m36737a(14);
            }
        } catch (NumberFormatException e3) {
            e = e3;
            i2 = 120;
        }
        TimerService.m40383a(TimerService.C9333a.f30990d, i2 * 1000, this);
        TimerService.m40383a(TimerService.C9333a.f30989c, i3 * 1000, this);
        this.mTopLeftADBean = C10606a.m36737a(13);
        this.mTopRightADBean = C10606a.m36737a(14);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public VideoHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        C10624ag.m36657b(f35071b, "onCreateViewHolder: ");
        return new VideoHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_doupa_video, viewGroup, false), this.mContext);
    }

    public void onBindViewHolder(VideoHolder videoHolder, @SuppressLint({"RecyclerView"}) int i) {
        C10624ag.m36657b(f35071b, "onBindViewHolder: " + i);
        videoHolder.f35105a = i;
        videoHolder.m37390a(this);
        videoHolder.m37389a(videoHolder, i, this.videos.get(i));
        videoHolder.m37392a(i);
        this.holderMap.put(Integer.valueOf(i), videoHolder);
    }

    public void setVideoClickListener(AbstractC10556h hVar) {
        this.mVideoClickListener = hVar;
    }

    public void onViewDetachedFromWindow(@AbstractC0208af VideoHolder videoHolder) {
        super.onViewDetachedFromWindow((ShortVideoSecondLevelAdapter) videoHolder);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.videos.size();
    }

    @Override // com.one.cucumber.utils.C10725y.AbstractC10727a
    public void callback(GameBean gameBean) {
        this.gameBean = gameBean;
        VideoHolder videoHolder = (VideoHolder) this.holderMap.get(Integer.valueOf(this.mCurrentPlayerPosition));
        videoHolder.f35094N.setVisibility(0);
        int msgType = gameBean.getMsgType();
        if (msgType == 1) {
            videoHolder.f35097Q.setImageResource(C8607R.C8609drawable.gift_get);
            videoHolder.f35095O.setText(Html.fromHtml(gameBean.getContent().replace("{", "<font color=\"#ff0000\">").replace(C2794j.f5766d, "</font>")));
        } else if (msgType == 2) {
            videoHolder.f35097Q.setImageResource(C8607R.C8609drawable.gift_open);
            String[] split = gameBean.getContent().split(C16737c.f52603s);
            if (split.length == 4) {
                videoHolder.f35095O.setText(Html.fromHtml("房间号<font color=\"#ff0000\">" + split[0] + "</font>的" + split[1] + "开奖<font color=\"#ff0000\">" + split[2] + split[3] + "</font>"));
            }
        }
    }

    @Override // com.one.cucumber.utils.C10725y.AbstractC10727a
    public void timeUp() {
        this.gameBean = null;
        for (Integer num : this.holderMap.keySet()) {
            ((VideoHolder) this.holderMap.get(Integer.valueOf(num.intValue()))).f35094N.setVisibility(4);
        }
    }

    public void setCurrentPlayerPosition(int i) {
        this.mCurrentPlayerPosition = i;
    }

    @Override // com.one.cucumber.service.TimerService.TimeUp
    public void timeUp(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -1097891969) {
            if (hashCode == -912843715 && str.equals(TimerService.C9333a.f30990d)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(TimerService.C9333a.f30989c)) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            C10725y.m35983a(this, 1);
        } else if (c == 1) {
            C10725y.m35983a(this, 2);
        }
    }

    /* renamed from: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter$VideoHolder */
    /* loaded from: classes4.dex */
    public class VideoHolder extends RecyclerView.ViewHolder implements View.OnClickListener, ResponseObserver {

        /* renamed from: A */
        public TextView f35081A;

        /* renamed from: B */
        public TextView f35082B;

        /* renamed from: C */
        public TextView f35083C;

        /* renamed from: D */
        public TextView f35084D;

        /* renamed from: E */
        public View f35085E;

        /* renamed from: F */
        public RelativeLayout f35086F;

        /* renamed from: G */
        public TextView f35087G;

        /* renamed from: H */
        public TextView f35088H;

        /* renamed from: I */
        public TextView f35089I;

        /* renamed from: J */
        public TextView f35090J;

        /* renamed from: K */
        public ImageView f35091K;

        /* renamed from: L */
        public RelativeLayout f35092L;

        /* renamed from: M */
        public TextView f35093M;

        /* renamed from: N */
        public RelativeLayout f35094N;

        /* renamed from: O */
        public TextView f35095O;

        /* renamed from: P */
        public TextView f35096P;

        /* renamed from: Q */
        public ImageView f35097Q;

        /* renamed from: R */
        public RelativeLayout f35098R;

        /* renamed from: S */
        public TextView f35099S;

        /* renamed from: T */
        public TagFlowLayout f35100T;

        /* renamed from: V */
        private int f35102V;

        /* renamed from: W */
        private LottieAnimationView f35103W;

        /* renamed from: X */
        private ValueAnimator f35104X;

        /* renamed from: a */
        public int f35105a;

        /* renamed from: b */
        public FrameLayout f35106b;

        /* renamed from: c */
        public ImageView f35107c;

        /* renamed from: d */
        public ImageView f35108d;

        /* renamed from: e */
        public TikTokGestureView f35109e;

        /* renamed from: f */
        RecyclerView.Adapter f35110f;

        /* renamed from: g */
        protected Activity f35111g;

        /* renamed from: h */
        public TextView f35112h;

        /* renamed from: i */
        public TextView f35113i;

        /* renamed from: j */
        public TextView f35114j;

        /* renamed from: k */
        public UserBadgeView f35115k;

        /* renamed from: l */
        public TextView f35116l;

        /* renamed from: m */
        public TextView f35117m;

        /* renamed from: n */
        public CircleImageView f35118n;

        /* renamed from: o */
        public ADView f35119o;

        /* renamed from: p */
        public ADView f35120p;

        /* renamed from: q */
        public ImageView f35121q;

        /* renamed from: r */
        public ImageView f35122r;

        /* renamed from: s */
        public ImageView f35123s;

        /* renamed from: t */
        public ImageView f35124t;

        /* renamed from: u */
        public RelativeLayout f35125u;

        /* renamed from: v */
        public TextView f35126v;

        /* renamed from: w */
        public TextView f35127w;

        /* renamed from: x */
        public TextView f35128x;

        /* renamed from: y */
        public TextView f35129y;

        /* renamed from: z */
        public RelativeLayout f35130z;

        @Override // com.one.cucumber.net.ResponseObserver
        public boolean handleRequestCancel(Message message) {
            return false;
        }

        @Override // com.one.cucumber.net.ResponseObserver
        public void handleResponse(Message message) {
        }

        @Override // com.one.cucumber.net.ResponseObserver
        public boolean handleResponseError(Message message) {
            return false;
        }

        @Override // com.one.cucumber.net.ResponseObserver
        public boolean handleTokenTimeOut(Message message) {
            return false;
        }

        /* renamed from: a */
        public void m37390a(RecyclerView.Adapter adapter) {
            this.f35110f = adapter;
        }

        /* renamed from: a */
        void m37392a(int i) {
            this.f35121q.setTag(Integer.valueOf(i));
            this.f35122r.setTag(Integer.valueOf(i));
            this.f35124t.setTag(Integer.valueOf(i));
            this.f35123s.setTag(Integer.valueOf(i));
            if (ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean == null || !ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.isHasFavor()) {
                this.f35121q.setImageResource(C8607R.C8609drawable.like_video);
            } else {
                this.f35121q.setImageResource(C8607R.C8609drawable.like_video_selected);
            }
        }

        @SuppressLint({"SetTextI18n"})
        /* renamed from: a */
        public void m37389a(RecyclerView.ViewHolder viewHolder, int i, final MyVideoBean myVideoBean) {
            if (myVideoBean != null) {
                this.f35102V = i;
                this.f35115k.setVisibility(8);
                if (ShortVideoSecondLevelAdapter.this.mIsMostPlayerPage != 0) {
                    C8930b.m41335b(this.f35107c, myVideoBean.getCover(), C8930b.m41351a(ImageView.ScaleType.FIT_CENTER, C8607R.color.transparent));
                    C8930b.m41335b(this.f35108d, myVideoBean.getCover(), C8930b.m41351a(ImageView.ScaleType.FIT_CENTER, C8607R.color.transparent));
                    TextView textView = this.f35117m;
                    textView.setText(C10724x.m35986e(myVideoBean.getFavorCnt()) + "");
                    C10624ag.m36660a("ZZZQQD", "3movBean.getMovName() =" + myVideoBean.getMovName());
                    TextView textView2 = this.f35116l;
                    textView2.setText(C10724x.m35986e(myVideoBean.getCommentCnt()) + "");
                    String movName = myVideoBean.getMovName();
                    if (myVideoBean.getIsOriginal() == 1) {
                        TextView textView3 = this.f35112h;
                        textView3.setText("           " + movName);
                        this.f35113i.setVisibility(0);
                    } else {
                        this.f35112h.setText(movName);
                        this.f35113i.setVisibility(8);
                    }
                    this.f35114j.setText("");
                    this.f35119o.setVisibility(8);
                    this.f35120p.setVisibility(8);
                } else {
                    if (C10633an.m36595a().m36558l() != null && C10633an.m36595a().m36558l().getMyInviteCode().equals(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadInviteCode())) {
                        this.f35123s.setVisibility(8);
                    }
                    if (ShortVideoSecondLevelAdapter.this.mIsAllowLoadMore) {
                        String movName2 = myVideoBean.getMovName();
                        if (myVideoBean.getIsOriginal() == 1) {
                            TextView textView4 = this.f35112h;
                            textView4.setText("           " + movName2);
                            this.f35113i.setVisibility(0);
                        } else {
                            this.f35112h.setText(movName2);
                            this.f35113i.setVisibility(8);
                        }
                        C10624ag.m36660a("ZZZQQD", "movBean.getCommentCnt() =" + myVideoBean.getCommentCnt());
                        TextView textView5 = this.f35116l;
                        textView5.setText(C10724x.m35986e(myVideoBean.getCommentCnt()) + "");
                        TextView textView6 = this.f35117m;
                        textView6.setText(C10724x.m35986e(myVideoBean.getFavorCnt()) + "");
                        C8930b.m41335b(this.f35107c, myVideoBean.getCover(), C8930b.m41351a(ImageView.ScaleType.FIT_CENTER, C8607R.color.transparent));
                        C8930b.m41335b(this.f35108d, myVideoBean.getCover(), C8930b.m41351a(ImageView.ScaleType.FIT_CENTER, C8607R.color.transparent));
                    } else if (ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean != null) {
                        String movName3 = ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getMovName();
                        if (ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getIsOriginal() == 1) {
                            TextView textView7 = this.f35112h;
                            textView7.setText("           " + movName3);
                            this.f35113i.setVisibility(0);
                        } else {
                            this.f35112h.setText(movName3);
                            this.f35113i.setVisibility(8);
                        }
                        C10624ag.m36660a("ZZZQQD", "2movBean.getCommentCnt() =" + ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getCommentCnt());
                        TextView textView8 = this.f35116l;
                        textView8.setText(C10724x.m35986e(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getCommentCnt()) + "");
                        TextView textView9 = this.f35117m;
                        textView9.setText(C10724x.m35986e(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getFavorCnt()) + "");
                        C8930b.m41335b(this.f35107c, myVideoBean.getCover(), C8930b.m41351a(ImageView.ScaleType.FIT_CENTER, C8607R.color.transparent));
                        C8930b.m41335b(this.f35108d, myVideoBean.getCover(), C8930b.m41351a(ImageView.ScaleType.FIT_CENTER, C8607R.color.transparent));
                    } else {
                        return;
                    }
                    if (ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean != null) {
                        if (!TextUtils.isEmpty(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadName())) {
                            TextView textView10 = this.f35114j;
                            textView10.setText("@" + ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadName());
                        }
                        if (!TextUtils.isEmpty(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadIcon())) {
                            C8930b.m41342a(this.f35118n, ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadIcon());
                        }
                        m37387b(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getAttentionStatus());
                    } else {
                        return;
                    }
                }
                this.f35100T.setAdapter(new C8780h(this.f35111g, myVideoBean.getTags()));
                if (myVideoBean.getTags() == null || myVideoBean.getTags().size() <= 0) {
                    this.f35100T.setVisibility(8);
                } else {
                    this.f35100T.setVisibility(0);
                }
                this.f35125u.setVisibility(8);
                this.f35127w.setVisibility(8);
                this.f35130z.setVisibility(8);
                this.f35086F.setVisibility(8);
                this.f35092L.setVisibility(8);
                this.f35098R.setVisibility(8);
                TikTokGestureView tikTokGestureView = this.f35109e;
                tikTokGestureView.setOnTouchListener(new View$OnTouchListenerC11010b(this.f35111g, tikTokGestureView));
                this.f35109e.setClickOrDoubleListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter.VideoHolder.1
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public void refreshAction(Object obj) {
                        if (((Integer) obj).intValue() == 1) {
                            if (ShortVideoSecondLevelAdapter.this.mVideoClickListener != null) {
                                ShortVideoSecondLevelAdapter.this.mVideoClickListener.refreshAction(true);
                            }
                        } else if (C10537c.m36872a((Context) VideoHolder.this.f35111g, false) && !myVideoBean.isHasFavor()) {
                            VideoHolder.this.f35121q.callOnClick();
                            C8932e.m41311a("短视频", "短视频", C9025c.C9073g.f29959b);
                        }
                    }
                });
                this.f35103W.setAnimation("short_video_favorite.json");
                this.f35104X = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.f35104X.setDuration(1100L);
                this.f35104X.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.ui.video.-$$Lambda$ShortVideoSecondLevelAdapter$VideoHolder$VLk6FRnhj4-xvXzD7r_rAQpN9eM
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ShortVideoSecondLevelAdapter.VideoHolder.this.m37391a(valueAnimator);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m37391a(ValueAnimator valueAnimator) {
            this.f35103W.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }

        VideoHolder(View view, Activity activity) {
            super(view);
            this.f35111g = null;
            this.f35111g = activity;
            this.f35098R = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_network_sign_error_page);
            this.f35099S = (TextView) view.findViewById(C8607R.C8610id.tv_network_sign_error_restart);
            this.f35092L = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_hot_video_page);
            this.f35093M = (TextView) view.findViewById(C8607R.C8610id.tv_hot_video);
            this.f35103W = (LottieAnimationView) view.findViewById(C8607R.C8610id.animation_view);
            this.f35128x = (TextView) view.findViewById(C8607R.C8610id.tv_promotion);
            this.f35129y = (TextView) view.findViewById(C8607R.C8610id.tv_recharge_vip);
            this.f35125u = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_try_page);
            this.f35126v = (TextView) view.findViewById(C8607R.C8610id.tv_des);
            this.f35127w = (TextView) view.findViewById(C8607R.C8610id.tv_free_video_share);
            this.f35114j = (TextView) view.findViewById(C8607R.C8610id.tv_upload_name);
            this.f35115k = (UserBadgeView) view.findViewById(C8607R.C8610id.user_badge_view);
            this.f35112h = (TextView) view.findViewById(C8607R.C8610id.tv_mov_des);
            this.f35113i = (TextView) view.findViewById(C8607R.C8610id.tv_flag_original);
            this.f35109e = (TikTokGestureView) view.findViewById(C8607R.C8610id.tiktok_gesture_view);
            this.f35107c = (ImageView) view.findViewById(C8607R.C8610id.img_cover);
            this.f35108d = (ImageView) view.findViewById(C8607R.C8610id.img_video_up);
            this.f35106b = (FrameLayout) view.findViewById(C8607R.C8610id.container);
            this.f35116l = (TextView) view.findViewById(C8607R.C8610id.tv_comment_num);
            this.f35117m = (TextView) view.findViewById(C8607R.C8610id.tv_favorite_num);
            this.f35118n = (CircleImageView) view.findViewById(C8607R.C8610id.img_attention);
            this.f35119o = (ADView) view.findViewById(C8607R.C8610id.iv_top_left_ad);
            this.f35120p = (ADView) view.findViewById(C8607R.C8610id.iv_top_right_ad);
            this.f35121q = (ImageView) view.findViewById(C8607R.C8610id.img_favorite);
            this.f35122r = (ImageView) view.findViewById(C8607R.C8610id.img_comment);
            this.f35124t = (ImageView) view.findViewById(C8607R.C8610id.img_share);
            this.f35123s = (ImageView) view.findViewById(C8607R.C8610id.img_attention_state);
            this.f35123s.setOnClickListener(this);
            this.f35118n.setOnClickListener(this);
            this.f35114j.setOnClickListener(this);
            this.f35121q.setOnClickListener(this);
            this.f35122r.setOnClickListener(this);
            this.f35124t.setOnClickListener(this);
            this.f35127w.setOnClickListener(this);
            this.f35128x.setOnClickListener(this);
            this.f35129y.setOnClickListener(this);
            this.f35125u.setOnClickListener(this);
            this.f35092L.setOnClickListener(this);
            this.f35093M.setOnClickListener(this);
            this.f35098R.setOnClickListener(this);
            this.f35099S.setOnClickListener(this);
            this.f35130z = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_show_pay_mov_page);
            this.f35081A = (TextView) view.findViewById(C8607R.C8610id.tv_vip_price);
            this.f35082B = (TextView) view.findViewById(C8607R.C8610id.tv_original_price);
            this.f35083C = (TextView) view.findViewById(C8607R.C8610id.tv_pay_mov);
            this.f35084D = (TextView) view.findViewById(C8607R.C8610id.tv_pay_vip);
            this.f35085E = view.findViewById(C8607R.C8610id.view_pay);
            this.f35083C.setOnClickListener(this);
            this.f35084D.setOnClickListener(this);
            this.f35130z.setOnClickListener(this);
            this.f35086F = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_pay_confirm_layout);
            this.f35087G = (TextView) view.findViewById(C8607R.C8610id.tv_balance_name);
            this.f35088H = (TextView) view.findViewById(C8607R.C8610id.tv_my_balance);
            this.f35089I = (TextView) view.findViewById(C8607R.C8610id.tv_confirm_price);
            this.f35090J = (TextView) view.findViewById(C8607R.C8610id.tv_pay_confirm);
            this.f35091K = (ImageView) view.findViewById(C8607R.C8610id.img_pay_confirm_close);
            this.f35094N = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_game_msg);
            this.f35095O = (TextView) view.findViewById(C8607R.C8610id.tv_game_title);
            this.f35096P = (TextView) view.findViewById(C8607R.C8610id.tv_game_content);
            this.f35097Q = (ImageView) view.findViewById(C8607R.C8610id.iv_game_bg);
            this.f35091K.setOnClickListener(this);
            this.f35094N.setOnClickListener(this);
            this.f35086F.setOnClickListener(this);
            this.f35090J.setOnClickListener(this);
            this.f35100T = (TagFlowLayout) view.findViewById(C8607R.C8610id.tag_flow_layout);
            view.setTag(this);
        }

        /* renamed from: b */
        private void m37387b(int i) {
            if (i == 0) {
                this.f35123s.setImageResource(C8607R.C8609drawable.follow_video);
                this.f35123s.setEnabled(true);
            } else if (i == 1 || i == 2) {
                this.f35123s.setImageResource(C8607R.C8609drawable.folloing_success);
                this.f35123s.setEnabled(false);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ShortVideoSecondLevelAdapter.this.videos != null) {
                MyVideoBean myVideoBean = (MyVideoBean) ShortVideoSecondLevelAdapter.this.videos.get(this.f35102V);
                ShortVideoSecondLevelAdapter shortVideoSecondLevelAdapter = ShortVideoSecondLevelAdapter.this;
                shortVideoSecondLevelAdapter.mCurrentPlayerPosition = this.f35102V;
                if (myVideoBean != null) {
                    if (view == this.f35121q) {
                        if (C10537c.m36867b(this.f35111g) && !myVideoBean.isHasFavor()) {
                            this.f35121q.setEnabled(false);
                            TextView textView = this.f35117m;
                            textView.setText(C10724x.m35986e(myVideoBean.getFavorCnt() + 1) + "");
                            C10537c.m36889a(myVideoBean.getMovId(), this);
                            this.f35103W.setVisibility(0);
                            if (this.f35104X != null) {
                                this.f35121q.setImageResource(C8607R.C8609drawable.background_transparent);
                                this.f35104X.start();
                            }
                            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter.VideoHolder.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    VideoHolder.this.f35121q.setImageResource(C8607R.C8609drawable.like_video_selected);
                                    VideoHolder.this.f35103W.setVisibility(8);
                                }
                            }, 1100L);
                        }
                    } else if (view == this.f35124t) {
                        C10537c.m36882a(shortVideoSecondLevelAdapter.mContext, myVideoBean.getMovId(), myVideoBean.getMovName(), myVideoBean.getAddress().getShareUrl(), 2);
                        C8967c.m41225a(C8987b.C9015e.C9016a.f29713d);
                    } else if (view == this.f35118n || view == this.f35114j) {
                        if (ShortVideoSecondLevelAdapter.this.mCurrentVideoBean != null) {
                            UserSpaceActivity.m38662a(ShortVideoSecondLevelAdapter.this.mContext, ShortVideoSecondLevelAdapter.this.mCurrentVideoBean.getUploaderInviteCode());
                            C8932e.m41311a("短视频", "短视频", C9025c.C9073g.f29960c);
                        }
                    } else if (view == this.f35122r) {
                        if (shortVideoSecondLevelAdapter.onCommentClickListener != null) {
                            ShortVideoSecondLevelAdapter.this.onCommentClickListener.mo37318a(myVideoBean, this.f35102V);
                        }
                    } else if (view == this.f35123s) {
                        if (shortVideoSecondLevelAdapter.mIsMostPlayerPage != 0) {
                            if (ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo != null && C10537c.m36867b(this.f35111g) && ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getAttenStatus() == 0) {
                                C8967c.m41225a(C8987b.C9015e.C9016a.f29712c);
                                FansBean fansBean = new FansBean();
                                if (!TextUtils.isEmpty(ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getUploaderInviteCode())) {
                                    fansBean.setMyInviteCode(ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getUploaderInviteCode());
                                }
                                if (!TextUtils.isEmpty(ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getUploadUserIcon())) {
                                    fansBean.setIcon(ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getUploadUserIcon());
                                }
                                if (!TextUtils.isEmpty(ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getUploadUserName())) {
                                    fansBean.setName(ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getUploadUserName());
                                }
                                fansBean.setType(2);
                                m37387b(2);
                                EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                                EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
                                ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.setAttenStatus(2);
                                EventBus.getDefault().post(new RefreshAttentionEvent(ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getUploaderInviteCode(), 1));
                            }
                        } else if (C10537c.m36867b(this.f35111g) && ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getAttentionStatus() == 0) {
                            FansBean fansBean2 = new FansBean();
                            if (!TextUtils.isEmpty(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadInviteCode())) {
                                fansBean2.setMyInviteCode(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadInviteCode());
                            }
                            if (!TextUtils.isEmpty(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadIcon())) {
                                fansBean2.setIcon(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadIcon());
                            }
                            if (!TextUtils.isEmpty(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadName())) {
                                fansBean2.setName(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadName());
                            }
                            fansBean2.setType(2);
                            m37387b(2);
                            EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                            EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean2, -1));
                            ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.setAttentionStatus(2);
                            EventBus.getDefault().post(new RefreshAttentionEvent(ShortVideoSecondLevelAdapter.this.mCurrentMyVideoBean.getUploadInviteCode(), 1));
                        }
                    } else if (view == this.f35128x) {
                        C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                        C8932e.m41311a("视频详情", "试看结束", C9025c.C9044an.C9050f.f29855d, "短视频");
                        PromoteActivity.m38495a(this.f35111g);
                        C8961a.m41243a().m41238c(C8964d.f29586d);
                    } else if (view == this.f35129y) {
                        C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29786m, myVideoBean.getMovId() + C10724x.m35987d(myVideoBean.getMovName()));
                        C8932e.m41311a("视频详情", "试看结束", C9025c.C9044an.C9050f.f29854c, "短视频");
                        C8967c.m41225a(C8987b.C9021h.C9022a.f29729e);
                        VipRechargeActivity.m38389a(this.f35111g);
                        C8961a.m41243a().m41238c(C8964d.f29593k);
                    } else if (view == this.f35083C) {
                        shortVideoSecondLevelAdapter.requestUserBalance(myVideoBean);
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29846b, "短视频", myVideoBean.getMovId() + C10724x.m35987d(myVideoBean.getMovName()));
                        C8961a.m41243a().m41238c(C8964d.f29600r);
                    } else if (view == this.f35084D) {
                        C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29786m, myVideoBean.getMovId() + C10724x.m35987d(myVideoBean.getMovName()));
                        C8967c.m41225a(C8987b.C9021h.C9022a.f29729e);
                        VipRechargeActivity.m38389a(this.f35111g);
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29847c, "短视频", myVideoBean.getMovId() + C10724x.m35987d(myVideoBean.getMovName()));
                        C8961a.m41243a().m41238c(C8964d.f29589g);
                    } else {
                        RelativeLayout relativeLayout = this.f35086F;
                        if (view != relativeLayout && view != this.f35130z) {
                            if (view == this.f35091K) {
                                if (relativeLayout != null) {
                                    relativeLayout.setVisibility(8);
                                }
                            } else if (view == this.f35094N) {
                                if (shortVideoSecondLevelAdapter.gameBean != null) {
                                    GameDialog.m35361b(this.f35111g, this.itemView.findViewById(C8607R.C8610id.fl_root), ShortVideoSecondLevelAdapter.this.gameBean);
                                }
                            } else if (view == this.f35093M) {
                                if (shortVideoSecondLevelAdapter.mCurrentPayMovInfo == null) {
                                    return;
                                }
                                if (ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getIsLimit() == 1) {
                                    C10537c.m36864b(ShortVideoSecondLevelAdapter.this.mContext, ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo);
                                } else if (ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getIsHot() == 1) {
                                    C10537c.m36874a(ShortVideoSecondLevelAdapter.this.mContext, ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo);
                                }
                            } else if (view == this.f35099S) {
                                RelativeLayout relativeLayout2 = this.f35098R;
                                if (relativeLayout2 != null) {
                                    relativeLayout2.setVisibility(8);
                                    EventBus.getDefault().post(new PayMovSuccessRefreshEvent(3));
                                }
                            } else if (view == this.f35127w) {
                                C10624ag.m36658b("tv_free_video_share mCurrentPayMovInfo " + ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo);
                                if (ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo != null && ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo.getIsFree() == 1) {
                                    C10537c.m36859c(ShortVideoSecondLevelAdapter.this.mContext, ShortVideoSecondLevelAdapter.this.mCurrentPayMovInfo);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void setPayMovInfo(VideoRemainPlayCntBean videoRemainPlayCntBean) {
        this.mCurrentPayMovInfo = videoRemainPlayCntBean;
    }

    public void requestUserBalance(final MyVideoBean myVideoBean) {
        if (this.mCurrentPayMovInfo != null) {
            showWaitingDialog();
            C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                    if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                        C8961a.m41243a().m41238c(C8964d.f29594l);
                        ShortVideoSecondLevelAdapter.this.showPayConfirm(baseModel2.dataList.get(0), myVideoBean);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    ShortVideoSecondLevelAdapter.this.hideWaitingDialog();
                    if (!TextUtils.isEmpty(baseModel2.msg)) {
                        C10650ay.m36464b(baseModel2.msg, 1);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    ShortVideoSecondLevelAdapter.this.hideWaitingDialog();
                }
            });
        }
    }

    public void showPayConfirm(AmountBalanceBean amountBalanceBean, final MyVideoBean myVideoBean) {
        final VideoHolder videoHolder;
        Map<Integer, RecyclerView.ViewHolder> map = this.holderMap;
        if (map != null && map.get(Integer.valueOf(this.mCurrentPlayerPosition)) != null && (videoHolder = (VideoHolder) this.holderMap.get(Integer.valueOf(this.mCurrentPlayerPosition))) != null && videoHolder.f35086F != null) {
            final boolean z = false;
            videoHolder.f35086F.setVisibility(0);
            TextView textView = videoHolder.f35088H;
            textView.setText(C10724x.m35990c(amountBalanceBean.getConsumerBalance()) + "元");
            UserInfoBean l = C10633an.m36595a().m36558l();
            if (l == null || l.getIsExpired() != 1) {
                if (this.mCurrentPayMovInfo.getOrignalPrice() > Integer.valueOf(amountBalanceBean.getConsumerBalance()).intValue()) {
                    z = true;
                }
                videoHolder.f35089I.setText(C10724x.m35990c(this.mCurrentPayMovInfo.getOrignalPrice()));
            } else {
                if (this.mCurrentPayMovInfo.getVipPrice() > Integer.valueOf(amountBalanceBean.getConsumerBalance()).intValue()) {
                    z = true;
                }
                videoHolder.f35089I.setText(C10724x.m35990c(this.mCurrentPayMovInfo.getVipPrice()));
            }
            if (z) {
                videoHolder.f35087G.setText("我的余额不足");
                videoHolder.f35090J.setText(C8987b.C9021h.C9022a.f29731g);
                videoHolder.f35087G.setTextColor(this.mContext.getResources().getColor(C8607R.color.remind));
            } else {
                videoHolder.f35087G.setText("我的余额");
                videoHolder.f35087G.setTextColor(this.mContext.getResources().getColor(C8607R.color.dd_black_desc));
                videoHolder.f35090J.setText(this.mContext.getResources().getString(C8607R.string.confirm_payment));
            }
            videoHolder.f35090J.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (z) {
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29849e, "短视频", myVideoBean.getMovId() + C10724x.m35987d(myVideoBean.getMovName()));
                        WalletActivity.m38330a(ShortVideoSecondLevelAdapter.this.mContext);
                    } else {
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29848d, "短视频", myVideoBean.getMovId() + C10724x.m35987d(myVideoBean.getMovName()));
                        ShortVideoSecondLevelAdapter.this.requestPayConfirmMov(myVideoBean);
                        C8961a.m41243a().m41238c(C8964d.f29595m);
                    }
                    videoHolder.f35086F.setVisibility(8);
                }
            });
        }
    }

    public void requestPayConfirmMov(MyVideoBean myVideoBean) {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29326dj, String.class).m41250a("movId", Integer.valueOf(myVideoBean.getMovId())).m41250a("movType", (Object) 2).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                if (!(ShortVideoSecondLevelAdapter.this.holderMap == null || ShortVideoSecondLevelAdapter.this.holderMap.get(Integer.valueOf(ShortVideoSecondLevelAdapter.this.mCurrentPlayerPosition)) == null)) {
                    VideoHolder videoHolder = (VideoHolder) ShortVideoSecondLevelAdapter.this.holderMap.get(Integer.valueOf(ShortVideoSecondLevelAdapter.this.mCurrentPlayerPosition));
                    if (videoHolder != null && videoHolder.f35086F != null) {
                        videoHolder.f35086F.setVisibility(8);
                        videoHolder.f35130z.setVisibility(8);
                        EventBus.getDefault().post(new PayMovSuccessRefreshEvent(3));
                        C8961a.m41243a().m41238c(C8964d.f29597o);
                    } else {
                        return;
                    }
                }
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                ShortVideoSecondLevelAdapter.this.hideWaitingDialog();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                ShortVideoSecondLevelAdapter.this.hideWaitingDialog();
            }
        });
    }

    public void showWaitingDialog() {
        m37393a();
        if (!this.loadingDialog.isShowing()) {
            try {
                this.loadingDialog.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isShowDialog() {
        m37393a();
        return this.loadingDialog.isShowing();
    }

    public void hideWaitingDialog() {
        m37393a();
        LoadingDialog loadingDialog = this.loadingDialog;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            try {
                this.loadingDialog.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private void m37393a() {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this.mContext);
        }
    }

    public void checkShowTopZoneAD(VideoHolder videoHolder) {
        if (videoHolder != null && videoHolder.f35119o != null && videoHolder.f35119o != null) {
            if (!C10606a.m36738a().m36717d()) {
                videoHolder.f35119o.m34997a(this.mTopLeftADBean);
                videoHolder.f35119o.setOnADListener(new ADView.AbstractC11020a() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter.4
                    @Override // com.one.cucumber.widget.component.ADView.AbstractC11020a
                    /* renamed from: a */
                    public void mo34996a() {
                        C10606a.m36738a().m36726a(true);
                    }
                });
            } else {
                videoHolder.f35119o.setVisibility(8);
            }
            if (!C10606a.m36738a().m36714e()) {
                videoHolder.f35120p.m34997a(this.mTopRightADBean);
                videoHolder.f35120p.setOnADListener(new ADView.AbstractC11020a() { // from class: com.one.cucumber.ui.video.ShortVideoSecondLevelAdapter.5
                    @Override // com.one.cucumber.widget.component.ADView.AbstractC11020a
                    /* renamed from: a */
                    public void mo34996a() {
                        C10606a.m36738a().m36721b(true);
                    }
                });
                return;
            }
            videoHolder.f35120p.setVisibility(8);
        }
    }
}
