package com.niming.weipa.p298ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.p101b.p102a.p103a.p109e.p110a.C1623a;
import com.alipay.sdk.util.C1708j;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.p137ui.BoxingActivity;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.UserUploadInfoModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.BannerImageAdapter;
import com.niming.weipa.p298ui.profile.activity.WorkManagerActivity;
import com.niming.weipa.p298ui.profile.adapter.DouyingSchoolAdapter;
import com.niming.weipa.p298ui.record_video.SelectVideoCoverActivity;
import com.niming.weipa.p298ui.vip.DiamondDetailDetailActivity;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.VideoClip;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.listener.OnPageChangeListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: CreationCenterActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 /2\u00020\u0001:\u0001/B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0016\u0010\u0019\u001a\u00020\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u0012\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\"\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\u0018\u0010'\u001a\u00020\u00152\b\u0010(\u001a\u0004\u0018\u00010\n2\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020\u0015H\u0002J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u000fH\u0002J\b\u0010-\u001a\u00020\u0015H\u0002J\b\u0010.\u001a\u00020\u0015H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u00060"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/CreationCenterActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/DouyingSchoolAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/DouyingSchoolAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/DouyingSchoolAdapter;)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "userUploadInfoModel", "Lcom/niming/weipa/model/UserUploadInfoModel;", "getUserUploadInfoModel", "()Lcom/niming/weipa/model/UserUploadInfoModel;", "setUserUploadInfoModel", "(Lcom/niming/weipa/model/UserUploadInfoModel;)V", "checkIsUploadPermission", "", "clickCamera", "getViewRes", "", "initBanner", "adList", "", "Lcom/niming/weipa/model/Ad2;", "initListener", "initRecyclerView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onOpenVideoEditPage", FileDownloadModel.f27543e, "isSelect", "", "openGallery", "renderUI", "uploadCan", "uploadInfo", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity */
/* loaded from: classes2.dex */
public final class CreationCenterActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5968a f31195a = new C5968a(null);

    /* renamed from: e */
    private static final int f31196e = 0;
    @Nullable

    /* renamed from: b */
    private DouyingSchoolAdapter f31197b;
    @Nullable

    /* renamed from: c */
    private UserUploadInfoModel f31198c;
    @NotNull

    /* renamed from: d */
    private String f31199d = "0";

    /* renamed from: f */
    private HashMap f31200f;

    @JvmStatic
    /* renamed from: a */
    public static final void m8569a(@NotNull Context context) {
        f31195a.m8546a(context);
    }

    /* renamed from: a */
    public View m8570a(int i) {
        if (this.f31200f == null) {
            this.f31200f = new HashMap();
        }
        View view = (View) this.f31200f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31200f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: d */
    public void m8555d() {
        HashMap hashMap = this.f31200f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_creation_center;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5973f extends Lambda implements Function1<TextView, Unit> {
        C5973f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8544a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8544a(TextView textView) {
            CreationCenterActivity.this.m8563a("1");
            CreationCenterActivity.this.m8551g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$g */
    /* loaded from: classes2.dex */
    public static final class C5974g extends Lambda implements Function1<TextView, Unit> {
        C5974g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8543a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8543a(TextView textView) {
            CreationCenterActivity.this.m8563a("0");
            CreationCenterActivity.this.m8551g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$h */
    /* loaded from: classes2.dex */
    public static final class C5975h extends Lambda implements Function1<TextView, Unit> {
        C5975h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8542a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8542a(TextView textView) {
            WorkManagerActivity.C6031a aVar = WorkManagerActivity.f31307b;
            Activity activity = CreationCenterActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m8353a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$i */
    /* loaded from: classes2.dex */
    public static final class C5976i extends Lambda implements Function1<ImageView, Unit> {
        C5976i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m8541a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8541a(ImageView imageView) {
            WorkManagerActivity.C6031a aVar = WorkManagerActivity.f31307b;
            Activity activity = CreationCenterActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m8353a(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$j */
    /* loaded from: classes2.dex */
    public static final class C5977j extends Lambda implements Function1<TextView, Unit> {
        C5977j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8540a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8540a(TextView textView) {
            DiamondDetailDetailActivity.C6431a aVar = DiamondDetailDetailActivity.f32231b;
            Activity activity = CreationCenterActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6991a(activity, DiamondDetailDetailActivity.f32231b.m6988c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$k */
    /* loaded from: classes2.dex */
    public static final class C5978k extends Lambda implements Function1<ImageView, Unit> {
        C5978k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m8539a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8539a(ImageView imageView) {
            DiamondDetailDetailActivity.C6431a aVar = DiamondDetailDetailActivity.f32231b;
            Activity activity = CreationCenterActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6991a(activity, DiamondDetailDetailActivity.f32231b.m6988c());
        }
    }

    @Nullable
    /* renamed from: a */
    public final DouyingSchoolAdapter m8571a() {
        return this.f31197b;
    }

    /* renamed from: a */
    public final void m8564a(@Nullable DouyingSchoolAdapter cVar) {
        this.f31197b = cVar;
    }

    /* renamed from: a */
    public final void m8568a(@Nullable UserUploadInfoModel userUploadInfoModel) {
        this.f31198c = userUploadInfoModel;
    }

    @Nullable
    /* renamed from: b */
    public final UserUploadInfoModel m8560b() {
        return this.f31198c;
    }

    /* renamed from: a */
    public final void m8563a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31199d = str;
    }

    @NotNull
    /* renamed from: c */
    public final String m8557c() {
        return this.f31199d;
    }

    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/CreationCenterActivity$Companion;", "", "()V", "REQUEST_CODE", "", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5968a {
        private C5968a() {
        }

        public /* synthetic */ C5968a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8546a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, CreationCenterActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) m8570a(C5205R.C5207id.titleView), "创作中心");
        ((TitleView) m8570a(C5205R.C5207id.titleView)).m11733a("提现", new View$OnClickListenerC5980m());
        m8552f();
        m8550h();
        m8553e();
    }

    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$m */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5980m implements View.OnClickListener {
        View$OnClickListenerC5980m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UserUploadInfoModel.DataBean data;
            ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
            Activity activity = CreationCenterActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            UserUploadInfoModel b = CreationCenterActivity.this.m8560b();
            bVar.m6614a(activity, (b == null || (data = b.getData()) == null) ? 0 : data.getDiamond());
        }
    }

    /* renamed from: e */
    private final void m8553e() {
        C6545i.m6557a((TextView) m8570a(C5205R.C5207id.tvUploadLongVideo), 0L, new C5973f(), 1, null);
        C6545i.m6557a((TextView) m8570a(C5205R.C5207id.tvUploadShortVideo), 0L, new C5974g(), 1, null);
        C6545i.m6557a((TextView) m8570a(C5205R.C5207id.tvWorkManager), 0L, new C5975h(), 1, null);
        C6545i.m6557a((ImageView) m8570a(C5205R.C5207id.ivArrowMore), 0L, new C5976i(), 1, null);
        C6545i.m6557a((TextView) m8570a(C5205R.C5207id.tvIncomeDetail), 0L, new C5977j(), 1, null);
        C6545i.m6557a((ImageView) m8570a(C5205R.C5207id.ivArrowMore2), 0L, new C5978k(), 1, null);
    }

    /* renamed from: f */
    private final void m8552f() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f31197b = new DouyingSchoolAdapter(activity);
        RecyclerView recyclerView = (RecyclerView) m8570a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f31197b);
        RecyclerView recyclerView2 = (RecyclerView) m8570a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.activity, 2));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(9.0f));
        fVar.m6066a(false);
        fVar.m6065b(true);
        ((RecyclerView) m8570a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        DouyingSchoolAdapter cVar = this.f31197b;
        if (cVar != null) {
            cVar.setOnItemClickListener(new C5979l());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$l */
    /* loaded from: classes2.dex */
    public static final class C5979l implements BaseAdapter.AbstractC5107a {
        C5979l() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            UserUploadInfoModel b;
            List<UserUploadInfoModel.BottomBean> bottom;
            UserUploadInfoModel.BottomBean bottomBean;
            String link;
            C5132b b2 = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.m12190c() && (b = CreationCenterActivity.this.m8560b()) != null && (bottom = b.getBottom()) != null && (bottomBean = bottom.get(i)) != null && (link = bottomBean.getLink()) != null) {
                Activity activity = CreationCenterActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                ActivityJumpUtil.m6610a(activity, link, false, false, 8, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    /* renamed from: a */
    private final void m8561a(List<? extends Ad2> list) {
        ArrayList a = CommonExt.m6539a(new String[0]);
        if (!list.isEmpty()) {
            for (Ad2 ad2 : list) {
                a.add(ad2.getCover());
            }
            if (a.size() == 0) {
                Banner banner = (Banner) m8570a(C5205R.C5207id.banner);
                Intrinsics.checkExpressionValueIsNotNull(banner, "banner");
                banner.setVisibility(8);
                View viewShadow = m8570a(C5205R.C5207id.viewShadow);
                Intrinsics.checkExpressionValueIsNotNull(viewShadow, "viewShadow");
                viewShadow.setVisibility(8);
                TextView tvBannerTitle = (TextView) m8570a(C5205R.C5207id.tvBannerTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvBannerTitle, "tvBannerTitle");
                tvBannerTitle.setVisibility(8);
                return;
            }
            Banner banner2 = (Banner) m8570a(C5205R.C5207id.banner);
            Intrinsics.checkExpressionValueIsNotNull(banner2, "banner");
            banner2.setVisibility(0);
            View viewShadow2 = m8570a(C5205R.C5207id.viewShadow);
            Intrinsics.checkExpressionValueIsNotNull(viewShadow2, "viewShadow");
            viewShadow2.setVisibility(0);
            TextView tvBannerTitle2 = (TextView) m8570a(C5205R.C5207id.tvBannerTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvBannerTitle2, "tvBannerTitle");
            tvBannerTitle2.setVisibility(0);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new BannerImageAdapter(a, 0.0f, 2, null);
            Banner banner3 = (Banner) m8570a(C5205R.C5207id.banner);
            if (banner3 != null) {
                banner3.addBannerLifecycleObserver(this);
                banner3.setIndicator(new CircleIndicator(this.activity));
                banner3.setAdapter((BannerImageAdapter) objectRef.element);
                banner3.addOnPageChangeListener(new C5971d(objectRef, list));
                TextView tvBannerTitle3 = (TextView) m8570a(C5205R.C5207id.tvBannerTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvBannerTitle3, "tvBannerTitle");
                tvBannerTitle3.setText(((Ad2) list.get(0)).getTitle());
                banner3.setOnBannerListener(new C5972e(objectRef, list));
            }
        }
    }

    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/CreationCenterActivity$initBanner$2$1", "Lcom/youth/banner/listener/OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5971d implements OnPageChangeListener {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f31204b;

        /* renamed from: c */
        final /* synthetic */ List f31205c;

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        C5971d(Ref.ObjectRef objectRef, List list) {
            this.f31204b = objectRef;
            this.f31205c = list;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            TextView tvBannerTitle = (TextView) CreationCenterActivity.this.m8570a(C5205R.C5207id.tvBannerTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvBannerTitle, "tvBannerTitle");
            tvBannerTitle.setText(((Ad2) this.f31205c.get(i)).getTitle());
        }
    }

    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/CreationCenterActivity$initBanner$2$2", "Lcom/youth/banner/listener/OnBannerListener;", "", "OnBannerClick", "", "str", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5972e implements OnBannerListener<String> {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f31207b;

        /* renamed from: c */
        final /* synthetic */ List f31208c;

        C5972e(Ref.ObjectRef objectRef, List list) {
            this.f31207b = objectRef;
            this.f31208c = list;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            Activity activity = CreationCenterActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            String link = ((Ad2) this.f31208c.get(i)).getLink();
            Intrinsics.checkExpressionValueIsNotNull(link, "adList[position].link");
            ActivityJumpUtil.m6610a(activity, link, false, false, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8559b(UserUploadInfoModel userUploadInfoModel) {
        List<Ad2> top2 = userUploadInfoModel.getTop();
        Intrinsics.checkExpressionValueIsNotNull(top2, "top");
        m8561a(top2);
        TextView tvLongVideoNum = (TextView) m8570a(C5205R.C5207id.tvLongVideoNum);
        Intrinsics.checkExpressionValueIsNotNull(tvLongVideoNum, "tvLongVideoNum");
        StringBuilder sb = new StringBuilder();
        sb.append("长视频 ");
        UserUploadInfoModel.DataBean data = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data, "data.data");
        sb.append(data.getLong_video());
        tvLongVideoNum.setText(sb.toString());
        TextView tvShortVideoNum = (TextView) m8570a(C5205R.C5207id.tvShortVideoNum);
        Intrinsics.checkExpressionValueIsNotNull(tvShortVideoNum, "tvShortVideoNum");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("短视频 ");
        UserUploadInfoModel.DataBean data2 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data2, "data.data");
        sb2.append(data2.getShort_video());
        tvShortVideoNum.setText(sb2.toString());
        TextView tvTotalIncomeDiamondNum = (TextView) m8570a(C5205R.C5207id.tvTotalIncomeDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvTotalIncomeDiamondNum, "tvTotalIncomeDiamondNum");
        UserUploadInfoModel.DataBean data3 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data3, "data.data");
        tvTotalIncomeDiamondNum.setText(String.valueOf(data3.getDiamond_bill()));
        TextView tvTotalIncomeBalanceNum = (TextView) m8570a(C5205R.C5207id.tvTotalIncomeBalanceNum);
        Intrinsics.checkExpressionValueIsNotNull(tvTotalIncomeBalanceNum, "tvTotalIncomeBalanceNum");
        UserUploadInfoModel.DataBean data4 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data4, "data.data");
        tvTotalIncomeBalanceNum.setText(String.valueOf(data4.getDiamond()));
        TextView tvFansNum = (TextView) m8570a(C5205R.C5207id.tvFansNum);
        Intrinsics.checkExpressionValueIsNotNull(tvFansNum, "tvFansNum");
        UserUploadInfoModel.DataBean data5 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data5, "data.data");
        tvFansNum.setText(String.valueOf(data5.getFans()));
        TextView tvPlayNum = (TextView) m8570a(C5205R.C5207id.tvPlayNum);
        Intrinsics.checkExpressionValueIsNotNull(tvPlayNum, "tvPlayNum");
        UserUploadInfoModel.DataBean data6 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data6, "data.data");
        tvPlayNum.setText(String.valueOf(data6.getPlay()));
        TextView tvLikeNum = (TextView) m8570a(C5205R.C5207id.tvLikeNum);
        Intrinsics.checkExpressionValueIsNotNull(tvLikeNum, "tvLikeNum");
        UserUploadInfoModel.DataBean data7 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data7, "data.data");
        tvLikeNum.setText(String.valueOf(data7.getLike()));
        TextView tvTodayUploadCount = (TextView) m8570a(C5205R.C5207id.tvTodayUploadCount);
        Intrinsics.checkExpressionValueIsNotNull(tvTodayUploadCount, "tvTodayUploadCount");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("今日视频上传次数");
        UserUploadInfoModel.DataBean data8 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data8, "data.data");
        sb3.append(data8.getUpload_count());
        sb3.append('/');
        UserUploadInfoModel.DataBean data9 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data9, "data.data");
        sb3.append(data9.getUpload_limit());
        sb3.append((char) 27425);
        tvTodayUploadCount.setText(sb3.toString());
        UserUploadInfoModel.DataBean data10 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data10, "data.data");
        String time = data10.getTime();
        Intrinsics.checkExpressionValueIsNotNull(time, "data.data.time");
        List split$default = StringsKt.split$default((CharSequence) time, new String[]{" "}, false, 0, 6, (Object) null);
        if (!split$default.isEmpty()) {
            TextView tvCurrentDate = (TextView) m8570a(C5205R.C5207id.tvCurrentDate);
            Intrinsics.checkExpressionValueIsNotNull(tvCurrentDate, "tvCurrentDate");
            tvCurrentDate.setText("数据截至：" + ((String) split$default.get(0)));
        }
        DouyingSchoolAdapter cVar = this.f31197b;
        if (cVar != null) {
            cVar.replaceAll(userUploadInfoModel.getBottom());
        }
    }

    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/CreationCenterActivity$uploadCan$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$n */
    /* loaded from: classes2.dex */
    public static final class C5981n extends AbsHttpCallback {
        C5981n() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                Integer num = (Integer) JSONUtil.m12169a(result.getData(), Integer.TYPE);
                if (num != null && num.intValue() == 1) {
                    CreationCenterActivity.this.m8549i();
                } else {
                    ToastUtils.m30052a("今日上传次数已用完", new Object[0]);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m8551g() {
        HttpHelper2.m11293a().m11239c(new C5981n());
    }

    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/CreationCenterActivity$uploadInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$o */
    /* loaded from: classes2.dex */
    public static final class C5982o extends AbsHttpCallback {
        C5982o() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                UserUploadInfoModel parseObject = (UserUploadInfoModel) JSONUtil.m12169a(result.getData(), UserUploadInfoModel.class);
                ConfigUtil a = ConfigUtil.m12047a();
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                UserUploadInfoModel.DataBean data = parseObject.getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "parseObject.data");
                a.m12043a(AbstractC5211a.f29102t, String.valueOf(data.getDiamond_limit()));
                CreationCenterActivity.this.m8568a(parseObject);
                CreationCenterActivity.this.m8559b(parseObject);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: h */
    private final void m8550h() {
        HttpHelper2.m11293a().m11253b(new C5982o());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, m3940d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/blankj/utilcode/util/UtilsTransActivity;", "kotlin.jvm.PlatformType", "shouldRequest", "Lcom/blankj/utilcode/util/PermissionUtils$OnRationaleListener$ShouldRequest;", "rationale"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5969b implements PermissionUtils.AbstractC1921b {

        /* renamed from: a */
        public static final C5969b f31201a = new C5969b();

        C5969b() {
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b
        public final void rationale(UtilsTransActivity utilsTransActivity, PermissionUtils.AbstractC1921b.AbstractC1922a aVar) {
            aVar.mo30608a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public final void m8549i() {
        PermissionUtils.m30623b(PermissionConstants.f12241i, PermissionConstants.f12234b, PermissionConstants.f12237e).m30641a(C5969b.f31201a).m30642a(new C5970c()).m30615e();
    }

    /* compiled from: CreationCenterActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/CreationCenterActivity$clickCamera$2", "Lcom/blankj/utilcode/util/PermissionUtils$FullCallback;", "onDenied", "", "permissionsDeniedForever", "", "", "permissionsDenied", "onGranted", "permissionsGranted", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.CreationCenterActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5970c implements PermissionUtils.AbstractC1920a {
        C5970c() {
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
        public void onGranted(@NotNull List<String> permissionsGranted) {
            Intrinsics.checkParameterIsNotNull(permissionsGranted, "permissionsGranted");
            CreationCenterActivity.this.m8548j();
        }

        @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
        public void onDenied(@NotNull List<String> permissionsDeniedForever, @NotNull List<String> permissionsDenied) {
            Intrinsics.checkParameterIsNotNull(permissionsDeniedForever, "permissionsDeniedForever");
            Intrinsics.checkParameterIsNotNull(permissionsDenied, "permissionsDenied");
            ToastUtils.m30052a("权限被拒绝！", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public final void m8548j() {
        m8547k();
    }

    /* renamed from: k */
    private final void m8547k() {
        BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.VIDEO);
        if (Intrinsics.areEqual(this.f31199d, "1")) {
            boxingConfig.m31837c(C1623a.f11057a);
        } else {
            boxingConfig.m31837c(15000);
            boxingConfig.m31835d(C1623a.f11057a);
        }
        boxingConfig.m31833e(1).m31831f(R.drawable.icon_img_placeholder).m31825i(R.drawable.icon_img_placeholder);
        Boxing.m31905a(boxingConfig).m31914a(this.activity, BoxingActivity.class).m31918a(this.activity, f31196e);
    }

    /* renamed from: a */
    public final void m8562a(@Nullable String str, boolean z) {
        UserUploadInfoModel.DataBean data;
        String a = VideoClip.m6619a(this.activity);
        if (FileUtils.m28826b(str, a)) {
            SelectVideoCoverActivity.C6242a aVar = SelectVideoCoverActivity.f31805c;
            Activity activity = this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            Activity activity2 = activity;
            String str2 = this.f31199d;
            UserUploadInfoModel userUploadInfoModel = this.f31198c;
            aVar.m7567a(activity2, a, str2, (userUploadInfoModel == null || (data = userUploadInfoModel.getData()) == null) ? IjkMediaCodecInfo.f37905e : data.getDiamond_limit(), (r12 & 16) != 0 ? false : false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == f31196e) {
            ArrayList<BaseMedia> a = Boxing.m31910a(intent);
            if (!ObjectUtils.m30709a((Collection) a)) {
                if (a == null) {
                    Intrinsics.throwNpe();
                }
                BaseMedia baseMedia = a.get(0);
                if (baseMedia == null) {
                    Intrinsics.throwNpe();
                }
                m8562a(baseMedia.getPath(), true);
            }
        } else if (i == 121 && i2 == 2223) {
            m8550h();
        }
    }
}
