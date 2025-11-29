package com.niming.weipa.p298ui.edit_info;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.C1918ak;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.lzy.okgo.model.Progress;
import com.monter.changeavaterview.SelectPictureBottomDialog;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.ItemView;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.notice.ListItemDialogFragment;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.p298ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.L;
import com.niming.weipa.utils.OnLazyClickListener;
import com.wechat.gogogo_0423.R;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: EditPersonalActivity2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0014J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\nH\u0002J\b\u0010\u001a\u001a\u00020\u0005H\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010\u001c\u001a\u00020\u0005H\u0002J\b\u0010\u001d\u001a\u00020\u0005H\u0002J\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\nH\u0002J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\nH\u0002¨\u0006#"}, m3940d2 = {"Lcom/niming/weipa/ui/edit_info/EditPersonalActivity2;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "avatarUpload", "", "avatar", "Ljava/io/File;", "compressAvatar", FileDownloadModel.f27543e, "", "compressBg", "getMyUserInfo", "getViewRes", "", "initListener", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onLazyClick", "v", "Landroid/view/View;", "onResume", "personTopBgUpload", "showCheckVipAlterDialog", FirebaseAnalytics.C4375b.f24926N, "showChooseAvatarDialog", "showSelectPictureDialog", "showSelectPictureDialog2", "showSelectTopBgDialog", "updateData", "userUpdateAvatar", Progress.FILE_PATH, "userUpdatePersonTopBg", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2 */
/* loaded from: classes2.dex */
public final class EditPersonalActivity2 extends BaseActivity implements OnLazyClickListener {

    /* renamed from: a */
    public static final C5373a f29609a = new C5373a(null);

    /* renamed from: b */
    private HashMap f29610b;

