package com.niming.weipa.p298ui.publish;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentManager;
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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.base.ProgressRequestBody;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.PostImage;
import com.niming.weipa.model.PublishFloorModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.notice.ListItemDialogFragment;
import com.niming.weipa.notice.TitleDialogFragment;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.AbsNoEHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p297db.PublishDateDao;
import com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter;
import com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickView;
import com.niming.weipa.p298ui.focus_on.activity.ChooseLouFenAddressActivity;
import com.niming.weipa.p298ui.profile.activity.MyDateActivity;
import com.niming.weipa.p298ui.publish.OrderSuccessActivity;
import com.niming.weipa.p298ui.publish.PlayVideoActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CBoxingViewActivity;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.TipView;
import com.niming.weipa.widget.YEditText;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

/* compiled from: PublishPaDateActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 K2\u00020\u0001:\u0001KB\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0012\u0010(\u001a\u00020'2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017H\u0002J\u000e\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+J\u001c\u0010,\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010$2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020.0$J\b\u0010/\u001a\u00020\u000eH\u0002J\b\u00100\u001a\u00020\u0004H\u0016J\b\u00101\u001a\u00020'H\u0002J\u0012\u00102\u001a\u00020'2\b\u00103\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u00104\u001a\u00020'H\u0002J\b\u00105\u001a\u00020'H\u0002J\u0012\u00106\u001a\u00020'2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\b\u00109\u001a\u00020'H\u0002J\u0010\u0010:\u001a\u00020'2\u0006\u0010;\u001a\u00020\u0017H\u0002J\"\u0010<\u001a\u00020'2\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u00042\b\u0010;\u001a\u0004\u0018\u00010?H\u0014J\b\u0010@\u001a\u00020'H\u0016J\u0010\u0010A\u001a\u00020'2\u0006\u0010B\u001a\u00020\u0010H\u0002J\b\u0010C\u001a\u00020'H\u0002J\u0010\u0010D\u001a\u00020'2\u0006\u0010E\u001a\u00020\u000eH\u0002J\b\u0010F\u001a\u00020'H\u0002J\b\u0010G\u001a\u00020'H\u0002J\b\u0010H\u001a\u00020'H\u0002J\u0016\u0010H\u001a\u00020'2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020.0$H\u0002J\b\u0010I\u001a\u00020'H\u0002J\u0010\u0010I\u001a\u00020'2\u0006\u0010J\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u000e\u0010\u001f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/PublishPaDateActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "errorTemp", "", "floorHttpResult", "Lcom/niming/weipa/net/AbsHttpCallback;", "getFloorHttpResult", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setFloorHttpResult", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "handler", "Landroid/os/Handler;", "imagesLoaded", "", "isDraft", "", "()Z", "setDraft", "(Z)V", "isUpdateFloor", "setUpdateFloor", "originPublishFloorModel", "Lcom/niming/weipa/model/PublishFloorModel;", "getOriginPublishFloorModel", "()Lcom/niming/weipa/model/PublishFloorModel;", "setOriginPublishFloorModel", "(Lcom/niming/weipa/model/PublishFloorModel;)V", "publishFloorModel", "getPublishFloorModel", "setPublishFloorModel", "serviceChange", "successTemp", "checkExistsImage", "imgUrl", "photoInfos", "", "Lcom/bilibili/boxing/model/entity/impl/ImageMedia;", "chooseAddress", "", "floorPublish", "getNoMoreThanTwoDigits", "number", "", "getPostImages", "Lcom/niming/weipa/model/PostImage;", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "getRuleRate", "getViewRes", "initOption", "initResumeData", FileDownloadBroadcastHandler.f27633b, "initRvMMImages", "initRvMMVideo", "initView", "savedInstanceState", "Landroid/os/Bundle;", "initViewTitle", "intentSuccessActivity", "data", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onBackPressed", "optionData", "isPublish", "saveDraft", "showCheckVipAlterDialog", FirebaseAnalytics.C4375b.f24926N, "showDraft", "showTypeDialog", "uploadImage", "uploadVideo", "videoUri", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity */
/* loaded from: classes2.dex */
public final class PublishPaDateActivity extends BaseActivity {
    @NotNull

    /* renamed from: a */
    public static final String f31747a = "高端外围";
    @NotNull

    /* renamed from: b */
    public static final String f31748b = "楼凤洗浴";

    /* renamed from: c */
    public static final C6210a f31749c = new C6210a(null);

    /* renamed from: n */
    private static final int f31750n = 2;

    /* renamed from: o */
    private static final int f31751o = 3;

    /* renamed from: p */
    private static final int f31752p = 4;

    /* renamed from: q */
    private static final int f31753q = 5;

    /* renamed from: r */
    private static final int f31754r = 1;

    /* renamed from: s */
    private static final int f31755s = 2;

    /* renamed from: t */
    private static final int f31756t = 3;

    /* renamed from: u */
    private static final int f31757u = 4;
    @Nullable

    /* renamed from: d */
    private PublishFloorModel f31758d;
    @Nullable

    /* renamed from: e */
    private PublishFloorModel f31759e;

    /* renamed from: f */
    private boolean f31760f;

    /* renamed from: g */
    private boolean f31761g;

    /* renamed from: h */
    private int f31762h;

    /* renamed from: i */
    private int f31763i;

    /* renamed from: j */
    private String f31764j = "";

    /* renamed from: k */
    private int f31765k = 1;

    /* renamed from: l */
    private final Handler f31766l = new Handler(new C6212c());
    @NotNull

    /* renamed from: m */
    private AbsHttpCallback f31767m = new C6211b();

    /* renamed from: v */
    private HashMap f31768v;

    @JvmStatic
    /* renamed from: a */
    public static final void m7690a(@NotNull Context context, @Nullable PublishFloorModel publishFloorModel, boolean z, boolean z2) {
        f31749c.m7641a(context, publishFloorModel, z, z2);
    }

