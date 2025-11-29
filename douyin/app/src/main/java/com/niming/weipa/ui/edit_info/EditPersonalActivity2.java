package com.niming.weipa.ui.edit_info;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.l0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.lzy.okgo.model.Progress;
import com.monter.changeavaterview.e;
import com.niming.framework.net.Result;
import com.niming.framework.widget.ItemView;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.notice.ListItemDialogFragment;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment;
import com.niming.weipa.utils.q;
import com.niming.weipa.utils.u;
import com.niming.weipa.utils.x;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: EditPersonalActivity2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0005H\u0014J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\nH\u0002J\b\u0010\u001a\u001a\u00020\u0005H\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010\u001c\u001a\u00020\u0005H\u0002J\b\u0010\u001d\u001a\u00020\u0005H\u0002J\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\nH\u0002J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\nH\u0002¨\u0006#"}, d2 = {"Lcom/niming/weipa/ui/edit_info/EditPersonalActivity2;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "avatarUpload", "", "avatar", "Ljava/io/File;", "compressAvatar", FileDownloadModel.E0, "", "compressBg", "getMyUserInfo", "getViewRes", "", "initListener", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onLazyClick", "v", "Landroid/view/View;", "onResume", "personTopBgUpload", "showCheckVipAlterDialog", FirebaseAnalytics.b.N, "showChooseAvatarDialog", "showSelectPictureDialog", "showSelectPictureDialog2", "showSelectTopBgDialog", "updateData", "userUpdateAvatar", Progress.FILE_PATH, "userUpdatePersonTopBg", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class EditPersonalActivity2 extends BaseActivity implements x {
    public static final a p0 = new a(null);
    private HashMap o0;

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, EditPersonalActivity2.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String resultStr = result.getResultStr("file_name");
                String file_path = result.getResultStr("file_path");
                EditPersonalActivity2 editPersonalActivity2 = EditPersonalActivity2.this;
                Intrinsics.checkExpressionValueIsNotNull(file_path, "file_path");
                editPersonalActivity2.e(file_path);
                String str = ((BaseActivity) EditPersonalActivity2.this).TAG;
                u.a(str, "file_name = " + resultStr + " ;file_path = " + file_path);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class c implements top.zibin.luban.c {

        /* renamed from: a  reason: collision with root package name */
        public static final c f8495a = new c();

        c() {
        }

        @Override // top.zibin.luban.c
        public final boolean a(String path) {
            boolean endsWith$default;
            if (TextUtils.isEmpty(path)) {
                return false;
            }
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            if (path != null) {
                String lowerCase = path.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                endsWith$default = StringsKt__StringsJVMKt.endsWith$default(lowerCase, ".gif", false, 2, null);
                return !endsWith$default;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class d implements top.zibin.luban.g {
        d() {
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            EditPersonalActivity2.this.a(file);
        }

        @Override // top.zibin.luban.g
        public void onStart() {
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            LogUtils.b("niming", "===压缩失败" + e.getLocalizedMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class e implements top.zibin.luban.c {

        /* renamed from: a  reason: collision with root package name */
        public static final e f8497a = new e();

        e() {
        }

        @Override // top.zibin.luban.c
        public final boolean a(String path) {
            boolean endsWith$default;
            if (TextUtils.isEmpty(path)) {
                return false;
            }
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            if (path != null) {
                String lowerCase = path.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                endsWith$default = StringsKt__StringsJVMKt.endsWith$default(lowerCase, ".gif", false, 2, null);
                return !endsWith$default;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class f implements top.zibin.luban.g {
        f() {
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            EditPersonalActivity2.this.b(file);
        }

        @Override // top.zibin.luban.g
        public void onStart() {
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            LogUtils.b("niming", "===压缩失败" + e.getLocalizedMessage());
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                UserInfo2 userInfo2 = (UserInfo2) com.niming.framework.b.g.b(result.getData(), UserInfo2.class);
                EditPersonalActivity2.this.updateUserInfo2(userInfo2);
                Activity activity = ((com.niming.framework.base.BaseActivity) EditPersonalActivity2.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                com.niming.weipa.c.a.a(activity, userInfo2.getAvatar(), (ImageView) EditPersonalActivity2.this.a(R.id.ivAvatar));
                com.niming.weipa.c.a.b(((com.niming.framework.base.BaseActivity) EditPersonalActivity2.this).activity, userInfo2.getCover(), (ImageView) EditPersonalActivity2.this.a(R.id.ivHomeBg));
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {
        h() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String resultStr = result.getResultStr("file_name");
                String file_path = result.getResultStr("file_path");
                EditPersonalActivity2 editPersonalActivity2 = EditPersonalActivity2.this;
                Intrinsics.checkExpressionValueIsNotNull(file_path, "file_path");
                editPersonalActivity2.f(file_path);
                String str = ((BaseActivity) EditPersonalActivity2.this).TAG;
                u.a(str, "file_name = " + resultStr + " ;file_path = " + file_path);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class i implements AlterDialogFragment.b {
        i() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            VipDetailActivity4.a aVar = VipDetailActivity4.t0;
            Activity activity = ((com.niming.framework.base.BaseActivity) EditPersonalActivity2.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class j implements ListItemDialogFragment.c {
        j() {
        }

        @Override // com.niming.weipa.notice.ListItemDialogFragment.c
        public void a(int i) {
            if (i == 0) {
                EditPersonalActivity2.this.j();
            } else if (i == 1) {
                UserInfo2 userInfo2 = EditPersonalActivity2.this.getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                if (Intrinsics.areEqual(userInfo2.getIs_vip(), "y")) {
                    EditPersonalActivity2.this.i();
                } else {
                    EditPersonalActivity2.this.d("购买会员后即可上传头像");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class k implements e.f {
        k() {
        }

        @Override // com.monter.changeavaterview.e.f
        public final void a(Uri uri) {
            EditPersonalActivity2 editPersonalActivity2 = EditPersonalActivity2.this;
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            editPersonalActivity2.b(uri.getPath());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class l implements ChooseAvatarDialogFragment.e {
        l() {
        }

        @Override // com.niming.weipa.ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment.e
        public final void a(int i) {
            EditPersonalActivity2.this.e(String.valueOf(i + 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class m implements e.f {
        m() {
        }

        @Override // com.monter.changeavaterview.e.f
        public final void a(Uri uri) {
            EditPersonalActivity2 editPersonalActivity2 = EditPersonalActivity2.this;
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            editPersonalActivity2.c(uri.getPath());
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class n extends com.niming.weipa.e.a {
        n() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            q.b().b("编辑资料-更改头像");
            ToastUtils.c(result.getMessage(), new Object[0]);
            EditPersonalActivity2.this.d();
        }
    }

    /* compiled from: EditPersonalActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class o extends com.niming.weipa.e.a {
        o() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            ToastUtils.c(result.getMessage(), new Object[0]);
            EditPersonalActivity2.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(String str) {
        com.niming.weipa.e.c.b().u(str, new o());
    }

    private final void g() {
        ((LinearLayout) a(R.id.llHomeBgContainer)).setOnClickListener(this);
        ((LinearLayout) a(R.id.llAvatarContainer)).setOnClickListener(this);
        ((ItemView) a(R.id.itemViewName)).setOnClickListener(this);
        ((ItemView) a(R.id.itemViewIntro)).setOnClickListener(this);
    }

    private final void h() {
        ListItemDialogFragment.v0.a(com.niming.weipa.utils.j.a("系统头像", "本地上传")).b(new j()).show(getSupportFragmentManager(), "showTypeDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        e.C0282e eVar = new e.C0282e();
        eVar.a(new k());
        eVar.a().show(getSupportFragmentManager(), "select_picture_dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        new ChooseAvatarDialogFragment.d().a().a(new l()).c(this.activity);
    }

    private final void k() {
        e.C0282e eVar = new e.C0282e();
        eVar.a(375, 160, 750, 320);
        eVar.a(new m());
        eVar.a().show(getSupportFragmentManager(), "showSelectTopBgDialog");
    }

    public View a(int i2) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.o0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_edit_personal2;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.titleView), "编辑个人资料");
        g();
        Activity activity = this.activity;
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        com.niming.weipa.c.a.a(activity, userInfo2.getAvatar(), (ImageView) a(R.id.ivAvatar));
        Activity activity2 = this.activity;
        UserInfo2 userInfo22 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        com.niming.weipa.c.a.b(activity2, userInfo22.getCover(), (ImageView) a(R.id.ivHomeBg));
    }

    @Override // com.niming.weipa.utils.x, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        x.a.a(this, view);
    }

    @Override // com.niming.weipa.utils.x
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case com.wechat.zeroone_twenty_five_0125.R.id.itemViewIntro /* 2131296659 */:
                Activity activity = this.activity;
                UserInfo2 userInfo2 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                EditIntroActivity.a(activity, userInfo2.getIntro());
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.itemViewName /* 2131296660 */:
                Activity activity2 = this.activity;
                UserInfo2 userInfo22 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                EditNicknameActivity.a(activity2, userInfo22.getNick());
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.llAvatarContainer /* 2131296838 */:
                h();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.llHomeBgContainer /* 2131296857 */:
                UserInfo2 userInfo23 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
                if (Intrinsics.areEqual(userInfo23.getIs_vip(), "y")) {
                    k();
                    return;
                } else {
                    d("购买会员后即可修改 \n主页背景");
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
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(String str) {
        AlterDialogFragment b2 = AlterDialogFragment.z0.a(str, "开通VIP", "取消").b(new i());
        androidx.fragment.app.g supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Intrinsics.throwNpe();
        }
        b2.show(supportFragmentManager, "AlterDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(String str) {
        com.niming.weipa.e.c.b().r(str, new n());
    }

    public final void c() {
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        ((ItemView) a(R.id.itemViewName)).setRightText(userInfo2.getNick());
        UserInfo2 userInfo22 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        String intro = userInfo22.getIntro();
        Intrinsics.checkExpressionValueIsNotNull(intro, "userInfo2.intro");
        if (intro.length() == 0) {
            ((ItemView) a(R.id.itemViewIntro)).setRightTextHint("填写个人简介，让更多人关注你");
            return;
        }
        UserInfo2 userInfo23 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
        ((ItemView) a(R.id.itemViewIntro)).setRightText(userInfo23.getIntro());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        u.a(((BaseActivity) this).TAG, "avatar " + str);
        String str2 = l0.g() + File.separator + "compress";
        a0.b(str2);
        top.zibin.luban.f.d(this).b(str).a(100).a(true).c(str2).a(c.f8495a).a(new d()).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(File file) {
        u.a("avatarUpload", "avatarUpload  = " + file.getPath());
        com.niming.weipa.e.c.b().a(file, "avatar", (com.niming.weipa.e.a) new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        String str2 = l0.g() + File.separator + "compressTopBg";
        a0.b(str2);
        top.zibin.luban.f.d(this).b(str).a(tv.danmaku.ijk.media.player.h.i).c(str2).a(true).a(e.f8497a).a(new f()).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        com.niming.weipa.e.c.b().h(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(File file) {
        u.a("avatarUpload", "avatarUpload  = " + file.getPath());
        com.niming.weipa.e.c.b().a(file, "personTopBg", (com.niming.weipa.e.a) new h());
    }
}
