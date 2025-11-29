package com.niming.weipa.ui.profile;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.m0;
import com.niming.framework.net.Result;
import com.niming.framework.widget.ItemView;
import com.niming.weipa.App;
import com.niming.weipa.R;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.exchange.ExchangeCentreActivity;
import com.niming.weipa.ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.ui.profile.activity.BusinessChargeActivity;
import com.niming.weipa.ui.profile.activity.CreationCenterActivity;
import com.niming.weipa.ui.profile.activity.DateOrderListActivity;
import com.niming.weipa.ui.profile.activity.FocusOnActivity;
import com.niming.weipa.ui.profile.activity.HistoryActivity;
import com.niming.weipa.ui.profile.activity.LikeAndUnlockActivity;
import com.niming.weipa.ui.profile.activity.MyDateActivity;
import com.niming.weipa.ui.profile.activity.MyMessageActivity2;
import com.niming.weipa.ui.profile.activity.WorkManagerActivity;
import com.niming.weipa.ui.profile.widget.InviteLinkDialogFragment;
import com.niming.weipa.ui.promote.InviteRecordActivity;
import com.niming.weipa.ui.publish.DateCenterActivity;
import com.niming.weipa.ui.scan.ScanQrCodeActivity;
import com.niming.weipa.ui.setting.IDCardDialogFragment;
import com.niming.weipa.ui.setting.SettingActivity2;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.d0;
import com.niming.weipa.utils.r;
import com.niming.weipa.utils.v;
import com.niming.weipa.utils.x;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