    /* renamed from: a */
    public View m10819a(int i) {
        if (this.f29610b == null) {
            this.f29610b = new HashMap();
        }
        View view = (View) this.f29610b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29610b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m10812b() {
        HashMap hashMap = this.f29610b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_edit_personal2;
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        OnLazyClickListener.C6567a.m6403a(this, view);
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/edit_info/EditPersonalActivity2$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$a */
    /* loaded from: classes2.dex */
    public static final class C5373a {
        private C5373a() {
        }

        public /* synthetic */ C5373a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10791a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, EditPersonalActivity2.class));
        }
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case R.id.itemViewIntro /* 2131296657 */:
                UserInfo2 userInfo2 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                EditIntroActivity.m10852a(this.activity, userInfo2.getIntro());
                return;
            case R.id.itemViewName /* 2131296658 */:
                UserInfo2 userInfo22 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                EditNicknameActivity.m10845a(this.activity, userInfo22.getNick());
                return;
            case R.id.llAvatarContainer /* 2131296833 */:
                m10802d();
                return;
            case R.id.llHomeBgContainer /* 2131296852 */:
                UserInfo2 userInfo23 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
                if (Intrinsics.areEqual(userInfo23.getIs_vip(), "y")) {
                    m10794f();
                    return;
                } else {
                    m10813a("购买会员后即可修改 \n主页背景");
                    return;
                }
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m10820a();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m10819a(C5205R.C5207id.titleView), "编辑个人资料");
        m10806c();
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        ImageLoaderUtils.m11498f(this.activity, userInfo2.getAvatar(), (ImageView) m10819a(C5205R.C5207id.ivAvatar));
        UserInfo2 userInfo22 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        ImageLoaderUtils.m11504c(this.activity, userInfo22.getCover(), (ImageView) m10819a(C5205R.C5207id.ivHomeBg));
    }

    /* renamed from: a */
    public final void m10820a() {
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        ((ItemView) m10819a(C5205R.C5207id.itemViewName)).setRightText(userInfo2.getNick());
        UserInfo2 userInfo22 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        String intro = userInfo22.getIntro();
        Intrinsics.checkExpressionValueIsNotNull(intro, "userInfo2.intro");
        if (intro.length() == 0) {
            ((ItemView) m10819a(C5205R.C5207id.itemViewIntro)).setRightTextHint("填写个人简介，让更多人关注你");
            return;
        }
        UserInfo2 userInfo23 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
        ((ItemView) m10819a(C5205R.C5207id.itemViewIntro)).setRightText(userInfo23.getIntro());
    }

    /* renamed from: c */
    private final void m10806c() {
        EditPersonalActivity2 editPersonalActivity2 = this;
        ((LinearLayout) m10819a(C5205R.C5207id.llHomeBgContainer)).setOnClickListener(editPersonalActivity2);
        ((LinearLayout) m10819a(C5205R.C5207id.llAvatarContainer)).setOnClickListener(editPersonalActivity2);
        ((ItemView) m10819a(C5205R.C5207id.itemViewName)).setOnClickListener(editPersonalActivity2);
        ((ItemView) m10819a(C5205R.C5207id.itemViewIntro)).setOnClickListener(editPersonalActivity2);
    }

    /* renamed from: d */
    private final void m10802d() {
        ListItemDialogFragment.f29365a.m11098a(CommonExt.m6539a("系统头像", "本地上传")).m11105b(new C5382j()).show(getSupportFragmentManager(), "showTypeDialog");
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity2$showChooseAvatarDialog$1", "Lcom/niming/weipa/notice/ListItemDialogFragment$OnAlterClickListener;", "onMakeSureClick", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$j */
    /* loaded from: classes2.dex */
    public static final class C5382j implements ListItemDialogFragment.AbstractC5267c {
        C5382j() {
        }

        @Override // com.niming.weipa.notice.ListItemDialogFragment.AbstractC5267c
        /* renamed from: a */
        public void mo7627a(int i) {
            if (i == 0) {
                EditPersonalActivity2.this.m10798e();
            } else if (i == 1) {
                UserInfo2 userInfo2 = EditPersonalActivity2.this.getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                if (Intrinsics.areEqual(userInfo2.getIs_vip(), "y")) {
                    EditPersonalActivity2.this.m10793g();
                } else {
                    EditPersonalActivity2.this.m10813a("购买会员后即可上传头像");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10813a(String str) {
        AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a(str, "开通VIP", "取消").m11137b(new C5381i());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Intrinsics.throwNpe();
        }
        b.show(supportFragmentManager, "AlterDialogFragment");
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity2$showCheckVipAlterDialog$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$i */
    /* loaded from: classes2.dex */
    public static final class C5381i implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C5381i() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
            Activity activity = EditPersonalActivity2.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6939a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m10798e() {
        new ChooseAvatarDialogFragment.C6490a().m6817a().m6824a(new C5384l()).m6826a(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "clickSubmit"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$l */
    /* loaded from: classes2.dex */
    public static final class C5384l implements ChooseAvatarDialogFragment.AbstractC6491b {
        C5384l() {
        }

        @Override // com.niming.weipa.p298ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment.AbstractC6491b
        /* renamed from: a */
        public final void mo6809a(int i) {
            EditPersonalActivity2.this.m10807b(String.valueOf(i + 1));
        }
    }

    /* renamed from: f */
    private final void m10794f() {
        SelectPictureBottomDialog.C5050a aVar = new SelectPictureBottomDialog.C5050a();
        aVar.m12473a(375, 160, 750, 320);
        aVar.m12472a(new C5385m());
        aVar.m12474a().show(getSupportFragmentManager(), "showSelectTopBgDialog");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "onSelectPicture"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$m */
    /* loaded from: classes2.dex */
    public static final class C5385m implements SelectPictureBottomDialog.AbstractC5051b {
        C5385m() {
        }

        @Override // com.monter.changeavaterview.SelectPictureBottomDialog.AbstractC5051b
        /* renamed from: a */
        public final void mo7562a(Uri uri) {
            EditPersonalActivity2 editPersonalActivity2 = EditPersonalActivity2.this;
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            editPersonalActivity2.m10799d(uri.getPath());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "onSelectPicture"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$k */
    /* loaded from: classes2.dex */
    public static final class C5383k implements SelectPictureBottomDialog.AbstractC5051b {
        C5383k() {
        }

        @Override // com.monter.changeavaterview.SelectPictureBottomDialog.AbstractC5051b
        /* renamed from: a */
        public final void mo7562a(Uri uri) {
            EditPersonalActivity2 editPersonalActivity2 = EditPersonalActivity2.this;
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            editPersonalActivity2.m10795e(uri.getPath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m10793g() {
        SelectPictureBottomDialog.C5050a aVar = new SelectPictureBottomDialog.C5050a();
        aVar.m12472a(new C5383k());
        aVar.m12474a().show(getSupportFragmentManager(), "select_picture_dialog");
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity2$userUpdateAvatar$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$n */
    /* loaded from: classes2.dex */
    public static final class C5386n extends AbsHttpCallback {
        C5386n() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FireBaseUtil.m6459a().m6453b("编辑资料-更改头像");
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
            EditPersonalActivity2.this.m10792h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m10807b(String str) {
        HttpHelper2.m11293a().m11210f(str, new C5386n());
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity2$userUpdatePersonTopBg$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$o */
    /* loaded from: classes2.dex */
    public static final class C5387o extends AbsHttpCallback {
        C5387o() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
            EditPersonalActivity2.this.m10792h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m10803c(String str) {
        HttpHelper2.m11293a().m11203g(str, new C5387o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m10799d(String str) {
        String str2 = C1918ak.m30650w() + File.separator + "compressTopBg";
        FileUtils.m28815e(str2);
        Luban.m480a(this).m462a(str).m453b(IjkMediaCodecInfo.f37905e).m452b(str2).m455a(true).m460a(C5377e.f29614a).m457a(new C5378f()).m466a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", FileDownloadModel.f27543e, "", "kotlin.jvm.PlatformType", "apply"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$e */
    /* loaded from: classes2.dex */
    public static final class C5377e implements CompressionPredicate {

        /* renamed from: a */
        public static final C5377e f29614a = new C5377e();

        C5377e() {
        }

        @Override // top.zibin.luban.CompressionPredicate
        /* renamed from: a */
        public final boolean mo484a(String path) {
            if (TextUtils.isEmpty(path)) {
                return false;
            }
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            if (path != null) {
                String lowerCase = path.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                return !StringsKt.endsWith$default(lowerCase, ".gif", false, 2, (Object) null);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity2$compressBg$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$f */
    /* loaded from: classes2.dex */
    public static final class C5378f implements OnCompressListener {
        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo441a() {
        }

        C5378f() {
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo440a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            EditPersonalActivity2.this.m10814a(file);
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo439a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            LogUtils.m31414b("niming", "===压缩失败" + e.getLocalizedMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m10795e(String str) {
        L.m6439a(this.TAG, "avatar " + str);
        String str2 = C1918ak.m30650w() + File.separator + "compress";
        FileUtils.m28815e(str2);
        Luban.m480a(this).m462a(str).m453b(100).m455a(true).m452b(str2).m460a(C5375c.f29612a).m457a(new C5376d()).m466a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", FileDownloadModel.f27543e, "", "kotlin.jvm.PlatformType", "apply"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$c */
    /* loaded from: classes2.dex */
    public static final class C5375c implements CompressionPredicate {

        /* renamed from: a */
        public static final C5375c f29612a = new C5375c();

        C5375c() {
        }

        @Override // top.zibin.luban.CompressionPredicate
        /* renamed from: a */
        public final boolean mo484a(String path) {
            if (TextUtils.isEmpty(path)) {
                return false;
            }
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            if (path != null) {
                String lowerCase = path.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                return !StringsKt.endsWith$default(lowerCase, ".gif", false, 2, (Object) null);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity2$compressAvatar$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$d */
    /* loaded from: classes2.dex */
    public static final class C5376d implements OnCompressListener {
        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo441a() {
        }

        C5376d() {
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo440a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            EditPersonalActivity2.this.m10808b(file);
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo439a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            LogUtils.m31414b("niming", "===压缩失败" + e.getLocalizedMessage());
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity2$personTopBgUpload$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$h */
    /* loaded from: classes2.dex */
    public static final class C5380h extends AbsHttpCallback {
        C5380h() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String resultStr = result.getResultStr("file_name");
                String file_path = result.getResultStr("file_path");
                EditPersonalActivity2 editPersonalActivity2 = EditPersonalActivity2.this;
                Intrinsics.checkExpressionValueIsNotNull(file_path, "file_path");
                editPersonalActivity2.m10803c(file_path);
                String str = EditPersonalActivity2.this.TAG;
                L.m6439a(str, "file_name = " + resultStr + " ;file_path = " + file_path);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10814a(File file) {
        L.m6439a("avatarUpload", "avatarUpload  = " + file.getPath());
        HttpHelper2.m11293a().m11275a(file, "personTopBg", (AbsHttpCallback) new C5380h());
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity2$avatarUpload$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$b */
    /* loaded from: classes2.dex */
    public static final class C5374b extends AbsHttpCallback {
        C5374b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String resultStr = result.getResultStr("file_name");
                String file_path = result.getResultStr("file_path");
                EditPersonalActivity2 editPersonalActivity2 = EditPersonalActivity2.this;
                Intrinsics.checkExpressionValueIsNotNull(file_path, "file_path");
                editPersonalActivity2.m10807b(file_path);
                String str = EditPersonalActivity2.this.TAG;
                L.m6439a(str, "file_name = " + resultStr + " ;file_path = " + file_path);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m10808b(File file) {
        L.m6439a("avatarUpload", "avatarUpload  = " + file.getPath());
        HttpHelper2.m11293a().m11275a(file, "avatar", (AbsHttpCallback) new C5374b());
    }

    /* compiled from: EditPersonalActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity2$getMyUserInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity2$g */
    /* loaded from: classes2.dex */
    public static final class C5379g extends AbsHttpCallback {
        C5379g() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                UserInfo2 userInfo2 = (UserInfo2) JSONUtil.m12169a(result.getData(), UserInfo2.class);
                EditPersonalActivity2.this.updateUserInfo2(userInfo2);
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                ImageLoaderUtils.m11498f(EditPersonalActivity2.this.activity, userInfo2.getAvatar(), (ImageView) EditPersonalActivity2.this.m10819a(C5205R.C5207id.ivAvatar));
                ImageLoaderUtils.m11504c(EditPersonalActivity2.this.activity, userInfo2.getCover(), (ImageView) EditPersonalActivity2.this.m10819a(C5205R.C5207id.ivHomeBg));
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final void m10792h() {
        HttpHelper2.m11293a().m11282a(new C5379g());
    }
}
