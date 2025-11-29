package com.niming.weipa.p298ui.edit_info;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.C1918ak;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.lzy.okgo.model.Progress;
import com.monter.changeavaterview.SelectPictureBottomDialog;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.NicknameBus;
import com.niming.weipa.model.ProfileIntroBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.L;
import com.wechat.gogogo_0423.R;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

/* compiled from: EditPersonalActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0002J\b\u0010\u001f\u001a\u00020\u000eH\u0016J\b\u0010 \u001a\u00020\u0018H\u0016J\u0012\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020)H\u0007J\b\u0010*\u001a\u00020\u0018H\u0002J\b\u0010+\u001a\u00020\u0018H\u0002J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020\u001dH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, m3940d2 = {"Lcom/niming/weipa/ui/edit_info/EditPersonalActivity;", "Lcom/niming/weipa/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "()V", "currentUserInfo", "Lcom/niming/weipa/model/UserInfo2;", "flCameraContainer", "Landroid/widget/FrameLayout;", "ivPortrait", "Landroid/widget/ImageView;", "llEditNicknameContainer", "Landroid/widget/LinearLayout;", "llIntroContainer", "sex", "", "titleEditPersonal", "Lcom/niming/framework/widget/TitleView;", "tvBirthday", "Landroid/widget/TextView;", "tvClickChangePortrait", "tvIntro", "tvNickname", "tvSex", "avatarUpload", "", "avatar", "Ljava/io/File;", "compressAvatar", FileDownloadModel.f27543e, "", "getMyUserInfo", "getViewRes", "init", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onClick", "v", "Landroid/view/View;", "onMessageEvent", NotificationCompat.f4165ai, "Lcom/niming/weipa/model/RefreshEvent;", "showSelectPictureDialog", "showSelectPictureDialog2", "userUpdateAvatar", Progress.FILE_PATH, "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity */
/* loaded from: classes2.dex */
public final class EditPersonalActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public static final C5365a f29588a = new C5365a(null);

    /* renamed from: b */
    private TitleView f29589b;

    /* renamed from: c */
    private ImageView f29590c;

    /* renamed from: d */
    private TextView f29591d;

    /* renamed from: e */
    private LinearLayout f29592e;

    /* renamed from: f */
    private FrameLayout f29593f;

    /* renamed from: g */
    private LinearLayout f29594g;

    /* renamed from: h */
    private TextView f29595h;

    /* renamed from: i */
    private TextView f29596i;

    /* renamed from: j */
    private TextView f29597j;

    /* renamed from: k */
    private TextView f29598k;

    /* renamed from: l */
    private int f29599l;

    /* renamed from: m */
    private UserInfo2 f29600m;

    /* renamed from: n */
    private HashMap f29601n;

    /* renamed from: a */
    public View m10839a(int i) {
        if (this.f29601n == null) {
            this.f29601n = new HashMap();
        }
        View view = (View) this.f29601n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29601n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m10840a() {
        HashMap hashMap = this.f29601n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_edit_personal;
    }

    /* renamed from: d */
    public static final /* synthetic */ ImageView m10823d(EditPersonalActivity editPersonalActivity) {
        ImageView imageView = editPersonalActivity.f29590c;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPortrait");
        }
        return imageView;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void init() {
        super.init();
        this.f29600m = (UserInfo2) getIntent().getSerializableExtra("userInfoModel");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        String str;
        super.initView(bundle);
        View findViewById = findViewById(R.id.titleEditPersonal);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.titleEditPersonal)");
        this.f29589b = (TitleView) findViewById;
        View findViewById2 = findViewById(R.id.ivPortrait);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.ivPortrait)");
        this.f29590c = (ImageView) findViewById2;
        View findViewById3 = findViewById(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.tvNickname)");
        this.f29591d = (TextView) findViewById3;
        View findViewById4 = findViewById(R.id.llEditNicknameContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.llEditNicknameContainer)");
        this.f29592e = (LinearLayout) findViewById4;
        View findViewById5 = findViewById(R.id.flCameraContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "findViewById(R.id.flCameraContainer)");
        this.f29593f = (FrameLayout) findViewById5;
        View findViewById6 = findViewById(R.id.llIntroContainer);
        Intrinsics.checkExpressionValueIsNotNull(findViewById6, "findViewById(R.id.llIntroContainer)");
        this.f29594g = (LinearLayout) findViewById6;
        View findViewById7 = findViewById(R.id.tvIntro);
        Intrinsics.checkExpressionValueIsNotNull(findViewById7, "findViewById(R.id.tvIntro)");
        this.f29595h = (TextView) findViewById7;
        View findViewById8 = findViewById(R.id.tvClickChangePortrait);
        Intrinsics.checkExpressionValueIsNotNull(findViewById8, "findViewById(R.id.tvClickChangePortrait)");
        this.f29598k = (TextView) findViewById8;
        FrameLayout frameLayout = this.f29593f;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flCameraContainer");
        }
        EditPersonalActivity editPersonalActivity = this;
        frameLayout.setOnClickListener(editPersonalActivity);
        LinearLayout linearLayout = this.f29592e;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llEditNicknameContainer");
        }
        linearLayout.setOnClickListener(editPersonalActivity);
        TextView textView = this.f29598k;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvClickChangePortrait");
        }
        textView.setOnClickListener(editPersonalActivity);
        LinearLayout linearLayout2 = this.f29594g;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llIntroContainer");
        }
        linearLayout2.setOnClickListener(editPersonalActivity);
        TitleView titleView = this.f29589b;
        if (titleView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleEditPersonal");
        }
        initTitle(titleView, "編輯個人資料");
        UserInfo2 userInfo2 = this.f29600m;
        if (userInfo2 == null) {
            Intrinsics.throwNpe();
        }
        if (TextUtils.isEmpty(userInfo2.getNick())) {
            str = this.activity.getString(R.string.anonymous_user);
        } else {
            UserInfo2 userInfo22 = this.f29600m;
            if (userInfo22 == null) {
                Intrinsics.throwNpe();
            }
            str = userInfo22.getNick();
        }
        TextView textView2 = this.f29591d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
        }
        textView2.setText(str);
        Activity activity = this.activity;
        UserInfo2 userInfo23 = this.f29600m;
        String str2 = null;
        String avatar = userInfo23 != null ? userInfo23.getAvatar() : null;
        ImageView imageView = this.f29590c;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPortrait");
        }
        ImageLoaderUtils.m11498f(activity, avatar, imageView);
        TextView textView3 = this.f29595h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvIntro");
        }
        UserInfo2 userInfo24 = this.f29600m;
        if (userInfo24 != null) {
            str2 = userInfo24.getIntro();
        }
        textView3.setText(str2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        int id = v.getId();
        if (id != R.id.flCameraContainer) {
            if (id == R.id.llEditNicknameContainer) {
                Activity activity = this.activity;
                TextView textView = this.f29591d;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
                }
                EditNicknameActivity.m10845a(activity, textView.getText().toString());
                return;
            } else if (id == R.id.llIntroContainer) {
                Activity activity2 = this.activity;
                TextView textView2 = this.f29595h;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvIntro");
                }
                EditIntroActivity.m10852a(activity2, textView2.getText().toString());
                return;
            } else if (id != R.id.tvClickChangePortrait) {
                return;
            }
        }
        m10830b();
    }

    /* renamed from: b */
    private final void m10830b() {
        new ChooseAvatarDialogFragment.C6490a().m6817a().m6824a(new C5371g()).m6826a(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "clickSubmit"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity$g */
    /* loaded from: classes2.dex */
    public static final class C5371g implements ChooseAvatarDialogFragment.AbstractC6491b {
        C5371g() {
        }

        @Override // com.niming.weipa.p298ui.welfare_cards.dialog_fragment.ChooseAvatarDialogFragment.AbstractC6491b
        /* renamed from: a */
        public final void mo6809a(int i) {
            EditPersonalActivity.this.m10827b(String.valueOf(i + 1));
        }
    }

    /* compiled from: EditPersonalActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "onSelectPicture"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity$f */
    /* loaded from: classes2.dex */
    static final class C5370f implements SelectPictureBottomDialog.AbstractC5051b {
        C5370f() {
        }

        @Override // com.monter.changeavaterview.SelectPictureBottomDialog.AbstractC5051b
        /* renamed from: a */
        public final void mo7562a(Uri uri) {
            EditPersonalActivity editPersonalActivity = EditPersonalActivity.this;
            Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
            editPersonalActivity.m10831a(uri.getPath());
        }
    }

    /* renamed from: c */
    private final void m10826c() {
        SelectPictureBottomDialog.C5050a aVar = new SelectPictureBottomDialog.C5050a();
        aVar.m12472a(new C5370f());
        aVar.m12474a().show(getSupportFragmentManager(), "select_picture_dialog");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m10838a(@NotNull RefreshEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        int code = event.getCode();
        if (18 == code) {
            Object data = event.getData();
            if (data != null) {
                NicknameBus nicknameBus = (NicknameBus) data;
                TextView textView = this.f29591d;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
                }
                textView.setText(nicknameBus.getNickname());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.NicknameBus");
        } else if (19 == code) {
            Object data2 = event.getData();
            if (data2 != null) {
                ProfileIntroBus profileIntroBus = (ProfileIntroBus) data2;
                TextView textView2 = this.f29595h;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvIntro");
                }
                textView2.setText(profileIntroBus.getIntro());
                UserInfo2 userInfo2 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                userInfo2.setIntro(profileIntroBus.getIntro());
                ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, getUserInfo2());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.ProfileIntroBus");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10831a(String str) {
        L.m6439a(this.TAG, "avatar " + str);
        String str2 = C1918ak.m30650w() + File.separator + "compress";
        FileUtils.m28815e(str2);
        Luban.m480a(this).m462a(str).m453b(100).m452b(str2).m460a(C5367c.f29603a).m457a(new C5368d()).m466a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EditPersonalActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", FileDownloadModel.f27543e, "", "kotlin.jvm.PlatformType", "apply"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5367c implements CompressionPredicate {

        /* renamed from: a */
        public static final C5367c f29603a = new C5367c();

        C5367c() {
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

    /* compiled from: EditPersonalActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity$compressAvatar$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5368d implements OnCompressListener {
        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo441a() {
        }

        C5368d() {
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo440a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            EditPersonalActivity.this.m10832a(file);
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo439a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            LogUtils.m31414b("niming", "===压缩失败" + e.getLocalizedMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10832a(File file) {
        L.m6439a("avatarUpload", "avatarUpload  = " + file.getPath());
        HttpHelper2.m11293a().m11275a(file, "avatar", (AbsHttpCallback) new C5366b());
    }

    /* compiled from: EditPersonalActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity$avatarUpload$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5366b extends AbsHttpCallback {
        C5366b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String resultStr = result.getResultStr("file_name");
                String file_path = result.getResultStr("file_path");
                EditPersonalActivity editPersonalActivity = EditPersonalActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(file_path, "file_path");
                editPersonalActivity.m10827b(file_path);
                String str = EditPersonalActivity.this.TAG;
                L.m6439a(str, "file_name = " + resultStr + " ;file_path = " + file_path);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: EditPersonalActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity$userUpdateAvatar$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity$h */
    /* loaded from: classes2.dex */
    public static final class C5372h extends AbsHttpCallback {
        C5372h() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FireBaseUtil.m6459a().m6453b("编辑资料-更改头像");
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
            EditPersonalActivity.this.m10824d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m10827b(String str) {
        HttpHelper2.m11293a().m11210f(str, new C5372h());
    }

    /* compiled from: EditPersonalActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/edit_info/EditPersonalActivity$getMyUserInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5369e extends AbsHttpCallback {
        C5369e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                UserInfo2 userInfo2 = (UserInfo2) JSONUtil.m12169a(result.getData(), UserInfo2.class);
                ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, userInfo2);
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                ImageLoaderUtils.m11498f(EditPersonalActivity.this.activity, userInfo2.getAvatar(), EditPersonalActivity.m10823d(EditPersonalActivity.this));
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m10824d() {
        HttpHelper2.m11293a().m11282a(new C5369e());
    }

    /* compiled from: EditPersonalActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/edit_info/EditPersonalActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "userInfoModel", "Lcom/niming/weipa/model/UserInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.edit_info.EditPersonalActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5365a {
        private C5365a() {
        }

        public /* synthetic */ C5365a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10822a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, EditPersonalActivity.class));
        }

        /* renamed from: a */
        public final void m10821a(@NotNull Context context, @NotNull UserInfo2 userInfoModel) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(userInfoModel, "userInfoModel");
            Intent intent = new Intent(context, EditPersonalActivity.class);
            intent.putExtra("userInfoModel", userInfoModel);
            context.startActivity(intent);
        }
    }
}
