package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.TimeUtil;
import com.niming.weipa.utils.p315a.CountDownTimer;
import com.niming.weipa.utils.p315a.TimerListener;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: VipTypeUserInfoView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/VipTypeUserInfoView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/TabListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "countDownTimer", "Lcom/niming/weipa/utils/downtime/CountDownTimer;", "getCountDownTimer", "()Lcom/niming/weipa/utils/downtime/CountDownTimer;", "setCountDownTimer", "(Lcom/niming/weipa/utils/downtime/CountDownTimer;)V", "getViewRes", "", "initTimeDown", "", "initView", "renderUserInfo", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.VipTypeUserInfoView */
/* loaded from: classes2.dex */
public final class VipTypeUserInfoView extends BaseView<TabListModel> {
    @NotNull

    /* renamed from: a */
    private CountDownTimer f30423a = new CountDownTimer();

    /* renamed from: b */
    private HashMap f30424b;

    /* renamed from: a */
    public View m9508a(int i) {
        if (this.f30424b == null) {
            this.f30424b = new HashMap();
        }
        View view = (View) this.f30424b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30424b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9509a() {
        HashMap hashMap = this.f30424b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_vip_type_userinfo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipTypeUserInfoView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.VipTypeUserInfoView$b */
    /* loaded from: classes2.dex */
    public static final class C5728b extends Lambda implements Function1<TextView, Unit> {
        C5728b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9501a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9501a(TextView textView) {
            Context context = VipTypeUserInfoView.this.context;
            if (context != null) {
                String countdown_link = CommonExt.m6550a().getCountdown_link();
                Intrinsics.checkExpressionValueIsNotNull(countdown_link, "getUserInfo2().countdown_link");
                ActivityJumpUtil.m6610a((Activity) context, countdown_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* compiled from: VipTypeUserInfoView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.VipTypeUserInfoView$c */
    /* loaded from: classes2.dex */
    static final class C5729c extends Lambda implements Function1<TextView, Unit> {
        C5729c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9500a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9500a(TextView textView) {
            TabListModel data = VipTypeUserInfoView.m9507a(VipTypeUserInfoView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            if (data.getId() == 1) {
                VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
                Context context = VipTypeUserInfoView.this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                aVar.m6939a(context);
                return;
            }
            TabListModel data2 = VipTypeUserInfoView.m9507a(VipTypeUserInfoView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            if (data2.getId() == 2) {
                DiamondDetailActivity.C6420a aVar2 = DiamondDetailActivity.f32216b;
                Context context2 = VipTypeUserInfoView.this.context;
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                aVar2.m7016a(context2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipTypeUserInfoView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public static final /* synthetic */ TabListModel m9507a(VipTypeUserInfoView vipTypeUserInfoView) {
        return (TabListModel) vipTypeUserInfoView.data;
    }

    @NotNull
    public final CountDownTimer getCountDownTimer() {
        return this.f30423a;
    }

    public final void setCountDownTimer(@NotNull CountDownTimer aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f30423a = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        C6545i.m6557a((TextView) m9508a(C5205R.C5207id.tvCharge), 0L, new C5729c(), 1, null);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        m9504b();
        m9502c();
    }

    /* renamed from: b */
    private final void m9504b() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((TabListModel) data).getId() == 1) {
            TextView tvDiamondLift = (TextView) m9508a(C5205R.C5207id.tvDiamondLift);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondLift, "tvDiamondLift");
            tvDiamondLift.setVisibility(4);
            ImageView ivAvatar = (ImageView) m9508a(C5205R.C5207id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(ivAvatar, "ivAvatar");
            ivAvatar.setVisibility(0);
            TextView tvNickname = (TextView) m9508a(C5205R.C5207id.tvNickname);
            Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
            tvNickname.setVisibility(0);
            TextView tvVipInfo = (TextView) m9508a(C5205R.C5207id.tvVipInfo);
            Intrinsics.checkExpressionValueIsNotNull(tvVipInfo, "tvVipInfo");
            tvVipInfo.setVisibility(0);
            ImageLoaderUtils.m11498f(this.context, CommonExt.m6550a().getAvatar(), (ImageView) m9508a(C5205R.C5207id.ivAvatar));
            TextView tvNickname2 = (TextView) m9508a(C5205R.C5207id.tvNickname);
            Intrinsics.checkExpressionValueIsNotNull(tvNickname2, "tvNickname");
            tvNickname2.setText(CommonExt.m6550a().getNick());
            String vip_expired = CommonExt.m6550a().getVip_expired();
            Intrinsics.checkExpressionValueIsNotNull(vip_expired, "getUserInfo2().vip_expired");
            TextView tvVipInfo2 = (TextView) m9508a(C5205R.C5207id.tvVipInfo);
            Intrinsics.checkExpressionValueIsNotNull(tvVipInfo2, "tvVipInfo");
            tvVipInfo2.setText("已开通" + CommonExt.m6550a().getRank_type_str() + ' ' + ((String) StringsKt.split$default((CharSequence) vip_expired, new String[]{" "}, false, 0, 6, (Object) null).get(0)) + "到期");
            TextView tvCharge = (TextView) m9508a(C5205R.C5207id.tvCharge);
            Intrinsics.checkExpressionValueIsNotNull(tvCharge, "tvCharge");
            tvCharge.setText("VIP升级");
            return;
        }
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        if (((TabListModel) data2).getId() == 2) {
            TextView tvDiamondLift2 = (TextView) m9508a(C5205R.C5207id.tvDiamondLift);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondLift2, "tvDiamondLift");
            tvDiamondLift2.setVisibility(0);
            ImageView ivAvatar2 = (ImageView) m9508a(C5205R.C5207id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(ivAvatar2, "ivAvatar");
            ivAvatar2.setVisibility(4);
            TextView tvNickname3 = (TextView) m9508a(C5205R.C5207id.tvNickname);
            Intrinsics.checkExpressionValueIsNotNull(tvNickname3, "tvNickname");
            tvNickname3.setVisibility(4);
            TextView tvVipInfo3 = (TextView) m9508a(C5205R.C5207id.tvVipInfo);
            Intrinsics.checkExpressionValueIsNotNull(tvVipInfo3, "tvVipInfo");
            tvVipInfo3.setVisibility(4);
            TextView tvDiamondLift3 = (TextView) m9508a(C5205R.C5207id.tvDiamondLift);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondLift3, "tvDiamondLift");
            tvDiamondLift3.setText("钻石余额：" + CommonExt.m6550a().getCoins() + (char) 20010);
            TextView tvCharge2 = (TextView) m9508a(C5205R.C5207id.tvCharge);
            Intrinsics.checkExpressionValueIsNotNull(tvCharge2, "tvCharge");
            tvCharge2.setText("充值");
        }
    }

    /* renamed from: c */
    private final void m9502c() {
        UserInfo2 a = CommonExt.m6550a();
        if (a.getCountdown_time() > 0) {
            TextView tvTimeDown = (TextView) m9508a(C5205R.C5207id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvTimeDown, "tvTimeDown");
            tvTimeDown.setVisibility(0);
            if (a.getCountdown_display() == 1) {
                this.f30423a.m6656a(a.getCountdown_time() * 1000);
                this.f30423a.m6651b(1000L);
                this.f30423a.m6653a(new C5727a(a));
                this.f30423a.m6657a();
            } else {
                String countdown_intro = a.getCountdown_intro();
                TextView tvTimeDown2 = (TextView) m9508a(C5205R.C5207id.tvTimeDown);
                Intrinsics.checkExpressionValueIsNotNull(tvTimeDown2, "tvTimeDown");
                tvTimeDown2.setText(countdown_intro);
            }
            C6545i.m6557a((TextView) m9508a(C5205R.C5207id.tvTimeDown), 0L, new C5728b(), 1, null);
            return;
        }
        TextView tvTimeDown3 = (TextView) m9508a(C5205R.C5207id.tvTimeDown);
        Intrinsics.checkExpressionValueIsNotNull(tvTimeDown3, "tvTimeDown");
        tvTimeDown3.setVisibility(8);
    }

    /* compiled from: VipTypeUserInfoView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/VipTypeUserInfoView$initTimeDown$1", "Lcom/niming/weipa/utils/downtime/TimerListener;", "onFinish", "", "onStart", "onTick", "millisUntilFinished", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.VipTypeUserInfoView$a */
    /* loaded from: classes2.dex */
    public static final class C5727a implements TimerListener {

        /* renamed from: b */
        final /* synthetic */ UserInfo2 f30426b;

        @Override // com.niming.weipa.utils.p315a.TimerListener
        /* renamed from: a */
        public void mo6639a() {
        }

        C5727a(UserInfo2 userInfo2) {
            this.f30426b = userInfo2;
        }

        @Override // com.niming.weipa.utils.p315a.TimerListener
        /* renamed from: b */
        public void mo6637b() {
            TextView tvTimeDown = (TextView) VipTypeUserInfoView.this.m9508a(C5205R.C5207id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvTimeDown, "tvTimeDown");
            tvTimeDown.setVisibility(8);
        }

        @Override // com.niming.weipa.utils.p315a.TimerListener
        /* renamed from: a */
        public void mo6638a(long j) {
            TextView tvTimeDown = (TextView) VipTypeUserInfoView.this.m9508a(C5205R.C5207id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvTimeDown, "tvTimeDown");
            tvTimeDown.setText(this.f30426b.getCountdown_intro() + " " + TimeUtil.m6625a(j / 1000));
            TextView tvTimeDown2 = (TextView) VipTypeUserInfoView.this.m9508a(C5205R.C5207id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvTimeDown2, "tvTimeDown");
            if (tvTimeDown2.getVisibility() == 8) {
                TextView tvTimeDown3 = (TextView) VipTypeUserInfoView.this.m9508a(C5205R.C5207id.tvTimeDown);
                Intrinsics.checkExpressionValueIsNotNull(tvTimeDown3, "tvTimeDown");
                tvTimeDown3.setVisibility(0);
            }
        }
    }
}
