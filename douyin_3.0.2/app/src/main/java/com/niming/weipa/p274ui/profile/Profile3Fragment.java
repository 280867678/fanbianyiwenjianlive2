package com.niming.weipa.p274ui.profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.LogUtils;
import com.lili.dwalulu.R;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.edit_info.EditPersonalActivity;
import com.niming.weipa.p274ui.exchange.ExchangeCentreActivity;
import com.niming.weipa.p274ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.p274ui.login.LoginActivity;
import com.niming.weipa.p274ui.profile.adapter.CommonViewPagerAdapter;
import com.niming.weipa.p274ui.profile.widget.InviteLinkDialogFragment;
import com.niming.weipa.p274ui.promote.InviteRecordActivity;
import com.niming.weipa.p274ui.setting.SettingActivity;
import com.niming.weipa.p274ui.vip.DiamondDetailActivity;
import com.niming.weipa.p274ui.vip.VipDetailActivity3;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.OnLazyClickListener;
import com.niming.weipa.widget.CircleImageView;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: Profile3Fragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0085\u00012\u00020\u00012\u00020\u0002:\u0002\u0085\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010l\u001a\u00020mJ\b\u0010n\u001a\u00020oH\u0016J\u000e\u0010p\u001a\u00020m2\u0006\u0010q\u001a\u00020oJ\b\u0010r\u001a\u00020mH\u0002J\u0010\u0010s\u001a\u00020m2\u0006\u0010t\u001a\u00020uH\u0016J\b\u0010v\u001a\u00020mH\u0002J\u0010\u0010w\u001a\u00020m2\u0006\u0010x\u001a\u00020yH\u0016J\u0010\u0010z\u001a\u00020m2\u0006\u0010{\u001a\u00020uH\u0016J\u0010\u0010|\u001a\u00020m2\u0006\u0010}\u001a\u00020~H\u0007J\b\u0010\u007f\u001a\u00020mH\u0016J\u0013\u0010\u0080\u0001\u001a\u00020m2\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0002J\u0007\u0010\u0083\u0001\u001a\u00020mJ\u0011\u0010\u0084\u0001\u001a\u00020m2\u0006\u0010{\u001a\u00020uH\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u000bj\b\u0012\u0004\u0012\u00020\u0001`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001a\u0010&\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\u001a\u0010)\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R\u001a\u0010,\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u001a\u0010/\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010 \"\u0004\b1\u0010\"R\u001a\u00102\u001a\u000203X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u00108\u001a\u0012\u0012\u0004\u0012\u0002090\u000bj\b\u0012\u0004\u0012\u000209`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u000e\"\u0004\b;\u0010\u0010R\u001a\u0010<\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010B\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR\u001a\u0010E\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010?\"\u0004\bG\u0010AR\u001a\u0010H\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010?\"\u0004\bJ\u0010AR\u001a\u0010K\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010?\"\u0004\bM\u0010AR\u001a\u0010N\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010?\"\u0004\bP\u0010AR\u001a\u0010Q\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010?\"\u0004\bS\u0010AR\u001a\u0010T\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010?\"\u0004\bV\u0010AR\u001a\u0010W\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010?\"\u0004\bY\u0010AR\u001a\u0010Z\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010?\"\u0004\b\\\u0010AR\u001a\u0010]\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010?\"\u0004\b_\u0010AR\u001a\u0010`\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010?\"\u0004\bb\u0010AR\u001a\u0010c\u001a\u00020=X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010?\"\u0004\be\u0010AR\u001a\u0010f\u001a\u00020gX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k¨\u0006\u0086\u0001"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/Profile3Fragment;", "Lcom/niming/weipa/base/BaseFragment;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "clGetMoneyContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClGetMoneyContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "setClGetMoneyContainer", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "fragmentList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getFragmentList", "()Ljava/util/ArrayList;", "setFragmentList", "(Ljava/util/ArrayList;)V", "ivSetting", "Landroid/widget/ImageView;", "getIvSetting", "()Landroid/widget/ImageView;", "setIvSetting", "(Landroid/widget/ImageView;)V", "iv_user_avatar", "Lcom/niming/weipa/widget/CircleImageView;", "getIv_user_avatar", "()Lcom/niming/weipa/widget/CircleImageView;", "setIv_user_avatar", "(Lcom/niming/weipa/widget/CircleImageView;)V", "llDuiHuanZhongXin", "Landroid/widget/LinearLayout;", "getLlDuiHuanZhongXin", "()Landroid/widget/LinearLayout;", "setLlDuiHuanZhongXin", "(Landroid/widget/LinearLayout;)V", "llInvite", "getLlInvite", "setLlInvite", "llJiaoLiuZhongXin", "getLlJiaoLiuZhongXin", "setLlJiaoLiuZhongXin", "llKeFuZhongXIn", "getLlKeFuZhongXIn", "setLlKeFuZhongXIn", "llVipCenter", "getLlVipCenter", "setLlVipCenter", "llYingYongZhongXing", "getLlYingYongZhongXing", "setLlYingYongZhongXing", "personalHomePageTab", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getPersonalHomePageTab", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setPersonalHomePageTab", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "titles", "", "getTitles", "setTitles", "tvCurrentDiamondNum", "Landroid/widget/TextView;", "getTvCurrentDiamondNum", "()Landroid/widget/TextView;", "setTvCurrentDiamondNum", "(Landroid/widget/TextView;)V", "tvEarnScore", "getTvEarnScore", "setTvEarnScore", "tvFansNum", "getTvFansNum", "setTvFansNum", "tvFenShi", "getTvFenShi", "setTvFenShi", "tvFlowNum", "getTvFlowNum", "setTvFlowNum", "tvGuanZhu", "getTvGuanZhu", "setTvGuanZhu", "tvInvite", "getTvInvite", "setTvInvite", "tvInviteNum", "getTvInviteNum", "setTvInviteNum", "tvProfileLogin", "getTvProfileLogin", "setTvProfileLogin", "tvTuiGuanScore", "getTvTuiGuanScore", "setTvTuiGuanScore", "tvVIPOpen", "getTvVIPOpen", "setTvVIPOpen", "tvVIPTip", "getTvVIPTip", "setTvVIPTip", "tv_user_title", "getTv_user_title", "setTv_user_title", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "getMyUserInfo", "", "getViewRes", "", "handleTab", "position", "initTabLayout", "initView", "view", "Landroid/view/View;", "initViewPager", "onHiddenChanged", "hidden", "", "onLazyClick", "v", "onMessageEvent", NotificationCompat.f2834ag, "Lcom/niming/weipa/model/RefreshEvent;", "onResume", "renderUI", FileDownloadBroadcastHandler.f25449b, "Lcom/niming/weipa/model/UserInfo2;", "showUnbinderAlter", "viewListener", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class Profile3Fragment extends AbstractC4808a implements OnLazyClickListener {

    /* renamed from: H */
    public static final C5207a f28206H = new C5207a(null);
    @NotNull

    /* renamed from: A */
    public TextView f28207A;
    @NotNull

    /* renamed from: B */
    public TextView f28208B;
    @NotNull

    /* renamed from: C */
    public LinearLayout f28209C;
    @NotNull

    /* renamed from: D */
    public LinearLayout f28210D;
    @NotNull

    /* renamed from: E */
    public LinearLayout f28211E;
    @NotNull

    /* renamed from: F */
    public LinearLayout f28212F;
    @NotNull

    /* renamed from: G */
    public ConstraintLayout f28213G;
    @NotNull

    /* renamed from: I */
    private ArrayList<String> f28214I = CommonExt.m6454a("喜歡", "解鎖");
    @NotNull

    /* renamed from: J */
    private ArrayList<AbstractC4808a> f28215J = CommonExt.m6454a(ProfileLikeVideoFragment.f28283l.m7355a(), ProfileBuyVideoFragment.f28269l.m7395a());

    /* renamed from: K */
    private HashMap f28216K;
    @NotNull

    /* renamed from: j */
    public ViewPager f28217j;
    @NotNull

    /* renamed from: k */
    public SmartTabLayout f28218k;
    @NotNull

    /* renamed from: l */
    public CircleImageView f28219l;
    @NotNull

    /* renamed from: m */
    public TextView f28220m;
    @NotNull

    /* renamed from: n */
    public TextView f28221n;
    @NotNull

    /* renamed from: o */
    public TextView f28222o;
    @NotNull

    /* renamed from: p */
    public TextView f28223p;
    @NotNull

    /* renamed from: q */
    public TextView f28224q;
    @NotNull

    /* renamed from: r */
    public TextView f28225r;
    @NotNull

    /* renamed from: s */
    public TextView f28226s;
    @NotNull

    /* renamed from: t */
    public TextView f28227t;
    @NotNull

    /* renamed from: u */
    public LinearLayout f28228u;
    @NotNull

    /* renamed from: v */
    public LinearLayout f28229v;
    @NotNull

    /* renamed from: w */
    public ImageView f28230w;
    @NotNull

    /* renamed from: x */
    public TextView f28231x;
    @NotNull

    /* renamed from: y */
    public TextView f28232y;
    @NotNull

    /* renamed from: z */
    public TextView f28233z;

    /* renamed from: U */
    public void m7511U() {
        HashMap hashMap = this.f28216K;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public View m7494b(int i) {
        if (this.f28216K == null) {
            this.f28216K = new HashMap();
        }
        View view = (View) this.f28216K.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28216K.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_profile_3;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7511U();
    }

    @Override // android.view.View.OnClickListener, com.niming.weipa.utils.OnLazyClickListener
    public void onClick(View view) {
        OnLazyClickListener.C5523a.m6366a(this, view);
    }

    /* renamed from: a */
    public final void m7503a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.f28217j = viewPager;
    }

    @NotNull
    /* renamed from: s */
    public final ViewPager m7474s() {
        ViewPager viewPager = this.f28217j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    /* renamed from: a */
    public final void m7496a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.f28218k = smartTabLayout;
    }

    @NotNull
    /* renamed from: t */
    public final SmartTabLayout m7473t() {
        SmartTabLayout smartTabLayout = this.f28218k;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personalHomePageTab");
        }
        return smartTabLayout;
    }

    /* renamed from: a */
    public final void m7497a(@NotNull CircleImageView circleImageView) {
        Intrinsics.checkParameterIsNotNull(circleImageView, "<set-?>");
        this.f28219l = circleImageView;
    }

    @NotNull
    /* renamed from: u */
    public final CircleImageView m7472u() {
        CircleImageView circleImageView = this.f28219l;
        if (circleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_user_avatar");
        }
        return circleImageView;
    }

    /* renamed from: a */
    public final void m7505a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28220m = textView;
    }

    @NotNull
    /* renamed from: v */
    public final TextView m7471v() {
        TextView textView = this.f28220m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_user_title");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m7491b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28221n = textView;
    }

    @NotNull
    /* renamed from: w */
    public final TextView m7470w() {
        TextView textView = this.f28221n;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProfileLogin");
        }
        return textView;
    }

    /* renamed from: c */
    public final void m7488c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28222o = textView;
    }

    @NotNull
    /* renamed from: x */
    public final TextView m7469x() {
        TextView textView = this.f28222o;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFlowNum");
        }
        return textView;
    }

    /* renamed from: d */
    public final void m7486d(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28223p = textView;
    }

    @NotNull
    /* renamed from: y */
    public final TextView m7468y() {
        TextView textView = this.f28223p;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFansNum");
        }
        return textView;
    }

    /* renamed from: e */
    public final void m7484e(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28224q = textView;
    }

    @NotNull
    /* renamed from: z */
    public final TextView m7467z() {
        TextView textView = this.f28224q;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvInviteNum");
        }
        return textView;
    }

    @NotNull
    /* renamed from: A */
    public final TextView m7531A() {
        TextView textView = this.f28225r;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGuanZhu");
        }
        return textView;
    }

    /* renamed from: f */
    public final void m7482f(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28225r = textView;
    }

    @NotNull
    /* renamed from: B */
    public final TextView m7530B() {
        TextView textView = this.f28226s;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFenShi");
        }
        return textView;
    }

    /* renamed from: g */
    public final void m7481g(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28226s = textView;
    }

    @NotNull
    /* renamed from: C */
    public final TextView m7529C() {
        TextView textView = this.f28227t;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvInvite");
        }
        return textView;
    }

    /* renamed from: h */
    public final void m7480h(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28227t = textView;
    }

    @NotNull
    /* renamed from: D */
    public final LinearLayout m7528D() {
        LinearLayout linearLayout = this.f28228u;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVipCenter");
        }
        return linearLayout;
    }

    /* renamed from: a */
    public final void m7506a(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f28228u = linearLayout;
    }

    @NotNull
    /* renamed from: E */
    public final LinearLayout m7527E() {
        LinearLayout linearLayout = this.f28229v;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llInvite");
        }
        return linearLayout;
    }

    /* renamed from: b */
    public final void m7492b(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f28229v = linearLayout;
    }

    @NotNull
    /* renamed from: F */
    public final ImageView m7526F() {
        ImageView imageView = this.f28230w;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSetting");
        }
        return imageView;
    }

    /* renamed from: a */
    public final void m7507a(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28230w = imageView;
    }

    @NotNull
    /* renamed from: G */
    public final TextView m7525G() {
        TextView textView = this.f28231x;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVIPTip");
        }
        return textView;
    }

    /* renamed from: i */
    public final void m7479i(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28231x = textView;
    }

    @NotNull
    /* renamed from: H */
    public final TextView m7524H() {
        TextView textView = this.f28232y;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVIPOpen");
        }
        return textView;
    }

    /* renamed from: j */
    public final void m7478j(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28232y = textView;
    }

    @NotNull
    /* renamed from: I */
    public final TextView m7523I() {
        TextView textView = this.f28233z;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCurrentDiamondNum");
        }
        return textView;
    }

    /* renamed from: k */
    public final void m7477k(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28233z = textView;
    }

    @NotNull
    /* renamed from: J */
    public final TextView m7522J() {
        TextView textView = this.f28207A;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTuiGuanScore");
        }
        return textView;
    }

    /* renamed from: l */
    public final void m7476l(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28207A = textView;
    }

    @NotNull
    /* renamed from: K */
    public final TextView m7521K() {
        TextView textView = this.f28208B;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvEarnScore");
        }
        return textView;
    }

    /* renamed from: m */
    public final void m7475m(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28208B = textView;
    }

    @NotNull
    /* renamed from: L */
    public final LinearLayout m7520L() {
        LinearLayout linearLayout = this.f28209C;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDuiHuanZhongXin");
        }
        return linearLayout;
    }

    /* renamed from: c */
    public final void m7489c(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f28209C = linearLayout;
    }

    @NotNull
    /* renamed from: M */
    public final LinearLayout m7519M() {
        LinearLayout linearLayout = this.f28210D;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llKeFuZhongXIn");
        }
        return linearLayout;
    }

    /* renamed from: d */
    public final void m7487d(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f28210D = linearLayout;
    }

    @NotNull
    /* renamed from: N */
    public final LinearLayout m7518N() {
        LinearLayout linearLayout = this.f28211E;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llJiaoLiuZhongXin");
        }
        return linearLayout;
    }

    /* renamed from: e */
    public final void m7485e(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f28211E = linearLayout;
    }

    @NotNull
    /* renamed from: O */
    public final LinearLayout m7517O() {
        LinearLayout linearLayout = this.f28212F;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llYingYongZhongXing");
        }
        return linearLayout;
    }

    /* renamed from: f */
    public final void m7483f(@NotNull LinearLayout linearLayout) {
        Intrinsics.checkParameterIsNotNull(linearLayout, "<set-?>");
        this.f28212F = linearLayout;
    }

    @NotNull
    /* renamed from: P */
    public final ConstraintLayout m7516P() {
        ConstraintLayout constraintLayout = this.f28213G;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clGetMoneyContainer");
        }
        return constraintLayout;
    }

    /* renamed from: a */
    public final void m7504a(@NotNull ConstraintLayout constraintLayout) {
        Intrinsics.checkParameterIsNotNull(constraintLayout, "<set-?>");
        this.f28213G = constraintLayout;
    }

    @NotNull
    /* renamed from: Q */
    public final ArrayList<String> m7515Q() {
        return this.f28214I;
    }

    /* renamed from: a */
    public final void m7495a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f28214I = arrayList;
    }

    @NotNull
    /* renamed from: R */
    public final ArrayList<AbstractC4808a> m7514R() {
        return this.f28215J;
    }

    /* renamed from: b */
    public final void m7490b(@NotNull ArrayList<AbstractC4808a> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f28215J = arrayList;
    }

    /* compiled from: Profile3Fragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/Profile3Fragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/Profile3Fragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$a */
    /* loaded from: classes2.dex */
    public static final class C5207a {
        private C5207a() {
        }

        public /* synthetic */ C5207a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Profile3Fragment m7466a() {
            Bundle bundle = new Bundle();
            Profile3Fragment aVar = new Profile3Fragment();
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        View findViewById = view.findViewById(R.id.personalHomePageTab);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.personalHomePageTab)");
        this.f28218k = (SmartTabLayout) findViewById;
        View findViewById2 = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.viewpager)");
        this.f28217j = (ViewPager) findViewById2;
        View findViewById3 = view.findViewById(R.id.iv_user_avatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "view.findViewById(R.id.iv_user_avatar)");
        this.f28219l = (CircleImageView) findViewById3;
        View findViewById4 = view.findViewById(R.id.tv_user_title);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "view.findViewById(R.id.tv_user_title)");
        this.f28220m = (TextView) findViewById4;
        View findViewById5 = view.findViewById(R.id.tvProfileLogin);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "view.findViewById(R.id.tvProfileLogin)");
        this.f28221n = (TextView) findViewById5;
        View findViewById6 = view.findViewById(R.id.tvFlowNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "view.findViewById(R.id.tvFlowNum)");
        this.f28222o = (TextView) findViewById6;
        View findViewById7 = view.findViewById(R.id.tvFansNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "view.findViewById(R.id.tvFansNum)");
        this.f28223p = (TextView) findViewById7;
        View findViewById8 = view.findViewById(R.id.tvInviteNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById8, "view.findViewById(R.id.tvInviteNum)");
        this.f28224q = (TextView) findViewById8;
        View findViewById9 = view.findViewById(R.id.tvGuanZhu);
        Intrinsics.checkExpressionValueIsNotNull(findViewById9, "view.findViewById(R.id.tvGuanZhu)");
        this.f28225r = (TextView) findViewById9;
        View findViewById10 = view.findViewById(R.id.tvFenShi);
        Intrinsics.checkExpressionValueIsNotNull(findViewById10, "view.findViewById(R.id.tvFenShi)");
        this.f28226s = (TextView) findViewById10;
        View findViewById11 = view.findViewById(R.id.tvInvite);
        Intrinsics.checkExpressionValueIsNotNull(findViewById11, "view.findViewById(R.id.tvInvite)");
        this.f28227t = (TextView) findViewById11;
        View findViewById12 = view.findViewById(R.id.llDiamondCenter);
        Intrinsics.checkExpressionValueIsNotNull(findViewById12, "view.findViewById(R.id.llDiamondCenter)");
        this.f28228u = (LinearLayout) findViewById12;
        View findViewById13 = view.findViewById(R.id.llOpenVIP);
        Intrinsics.checkExpressionValueIsNotNull(findViewById13, "view.findViewById(R.id.llOpenVIP)");
        this.f28229v = (LinearLayout) findViewById13;
        View findViewById14 = view.findViewById(R.id.ivSetting);
        Intrinsics.checkExpressionValueIsNotNull(findViewById14, "view.findViewById(R.id.ivSetting)");
        this.f28230w = (ImageView) findViewById14;
        View findViewById15 = view.findViewById(R.id.tvVIPTip);
        Intrinsics.checkExpressionValueIsNotNull(findViewById15, "view.findViewById(R.id.tvVIPTip)");
        this.f28231x = (TextView) findViewById15;
        View findViewById16 = view.findViewById(R.id.tvVIPOpen);
        Intrinsics.checkExpressionValueIsNotNull(findViewById16, "view.findViewById(R.id.tvVIPOpen)");
        this.f28232y = (TextView) findViewById16;
        View findViewById17 = view.findViewById(R.id.tvCurrentDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById17, "view.findViewById(R.id.tvCurrentDiamondNum)");
        this.f28233z = (TextView) findViewById17;
        View findViewById18 = view.findViewById(R.id.llDuiHuanZhongXin);
        Intrinsics.checkExpressionValueIsNotNull(findViewById18, "view.findViewById(R.id.llDuiHuanZhongXin)");
        this.f28209C = (LinearLayout) findViewById18;
        View findViewById19 = view.findViewById(R.id.llKeFuZhongXIn);
        Intrinsics.checkExpressionValueIsNotNull(findViewById19, "view.findViewById(R.id.llKeFuZhongXIn)");
        this.f28210D = (LinearLayout) findViewById19;
        View findViewById20 = view.findViewById(R.id.llJiaoLiuZhongXin);
        Intrinsics.checkExpressionValueIsNotNull(findViewById20, "view.findViewById(R.id.llJiaoLiuZhongXin)");
        this.f28211E = (LinearLayout) findViewById20;
        View findViewById21 = view.findViewById(R.id.llYingYongZhongXing);
        Intrinsics.checkExpressionValueIsNotNull(findViewById21, "view.findViewById(R.id.llYingYongZhongXing)");
        this.f28212F = (LinearLayout) findViewById21;
        View findViewById22 = view.findViewById(R.id.tvTuiGuanScore);
        Intrinsics.checkExpressionValueIsNotNull(findViewById22, "view.findViewById(R.id.tvTuiGuanScore)");
        this.f28207A = (TextView) findViewById22;
        View findViewById23 = view.findViewById(R.id.tvEarnScore);
        Intrinsics.checkExpressionValueIsNotNull(findViewById23, "view.findViewById(R.id.tvEarnScore)");
        this.f28208B = (TextView) findViewById23;
        View findViewById24 = view.findViewById(R.id.clGetMoneyContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById24, "view.findViewById(R.id.clGetMoneyContainer)");
        this.f28213G = (ConstraintLayout) findViewById24;
        TextView textView = this.f28222o;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFlowNum");
        }
        Profile3Fragment aVar = this;
        textView.setOnClickListener(aVar);
        TextView textView2 = this.f28223p;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFansNum");
        }
        textView2.setOnClickListener(aVar);
        TextView textView3 = this.f28224q;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvInviteNum");
        }
        textView3.setOnClickListener(aVar);
        TextView textView4 = this.f28225r;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvGuanZhu");
        }
        textView4.setOnClickListener(aVar);
        TextView textView5 = this.f28226s;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFenShi");
        }
        textView5.setOnClickListener(aVar);
        TextView textView6 = this.f28227t;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvInvite");
        }
        textView6.setOnClickListener(aVar);
        LinearLayout linearLayout = this.f28228u;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llVipCenter");
        }
        linearLayout.setOnClickListener(aVar);
        LinearLayout linearLayout2 = this.f28229v;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llInvite");
        }
        linearLayout2.setOnClickListener(aVar);
        ImageView imageView = this.f28230w;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSetting");
        }
        imageView.setOnClickListener(aVar);
        CircleImageView circleImageView = this.f28219l;
        if (circleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_user_avatar");
        }
        circleImageView.setOnClickListener(aVar);
        TextView textView7 = this.f28220m;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_user_title");
        }
        textView7.setOnClickListener(aVar);
        TextView textView8 = this.f28221n;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProfileLogin");
        }
        textView8.setOnClickListener(aVar);
        TextView textView9 = this.f28232y;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVIPOpen");
        }
        textView9.setOnClickListener(aVar);
        TextView textView10 = this.f28233z;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCurrentDiamondNum");
        }
        textView10.setOnClickListener(aVar);
        LinearLayout linearLayout3 = this.f28209C;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llDuiHuanZhongXin");
        }
        linearLayout3.setOnClickListener(aVar);
        LinearLayout linearLayout4 = this.f28210D;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llKeFuZhongXIn");
        }
        linearLayout4.setOnClickListener(aVar);
        LinearLayout linearLayout5 = this.f28211E;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llJiaoLiuZhongXin");
        }
        linearLayout5.setOnClickListener(aVar);
        LinearLayout linearLayout6 = this.f28212F;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llYingYongZhongXing");
        }
        linearLayout6.setOnClickListener(aVar);
        ConstraintLayout constraintLayout = this.f28213G;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clGetMoneyContainer");
        }
        constraintLayout.setOnClickListener(aVar);
        m7510V();
        m7509W();
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m7513S();
    }

    /* compiled from: Profile3Fragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3936d2 = {"com/niming/weipa/ui/profile/Profile3Fragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$c */
    /* loaded from: classes2.dex */
    public static final class C5209c implements ViewPager.AbstractC1085d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
        }

        C5209c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            Profile3Fragment.this.m7508a(i);
        }
    }

    /* renamed from: V */
    private final void m7510V() {
        ViewPager viewPager = this.f28217j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
        viewPager.setAdapter(new CommonViewPagerAdapter(childFragmentManager, this.f28215J, this.f28214I));
        ViewPager viewPager2 = this.f28217j;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager2.m31144a(new C5209c());
        SmartTabLayout smartTabLayout = this.f28218k;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personalHomePageTab");
        }
        m7493b(smartTabLayout);
    }

    /* compiled from: Profile3Fragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3936d2 = {"com/niming/weipa/ui/profile/Profile3Fragment$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$e */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5211e implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f28238b;

        ViewTreeObserver$OnGlobalLayoutListenerC5211e(View view) {
            this.f28238b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f28238b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f28238b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            Profile3Fragment.this.m7508a(0);
        }
    }

    /* renamed from: b */
    private final void m7493b(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5211e(view));
    }

    /* renamed from: W */
    private final void m7509W() {
        SmartTabLayout smartTabLayout = this.f28218k;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("personalHomePageTab");
        }
        ViewPager viewPager = this.f28217j;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(viewPager);
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case R.id.clGetMoneyContainer /* 2131296412 */:
                ActivityJumpUtil.m6490a(this.f26512c);
                return;
            case R.id.ivSetting /* 2131296646 */:
                FireBaseUtil.m6407a().m6404a("我的-点击打开设置界面");
                SettingActivity.m6832a(this.f26512c);
                return;
            case R.id.iv_user_avatar /* 2131296688 */:
            case R.id.tv_user_title /* 2131297224 */:
                FireBaseUtil.m6407a().m6404a("我的-点击头像");
                EditPersonalActivity.C4914a aVar = EditPersonalActivity.f27258a;
                Activity activity = this.f26512c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                UserInfo2 userInfo2 = m9134n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                aVar.m8596a(activity, userInfo2);
                return;
            case R.id.llDiamondCenter /* 2131296713 */:
            case R.id.tvCurrentDiamondNum /* 2131297044 */:
                FireBaseUtil.m6407a().m6404a("我的-点击充值钻石");
                DiamondDetailActivity.C5405a aVar2 = DiamondDetailActivity.f28780b;
                Activity activity2 = this.f26512c;
                Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                aVar2.m6755a(activity2);
                return;
            case R.id.llDuiHuanZhongXin /* 2131296714 */:
                FireBaseUtil.m6407a().m6404a("我的-点击兑换中心");
                ExchangeCentreActivity.m8593a(this.f26512c);
                return;
            case R.id.llJiaoLiuZhongXin /* 2131296724 */:
                FireBaseUtil.m6407a().m6404a("我的-点击交流中心");
                InviteLinkDialogFragment.m7168i().m7169c(this.f26512c);
                return;
            case R.id.llKeFuZhongXIn /* 2131296725 */:
                FireBaseUtil.m6407a().m6404a("我的-点击客服中心");
                FeedbackReplyActivity.m8585a(this.f26512c);
                return;
            case R.id.llOpenVIP /* 2131296727 */:
            case R.id.tvVIPOpen /* 2131297131 */:
                FireBaseUtil.m6407a().m6404a("我的-开通VIP");
                VipDetailActivity3.C5418a aVar3 = VipDetailActivity3.f28800b;
                Activity activity3 = this.f26512c;
                Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                aVar3.m6720a(activity3);
                return;
            case R.id.llYingYongZhongXing /* 2131296747 */:
                FireBaseUtil.m6407a().m6404a("我的-点击应用中心");
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.jsg.gg/")));
                return;
            case R.id.tvFansNum /* 2131297054 */:
            case R.id.tvFenShi /* 2131297055 */:
                FireBaseUtil.m6407a().m6404a("我的-点击粉丝");
                UserInfo2 userInfo22 = m9134n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                FocusOnActivity.m7557a(this.f26512c, userInfo22.getCode(), FocusOnActivity.f28183c, true, FocusOnActivity.f28187g);
                return;
            case R.id.tvFlowNum /* 2131297059 */:
            case R.id.tvGuanZhu /* 2131297066 */:
                FireBaseUtil.m6407a().m6404a("我的-点击关注");
                UserInfo2 userInfo23 = m9134n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
                FocusOnActivity.m7557a(this.f26512c, userInfo23.getCode(), FocusOnActivity.f28182b, true, FocusOnActivity.f28187g);
                return;
            case R.id.tvInvite /* 2131297072 */:
            case R.id.tvInviteNum /* 2131297073 */:
                FireBaseUtil.m6407a().m6404a("我的-点击邀请");
                InviteRecordActivity.m7140a(this.f26512c);
                return;
            case R.id.tvProfileLogin /* 2131297098 */:
                FireBaseUtil.m6407a().m6404a("我的-点击登录");
                UserInfo2 userInfo24 = m9134n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo24, "userInfo2");
                if (TextUtils.isEmpty(userInfo24.getBind_mobile())) {
                    LoginActivity.m7672a(this.f26512c, 1);
                    return;
                } else {
                    m7512T();
                    return;
                }
            default:
                return;
        }
    }

    /* renamed from: a */
    public final void m7508a(int i) {
        int size = this.f28214I.size();
        for (int i2 = 0; i2 < size; i2++) {
            SmartTabLayout smartTabLayout = this.f28218k;
            if (smartTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("personalHomePageTab");
            }
            TextView tvTitle = (TextView) smartTabLayout.m6115a(i2).findViewById(R.id.custom_text);
            if (i2 == i) {
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7501a(UserInfo2 userInfo2) {
        Context context = getContext();
        String avatar = userInfo2.getAvatar();
        CircleImageView circleImageView = this.f28219l;
        if (circleImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_user_avatar");
        }
        ImageLoaderUtils.m9144e(context, avatar, circleImageView);
        TextView textView = this.f28220m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_user_title");
        }
        textView.setText(userInfo2.getNick());
        TextView textView2 = this.f28222o;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFlowNum");
        }
        textView2.setText(NumericFormatUtils.m6498a(String.valueOf(userInfo2.getFlow())));
        TextView textView3 = this.f28223p;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvFansNum");
        }
        textView3.setText(NumericFormatUtils.m6498a(String.valueOf(userInfo2.getFans())));
        TextView textView4 = this.f28224q;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvInviteNum");
        }
        textView4.setText(NumericFormatUtils.m6498a(String.valueOf(userInfo2.getInvite())));
        TextView textView5 = this.f28233z;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCurrentDiamondNum");
        }
        textView5.setText("當前鑽石餘額:" + NumericFormatUtils.m6498a(String.valueOf(userInfo2.getCoins())));
        if (TextUtils.isEmpty(userInfo2.getBind_mobile())) {
            TextView textView6 = this.f28221n;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProfileLogin");
            }
            textView6.setText("登錄");
        } else {
            TextView textView7 = this.f28221n;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProfileLogin");
            }
            textView7.setText("解綁");
        }
        if (userInfo2.getIs_vip()) {
            TextView textView8 = this.f28231x;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVIPTip");
            }
            textView8.setText(userInfo2.getPlay_num_notice());
            TextView textView9 = this.f28232y;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVIPOpen");
            }
            textView9.setText("VIP");
        } else {
            TextView textView10 = this.f28231x;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVIPTip");
            }
            textView10.setText("妳還沒有開通會員");
            TextView textView11 = this.f28232y;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVIPOpen");
            }
            textView11.setText("開通");
        }
        TextView textView12 = this.f28207A;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTuiGuanScore");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("推廣業績:");
        UserInfo2 userInfo22 = m9134n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        sb.append(userInfo22.getBill());
        textView12.setText(sb.toString());
        TextView textView13 = this.f28208B;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvEarnScore");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("收益餘額:");
        UserInfo2 userInfo23 = m9134n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
        sb2.append(userInfo23.getBalance());
        textView13.setText(sb2.toString());
    }

    /* compiled from: Profile3Fragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/profile/Profile3Fragment$getMyUserInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$b */
    /* loaded from: classes2.dex */
    public static final class C5208b extends AbsHttpCallback {
        C5208b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                UserInfo2 model = (UserInfo2) JSONUtil.m9779a(result.getData(), UserInfo2.class);
                ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, model);
                Profile3Fragment aVar = Profile3Fragment.this;
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                aVar.m7501a(model);
                EventUtils.m9790c(new RefreshEvent(27));
            }
        }
    }

    /* renamed from: S */
    public final void m7513S() {
        HttpHelper2.m8877a().m8857b(new C5208b());
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            LogUtils.m27671b("onHiddenChanged===开始可见 可以播放 isVisible() = " + isVisible());
            return;
        }
        LogUtils.m27671b("onHiddenChanged===暂停播放");
    }

    /* renamed from: T */
    public final void m7512T() {
        AlterDialogFragment.C4848a aVar = AlterDialogFragment.f27073e;
        StringBuilder sb = new StringBuilder();
        sb.append("解除绑定的手机号码？\n ");
        UserInfo2 userInfo2 = m9134n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        sb.append(userInfo2.getBind_mobile());
        AlterDialogFragment b = aVar.m8778a(sb.toString()).m8786b(new C5210d());
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            Intrinsics.throwNpe();
        }
        b.show(fragmentManager, "AlterDialogFragment");
    }

    /* compiled from: Profile3Fragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3936d2 = {"com/niming/weipa/ui/profile/Profile3Fragment$showUnbinderAlter$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$d */
    /* loaded from: classes2.dex */
    public static final class C5210d implements AlterDialogFragment.AbstractC4849b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC4849b
        /* renamed from: b */
        public void mo7454b() {
        }

        C5210d() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC4849b
        /* renamed from: a */
        public void mo7456a() {
            LoginActivity.m7672a(Profile3Fragment.this.f26512c, 3);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7502a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(8) || event.isCode(28) || event.isCode(9)) {
            m7513S();
        } else if (event.isCode(11)) {
            UserInfo2 userInfo2 = m9134n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            m7501a(userInfo2);
        }
    }
}
