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
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.adapter.C8780h;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.AmountBalanceBean;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.entity.ShortVideoBean;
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
import com.one.cucumber.p292ui.video.DoupaAdapter;
import com.one.cucumber.service.TimerService;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10714r;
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

/* renamed from: com.one.cucumber.ui.video.DoupaAdapter */
/* loaded from: classes4.dex */
public class DoupaAdapter extends RecyclerView.Adapter<VideoHolder> implements TimerService.TimeUp, C10725y.AbstractC10727a {

    /* renamed from: a */
    private static final String f34905a = "           ";

    /* renamed from: b */
    private static final String f34906b = "TikTokAdapter";
    private GameBean gameBean;
    public Map<Integer, RecyclerView.ViewHolder> holderMap = new HashMap();
    private boolean isMarqueeBarShow = false;
    protected LoadingDialog loadingDialog;
    private Activity mContext;
    public VideoRemainPlayCntBean mCurrentPayMovInfo;
    public int mCurrentPlayerPosition;
    private ADBean mTopLeftADBean;
    private ADBean mTopRightADBean;
    public AbstractC10556h mVideoClickListener;
    private AbstractC10331a onCommentClickListener;
    private List<ShortVideoBean> videos;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.ui.video.DoupaAdapter$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10331a {
        /* renamed from: a */
        void mo37398a(ShortVideoBean shortVideoBean, int i);
    }

    public void setMarqueeBarShow(boolean z) {
        this.isMarqueeBarShow = z;
        notifyDataSetChanged();
    }

