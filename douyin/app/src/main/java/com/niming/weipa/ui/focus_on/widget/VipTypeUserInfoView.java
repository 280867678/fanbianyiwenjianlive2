package com.niming.weipa.ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.R;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.b0;
import com.niming.weipa.utils.g0.d;
import com.niming.weipa.utils.i;
import com.niming.weipa.utils.j;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: VipTypeUserInfoView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/VipTypeUserInfoView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/TabListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "countDownTimer", "Lcom/niming/weipa/utils/downtime/CountDownTimer;", "getCountDownTimer", "()Lcom/niming/weipa/utils/downtime/CountDownTimer;", "setCountDownTimer", "(Lcom/niming/weipa/utils/downtime/CountDownTimer;)V", "getViewRes", "", "initTimeDown", "", "initView", "renderUserInfo", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class VipTypeUserInfoView extends BaseView<TabListModel> {
    @NotNull
    private com.niming.weipa.utils.g0.a o0 = new com.niming.weipa.utils.g0.a();
    private HashMap p0;

    /* compiled from: VipTypeUserInfoView.kt */
    /* loaded from: classes2.dex */
    public static final class a implements d {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UserInfo2 f8688b;

        a(UserInfo2 userInfo2) {
            this.f8688b = userInfo2;
        }

        @Override // com.niming.weipa.utils.g0.d
        public void a(long j) {
            TextView tvTimeDown = (TextView) VipTypeUserInfoView.this.a(R.id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvTimeDown, "tvTimeDown");
            tvTimeDown.setText(this.f8688b.getCountdown_intro() + " " + b0.b(j / 1000));
            TextView tvTimeDown2 = (TextView) VipTypeUserInfoView.this.a(R.id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvTimeDown2, "tvTimeDown");
            if (tvTimeDown2.getVisibility() == 8) {
                TextView tvTimeDown3 = (TextView) VipTypeUserInfoView.this.a(R.id.tvTimeDown);
                Intrinsics.checkExpressionValueIsNotNull(tvTimeDown3, "tvTimeDown");
                tvTimeDown3.setVisibility(0);
            }
        }

        @Override // com.niming.weipa.utils.g0.d
        public void onFinish() {
            TextView tvTimeDown = (TextView) VipTypeUserInfoView.this.a(R.id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvTimeDown, "tvTimeDown");
            tvTimeDown.setVisibility(8);
        }

        @Override // com.niming.weipa.utils.g0.d
        public void onStart() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipTypeUserInfoView.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<TextView, Unit> {
        b() {
            super(1);
        }

        public final void a(TextView textView) {
            Context context = ((BaseView) VipTypeUserInfoView.this).context;
            if (context != null) {
                String countdown_link = j.b().getCountdown_link();
                Intrinsics.checkExpressionValueIsNotNull(countdown_link, "getUserInfo2().countdown_link");
                com.niming.weipa.utils.b.a((Activity) context, countdown_link, false, false, "", 12, (Object) null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: VipTypeUserInfoView.kt */
    /* loaded from: classes2.dex */
    static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            TabListModel data = VipTypeUserInfoView.b(VipTypeUserInfoView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            if (data.getId() == 1) {
                VipDetailActivity4.a aVar = VipDetailActivity4.t0;
                Context context = ((BaseView) VipTypeUserInfoView.this).context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                aVar.a(context);
                return;
            }
            TabListModel data2 = VipTypeUserInfoView.b(VipTypeUserInfoView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            if (data2.getId() == 2) {
                DiamondDetailActivity.a aVar2 = DiamondDetailActivity.r0;
                Context context2 = ((BaseView) VipTypeUserInfoView.this).context;
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                aVar2.a(context2);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipTypeUserInfoView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ TabListModel b(VipTypeUserInfoView vipTypeUserInfoView) {
        return (TabListModel) vipTypeUserInfoView.data;
    }

    private final void c() {
        List split$default;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((TabListModel) data).getId() == 1) {
            TextView tvDiamondLift = (TextView) a(R.id.tvDiamondLift);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondLift, "tvDiamondLift");
            tvDiamondLift.setVisibility(4);
            ImageView ivAvatar = (ImageView) a(R.id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(ivAvatar, "ivAvatar");
            ivAvatar.setVisibility(0);
            TextView tvNickname = (TextView) a(R.id.tvNickname);
            Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
            tvNickname.setVisibility(0);
            TextView tvVipInfo = (TextView) a(R.id.tvVipInfo);
            Intrinsics.checkExpressionValueIsNotNull(tvVipInfo, "tvVipInfo");
            tvVipInfo.setVisibility(0);
            com.niming.weipa.c.a.a(this.context, j.b().getAvatar(), (ImageView) a(R.id.ivAvatar));
            TextView tvNickname2 = (TextView) a(R.id.tvNickname);
            Intrinsics.checkExpressionValueIsNotNull(tvNickname2, "tvNickname");
            tvNickname2.setText(j.b().getNick());
            String vip_expired = j.b().getVip_expired();
            Intrinsics.checkExpressionValueIsNotNull(vip_expired, "getUserInfo2().vip_expired");
            split$default = StringsKt__StringsKt.split$default((CharSequence) vip_expired, new String[]{" "}, false, 0, 6, (Object) null);
            TextView tvVipInfo2 = (TextView) a(R.id.tvVipInfo);
            Intrinsics.checkExpressionValueIsNotNull(tvVipInfo2, "tvVipInfo");
            tvVipInfo2.setText("已开通" + j.b().getRank_type_str() + ' ' + ((String) split$default.get(0)) + "到期");
            TextView tvCharge = (TextView) a(R.id.tvCharge);
            Intrinsics.checkExpressionValueIsNotNull(tvCharge, "tvCharge");
            tvCharge.setText("VIP升级");
            return;
        }
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        if (((TabListModel) data2).getId() == 2) {
            TextView tvDiamondLift2 = (TextView) a(R.id.tvDiamondLift);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondLift2, "tvDiamondLift");
            tvDiamondLift2.setVisibility(0);
            ImageView ivAvatar2 = (ImageView) a(R.id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(ivAvatar2, "ivAvatar");
            ivAvatar2.setVisibility(4);
            TextView tvNickname3 = (TextView) a(R.id.tvNickname);
            Intrinsics.checkExpressionValueIsNotNull(tvNickname3, "tvNickname");
            tvNickname3.setVisibility(4);
            TextView tvVipInfo3 = (TextView) a(R.id.tvVipInfo);
            Intrinsics.checkExpressionValueIsNotNull(tvVipInfo3, "tvVipInfo");
            tvVipInfo3.setVisibility(4);
            TextView tvDiamondLift3 = (TextView) a(R.id.tvDiamondLift);
            Intrinsics.checkExpressionValueIsNotNull(tvDiamondLift3, "tvDiamondLift");
            tvDiamondLift3.setText("钻石余额：" + j.b().getCoins() + (char) 20010);
            TextView tvCharge2 = (TextView) a(R.id.tvCharge);
            Intrinsics.checkExpressionValueIsNotNull(tvCharge2, "tvCharge");
            tvCharge2.setText("充值");
        }
    }

    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.niming.weipa.utils.g0.a getCountDownTimer() {
        return this.o0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_vip_type_userinfo;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        i.a((TextView) a(R.id.tvCharge), 0L, new c(), 1, null);
    }

    public final void setCountDownTimer(@NotNull com.niming.weipa.utils.g0.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.o0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        c();
        b();
    }

    private final void b() {
        UserInfo2 b2 = j.b();
        if (b2.getCountdown_time() > 0) {
            TextView tvTimeDown = (TextView) a(R.id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(tvTimeDown, "tvTimeDown");
            tvTimeDown.setVisibility(0);
            if (b2.getCountdown_display() == 1) {
                this.o0.b(b2.getCountdown_time() * 1000);
                this.o0.a(1000L);
                this.o0.a(new a(b2));
                this.o0.d();
            } else {
                String countdown_intro = b2.getCountdown_intro();
                TextView tvTimeDown2 = (TextView) a(R.id.tvTimeDown);
                Intrinsics.checkExpressionValueIsNotNull(tvTimeDown2, "tvTimeDown");
                tvTimeDown2.setText(countdown_intro);
            }
            i.a((TextView) a(R.id.tvTimeDown), 0L, new b(), 1, null);
            return;
        }
        TextView tvTimeDown3 = (TextView) a(R.id.tvTimeDown);
        Intrinsics.checkExpressionValueIsNotNull(tvTimeDown3, "tvTimeDown");
        tvTimeDown3.setVisibility(8);
    }
}