/* compiled from: Profile4Fragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0003&'(B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0006\u0010\r\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006)"}, d2 = {"Lcom/niming/weipa/ui/profile/Profile4Fragment;", "Lcom/niming/weipa/base/BaseFragment;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "avatarUrl", "", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "checkUpdate", "", "findAccountByQrCode", "getMyUserInfo", "getViewRes", "", "handlerAppUpdateInfo", "appUpdate", "Lcom/niming/weipa/model/AppUpdate2;", "initListener", "initView", "view", "Landroid/view/View;", "needOpenUpdateDialog", "onHiddenChanged", "hidden", "", "onLazyClick", "v", "onMessageEvent", NotificationCompat.i0, "Lcom/niming/weipa/model/RefreshEvent;", "onNoticeEvent", FeedbackReplyActivity.x0, "Lcom/niming/weipa/model/NoticeEvent;", "renderUI", com.liulishuo.filedownloader.services.f.f7999b, "Lcom/niming/weipa/model/UserInfo2;", "ClearCacheTask", "Companion", "GetCacheSizeTask", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends com.niming.weipa.base.a implements x {
    public static final b D0 = new b(null);
    @NotNull
    private String B0 = "";
    private HashMap C0;

    /* compiled from: Profile4Fragment.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        private b() {
        }

        @NotNull
        public final a a() {
            Bundle bundle = new Bundle();
            a aVar = new a();
            aVar.setArguments(bundle);
            return aVar;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: Profile4Fragment.kt */
    /* loaded from: classes2.dex */
    public final class c extends AsyncTask<Void, Integer, String> {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NotNull
        /* renamed from: a */
        public String doInBackground(@NotNull Void... params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            String d2 = r.d(((com.niming.framework.base.a) a.this).q0);
            Intrinsics.checkExpressionValueIsNotNull(d2, "GlideUtils.getDiskCacheSizeString(activity)");
            return d2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(@NotNull String s) {
            int i;
            List split$default;
            List split$default2;
            Intrinsics.checkParameterIsNotNull(s, "s");
            super.onPostExecute(s);
            try {
                String videoCacheSize = a0.u(d0.b(a.this.getContext()));
                int i2 = 0;
                LogUtils.b("size = " + videoCacheSize);
                if (!TextUtils.isEmpty(videoCacheSize)) {
                    Intrinsics.checkExpressionValueIsNotNull(videoCacheSize, "videoCacheSize");
                    split$default2 = StringsKt__StringsKt.split$default((CharSequence) videoCacheSize, new String[]{"."}, false, 0, 6, (Object) null);
                    i = Integer.parseInt((String) split$default2.get(0));
                } else {
                    i = 0;
                }
                if (!TextUtils.isEmpty(s)) {
                    split$default = StringsKt__StringsKt.split$default((CharSequence) s, new String[]{"."}, false, 0, 6, (Object) null);
                    i2 = Integer.parseInt((String) split$default.get(0));
                }
                ((ItemView) a.this.a(R.id.item_clean_cache)).setRightText((i + i2) + " MB");
            } catch (Exception unused) {
                ((ItemView) a.this.a(R.id.item_clean_cache)).setRightText(String.valueOf(a0.u(d0.b(a.this.getContext()))));
            }
        }
    }

    /* compiled from: Profile4Fragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                AppUpdate2 appUpdate = (AppUpdate2) com.niming.framework.b.g.b(result.getData(), AppUpdate2.class);
                if (k0.c(appUpdate)) {
                    a aVar = a.this;
                    Intrinsics.checkExpressionValueIsNotNull(appUpdate, "appUpdate");
                    aVar.a(appUpdate);
                    return;
                }
                return;
            }
            LogUtils.b("app 信息 未获取到");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Profile4Fragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements m0.d {

        /* renamed from: a  reason: collision with root package name */
        public static final e f8918a = new e();

        e() {
        }

        @Override // com.blankj.utilcode.util.m0.d
        public final void rationale(@NotNull UtilsTransActivity activity, @NotNull m0.d.a shouldRequest) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intrinsics.checkParameterIsNotNull(shouldRequest, "shouldRequest");
            shouldRequest.a(true);
        }
    }

    /* compiled from: Profile4Fragment.kt */
    /* loaded from: classes2.dex */
    public static final class f implements m0.b {
        f() {
        }

        @Override // com.blankj.utilcode.util.m0.b
        public void onDenied(@NotNull List<String> permissionsDeniedForever, @NotNull List<String> permissionsDenied) {
            Intrinsics.checkParameterIsNotNull(permissionsDeniedForever, "permissionsDeniedForever");
            Intrinsics.checkParameterIsNotNull(permissionsDenied, "permissionsDenied");
        }

        @Override // com.blankj.utilcode.util.m0.b
        public void onGranted(@NotNull List<String> permissionsGranted) {
            Intrinsics.checkParameterIsNotNull(permissionsGranted, "permissionsGranted");
            ScanQrCodeActivity.a(((com.niming.framework.base.a) a.this).q0);
        }
    }

    /* compiled from: Profile4Fragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                UserInfo2 model = (UserInfo2) com.niming.framework.b.g.b(result.getData(), UserInfo2.class);
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.e, model);
                a aVar = a.this;
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                aVar.a(model);
                com.niming.framework.b.d.b(new RefreshEvent(27));
            }
        }
    }

    /* compiled from: Profile4Fragment.kt */
    /* loaded from: classes2.dex */
    public static final class h implements AlterDialogFragment.b {
        h() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            ren.yale.android.cachewebviewlib.g.d().b();
            com.shuyu.gsyvideoplayer.f.a.a().a(((com.niming.framework.base.a) a.this).q0, null, null);
            new AsyncTaskC0325a().execute(new Void[0]);
            String b2 = d0.b(a.this.getContext());
            boolean d2 = a0.d(b2);
            LogUtils.b("videoCacheRootPath = " + b2 + " delete = " + d2);
        }
    }

    private final void w() {
        v vVar = v.f9338a;
        Activity activity = this.q0;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        com.niming.weipa.e.c.b().j(vVar.b(activity, "LINK"), new d().setLoadingListener(this, "请求中"));
    }

    private final void x() {
        m0.c(PermissionConstants.f3438b, PermissionConstants.i).a(e.f8918a).a(new f()).a();
    }

    private final void y() {
        ((TextView) a(R.id.tvFlowNum)).setOnClickListener(this);
        ((TextView) a(R.id.tvFansNum)).setOnClickListener(this);
        ((TextView) a(R.id.tvInviteNum)).setOnClickListener(this);
        ((TextView) a(R.id.tvGuanZhu)).setOnClickListener(this);
        ((TextView) a(R.id.tvFenShi)).setOnClickListener(this);
        ((TextView) a(R.id.tvInvite)).setOnClickListener(this);
        ((ImageView) a(R.id.ivShowCard)).setOnClickListener(this);
        ((ImageView) a(R.id.iv_user_avatar)).setOnClickListener(this);
        ((TextView) a(R.id.tv_user_title)).setOnClickListener(this);
        a(R.id.diamond_bg).setOnClickListener(this);
        a(R.id.vip_bg).setOnClickListener(this);
        ((ItemView) a(R.id.item_like_unlock)).setOnClickListener(this);
        ((ItemView) a(R.id.item_work_manager)).setOnClickListener(this);
        ((ItemView) a(R.id.item_invite_money)).setOnClickListener(this);
        ((ItemView) a(R.id.item_account_safe)).setOnClickListener(this);
        ((ItemView) a(R.id.item_exchange_vip)).setOnClickListener(this);
        ((ItemView) a(R.id.item_contact_service)).setOnClickListener(this);
        ((ItemView) a(R.id.item_communication_group)).setOnClickListener(this);
        ((ItemView) a(R.id.item_more_app)).setOnClickListener(this);
        ((ItemView) a(R.id.item_clean_cache)).setOnClickListener(this);
        ((ItemView) a(R.id.item_check_update)).setOnClickListener(this);
        ((ItemView) a(R.id.item_date_order)).setOnClickListener(this);
        ((ItemView) a(R.id.item_my_sex_date)).setOnClickListener(this);
        ((TextView) a(R.id.tvDonYinID)).setOnClickListener(this);
        ((ImageView) a(R.id.ivCopy)).setOnClickListener(this);
        ((TextView) a(R.id.tvDouYinIDFront)).setOnClickListener(this);
        ((ImageView) a(R.id.ivScan)).setOnClickListener(this);
        ((ItemView) a(R.id.item_business_center)).setOnClickListener(this);
        ((ItemView) a(R.id.item_watch_history)).setOnClickListener(this);
        ((ItemView) a(R.id.item_create_center)).setOnClickListener(this);
        ((ItemView) a(R.id.item_date_center)).setOnClickListener(this);
        ((ImageView) a(R.id.ivMessage)).setOnClickListener(this);
    }

    public View a(int i) {
        if (this.C0 == null) {
            this.C0 = new HashMap();
        }
        View view = (View) this.C0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.C0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.B0 = str;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_profile_4;
    }

    @Override // android.view.View.OnClickListener, com.niming.weipa.utils.x
    public void onClick(View view) {
        x.a.a(this, view);
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            LogUtils.b("onHiddenChanged===开始可见 可以播放 isVisible() = " + isVisible());
            return;
        }
        LogUtils.b("onHiddenChanged===暂停播放");
    }

    @Override // com.niming.weipa.utils.x
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case com.wechat.zeroone_twenty_five_0125.R.id.diamond_bg /* 2131296495 */:
                DiamondDetailActivity.a aVar = DiamondDetailActivity.r0;
                Activity activity = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_account_safe /* 2131296663 */:
            default:
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_business_center /* 2131296666 */:
                BusinessChargeActivity.a aVar2 = BusinessChargeActivity.q0;
                Activity activity2 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                aVar2.a(activity2);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_check_update /* 2131296667 */:
                w();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_clean_cache /* 2131296669 */:
                AlterDialogFragment b2 = AlterDialogFragment.z0.a("清除缓存，视频草稿将一并清除", "清除", "取消").b(new h());
                Activity activity3 = this.q0;
                if (activity3 != null) {
                    b2.show(((FragmentActivity) activity3).getSupportFragmentManager(), "AlterDialogFragment");
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            case com.wechat.zeroone_twenty_five_0125.R.id.item_communication_group /* 2131296670 */:
                InviteLinkDialogFragment.q().c(this.q0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_contact_service /* 2131296671 */:
                FeedbackReplyActivity.a(this.q0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_create_center /* 2131296672 */:
                UserInfo2 userInfo2 = n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                if (TextUtils.isEmpty(userInfo2.getUpload_auth())) {
                    com.niming.weipa.utils.b.f9284a.a(this.q0);
                    return;
                }
                CreationCenterActivity.a aVar3 = CreationCenterActivity.t0;
                Activity activity4 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity4, "activity");
                aVar3.a(activity4);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_date_center /* 2131296673 */:
                if (v.f9338a.g()) {
                    DateCenterActivity.a aVar4 = DateCenterActivity.v0;
                    Activity activity5 = this.q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity5, "activity");
                    aVar4.a(activity5);
                    return;
                }
                com.niming.weipa.utils.b.f9284a.b(this.q0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_date_order /* 2131296674 */:
                DateOrderListActivity.a aVar5 = DateOrderListActivity.p0;
                Activity activity6 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity6, "activity");
                aVar5.a(activity6);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_exchange_vip /* 2131296675 */:
                ExchangeCentreActivity.a(this.q0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_invite_money /* 2131296678 */:
                com.niming.weipa.utils.b.e(this.q0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_like_unlock /* 2131296679 */:
                LikeAndUnlockActivity.a aVar6 = LikeAndUnlockActivity.r0;
                Activity activity7 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity7, "activity");
                aVar6.a(activity7);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_more_app /* 2131296681 */:
                com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
                Activity activity8 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity8, "activity");
                bVar.d(activity8);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_my_sex_date /* 2131296682 */:
                MyDateActivity.a aVar7 = MyDateActivity.r0;
                Activity activity9 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity9, "activity");
                aVar7.a(activity9);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_watch_history /* 2131296685 */:
                HistoryActivity.a aVar8 = HistoryActivity.s0;
                Activity activity10 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity10, "activity");
                aVar8.a(activity10);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.item_work_manager /* 2131296686 */:
                WorkManagerActivity.a aVar9 = WorkManagerActivity.t0;
                Activity activity11 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity11, "activity");
                aVar9.a(activity11);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivCopy /* 2131296712 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvDonYinID /* 2131297247 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvDouYinIDFront /* 2131297248 */:
                TextView tvDonYinID = (TextView) a(R.id.tvDonYinID);
                Intrinsics.checkExpressionValueIsNotNull(tvDonYinID, "tvDonYinID");
                String obj = tvDonYinID.getText().toString();
                v vVar = v.f9338a;
                Activity activity12 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity12, "activity");
                vVar.a(activity12, obj);
                ToastUtils.c("已复制", new Object[0]);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivMessage /* 2131296746 */:
                MyMessageActivity2.a aVar10 = MyMessageActivity2.p0;
                Activity activity13 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity13, "activity");
                aVar10.a(activity13);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivScan /* 2131296759 */:
                x();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivShowCard /* 2131296765 */:
                IDCardDialogFragment.p().c(this.q0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.iv_user_avatar /* 2131296807 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tv_user_title /* 2131297518 */:
                SettingActivity2.b bVar2 = SettingActivity2.p0;
                Activity activity14 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity14, "activity");
                bVar2.a(activity14);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.tvFansNum /* 2131297259 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvFenShi /* 2131297260 */:
                Activity activity15 = this.q0;
                UserInfo2 userInfo22 = n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                FocusOnActivity.a(activity15, userInfo22.getCode(), FocusOnActivity.x0, true, FocusOnActivity.B0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.tvFlowNum /* 2131297265 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvGuanZhu /* 2131297271 */:
                Activity activity16 = this.q0;
                UserInfo2 userInfo23 = n();
                Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
                FocusOnActivity.a(activity16, userInfo23.getCode(), FocusOnActivity.w0, true, FocusOnActivity.B0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.tvInvite /* 2131297286 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvInviteNum /* 2131297287 */:
                InviteRecordActivity.a(this.q0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.vip_bg /* 2131297602 */:
                VipDetailActivity4.a aVar11 = VipDetailActivity4.t0;
                Activity activity17 = this.q0;
                Intrinsics.checkExpressionValueIsNotNull(activity17, "activity");
                aVar11.a(activity17);
                return;
        }
    }

    public void t() {
        HashMap hashMap = this.C0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final String u() {
        return this.B0;
    }

    public final void v() {
        com.niming.weipa.e.c.b().h(new g());
    }

    /* compiled from: Profile4Fragment.kt */
    /* renamed from: com.niming.weipa.ui.profile.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class AsyncTaskC0325a extends AsyncTask<Void, Integer, String> {
        public AsyncTaskC0325a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NotNull
        /* renamed from: a */
        public String doInBackground(@NotNull Void... params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            r.a(((com.niming.framework.base.a) a.this).q0);
            String d2 = r.d(((com.niming.framework.base.a) a.this).q0);
            Intrinsics.checkExpressionValueIsNotNull(d2, "GlideUtils.getDiskCacheSizeString(activity)");
            return d2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(@NotNull String s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            super.onPostExecute(s);
            r.b(((com.niming.framework.base.a) a.this).q0);
            ToastUtils.b("清理成功", new Object[0]);
            ((ItemView) a.this.a(R.id.item_clean_cache)).setRightText("0 MB");
        }
    }

    private final void b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a2 = UpdateAppDialogFragment.a(appUpdate2);
        androidx.fragment.app.g fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            Intrinsics.throwNpe();
        }
        a2.show(fragmentManager, a2.getClass().getSimpleName());
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        y();
        new c().execute(new Void[0]);
        try {
            App app = App.u0;
            Intrinsics.checkExpressionValueIsNotNull(app, "App.instance");
            PackageManager packageManager = app.getPackageManager();
            App app2 = App.u0;
            Intrinsics.checkExpressionValueIsNotNull(app2, "App.instance");
            ((ItemView) a(R.id.item_check_update)).setRightText(packageManager.getPackageInfo(app2.getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        if (n() == null) {
            v();
            return;
        }
        UserInfo2 userInfo2 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        a(userInfo2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(UserInfo2 userInfo2) {
        TextView tvDonYinID = (TextView) a(R.id.tvDonYinID);
        Intrinsics.checkExpressionValueIsNotNull(tvDonYinID, "tvDonYinID");
        tvDonYinID.setText(userInfo2.getCode());
        if (!Intrinsics.areEqual(this.B0, userInfo2.getAvatar())) {
            com.niming.weipa.c.a.a(getContext(), userInfo2.getAvatar(), (ImageView) a(R.id.iv_user_avatar));
            String avatar = userInfo2.getAvatar();
            Intrinsics.checkExpressionValueIsNotNull(avatar, "model.avatar");
            this.B0 = avatar;
        }
        TextView tv_user_title = (TextView) a(R.id.tv_user_title);
        Intrinsics.checkExpressionValueIsNotNull(tv_user_title, "tv_user_title");
        tv_user_title.setText(userInfo2.getNick());
        TextView tvFlowNum = (TextView) a(R.id.tvFlowNum);
        Intrinsics.checkExpressionValueIsNotNull(tvFlowNum, "tvFlowNum");
        tvFlowNum.setText(NumericFormatUtils.a(String.valueOf(userInfo2.getFlow())));
        TextView tvFansNum = (TextView) a(R.id.tvFansNum);
        Intrinsics.checkExpressionValueIsNotNull(tvFansNum, "tvFansNum");
        tvFansNum.setText(NumericFormatUtils.a(String.valueOf(userInfo2.getFans())));
        TextView tvInviteNum = (TextView) a(R.id.tvInviteNum);
        Intrinsics.checkExpressionValueIsNotNull(tvInviteNum, "tvInviteNum");
        tvInviteNum.setText(NumericFormatUtils.a(String.valueOf(userInfo2.getInvite())));
        TextView tvCurrentDiamondNum = (TextView) a(R.id.tvCurrentDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvCurrentDiamondNum, "tvCurrentDiamondNum");
        tvCurrentDiamondNum.setText("当前钻石余额：" + NumericFormatUtils.a(String.valueOf(userInfo2.getCoins())));
        TextView tvVIPTip = (TextView) a(R.id.tvVIPTip);
        Intrinsics.checkExpressionValueIsNotNull(tvVIPTip, "tvVIPTip");
        tvVIPTip.setText(userInfo2.getVip_text());
        TextView tvVIPOpen = (TextView) a(R.id.tvVIPOpen);
        Intrinsics.checkExpressionValueIsNotNull(tvVIPOpen, "tvVIPOpen");
        tvVIPOpen.setText(userInfo2.getVip_expired_text());
        TextView tvChargeDiamondTip = (TextView) a(R.id.tvChargeDiamondTip);
        Intrinsics.checkExpressionValueIsNotNull(tvChargeDiamondTip, "tvChargeDiamondTip");
        tvChargeDiamondTip.setText(userInfo2.getCoins_text());
        StringBuilder sb = new StringBuilder();
        sb.append("收益余额：");
        UserInfo2 userInfo22 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        sb.append(userInfo22.getBalance());
        ((ItemView) a(R.id.item_invite_money)).setRightText(sb.toString());
        if (userInfo2.getIs_new_order() == 1) {
            ((ItemView) a(R.id.item_date_order)).setRightText("有新订单");
        } else {
            ((ItemView) a(R.id.item_date_order)).setRightText("");
        }
        if (TextUtils.isEmpty(userInfo2.getUpload_auth())) {
            ((ItemView) a(R.id.item_create_center)).setRightText("开通抖阴号");
            TextView tvAuthLady = (TextView) a(R.id.tvAuthLady);
            Intrinsics.checkExpressionValueIsNotNull(tvAuthLady, "tvAuthLady");
            tvAuthLady.setVisibility(8);
            return;
        }
        ((ItemView) a(R.id.item_create_center)).setRightText(userInfo2.getUpload_auth());
        TextView tvAuthLady2 = (TextView) a(R.id.tvAuthLady);
        Intrinsics.checkExpressionValueIsNotNull(tvAuthLady2, "tvAuthLady");
        tvAuthLady2.setVisibility(0);
        TextView tvAuthLady3 = (TextView) a(R.id.tvAuthLady);
        Intrinsics.checkExpressionValueIsNotNull(tvAuthLady3, "tvAuthLady");
        tvAuthLady3.setText(userInfo2.getUpload_auth());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(AppUpdate2 appUpdate2) {
        com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.h, appUpdate2);
        if (com.niming.weipa.update.b.b(com.niming.weipa.a.f, appUpdate2.getVersion_code())) {
            b(appUpdate2);
        } else {
            ToastUtils.c("已是最新版本", new Object[0]);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(8) || event.isCode(28) || event.isCode(9)) {
            v();
        } else if (event.isCode(11)) {
            v();
        } else if (event.isCode(RefreshEvent.GET_USER_INFO_EVENT)) {
            UserInfo2 userInfo2 = n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            a(userInfo2);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() == 4) {
                v();
            }
        }
    }
}
