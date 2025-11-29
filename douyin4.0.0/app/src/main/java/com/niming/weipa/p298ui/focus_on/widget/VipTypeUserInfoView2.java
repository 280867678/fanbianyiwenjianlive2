package com.niming.weipa.p298ui.focus_on.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RecommendModel;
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
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: VipTypeUserInfoView2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0002H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006!"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/VipTypeUserInfoView2;", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "countDownTimer", "Lcom/niming/weipa/utils/downtime/CountDownTimer;", "getCountDownTimer", "()Lcom/niming/weipa/utils/downtime/CountDownTimer;", "setCountDownTimer", "(Lcom/niming/weipa/utils/downtime/CountDownTimer;)V", "data", "Lcom/niming/weipa/model/TabListModel;", "getData", "()Lcom/niming/weipa/model/TabListModel;", "setData", "(Lcom/niming/weipa/model/TabListModel;)V", "getView", "()Landroid/view/View;", "setView", "(Landroid/view/View;)V", "initTimeDown", "", "renderUserInfo", "update", "t", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.s  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class VipTypeUserInfoView2 extends BaseViewHolderViewHolder<RecommendBinderModel> {
    @NotNull

    /* renamed from: a */
    public TabListModel f30528a;
    @NotNull

    /* renamed from: b */
    private CountDownTimer f30529b = new CountDownTimer();
    @NotNull

    /* renamed from: c */
    private Context f30530c;
    @NotNull

    /* renamed from: d */
    private View f30531d;

    /* compiled from: VipTypeUserInfoView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.s$1 */
    /* loaded from: classes2.dex */
    static final class C57721 extends Lambda implements Function1<TextView, Unit> {
        C57721() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9301a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9301a(TextView textView) {
            if (VipTypeUserInfoView2.this.m9306b().getId() == 1) {
                VipDetailActivity4.f32256b.m6939a(VipTypeUserInfoView2.this.m9305c());
            } else if (VipTypeUserInfoView2.this.m9306b().getId() == 2) {
                DiamondDetailActivity.f32216b.m7016a(VipTypeUserInfoView2.this.m9305c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VipTypeUserInfoView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.s$b */
    /* loaded from: classes2.dex */
    public static final class C5774b extends Lambda implements Function1<TextView, Unit> {
        C5774b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9300a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9300a(TextView textView) {
            Context c = VipTypeUserInfoView2.this.m9305c();
            if (c != null) {
                String countdown_link = CommonExt.m6550a().getCountdown_link();
                Intrinsics.checkExpressionValueIsNotNull(countdown_link, "getUserInfo2().countdown_link");
                ActivityJumpUtil.m6610a((Activity) c, countdown_link, false, false, 12, null);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipTypeUserInfoView2(@NotNull Context context, @NotNull View view) {
        super(view);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f30530c = context;
        this.f30531d = view;
        View itemView = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
        C6545i.m6557a((TextView) itemView.findViewById(C5205R.C5207id.tvCharge), 0L, new C57721(), 1, null);
    }

    /* renamed from: a */
    public final void m9311a(@NotNull Context context) {
        Intrinsics.checkParameterIsNotNull(context, "<set-?>");
        this.f30530c = context;
    }

    /* renamed from: a */
    public final void m9310a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "<set-?>");
        this.f30531d = view;
    }

    @NotNull
    /* renamed from: c */
    public final Context m9305c() {
        return this.f30530c;
    }

    @NotNull
    /* renamed from: d */
    public final View m9304d() {
        return this.f30531d;
    }

    @NotNull
    /* renamed from: a */
    public final CountDownTimer m9312a() {
        return this.f30529b;
    }

    /* renamed from: a */
    public final void m9307a(@NotNull CountDownTimer aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f30529b = aVar;
    }

    /* renamed from: a */
    public final void m9308a(@NotNull TabListModel tabListModel) {
        Intrinsics.checkParameterIsNotNull(tabListModel, "<set-?>");
        this.f30528a = tabListModel;
    }

    @NotNull
    /* renamed from: b */
    public final TabListModel m9306b() {
        TabListModel tabListModel = this.f30528a;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        return tabListModel;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo7858a(@NotNull RecommendBinderModel t) {
        Intrinsics.checkParameterIsNotNull(t, "t");
        RecommendModel recommendModel = t.getRecommendModel();
        Intrinsics.checkExpressionValueIsNotNull(recommendModel, "t.recommendModel");
        TabListModel tabListModel = recommendModel.getTabListModel();
        Intrinsics.checkExpressionValueIsNotNull(tabListModel, "t.recommendModel.tabListModel");
        this.f30528a = tabListModel;
        m9303e();
        m9302f();
    }

    /* renamed from: e */
    private final void m9303e() {
        TabListModel tabListModel = this.f30528a;
        if (tabListModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (tabListModel.getId() == 1) {
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            TextView textView = (TextView) itemView.findViewById(C5205R.C5207id.tvDiamondLift);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvDiamondLift");
            textView.setVisibility(4);
            View itemView2 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
            ImageView imageView = (ImageView) itemView2.findViewById(C5205R.C5207id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(imageView, "itemView.ivAvatar");
            imageView.setVisibility(0);
            View itemView3 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
            TextView textView2 = (TextView) itemView3.findViewById(C5205R.C5207id.tvNickname);
            Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tvNickname");
            textView2.setVisibility(0);
            View itemView4 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
            TextView textView3 = (TextView) itemView4.findViewById(C5205R.C5207id.tvVipInfo);
            Intrinsics.checkExpressionValueIsNotNull(textView3, "itemView.tvVipInfo");
            textView3.setVisibility(0);
            Context context = this.f30530c;
            String avatar = CommonExt.m6550a().getAvatar();
            View itemView5 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView5, "itemView");
            ImageLoaderUtils.m11498f(context, avatar, (ImageView) itemView5.findViewById(C5205R.C5207id.ivAvatar));
            View itemView6 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView6, "itemView");
            TextView textView4 = (TextView) itemView6.findViewById(C5205R.C5207id.tvNickname);
            Intrinsics.checkExpressionValueIsNotNull(textView4, "itemView.tvNickname");
            textView4.setText(CommonExt.m6550a().getNick());
            String vip_expired = CommonExt.m6550a().getVip_expired();
            Intrinsics.checkExpressionValueIsNotNull(vip_expired, "getUserInfo2().vip_expired");
            String str = (String) StringsKt.split$default((CharSequence) vip_expired, new String[]{" "}, false, 0, 6, (Object) null).get(0);
            View itemView7 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView7, "itemView");
            TextView textView5 = (TextView) itemView7.findViewById(C5205R.C5207id.tvVipInfo);
            Intrinsics.checkExpressionValueIsNotNull(textView5, "itemView.tvVipInfo");
            textView5.setText(CommonExt.m6550a().getVip_text() + ' ' + CommonExt.m6550a().getVip_expired_text());
            View itemView8 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView8, "itemView");
            TextView textView6 = (TextView) itemView8.findViewById(C5205R.C5207id.tvCharge);
            Intrinsics.checkExpressionValueIsNotNull(textView6, "itemView.tvCharge");
            textView6.setText("VIP升级");
            return;
        }
        TabListModel tabListModel2 = this.f30528a;
        if (tabListModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
        }
        if (tabListModel2.getId() == 2) {
            View itemView9 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView9, "itemView");
            TextView textView7 = (TextView) itemView9.findViewById(C5205R.C5207id.tvDiamondLift);
            Intrinsics.checkExpressionValueIsNotNull(textView7, "itemView.tvDiamondLift");
            textView7.setVisibility(0);
            View itemView10 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView10, "itemView");
            ImageView imageView2 = (ImageView) itemView10.findViewById(C5205R.C5207id.ivAvatar);
            Intrinsics.checkExpressionValueIsNotNull(imageView2, "itemView.ivAvatar");
            imageView2.setVisibility(4);
            View itemView11 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView11, "itemView");
            TextView textView8 = (TextView) itemView11.findViewById(C5205R.C5207id.tvNickname);
            Intrinsics.checkExpressionValueIsNotNull(textView8, "itemView.tvNickname");
            textView8.setVisibility(4);
            View itemView12 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView12, "itemView");
            TextView textView9 = (TextView) itemView12.findViewById(C5205R.C5207id.tvVipInfo);
            Intrinsics.checkExpressionValueIsNotNull(textView9, "itemView.tvVipInfo");
            textView9.setVisibility(4);
            View itemView13 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView13, "itemView");
            TextView textView10 = (TextView) itemView13.findViewById(C5205R.C5207id.tvDiamondLift);
            Intrinsics.checkExpressionValueIsNotNull(textView10, "itemView.tvDiamondLift");
            textView10.setText("钻石余额：" + CommonExt.m6550a().getCoins() + (char) 20010);
            View itemView14 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView14, "itemView");
            TextView textView11 = (TextView) itemView14.findViewById(C5205R.C5207id.tvCharge);
            Intrinsics.checkExpressionValueIsNotNull(textView11, "itemView.tvCharge");
            textView11.setText("充值");
        }
    }

    /* renamed from: f */
    private final void m9302f() {
        UserInfo2 a = CommonExt.m6550a();
        if (a.getCountdown_time() > 0) {
            View itemView = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            TextView textView = (TextView) itemView.findViewById(C5205R.C5207id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvTimeDown");
            textView.setVisibility(0);
            if (a.getCountdown_display() == 1) {
                this.f30529b.m6656a(a.getCountdown_time() * 1000);
                this.f30529b.m6651b(1000L);
                this.f30529b.m6653a(new C5773a(a));
                this.f30529b.m6657a();
            } else {
                String countdown_intro = a.getCountdown_intro();
                View itemView2 = this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
                TextView textView2 = (TextView) itemView2.findViewById(C5205R.C5207id.tvTimeDown);
                Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tvTimeDown");
                textView2.setText(countdown_intro);
            }
            View itemView3 = this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
            C6545i.m6557a((TextView) itemView3.findViewById(C5205R.C5207id.tvTimeDown), 0L, new C5774b(), 1, null);
            return;
        }
        View itemView4 = this.itemView;
        Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
        TextView textView3 = (TextView) itemView4.findViewById(C5205R.C5207id.tvTimeDown);
        Intrinsics.checkExpressionValueIsNotNull(textView3, "itemView.tvTimeDown");
        textView3.setVisibility(8);
    }

    /* compiled from: VipTypeUserInfoView2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/VipTypeUserInfoView2$initTimeDown$1", "Lcom/niming/weipa/utils/downtime/TimerListener;", "onFinish", "", "onStart", "onTick", "millisUntilFinished", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.s$a */
    /* loaded from: classes2.dex */
    public static final class C5773a implements TimerListener {

        /* renamed from: b */
        final /* synthetic */ UserInfo2 f30533b;

        @Override // com.niming.weipa.utils.p315a.TimerListener
        /* renamed from: a */
        public void mo6639a() {
        }

        C5773a(UserInfo2 userInfo2) {
            this.f30533b = userInfo2;
        }

        @Override // com.niming.weipa.utils.p315a.TimerListener
        /* renamed from: b */
        public void mo6637b() {
            View itemView = VipTypeUserInfoView2.this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            TextView textView = (TextView) itemView.findViewById(C5205R.C5207id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvTimeDown");
            textView.setVisibility(8);
        }

        @Override // com.niming.weipa.utils.p315a.TimerListener
        /* renamed from: a */
        public void mo6638a(long j) {
            View itemView = VipTypeUserInfoView2.this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
            TextView textView = (TextView) itemView.findViewById(C5205R.C5207id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(textView, "itemView.tvTimeDown");
            textView.setText(this.f30533b.getCountdown_intro() + " " + TimeUtil.m6625a(j / 1000));
            View itemView2 = VipTypeUserInfoView2.this.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
            TextView textView2 = (TextView) itemView2.findViewById(C5205R.C5207id.tvTimeDown);
            Intrinsics.checkExpressionValueIsNotNull(textView2, "itemView.tvTimeDown");
            if (textView2.getVisibility() == 8) {
                View itemView3 = VipTypeUserInfoView2.this.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
                TextView textView3 = (TextView) itemView3.findViewById(C5205R.C5207id.tvTimeDown);
                Intrinsics.checkExpressionValueIsNotNull(textView3, "itemView.tvTimeDown");
                textView3.setVisibility(0);
            }
        }
    }
}
