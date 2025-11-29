package com.niming.weipa.p298ui.publish;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.util.C1708j;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.model.entity.impl.VideoMedia;
import com.bilibili.boxing_impl.p137ui.BoxingActivity;
import com.blankj.utilcode.util.C1918ak;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.base.ProgressRequestBody;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AddLadyModel;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.LoufenModel2;
import com.niming.weipa.model.PostImage;
import com.niming.weipa.model.PublishFloorModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.AbsNoEHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter;
import com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickView;
import com.niming.weipa.p298ui.focus_on.activity.ChooseLouFenAddressActivity;
import com.niming.weipa.p298ui.profile.activity.MyDateActivity;
import com.niming.weipa.p298ui.publish.OrderSuccessActivity;
import com.niming.weipa.p298ui.publish.PlayVideoActivity;
import com.niming.weipa.p298ui.publish.PublishPaDateActivity;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CBoxingViewActivity;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
import java.io.File;
import java.io.Serializable;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

/* compiled from: AddLadyActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 E2\u00020\u0001:\u0001EB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0012\u0010(\u001a\u00020'2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\u000e\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020+J\u001c\u0010,\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000-J\b\u00101\u001a\u00020\u0010H\u0016J\b\u00102\u001a\u00020'H\u0002J\b\u00103\u001a\u00020'H\u0002J\b\u00104\u001a\u00020'H\u0002J\u0012\u00105\u001a\u00020'2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u0010\u00108\u001a\u00020'2\u0006\u00109\u001a\u00020:H\u0002J\"\u0010;\u001a\u00020'2\u0006\u0010<\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00102\b\u00109\u001a\u0004\u0018\u00010>H\u0014J\b\u0010?\u001a\u00020'H\u0016J\b\u0010@\u001a\u00020'H\u0002J\b\u0010A\u001a\u00020'H\u0002J\u0016\u0010A\u001a\u00020'2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000-H\u0002J\b\u0010B\u001a\u00020'H\u0002J\u0010\u0010B\u001a\u00020'2\u0006\u0010C\u001a\u00020\nH\u0002J\b\u0010D\u001a\u00020'H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u000eR\u001a\u0010\"\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u000eR\u000e\u0010%\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/AddLadyActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "addLadyModel", "Lcom/niming/weipa/model/AddLadyModel;", "getAddLadyModel", "()Lcom/niming/weipa/model/AddLadyModel;", "setAddLadyModel", "(Lcom/niming/weipa/model/AddLadyModel;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "errorTemp", "", "floorHttpResult", "Lcom/niming/weipa/net/AbsHttpCallback;", "getFloorHttpResult", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setFloorHttpResult", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "handler", "Landroid/os/Handler;", "imagesLoaded", "isUpdateFloor", "", "()Z", "setUpdateFloor", "(Z)V", "province", "getProvince", "setProvince", "searchTypeJson", "getSearchTypeJson", "setSearchTypeJson", "successTemp", "checkData", "", "floorPublish", "getNoMoreThanTwoDigits", "number", "", "getPostImages", "", "Lcom/niming/weipa/model/PostImage;", "photoInfos", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "getViewRes", "initListener", "initRvMMImages", "initRvMMVideo", "initView", "savedInstanceState", "Landroid/os/Bundle;", "intentSuccessActivity", "data", "Lcom/niming/weipa/model/PublishFloorModel;", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onBackPressed", "resumeData", "uploadImage", "uploadVideo", "videoUri", "yuepaShopMMCity", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.publish.AddLadyActivity */
/* loaded from: classes2.dex */
public final class AddLadyActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f31676a = 11;

    /* renamed from: b */
    public static final int f31677b = 333;

    /* renamed from: c */
    public static final C6171a f31678c = new C6171a(null);

    /* renamed from: n */
    private static final int f31679n = 2;

    /* renamed from: o */
    private static final int f31680o = 3;

    /* renamed from: p */
    private static final int f31681p = 4;

    /* renamed from: q */
    private static final int f31682q = 5;

    /* renamed from: r */
    private static final int f31683r = 1;

    /* renamed from: s */
    private static final int f31684s = 2;

    /* renamed from: t */
    private static final int f31685t = 3;

    /* renamed from: u */
    private static final int f31686u = 4;

    /* renamed from: d */
    private boolean f31687d;
    @Nullable

    /* renamed from: h */
    private AddLadyModel f31691h;

    /* renamed from: i */
    private int f31692i;

    /* renamed from: j */
    private int f31693j;

    /* renamed from: v */
    private HashMap f31697v;
    @NotNull

    /* renamed from: e */
    private String f31688e = "";
    @NotNull

    /* renamed from: f */
    private String f31689f = "";
    @NotNull

    /* renamed from: g */
    private String f31690g = "";

    /* renamed from: k */
    private String f31694k = "";

    /* renamed from: l */
    private final Handler f31695l = new Handler(new C6173c());
    @NotNull

    /* renamed from: m */
    private AbsHttpCallback f31696m = new C6172b();

    @JvmStatic
    /* renamed from: a */
    public static final void m7800a(@NotNull Activity activity, @Nullable AddLadyModel addLadyModel, boolean z) {
        f31678c.m7761a(activity, addLadyModel, z);
    }

    /* renamed from: a */
    public View m7801a(int i) {
        if (this.f31697v == null) {
            this.f31697v = new HashMap();
        }
        View view = (View) this.f31697v.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31697v.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: g */
    public void m7772g() {
        HashMap hashMap = this.f31697v;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_add_lady;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$d */
    /* loaded from: classes2.dex */
    public static final class C6174d extends Lambda implements Function1<TextView, Unit> {
        C6174d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7759a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7759a(TextView textView) {
            if (TextUtils.isEmpty(AddLadyActivity.this.m7788b())) {
                AddLadyActivity.this.m7762o();
                ToastUtils.m30052a("等待地区加载", new Object[0]);
                return;
            }
            ChooseLouFenAddressActivity.C5504a aVar = ChooseLouFenAddressActivity.f29928a;
            Activity activity = AddLadyActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            ChooseLouFenAddressActivity.C5504a.m10399a(aVar, activity, AddLadyActivity.this.m7788b(), false, false, 4, null);
        }
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/app/Activity;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$j */
    /* loaded from: classes2.dex */
    static final class C6180j extends Lambda implements Function1<Activity, Unit> {

        /* renamed from: a */
        public static final C6180j f31705a = new C6180j();

        C6180j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Activity activity) {
            m7758a(activity);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7758a(@NotNull Activity it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            PublishPaDateActivity.C6210a.m7640a(PublishPaDateActivity.f31749c, it, null, false, false, 14, null);
            it.finish();
        }
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/app/Activity;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$k */
    /* loaded from: classes2.dex */
    static final class C6181k extends Lambda implements Function1<Activity, Unit> {

        /* renamed from: a */
        public static final C6181k f31706a = new C6181k();

        C6181k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Activity activity) {
            m7757a(activity);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7757a(@NotNull Activity it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyDateActivity.f31255a.m8434a(it);
            it.finish();
        }
    }

    /* renamed from: a */
    public final void m7789a(boolean z) {
        this.f31687d = z;
    }

    /* renamed from: a */
    public final boolean m7803a() {
        return this.f31687d;
    }

    /* renamed from: a */
    public final void m7791a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31688e = str;
    }

    @NotNull
    /* renamed from: b */
    public final String m7788b() {
        return this.f31688e;
    }

    /* renamed from: b */
    public final void m7784b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31689f = str;
    }

    @NotNull
    /* renamed from: c */
    public final String m7782c() {
        return this.f31689f;
    }

    /* renamed from: c */
    public final void m7780c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31690g = str;
    }

    @NotNull
    /* renamed from: d */
    public final String m7779d() {
        return this.f31690g;
    }

    /* renamed from: a */
    public final void m7798a(@Nullable AddLadyModel addLadyModel) {
        this.f31691h = addLadyModel;
    }

    @Nullable
    /* renamed from: e */
    public final AddLadyModel m7776e() {
        return this.f31691h;
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/AddLadyActivity$Companion;", "", "()V", "ADD_LADY_REQUEST_CODE", "", "ADD_LADY_RESULT_CODE", "MSG_WHAT_UPLOAD_IMAGES_FAILED", "MSG_WHAT_UPLOAD_IMAGES_SUCCESS", "MSG_WHAT_UPLOAD_VIDEO_FAILED", "MSG_WHAT_UPLOAD_VIDEO_PROGRESS", "REQUEST_CODE", "REQUEST_VIEW_PICTURE", "REQUEST_VIEW_VIDEO", "REQUEST_VIEW_VIDEO_AGAIN", TtmlNode.f19458L, "", "activity", "Landroid/app/Activity;", "addLadyModel", "Lcom/niming/weipa/model/AddLadyModel;", "isUpdateFloor", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6171a {
        private C6171a() {
        }

        public /* synthetic */ C6171a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public static /* synthetic */ void m7760a(C6171a aVar, Activity activity, AddLadyModel addLadyModel, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                addLadyModel = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            aVar.m7761a(activity, addLadyModel, z);
        }

        @JvmStatic
        /* renamed from: a */
        public final void m7761a(@NotNull Activity activity, @Nullable AddLadyModel addLadyModel, boolean z) {
            Intrinsics.checkParameterIsNotNull(activity, "activity");
            Intent intent = new Intent(activity, AddLadyActivity.class);
            intent.putExtra("isUpdateFloor", z);
            if (addLadyModel != null) {
                intent.putExtra("addLadyModel", addLadyModel);
            }
            activity.startActivityForResult(intent, 11);
        }
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "msg", "Landroid/os/Message;", "kotlin.jvm.PlatformType", "handleMessage"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$c */
    /* loaded from: classes2.dex */
    static final class C6173c implements Handler.Callback {
        C6173c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            switch (message.what) {
                case 2:
                    Object obj = message.obj;
                    if (obj != null) {
                        String str = (String) obj;
                        AddLadyActivity.this.showDialog("2/3\n图片上传完成");
                        AddLadyModel e = AddLadyActivity.this.m7776e();
                        if (e != null) {
                            e.setImages(str);
                        }
                        AddLadyActivity.this.showDialog("3/3\n正在发布...");
                        AddLadyActivity addLadyActivity = AddLadyActivity.this;
                        addLadyActivity.m7787b(addLadyActivity.m7776e());
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
                case 3:
                    ToastUtils.m30045b("图片上传失败", new Object[0]);
                    AddLadyActivity.this.dismissDialog();
                    break;
                case 4:
                    Object obj2 = message.obj;
                    if (obj2 != null) {
                        String a = AddLadyActivity.this.m7802a(((Float) obj2).floatValue() * 100);
                        AddLadyActivity addLadyActivity2 = AddLadyActivity.this;
                        addLadyActivity2.showDialog("1/3\n上传进度" + a + '%');
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                    }
                case 5:
                    Object obj3 = message.obj;
                    if (obj3 != null) {
                        AddLadyActivity.this.dismissDialog();
                        ToastUtils.m30052a((String) obj3, new Object[0]);
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
            }
            return false;
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        AddLadyModel addLadyModel;
        String str;
        String str2;
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("addLadyModel");
        this.f31687d = getIntent().getBooleanExtra("isUpdateFloor", false);
        if (serializableExtra != null) {
            addLadyModel = (AddLadyModel) serializableExtra;
        } else {
            addLadyModel = new AddLadyModel();
        }
        this.f31691h = addLadyModel;
        m7768i();
        m7767j();
        m7766k();
        m7762o();
        if (this.f31687d) {
            m7770h();
            str = "更新";
            str2 = "更新MM资料";
        } else {
            str = "发布";
            str2 = "添加MM资料";
        }
        initTitle((TitleView) m7801a(C5205R.C5207id.titleView), str2);
        ((TitleView) m7801a(C5205R.C5207id.titleView)).m11731b(R.drawable.icon_white_arrow_left, new View$OnClickListenerC6178h());
        ((TitleView) m7801a(C5205R.C5207id.titleView)).m11733a(str, new View$OnClickListenerC6179i());
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$h */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6178h implements View.OnClickListener {
        View$OnClickListenerC6178h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AddLadyActivity.this.onBackPressed();
        }
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$i */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6179i implements View.OnClickListener {
        View$OnClickListenerC6179i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AddLadyActivity.this.m7765l();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AlterDialogFragment.f29350e.m11122a("取消发布，不会保存当前编辑的内容", "继续发布", "取消").m11137b(new C6182l()).show(getSupportFragmentManager(), "AlterDialogFragment");
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/publish/AddLadyActivity$onBackPressed$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$l */
    /* loaded from: classes2.dex */
    public static final class C6182l implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
        }

        C6182l() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
            AddLadyActivity.this.finish();
        }
    }

    /* renamed from: h */
    private final void m7770h() {
        String images;
        String title;
        String title2;
        EditText editText = (EditText) m7801a(C5205R.C5207id.etMMIntro);
        AddLadyModel addLadyModel = this.f31691h;
        List<String> list = null;
        editText.setText(addLadyModel != null ? addLadyModel.getTitle() : null);
        AddLadyModel addLadyModel2 = this.f31691h;
        if (!(addLadyModel2 == null || (title2 = addLadyModel2.getTitle()) == null)) {
            ((EditText) m7801a(C5205R.C5207id.etMMIntro)).setSelection(title2.length());
        }
        TextView tvMMIntro = (TextView) m7801a(C5205R.C5207id.tvMMIntro);
        Intrinsics.checkExpressionValueIsNotNull(tvMMIntro, "tvMMIntro");
        StringBuilder sb = new StringBuilder();
        sb.append("MM简介*(");
        AddLadyModel addLadyModel3 = this.f31691h;
        sb.append((addLadyModel3 == null || (title = addLadyModel3.getTitle()) == null) ? null : Integer.valueOf(title.length()));
        sb.append("/30)");
        tvMMIntro.setText(sb.toString());
        String[] strArr = new String[2];
        AddLadyModel addLadyModel4 = this.f31691h;
        strArr[0] = addLadyModel4 != null ? addLadyModel4.getProvince() : null;
        AddLadyModel addLadyModel5 = this.f31691h;
        boolean z = true;
        strArr[1] = addLadyModel5 != null ? addLadyModel5.getCity() : null;
        ArrayList a = CommonExt.m6539a(strArr);
        AddLadyModel addLadyModel6 = this.f31691h;
        this.f31690g = String.valueOf(addLadyModel6 != null ? addLadyModel6.getCity() : null);
        AddLadyModel addLadyModel7 = this.f31691h;
        this.f31689f = String.valueOf(addLadyModel7 != null ? addLadyModel7.getProvince() : null);
        TextView tvAddressDetail = (TextView) m7801a(C5205R.C5207id.tvAddressDetail);
        Intrinsics.checkExpressionValueIsNotNull(tvAddressDetail, "tvAddressDetail");
        tvAddressDetail.setText(CollectionsKt.joinToString$default(a, "·", null, null, 0, null, null, 62, null));
        SwitchCompat scIsRecommend = (SwitchCompat) m7801a(C5205R.C5207id.scIsRecommend);
        Intrinsics.checkExpressionValueIsNotNull(scIsRecommend, "scIsRecommend");
        AddLadyModel addLadyModel8 = this.f31691h;
        if (addLadyModel8 == null || addLadyModel8.getIs_top() != 1) {
            z = false;
        }
        scIsRecommend.setChecked(z);
        AddLadyModel addLadyModel9 = this.f31691h;
        if (!TextUtils.isEmpty(addLadyModel9 != null ? addLadyModel9.getVideo() : null)) {
            ArrayList a2 = CommonExt.m6539a(new BaseMedia[0]);
            AddLadyModel addLadyModel10 = this.f31691h;
            a2.add(new VideoMedia.C1818a("", addLadyModel10 != null ? addLadyModel10.getVideo() : null).m31773a());
            ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMVideo)).setData(a2);
        }
        AddLadyModel addLadyModel11 = this.f31691h;
        if (!TextUtils.isEmpty(addLadyModel11 != null ? addLadyModel11.getImages() : null)) {
            ArrayList a3 = CommonExt.m6539a(new BaseMedia[0]);
            AddLadyModel addLadyModel12 = this.f31691h;
            if (!(addLadyModel12 == null || (images = addLadyModel12.getImages()) == null)) {
                list = StringsKt.split$default((CharSequence) images, new String[]{","}, false, 0, 6, (Object) null);
            }
            if (list != null) {
                for (String str : list) {
                    a3.add(new ImageMedia.C1816a("", str).m31790a());
                }
            }
            ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMImages)).setData(a3);
        }
    }

    /* renamed from: i */
    private final void m7768i() {
        C6545i.m6557a((TextView) m7801a(C5205R.C5207id.tvAddress), 0L, new C6174d(), 1, null);
        ((EditText) m7801a(C5205R.C5207id.etMMIntro)).addTextChangedListener(new C6175e());
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, m3940d2 = {"com/niming/weipa/ui/publish/AddLadyActivity$initListener$2", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.f19458L, "", "count", "after", "onTextChanged", "before", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$e */
    /* loaded from: classes2.dex */
    public static final class C6175e implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        C6175e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable editable) {
            TextView tvMMIntro = (TextView) AddLadyActivity.this.m7801a(C5205R.C5207id.tvMMIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvMMIntro, "tvMMIntro");
            tvMMIntro.setText("MM简介*(" + String.valueOf(editable).length() + "/30)");
        }
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/publish/AddLadyActivity$initRvMMVideo$1", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "clickAdd", "", "clickCell", "data", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$g */
    /* loaded from: classes2.dex */
    public static final class C6177g implements FeedbackImagePickAdapter.AbstractC5441a {
        C6177g() {
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter.AbstractC5441a
        /* renamed from: a */
        public void mo7633a() {
            AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
            Intrinsics.checkExpressionValueIsNotNull(authLoginDeviceModel, "authLoginDeviceModel");
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule, "authLoginDeviceModel.config.rule");
            rule.getFloor_upload_limit();
            Boxing.m31905a(new BoxingConfig(BoxingConfig.Mode.VIDEO).m31823j(R.drawable.ic_boxing_play)).m31914a(AddLadyActivity.this.activity, BoxingActivity.class).m31918a(AddLadyActivity.this.activity, 3);
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter.AbstractC5441a
        /* renamed from: a */
        public void mo7632a(@Nullable BaseMedia baseMedia, int i) {
            String path;
            if (!(baseMedia == null || (path = baseMedia.getPath()) == null)) {
                Integer.valueOf(StringsKt.lastIndexOf$default((CharSequence) path, "/", 0, false, 6, (Object) null));
            }
            VideoInfo2 videoInfo2 = new VideoInfo2();
            videoInfo2.setId(0);
            videoInfo2.setTitle("");
            String str = null;
            videoInfo2.setMu(baseMedia != null ? baseMedia.getPath() : null);
            if (baseMedia != null) {
                str = baseMedia.getPath();
            }
            videoInfo2.setSmu(str);
            videoInfo2.setDuration(0);
            videoInfo2.setCover("");
            PlayVideoActivity.C6209a aVar = PlayVideoActivity.f31745c;
            Activity activity = AddLadyActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m7694a(activity, videoInfo2);
        }
    }

    /* renamed from: j */
    private final void m7767j() {
        ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMVideo)).setFeedbackImagePickAdapterListener(new C6177g());
        ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMVideo)).setMaxCount(1);
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/publish/AddLadyActivity$initRvMMImages$1", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "clickAdd", "", "clickCell", "data", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$f */
    /* loaded from: classes2.dex */
    public static final class C6176f implements FeedbackImagePickAdapter.AbstractC5441a {
        C6176f() {
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter.AbstractC5441a
        /* renamed from: a */
        public void mo7633a() {
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            int a = ((FeedbackImagePickView) AddLadyActivity.this.m7801a(C5205R.C5207id.rvMMImages)).getAdapter().m10695a() - ((FeedbackImagePickView) AddLadyActivity.this.m7801a(C5205R.C5207id.rvMMImages)).getAdapter().getData().size();
            if (a > 0) {
                boxingConfig.m31833e(a).m31831f(R.drawable.icon_img_placeholder).m31825i(R.drawable.icon_img_placeholder);
                Boxing.m31905a(boxingConfig).m31914a(AddLadyActivity.this.activity, BoxingActivity.class).m31918a(AddLadyActivity.this.activity, 1);
            }
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter.AbstractC5441a
        /* renamed from: a */
        public void mo7632a(@Nullable BaseMedia baseMedia, int i) {
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            boxingConfig.m31843a(BoxingConfig.ViewMode.PRE_EDIT).m31833e(((FeedbackImagePickView) AddLadyActivity.this.m7801a(C5205R.C5207id.rvMMImages)).getAdapter().m10695a());
            Boxing a = Boxing.m31905a(boxingConfig);
            Activity activity = AddLadyActivity.this.activity;
            List<BaseMedia> data = ((FeedbackImagePickView) AddLadyActivity.this.m7801a(C5205R.C5207id.rvMMImages)).getAdapter().getData();
            if (data != null) {
                a.m31912a(activity, CBoxingViewActivity.class, (ArrayList) data, i).m31918a(AddLadyActivity.this.activity, 2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<out com.bilibili.boxing.model.entity.BaseMedia?>");
        }
    }

    /* renamed from: k */
    private final void m7766k() {
        ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMImages)).setFeedbackImagePickAdapterListener(new C6176f());
        ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMImages)).setMaxCount(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final void m7765l() {
        EditText etMMIntro = (EditText) m7801a(C5205R.C5207id.etMMIntro);
        Intrinsics.checkExpressionValueIsNotNull(etMMIntro, "etMMIntro");
        String obj = etMMIntro.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            ToastUtils.m30052a("请输入MM简介呢", new Object[0]);
            return;
        }
        SwitchCompat scIsRecommend = (SwitchCompat) m7801a(C5205R.C5207id.scIsRecommend);
        Intrinsics.checkExpressionValueIsNotNull(scIsRecommend, "scIsRecommend");
        boolean isChecked = scIsRecommend.isChecked();
        if (TextUtils.isEmpty(this.f31689f)) {
            ToastUtils.m30052a("请选择省份呢", new Object[0]);
        } else if (TextUtils.isEmpty(this.f31690g)) {
            ToastUtils.m30052a("请选择城市呢", new Object[0]);
        } else {
            AddLadyModel addLadyModel = this.f31691h;
            if (addLadyModel != null) {
                addLadyModel.setTitle(obj);
            }
            AddLadyModel addLadyModel2 = this.f31691h;
            if (addLadyModel2 != null) {
                addLadyModel2.setIs_top(isChecked ? 1 : 0);
            }
            AddLadyModel addLadyModel3 = this.f31691h;
            if (addLadyModel3 != null) {
                addLadyModel3.setProvince(this.f31689f);
            }
            AddLadyModel addLadyModel4 = this.f31691h;
            if (addLadyModel4 != null) {
                addLadyModel4.setCity(this.f31690g);
            }
            m7764m();
        }
    }

    /* renamed from: m */
    private final void m7764m() {
        if (((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMVideo)).getAdapter().getData().size() == 0) {
            m7763n();
            return;
        }
        BaseMedia baseMedia = ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMVideo)).getAdapter().getData().get(0);
        Intrinsics.checkExpressionValueIsNotNull(baseMedia, "baseMedia");
        String path = baseMedia.getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "baseMedia.path");
        m7777d(path);
    }

    /* renamed from: d */
    private final void m7777d(String str) {
        File file = new File(str);
        if (!file.exists()) {
            m7763n();
            return;
        }
        showDialog("1/3\n上传视频中");
        HttpHelper2.m11293a().m11277a(file, "publish_video", new C6186o(), new C6187p());
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/publish/AddLadyActivity$uploadVideo$1", "Lcom/niming/weipa/net/AbsNoEHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$o */
    /* loaded from: classes2.dex */
    public static final class C6186o extends AbsNoEHttpCallback {
        C6186o() {
        }

        @Override // com.niming.weipa.p296d.AbsNoEHttpCallback
        /* renamed from: a */
        protected void mo7626a(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String resultStr = result.getResultStr("file_path");
                AddLadyModel e = AddLadyActivity.this.m7776e();
                if (e != null) {
                    e.setVideo(resultStr);
                }
                LogUtils.m31413b("uploadVideo  resultStr = " + resultStr);
                AddLadyActivity.this.m7763n();
            } else {
                Message obtainMessage = AddLadyActivity.this.f31695l.obtainMessage();
                obtainMessage.what = 5;
                obtainMessage.obj = result.getMessage();
                AddLadyActivity.this.f31695l.sendMessage(obtainMessage);
            }
            LogUtils.m31413b("uploadVideo onSuccess result = " + result.getData());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", NotificationCompat.f4168al, "Lcom/lzy/okgo/model/Progress;", "kotlin.jvm.PlatformType", "uploadProgress"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$p */
    /* loaded from: classes2.dex */
    public static final class C6187p implements ProgressRequestBody.AbstractC5028b {
        C6187p() {
        }

        @Override // com.lzy.okgo.request.base.ProgressRequestBody.AbstractC5028b
        /* renamed from: a */
        public final void mo6041a(Progress progress) {
            LogUtils.m31413b("uploadProgress progress = " + progress.currentSize + ",fraction = " + (progress.fraction * 100));
            Message obtainMessage = AddLadyActivity.this.f31695l.obtainMessage();
            obtainMessage.obj = Float.valueOf(progress.fraction);
            obtainMessage.what = 4;
            AddLadyActivity.this.f31695l.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public final void m7763n() {
        List<BaseMedia> item = ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMImages)).getAdapter().getData();
        if (item.size() == 0) {
            ToastUtils.m30052a("请选择图片", new Object[0]);
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(item, "item");
        m7783b(item);
    }

    /* renamed from: b */
    private final void m7783b(List<? extends BaseMedia> list) {
        List<PostImage> a = m7790a(list);
        showDialog("2/3\n上传图片中");
        this.f31692i = 0;
        this.f31693j = 0;
        this.f31694k = "";
        if (a == null) {
            Intrinsics.throwNpe();
        }
        int size = a.size();
        String str = C1918ak.m30650w() + File.separator + "compress";
        FileUtils.m28815e(str);
        for (int i = 0; i < size; i++) {
            PostImage postImage = a.get(i);
            if (this.f31687d) {
                String localPath = postImage.getLocalPath();
                Intrinsics.checkExpressionValueIsNotNull(localPath, "postImage.localPath");
                if (StringsKt.startsWith$default(localPath, "http", false, 2, (Object) null)) {
                    this.f31692i++;
                    if (this.f31692i + this.f31693j == size) {
                        this.f31694k = this.f31694k + postImage.getLocalPath();
                        Message obtainMessage = this.f31695l.obtainMessage();
                        obtainMessage.what = 2;
                        obtainMessage.obj = this.f31694k;
                        this.f31695l.sendMessage(obtainMessage);
                    } else {
                        this.f31694k += postImage.getLocalPath() + ",";
                    }
                }
            }
            Luban.m480a(this).m462a(postImage.getLocalPath()).m453b(100).m452b(str).m460a(C6183m.f31708a).m457a(new C6184n(postImage, size)).m466a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", FileDownloadModel.f27543e, "", "kotlin.jvm.PlatformType", "apply"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$m */
    /* loaded from: classes2.dex */
    public static final class C6183m implements CompressionPredicate {

        /* renamed from: a */
        public static final C6183m f31708a = new C6183m();

        C6183m() {
        }

        @Override // top.zibin.luban.CompressionPredicate
        /* renamed from: a */
        public final boolean mo484a(String str) {
            return !TextUtils.isEmpty(str) && new File(str).exists();
        }
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/publish/AddLadyActivity$uploadImage$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$n */
    /* loaded from: classes2.dex */
    public static final class C6184n implements OnCompressListener {

        /* renamed from: b */
        final /* synthetic */ PostImage f31710b;

        /* renamed from: c */
        final /* synthetic */ int f31711c;

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo441a() {
        }

        C6184n(PostImage postImage, int i) {
            this.f31710b = postImage;
            this.f31711c = i;
        }

        /* compiled from: AddLadyActivity.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/publish/AddLadyActivity$uploadImage$2$onSuccess$1", "Lcom/niming/weipa/net/AbsNoEHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$n$a */
        /* loaded from: classes2.dex */
        public static final class C6185a extends AbsNoEHttpCallback {
            C6185a() {
            }

            @Override // com.niming.weipa.p296d.AbsNoEHttpCallback
            /* renamed from: a */
            protected void mo7626a(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                if (result.isOk()) {
                    AddLadyActivity.this.f31692i++;
                    PostImage postImage = C6184n.this.f31710b;
                    String result2 = result.getResult();
                    Intrinsics.checkExpressionValueIsNotNull(result2, "result.result");
                    postImage.setUrl(new Regex("\"").replace(result2, ""));
                    AddLadyActivity.this.showDialog("2/3\n上传图片中" + AddLadyActivity.this.f31692i + '/' + C6184n.this.f31711c);
                    if (AddLadyActivity.this.f31692i + AddLadyActivity.this.f31693j == C6184n.this.f31711c) {
                        AddLadyActivity addLadyActivity = AddLadyActivity.this;
                        addLadyActivity.f31694k = addLadyActivity.f31694k + result.getResultStr("file_path");
                        Message obtainMessage = AddLadyActivity.this.f31695l.obtainMessage();
                        obtainMessage.what = 2;
                        obtainMessage.obj = AddLadyActivity.this.f31694k;
                        AddLadyActivity.this.f31695l.sendMessage(obtainMessage);
                        return;
                    }
                    AddLadyActivity.this.f31694k = AddLadyActivity.this.f31694k + result.getResultStr("file_path") + ",";
                    return;
                }
                AddLadyActivity.this.f31693j++;
                if (AddLadyActivity.this.f31692i + AddLadyActivity.this.f31693j == C6184n.this.f31711c) {
                    AddLadyActivity.this.f31695l.sendEmptyMessage(3);
                }
            }
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo440a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            HttpHelper2.m11293a().m11278a(file, "publish_image", new C6185a());
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo439a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            LogUtils.m31414b("niming", "===压缩失败" + e.getLocalizedMessage());
        }
    }

    @Nullable
    /* renamed from: a */
    public final List<PostImage> m7790a(@NotNull List<? extends BaseMedia> photoInfos) {
        Intrinsics.checkParameterIsNotNull(photoInfos, "photoInfos");
        ArrayList arrayList = new ArrayList();
        int size = photoInfos.size();
        for (int i = 0; i < size; i++) {
            PostImage postImage = new PostImage();
            postImage.setLocalPath(((BaseMedia) photoInfos.get(i)).getPath());
            arrayList.add(postImage);
        }
        return arrayList;
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/publish/AddLadyActivity$yuepaShopMMCity$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$q */
    /* loaded from: classes2.dex */
    public static final class C6188q extends AbsHttpCallback {
        C6188q() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            AddLadyActivity addLadyActivity = AddLadyActivity.this;
            String data = result.getData();
            Intrinsics.checkExpressionValueIsNotNull(data, "result.data");
            addLadyActivity.m7791a(data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public final void m7762o() {
        HttpHelper2.m11293a().m11311B(new C6188q());
    }

    @NotNull
    /* renamed from: a */
    public final String m7802a(float f) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String format = decimalFormat.format(Float.valueOf(f));
        Intrinsics.checkExpressionValueIsNotNull(format, "format.format(number)");
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m7787b(AddLadyModel addLadyModel) {
        if (this.f31687d) {
            HttpHelper2.m11293a().m11252b(addLadyModel, this.f31696m);
        } else {
            HttpHelper2.m11293a().m11281a(addLadyModel, this.f31696m);
        }
    }

    /* compiled from: AddLadyActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/publish/AddLadyActivity$floorHttpResult$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.AddLadyActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6172b extends AbsHttpCallback {
        C6172b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                Intent intent = new Intent();
                intent.putExtra("LoufenModel2", (LoufenModel2) JSONUtil.m12169a(result.getData(), LoufenModel2.class));
                intent.putExtra("isUpdateFloor", AddLadyActivity.this.m7803a());
                AddLadyActivity.this.setResult(AddLadyActivity.f31677b, intent);
                AddLadyActivity.this.finish();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            AddLadyActivity.this.dismissDialog();
        }
    }

    /* renamed from: a */
    public final void m7799a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31696m = aVar;
    }

    @NotNull
    /* renamed from: f */
    public final AbsHttpCallback m7774f() {
        return this.f31696m;
    }

    /* renamed from: a */
    private final void m7797a(PublishFloorModel publishFloorModel) {
        String str;
        String str2;
        if (publishFloorModel.getIs_attest() == 1) {
            str2 = "已发布，预计5分钟后在约啪展示…";
            str = "";
        } else {
            str2 = "已发布，审核通过后在约啪展示";
            str = "温馨提示：获得官方认证的发布者，发布\n信息无需审核直接展示，快去认证吧";
        }
        OrderSuccessActivity.Build btnTwoClick = new OrderSuccessActivity.Build(this.f31687d ? "更新成功" : "发布成功", str2, str, "继续发布", "我的约啪").setBtnOneClick((Function1<? super Activity, Unit>) C6180j.f31705a).setBtnTwoClick((Function1<? super Activity, Unit>) C6181k.f31706a);
        OrderSuccessActivity.C6206a aVar = OrderSuccessActivity.f31740a;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.m7698a(activity, btnTwoClick);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        String str;
        String str2;
        super.onActivityResult(i, i2, intent);
        if (i == ChooseLouFenAddressActivity.f29928a.m10402a() && i2 == ChooseLouFenAddressActivity.f29928a.m10398b()) {
            if (intent == null || (str = intent.getStringExtra("province")) == null) {
                str = "";
            }
            if (intent == null || (str2 = intent.getStringExtra("city")) == null) {
                str2 = "";
            }
            this.f31690g = str2;
            this.f31689f = str;
            TextView tvAddressDetail = (TextView) m7801a(C5205R.C5207id.tvAddressDetail);
            Intrinsics.checkExpressionValueIsNotNull(tvAddressDetail, "tvAddressDetail");
            tvAddressDetail.setText(str + Typography.middleDot + str2);
        } else if (i == 1) {
            ArrayList<BaseMedia> a = Boxing.m31910a(intent);
            if (!ObjectUtils.m30709a((Collection) a) && a != null) {
                ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMImages)).setData(a);
            }
        } else if (i == 2) {
            if (intent == null) {
                Intrinsics.throwNpe();
            }
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(Boxing.f11935a);
            Intrinsics.checkExpressionValueIsNotNull(parcelableArrayListExtra, "data!!.getParcelableArra…ing.EXTRA_SELECTED_MEDIA)");
            ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMImages)).getAdapter().clear();
            ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMImages)).setData(parcelableArrayListExtra);
        } else if (i == 3) {
            ArrayList<BaseMedia> a2 = Boxing.m31910a(intent);
            if (a2 != null) {
                ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMVideo)).setData(a2);
            }
        } else if (i == 4) {
            if (intent == null) {
                Intrinsics.throwNpe();
            }
            ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra(Boxing.f11935a);
            Intrinsics.checkExpressionValueIsNotNull(parcelableArrayListExtra2, "data!!.getParcelableArra…ing.EXTRA_SELECTED_MEDIA)");
            ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMVideo)).getAdapter().clear();
            ((FeedbackImagePickView) m7801a(C5205R.C5207id.rvMMVideo)).setData(parcelableArrayListExtra2);
        }
    }
}