    public DoupaAdapter(Activity activity, List<ShortVideoBean> list, AbstractC10331a aVar) {
        int i;
        int i2;
        NumberFormatException e;
        this.onCommentClickListener = aVar;
        this.videos = list;
        this.mContext = activity;
        StartUpCombine i3 = C10633an.m36595a().m36561i();
        String zhongjiang_second = i3.getParamList().getZhongjiang_second();
        String kaijiang_second = i3.getParamList().getKaijiang_second();
        try {
            i = Integer.parseInt(zhongjiang_second);
            try {
                i2 = Integer.parseInt(kaijiang_second);
                i = i <= 0 ? 120 : i;
                if (i2 <= 0) {
                    i2 = 120;
                }
            } catch (NumberFormatException e2) {
                e = e2;
                e.printStackTrace();
                i2 = 100;
                TimerService.m40383a(TimerService.C9333a.f30988b, i * 1000, this);
                TimerService.m40383a(TimerService.C9333a.f30987a, i2 * 1000, this);
                this.mTopLeftADBean = C10606a.m36737a(13);
                this.mTopRightADBean = C10606a.m36737a(14);
            }
        } catch (NumberFormatException e3) {
            e = e3;
            i = 120;
        }
        TimerService.m40383a(TimerService.C9333a.f30988b, i * 1000, this);
        TimerService.m40383a(TimerService.C9333a.f30987a, i2 * 1000, this);
        this.mTopLeftADBean = C10606a.m36737a(13);
        this.mTopRightADBean = C10606a.m36737a(14);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    @AbstractC0208af
    public VideoHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new VideoHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_doupa_video, viewGroup, false), this.mContext);
    }

    public void onBindViewHolder(VideoHolder videoHolder, @SuppressLint({"RecyclerView"}) int i) {
        C10624ag.m36657b(f34906b, "onBindViewHolder: " + i);
        videoHolder.f34941a = i;
        videoHolder.m37473a(this);
        videoHolder.m37471a(videoHolder, i, this.videos.get(i));
        videoHolder.m37475a(i, this.videos.get(i));
        this.holderMap.put(Integer.valueOf(i), videoHolder);
        C10624ag.m36660a("PAPATV", "onBindViewHolder=" + videoHolder.f34941a);
    }

    public void setVideoClickListener(AbstractC10556h hVar) {
        this.mVideoClickListener = hVar;
    }

    public void onViewDetachedFromWindow(@AbstractC0208af VideoHolder videoHolder) {
        super.onViewDetachedFromWindow((DoupaAdapter) videoHolder);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.videos.size();
    }

    @Override // com.one.cucumber.utils.C10725y.AbstractC10727a
    public void callback(GameBean gameBean) {
        try {
            this.gameBean = gameBean;
            VideoHolder videoHolder = (VideoHolder) this.holderMap.get(Integer.valueOf(this.mCurrentPlayerPosition));
            videoHolder.f34929N.setVisibility(0);
            int msgType = gameBean.getMsgType();
            if (msgType == 1) {
                videoHolder.f34932Q.setImageResource(C8607R.C8609drawable.gift_get);
                videoHolder.f34930O.setText(Html.fromHtml(gameBean.getContent().replace("{", "<font color=\"#ff0000\">").replace(C2794j.f5766d, "</font>")));
            } else if (msgType == 2) {
                videoHolder.f34932Q.setImageResource(C8607R.C8609drawable.gift_open);
                String[] split = gameBean.getContent().split(C16737c.f52603s);
                if (split.length == 4) {
                    videoHolder.f34930O.setText(Html.fromHtml("房间号<font color=\"#ff0000\">" + split[0] + "</font>的" + split[1] + "开奖<font color=\"#ff0000\">" + split[2] + split[3] + "</font>"));
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.one.cucumber.utils.C10725y.AbstractC10727a
    public void timeUp() {
        this.gameBean = null;
        for (Integer num : this.holderMap.keySet()) {
            ((VideoHolder) this.holderMap.get(Integer.valueOf(num.intValue()))).f34929N.setVisibility(4);
        }
    }

    public void setCurrentPlayerPosition(int i) {
        this.mCurrentPlayerPosition = i;
    }

    @Override // com.one.cucumber.service.TimerService.TimeUp
    public void timeUp(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != 1415105221) {
            if (hashCode == 2127575930 && str.equals(TimerService.C9333a.f30987a)) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals(TimerService.C9333a.f30988b)) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            C10725y.m35983a(this, 1);
        } else if (c == 1) {
            C10725y.m35983a(this, 2);
        }
    }

    /* renamed from: com.one.cucumber.ui.video.DoupaAdapter$VideoHolder */
    /* loaded from: classes4.dex */
    public class VideoHolder extends RecyclerView.ViewHolder implements View.OnClickListener, ResponseObserver {

        /* renamed from: A */
        public TextView f34916A;

        /* renamed from: B */
        public TextView f34917B;

        /* renamed from: C */
        public TextView f34918C;

        /* renamed from: D */
        public TextView f34919D;

        /* renamed from: E */
        public View f34920E;

        /* renamed from: F */
        public RelativeLayout f34921F;

        /* renamed from: G */
        public TextView f34922G;

        /* renamed from: H */
        public TextView f34923H;

        /* renamed from: I */
        public TextView f34924I;

        /* renamed from: J */
        public TextView f34925J;

        /* renamed from: K */
        public ImageView f34926K;

        /* renamed from: L */
        public RelativeLayout f34927L;

        /* renamed from: M */
        public TextView f34928M;

        /* renamed from: N */
        public RelativeLayout f34929N;

        /* renamed from: O */
        public TextView f34930O;

        /* renamed from: P */
        public TextView f34931P;

        /* renamed from: Q */
        public ImageView f34932Q;

        /* renamed from: R */
        public RelativeLayout f34933R;

        /* renamed from: S */
        public TextView f34934S;

        /* renamed from: T */
        public TagFlowLayout f34935T;

        /* renamed from: U */
        public ViewGroup f34936U;

        /* renamed from: W */
        private int f34938W;

        /* renamed from: X */
        private LottieAnimationView f34939X;

        /* renamed from: Y */
        private ValueAnimator f34940Y;

        /* renamed from: a */
        public int f34941a;

        /* renamed from: b */
        public FrameLayout f34942b;

        /* renamed from: c */
        public ImageView f34943c;

        /* renamed from: d */
        public ImageView f34944d;

        /* renamed from: e */
        public TikTokGestureView f34945e;

        /* renamed from: f */
        RecyclerView.Adapter f34946f;

        /* renamed from: g */
        protected Activity f34947g;

        /* renamed from: h */
        public TextView f34948h;

        /* renamed from: i */
        public TextView f34949i;

        /* renamed from: j */
        public TextView f34950j;

        /* renamed from: k */
        public UserBadgeView f34951k;

        /* renamed from: l */
        public TextView f34952l;

        /* renamed from: m */
        public TextView f34953m;

        /* renamed from: n */
        public CircleImageView f34954n;

        /* renamed from: o */
        public ADView f34955o;

        /* renamed from: p */
        public ADView f34956p;

        /* renamed from: q */
        public ImageView f34957q;

        /* renamed from: r */
        public ImageView f34958r;

        /* renamed from: s */
        public ImageView f34959s;

        /* renamed from: t */
        public ImageView f34960t;

        /* renamed from: u */
        public RelativeLayout f34961u;

        /* renamed from: v */
        public TextView f34962v;

        /* renamed from: w */
        public TextView f34963w;

        /* renamed from: x */
        public TextView f34964x;

        /* renamed from: y */
        public TextView f34965y;

        /* renamed from: z */
        public RelativeLayout f34966z;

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
        public void m37473a(RecyclerView.Adapter adapter) {
            this.f34946f = adapter;
        }

        /* renamed from: a */
        void m37475a(int i, ShortVideoBean shortVideoBean) {
            if (shortVideoBean != null) {
                if (shortVideoBean.isHasFavor()) {
                    this.f34957q.setEnabled(false);
                    this.f34957q.setImageResource(C8607R.C8609drawable.like_video_selected);
                } else {
                    this.f34957q.setEnabled(true);
                    this.f34957q.setImageResource(C8607R.C8609drawable.like_video);
                }
                if (shortVideoBean.getAttentionStatus() >= 1) {
                    this.f34959s.setImageResource(C8607R.C8609drawable.folloing_success);
                    this.f34959s.setEnabled(false);
                    return;
                }
                this.f34959s.setImageResource(C8607R.C8609drawable.follow_video);
                this.f34959s.setEnabled(true);
            }
        }

        @SuppressLint({"SetTextI18n"})
        /* renamed from: a */
        public void m37471a(VideoHolder videoHolder, int i, final ShortVideoBean shortVideoBean) {
            if (shortVideoBean != null) {
                this.f34938W = i;
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f34936U.getLayoutParams();
                if (DoupaAdapter.this.isMarqueeBarShow) {
                    layoutParams.bottomMargin = C10714r.m36110a(this.f34947g, 34.0f);
                    this.f34936U.setLayoutParams(layoutParams);
                } else {
                    layoutParams.bottomMargin = 0;
                    this.f34936U.setLayoutParams(layoutParams);
                }
                this.f34955o.setVisibility(8);
                this.f34956p.setVisibility(8);
                C8930b.m41335b(this.f34943c, shortVideoBean.getCover(), C8930b.m41351a(ImageView.ScaleType.FIT_CENTER, C8607R.color.transparent));
                C8930b.m41335b(this.f34944d, shortVideoBean.getCover(), C8930b.m41351a(ImageView.ScaleType.FIT_CENTER, C8607R.color.transparent));
                if (C10633an.m36595a().m36558l() != null && !TextUtils.isEmpty(shortVideoBean.getInviteCode()) && C10633an.m36595a().m36558l().getMyInviteCode().equals(shortVideoBean.getInviteCode())) {
                    this.f34959s.setVisibility(8);
                }
                String movName = shortVideoBean.getMovName();
                if (shortVideoBean.getIsOriginal() == 1) {
                    TextView textView = this.f34948h;
                    textView.setText("           " + movName);
                    this.f34949i.setVisibility(0);
                } else {
                    this.f34948h.setText(movName);
                    this.f34949i.setVisibility(8);
                }
                if (!TextUtils.isEmpty(shortVideoBean.getUploaderName())) {
                    TextView textView2 = this.f34950j;
                    textView2.setText("@" + shortVideoBean.getUploaderName());
                }
                TextView textView3 = this.f34952l;
                textView3.setText(C10724x.m35986e(shortVideoBean.getCommentCnt()) + "");
                TextView textView4 = this.f34953m;
                textView4.setText(C10724x.m35986e(shortVideoBean.getFavorCnt()) + "");
                this.f34951k.setVisibility(8);
                this.f34935T.setAdapter(new C8780h(this.f34947g, shortVideoBean.getTags()));
                if (shortVideoBean.getTags() == null || shortVideoBean.getTags().size() <= 0) {
                    this.f34935T.setVisibility(8);
                } else {
                    this.f34935T.setVisibility(0);
                }
                this.f34961u.setVisibility(8);
                this.f34963w.setVisibility(8);
                this.f34966z.setVisibility(8);
                this.f34921F.setVisibility(8);
                this.f34927L.setVisibility(8);
                this.f34933R.setVisibility(8);
                C8930b.m41342a(this.f34954n, shortVideoBean.getIcon());
                TikTokGestureView tikTokGestureView = this.f34945e;
                tikTokGestureView.setOnTouchListener(new View$OnTouchListenerC11010b(this.f34947g, tikTokGestureView));
                this.f34945e.setClickOrDoubleListener(new AbstractC10556h() { // from class: com.one.cucumber.ui.video.DoupaAdapter.VideoHolder.1
                    @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                    public void refreshAction(Object obj) {
                        if (((Integer) obj).intValue() == 1) {
                            C10624ag.m36660a("PAPATV", "单击");
                            if (DoupaAdapter.this.mVideoClickListener != null) {
                                DoupaAdapter.this.mVideoClickListener.refreshAction(true);
                                C8932e.m41311a("短视频", "短视频", C9025c.C9073g.f29965h);
                                return;
                            }
                            return;
                        }
                        C10624ag.m36660a("PAPATV", "双击");
                        if (C10537c.m36872a((Context) VideoHolder.this.f34947g, false) && !shortVideoBean.isHasFavor()) {
                            VideoHolder.this.f34957q.callOnClick();
                            C8932e.m41311a("短视频", "短视频", C9025c.C9073g.f29959b);
                        }
                    }
                });
                this.f34939X.setAnimation("short_video_favorite.json");
                this.f34940Y = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.f34940Y.setDuration(1100L);
                this.f34940Y.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.one.cucumber.ui.video.-$$Lambda$DoupaAdapter$VideoHolder$NYsj4Ps4yvcr5D25n761V5ks-sw
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        DoupaAdapter.VideoHolder.this.m37474a(valueAnimator);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m37474a(ValueAnimator valueAnimator) {
            this.f34939X.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }

        VideoHolder(View view, Activity activity) {
            super(view);
            this.f34947g = null;
            this.f34947g = activity;
            this.f34933R = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_network_sign_error_page);
            this.f34934S = (TextView) view.findViewById(C8607R.C8610id.tv_network_sign_error_restart);
            this.f34927L = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_hot_video_page);
            this.f34928M = (TextView) view.findViewById(C8607R.C8610id.tv_hot_video);
            this.f34939X = (LottieAnimationView) view.findViewById(C8607R.C8610id.animation_view);
            this.f34964x = (TextView) view.findViewById(C8607R.C8610id.tv_promotion);
            this.f34965y = (TextView) view.findViewById(C8607R.C8610id.tv_recharge_vip);
            this.f34961u = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_try_page);
            this.f34962v = (TextView) view.findViewById(C8607R.C8610id.tv_des);
            this.f34963w = (TextView) view.findViewById(C8607R.C8610id.tv_free_video_share);
            this.f34950j = (TextView) view.findViewById(C8607R.C8610id.tv_upload_name);
            this.f34951k = (UserBadgeView) view.findViewById(C8607R.C8610id.user_badge_view);
            this.f34948h = (TextView) view.findViewById(C8607R.C8610id.tv_mov_des);
            this.f34949i = (TextView) view.findViewById(C8607R.C8610id.tv_flag_original);
            this.f34945e = (TikTokGestureView) view.findViewById(C8607R.C8610id.tiktok_gesture_view);
            this.f34943c = (ImageView) view.findViewById(C8607R.C8610id.img_cover);
            this.f34944d = (ImageView) view.findViewById(C8607R.C8610id.img_video_up);
            this.f34942b = (FrameLayout) view.findViewById(C8607R.C8610id.container);
            this.f34952l = (TextView) view.findViewById(C8607R.C8610id.tv_comment_num);
            this.f34953m = (TextView) view.findViewById(C8607R.C8610id.tv_favorite_num);
            this.f34954n = (CircleImageView) view.findViewById(C8607R.C8610id.img_attention);
            this.f34955o = (ADView) view.findViewById(C8607R.C8610id.iv_top_left_ad);
            this.f34956p = (ADView) view.findViewById(C8607R.C8610id.iv_top_right_ad);
            this.f34957q = (ImageView) view.findViewById(C8607R.C8610id.img_favorite);
            this.f34958r = (ImageView) view.findViewById(C8607R.C8610id.img_comment);
            this.f34960t = (ImageView) view.findViewById(C8607R.C8610id.img_share);
            this.f34959s = (ImageView) view.findViewById(C8607R.C8610id.img_attention_state);
            this.f34935T = (TagFlowLayout) view.findViewById(C8607R.C8610id.tag_flow_layout);
            this.f34936U = (ViewGroup) view.findViewById(C8607R.C8610id.bottom_user_zone);
            this.f34959s.setOnClickListener(this);
            this.f34954n.setOnClickListener(this);
            this.f34957q.setOnClickListener(this);
            this.f34958r.setOnClickListener(this);
            this.f34960t.setOnClickListener(this);
            this.f34963w.setOnClickListener(this);
            this.f34964x.setOnClickListener(this);
            this.f34965y.setOnClickListener(this);
            this.f34961u.setOnClickListener(this);
            this.f34950j.setOnClickListener(this);
            this.f34927L.setOnClickListener(this);
            this.f34928M.setOnClickListener(this);
            this.f34933R.setOnClickListener(this);
            this.f34934S.setOnClickListener(this);
            this.f34966z = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_show_pay_mov_page);
            this.f34916A = (TextView) view.findViewById(C8607R.C8610id.tv_vip_price);
            this.f34917B = (TextView) view.findViewById(C8607R.C8610id.tv_original_price);
            this.f34918C = (TextView) view.findViewById(C8607R.C8610id.tv_pay_mov);
            this.f34919D = (TextView) view.findViewById(C8607R.C8610id.tv_pay_vip);
            this.f34920E = view.findViewById(C8607R.C8610id.view_pay);
            this.f34918C.setOnClickListener(this);
            this.f34919D.setOnClickListener(this);
            this.f34966z.setOnClickListener(this);
            this.f34921F = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_pay_confirm_layout);
            this.f34922G = (TextView) view.findViewById(C8607R.C8610id.tv_balance_name);
            this.f34923H = (TextView) view.findViewById(C8607R.C8610id.tv_my_balance);
            this.f34924I = (TextView) view.findViewById(C8607R.C8610id.tv_confirm_price);
            this.f34925J = (TextView) view.findViewById(C8607R.C8610id.tv_pay_confirm);
            this.f34926K = (ImageView) view.findViewById(C8607R.C8610id.img_pay_confirm_close);
            this.f34929N = (RelativeLayout) view.findViewById(C8607R.C8610id.rl_game_msg);
            this.f34930O = (TextView) view.findViewById(C8607R.C8610id.tv_game_title);
            this.f34931P = (TextView) view.findViewById(C8607R.C8610id.tv_game_content);
            this.f34932Q = (ImageView) view.findViewById(C8607R.C8610id.iv_game_bg);
            this.f34926K.setOnClickListener(this);
            this.f34929N.setOnClickListener(this);
            this.f34921F.setOnClickListener(this);
            this.f34925J.setOnClickListener(this);
            view.setTag(this);
        }

        /* renamed from: a */
        private void m37476a(int i) {
            if (i == 0) {
                this.f34959s.setImageResource(C8607R.C8609drawable.follow_video);
                this.f34959s.setEnabled(true);
            } else if (i == 1 || i == 2) {
                this.f34959s.setImageResource(C8607R.C8609drawable.folloing_success);
                this.f34959s.setEnabled(false);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DoupaAdapter.this.videos != null) {
                ShortVideoBean shortVideoBean = (ShortVideoBean) DoupaAdapter.this.videos.get(this.f34938W);
                DoupaAdapter doupaAdapter = DoupaAdapter.this;
                doupaAdapter.mCurrentPlayerPosition = this.f34938W;
                if (shortVideoBean != null) {
                    if (view == this.f34957q) {
                        if (C10537c.m36867b(this.f34947g) && !shortVideoBean.isHasFavor()) {
                            shortVideoBean.setHasFavor(true);
                            this.f34957q.setEnabled(false);
                            TextView textView = this.f34953m;
                            textView.setText(C10724x.m35986e(shortVideoBean.getFavorCnt() + 1) + "");
                            C10537c.m36889a(shortVideoBean.getId(), this);
                            C8932e.m41311a("短视频", "短视频", C9025c.C9073g.f29964g);
                            this.f34939X.setVisibility(0);
                            if (this.f34940Y != null) {
                                this.f34957q.setImageResource(C8607R.C8609drawable.background_transparent);
                                this.f34940Y.start();
                            }
                            new Handler().postDelayed(new Runnable() { // from class: com.one.cucumber.ui.video.DoupaAdapter.VideoHolder.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    VideoHolder.this.f34957q.setImageResource(C8607R.C8609drawable.like_video_selected);
                                    VideoHolder.this.f34939X.setVisibility(8);
                                }
                            }, 1100L);
                        }
                    } else if (view == this.f34960t) {
                        C10537c.m36882a(doupaAdapter.mContext, shortVideoBean.getId(), shortVideoBean.getMovName(), shortVideoBean.getVideo(), 2);
                        C8932e.m41311a("短视频", "短视频", C9025c.C9073g.f29963f);
                        C8967c.m41225a(C8987b.C9015e.C9016a.f29713d);
                    } else if (view == this.f34954n || view == this.f34950j) {
                        UserSpaceActivity.m38662a(DoupaAdapter.this.mContext, shortVideoBean.getInviteCode());
                        C8932e.m41311a("短视频", "短视频", C9025c.C9073g.f29960c);
                    } else if (view == this.f34958r) {
                        if (doupaAdapter.onCommentClickListener != null) {
                            DoupaAdapter.this.onCommentClickListener.mo37398a(shortVideoBean, this.f34938W);
                        }
                        C8932e.m41311a("短视频", "短视频", C9025c.C9073g.f29962e);
                    } else if (view == this.f34959s) {
                        if (C10537c.m36867b(this.f34947g) && shortVideoBean.getAttentionStatus() == 0) {
                            FansBean fansBean = new FansBean();
                            fansBean.setMyInviteCode(shortVideoBean.getInviteCode());
                            fansBean.setIcon(shortVideoBean.getIcon());
                            fansBean.setName(shortVideoBean.getUploaderName());
                            fansBean.setType(2);
                            shortVideoBean.setAttentionStatus(2);
                            m37476a(2);
                            EventBus.getDefault().post(new RefreshAttentionRedPointEvent(true));
                            EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
                            EventBus.getDefault().post(new RefreshAttentionEvent(shortVideoBean.getInviteCode(), 1));
                            this.f34959s.setImageResource(C8607R.C8609drawable.folloing_success);
                            this.f34959s.setEnabled(false);
                            C8932e.m41311a("短视频", "短视频", C9025c.C9073g.f29961d);
                            C8967c.m41225a(C8987b.C9015e.C9016a.f29712c);
                        }
                    } else if (view == this.f34964x) {
                        C8932e.m41311a("视频详情", C9025c.C9044an.f29825e, C9025c.C9044an.f29825e);
                        C8932e.m41311a("视频详情", "试看结束", C9025c.C9044an.C9050f.f29855d, "短视频");
                        PromoteActivity.m38495a(this.f34947g);
                        C8961a.m41243a().m41238c(C8964d.f29586d);
                    } else if (view == this.f34965y) {
                        C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29786m, shortVideoBean.getId() + C10724x.m35987d(shortVideoBean.getMovName()));
                        C8932e.m41311a("视频详情", "试看结束", C9025c.C9044an.C9050f.f29854c, "短视频");
                        C8967c.m41225a(C8987b.C9021h.C9022a.f29729e);
                        VipRechargeActivity.m38389a(this.f34947g);
                        C8961a.m41243a().m41238c(C8964d.f29593k);
                    } else if (view == this.f34918C) {
                        doupaAdapter.requestUserBalance(shortVideoBean);
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29846b, "短视频", shortVideoBean.getId() + C10724x.m35987d(shortVideoBean.getMovName()));
                        C8961a.m41243a().m41238c(C8964d.f29600r);
                    } else if (view == this.f34919D) {
                        C8932e.m41311a("视频播放", "视频播放", C9025c.C9031ad.f29786m, shortVideoBean.getId() + C10724x.m35987d(shortVideoBean.getMovName()));
                        C8967c.m41225a(C8987b.C9021h.C9022a.f29729e);
                        VipRechargeActivity.m38389a(this.f34947g);
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29847c, "短视频", shortVideoBean.getId() + C10724x.m35987d(shortVideoBean.getMovName()));
                        C8961a.m41243a().m41238c(C8964d.f29589g);
                    } else {
                        RelativeLayout relativeLayout = this.f34921F;
                        if (view != relativeLayout && view != this.f34966z) {
                            if (view == this.f34926K) {
                                if (relativeLayout != null) {
                                    relativeLayout.setVisibility(8);
                                }
                            } else if (view == this.f34928M) {
                                C10624ag.m36658b("tv_hot_video mCurrentPayMovInfo " + DoupaAdapter.this.mCurrentPayMovInfo);
                                if (DoupaAdapter.this.mCurrentPayMovInfo == null) {
                                    return;
                                }
                                if (DoupaAdapter.this.mCurrentPayMovInfo.getIsLimit() == 1) {
                                    C10537c.m36864b(DoupaAdapter.this.mContext, DoupaAdapter.this.mCurrentPayMovInfo);
                                } else if (DoupaAdapter.this.mCurrentPayMovInfo.getIsHot() == 1) {
                                    C10537c.m36874a(DoupaAdapter.this.mContext, DoupaAdapter.this.mCurrentPayMovInfo);
                                }
                            } else if (view == this.f34929N) {
                                if (doupaAdapter.gameBean != null) {
                                    GameDialog.m35361b(this.f34947g, this.itemView.findViewById(C8607R.C8610id.fl_root), DoupaAdapter.this.gameBean);
                                }
                            } else if (view == this.f34934S) {
                                RelativeLayout relativeLayout2 = this.f34933R;
                                if (relativeLayout2 != null) {
                                    relativeLayout2.setVisibility(8);
                                    EventBus.getDefault().post(new PayMovSuccessRefreshEvent(2));
                                }
                            } else if (view == this.f34963w) {
                                C10624ag.m36658b("tv_free_video_share mCurrentPayMovInfo " + DoupaAdapter.this.mCurrentPayMovInfo);
                                if (DoupaAdapter.this.mCurrentPayMovInfo != null && DoupaAdapter.this.mCurrentPayMovInfo.getIsFree() == 1) {
                                    C10537c.m36859c(DoupaAdapter.this.mContext, DoupaAdapter.this.mCurrentPayMovInfo);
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

    public void requestUserBalance(final ShortVideoBean shortVideoBean) {
        if (this.mCurrentPayMovInfo != null) {
            showWaitingDialog();
            C8940b.m41306a(C8915i.f29327dk, AmountBalanceBean.class).m41253a(new RequestCallback<AmountBalanceBean>() { // from class: com.one.cucumber.ui.video.DoupaAdapter.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<AmountBalanceBean> baseModel2, boolean z) {
                    if (baseModel2.dataList != null && baseModel2.dataList.size() > 0) {
                        C8961a.m41243a().m41238c(C8964d.f29594l);
                        DoupaAdapter.this.showPayConfirm(baseModel2.dataList.get(0), shortVideoBean);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<AmountBalanceBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    DoupaAdapter.this.hideWaitingDialog();
                    if (!TextUtils.isEmpty(baseModel2.msg)) {
                        C10650ay.m36464b(baseModel2.msg, 1);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    DoupaAdapter.this.hideWaitingDialog();
                }
            });
        }
    }

    public void showPayConfirm(AmountBalanceBean amountBalanceBean, final ShortVideoBean shortVideoBean) {
        final VideoHolder videoHolder;
        Map<Integer, RecyclerView.ViewHolder> map = this.holderMap;
        if (map != null && map.get(Integer.valueOf(this.mCurrentPlayerPosition)) != null && (videoHolder = (VideoHolder) this.holderMap.get(Integer.valueOf(this.mCurrentPlayerPosition))) != null && videoHolder.f34921F != null) {
            final boolean z = false;
            videoHolder.f34921F.setVisibility(0);
            TextView textView = videoHolder.f34923H;
            textView.setText(C10724x.m35990c(amountBalanceBean.getConsumerBalance()) + "元");
            UserInfoBean l = C10633an.m36595a().m36558l();
            if (l == null || l.getIsExpired() != 1) {
                if (this.mCurrentPayMovInfo.getOrignalPrice() > Integer.valueOf(amountBalanceBean.getConsumerBalance()).intValue()) {
                    z = true;
                }
                videoHolder.f34924I.setText(C10724x.m35990c(this.mCurrentPayMovInfo.getOrignalPrice()));
            } else {
                if (this.mCurrentPayMovInfo.getVipPrice() > Integer.valueOf(amountBalanceBean.getConsumerBalance()).intValue()) {
                    z = true;
                }
                videoHolder.f34924I.setText(C10724x.m35990c(this.mCurrentPayMovInfo.getVipPrice()));
            }
            if (z) {
                videoHolder.f34922G.setText(this.mContext.getResources().getString(C8607R.string.my_balance_is_insufficient));
                videoHolder.f34925J.setText(this.mContext.getResources().getString(C8607R.string.deposit_balance));
                videoHolder.f34922G.setTextColor(this.mContext.getResources().getColor(C8607R.color.remind));
            } else {
                videoHolder.f34922G.setText(this.mContext.getResources().getString(C8607R.string.my_balance));
                videoHolder.f34922G.setTextColor(this.mContext.getResources().getColor(C8607R.color.dd_black_desc));
                videoHolder.f34925J.setText(this.mContext.getResources().getString(C8607R.string.confirm_payment));
            }
            videoHolder.f34925J.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.DoupaAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (z) {
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29849e, "短视频", shortVideoBean.getId() + C10724x.m35987d(shortVideoBean.getMovName()));
                        WalletActivity.m38330a(DoupaAdapter.this.mContext);
                    } else {
                        C8932e.m41311a("视频详情", "购买影片", C9025c.C9044an.C9048d.f29848d, "短视频", shortVideoBean.getId() + C10724x.m35987d(shortVideoBean.getMovName()));
                        DoupaAdapter.this.requestPayConfirmMov(shortVideoBean);
                        C8961a.m41243a().m41238c(C8964d.f29595m);
                    }
                    videoHolder.f34921F.setVisibility(8);
                }
            });
        }
    }

    public void requestPayConfirmMov(ShortVideoBean shortVideoBean) {
        showWaitingDialog();
        C8940b.m41306a(C8915i.f29326dj, String.class).m41250a("movId", Integer.valueOf(shortVideoBean.getId())).m41250a("movType", (Object) 2).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.ui.video.DoupaAdapter.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                if (!(DoupaAdapter.this.holderMap == null || DoupaAdapter.this.holderMap.get(Integer.valueOf(DoupaAdapter.this.mCurrentPlayerPosition)) == null)) {
                    VideoHolder videoHolder = (VideoHolder) DoupaAdapter.this.holderMap.get(Integer.valueOf(DoupaAdapter.this.mCurrentPlayerPosition));
                    if (videoHolder != null && videoHolder.f34921F != null) {
                        videoHolder.f34921F.setVisibility(8);
                        videoHolder.f34966z.setVisibility(8);
                        EventBus.getDefault().post(new PayMovSuccessRefreshEvent(2));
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
                DoupaAdapter.this.hideWaitingDialog();
                if (!TextUtils.isEmpty(baseModel2.msg)) {
                    C10650ay.m36464b(baseModel2.msg, 1);
                }
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFinish() {
                super.onFinish();
                DoupaAdapter.this.hideWaitingDialog();
            }
        });
    }

    public void showWaitingDialog() {
        m37477a();
        if (!this.loadingDialog.isShowing()) {
            try {
                this.loadingDialog.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public boolean isShowDialog() {
        m37477a();
        return this.loadingDialog.isShowing();
    }

    public void hideWaitingDialog() {
        m37477a();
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
    private void m37477a() {
        if (this.loadingDialog == null) {
            this.loadingDialog = new LoadingDialog(this.mContext);
        }
    }

    public void checkShowTopZoneAD(VideoHolder videoHolder) {
        if (videoHolder != null && videoHolder.f34955o != null && videoHolder.f34955o != null) {
            if (!C10606a.m36738a().m36717d()) {
                videoHolder.f34955o.m34997a(this.mTopLeftADBean);
                videoHolder.f34955o.setOnADListener(new ADView.AbstractC11020a() { // from class: com.one.cucumber.ui.video.DoupaAdapter.4
                    @Override // com.one.cucumber.widget.component.ADView.AbstractC11020a
                    /* renamed from: a */
                    public void mo34996a() {
                        C10606a.m36738a().m36726a(true);
                    }
                });
            } else {
                videoHolder.f34955o.setVisibility(8);
            }
            if (!C10606a.m36738a().m36714e()) {
                videoHolder.f34956p.m34997a(this.mTopRightADBean);
                videoHolder.f34956p.setOnADListener(new ADView.AbstractC11020a() { // from class: com.one.cucumber.ui.video.DoupaAdapter.5
                    @Override // com.one.cucumber.widget.component.ADView.AbstractC11020a
                    /* renamed from: a */
                    public void mo34996a() {
                        C10606a.m36738a().m36721b(true);
                    }
                });
                return;
            }
            videoHolder.f34956p.setVisibility(8);
        }
    }
}