    /* renamed from: a */
    public View m7691a(int i) {
        if (this.f31768v == null) {
            this.f31768v = new HashMap();
        }
        View view = (View) this.f31768v.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31768v.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: f */
    public void m7658f() {
        HashMap hashMap = this.f31768v;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_publish_sex_date;
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$d */
    /* loaded from: classes2.dex */
    public static final class C6213d extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6213d() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7639a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7639a(TextView textView) {
            PublishPaDateActivity.this.m7645n();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$f */
    /* loaded from: classes2.dex */
    public static final class C6215f extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6215f() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7638a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7638a(TextView textView) {
            PublishPaDateActivity.this.m7645n();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$g */
    /* loaded from: classes2.dex */
    public static final class C6216g extends Lambda implements Function1<ImageView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6216g() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m7637a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7637a(ImageView imageView) {
            PublishPaDateActivity.this.m7645n();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$h */
    /* loaded from: classes2.dex */
    public static final class C6217h extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6217h() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7636a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7636a(TextView textView) {
            PublishPaDateActivity.this.m7644o();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$i */
    /* loaded from: classes2.dex */
    public static final class C6218i extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6218i() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7635a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7635a(TextView textView) {
            PublishPaDateActivity.this.m7644o();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$j */
    /* loaded from: classes2.dex */
    public static final class C6219j extends Lambda implements Function1<ImageView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6219j() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m7634a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7634a(ImageView imageView) {
            PublishPaDateActivity.this.m7644o();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/app/Activity;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$q */
    /* loaded from: classes2.dex */
    public static final class C6226q extends Lambda implements Function1<Activity, Unit> {

        /* renamed from: a */
        public static final C6226q f31778a = new C6226q();

        C6226q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Activity activity) {
            m7631a(activity);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7631a(@NotNull Activity it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            C6210a.m7640a(PublishPaDateActivity.f31749c, it, null, false, false, 14, null);
            it.finish();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/app/Activity;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$r */
    /* loaded from: classes2.dex */
    public static final class C6227r extends Lambda implements Function1<Activity, Unit> {

        /* renamed from: a */
        public static final C6227r f31779a = new C6227r();

        C6227r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Activity activity) {
            m7630a(activity);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7630a(@NotNull Activity it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyDateActivity.f31255a.m8434a(it);
            it.finish();
        }
    }

    @Nullable
    /* renamed from: a */
    public final PublishFloorModel m7693a() {
        return this.f31758d;
    }

    /* renamed from: a */
    public final void m7688a(@Nullable PublishFloorModel publishFloorModel) {
        this.f31758d = publishFloorModel;
    }

    @Nullable
    /* renamed from: b */
    public final PublishFloorModel m7677b() {
        return this.f31759e;
    }

    /* renamed from: b */
    public final void m7676b(@Nullable PublishFloorModel publishFloorModel) {
        this.f31759e = publishFloorModel;
    }

    /* renamed from: a */
    public final void m7678a(boolean z) {
        this.f31760f = z;
    }

    /* renamed from: c */
    public final boolean m7669c() {
        return this.f31760f;
    }

    /* renamed from: b */
    public final void m7670b(boolean z) {
        this.f31761g = z;
    }

    /* renamed from: d */
    public final boolean m7664d() {
        return this.f31761g;
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "msg", "Landroid/os/Message;", "kotlin.jvm.PlatformType", "handleMessage"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$c */
    /* loaded from: classes2.dex */
    static final class C6212c implements Handler.Callback {
        C6212c() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            switch (message.what) {
                case 2:
                    Object obj = message.obj;
                    if (obj != null) {
                        String str = (String) obj;
                        PublishPaDateActivity.this.showDialog("2/3\n图片上传完成");
                        PublishFloorModel a = PublishPaDateActivity.this.m7693a();
                        if (a != null) {
                            a.setImages(str);
                        }
                        PublishFloorModel a2 = PublishPaDateActivity.this.m7693a();
                        if (a2 != null) {
                            a2.setCover((String) StringsKt.split$default((CharSequence) str, new char[]{','}, false, 0, 6, (Object) null).get(0));
                        }
                        PublishPaDateActivity.this.showDialog("3/3\n正在发布...");
                        PublishPaDateActivity publishPaDateActivity = PublishPaDateActivity.this;
                        publishPaDateActivity.m7663d(publishPaDateActivity.m7693a());
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
                case 3:
                    ToastUtils.m30045b("图片上传失败", new Object[0]);
                    PublishPaDateActivity.this.dismissDialog();
                    break;
                case 4:
                    Object obj2 = message.obj;
                    if (obj2 != null) {
                        String a3 = PublishPaDateActivity.this.m7692a(((Float) obj2).floatValue() * 100);
                        PublishPaDateActivity publishPaDateActivity2 = PublishPaDateActivity.this;
                        publishPaDateActivity2.showDialog("1/3\n上传进度" + a3 + '%');
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                    }
                case 5:
                    Object obj3 = message.obj;
                    if (obj3 != null) {
                        PublishPaDateActivity.this.dismissDialog();
                        ToastUtils.m30052a((String) obj3, new Object[0]);
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
            }
            return false;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m3940d2 = {"Lcom/niming/weipa/ui/publish/PublishPaDateActivity$Companion;", "", "()V", "GAO_DUAN_WAI_WEI", "", "LOU_FEN_XI_YU", "MSG_WHAT_UPLOAD_IMAGES_FAILED", "", "MSG_WHAT_UPLOAD_IMAGES_SUCCESS", "MSG_WHAT_UPLOAD_VIDEO_FAILED", "MSG_WHAT_UPLOAD_VIDEO_PROGRESS", "REQUEST_CODE", "REQUEST_VIEW_PICTURE", "REQUEST_VIEW_VIDEO", "REQUEST_VIEW_VIDEO_AGAIN", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "publishFloorModel", "Lcom/niming/weipa/model/PublishFloorModel;", "isUpdateFloor", "", "isDraft", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6210a {
        private C6210a() {
        }

        public /* synthetic */ C6210a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public static /* synthetic */ void m7640a(C6210a aVar, Context context, PublishFloorModel publishFloorModel, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                publishFloorModel = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                z2 = false;
            }
            aVar.m7641a(context, publishFloorModel, z, z2);
        }

        @JvmStatic
        /* renamed from: a */
        public final void m7641a(@NotNull Context context, @Nullable PublishFloorModel publishFloorModel, boolean z, boolean z2) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, PublishPaDateActivity.class);
            intent.putExtra("publishFloorModel", publishFloorModel);
            intent.putExtra("isUpdateFloor", z);
            intent.putExtra("isDraft", z2);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("publishFloorModel");
        this.f31760f = getIntent().getBooleanExtra("isUpdateFloor", false);
        this.f31761g = getIntent().getBooleanExtra("isDraft", false);
        this.f31765k = Integer.parseInt(m7656g());
        if (serializableExtra != null) {
            this.f31759e = (PublishFloorModel) serializableExtra;
        }
        ((TipView) m7691a(C5205R.C5207id.topView)).setTip("通过官方认证的发布者，发布信息无需审核，直接展示");
        m7652i();
        m7648k();
        m7650j();
        m7654h();
        PublishFloorModel publishFloorModel = this.f31759e;
        if (publishFloorModel != null) {
            this.f31758d = publishFloorModel != null ? publishFloorModel.clone(publishFloorModel) : null;
            m7668c(this.f31758d);
            return;
        }
        this.f31758d = new PublishFloorModel();
    }

    /* renamed from: g */
    private final String m7656g() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        Intrinsics.checkExpressionValueIsNotNull(authLoginDeviceModel, "authLoginDeviceModel");
        AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
        Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
        AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
        Intrinsics.checkExpressionValueIsNotNull(rule, "authLoginDeviceModel.config.rule");
        String service_change = rule.getService_change();
        return service_change != null ? service_change : "1";
    }

    /* renamed from: h */
    private final void m7654h() {
        C6545i.m6557a((TextView) m7691a(C5205R.C5207id.tvType), 0L, new C6213d(), 1, null);
        C6545i.m6557a((TextView) m7691a(C5205R.C5207id.tvTypeContent), 0L, new C6215f(), 1, null);
        C6545i.m6557a((ImageView) m7691a(C5205R.C5207id.ivTypeArrow), 0L, new C6216g(), 1, null);
        C6545i.m6557a((TextView) m7691a(C5205R.C5207id.tvAddress), 0L, new C6217h(), 1, null);
        C6545i.m6557a((TextView) m7691a(C5205R.C5207id.tvAddressContent), 0L, new C6218i(), 1, null);
        C6545i.m6557a((ImageView) m7691a(C5205R.C5207id.ivAddressArrow), 0L, new C6219j(), 1, null);
        TextView tvTip2 = (TextView) m7691a(C5205R.C5207id.tvTip2);
        Intrinsics.checkExpressionValueIsNotNull(tvTip2, "tvTip2");
        tvTip2.setText("(服务定金:" + this.f31765k + "钻石抵扣1元)");
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        if (userInfo2.getIs_user_auth() == 1) {
            YEditText etDiamondNum = (YEditText) m7691a(C5205R.C5207id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum, "etDiamondNum");
            etDiamondNum.setFocusableInTouchMode(true);
            YEditText etDiamondNum2 = (YEditText) m7691a(C5205R.C5207id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum2, "etDiamondNum");
            etDiamondNum2.setFocusable(true);
        } else {
            YEditText etDiamondNum3 = (YEditText) m7691a(C5205R.C5207id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum3, "etDiamondNum");
            etDiamondNum3.setHint("认证用户才能设置钻石数呢");
            YEditText etDiamondNum4 = (YEditText) m7691a(C5205R.C5207id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum4, "etDiamondNum");
            etDiamondNum4.setFocusable(false);
            YEditText etDiamondNum5 = (YEditText) m7691a(C5205R.C5207id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum5, "etDiamondNum");
            etDiamondNum5.setFocusableInTouchMode(false);
        }
        ((YEditText) m7691a(C5205R.C5207id.etDiamondNum)).addTextChangedListener(new C6220k());
        ((YEditText) m7691a(C5205R.C5207id.etTitleContent)).addTextChangedListener(new C6221l());
        ((YEditText) m7691a(C5205R.C5207id.etTitleContent)).clearFocus();
        ((YEditText) m7691a(C5205R.C5207id.etDetailDesContent)).addTextChangedListener(new C6222m());
        ((TextView) m7691a(C5205R.C5207id.tvPublish)).setOnClickListener(new View$OnClickListenerC6214e());
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$initOption$7", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.f19458L, "", "count", "after", "onTextChanged", "before", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$k */
    /* loaded from: classes2.dex */
    public static final class C6220k implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        C6220k() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable editable) {
            if (String.valueOf(editable).length() == 0) {
                TextView etDiKouNum = (TextView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.etDiKouNum);
                Intrinsics.checkExpressionValueIsNotNull(etDiKouNum, "etDiKouNum");
                etDiKouNum.setText("");
            } else if (Float.parseFloat(String.valueOf(editable)) < 0) {
                ToastUtils.m30052a("钻石数量不能小于0", new Object[0]);
            } else if (PublishPaDateActivity.this.f31765k != 0) {
                TextView etDiKouNum2 = (TextView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.etDiKouNum);
                Intrinsics.checkExpressionValueIsNotNull(etDiKouNum2, "etDiKouNum");
                etDiKouNum2.setText(String.valueOf(Float.parseFloat(String.valueOf(editable)) / PublishPaDateActivity.this.f31765k));
            }
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$initOption$8", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.f19458L, "", "count", "after", "onTextChanged", "before", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$l */
    /* loaded from: classes2.dex */
    public static final class C6221l implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        C6221l() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable editable) {
            TextView tvTitleStr = (TextView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.tvTitleStr);
            Intrinsics.checkExpressionValueIsNotNull(tvTitleStr, "tvTitleStr");
            StringBuilder sb = new StringBuilder();
            sb.append("标题信息(");
            String valueOf = String.valueOf(editable);
            if (valueOf != null) {
                sb.append(StringsKt.trim((CharSequence) valueOf).toString().length());
                sb.append("/20)");
                tvTitleStr.setText(sb.toString());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$initOption$9", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.f19458L, "", "count", "after", "onTextChanged", "before", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$m */
    /* loaded from: classes2.dex */
    public static final class C6222m implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        C6222m() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable editable) {
            TextView tvDetailDes = (TextView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.tvDetailDes);
            Intrinsics.checkExpressionValueIsNotNull(tvDetailDes, "tvDetailDes");
            StringBuilder sb = new StringBuilder();
            sb.append("详细描述*(");
            String valueOf = String.valueOf(editable);
            if (valueOf != null) {
                sb.append(StringsKt.trim((CharSequence) valueOf).toString().length());
                sb.append("/200)");
                tvDetailDes.setText(sb.toString());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$e */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6214e implements View.OnClickListener {
        View$OnClickListenerC6214e() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishPaDateActivity.this.m7665c(true);
        }
    }

    /* renamed from: i */
    private final void m7652i() {
        initTitle((TitleView) m7691a(C5205R.C5207id.titleView), "发布约啪信息");
        TitleView titleView = (TitleView) m7691a(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getBackLayout().setOnClickListener(new View$OnClickListenerC6225p());
        if (this.f31760f) {
            TextView tvPublish = (TextView) m7691a(C5205R.C5207id.tvPublish);
            Intrinsics.checkExpressionValueIsNotNull(tvPublish, "tvPublish");
            tvPublish.setText("更新");
            return;
        }
        TextView tvPublish2 = (TextView) m7691a(C5205R.C5207id.tvPublish);
        Intrinsics.checkExpressionValueIsNotNull(tvPublish2, "tvPublish");
        tvPublish2.setText("发布");
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$p */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC6225p implements View.OnClickListener {
        View$OnClickListenerC6225p() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishPaDateActivity.this.onBackPressed();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f31760f) {
            super.onBackPressed();
            return;
        }
        boolean z = false;
        m7665c(false);
        PublishFloorModel publishFloorModel = this.f31758d;
        if (publishFloorModel != null) {
            publishFloorModel.setLocalVideo(TypeIntrinsics.asMutableList(((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo)).getAdapter().getData()));
        }
        PublishFloorModel publishFloorModel2 = this.f31758d;
        if (publishFloorModel2 != null) {
            publishFloorModel2.setLocalImages(TypeIntrinsics.asMutableList(((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages)).getAdapter().getData()));
        }
        boolean z2 = true;
        LogUtils.m31413b("publishFloorModel = " + String.valueOf(this.f31758d));
        PublishFloorModel publishFloorModel3 = this.f31758d;
        PublishFloorModel publishFloorModel4 = this.f31758d;
        if (publishFloorModel4 != null) {
            z2 = publishFloorModel4.checkIsNull();
        }
        PublishFloorModel publishFloorModel5 = this.f31758d;
        if (publishFloorModel5 != null) {
            z = publishFloorModel5.checkIsSame(publishFloorModel5, this.f31759e);
        }
        if (z2 || z) {
            super.onBackPressed();
        } else {
            m7647l();
        }
    }

    /* renamed from: a */
    private final void m7681a(String str) {
        AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a(str, "开通VIP", "取消").m11137b(new C6228s());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Intrinsics.throwNpe();
        }
        b.show(supportFragmentManager, "AlterDialogFragment");
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$showCheckVipAlterDialog$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$s */
    /* loaded from: classes2.dex */
    public static final class C6228s implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C6228s() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
            Activity activity = PublishPaDateActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6939a(activity);
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$initRvMMVideo$1", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "clickAdd", "", "clickCell", "data", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$o */
    /* loaded from: classes2.dex */
    public static final class C6224o implements FeedbackImagePickAdapter.AbstractC5441a {
        C6224o() {
            PublishPaDateActivity.this = r1;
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
            int floor_upload_limit = rule.getFloor_upload_limit();
            BoxingConfig j = new BoxingConfig(BoxingConfig.Mode.VIDEO).m31823j(R.drawable.ic_boxing_play);
            j.m31844a(floor_upload_limit * 1024 * 1024);
            Boxing.m31905a(j).m31914a(PublishPaDateActivity.this.activity, BoxingActivity.class).m31918a(PublishPaDateActivity.this.activity, 3);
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
            Activity activity = PublishPaDateActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m7694a(activity, videoInfo2);
        }
    }

    /* renamed from: j */
    private final void m7650j() {
        ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo)).setFeedbackImagePickAdapterListener(new C6224o());
        ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo)).setMaxCount(1);
        if (this.f31760f) {
            PublishFloorModel publishFloorModel = this.f31758d;
            List<String> list = null;
            String video = publishFloorModel != null ? publishFloorModel.getVideo() : null;
            if (video != null) {
                list = StringsKt.split$default((CharSequence) video, new String[]{","}, false, 0, 6, (Object) null);
            }
            ArrayList a = CommonExt.m6539a(new VideoMedia[0]);
            if (list != null) {
                for (String str : list) {
                    VideoMedia videoMedia = new VideoMedia();
                    videoMedia.setPath(str);
                    a.add(videoMedia);
                }
            }
            FeedbackImagePickView feedbackImagePickView = (FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo);
            if (a != null) {
                feedbackImagePickView.setData(a);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bilibili.boxing.model.entity.BaseMedia>");
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$initRvMMImages$1", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "clickAdd", "", "clickCell", "data", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$n */
    /* loaded from: classes2.dex */
    public static final class C6223n implements FeedbackImagePickAdapter.AbstractC5441a {
        C6223n() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter.AbstractC5441a
        /* renamed from: a */
        public void mo7633a() {
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            int a = ((FeedbackImagePickView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.rvMMImages)).getAdapter().m10695a() - ((FeedbackImagePickView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.rvMMImages)).getAdapter().getData().size();
            if (a > 0) {
                boxingConfig.m31833e(a).m31831f(R.drawable.icon_img_placeholder).m31825i(R.drawable.icon_img_placeholder);
                Boxing.m31905a(boxingConfig).m31914a(PublishPaDateActivity.this.activity, BoxingActivity.class).m31918a(PublishPaDateActivity.this.activity, 1);
            }
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter.AbstractC5441a
        /* renamed from: a */
        public void mo7632a(@Nullable BaseMedia baseMedia, int i) {
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            boxingConfig.m31843a(BoxingConfig.ViewMode.PRE_EDIT).m31833e(((FeedbackImagePickView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.rvMMImages)).getAdapter().m10695a());
            Boxing a = Boxing.m31905a(boxingConfig);
            Activity activity = PublishPaDateActivity.this.activity;
            List<BaseMedia> data = ((FeedbackImagePickView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.rvMMImages)).getAdapter().getData();
            if (data != null) {
                a.m31912a(activity, CBoxingViewActivity.class, (ArrayList) data, i).m31918a(PublishPaDateActivity.this.activity, 2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<out com.bilibili.boxing.model.entity.BaseMedia?>");
        }
    }

    /* renamed from: k */
    private final void m7648k() {
        ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages)).setFeedbackImagePickAdapterListener(new C6223n());
        ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages)).setMaxCount(5);
        if (this.f31760f) {
            PublishFloorModel publishFloorModel = this.f31758d;
            List<String> list = null;
            String images = publishFloorModel != null ? publishFloorModel.getImages() : null;
            if (images != null) {
                list = StringsKt.split$default((CharSequence) images, new String[]{","}, false, 0, 6, (Object) null);
            }
            ArrayList a = CommonExt.m6539a(new ImageMedia[0]);
            if (list != null) {
                for (String str : list) {
                    ImageMedia imageMedia = new ImageMedia();
                    imageMedia.setPath(str);
                    a.add(imageMedia);
                }
            }
            FeedbackImagePickView feedbackImagePickView = (FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages);
            if (a != null) {
                feedbackImagePickView.setData(a);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bilibili.boxing.model.entity.BaseMedia>");
        }
    }

    /* renamed from: c */
    private final void m7668c(PublishFloorModel publishFloorModel) {
        String decide_coins;
        List<ImageMedia> list = null;
        ((YEditText) m7691a(C5205R.C5207id.etTitleContent)).setText(publishFloorModel != null ? publishFloorModel.getTitle() : null);
        TextView tvTypeContent = (TextView) m7691a(C5205R.C5207id.tvTypeContent);
        Intrinsics.checkExpressionValueIsNotNull(tvTypeContent, "tvTypeContent");
        tvTypeContent.setText(publishFloorModel != null ? publishFloorModel.getLocalType() : null);
        TextView tvAddressContent = (TextView) m7691a(C5205R.C5207id.tvAddressContent);
        Intrinsics.checkExpressionValueIsNotNull(tvAddressContent, "tvAddressContent");
        tvAddressContent.setText(publishFloorModel != null ? publishFloorModel.getLocalProvinceCity() : null);
        ((YEditText) m7691a(C5205R.C5207id.etMMNum)).setText(publishFloorModel != null ? publishFloorModel.getPeople() : null);
        ((YEditText) m7691a(C5205R.C5207id.etMMAgeContent)).setText(publishFloorModel != null ? publishFloorModel.getAge() : null);
        ((YEditText) m7691a(C5205R.C5207id.etServiceContent)).setText(publishFloorModel != null ? publishFloorModel.getServing() : null);
        ((YEditText) m7691a(C5205R.C5207id.etServicePriceContent)).setText(publishFloorModel != null ? publishFloorModel.getServing_money() : null);
        ((YEditText) m7691a(C5205R.C5207id.etDetailDesContent)).setText(publishFloorModel != null ? publishFloorModel.getServing_intro() : null);
        ((YEditText) m7691a(C5205R.C5207id.etContactContent)).setText(publishFloorModel != null ? publishFloorModel.getContact() : null);
        ((YEditText) m7691a(C5205R.C5207id.etDetailAddressContent)).setText(publishFloorModel != null ? publishFloorModel.getMilieu() : null);
        ((YEditText) m7691a(C5205R.C5207id.etDiamondNum)).setText(publishFloorModel != null ? publishFloorModel.getDecide_coins() : null);
        if (TextUtils.isEmpty(publishFloorModel != null ? publishFloorModel.getDecide_coins() : null)) {
            TextView etDiKouNum = (TextView) m7691a(C5205R.C5207id.etDiKouNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiKouNum, "etDiKouNum");
            etDiKouNum.setText("");
        } else {
            TextView etDiKouNum2 = (TextView) m7691a(C5205R.C5207id.etDiKouNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiKouNum2, "etDiKouNum");
            etDiKouNum2.setText(String.valueOf((publishFloorModel == null || (decide_coins = publishFloorModel.getDecide_coins()) == null) ? null : Float.valueOf(Float.parseFloat(decide_coins) / this.f31765k)));
        }
        FeedbackImagePickView feedbackImagePickView = (FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo);
        List<VideoMedia> localVideo = publishFloorModel != null ? publishFloorModel.getLocalVideo() : null;
        if (localVideo != null) {
            feedbackImagePickView.setData(localVideo);
            FeedbackImagePickView feedbackImagePickView2 = (FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages);
            if (publishFloorModel != null) {
                list = publishFloorModel.getLocalImages();
            }
            if (list != null) {
                feedbackImagePickView2.setData(list);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bilibili.boxing.model.entity.BaseMedia>");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bilibili.boxing.model.entity.BaseMedia>");
    }

    /* renamed from: c */
    public final void m7665c(boolean z) {
        YEditText etTitleContent = (YEditText) m7691a(C5205R.C5207id.etTitleContent);
        Intrinsics.checkExpressionValueIsNotNull(etTitleContent, "etTitleContent");
        String valueOf = String.valueOf(etTitleContent.getText());
        if (valueOf != null) {
            String obj = StringsKt.trim((CharSequence) valueOf).toString();
            if (!(obj.length() == 0) || !z) {
                TextView tvTypeContent = (TextView) m7691a(C5205R.C5207id.tvTypeContent);
                Intrinsics.checkExpressionValueIsNotNull(tvTypeContent, "tvTypeContent");
                String obj2 = tvTypeContent.getText().toString();
                if (obj2 != null) {
                    String obj3 = StringsKt.trim((CharSequence) obj2).toString();
                    int i = -1;
                    if (Intrinsics.areEqual(obj3, f31747a)) {
                        i = 1;
                    } else if (Intrinsics.areEqual(obj3, f31748b)) {
                        i = 2;
                    }
                    if (!(obj3.length() == 0) || !z) {
                        TextView tvAddressContent = (TextView) m7691a(C5205R.C5207id.tvAddressContent);
                        Intrinsics.checkExpressionValueIsNotNull(tvAddressContent, "tvAddressContent");
                        String obj4 = tvAddressContent.getText().toString();
                        if (obj4 != null) {
                            String obj5 = StringsKt.trim((CharSequence) obj4).toString();
                            List split$default = StringsKt.split$default((CharSequence) obj5, new String[]{"."}, false, 0, 6, (Object) null);
                            String str = "";
                            String str2 = "";
                            if (split$default.size() == 1) {
                                str2 = (String) split$default.get(0);
                            } else if (split$default.size() == 2) {
                                str = (String) split$default.get(0);
                                str2 = (String) split$default.get(1);
                            }
                            if (str.length() == 0) {
                                if ((str2.length() == 0) && z) {
                                    ToastUtils.m30052a("请选择地区", new Object[0]);
                                    return;
                                }
                            }
                            YEditText etMMNum = (YEditText) m7691a(C5205R.C5207id.etMMNum);
                            Intrinsics.checkExpressionValueIsNotNull(etMMNum, "etMMNum");
                            String valueOf2 = String.valueOf(etMMNum.getText());
                            if (valueOf2 != null) {
                                String obj6 = StringsKt.trim((CharSequence) valueOf2).toString();
                                if (!(obj6.length() == 0) || !z) {
                                    YEditText etMMAgeContent = (YEditText) m7691a(C5205R.C5207id.etMMAgeContent);
                                    Intrinsics.checkExpressionValueIsNotNull(etMMAgeContent, "etMMAgeContent");
                                    String valueOf3 = String.valueOf(etMMAgeContent.getText());
                                    if (valueOf3 != null) {
                                        String obj7 = StringsKt.trim((CharSequence) valueOf3).toString();
                                        if (!(obj7.length() == 0) || !z) {
                                            YEditText etServiceContent = (YEditText) m7691a(C5205R.C5207id.etServiceContent);
                                            Intrinsics.checkExpressionValueIsNotNull(etServiceContent, "etServiceContent");
                                            String valueOf4 = String.valueOf(etServiceContent.getText());
                                            if (valueOf4 != null) {
                                                String obj8 = StringsKt.trim((CharSequence) valueOf4).toString();
                                                if (!(obj8.length() == 0) || !z) {
                                                    YEditText etServicePriceContent = (YEditText) m7691a(C5205R.C5207id.etServicePriceContent);
                                                    Intrinsics.checkExpressionValueIsNotNull(etServicePriceContent, "etServicePriceContent");
                                                    String valueOf5 = String.valueOf(etServicePriceContent.getText());
                                                    if (valueOf5 != null) {
                                                        String obj9 = StringsKt.trim((CharSequence) valueOf5).toString();
                                                        if (!(obj9.length() == 0) || !z) {
                                                            YEditText etDetailDesContent = (YEditText) m7691a(C5205R.C5207id.etDetailDesContent);
                                                            Intrinsics.checkExpressionValueIsNotNull(etDetailDesContent, "etDetailDesContent");
                                                            String valueOf6 = String.valueOf(etDetailDesContent.getText());
                                                            if (valueOf6 != null) {
                                                                String obj10 = StringsKt.trim((CharSequence) valueOf6).toString();
                                                                if (!(obj10.length() == 0) || !z) {
                                                                    YEditText etContactContent = (YEditText) m7691a(C5205R.C5207id.etContactContent);
                                                                    Intrinsics.checkExpressionValueIsNotNull(etContactContent, "etContactContent");
                                                                    String valueOf7 = String.valueOf(etContactContent.getText());
                                                                    if (valueOf7 != null) {
                                                                        String obj11 = StringsKt.trim((CharSequence) valueOf7).toString();
                                                                        if (!(obj11.length() == 0) || !z) {
                                                                            YEditText etDetailAddressContent = (YEditText) m7691a(C5205R.C5207id.etDetailAddressContent);
                                                                            Intrinsics.checkExpressionValueIsNotNull(etDetailAddressContent, "etDetailAddressContent");
                                                                            String valueOf8 = String.valueOf(etDetailAddressContent.getText());
                                                                            if (valueOf8 != null) {
                                                                                String obj12 = StringsKt.trim((CharSequence) valueOf8).toString();
                                                                                if (!(obj12.length() == 0) || !z) {
                                                                                    YEditText etDiamondNum = (YEditText) m7691a(C5205R.C5207id.etDiamondNum);
                                                                                    Intrinsics.checkExpressionValueIsNotNull(etDiamondNum, "etDiamondNum");
                                                                                    String valueOf9 = String.valueOf(etDiamondNum.getText());
                                                                                    if (valueOf9 != null) {
                                                                                        String obj13 = StringsKt.trim((CharSequence) valueOf9).toString();
                                                                                        TextView etDiKouNum = (TextView) m7691a(C5205R.C5207id.etDiKouNum);
                                                                                        Intrinsics.checkExpressionValueIsNotNull(etDiKouNum, "etDiKouNum");
                                                                                        String obj14 = etDiKouNum.getText().toString();
                                                                                        if (obj14 != null) {
                                                                                            String obj15 = StringsKt.trim((CharSequence) obj14).toString();
                                                                                            if (((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages)).getAdapter().getData().size() != 0 || !z) {
                                                                                                PublishFloorModel publishFloorModel = this.f31758d;
                                                                                                if (publishFloorModel != null) {
                                                                                                    publishFloorModel.setTitle(obj);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel2 = this.f31758d;
                                                                                                if (publishFloorModel2 != null) {
                                                                                                    publishFloorModel2.setType(i);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel3 = this.f31758d;
                                                                                                if (publishFloorModel3 != null) {
                                                                                                    publishFloorModel3.setLocalType(obj3);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel4 = this.f31758d;
                                                                                                if (publishFloorModel4 != null) {
                                                                                                    publishFloorModel4.setProvince(str);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel5 = this.f31758d;
                                                                                                if (publishFloorModel5 != null) {
                                                                                                    publishFloorModel5.setCity(str2);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel6 = this.f31758d;
                                                                                                if (publishFloorModel6 != null) {
                                                                                                    publishFloorModel6.setLocalProvinceCity(obj5);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel7 = this.f31758d;
                                                                                                if (publishFloorModel7 != null) {
                                                                                                    publishFloorModel7.setPeople(obj6);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel8 = this.f31758d;
                                                                                                if (publishFloorModel8 != null) {
                                                                                                    publishFloorModel8.setAge(obj7);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel9 = this.f31758d;
                                                                                                if (publishFloorModel9 != null) {
                                                                                                    publishFloorModel9.setServing(obj8);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel10 = this.f31758d;
                                                                                                if (publishFloorModel10 != null) {
                                                                                                    publishFloorModel10.setServing_money(obj9);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel11 = this.f31758d;
                                                                                                if (publishFloorModel11 != null) {
                                                                                                    publishFloorModel11.setServing_intro(obj10);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel12 = this.f31758d;
                                                                                                if (publishFloorModel12 != null) {
                                                                                                    publishFloorModel12.setContact(obj11);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel13 = this.f31758d;
                                                                                                if (publishFloorModel13 != null) {
                                                                                                    publishFloorModel13.setMilieu(obj12);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel14 = this.f31758d;
                                                                                                if (publishFloorModel14 != null) {
                                                                                                    publishFloorModel14.setDecide_coins(obj13);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel15 = this.f31758d;
                                                                                                if (publishFloorModel15 != null) {
                                                                                                    publishFloorModel15.setSub_money(obj15.length() == 0 ? 0.0f : Float.parseFloat(obj15));
                                                                                                }
                                                                                                if (z) {
                                                                                                    m7643p();
                                                                                                    return;
                                                                                                }
                                                                                                return;
                                                                                            }
                                                                                            ToastUtils.m30052a("请选择MM照片", new Object[0]);
                                                                                            return;
                                                                                        }
                                                                                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                                                    }
                                                                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                                                }
                                                                                ToastUtils.m30052a("请输入详细地址", new Object[0]);
                                                                                return;
                                                                            }
                                                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                                        }
                                                                        ToastUtils.m30052a("请输入联系方式", new Object[0]);
                                                                        return;
                                                                    }
                                                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                                }
                                                                ToastUtils.m30052a("请输入楼凤描述", new Object[0]);
                                                                return;
                                                            }
                                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                        }
                                                        ToastUtils.m30052a("请输入服务价格", new Object[0]);
                                                        return;
                                                    }
                                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                }
                                                ToastUtils.m30052a("请输入服务项目", new Object[0]);
                                                return;
                                            }
                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                        }
                                        ToastUtils.m30052a("请输入年龄", new Object[0]);
                                        return;
                                    }
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                }
                                ToastUtils.m30052a("请输入人数", new Object[0]);
                                return;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    ToastUtils.m30052a("请选择类型", new Object[0]);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            ToastUtils.m30052a("请输入标题", new Object[0]);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    /* renamed from: l */
    private final void m7647l() {
        String str;
        String str2;
        String str3;
        if (this.f31761g) {
            str3 = "是否更新草稿 \n以便下次发布";
            str2 = "更新草稿";
            str = "更新";
        } else {
            str3 = "是否保存草稿 \n以便下次发布";
            str2 = "保存草稿";
            str = "保存";
        }
        TitleDialogFragment.C5276a.m11060a(TitleDialogFragment.f29404f, str3, str2, null, str, 4, null).m11076b(new C6229t()).show(getSupportFragmentManager(), "TitleDialogFragment");
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$showDraft$1", "Lcom/niming/weipa/notice/TitleDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$t */
    /* loaded from: classes2.dex */
    public static final class C6229t implements TitleDialogFragment.AbstractC5277b {
        C6229t() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.notice.TitleDialogFragment.AbstractC5277b
        /* renamed from: a */
        public void mo7629a() {
            PublishPaDateActivity.this.m7646m();
            PublishPaDateActivity.this.finish();
        }

        @Override // com.niming.weipa.notice.TitleDialogFragment.AbstractC5277b
        /* renamed from: b */
        public void mo7628b() {
            PublishPaDateActivity.this.finish();
        }
    }

    /* renamed from: m */
    public final void m7646m() {
        PublishFloorModel publishFloorModel = this.f31758d;
        if (publishFloorModel == null) {
            return;
        }
        if (this.f31761g) {
            PublishDateDao.INSTANCE.updateData(publishFloorModel);
        } else {
            PublishDateDao.INSTANCE.save(publishFloorModel);
        }
    }

    /* renamed from: n */
    public final void m7645n() {
        ListItemDialogFragment.f29365a.m11098a(CommonExt.m6539a(f31747a, f31748b)).m11105b(new C6230u()).show(getSupportFragmentManager(), "showTypeDialog");
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$showTypeDialog$1", "Lcom/niming/weipa/notice/ListItemDialogFragment$OnAlterClickListener;", "onMakeSureClick", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$u */
    /* loaded from: classes2.dex */
    public static final class C6230u implements ListItemDialogFragment.AbstractC5267c {
        C6230u() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.notice.ListItemDialogFragment.AbstractC5267c
        /* renamed from: a */
        public void mo7627a(int i) {
            if (i == 0) {
                TextView tvTypeContent = (TextView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.tvTypeContent);
                Intrinsics.checkExpressionValueIsNotNull(tvTypeContent, "tvTypeContent");
                tvTypeContent.setText(PublishPaDateActivity.f31747a);
            } else if (i == 1) {
                TextView tvTypeContent2 = (TextView) PublishPaDateActivity.this.m7691a(C5205R.C5207id.tvTypeContent);
                Intrinsics.checkExpressionValueIsNotNull(tvTypeContent2, "tvTypeContent");
                tvTypeContent2.setText(PublishPaDateActivity.f31748b);
            }
        }
    }

    /* renamed from: o */
    public final void m7644o() {
        ChooseLouFenAddressActivity.C5504a aVar = ChooseLouFenAddressActivity.f29928a;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        ChooseLouFenAddressActivity.C5504a.m10399a(aVar, activity, null, false, false, 10, null);
    }

    @Nullable
    /* renamed from: a */
    public final List<PostImage> m7679a(@NotNull List<? extends BaseMedia> photoInfos) {
        Intrinsics.checkParameterIsNotNull(photoInfos, "photoInfos");
        ArrayList arrayList = new ArrayList();
        int size = photoInfos.size();
        int i = 0;
        while (i < size) {
            PostImage postImage = new PostImage();
            int i2 = i + 1;
            postImage.setIndex(i2);
            postImage.setLocalPath(((BaseMedia) photoInfos.get(i)).getPath());
            arrayList.add(postImage);
            i = i2;
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: a */
    public final String m7692a(float f) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String format = decimalFormat.format(Float.valueOf(f));
        Intrinsics.checkExpressionValueIsNotNull(format, "format.format(number)");
        return format;
    }

    /* renamed from: b */
    private final void m7672b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            m7642q();
            return;
        }
        showDialog("1/3\n上传视频中");
        HttpHelper2.m11293a().m11277a(file, "publish_video", new C6234x(), new C6235y());
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$uploadVideo$1", "Lcom/niming/weipa/net/AbsNoEHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$x */
    /* loaded from: classes2.dex */
    public static final class C6234x extends AbsNoEHttpCallback {
        C6234x() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.p296d.AbsNoEHttpCallback
        /* renamed from: a */
        protected void mo7626a(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String resultStr = result.getResultStr("file_path");
                PublishFloorModel a = PublishPaDateActivity.this.m7693a();
                if (a != null) {
                    a.setVideo(resultStr);
                }
                LogUtils.m31413b("uploadVideo  resultStr = " + resultStr);
                PublishPaDateActivity.this.m7642q();
            } else {
                Message obtainMessage = PublishPaDateActivity.this.f31766l.obtainMessage();
                obtainMessage.what = 5;
                obtainMessage.obj = result.getMessage();
                PublishPaDateActivity.this.f31766l.sendMessage(obtainMessage);
            }
            LogUtils.m31413b("uploadVideo onSuccess result = " + result.getData());
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", NotificationCompat.f4168al, "Lcom/lzy/okgo/model/Progress;", "kotlin.jvm.PlatformType", "uploadProgress"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$y */
    /* loaded from: classes2.dex */
    public static final class C6235y implements ProgressRequestBody.AbstractC5028b {
        C6235y() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.lzy.okgo.request.base.ProgressRequestBody.AbstractC5028b
        /* renamed from: a */
        public final void mo6041a(Progress progress) {
            LogUtils.m31413b("uploadProgress progress = " + progress.currentSize + ",fraction = " + (progress.fraction * 100));
            Message obtainMessage = PublishPaDateActivity.this.f31766l.obtainMessage();
            obtainMessage.obj = Float.valueOf(progress.fraction);
            obtainMessage.what = 4;
            PublishPaDateActivity.this.f31766l.sendMessage(obtainMessage);
        }
    }

    /* renamed from: p */
    private final void m7643p() {
        if (((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo)).getAdapter().getData().size() == 0) {
            m7642q();
            return;
        }
        BaseMedia baseMedia = ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo)).getAdapter().getData().get(0);
        Intrinsics.checkExpressionValueIsNotNull(baseMedia, "baseMedia");
        String path = baseMedia.getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "baseMedia.path");
        m7672b(path);
    }

    /* renamed from: q */
    public final void m7642q() {
        List<BaseMedia> item = ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages)).getAdapter().getData();
        if (item.size() == 0) {
            ToastUtils.m30052a("请选择图片", new Object[0]);
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(item, "item");
        m7671b(item);
    }

    /* renamed from: a */
    private final boolean m7680a(String str, List<? extends ImageMedia> list) {
        for (ImageMedia imageMedia : list) {
            if (Intrinsics.areEqual(str, imageMedia.getPath())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private final void m7671b(List<? extends BaseMedia> list) {
        List<PostImage> a = m7679a(list);
        showDialog("2/3\n上传图片中");
        this.f31762h = 0;
        this.f31763i = 0;
        this.f31764j = "";
        if (a == null) {
            Intrinsics.throwNpe();
        }
        int size = a.size();
        String str = C1918ak.m30650w() + File.separator + "compress";
        FileUtils.m28815e(str);
        for (int i = 0; i < size; i++) {
            PostImage postImage = a.get(i);
            if (this.f31760f) {
                PublishFloorModel publishFloorModel = this.f31758d;
                if (publishFloorModel == null) {
                    Intrinsics.throwNpe();
                }
                if (publishFloorModel.getLocalImages() != null) {
                    String localPath = postImage.getLocalPath();
                    Intrinsics.checkExpressionValueIsNotNull(localPath, "postImage.localPath");
                    PublishFloorModel publishFloorModel2 = this.f31758d;
                    if (publishFloorModel2 == null) {
                        Intrinsics.throwNpe();
                    }
                    List<ImageMedia> localImages = publishFloorModel2.getLocalImages();
                    Intrinsics.checkExpressionValueIsNotNull(localImages, "publishFloorModel!!.localImages");
                    if (m7680a(localPath, localImages)) {
                        this.f31762h++;
                        if (this.f31762h + this.f31763i == size) {
                            this.f31764j = this.f31764j + postImage.getLocalPath();
                            Message obtainMessage = this.f31766l.obtainMessage();
                            obtainMessage.what = 2;
                            obtainMessage.obj = this.f31764j;
                            this.f31766l.sendMessage(obtainMessage);
                        } else {
                            this.f31764j += postImage.getLocalPath() + ",";
                        }
                    }
                }
            }
            Luban.m480a(this).m462a(postImage.getLocalPath()).m453b(100).m452b(str).m460a(C6231v.f31783a).m457a(new C6232w(postImage, size)).m466a();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", FileDownloadModel.f27543e, "", "kotlin.jvm.PlatformType", "apply"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$v */
    /* loaded from: classes2.dex */
    public static final class C6231v implements CompressionPredicate {

        /* renamed from: a */
        public static final C6231v f31783a = new C6231v();

        C6231v() {
        }

        @Override // top.zibin.luban.CompressionPredicate
        /* renamed from: a */
        public final boolean mo484a(String str) {
            return !TextUtils.isEmpty(str) && new File(str).exists();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$uploadImage$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$w */
    /* loaded from: classes2.dex */
    public static final class C6232w implements OnCompressListener {

        /* renamed from: b */
        final /* synthetic */ PostImage f31785b;

        /* renamed from: c */
        final /* synthetic */ int f31786c;

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo441a() {
        }

        C6232w(PostImage postImage, int i) {
            PublishPaDateActivity.this = r1;
            this.f31785b = postImage;
            this.f31786c = i;
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo440a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            if (PublishPaDateActivity.this.m7669c()) {
                file.exists();
            }
            HttpHelper2.m11293a().m11278a(file, "publish_image", new C6233a());
        }

        /* compiled from: PublishPaDateActivity.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$uploadImage$2$onSuccess$1", "Lcom/niming/weipa/net/AbsNoEHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$w$a */
        /* loaded from: classes2.dex */
        public static final class C6233a extends AbsNoEHttpCallback {
            C6233a() {
                C6232w.this = r1;
            }

            @Override // com.niming.weipa.p296d.AbsNoEHttpCallback
            /* renamed from: a */
            protected void mo7626a(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                if (result.isOk()) {
                    PublishPaDateActivity.this.f31762h++;
                    PostImage postImage = C6232w.this.f31785b;
                    String result2 = result.getResult();
                    Intrinsics.checkExpressionValueIsNotNull(result2, "result.result");
                    postImage.setUrl(new Regex("\"").replace(result2, ""));
                    PublishPaDateActivity.this.showDialog("2/3\n上传图片中" + PublishPaDateActivity.this.f31762h + '/' + C6232w.this.f31786c);
                    if (PublishPaDateActivity.this.f31762h + PublishPaDateActivity.this.f31763i == C6232w.this.f31786c) {
                        PublishPaDateActivity publishPaDateActivity = PublishPaDateActivity.this;
                        publishPaDateActivity.f31764j = publishPaDateActivity.f31764j + result.getResultStr("file_path");
                        Message obtainMessage = PublishPaDateActivity.this.f31766l.obtainMessage();
                        obtainMessage.what = 2;
                        obtainMessage.obj = PublishPaDateActivity.this.f31764j;
                        PublishPaDateActivity.this.f31766l.sendMessage(obtainMessage);
                        return;
                    }
                    PublishPaDateActivity.this.f31764j = PublishPaDateActivity.this.f31764j + result.getResultStr("file_path") + ",";
                    return;
                }
                PublishPaDateActivity.this.f31763i++;
                if (PublishPaDateActivity.this.f31762h + PublishPaDateActivity.this.f31763i == C6232w.this.f31786c) {
                    PublishPaDateActivity.this.f31766l.sendEmptyMessage(3);
                }
            }
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo439a(@NotNull Throwable e) {
            Intrinsics.checkParameterIsNotNull(e, "e");
            LogUtils.m31414b("niming", "===压缩失败" + e.getLocalizedMessage());
        }
    }

    /* renamed from: d */
    public final void m7663d(PublishFloorModel publishFloorModel) {
        if (this.f31760f) {
            HttpHelper2.m11293a().m11279a(publishFloorModel, String.valueOf(publishFloorModel != null ? Integer.valueOf(publishFloorModel.getId()) : null), this.f31767m);
        } else {
            HttpHelper2.m11293a().m11280a(publishFloorModel, this.f31767m);
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$floorHttpResult$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.publish.PublishPaDateActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6211b extends AbsHttpCallback {
        C6211b() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PublishFloorModel parseObject = (PublishFloorModel) JSONUtil.m12169a(result.getData(), PublishFloorModel.class);
                if (PublishPaDateActivity.this.m7664d()) {
                    PublishFloorModel b = PublishPaDateActivity.this.m7677b();
                    if (b != null) {
                        PublishDateDao.INSTANCE.deleteByCreateTime(b.getCreateTime());
                    }
                    PublishFloorModel a = PublishPaDateActivity.this.m7693a();
                    if (a != null) {
                        a.setCreateTime(System.currentTimeMillis());
                    }
                }
                PublishPaDateActivity.this.finish();
                PublishPaDateActivity publishPaDateActivity = PublishPaDateActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                publishPaDateActivity.m7660e(parseObject);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            PublishPaDateActivity.this.dismissDialog();
        }
    }

    /* renamed from: a */
    public final void m7689a(@NotNull AbsHttpCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31767m = aVar;
    }

    @NotNull
    /* renamed from: e */
    public final AbsHttpCallback m7661e() {
        return this.f31767m;
    }

    /* renamed from: e */
    public final void m7660e(PublishFloorModel publishFloorModel) {
        String str;
        String str2;
        if (publishFloorModel.getIs_attest() == 1) {
            str2 = "已发布，预计5分钟后在约啪展示…";
            str = "";
        } else {
            str2 = "已发布，审核通过后在约啪展示";
            str = "温馨提示：获得官方认证的发布者，发布\n信息无需审核直接展示，快去认证吧";
        }
        OrderSuccessActivity.Build btnTwoClick = new OrderSuccessActivity.Build(this.f31760f ? "更新成功" : "发布成功", str2, str, "继续发布", "我的约啪").setBtnOneClick((Function1<? super Activity, Unit>) C6226q.f31778a).setBtnTwoClick((Function1<? super Activity, Unit>) C6227r.f31779a);
        OrderSuccessActivity.C6206a aVar = OrderSuccessActivity.f31740a;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.m7698a(activity, btnTwoClick);
    }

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
            if (str.length() > 0) {
                TextView tvAddressContent = (TextView) m7691a(C5205R.C5207id.tvAddressContent);
                Intrinsics.checkExpressionValueIsNotNull(tvAddressContent, "tvAddressContent");
                tvAddressContent.setText(str + '.' + str2);
            } else {
                TextView tvAddressContent2 = (TextView) m7691a(C5205R.C5207id.tvAddressContent);
                Intrinsics.checkExpressionValueIsNotNull(tvAddressContent2, "tvAddressContent");
                tvAddressContent2.setText(String.valueOf(str2));
            }
            LogUtils.m31413b("province = " + str + "  city = " + str2);
        } else if (i == 1) {
            ArrayList<BaseMedia> a = Boxing.m31910a(intent);
            if (!ObjectUtils.m30709a((Collection) a) && a != null) {
                ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages)).setData(a);
            }
        } else if (i == 2) {
            if (intent == null) {
                Intrinsics.throwNpe();
            }
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(Boxing.f11935a);
            Intrinsics.checkExpressionValueIsNotNull(parcelableArrayListExtra, "data!!.getParcelableArra…ing.EXTRA_SELECTED_MEDIA)");
            ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages)).getAdapter().clear();
            ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMImages)).setData(parcelableArrayListExtra);
        } else if (i == 3) {
            ArrayList<BaseMedia> a2 = Boxing.m31910a(intent);
            if (a2 != null) {
                ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo)).setData(a2);
            }
        } else if (i == 4) {
            if (intent == null) {
                Intrinsics.throwNpe();
            }
            ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra(Boxing.f11935a);
            Intrinsics.checkExpressionValueIsNotNull(parcelableArrayListExtra2, "data!!.getParcelableArra…ing.EXTRA_SELECTED_MEDIA)");
            ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo)).getAdapter().clear();
            ((FeedbackImagePickView) m7691a(C5205R.C5207id.rvMMVideo)).setData(parcelableArrayListExtra2);
        }
    }
}
