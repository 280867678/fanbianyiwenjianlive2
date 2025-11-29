package com.niming.weipa.ui.hot_video;

import android.app.Activity;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.hot_video.b;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.b0;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.niming.weipa.widget.VideoVipPayDiamondDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotShortVideoManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\u0010\b\u001a\u00060\tR\u00020\n¢\u0006\u0002\u0010\u000bJ\u001c\u0010\u001c\u001a\u00020\u001d2\n\u0010\b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u001c\u0010\u001e\u001a\u00020\u001d2\n\u0010\b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0007J\u001c\u0010#\u001a\u00020\u001d2\n\u0010\b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u001dH\u0002J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020&H\u0002J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020-H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\b\u001a\u00060\tR\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006."}, d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoManager;", "", "activity", "Landroid/app/Activity;", "videoDetails", "Lcom/niming/weipa/model/VideoDetails;", "countDownTimer", "Lcom/niming/weipa/utils/downtime/CountDownTimer;", "holder", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "(Landroid/app/Activity;Lcom/niming/weipa/model/VideoDetails;Lcom/niming/weipa/utils/downtime/CountDownTimer;Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;)V", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "getCountDownTimer", "()Lcom/niming/weipa/utils/downtime/CountDownTimer;", "setCountDownTimer", "(Lcom/niming/weipa/utils/downtime/CountDownTimer;)V", "getHolder", "()Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;", "setHolder", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;)V", "getVideoDetails", "()Lcom/niming/weipa/model/VideoDetails;", "setVideoDetails", "(Lcom/niming/weipa/model/VideoDetails;)V", "initFishCountDown", "", "initFrom", "initListener", "onEventHomePageAttentionStatus", "item", "Lcom/niming/weipa/model/HomePageAttentionStatusBus;", "relationDo", "sendAttentionStatusBus", "follow", "", "showPayTipDialog", "touchProgressUI", "show", "updateFlowUI", "videoBuy", "video_id", "", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private Activity f8816a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private VideoDetails f8817b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private com.niming.weipa.utils.g0.a f8818c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private b.c f8819d;

    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class a implements com.niming.weipa.utils.g0.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b.c f8820a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ VideoDetails f8821b;

        a(b.c cVar, VideoDetails videoDetails) {
            this.f8820a = cVar;
            this.f8821b = videoDetails;
        }

        @Override // com.niming.weipa.utils.g0.d
        public void a(long j) {
            StringBuilder sb = new StringBuilder();
            CountDown countdown = this.f8821b.getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown, "videoDetails.countdown");
            sb.append(countdown.getCountdown_intro());
            sb.append(" ");
            sb.append(b0.b(j / 1000));
            String sb2 = sb.toString();
            TextView e = this.f8820a.e();
            Intrinsics.checkExpressionValueIsNotNull(e, "holder.tvFishTimeDown");
            e.setText(sb2);
            TextView e2 = this.f8820a.e();
            Intrinsics.checkExpressionValueIsNotNull(e2, "holder.tvFishTimeDown");
            if (e2.getVisibility() == 8) {
                TextView e3 = this.f8820a.e();
                Intrinsics.checkExpressionValueIsNotNull(e3, "holder.tvFishTimeDown");
                e3.setVisibility(0);
            }
        }

        @Override // com.niming.weipa.utils.g0.d
        public void onFinish() {
            TextView e = this.f8820a.e();
            Intrinsics.checkExpressionValueIsNotNull(e, "holder.tvFishTimeDown");
            e.setVisibility(8);
        }

        @Override // com.niming.weipa.utils.g0.d
        public void onStart() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ VideoDetails p0;

        b(VideoDetails videoDetails) {
            this.p0 = videoDetails;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CountDown countdown = this.p0.getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown, "videoDetails.countdown");
            if (!TextUtils.isEmpty(countdown.getCountdown_link())) {
                Activity a2 = e.this.a();
                CountDown countdown2 = this.p0.getCountdown();
                Intrinsics.checkExpressionValueIsNotNull(countdown2, "videoDetails.countdown");
                String countdown_link = countdown2.getCountdown_link();
                Intrinsics.checkExpressionValueIsNotNull(countdown_link, "videoDetails.countdown.countdown_link");
                com.niming.weipa.utils.b.a(a2, countdown_link, false, false, "", 12, (Object) null);
            } else if (this.p0.getCoins() > 0) {
                DiamondDetailActivity.r0.a(e.this.a());
            } else {
                VipDetailActivity4.t0.a(e.this.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            VipDetailActivity4.t0.a(e.this.a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class d extends Lambda implements Function1<TextView, Unit> {
        d() {
            super(1);
        }

        public final void a(TextView textView) {
            e.this.f();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* renamed from: com.niming.weipa.ui.hot_video.e$e  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0318e extends Lambda implements Function1<TextView, Unit> {
        C0318e() {
            super(1);
        }

        public final void a(TextView textView) {
            e.this.f();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class f extends Lambda implements Function1<TextView, Unit> {
        f() {
            super(1);
        }

        public final void a(TextView textView) {
            e.this.f();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class g extends Lambda implements Function1<TextView, Unit> {
        g() {
            super(1);
        }

        public final void a(TextView textView) {
            VipDetailActivity4.t0.a(e.this.a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class h extends Lambda implements Function1<TextView, Unit> {
        h() {
            super(1);
        }

        public final void a(TextView textView) {
            e eVar = e.this;
            eVar.c(eVar.c(), e.this.d());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class i extends Lambda implements Function1<ImageView, Unit> {
        public static final i o0 = new i();

        i() {
            super(1);
        }

        public final void a(ImageView imageView) {
            com.niming.framework.b.d.b(new NoticeEvent(7));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class j extends Lambda implements Function1<TextView, Unit> {
        public static final j o0 = new j();

        j() {
            super(1);
        }

        public final void a(TextView textView) {
            com.niming.framework.b.d.b(new NoticeEvent(7));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class k extends Lambda implements Function1<TextView, Unit> {
        k() {
            super(1);
        }

        public final void a(TextView textView) {
            Activity a2 = e.this.a();
            CountDown countdown = e.this.d().getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown, "videoDetails.countdown");
            String countdown_link = countdown.getCountdown_link();
            Intrinsics.checkExpressionValueIsNotNull(countdown_link, "videoDetails.countdown.countdown_link");
            com.niming.weipa.utils.b.a(a2, countdown_link, false, false, "", 12, (Object) null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class l implements com.niming.weipa.ui.hot_video.l {
        l() {
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void a() {
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void a(boolean z) {
            e.this.b(!z);
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void b() {
            e.this.c().a().Q0();
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void c() {
        }
    }

    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class m extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ VideoDetails f8824b;

        m(VideoDetails videoDetails) {
            this.f8824b = videoDetails;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                if (this.f8824b.getIs_attention()) {
                    this.f8824b.setIs_attention(0);
                } else {
                    this.f8824b.setIs_attention(1);
                }
                e.this.a(this.f8824b.getIs_attention());
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class n implements VideoVipPayDiamondDialogFragment.b {
        n() {
        }

        @Override // com.niming.weipa.widget.VideoVipPayDiamondDialogFragment.b
        public void a(@NotNull VideoVipPayDiamondDialogFragment dialog, boolean z) {
            Intrinsics.checkParameterIsNotNull(dialog, "dialog");
            if (z) {
                DiamondDetailActivity.r0.a(e.this.a());
                return;
            }
            int coins = com.niming.weipa.utils.j.b().getCoins();
            VideoDetails d2 = e.this.d();
            Integer valueOf = d2 != null ? Integer.valueOf(d2.getVip_coins()) : null;
            if (valueOf == null) {
                Intrinsics.throwNpe();
            }
            if (coins < valueOf.intValue()) {
                ToastUtils.c("余额不足，前去充值", new Object[0]);
                dialog.c("余额不足，前去充值");
                return;
            }
            dialog.dismissAllowingStateLoss();
            e eVar = e.this;
            eVar.a(eVar.d().getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    /* loaded from: classes2.dex */
    public static final class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextView d2 = e.this.c().d();
            Intrinsics.checkExpressionValueIsNotNull(d2, "holder.tvAddFocusOn");
            d2.setVisibility(8);
        }
    }

    /* compiled from: HotShortVideoManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoManager$videoBuy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", com.alipay.sdk.util.j.f3202c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class p extends com.niming.weipa.e.a {

        /* compiled from: HotShortVideoManager.kt */
        /* loaded from: classes2.dex */
        public static final class a implements VideoTipsDialogFragment.b {
            a() {
            }

            @Override // com.niming.weipa.widget.VideoTipsDialogFragment.b
            public void a() {
                VideoDetails.AuthError auth_error = e.this.d().getAuth_error();
                Intrinsics.checkExpressionValueIsNotNull(auth_error, "videoDetails.auth_error");
                int key = auth_error.getKey();
                if (key == 1001) {
                    VipDetailActivity4.t0.a(e.this.a());
                } else if (key == 1002) {
                    DiamondDetailActivity.r0.a(e.this.a());
                }
            }
        }

        p() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoBuyModel data = (VideoBuyModel) com.niming.framework.b.g.b(result.getData(), VideoBuyModel.class);
                VideoDetails d2 = e.this.d();
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                d2.setMu(data.getU());
                e.this.c().a().a(data.getU(), true, "这是title");
                e.this.c().a().Z();
                UserInfo2 b2 = com.niming.weipa.utils.j.b();
                b2.setCoins(b2.getCoins() - e.this.d().getCoins());
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.e, b2);
                TextView g = e.this.c().g();
                Intrinsics.checkExpressionValueIsNotNull(g, "holder.tvNeedVip");
                g.setVisibility(8);
                TextView h = e.this.c().h();
                Intrinsics.checkExpressionValueIsNotNull(h, "holder.tvNeedVip2");
                h.setVisibility(8);
                TextView g2 = e.this.c().g();
                Intrinsics.checkExpressionValueIsNotNull(g2, "holder.tvNeedVip");
                g2.setText("");
                TextView h2 = e.this.c().h();
                Intrinsics.checkExpressionValueIsNotNull(h2, "holder.tvNeedVip2");
                h2.setText("");
                ToastUtils.c("购买成功", new Object[0]);
                return;
            }
            VideoTipsDialogFragment.a aVar = VideoTipsDialogFragment.w0;
            String message = result.getMessage();
            Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
            VideoTipsDialogFragment a2 = aVar.a(message, "充值钻石");
            Activity a3 = e.this.a();
            if (a3 != null) {
                a2.show(((FragmentActivity) a3).getSupportFragmentManager(), "VideoTipsDialogFragment");
                a2.b(new a());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }
    }

    public e(@NotNull Activity activity, @NotNull VideoDetails videoDetails, @NotNull com.niming.weipa.utils.g0.a countDownTimer, @NotNull b.c holder) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(videoDetails, "videoDetails");
        Intrinsics.checkParameterIsNotNull(countDownTimer, "countDownTimer");
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        this.f8816a = activity;
        this.f8817b = videoDetails;
        this.f8818c = countDownTimer;
        this.f8819d = holder;
        a(this.f8819d, this.f8817b);
        b(this.f8819d, this.f8817b);
    }

    private final void e() {
        com.niming.weipa.utils.i.a(this.f8819d.d(), 0L, new h(), 1, null);
        com.niming.weipa.utils.i.a(this.f8819d.b(), 0L, i.o0, 1, null);
        com.niming.weipa.utils.i.a(this.f8819d.i(), 0L, j.o0, 1, null);
        com.niming.weipa.utils.i.a(this.f8819d.e(), 0L, new k(), 1, null);
        this.f8819d.a().setSampleCoverVideoListener(new l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        int i2;
        StringBuilder sb;
        VideoVipPayDiamondDialogFragment.a aVar = VideoVipPayDiamondDialogFragment.x0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("支持原创，付费给 ");
        VideoInfo2.UserBean user = this.f8817b.getUser();
        sb2.append(user != null ? user.getNick() : null);
        String sb3 = sb2.toString();
        if (Intrinsics.areEqual(com.niming.weipa.utils.j.b().getIs_vip(), "y")) {
            sb = new StringBuilder();
            sb.append("VIP优惠价 ");
            i2 = this.f8817b.getVip_coins();
        } else {
            sb = new StringBuilder();
            sb.append("非VIP");
            i2 = this.f8817b.getCoins();
        }
        sb.append(i2);
        sb.append("钻石购买");
        aVar.a(sb3, sb.toString(), this.f8817b.getVip_coins(), this.f8817b.getCoins()).b(new n()).c(this.f8816a);
    }

    @NotNull
    public final b.c c() {
        return this.f8819d;
    }

    @NotNull
    public final VideoDetails d() {
        return this.f8817b;
    }

    private final void c(boolean z) {
        if (this.f8817b.getUser() != null) {
            VideoInfo2.UserBean user = this.f8817b.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "videoDetails.user");
            if (!TextUtils.isEmpty(user.getCode())) {
                if (z) {
                    this.f8819d.d().setBackgroundResource(R.drawable.shape_white_a26_r16);
                    TextView d2 = this.f8819d.d();
                    Intrinsics.checkExpressionValueIsNotNull(d2, "holder.tvAddFocusOn");
                    d2.setText("取消关注");
                    this.f8819d.d().postDelayed(new o(), 500L);
                    return;
                }
                this.f8819d.d().setBackgroundResource(R.drawable.shape_blue_r17);
                TextView d3 = this.f8819d.d();
                Intrinsics.checkExpressionValueIsNotNull(d3, "holder.tvAddFocusOn");
                d3.setText("关注");
                TextView d4 = this.f8819d.d();
                Intrinsics.checkExpressionValueIsNotNull(d4, "holder.tvAddFocusOn");
                d4.setVisibility(0);
                return;
            }
        }
        TextView d5 = this.f8819d.d();
        Intrinsics.checkExpressionValueIsNotNull(d5, "holder.tvAddFocusOn");
        d5.setVisibility(8);
    }

    @NotNull
    public final com.niming.weipa.utils.g0.a b() {
        return this.f8818c;
    }

    private final void b(b.c cVar, VideoDetails videoDetails) {
        com.niming.framework.b.d.a(this);
        c(videoDetails.getIs_attention());
        String str = "";
        if (videoDetails.getAuth_error() != null) {
            TextView g2 = cVar.g();
            Intrinsics.checkExpressionValueIsNotNull(g2, "holder.tvNeedVip");
            g2.setVisibility(0);
            VideoDetails.AuthError auth_error = videoDetails.getAuth_error();
            Intrinsics.checkExpressionValueIsNotNull(auth_error, "videoDetails.auth_error");
            if (auth_error.getKey() == 1001) {
                TextView h2 = cVar.h();
                Intrinsics.checkExpressionValueIsNotNull(h2, "holder.tvNeedVip2");
                h2.setText(str);
                TextView h3 = cVar.h();
                Intrinsics.checkExpressionValueIsNotNull(h3, "holder.tvNeedVip2");
                h3.setVisibility(8);
                com.niming.weipa.utils.i.a(cVar.g(), 0L, new c(), 1, null);
                str = "开通VIP观看完整版";
            } else {
                VideoDetails.AuthError auth_error2 = videoDetails.getAuth_error();
                Intrinsics.checkExpressionValueIsNotNull(auth_error2, "videoDetails.auth_error");
                if (auth_error2.getKey() == 1002) {
                    if (Intrinsics.areEqual("y", com.niming.weipa.utils.j.b().getIs_vip())) {
                        TextView h4 = cVar.h();
                        Intrinsics.checkExpressionValueIsNotNull(h4, "holder.tvNeedVip2");
                        h4.setVisibility(0);
                        str = "VIP" + videoDetails.getVip_coins() + "钻石 ";
                        TextView h5 = cVar.h();
                        Intrinsics.checkExpressionValueIsNotNull(h5, "holder.tvNeedVip2");
                        h5.setText("原价" + videoDetails.getCoins() + "钻石");
                        TextView h6 = cVar.h();
                        Intrinsics.checkExpressionValueIsNotNull(h6, "holder.tvNeedVip2");
                        TextPaint paint = h6.getPaint();
                        Intrinsics.checkExpressionValueIsNotNull(paint, "holder.tvNeedVip2.paint");
                        paint.setFlags(16);
                        com.niming.weipa.utils.i.a(cVar.h(), 0L, new d(), 1, null);
                        com.niming.weipa.utils.i.a(cVar.g(), 0L, new C0318e(), 1, null);
                    } else {
                        TextView h7 = cVar.h();
                        Intrinsics.checkExpressionValueIsNotNull(h7, "holder.tvNeedVip2");
                        h7.setVisibility(0);
                        str = String.valueOf(videoDetails.getCoins()) + "钻石购买";
                        TextView h8 = cVar.h();
                        Intrinsics.checkExpressionValueIsNotNull(h8, "holder.tvNeedVip2");
                        h8.setText("开通VIP" + videoDetails.getVip_coins() + "钻石");
                        com.niming.weipa.utils.i.a(cVar.g(), 0L, new f(), 1, null);
                        com.niming.weipa.utils.i.a(cVar.h(), 0L, new g(), 1, null);
                    }
                }
            }
            TextView g3 = cVar.g();
            Intrinsics.checkExpressionValueIsNotNull(g3, "holder.tvNeedVip");
            g3.setText(str);
        } else {
            TextView g4 = cVar.g();
            Intrinsics.checkExpressionValueIsNotNull(g4, "holder.tvNeedVip");
            g4.setText(str);
            TextView g5 = cVar.g();
            Intrinsics.checkExpressionValueIsNotNull(g5, "holder.tvNeedVip");
            g5.setVisibility(8);
            TextView h9 = cVar.h();
            Intrinsics.checkExpressionValueIsNotNull(h9, "holder.tvNeedVip2");
            h9.setText(str);
            TextView h10 = cVar.h();
            Intrinsics.checkExpressionValueIsNotNull(h10, "holder.tvNeedVip2");
            h10.setVisibility(8);
        }
        e();
    }

    @NotNull
    public final Activity a() {
        return this.f8816a;
    }

    public final void a(@NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "<set-?>");
        this.f8816a = activity;
    }

    public final void a(@NotNull com.niming.weipa.utils.g0.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f8818c = aVar;
    }

    public final void a(@NotNull b.c cVar) {
        Intrinsics.checkParameterIsNotNull(cVar, "<set-?>");
        this.f8819d = cVar;
    }

    public final void a(@NotNull VideoDetails videoDetails) {
        Intrinsics.checkParameterIsNotNull(videoDetails, "<set-?>");
        this.f8817b = videoDetails;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(b.c cVar, VideoDetails videoDetails) {
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        VideoInfo2.UserBean user = videoDetails.getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "videoDetails.user");
        b2.k(user.getCode(), new m(videoDetails));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull HomePageAttentionStatusBus item) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        String targetId = item.getTargetId();
        VideoInfo2.UserBean user = this.f8817b.getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "videoDetails.user");
        if (Intrinsics.areEqual(targetId, user.getCode())) {
            c(item.getFollowed());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (this.f8817b.getUser() != null) {
            VideoInfo2.UserBean user = this.f8817b.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "videoDetails.user");
            if (!TextUtils.isEmpty(user.getCode())) {
                VideoInfo2.UserBean user2 = this.f8817b.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user2, "videoDetails.user");
                com.niming.framework.b.d.b(new HomePageAttentionStatusBus(user2.getCode(), z));
            }
        }
    }

    private final void a(b.c cVar, VideoDetails videoDetails) {
        CountDown countdown = videoDetails.getCountdown();
        String str = null;
        Long valueOf = countdown != null ? Long.valueOf(countdown.getCountdown_time()) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        if (valueOf.longValue() > 0) {
            TextView e = cVar.e();
            Intrinsics.checkExpressionValueIsNotNull(e, "holder.tvFishTimeDown");
            e.setVisibility(0);
            CountDown countdown2 = videoDetails.getCountdown();
            if (countdown2 == null || countdown2.getCountdown_display() != 1) {
                CountDown countdown3 = videoDetails.getCountdown();
                if (countdown3 != null) {
                    str = countdown3.getCountdown_intro();
                }
                TextView e2 = cVar.e();
                Intrinsics.checkExpressionValueIsNotNull(e2, "holder.tvFishTimeDown");
                e2.setText(str);
            } else {
                com.niming.weipa.utils.g0.a aVar = this.f8818c;
                CountDown countdown4 = videoDetails.getCountdown();
                Intrinsics.checkExpressionValueIsNotNull(countdown4, "videoDetails.countdown");
                aVar.b(countdown4.getCountdown_time());
                this.f8818c.a(1000L);
                this.f8818c.a(new a(cVar, videoDetails));
                this.f8818c.d();
            }
            cVar.e().setOnClickListener(new b(videoDetails));
            return;
        }
        TextView e3 = cVar.e();
        Intrinsics.checkExpressionValueIsNotNull(e3, "holder.tvFishTimeDown");
        e3.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        com.niming.weipa.e.c.b().C(i2, new p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        if (z) {
            CountDown countdown = this.f8817b.getCountdown();
            Long valueOf = countdown != null ? Long.valueOf(countdown.getCountdown_time()) : null;
            if (valueOf == null) {
                Intrinsics.throwNpe();
            }
            if (valueOf.longValue() > 0) {
                TextView e = this.f8819d.e();
                Intrinsics.checkExpressionValueIsNotNull(e, "holder.tvFishTimeDown");
                e.setVisibility(0);
            } else {
                TextView e2 = this.f8819d.e();
                Intrinsics.checkExpressionValueIsNotNull(e2, "holder.tvFishTimeDown");
                e2.setVisibility(8);
            }
            TextView f2 = this.f8819d.f();
            Intrinsics.checkExpressionValueIsNotNull(f2, "holder.tvHot");
            f2.setVisibility(0);
            TextView j2 = this.f8819d.j();
            Intrinsics.checkExpressionValueIsNotNull(j2, "holder.tvTitle");
            j2.setVisibility(0);
            ImageView b2 = this.f8819d.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "holder.ivAvatar");
            b2.setVisibility(0);
            TextView i2 = this.f8819d.i();
            Intrinsics.checkExpressionValueIsNotNull(i2, "holder.tvNickname");
            i2.setVisibility(0);
            TextView d2 = this.f8819d.d();
            Intrinsics.checkExpressionValueIsNotNull(d2, "holder.tvAddFocusOn");
            d2.setVisibility(0);
            TextView g2 = this.f8819d.g();
            Intrinsics.checkExpressionValueIsNotNull(g2, "holder.tvNeedVip");
            if (TextUtils.isEmpty(g2.getText())) {
                TextView g3 = this.f8819d.g();
                Intrinsics.checkExpressionValueIsNotNull(g3, "holder.tvNeedVip");
                g3.setVisibility(4);
            } else {
                TextView g4 = this.f8819d.g();
                Intrinsics.checkExpressionValueIsNotNull(g4, "holder.tvNeedVip");
                g4.setVisibility(0);
            }
            TextView h2 = this.f8819d.h();
            Intrinsics.checkExpressionValueIsNotNull(h2, "holder.tvNeedVip2");
            if (TextUtils.isEmpty(h2.getText())) {
                TextView h3 = this.f8819d.h();
                Intrinsics.checkExpressionValueIsNotNull(h3, "holder.tvNeedVip2");
                h3.setVisibility(4);
            } else {
                TextView h4 = this.f8819d.h();
                Intrinsics.checkExpressionValueIsNotNull(h4, "holder.tvNeedVip2");
                h4.setVisibility(0);
            }
            LinearLayout c2 = this.f8819d.c();
            Intrinsics.checkExpressionValueIsNotNull(c2, "holder.llLabelContainer");
            c2.setVisibility(0);
            return;
        }
        TextView e3 = this.f8819d.e();
        Intrinsics.checkExpressionValueIsNotNull(e3, "holder.tvFishTimeDown");
        e3.setVisibility(4);
        TextView f3 = this.f8819d.f();
        Intrinsics.checkExpressionValueIsNotNull(f3, "holder.tvHot");
        f3.setVisibility(4);
        TextView j3 = this.f8819d.j();
        Intrinsics.checkExpressionValueIsNotNull(j3, "holder.tvTitle");
        j3.setVisibility(4);
        ImageView b3 = this.f8819d.b();
        Intrinsics.checkExpressionValueIsNotNull(b3, "holder.ivAvatar");
        b3.setVisibility(4);
        TextView i3 = this.f8819d.i();
        Intrinsics.checkExpressionValueIsNotNull(i3, "holder.tvNickname");
        i3.setVisibility(4);
        TextView d3 = this.f8819d.d();
        Intrinsics.checkExpressionValueIsNotNull(d3, "holder.tvAddFocusOn");
        d3.setVisibility(4);
        TextView g5 = this.f8819d.g();
        Intrinsics.checkExpressionValueIsNotNull(g5, "holder.tvNeedVip");
        g5.setVisibility(4);
        TextView h5 = this.f8819d.h();
        Intrinsics.checkExpressionValueIsNotNull(h5, "holder.tvNeedVip2");
        h5.setVisibility(4);
        LinearLayout c3 = this.f8819d.c();
        Intrinsics.checkExpressionValueIsNotNull(c3, "holder.llLabelContainer");
        c3.setVisibility(4);
    }
}
