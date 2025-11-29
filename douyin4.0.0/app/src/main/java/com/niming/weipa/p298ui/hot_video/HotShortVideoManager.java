package com.niming.weipa.p298ui.hot_video;

import android.app.Activity;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.HotShortVideoAdapter2;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.TimeUtil;
import com.niming.weipa.utils.p315a.CountDownTimer;
import com.niming.weipa.utils.p315a.TimerListener;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.niming.weipa.widget.VideoVipPayDiamondDialogFragment;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\u0010\b\u001a\u00060\tR\u00020\n¢\u0006\u0002\u0010\u000bJ\u001c\u0010\u001c\u001a\u00020\u001d2\n\u0010\b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u001c\u0010\u001e\u001a\u00020\u001d2\n\u0010\b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0007J\u001c\u0010#\u001a\u00020\u001d2\n\u0010\b\u001a\u00060\tR\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u001dH\u0002J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020&H\u0002J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020-H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\b\u001a\u00060\tR\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006."}, m3940d2 = {"Lcom/niming/weipa/ui/hot_video/HotShortVideoManager;", "", "activity", "Landroid/app/Activity;", "videoDetails", "Lcom/niming/weipa/model/VideoDetails;", "countDownTimer", "Lcom/niming/weipa/utils/downtime/CountDownTimer;", "holder", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;", "Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2;", "(Landroid/app/Activity;Lcom/niming/weipa/model/VideoDetails;Lcom/niming/weipa/utils/downtime/CountDownTimer;Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;)V", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "getCountDownTimer", "()Lcom/niming/weipa/utils/downtime/CountDownTimer;", "setCountDownTimer", "(Lcom/niming/weipa/utils/downtime/CountDownTimer;)V", "getHolder", "()Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;", "setHolder", "(Lcom/niming/weipa/ui/hot_video/HotShortVideoAdapter2$HotShortVideoItemView;)V", "getVideoDetails", "()Lcom/niming/weipa/model/VideoDetails;", "setVideoDetails", "(Lcom/niming/weipa/model/VideoDetails;)V", "initFishCountDown", "", "initFrom", "initListener", "onEventHomePageAttentionStatus", "item", "Lcom/niming/weipa/model/HomePageAttentionStatusBus;", "relationDo", "sendAttentionStatusBus", "follow", "", "showPayTipDialog", "touchProgressUI", "show", "updateFlowUI", "videoBuy", "video_id", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.hot_video.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class HotShortVideoManager {
    @NotNull

    /* renamed from: a */
    private Activity f30802a;
    @NotNull

    /* renamed from: b */
    private VideoDetails f30803b;
    @NotNull

    /* renamed from: c */
    private CountDownTimer f30804c;
    @NotNull

    /* renamed from: d */
    private HotShortVideoAdapter2.C5820c f30805d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$c */
    /* loaded from: classes2.dex */
    public static final class C5850c extends Lambda implements Function1<TextView, Unit> {
        C5850c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8974a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8974a(TextView textView) {
            VipDetailActivity4.f32256b.m6939a(HotShortVideoManager.this.m8997a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$d */
    /* loaded from: classes2.dex */
    public static final class C5851d extends Lambda implements Function1<TextView, Unit> {
        C5851d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8973a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8973a(TextView textView) {
            HotShortVideoManager.this.m8975f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$e */
    /* loaded from: classes2.dex */
    public static final class C5852e extends Lambda implements Function1<TextView, Unit> {
        C5852e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8972a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8972a(TextView textView) {
            HotShortVideoManager.this.m8975f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$f */
    /* loaded from: classes2.dex */
    public static final class C5853f extends Lambda implements Function1<TextView, Unit> {
        C5853f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8971a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8971a(TextView textView) {
            HotShortVideoManager.this.m8975f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$g */
    /* loaded from: classes2.dex */
    public static final class C5854g extends Lambda implements Function1<TextView, Unit> {
        C5854g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8970a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8970a(TextView textView) {
            VipDetailActivity4.f32256b.m6939a(HotShortVideoManager.this.m8997a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$h */
    /* loaded from: classes2.dex */
    public static final class C5855h extends Lambda implements Function1<TextView, Unit> {
        C5855h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8969a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8969a(TextView textView) {
            HotShortVideoManager eVar = HotShortVideoManager.this;
            eVar.m8983b(eVar.m8977d(), HotShortVideoManager.this.m8984b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$i */
    /* loaded from: classes2.dex */
    public static final class C5856i extends Lambda implements Function1<ImageView, Unit> {

        /* renamed from: a */
        public static final C5856i f30810a = new C5856i();

        C5856i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m8968a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8968a(ImageView imageView) {
            EventUtils.m12180c(new NoticeEvent(7));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$j */
    /* loaded from: classes2.dex */
    public static final class C5857j extends Lambda implements Function1<TextView, Unit> {

        /* renamed from: a */
        public static final C5857j f30811a = new C5857j();

        C5857j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8967a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8967a(TextView textView) {
            EventUtils.m12180c(new NoticeEvent(7));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$k */
    /* loaded from: classes2.dex */
    public static final class C5858k extends Lambda implements Function1<TextView, Unit> {
        C5858k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8966a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8966a(TextView textView) {
            Activity a = HotShortVideoManager.this.m8997a();
            CountDown countdown = HotShortVideoManager.this.m8984b().getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown, "videoDetails.countdown");
            String countdown_link = countdown.getCountdown_link();
            Intrinsics.checkExpressionValueIsNotNull(countdown_link, "videoDetails.countdown.countdown_link");
            ActivityJumpUtil.m6610a(a, countdown_link, false, false, 12, null);
        }
    }

    public HotShortVideoManager(@NotNull Activity activity, @NotNull VideoDetails videoDetails, @NotNull CountDownTimer countDownTimer, @NotNull HotShortVideoAdapter2.C5820c holder) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(videoDetails, "videoDetails");
        Intrinsics.checkParameterIsNotNull(countDownTimer, "countDownTimer");
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        this.f30802a = activity;
        this.f30803b = videoDetails;
        this.f30804c = countDownTimer;
        this.f30805d = holder;
        m8979c(this.f30805d, this.f30803b);
        m8991a(this.f30805d, this.f30803b);
    }

    @NotNull
    /* renamed from: a */
    public final Activity m8997a() {
        return this.f30802a;
    }

    /* renamed from: a */
    public final void m8995a(@NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "<set-?>");
        this.f30802a = activity;
    }

    /* renamed from: a */
    public final void m8993a(@NotNull VideoDetails videoDetails) {
        Intrinsics.checkParameterIsNotNull(videoDetails, "<set-?>");
        this.f30803b = videoDetails;
    }

    /* renamed from: a */
    public final void m8992a(@NotNull HotShortVideoAdapter2.C5820c cVar) {
        Intrinsics.checkParameterIsNotNull(cVar, "<set-?>");
        this.f30805d = cVar;
    }

    /* renamed from: a */
    public final void m8986a(@NotNull CountDownTimer aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f30804c = aVar;
    }

    @NotNull
    /* renamed from: b */
    public final VideoDetails m8984b() {
        return this.f30803b;
    }

    @NotNull
    /* renamed from: c */
    public final CountDownTimer m8980c() {
        return this.f30804c;
    }

    @NotNull
    /* renamed from: d */
    public final HotShortVideoAdapter2.C5820c m8977d() {
        return this.f30805d;
    }

    /* renamed from: a */
    private final void m8991a(HotShortVideoAdapter2.C5820c cVar, VideoDetails videoDetails) {
        EventUtils.m12182a(this);
        m8981b(videoDetails.getIs_attention());
        if (videoDetails.getAuth_error() != null) {
            TextView h = cVar.m9109h();
            Intrinsics.checkExpressionValueIsNotNull(h, "holder.tvNeedVip");
            h.setVisibility(0);
            String str = "";
            VideoDetails.AuthError auth_error = videoDetails.getAuth_error();
            Intrinsics.checkExpressionValueIsNotNull(auth_error, "videoDetails.auth_error");
            if (auth_error.getKey() == 1001) {
                str = "开通VIP观看完整版";
                TextView i = cVar.m9108i();
                Intrinsics.checkExpressionValueIsNotNull(i, "holder.tvNeedVip2");
                i.setText("");
                TextView i2 = cVar.m9108i();
                Intrinsics.checkExpressionValueIsNotNull(i2, "holder.tvNeedVip2");
                i2.setVisibility(8);
                C6545i.m6557a(cVar.m9109h(), 0L, new C5850c(), 1, null);
            } else {
                VideoDetails.AuthError auth_error2 = videoDetails.getAuth_error();
                Intrinsics.checkExpressionValueIsNotNull(auth_error2, "videoDetails.auth_error");
                if (auth_error2.getKey() == 1002) {
                    if (Intrinsics.areEqual("y", CommonExt.m6550a().getIs_vip())) {
                        TextView i3 = cVar.m9108i();
                        Intrinsics.checkExpressionValueIsNotNull(i3, "holder.tvNeedVip2");
                        i3.setVisibility(0);
                        str = "VIP" + videoDetails.getVip_coins() + "钻石 ";
                        TextView i4 = cVar.m9108i();
                        Intrinsics.checkExpressionValueIsNotNull(i4, "holder.tvNeedVip2");
                        i4.setText("原价" + videoDetails.getCoins() + "钻石");
                        TextView i5 = cVar.m9108i();
                        Intrinsics.checkExpressionValueIsNotNull(i5, "holder.tvNeedVip2");
                        TextPaint paint = i5.getPaint();
                        Intrinsics.checkExpressionValueIsNotNull(paint, "holder.tvNeedVip2.paint");
                        paint.setFlags(16);
                        C6545i.m6557a(cVar.m9108i(), 0L, new C5851d(), 1, null);
                        C6545i.m6557a(cVar.m9109h(), 0L, new C5852e(), 1, null);
                    } else {
                        TextView i6 = cVar.m9108i();
                        Intrinsics.checkExpressionValueIsNotNull(i6, "holder.tvNeedVip2");
                        i6.setVisibility(0);
                        str = String.valueOf(videoDetails.getCoins()) + "钻石购买";
                        TextView i7 = cVar.m9108i();
                        Intrinsics.checkExpressionValueIsNotNull(i7, "holder.tvNeedVip2");
                        i7.setText("开通VIP" + videoDetails.getVip_coins() + "钻石");
                        C6545i.m6557a(cVar.m9109h(), 0L, new C5853f(), 1, null);
                        C6545i.m6557a(cVar.m9108i(), 0L, new C5854g(), 1, null);
                    }
                }
            }
            TextView h2 = cVar.m9109h();
            Intrinsics.checkExpressionValueIsNotNull(h2, "holder.tvNeedVip");
            h2.setText(str);
        } else {
            TextView h3 = cVar.m9109h();
            Intrinsics.checkExpressionValueIsNotNull(h3, "holder.tvNeedVip");
            h3.setText("");
            TextView h4 = cVar.m9109h();
            Intrinsics.checkExpressionValueIsNotNull(h4, "holder.tvNeedVip");
            h4.setVisibility(8);
            TextView i8 = cVar.m9108i();
            Intrinsics.checkExpressionValueIsNotNull(i8, "holder.tvNeedVip2");
            i8.setText("");
            TextView i9 = cVar.m9108i();
            Intrinsics.checkExpressionValueIsNotNull(i9, "holder.tvNeedVip2");
            i9.setVisibility(8);
        }
        m8976e();
    }

    /* renamed from: e */
    private final void m8976e() {
        C6545i.m6557a(this.f30805d.m9111g(), 0L, new C5855h(), 1, null);
        C6545i.m6557a(this.f30805d.m9115e(), 0L, C5856i.f30810a, 1, null);
        C6545i.m6557a(this.f30805d.m9113f(), 0L, C5857j.f30811a, 1, null);
        C6545i.m6557a(this.f30805d.m9121b(), 0L, new C5858k(), 1, null);
        this.f30805d.m9126a().setSampleCoverVideoListener(new C5859l());
    }

    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoManager$initListener$5", "Lcom/niming/weipa/ui/hot_video/SampleCoverVideoListener;", "clickGoShareVideo", "", "clickGoVip", "clickPlayVideo", "onTouchProgress", "down", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$l */
    /* loaded from: classes2.dex */
    public static final class C5859l implements SampleCoverVideoListener {
        @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
        /* renamed from: b */
        public void mo8846b() {
        }

        @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
        /* renamed from: c */
        public void mo8845c() {
        }

        C5859l() {
        }

        @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
        /* renamed from: a */
        public void mo8848a() {
            HotShortVideoManager.this.m8977d().m9126a().m9175n();
        }

        @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
        /* renamed from: a */
        public void mo8847a(boolean z) {
            HotShortVideoManager.this.m8985a(!z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8985a(boolean z) {
        if (z) {
            CountDown countdown = this.f30803b.getCountdown();
            Long valueOf = countdown != null ? Long.valueOf(countdown.getCountdown_time()) : null;
            if (valueOf == null) {
                Intrinsics.throwNpe();
            }
            if (valueOf.longValue() > 0) {
                TextView b = this.f30805d.m9121b();
                Intrinsics.checkExpressionValueIsNotNull(b, "holder.tvFishTimeDown");
                b.setVisibility(0);
            } else {
                TextView b2 = this.f30805d.m9121b();
                Intrinsics.checkExpressionValueIsNotNull(b2, "holder.tvFishTimeDown");
                b2.setVisibility(8);
            }
            TextView c = this.f30805d.m9119c();
            Intrinsics.checkExpressionValueIsNotNull(c, "holder.tvHot");
            c.setVisibility(0);
            TextView d = this.f30805d.m9117d();
            Intrinsics.checkExpressionValueIsNotNull(d, "holder.tvTitle");
            d.setVisibility(0);
            ImageView e = this.f30805d.m9115e();
            Intrinsics.checkExpressionValueIsNotNull(e, "holder.ivAvatar");
            e.setVisibility(0);
            TextView f = this.f30805d.m9113f();
            Intrinsics.checkExpressionValueIsNotNull(f, "holder.tvNickname");
            f.setVisibility(0);
            TextView g = this.f30805d.m9111g();
            Intrinsics.checkExpressionValueIsNotNull(g, "holder.tvAddFocusOn");
            g.setVisibility(0);
            TextView h = this.f30805d.m9109h();
            Intrinsics.checkExpressionValueIsNotNull(h, "holder.tvNeedVip");
            if (TextUtils.isEmpty(h.getText())) {
                TextView h2 = this.f30805d.m9109h();
                Intrinsics.checkExpressionValueIsNotNull(h2, "holder.tvNeedVip");
                h2.setVisibility(4);
            } else {
                TextView h3 = this.f30805d.m9109h();
                Intrinsics.checkExpressionValueIsNotNull(h3, "holder.tvNeedVip");
                h3.setVisibility(0);
            }
            TextView i = this.f30805d.m9108i();
            Intrinsics.checkExpressionValueIsNotNull(i, "holder.tvNeedVip2");
            if (TextUtils.isEmpty(i.getText())) {
                TextView i2 = this.f30805d.m9108i();
                Intrinsics.checkExpressionValueIsNotNull(i2, "holder.tvNeedVip2");
                i2.setVisibility(4);
            } else {
                TextView i3 = this.f30805d.m9108i();
                Intrinsics.checkExpressionValueIsNotNull(i3, "holder.tvNeedVip2");
                i3.setVisibility(0);
            }
            LinearLayout j = this.f30805d.m9107j();
            Intrinsics.checkExpressionValueIsNotNull(j, "holder.llLabelContainer");
            j.setVisibility(0);
            return;
        }
        TextView b3 = this.f30805d.m9121b();
        Intrinsics.checkExpressionValueIsNotNull(b3, "holder.tvFishTimeDown");
        b3.setVisibility(4);
        TextView c2 = this.f30805d.m9119c();
        Intrinsics.checkExpressionValueIsNotNull(c2, "holder.tvHot");
        c2.setVisibility(4);
        TextView d2 = this.f30805d.m9117d();
        Intrinsics.checkExpressionValueIsNotNull(d2, "holder.tvTitle");
        d2.setVisibility(4);
        ImageView e2 = this.f30805d.m9115e();
        Intrinsics.checkExpressionValueIsNotNull(e2, "holder.ivAvatar");
        e2.setVisibility(4);
        TextView f2 = this.f30805d.m9113f();
        Intrinsics.checkExpressionValueIsNotNull(f2, "holder.tvNickname");
        f2.setVisibility(4);
        TextView g2 = this.f30805d.m9111g();
        Intrinsics.checkExpressionValueIsNotNull(g2, "holder.tvAddFocusOn");
        g2.setVisibility(4);
        TextView h4 = this.f30805d.m9109h();
        Intrinsics.checkExpressionValueIsNotNull(h4, "holder.tvNeedVip");
        h4.setVisibility(4);
        TextView i4 = this.f30805d.m9108i();
        Intrinsics.checkExpressionValueIsNotNull(i4, "holder.tvNeedVip2");
        i4.setVisibility(4);
        LinearLayout j2 = this.f30805d.m9107j();
        Intrinsics.checkExpressionValueIsNotNull(j2, "holder.llLabelContainer");
        j2.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public final void m8975f() {
        int i;
        StringBuilder sb;
        VideoVipPayDiamondDialogFragment.C6606a aVar = VideoVipPayDiamondDialogFragment.f32949e;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("支持原创，付费给 ");
        VideoInfo2.UserBean user = this.f30803b.getUser();
        sb2.append(user != null ? user.getNick() : null);
        String sb3 = sb2.toString();
        if (Intrinsics.areEqual(CommonExt.m6550a().getIs_vip(), "y")) {
            sb = new StringBuilder();
            sb.append("VIP优惠价 ");
            i = this.f30803b.getVip_coins();
        } else {
            sb = new StringBuilder();
            sb.append("非VIP");
            i = this.f30803b.getCoins();
        }
        sb.append(i);
        sb.append("钻石购买");
        aVar.m6188a(sb3, sb.toString(), this.f30803b.getVip_coins(), this.f30803b.getCoins()).m6199b(new C5861n()).m6204a(this.f30802a);
    }

    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoManager$showPayTipDialog$1", "Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$OnClickMakeSure;", "clickMakeSure", "", "dialog", "Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment;", "diamondNotEnough", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$n */
    /* loaded from: classes2.dex */
    public static final class C5861n implements VideoVipPayDiamondDialogFragment.AbstractC6607b {
        C5861n() {
        }

        @Override // com.niming.weipa.widget.VideoVipPayDiamondDialogFragment.AbstractC6607b
        /* renamed from: a */
        public void mo6187a(@NotNull VideoVipPayDiamondDialogFragment dialog, boolean z) {
            Intrinsics.checkParameterIsNotNull(dialog, "dialog");
            if (z) {
                DiamondDetailActivity.f32216b.m7016a(HotShortVideoManager.this.m8997a());
                return;
            }
            int coins = CommonExt.m6550a().getCoins();
            VideoDetails b = HotShortVideoManager.this.m8984b();
            Integer valueOf = b != null ? Integer.valueOf(b.getVip_coins()) : null;
            if (valueOf == null) {
                Intrinsics.throwNpe();
            }
            if (coins < valueOf.intValue()) {
                ToastUtils.m30052a("余额不足，前去充值", new Object[0]);
                dialog.m6196c("余额不足，前去充值");
                return;
            }
            dialog.dismissAllowingStateLoss();
            HotShortVideoManager eVar = HotShortVideoManager.this;
            eVar.m8996a(eVar.m8984b().getId());
        }
    }

    /* renamed from: b */
    private final void m8981b(boolean z) {
        if (this.f30803b.getUser() != null) {
            VideoInfo2.UserBean user = this.f30803b.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "videoDetails.user");
            if (!TextUtils.isEmpty(user.getCode())) {
                if (z) {
                    this.f30805d.m9111g().setBackgroundResource(R.drawable.shape_white_a26_r16);
                    TextView g = this.f30805d.m9111g();
                    Intrinsics.checkExpressionValueIsNotNull(g, "holder.tvAddFocusOn");
                    g.setText("取消关注");
                    this.f30805d.m9111g().postDelayed(new RunnableC5862o(), 500L);
                    return;
                }
                this.f30805d.m9111g().setBackgroundResource(R.drawable.shape_blue_r17);
                TextView g2 = this.f30805d.m9111g();
                Intrinsics.checkExpressionValueIsNotNull(g2, "holder.tvAddFocusOn");
                g2.setText("关注");
                TextView g3 = this.f30805d.m9111g();
                Intrinsics.checkExpressionValueIsNotNull(g3, "holder.tvAddFocusOn");
                g3.setVisibility(0);
                return;
            }
        }
        TextView g4 = this.f30805d.m9111g();
        Intrinsics.checkExpressionValueIsNotNull(g4, "holder.tvAddFocusOn");
        g4.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$o */
    /* loaded from: classes2.dex */
    public static final class RunnableC5862o implements Runnable {
        RunnableC5862o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextView g = HotShortVideoManager.this.m8977d().m9111g();
            Intrinsics.checkExpressionValueIsNotNull(g, "holder.tvAddFocusOn");
            g.setVisibility(8);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8994a(@NotNull HomePageAttentionStatusBus item) {
        Intrinsics.checkParameterIsNotNull(item, "item");
        String targetId = item.getTargetId();
        VideoInfo2.UserBean user = this.f30803b.getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "videoDetails.user");
        if (Intrinsics.areEqual(targetId, user.getCode())) {
            m8981b(item.getFollowed());
        }
    }

    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoManager$relationDo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$m */
    /* loaded from: classes2.dex */
    public static final class C5860m extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ VideoDetails f30814b;

        C5860m(VideoDetails videoDetails) {
            this.f30814b = videoDetails;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                if (this.f30814b.getIs_attention()) {
                    this.f30814b.setIs_attention(0);
                } else {
                    this.f30814b.setIs_attention(1);
                }
                HotShortVideoManager.this.m8978c(this.f30814b.getIs_attention());
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8983b(HotShortVideoAdapter2.C5820c cVar, VideoDetails videoDetails) {
        HttpHelper2 a = HttpHelper2.m11293a();
        VideoInfo2.UserBean user = videoDetails.getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "videoDetails.user");
        a.m11179m(user.getCode(), new C5860m(videoDetails));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m8978c(boolean z) {
        if (this.f30803b.getUser() != null) {
            VideoInfo2.UserBean user = this.f30803b.getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "videoDetails.user");
            if (!TextUtils.isEmpty(user.getCode())) {
                VideoInfo2.UserBean user2 = this.f30803b.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user2, "videoDetails.user");
                EventUtils.m12180c(new HomePageAttentionStatusBus(user2.getCode(), z));
            }
        }
    }

    /* renamed from: c */
    private final void m8979c(HotShortVideoAdapter2.C5820c cVar, VideoDetails videoDetails) {
        CountDown countdown = videoDetails.getCountdown();
        String str = null;
        Long valueOf = countdown != null ? Long.valueOf(countdown.getCountdown_time()) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        if (valueOf.longValue() > 0) {
            TextView b = cVar.m9121b();
            Intrinsics.checkExpressionValueIsNotNull(b, "holder.tvFishTimeDown");
            b.setVisibility(0);
            CountDown countdown2 = videoDetails.getCountdown();
            if (countdown2 == null || countdown2.getCountdown_display() != 1) {
                CountDown countdown3 = videoDetails.getCountdown();
                if (countdown3 != null) {
                    str = countdown3.getCountdown_intro();
                }
                TextView b2 = cVar.m9121b();
                Intrinsics.checkExpressionValueIsNotNull(b2, "holder.tvFishTimeDown");
                b2.setText(str);
            } else {
                CountDownTimer aVar = this.f30804c;
                CountDown countdown4 = videoDetails.getCountdown();
                Intrinsics.checkExpressionValueIsNotNull(countdown4, "videoDetails.countdown");
                aVar.m6656a(countdown4.getCountdown_time());
                this.f30804c.m6651b(1000L);
                this.f30804c.m6653a(new C5848a(cVar, videoDetails));
                this.f30804c.m6657a();
            }
            cVar.m9121b().setOnClickListener(new View$OnClickListenerC5849b(videoDetails));
            return;
        }
        TextView b3 = cVar.m9121b();
        Intrinsics.checkExpressionValueIsNotNull(b3, "holder.tvFishTimeDown");
        b3.setVisibility(8);
    }

    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoManager$initFishCountDown$1", "Lcom/niming/weipa/utils/downtime/TimerListener;", "onFinish", "", "onStart", "onTick", "millisUntilFinished", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$a */
    /* loaded from: classes2.dex */
    public static final class C5848a implements TimerListener {

        /* renamed from: a */
        final /* synthetic */ HotShortVideoAdapter2.C5820c f30806a;

        /* renamed from: b */
        final /* synthetic */ VideoDetails f30807b;

        @Override // com.niming.weipa.utils.p315a.TimerListener
        /* renamed from: a */
        public void mo6639a() {
        }

        C5848a(HotShortVideoAdapter2.C5820c cVar, VideoDetails videoDetails) {
            this.f30806a = cVar;
            this.f30807b = videoDetails;
        }

        @Override // com.niming.weipa.utils.p315a.TimerListener
        /* renamed from: b */
        public void mo6637b() {
            TextView b = this.f30806a.m9121b();
            Intrinsics.checkExpressionValueIsNotNull(b, "holder.tvFishTimeDown");
            b.setVisibility(8);
        }

        @Override // com.niming.weipa.utils.p315a.TimerListener
        /* renamed from: a */
        public void mo6638a(long j) {
            StringBuilder sb = new StringBuilder();
            CountDown countdown = this.f30807b.getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown, "videoDetails.countdown");
            sb.append(countdown.getCountdown_intro());
            sb.append(" ");
            sb.append(TimeUtil.m6625a(j / 1000));
            String sb2 = sb.toString();
            TextView b = this.f30806a.m9121b();
            Intrinsics.checkExpressionValueIsNotNull(b, "holder.tvFishTimeDown");
            b.setText(sb2);
            TextView b2 = this.f30806a.m9121b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "holder.tvFishTimeDown");
            if (b2.getVisibility() == 8) {
                TextView b3 = this.f30806a.m9121b();
                Intrinsics.checkExpressionValueIsNotNull(b3, "holder.tvFishTimeDown");
                b3.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5849b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ VideoDetails f30809b;

        View$OnClickListenerC5849b(VideoDetails videoDetails) {
            this.f30809b = videoDetails;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CountDown countdown = this.f30809b.getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown, "videoDetails.countdown");
            if (!TextUtils.isEmpty(countdown.getCountdown_link())) {
                Activity a = HotShortVideoManager.this.m8997a();
                CountDown countdown2 = this.f30809b.getCountdown();
                Intrinsics.checkExpressionValueIsNotNull(countdown2, "videoDetails.countdown");
                String countdown_link = countdown2.getCountdown_link();
                Intrinsics.checkExpressionValueIsNotNull(countdown_link, "videoDetails.countdown.countdown_link");
                ActivityJumpUtil.m6610a(a, countdown_link, false, false, 12, null);
            } else if (this.f30809b.getCoins() > 0) {
                DiamondDetailActivity.f32216b.m7016a(HotShortVideoManager.this.m8997a());
            } else {
                VipDetailActivity4.f32256b.m6939a(HotShortVideoManager.this.m8997a());
            }
        }
    }

    /* compiled from: HotShortVideoManager.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoManager$videoBuy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.hot_video.e$p */
    /* loaded from: classes2.dex */
    public static final class C5863p extends AbsHttpCallback {
        C5863p() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoBuyModel data = (VideoBuyModel) JSONUtil.m12169a(result.getData(), VideoBuyModel.class);
                VideoDetails b = HotShortVideoManager.this.m8984b();
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                b.setMu(data.getU());
                HotShortVideoManager.this.m8977d().m9126a().mo5029a(data.getU(), true, "这是title");
                HotShortVideoManager.this.m8977d().m9126a().mo4314q();
                UserInfo2 a = CommonExt.m6550a();
                a.setCoins(a.getCoins() - HotShortVideoManager.this.m8984b().getCoins());
                ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, a);
                TextView h = HotShortVideoManager.this.m8977d().m9109h();
                Intrinsics.checkExpressionValueIsNotNull(h, "holder.tvNeedVip");
                h.setVisibility(8);
                TextView i = HotShortVideoManager.this.m8977d().m9108i();
                Intrinsics.checkExpressionValueIsNotNull(i, "holder.tvNeedVip2");
                i.setVisibility(8);
                TextView h2 = HotShortVideoManager.this.m8977d().m9109h();
                Intrinsics.checkExpressionValueIsNotNull(h2, "holder.tvNeedVip");
                h2.setText("");
                TextView i2 = HotShortVideoManager.this.m8977d().m9108i();
                Intrinsics.checkExpressionValueIsNotNull(i2, "holder.tvNeedVip2");
                i2.setText("");
                ToastUtils.m30052a("购买成功", new Object[0]);
                return;
            }
            VideoTipsDialogFragment.C6603a aVar = VideoTipsDialogFragment.f32941g;
            String message = result.getMessage();
            Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
            VideoTipsDialogFragment a2 = aVar.m6207a(message, "充值钻石");
            Activity a3 = HotShortVideoManager.this.m8997a();
            if (a3 != null) {
                a2.show(((FragmentActivity) a3).getSupportFragmentManager(), "VideoTipsDialogFragment");
                a2.m6215b(new C5864a());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        }

        /* compiled from: HotShortVideoManager.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/hot_video/HotShortVideoManager$videoBuy$1$onSuccess$1", "Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "clickMakeSure", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.hot_video.e$p$a */
        /* loaded from: classes2.dex */
        public static final class C5864a implements VideoTipsDialogFragment.AbstractC6604b {
            C5864a() {
            }

            @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC6604b
            /* renamed from: a */
            public void mo6206a() {
                VideoDetails.AuthError auth_error = HotShortVideoManager.this.m8984b().getAuth_error();
                Intrinsics.checkExpressionValueIsNotNull(auth_error, "videoDetails.auth_error");
                switch (auth_error.getKey()) {
                    case 1001:
                        VipDetailActivity4.f32256b.m6939a(HotShortVideoManager.this.m8997a());
                        return;
                    case 1002:
                        DiamondDetailActivity.f32216b.m7016a(HotShortVideoManager.this.m8997a());
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8996a(int i) {
        HttpHelper2.m11293a().m11184l(i, new C5863p());
    }
}
