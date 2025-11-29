package com.niming.weipa.ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.ui.BoxingActivity;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.m0;
import com.blankj.utilcode.util.z0;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.UserUploadInfoModel;
import com.niming.weipa.ui.profile.activity.WorkManagerActivity;
import com.niming.weipa.ui.record_video.SelectVideoCoverActivity;
import com.niming.weipa.ui.vip.DiamondDetailDetailActivity;
import com.niming.weipa.utils.d0;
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
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CreationCenterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 /2\u00020\u0001:\u0001/B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0016\u0010\u0019\u001a\u00020\u00152\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u0012\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\"\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\u0018\u0010'\u001a\u00020\u00152\b\u0010(\u001a\u0004\u0018\u00010\n2\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020\u0015H\u0002J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u000fH\u0002J\b\u0010-\u001a\u00020\u0015H\u0002J\b\u0010.\u001a\u00020\u0015H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u00060"}, d2 = {"Lcom/niming/weipa/ui/profile/activity/CreationCenterActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/DouyingSchoolAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/profile/adapter/DouyingSchoolAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/profile/adapter/DouyingSchoolAdapter;)V", "is_long", "", "()Ljava/lang/String;", "set_long", "(Ljava/lang/String;)V", "userUploadInfoModel", "Lcom/niming/weipa/model/UserUploadInfoModel;", "getUserUploadInfoModel", "()Lcom/niming/weipa/model/UserUploadInfoModel;", "setUserUploadInfoModel", "(Lcom/niming/weipa/model/UserUploadInfoModel;)V", "checkIsUploadPermission", "", "clickCamera", "getViewRes", "", "initBanner", "adList", "", "Lcom/niming/weipa/model/Ad2;", "initListener", "initRecyclerView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onOpenVideoEditPage", FileDownloadModel.E0, "isSelect", "", "openGallery", "renderUI", "uploadCan", "uploadInfo", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class CreationCenterActivity extends BaseActivity {
    private static final int s0 = 0;
    public static final a t0 = new a(null);
    @Nullable
    private com.niming.weipa.ui.profile.adapter.c o0;
    @Nullable
    private UserUploadInfoModel p0;
    @NotNull
    private String q0 = "0";
    private HashMap r0;

    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, CreationCenterActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b implements m0.d {

        /* renamed from: a  reason: collision with root package name */
        public static final b f8929a = new b();

        b() {
        }

        @Override // com.blankj.utilcode.util.m0.d
        public final void rationale(@NotNull UtilsTransActivity utilsTransActivity, @NotNull m0.d.a shouldRequest) {
            Intrinsics.checkParameterIsNotNull(utilsTransActivity, "<anonymous parameter 0>");
            Intrinsics.checkParameterIsNotNull(shouldRequest, "shouldRequest");
            shouldRequest.a(true);
        }
    }

    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c implements m0.b {
        c() {
        }

        @Override // com.blankj.utilcode.util.m0.b
        public void onDenied(@NotNull List<String> permissionsDeniedForever, @NotNull List<String> permissionsDenied) {
            Intrinsics.checkParameterIsNotNull(permissionsDeniedForever, "permissionsDeniedForever");
            Intrinsics.checkParameterIsNotNull(permissionsDenied, "permissionsDenied");
            ToastUtils.c("权限被拒绝！", new Object[0]);
        }

        @Override // com.blankj.utilcode.util.m0.b
        public void onGranted(@NotNull List<String> permissionsGranted) {
            Intrinsics.checkParameterIsNotNull(permissionsGranted, "permissionsGranted");
            CreationCenterActivity.this.h();
        }
    }

    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements OnPageChangeListener {
        final /* synthetic */ Ref.ObjectRef p0;
        final /* synthetic */ List q0;

        d(Ref.ObjectRef objectRef, List list) {
            this.p0 = objectRef;
            this.q0 = list;
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // com.youth.banner.listener.OnPageChangeListener
        public void onPageSelected(int i) {
            TextView tvBannerTitle = (TextView) CreationCenterActivity.this.a(R.id.tvBannerTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvBannerTitle, "tvBannerTitle");
            tvBannerTitle.setText(((Ad2) this.q0.get(i)).getTitle());
        }
    }

    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements OnBannerListener<String> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8932b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f8933c;

        e(Ref.ObjectRef objectRef, List list) {
            this.f8932b = objectRef;
            this.f8933c = list;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            Activity activity = ((com.niming.framework.base.BaseActivity) CreationCenterActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            String link = ((Ad2) this.f8933c.get(i)).getLink();
            Intrinsics.checkExpressionValueIsNotNull(link, "adList[position].link");
            com.niming.weipa.utils.b.a(activity, link, false, false, ((Ad2) this.f8933c.get(i)).getPosition(), 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends Lambda implements Function1<TextView, Unit> {
        f() {
            super(1);
        }

        public final void a(TextView textView) {
            CreationCenterActivity.this.b("1");
            CreationCenterActivity.this.m();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g extends Lambda implements Function1<TextView, Unit> {
        g() {
            super(1);
        }

        public final void a(TextView textView) {
            CreationCenterActivity.this.b("0");
            CreationCenterActivity.this.m();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends Lambda implements Function1<TextView, Unit> {
        h() {
            super(1);
        }

        public final void a(TextView textView) {
            WorkManagerActivity.a aVar = WorkManagerActivity.t0;
            Activity activity = ((com.niming.framework.base.BaseActivity) CreationCenterActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i extends Lambda implements Function1<ImageView, Unit> {
        i() {
            super(1);
        }

        public final void a(ImageView imageView) {
            WorkManagerActivity.a aVar = WorkManagerActivity.t0;
            Activity activity = ((com.niming.framework.base.BaseActivity) CreationCenterActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends Lambda implements Function1<TextView, Unit> {
        j() {
            super(1);
        }

        public final void a(TextView textView) {
            DiamondDetailDetailActivity.a aVar = DiamondDetailDetailActivity.v0;
            Activity activity = ((com.niming.framework.base.BaseActivity) CreationCenterActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, DiamondDetailDetailActivity.v0.c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k extends Lambda implements Function1<ImageView, Unit> {
        k() {
            super(1);
        }

        public final void a(ImageView imageView) {
            DiamondDetailDetailActivity.a aVar = DiamondDetailDetailActivity.v0;
            Activity activity = ((com.niming.framework.base.BaseActivity) CreationCenterActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, DiamondDetailDetailActivity.v0.c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class l implements a.b {
        l() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            UserUploadInfoModel d2;
            List<UserUploadInfoModel.BottomBean> bottom;
            UserUploadInfoModel.BottomBean bottomBean;
            String link;
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a() && (d2 = CreationCenterActivity.this.d()) != null && (bottom = d2.getBottom()) != null && (bottomBean = bottom.get(i)) != null && (link = bottomBean.getLink()) != null) {
                Activity activity = ((com.niming.framework.base.BaseActivity) CreationCenterActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                com.niming.weipa.utils.b.a(activity, link, false, false, "", 8, (Object) null);
            }
        }
    }

    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    static final class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UserUploadInfoModel.DataBean data;
            com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
            Activity activity = ((com.niming.framework.base.BaseActivity) CreationCenterActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            UserUploadInfoModel d2 = CreationCenterActivity.this.d();
            bVar.a(activity, (d2 == null || (data = d2.getData()) == null) ? 0 : data.getDiamond());
        }
    }

    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class n extends com.niming.weipa.e.a {
        n() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                Integer num = (Integer) com.niming.framework.b.g.b(result.getData(), Integer.TYPE);
                if (num != null && num.intValue() == 1) {
                    CreationCenterActivity.this.i();
                } else {
                    ToastUtils.c("今日上传次数已用完", new Object[0]);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* compiled from: CreationCenterActivity.kt */
    /* loaded from: classes2.dex */
    public static final class o extends com.niming.weipa.e.a {
        o() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                UserUploadInfoModel parseObject = (UserUploadInfoModel) com.niming.framework.b.g.b(result.getData(), UserUploadInfoModel.class);
                com.niming.framework.basedb.h a2 = com.niming.framework.basedb.h.a();
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                UserUploadInfoModel.DataBean data = parseObject.getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "parseObject.data");
                a2.a(com.niming.weipa.b.a.t, String.valueOf(data.getDiamond_limit()));
                CreationCenterActivity.this.a(parseObject);
                CreationCenterActivity.this.b(parseObject);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        t0.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        m0.c(PermissionConstants.i, PermissionConstants.f3438b, PermissionConstants.e).a(b.f8929a).a(new c()).a();
    }

    private final void j() {
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvUploadLongVideo), 0L, new f(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvUploadShortVideo), 0L, new g(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvWorkManager), 0L, new h(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivArrowMore), 0L, new i(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvIncomeDetail), 0L, new j(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivArrowMore2), 0L, new k(), 1, null);
    }

    private final void k() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.o0 = new com.niming.weipa.ui.profile.adapter.c(activity);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.o0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new GridLayoutManager(this.activity, 2));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(9.0f));
        fVar.b(false);
        fVar.d(true);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.ui.profile.adapter.c cVar = this.o0;
        if (cVar != null) {
            cVar.setOnItemClickListener(new l());
        }
    }

    private final void l() {
        BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.VIDEO);
        if (Intrinsics.areEqual(this.q0, "1")) {
            boxingConfig.i(c.a.c.a.a.e.d.a.f2668a);
        } else {
            boxingConfig.i(15000);
            boxingConfig.j(c.a.c.a.a.e.d.a.f2668a);
        }
        boxingConfig.d(1).f(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder).c(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder);
        com.bilibili.boxing.b.a(boxingConfig).a(this.activity, BoxingActivity.class).a(this.activity, s0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        com.niming.weipa.e.c.b().w(new n());
    }

    private final void n() {
        com.niming.weipa.e.c.b().y(new o());
    }

    public View a(int i2) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.r0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final String g() {
        return this.q0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_creation_center;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        initTitle((TitleView) a(R.id.titleView), "创作中心");
        ((TitleView) a(R.id.titleView)).b("提现", new m());
        k();
        n();
        j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == s0) {
            ArrayList<BaseMedia> a2 = com.bilibili.boxing.b.a(intent);
            if (!k0.a((Collection) a2)) {
                if (a2 == null) {
                    Intrinsics.throwNpe();
                }
                BaseMedia baseMedia = a2.get(0);
                if (baseMedia == null) {
                    Intrinsics.throwNpe();
                }
                a(baseMedia.getPath(), true);
            }
        } else if (i2 == 121 && i3 == 2223) {
            n();
        }
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.q0 = str;
    }

    @Nullable
    public final com.niming.weipa.ui.profile.adapter.c c() {
        return this.o0;
    }

    @Nullable
    public final UserUploadInfoModel d() {
        return this.p0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(UserUploadInfoModel userUploadInfoModel) {
        List split$default;
        List<Ad2> top2 = userUploadInfoModel.getTop();
        Intrinsics.checkExpressionValueIsNotNull(top2, "top");
        c(top2);
        TextView tvLongVideoNum = (TextView) a(R.id.tvLongVideoNum);
        Intrinsics.checkExpressionValueIsNotNull(tvLongVideoNum, "tvLongVideoNum");
        StringBuilder sb = new StringBuilder();
        sb.append("长视频 ");
        UserUploadInfoModel.DataBean data = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data, "data.data");
        sb.append(data.getLong_video());
        tvLongVideoNum.setText(sb.toString());
        TextView tvShortVideoNum = (TextView) a(R.id.tvShortVideoNum);
        Intrinsics.checkExpressionValueIsNotNull(tvShortVideoNum, "tvShortVideoNum");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("短视频 ");
        UserUploadInfoModel.DataBean data2 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data2, "data.data");
        sb2.append(data2.getShort_video());
        tvShortVideoNum.setText(sb2.toString());
        TextView tvTotalIncomeDiamondNum = (TextView) a(R.id.tvTotalIncomeDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvTotalIncomeDiamondNum, "tvTotalIncomeDiamondNum");
        UserUploadInfoModel.DataBean data3 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data3, "data.data");
        tvTotalIncomeDiamondNum.setText(String.valueOf(data3.getDiamond_bill()));
        TextView tvTotalIncomeBalanceNum = (TextView) a(R.id.tvTotalIncomeBalanceNum);
        Intrinsics.checkExpressionValueIsNotNull(tvTotalIncomeBalanceNum, "tvTotalIncomeBalanceNum");
        UserUploadInfoModel.DataBean data4 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data4, "data.data");
        tvTotalIncomeBalanceNum.setText(String.valueOf(data4.getDiamond()));
        TextView tvFansNum = (TextView) a(R.id.tvFansNum);
        Intrinsics.checkExpressionValueIsNotNull(tvFansNum, "tvFansNum");
        UserUploadInfoModel.DataBean data5 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data5, "data.data");
        tvFansNum.setText(String.valueOf(data5.getFans()));
        TextView tvPlayNum = (TextView) a(R.id.tvPlayNum);
        Intrinsics.checkExpressionValueIsNotNull(tvPlayNum, "tvPlayNum");
        UserUploadInfoModel.DataBean data6 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data6, "data.data");
        tvPlayNum.setText(String.valueOf(data6.getPlay()));
        TextView tvLikeNum = (TextView) a(R.id.tvLikeNum);
        Intrinsics.checkExpressionValueIsNotNull(tvLikeNum, "tvLikeNum");
        UserUploadInfoModel.DataBean data7 = userUploadInfoModel.getData();
        Intrinsics.checkExpressionValueIsNotNull(data7, "data.data");
        tvLikeNum.setText(String.valueOf(data7.getLike()));
        TextView tvTodayUploadCount = (TextView) a(R.id.tvTodayUploadCount);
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
        split$default = StringsKt__StringsKt.split$default((CharSequence) time, new String[]{" "}, false, 0, 6, (Object) null);
        if (!split$default.isEmpty()) {
            TextView tvCurrentDate = (TextView) a(R.id.tvCurrentDate);
            Intrinsics.checkExpressionValueIsNotNull(tvCurrentDate, "tvCurrentDate");
            tvCurrentDate.setText("数据截至：" + ((String) split$default.get(0)));
        }
        com.niming.weipa.ui.profile.adapter.c cVar = this.o0;
        if (cVar != null) {
            cVar.replaceAll(userUploadInfoModel.getBottom());
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, com.niming.weipa.ui.focus_on.adapter.c] */
    private final void c(List<? extends Ad2> list) {
        ArrayList a2 = com.niming.weipa.utils.j.a(new String[0]);
        if (!list.isEmpty()) {
            for (Ad2 ad2 : list) {
                a2.add(ad2.getCover());
            }
            if (a2.size() == 0) {
                Banner banner = (Banner) a(R.id.banner);
                Intrinsics.checkExpressionValueIsNotNull(banner, "banner");
                banner.setVisibility(8);
                View viewShadow = a(R.id.viewShadow);
                Intrinsics.checkExpressionValueIsNotNull(viewShadow, "viewShadow");
                viewShadow.setVisibility(8);
                TextView tvBannerTitle = (TextView) a(R.id.tvBannerTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvBannerTitle, "tvBannerTitle");
                tvBannerTitle.setVisibility(8);
                return;
            }
            Banner banner2 = (Banner) a(R.id.banner);
            Intrinsics.checkExpressionValueIsNotNull(banner2, "banner");
            banner2.setVisibility(0);
            View viewShadow2 = a(R.id.viewShadow);
            Intrinsics.checkExpressionValueIsNotNull(viewShadow2, "viewShadow");
            viewShadow2.setVisibility(0);
            TextView tvBannerTitle2 = (TextView) a(R.id.tvBannerTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvBannerTitle2, "tvBannerTitle");
            tvBannerTitle2.setVisibility(0);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new com.niming.weipa.ui.focus_on.adapter.c(a2, 0.0f, 2, null);
            Banner banner3 = (Banner) a(R.id.banner);
            if (banner3 != null) {
                banner3.addBannerLifecycleObserver(this);
                banner3.setIndicator(new CircleIndicator(this.activity));
                banner3.setAdapter((com.niming.weipa.ui.focus_on.adapter.c) objectRef.element);
                banner3.addOnPageChangeListener(new d(objectRef, list));
                TextView tvBannerTitle3 = (TextView) a(R.id.tvBannerTitle);
                Intrinsics.checkExpressionValueIsNotNull(tvBannerTitle3, "tvBannerTitle");
                tvBannerTitle3.setText(((Ad2) list.get(0)).getTitle());
                banner3.setOnBannerListener(new e(objectRef, list));
            }
        }
    }

    public final void a(@Nullable com.niming.weipa.ui.profile.adapter.c cVar) {
        this.o0 = cVar;
    }

    public final void a(@Nullable UserUploadInfoModel userUploadInfoModel) {
        this.p0 = userUploadInfoModel;
    }

    public final void a(@Nullable String str, boolean z) {
        UserUploadInfoModel.DataBean data;
        String a2 = d0.a(this.activity);
        if (a0.a(str, a2)) {
            SelectVideoCoverActivity.a aVar = SelectVideoCoverActivity.y0;
            Activity activity = this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            String str2 = this.q0;
            UserUploadInfoModel userUploadInfoModel = this.p0;
            aVar.a(activity, a2, str2, (userUploadInfoModel == null || (data = userUploadInfoModel.getData()) == null) ? tv.danmaku.ijk.media.player.h.i : data.getDiamond_limit(), (r12 & 16) != 0 ? false : false);
        }
    }
}
