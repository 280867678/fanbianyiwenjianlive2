package com.niming.weipa.p298ui.profile;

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
import androidx.fragment.app.FragmentManager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.ItemView;
import com.niming.weipa.App;
import com.niming.weipa.C5205R;
import com.niming.weipa.C5210a;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.exchange.ExchangeCentreActivity;
import com.niming.weipa.p298ui.feedback.FeedbackReplyActivity;
import com.niming.weipa.p298ui.profile.activity.BusinessChargeActivity;
import com.niming.weipa.p298ui.profile.activity.CreationCenterActivity;
import com.niming.weipa.p298ui.profile.activity.DateOrderListActivity;
import com.niming.weipa.p298ui.profile.activity.FocusOnActivity;
import com.niming.weipa.p298ui.profile.activity.HistoryActivity;
import com.niming.weipa.p298ui.profile.activity.LikeAndUnlockActivity;
import com.niming.weipa.p298ui.profile.activity.MyDateActivity;
import com.niming.weipa.p298ui.profile.activity.WorkManagerActivity;
import com.niming.weipa.p298ui.profile.widget.InviteLinkDialogFragment;
import com.niming.weipa.p298ui.promote.InviteRecordActivity;
import com.niming.weipa.p298ui.publish.DateCenterActivity;
import com.niming.weipa.p298ui.scan.ScanQrCodeActivity;
import com.niming.weipa.p298ui.setting.IDCardDialogFragment;
import com.niming.weipa.p298ui.setting.SettingActivity2;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.update.UpdateAppDialogFragment;
import com.niming.weipa.update.VersionUtil;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.GlideUtils;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.OnLazyClickListener;
import com.niming.weipa.utils.VideoClip;
import com.shuyu.gsyvideoplayer.p321b.CacheFactory;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

/* compiled from: Profile4Fragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0003&'(B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0006\u0010\r\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J\u0010\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006)"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/Profile4Fragment;", "Lcom/niming/weipa/base/BaseFragment;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "avatarUrl", "", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "checkUpdate", "", "findAccountByQrCode", "getMyUserInfo", "getViewRes", "", "handlerAppUpdateInfo", "appUpdate", "Lcom/niming/weipa/model/AppUpdate2;", "initListener", "initView", "view", "Landroid/view/View;", "needOpenUpdateDialog", "onHiddenChanged", "hidden", "", "onLazyClick", "v", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/RefreshEvent;", "onNoticeEvent", "notice", "Lcom/niming/weipa/model/NoticeEvent;", "renderUI", FileDownloadBroadcastHandler.f27633b, "Lcom/niming/weipa/model/UserInfo2;", "ClearCacheTask", "Companion", "GetCacheSizeTask", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class Profile4Fragment extends AbstractC5212a implements OnLazyClickListener {

    /* renamed from: j */
    public static final C5953b f31174j = new C5953b(null);
    @NotNull

    /* renamed from: k */
    private String f31175k = "";

    /* renamed from: l */
    private HashMap f31176l;

    /* renamed from: a */
    public View m8609a(int i) {
        if (this.f31176l == null) {
            this.f31176l = new HashMap();
        }
        View view = (View) this.f31176l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31176l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_profile_4;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m8596t();
    }

    /* renamed from: t */
    public void m8596t() {
        HashMap hashMap = this.f31176l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // android.view.View.OnClickListener, com.niming.weipa.utils.OnLazyClickListener
    public void onClick(View view) {
        OnLazyClickListener.C6567a.m6403a(this, view);
    }

    /* compiled from: Profile4Fragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/Profile4Fragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/Profile4Fragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$b */
    /* loaded from: classes2.dex */
    public static final class C5953b {
        private C5953b() {
        }

        public /* synthetic */ C5953b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Profile4Fragment m8590a() {
            Bundle bundle = new Bundle();
            Profile4Fragment aVar = new Profile4Fragment();
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6934a(view);
        m8595u();
        new AsyncTaskC5954c().execute(new Void[0]);
        try {
            App app = App.f29049a;
            Intrinsics.checkExpressionValueIsNotNull(app, "App.instance");
            PackageManager packageManager = app.getPackageManager();
            App app2 = App.f29049a;
            Intrinsics.checkExpressionValueIsNotNull(app2, "App.instance");
            ((ItemView) m8609a(C5205R.C5207id.item_check_update)).setRightText(packageManager.getPackageInfo(app2.getPackageName(), 0).versionName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        if (m11487m() == null) {
            m8597s();
            return;
        }
        UserInfo2 userInfo2 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        m8605a(userInfo2);
    }

    /* renamed from: u */
    private final void m8595u() {
        Profile4Fragment aVar = this;
        ((TextView) m8609a(C5205R.C5207id.tvFlowNum)).setOnClickListener(aVar);
        ((TextView) m8609a(C5205R.C5207id.tvFansNum)).setOnClickListener(aVar);
        ((TextView) m8609a(C5205R.C5207id.tvInviteNum)).setOnClickListener(aVar);
        ((TextView) m8609a(C5205R.C5207id.tvGuanZhu)).setOnClickListener(aVar);
        ((TextView) m8609a(C5205R.C5207id.tvFenShi)).setOnClickListener(aVar);
        ((TextView) m8609a(C5205R.C5207id.tvInvite)).setOnClickListener(aVar);
        ((ImageView) m8609a(C5205R.C5207id.ivShowCard)).setOnClickListener(aVar);
        ((ImageView) m8609a(C5205R.C5207id.iv_user_avatar)).setOnClickListener(aVar);
        ((TextView) m8609a(C5205R.C5207id.tv_user_title)).setOnClickListener(aVar);
        m8609a(C5205R.C5207id.diamond_bg).setOnClickListener(aVar);
        m8609a(C5205R.C5207id.vip_bg).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_like_unlock)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_work_manager)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_invite_money)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_account_safe)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_exchange_vip)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_contact_service)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_communication_group)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_more_app)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_clean_cache)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_check_update)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_date_order)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_my_sex_date)).setOnClickListener(aVar);
        ((TextView) m8609a(C5205R.C5207id.tvDonYinID)).setOnClickListener(aVar);
        ((ImageView) m8609a(C5205R.C5207id.ivCopy)).setOnClickListener(aVar);
        ((TextView) m8609a(C5205R.C5207id.tvDouYinIDFront)).setOnClickListener(aVar);
        ((ImageView) m8609a(C5205R.C5207id.ivScan)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_business_center)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_watch_history)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_create_center)).setOnClickListener(aVar);
        ((ItemView) m8609a(C5205R.C5207id.item_date_center)).setOnClickListener(aVar);
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case R.id.diamond_bg /* 2131296495 */:
                DiamondDetailActivity.C6420a aVar = DiamondDetailActivity.f32216b;
                Activity activity = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m7016a(activity);
                return;
            case R.id.item_account_safe /* 2131296661 */:
            default:
                return;
            case R.id.item_business_center /* 2131296664 */:
                BusinessChargeActivity.C5960a aVar2 = BusinessChargeActivity.f31184a;
                Activity activity2 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                aVar2.m8573a(activity2);
                return;
            case R.id.item_check_update /* 2131296665 */:
                m8593w();
                return;
            case R.id.item_clean_cache /* 2131296667 */:
                AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a("清除缓存，视频草稿将一并清除", "清除", "取消").m11137b(new C5959h());
                Activity activity3 = this.f28719c;
                if (activity3 != null) {
                    b.show(((FragmentActivity) activity3).getSupportFragmentManager(), "AlterDialogFragment");
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            case R.id.item_communication_group /* 2131296668 */:
                InviteLinkDialogFragment.m7963e().m7965a(this.f28719c);
                return;
            case R.id.item_contact_service /* 2131296669 */:
                FeedbackReplyActivity.m10755a(this.f28719c);
                return;
            case R.id.item_create_center /* 2131296670 */:
                UserInfo2 userInfo2 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                if (TextUtils.isEmpty(userInfo2.getUpload_auth())) {
                    ActivityJumpUtil.f32629a.m6600e(this.f28719c);
                    return;
                }
                CreationCenterActivity.C5968a aVar3 = CreationCenterActivity.f31195a;
                Activity activity4 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity4, "activity");
                aVar3.m8546a(activity4);
                return;
            case R.id.item_date_center /* 2131296671 */:
                if (MyAppUtil.f32702a.m6427f()) {
                    DateCenterActivity.C6195a aVar4 = DateCenterActivity.f31725b;
                    Activity activity5 = this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity5, "activity");
                    aVar4.m7711a(activity5);
                    return;
                }
                ActivityJumpUtil.f32629a.m6602c(this.f28719c);
                return;
            case R.id.item_date_order /* 2131296672 */:
                DateOrderListActivity.C5983a aVar5 = DateOrderListActivity.f31213a;
                Activity activity6 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity6, "activity");
                aVar5.m8533a(activity6);
                return;
            case R.id.item_exchange_vip /* 2131296673 */:
                ExchangeCentreActivity.m10789a(this.f28719c);
                return;
            case R.id.item_invite_money /* 2131296676 */:
                ActivityJumpUtil.m6609a(this.f28719c);
                return;
            case R.id.item_like_unlock /* 2131296677 */:
                LikeAndUnlockActivity.C5998a aVar6 = LikeAndUnlockActivity.f31248a;
                Activity activity7 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity7, "activity");
                aVar6.m8466a(activity7);
                return;
            case R.id.item_more_app /* 2131296679 */:
                ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
                Activity activity8 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity8, "activity");
                bVar.m6603b(activity8);
                return;
            case R.id.item_my_sex_date /* 2131296680 */:
                MyDateActivity.C6001a aVar7 = MyDateActivity.f31255a;
                Activity activity9 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity9, "activity");
                aVar7.m8434a(activity9);
                return;
            case R.id.item_watch_history /* 2131296683 */:
                HistoryActivity.C5987a aVar8 = HistoryActivity.f31236a;
                Activity activity10 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity10, "activity");
                aVar8.m8481a(activity10);
                return;
            case R.id.item_work_manager /* 2131296684 */:
                WorkManagerActivity.C6031a aVar9 = WorkManagerActivity.f31307b;
                Activity activity11 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity11, "activity");
                aVar9.m8353a(activity11);
                return;
            case R.id.ivCopy /* 2131296710 */:
            case R.id.tvDonYinID /* 2131297239 */:
            case R.id.tvDouYinIDFront /* 2131297240 */:
                TextView tvDonYinID = (TextView) m8609a(C5205R.C5207id.tvDonYinID);
                Intrinsics.checkExpressionValueIsNotNull(tvDonYinID, "tvDonYinID");
                String obj = tvDonYinID.getText().toString();
                MyAppUtil vVar = MyAppUtil.f32702a;
                Activity activity12 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity12, "activity");
                vVar.m6432b(activity12, obj);
                ToastUtils.m30052a("已复制", new Object[0]);
                return;
            case R.id.ivScan /* 2131296755 */:
                m8594v();
                return;
            case R.id.ivShowCard /* 2131296761 */:
                IDCardDialogFragment.m7141e().m7146a(this.f28719c);
                return;
            case R.id.iv_user_avatar /* 2131296802 */:
            case R.id.tv_user_title /* 2131297509 */:
                SettingActivity2.C6388b bVar2 = SettingActivity2.f32151a;
                Activity activity13 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity13, "activity");
                bVar2.m7080a(activity13);
                return;
            case R.id.tvFansNum /* 2131297251 */:
            case R.id.tvFenShi /* 2131297252 */:
                UserInfo2 userInfo22 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                FocusOnActivity.m8528a(this.f28719c, userInfo22.getCode(), FocusOnActivity.f31218c, true, FocusOnActivity.f31222g);
                return;
            case R.id.tvFlowNum /* 2131297257 */:
            case R.id.tvGuanZhu /* 2131297264 */:
                UserInfo2 userInfo23 = m11487m();
                Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
                FocusOnActivity.m8528a(this.f28719c, userInfo23.getCode(), FocusOnActivity.f31217b, true, FocusOnActivity.f31222g);
                return;
            case R.id.tvInvite /* 2131297279 */:
            case R.id.tvInviteNum /* 2131297280 */:
                InviteRecordActivity.m7818a(this.f28719c);
                return;
            case R.id.vip_bg /* 2131297589 */:
                VipDetailActivity4.C6440a aVar10 = VipDetailActivity4.f32256b;
                Activity activity14 = this.f28719c;
                Intrinsics.checkExpressionValueIsNotNull(activity14, "activity");
                aVar10.m6939a(activity14);
                return;
        }
    }

    /* compiled from: Profile4Fragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/profile/Profile4Fragment$onLazyClick$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$h */
    /* loaded from: classes2.dex */
    public static final class C5959h implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C5959h() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            WebViewCacheInterceptorInst.m504d().mo503a();
            CacheFactory.m5647a().mo375a(Profile4Fragment.this.f28719c, null, null);
            new AsyncTaskC5952a().execute(new Void[0]);
            String b = VideoClip.m6618b(Profile4Fragment.this.getContext());
            boolean h = FileUtils.m28808h(b);
            LogUtils.m31413b("videoCacheRootPath = " + b + " delete = " + h);
        }
    }

    /* renamed from: b */
    public final void m8599b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31175k = str;
    }

    @NotNull
    /* renamed from: r */
    public final String m8598r() {
        return this.f31175k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8605a(UserInfo2 userInfo2) {
        TextView tvDonYinID = (TextView) m8609a(C5205R.C5207id.tvDonYinID);
        Intrinsics.checkExpressionValueIsNotNull(tvDonYinID, "tvDonYinID");
        tvDonYinID.setText(userInfo2.getCode());
        if (!Intrinsics.areEqual(this.f31175k, userInfo2.getAvatar())) {
            ImageLoaderUtils.m11498f(getContext(), userInfo2.getAvatar(), (ImageView) m8609a(C5205R.C5207id.iv_user_avatar));
            String avatar = userInfo2.getAvatar();
            Intrinsics.checkExpressionValueIsNotNull(avatar, "model.avatar");
            this.f31175k = avatar;
        }
        TextView tv_user_title = (TextView) m8609a(C5205R.C5207id.tv_user_title);
        Intrinsics.checkExpressionValueIsNotNull(tv_user_title, "tv_user_title");
        tv_user_title.setText(userInfo2.getNick());
        TextView tvFlowNum = (TextView) m8609a(C5205R.C5207id.tvFlowNum);
        Intrinsics.checkExpressionValueIsNotNull(tvFlowNum, "tvFlowNum");
        tvFlowNum.setText(NumericFormatUtils.m6673a(String.valueOf(userInfo2.getFlow())));
        TextView tvFansNum = (TextView) m8609a(C5205R.C5207id.tvFansNum);
        Intrinsics.checkExpressionValueIsNotNull(tvFansNum, "tvFansNum");
        tvFansNum.setText(NumericFormatUtils.m6673a(String.valueOf(userInfo2.getFans())));
        TextView tvInviteNum = (TextView) m8609a(C5205R.C5207id.tvInviteNum);
        Intrinsics.checkExpressionValueIsNotNull(tvInviteNum, "tvInviteNum");
        tvInviteNum.setText(NumericFormatUtils.m6673a(String.valueOf(userInfo2.getInvite())));
        TextView tvCurrentDiamondNum = (TextView) m8609a(C5205R.C5207id.tvCurrentDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvCurrentDiamondNum, "tvCurrentDiamondNum");
        tvCurrentDiamondNum.setText("当前钻石余额：" + NumericFormatUtils.m6673a(String.valueOf(userInfo2.getCoins())));
        TextView tvVIPTip = (TextView) m8609a(C5205R.C5207id.tvVIPTip);
        Intrinsics.checkExpressionValueIsNotNull(tvVIPTip, "tvVIPTip");
        tvVIPTip.setText(userInfo2.getVip_text());
        TextView tvVIPOpen = (TextView) m8609a(C5205R.C5207id.tvVIPOpen);
        Intrinsics.checkExpressionValueIsNotNull(tvVIPOpen, "tvVIPOpen");
        tvVIPOpen.setText(userInfo2.getVip_expired_text());
        TextView tvChargeDiamondTip = (TextView) m8609a(C5205R.C5207id.tvChargeDiamondTip);
        Intrinsics.checkExpressionValueIsNotNull(tvChargeDiamondTip, "tvChargeDiamondTip");
        tvChargeDiamondTip.setText(userInfo2.getCoins_text());
        StringBuilder sb = new StringBuilder();
        sb.append("收益余额：");
        UserInfo2 userInfo22 = m11487m();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        sb.append(userInfo22.getBalance());
        ((ItemView) m8609a(C5205R.C5207id.item_invite_money)).setRightText(sb.toString());
        if (userInfo2.getIs_new_order() == 1) {
            ((ItemView) m8609a(C5205R.C5207id.item_date_order)).setRightText("有新订单");
        } else {
            ((ItemView) m8609a(C5205R.C5207id.item_date_order)).setRightText("");
        }
        if (TextUtils.isEmpty(userInfo2.getUpload_auth())) {
            ((ItemView) m8609a(C5205R.C5207id.item_create_center)).setRightText("开通抖阴号");
            TextView tvAuthLady = (TextView) m8609a(C5205R.C5207id.tvAuthLady);
            Intrinsics.checkExpressionValueIsNotNull(tvAuthLady, "tvAuthLady");
            tvAuthLady.setVisibility(8);
            return;
        }
        ((ItemView) m8609a(C5205R.C5207id.item_create_center)).setRightText(userInfo2.getUpload_auth());
        TextView tvAuthLady2 = (TextView) m8609a(C5205R.C5207id.tvAuthLady);
        Intrinsics.checkExpressionValueIsNotNull(tvAuthLady2, "tvAuthLady");
        tvAuthLady2.setVisibility(0);
        TextView tvAuthLady3 = (TextView) m8609a(C5205R.C5207id.tvAuthLady);
        Intrinsics.checkExpressionValueIsNotNull(tvAuthLady3, "tvAuthLady");
        tvAuthLady3.setText(userInfo2.getUpload_auth());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Profile4Fragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, m3940d2 = {"<anonymous>", "", "activity", "Lcom/blankj/utilcode/util/UtilsTransActivity;", "kotlin.jvm.PlatformType", "shouldRequest", "Lcom/blankj/utilcode/util/PermissionUtils$OnRationaleListener$ShouldRequest;", "rationale"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$e */
    /* loaded from: classes2.dex */
    public static final class C5956e implements PermissionUtils.AbstractC1921b {

        /* renamed from: a */
        public static final C5956e f31180a = new C5956e();

        C5956e() {
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b
        public final void rationale(UtilsTransActivity utilsTransActivity, PermissionUtils.AbstractC1921b.AbstractC1922a aVar) {
            aVar.mo30608a(true);
        }
    }

    /* renamed from: v */
    private final void m8594v() {
        PermissionUtils.m30623b(PermissionConstants.f12234b, PermissionConstants.f12241i).m30641a(C5956e.f31180a).m30642a(new C5957f()).m30615e();
    }

    /* compiled from: Profile4Fragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/profile/Profile4Fragment$findAccountByQrCode$2", "Lcom/blankj/utilcode/util/PermissionUtils$FullCallback;", "onDenied", "", "permissionsDeniedForever", "", "", "permissionsDenied", "onGranted", "permissionsGranted", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$f */
    /* loaded from: classes2.dex */
    public static final class C5957f implements PermissionUtils.AbstractC1920a {
        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
        public void onDenied(@NotNull List<String> permissionsDeniedForever, @NotNull List<String> permissionsDenied) {
            Intrinsics.checkParameterIsNotNull(permissionsDeniedForever, "permissionsDeniedForever");
            Intrinsics.checkParameterIsNotNull(permissionsDenied, "permissionsDenied");
        }

        C5957f() {
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
        public void onGranted(@NotNull List<String> permissionsGranted) {
            Intrinsics.checkParameterIsNotNull(permissionsGranted, "permissionsGranted");
            ScanQrCodeActivity.m7461a(Profile4Fragment.this.f28719c);
        }
    }

    /* compiled from: Profile4Fragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/Profile4Fragment$getMyUserInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$g */
    /* loaded from: classes2.dex */
    public static final class C5958g extends AbsHttpCallback {
        C5958g() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                UserInfo2 model = (UserInfo2) JSONUtil.m12169a(result.getData(), UserInfo2.class);
                ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, model);
                Profile4Fragment aVar = Profile4Fragment.this;
                Intrinsics.checkExpressionValueIsNotNull(model, "model");
                aVar.m8605a(model);
                EventUtils.m12180c(new RefreshEvent(27));
            }
        }
    }

    /* renamed from: s */
    public final void m8597s() {
        HttpHelper2.m11293a().m11282a(new C5958g());
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            LogUtils.m31413b("onHiddenChanged===开始可见 可以播放 isVisible() = " + isVisible());
            return;
        }
        LogUtils.m31413b("onHiddenChanged===暂停播放");
    }

    /* compiled from: Profile4Fragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J%\u0010\u0006\u001a\u00020\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\b\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0014¨\u0006\r"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/Profile4Fragment$GetCacheSizeTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "", "", "(Lcom/niming/weipa/ui/profile/Profile4Fragment;)V", "doInBackground", "params", "", "([Ljava/lang/Void;)Ljava/lang/String;", "onPostExecute", "", "s", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$c */
    /* loaded from: classes2.dex */
    public final class AsyncTaskC5954c extends AsyncTask<Void, Integer, String> {
        public AsyncTaskC5954c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NotNull
        /* renamed from: a */
        public String doInBackground(@NotNull Void... params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            String c = GlideUtils.m6447c(Profile4Fragment.this.f28719c);
            Intrinsics.checkExpressionValueIsNotNull(c, "GlideUtils.getDiskCacheSizeString(activity)");
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(@NotNull String s) {
            int i;
            Intrinsics.checkParameterIsNotNull(s, "s");
            super.onPostExecute(s);
            try {
                String videoCacheSize = FileUtils.m28792p(VideoClip.m6618b(Profile4Fragment.this.getContext()));
                int i2 = 0;
                LogUtils.m31413b("size = " + videoCacheSize);
                if (!TextUtils.isEmpty(videoCacheSize)) {
                    Intrinsics.checkExpressionValueIsNotNull(videoCacheSize, "videoCacheSize");
                    i = Integer.parseInt((String) StringsKt.split$default((CharSequence) videoCacheSize, new String[]{"."}, false, 0, 6, (Object) null).get(0));
                } else {
                    i = 0;
                }
                if (!TextUtils.isEmpty(s)) {
                    i2 = Integer.parseInt((String) StringsKt.split$default((CharSequence) s, new String[]{"."}, false, 0, 6, (Object) null).get(0));
                }
                ((ItemView) Profile4Fragment.this.m8609a(C5205R.C5207id.item_clean_cache)).setRightText((i + i2) + " MB");
            } catch (Exception unused) {
                ((ItemView) Profile4Fragment.this.m8609a(C5205R.C5207id.item_clean_cache)).setRightText(String.valueOf(FileUtils.m28792p(VideoClip.m6618b(Profile4Fragment.this.getContext()))));
            }
        }
    }

    /* compiled from: Profile4Fragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0005¢\u0006\u0002\u0010\u0005J%\u0010\u0006\u001a\u00020\u00042\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\b\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0014¨\u0006\r"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/Profile4Fragment$ClearCacheTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "", "", "(Lcom/niming/weipa/ui/profile/Profile4Fragment;)V", "doInBackground", "params", "", "([Ljava/lang/Void;)Ljava/lang/String;", "onPostExecute", "", "s", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$a */
    /* loaded from: classes2.dex */
    public final class AsyncTaskC5952a extends AsyncTask<Void, Integer, String> {
        public AsyncTaskC5952a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @NotNull
        /* renamed from: a */
        public String doInBackground(@NotNull Void... params) {
            Intrinsics.checkParameterIsNotNull(params, "params");
            GlideUtils.m6450a(Profile4Fragment.this.f28719c);
            String c = GlideUtils.m6447c(Profile4Fragment.this.f28719c);
            Intrinsics.checkExpressionValueIsNotNull(c, "GlideUtils.getDiskCacheSizeString(activity)");
            return c;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(@NotNull String s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            super.onPostExecute(s);
            GlideUtils.m6446d(Profile4Fragment.this.f28719c);
            ToastUtils.m30045b("清理成功", new Object[0]);
            ((ItemView) Profile4Fragment.this.m8609a(C5205R.C5207id.item_clean_cache)).setRightText("0 MB");
        }
    }

    /* renamed from: w */
    private final void m8593w() {
        MyAppUtil vVar = MyAppUtil.f32702a;
        Activity activity = this.f28719c;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        HttpHelper2.m11293a().m11269a(vVar.m6436a(activity, "LINK"), new C5955d().setLoadingListener(this, "请求中"));
    }

    /* compiled from: Profile4Fragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/Profile4Fragment$checkUpdate$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.a$d */
    /* loaded from: classes2.dex */
    public static final class C5955d extends AbsHttpCallback {
        C5955d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                AppUpdate2 appUpdate = (AppUpdate2) JSONUtil.m12169a(result.getData(), AppUpdate2.class);
                if (ObjectUtils.m30698b(appUpdate)) {
                    Profile4Fragment aVar = Profile4Fragment.this;
                    Intrinsics.checkExpressionValueIsNotNull(appUpdate, "appUpdate");
                    aVar.m8608a(appUpdate);
                    return;
                }
                return;
            }
            LogUtils.m31413b("app 信息 未获取到");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8608a(AppUpdate2 appUpdate2) {
        ConfigUtil.m12047a().m12044a(AbstractC5211a.f29090h, appUpdate2);
        if (VersionUtil.m6696a(C5210a.f29065f, appUpdate2.getVersion_code())) {
            m8600b(appUpdate2);
        } else {
            ToastUtils.m30052a("已是最新版本", new Object[0]);
        }
    }

    /* renamed from: b */
    private final void m8600b(AppUpdate2 appUpdate2) {
        UpdateAppDialogFragment a = UpdateAppDialogFragment.m6748a(appUpdate2);
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            Intrinsics.throwNpe();
        }
        a.show(fragmentManager, a.getClass().getSimpleName());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8606a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (event.isCode(8) || event.isCode(28) || event.isCode(9)) {
            m8597s();
        } else if (event.isCode(11)) {
            m8597s();
        } else if (event.isCode(RefreshEvent.GET_USER_INFO_EVENT)) {
            UserInfo2 userInfo2 = m11487m();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            m8605a(userInfo2);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8607a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() == 4) {
                m8597s();
            }
        }
    }
}
