package com.niming.weipa.p298ui.profile.activity;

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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.alipay.sdk.util.C1708j;
import com.bilibili.boxing.Boxing;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.p137ui.BoxingActivity;
import com.blankj.utilcode.util.C1918ak;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.FloorOrderListModel;
import com.niming.weipa.model.PostImage;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.AbsNoEHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter;
import com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickView;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CBoxingViewActivity;
import com.wechat.gogogo_0423.R;
import java.io.File;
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
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

/* compiled from: PublishExperienceActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 .2\u00020\u0001:\u0001.B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\u001c\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010 \u001a\u00020\u0016H\u0002J\b\u0010!\u001a\u00020\u0016H\u0002J\b\u0010\"\u001a\u00020\u0016H\u0002J\u0012\u0010#\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\"\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010+\u001a\u00020\u0016H\u0016J\b\u0010,\u001a\u00020\u0016H\u0002J\b\u0010-\u001a\u00020\u0016H\u0002J\u0016\u0010-\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/PublishExperienceActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "errorTemp", "", "floorOrderListModel", "Lcom/niming/weipa/model/FloorOrderListModel;", "getFloorOrderListModel", "()Lcom/niming/weipa/model/FloorOrderListModel;", "setFloorOrderListModel", "(Lcom/niming/weipa/model/FloorOrderListModel;)V", "handler", "Landroid/os/Handler;", "imagesLoaded", "", "postImages", "", "Lcom/niming/weipa/model/PostImage;", "successTemp", "checkData", "", "floorFeelCreate", "", "floor_post_id", "comment_msg", "comment_image", "order_sn", "floorFeelPublish", "getPostImages", "photoInfos", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "getViewRes", "initDescribe", "initLouFen", "initPickView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "showCheckSaveDialog", "uploadImage", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity */
/* loaded from: classes2.dex */
public final class PublishExperienceActivity extends BaseActivity {

    /* renamed from: a */
    public static final C6017a f31279a = new C6017a(null);

    /* renamed from: h */
    private static final int f31280h = 1;

    /* renamed from: i */
    private static final int f31281i = 2;

    /* renamed from: j */
    private static final int f31282j = 2;

    /* renamed from: k */
    private static final int f31283k = 3;
    @Nullable

    /* renamed from: b */
    private FloorOrderListModel f31284b;

    /* renamed from: c */
    private List<? extends PostImage> f31285c;

    /* renamed from: d */
    private int f31286d;

    /* renamed from: e */
    private int f31287e;

    /* renamed from: f */
    private String f31288f = "";

    /* renamed from: g */
    private final Handler f31289g = new Handler(new C6019c());

    /* renamed from: l */
    private HashMap f31290l;

    @JvmStatic
    /* renamed from: a */
    public static final void m8416a(@NotNull Context context, @NotNull FloorOrderListModel floorOrderListModel) {
        f31279a.m8392a(context, floorOrderListModel);
    }

    /* renamed from: a */
    public View m8417a(int i) {
        if (this.f31290l == null) {
            this.f31290l = new HashMap();
        }
        View view = (View) this.f31290l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31290l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m8407b() {
        HashMap hashMap = this.f31290l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_publish_experience;
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$g */
    /* loaded from: classes2.dex */
    static final class C6023g extends Lambda implements Function1<TextView, Unit> {
        C6023g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8391a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8391a(TextView textView) {
            PublishExperienceActivity.this.m8394g();
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$h */
    /* loaded from: classes2.dex */
    static final class C6024h extends Lambda implements Function1<View, Unit> {
        C6024h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(View view) {
            m8390a(view);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8390a(View view) {
            KeyboardUtils.m30793a((EditText) PublishExperienceActivity.this.m8417a(C5205R.C5207id.etJinLiDes));
        }
    }

    @Nullable
    /* renamed from: a */
    public final FloorOrderListModel m8418a() {
        return this.f31284b;
    }

    /* renamed from: a */
    public final void m8415a(@Nullable FloorOrderListModel floorOrderListModel) {
        this.f31284b = floorOrderListModel;
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/PublishExperienceActivity$Companion;", "", "()V", "MSG_WHAT_UPLOAD_IMAGES_FAILED", "", "MSG_WHAT_UPLOAD_IMAGES_SUCCESS", "REQUEST_CODE", "REQUEST_VIEW_PICTURE", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "floorOrderListModel", "Lcom/niming/weipa/model/FloorOrderListModel;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6017a {
        private C6017a() {
        }

        public /* synthetic */ C6017a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8392a(@NotNull Context context, @NotNull FloorOrderListModel floorOrderListModel) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(floorOrderListModel, "floorOrderListModel");
            context.startActivity(new Intent(context, PublishExperienceActivity.class).putExtra("floorOrderListModel", floorOrderListModel));
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "msg", "Landroid/os/Message;", "kotlin.jvm.PlatformType", "handleMessage"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$c */
    /* loaded from: classes2.dex */
    static final class C6019c implements Handler.Callback {
        C6019c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            switch (message.what) {
                case 2:
                    Object obj = message.obj;
                    if (obj != null) {
                        PublishExperienceActivity.this.showDialog("图片上传完成");
                        PublishExperienceActivity.this.m8410a((String) obj);
                        break;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
                case 3:
                    ToastUtils.m30045b("图片上传失败", new Object[0]);
                    PublishExperienceActivity.this.dismissDialog();
                    break;
            }
            return false;
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.f31284b = (FloorOrderListModel) getIntent().getSerializableExtra("floorOrderListModel");
        initTitle((TitleView) m8417a(C5205R.C5207id.titleView), "发布体验");
        m8398e();
        m8400d();
        m8402c();
        TitleView titleView = (TitleView) m8417a(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getBackLayout().setOnClickListener(new View$OnClickListenerC6022f());
        C6545i.m6557a((TextView) m8417a(C5205R.C5207id.tvPublish), 0L, new C6023g(), 1, null);
        C6545i.m6557a(m8417a(C5205R.C5207id.viewSpace), 0L, new C6024h(), 1, null);
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$f */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC6022f implements View.OnClickListener {
        View$OnClickListenerC6022f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishExperienceActivity.this.onBackPressed();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        List<BaseMedia> data = ((FeedbackImagePickView) m8417a(C5205R.C5207id.pickView)).getAdapter().getData();
        EditText etJinLiDes = (EditText) m8417a(C5205R.C5207id.etJinLiDes);
        Intrinsics.checkExpressionValueIsNotNull(etJinLiDes, "etJinLiDes");
        String obj = etJinLiDes.getText().toString();
        if (obj != null) {
            if (!(StringsKt.trim((CharSequence) obj).toString().length() == 0) || !data.isEmpty()) {
                m8396f();
            } else {
                super.onBackPressed();
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/PublishExperienceActivity$initPickView$1", "Lcom/niming/weipa/ui/feedback/widget/FeedbackImagePickAdapter$FeedbackImagePickAdapterListener;", "clickAdd", "", "clickCell", "data", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$e */
    /* loaded from: classes2.dex */
    public static final class C6021e implements FeedbackImagePickAdapter.AbstractC5441a {
        C6021e() {
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter.AbstractC5441a
        /* renamed from: a */
        public void mo7633a() {
            KeyboardUtils.m30787b((EditText) PublishExperienceActivity.this.m8417a(C5205R.C5207id.etJinLiDes));
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            int a = ((FeedbackImagePickView) PublishExperienceActivity.this.m8417a(C5205R.C5207id.pickView)).getAdapter().m10695a() - ((FeedbackImagePickView) PublishExperienceActivity.this.m8417a(C5205R.C5207id.pickView)).getAdapter().getData().size();
            if (a > 0) {
                boxingConfig.m31833e(a).m31831f(R.drawable.icon_img_placeholder).m31825i(R.drawable.icon_img_placeholder);
                Boxing.m31905a(boxingConfig).m31914a(PublishExperienceActivity.this.activity, BoxingActivity.class).m31918a(PublishExperienceActivity.this.activity, 1);
            }
        }

        @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackImagePickAdapter.AbstractC5441a
        /* renamed from: a */
        public void mo7632a(@Nullable BaseMedia baseMedia, int i) {
            KeyboardUtils.m30787b((EditText) PublishExperienceActivity.this.m8417a(C5205R.C5207id.etJinLiDes));
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            boxingConfig.m31843a(BoxingConfig.ViewMode.PRE_EDIT).m31833e(((FeedbackImagePickView) PublishExperienceActivity.this.m8417a(C5205R.C5207id.pickView)).getAdapter().m10695a());
            Boxing a = Boxing.m31905a(boxingConfig);
            Activity activity = PublishExperienceActivity.this.activity;
            List<BaseMedia> data = ((FeedbackImagePickView) PublishExperienceActivity.this.m8417a(C5205R.C5207id.pickView)).getAdapter().getData();
            if (data != null) {
                a.m31912a(activity, CBoxingViewActivity.class, (ArrayList) data, i).m31918a(PublishExperienceActivity.this.activity, 2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<out com.bilibili.boxing.model.entity.BaseMedia?>");
        }
    }

    /* renamed from: c */
    private final void m8402c() {
        ((FeedbackImagePickView) m8417a(C5205R.C5207id.pickView)).setFeedbackImagePickAdapterListener(new C6021e());
        ((FeedbackImagePickView) m8417a(C5205R.C5207id.pickView)).setMaxCount(9);
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/PublishExperienceActivity$initDescribe$1", "Landroid/text/TextWatcher;", "afterTextChanged", "", "s", "Landroid/text/Editable;", "beforeTextChanged", "", TtmlNode.f19458L, "", "count", "after", "onTextChanged", "before", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$d */
    /* loaded from: classes2.dex */
    public static final class C6020d implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        C6020d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            TextView tvJinLin = (TextView) PublishExperienceActivity.this.m8417a(C5205R.C5207id.tvJinLin);
            Intrinsics.checkExpressionValueIsNotNull(tvJinLin, "tvJinLin");
            tvJinLin.setText("经历描述(" + s.toString().length() + "/200)");
        }
    }

    /* renamed from: d */
    private final void m8400d() {
        ((EditText) m8417a(C5205R.C5207id.etJinLiDes)).addTextChangedListener(new C6020d());
    }

    /* renamed from: e */
    private final void m8398e() {
        FloorOrderListModel.FloorPostInfoBean floor_post_info;
        FloorOrderListModel.FloorPostInfoBean floor_post_info2;
        FloorOrderListModel.FloorPostInfoBean floor_post_info3;
        FloorOrderListModel.FloorPostInfoBean floor_post_info4;
        Activity activity = this.activity;
        FloorOrderListModel floorOrderListModel = this.f31284b;
        String str = null;
        ImageLoaderUtils.m11504c(activity, (floorOrderListModel == null || (floor_post_info4 = floorOrderListModel.getFloor_post_info()) == null) ? null : floor_post_info4.getCover(), (ImageView) m8417a(C5205R.C5207id.ivFloorAvatar));
        TextView tvContent = (TextView) m8417a(C5205R.C5207id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(tvContent, "tvContent");
        FloorOrderListModel floorOrderListModel2 = this.f31284b;
        tvContent.setText((floorOrderListModel2 == null || (floor_post_info3 = floorOrderListModel2.getFloor_post_info()) == null) ? null : floor_post_info3.getTitle());
        TextView tvAddress = (TextView) m8417a(C5205R.C5207id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        FloorOrderListModel floorOrderListModel3 = this.f31284b;
        tvAddress.setText((floorOrderListModel3 == null || (floor_post_info2 = floorOrderListModel3.getFloor_post_info()) == null) ? null : floor_post_info2.getServing_money());
        TextView tvAddress2 = (TextView) m8417a(C5205R.C5207id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress2, "tvAddress");
        FloorOrderListModel floorOrderListModel4 = this.f31284b;
        if (!(floorOrderListModel4 == null || (floor_post_info = floorOrderListModel4.getFloor_post_info()) == null)) {
            str = floor_post_info.getPlace();
        }
        tvAddress2.setText(str);
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/PublishExperienceActivity$showCheckSaveDialog$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$i */
    /* loaded from: classes2.dex */
    public static final class C6025i implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
        }

        C6025i() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
            PublishExperienceActivity.this.finish();
        }
    }

    /* renamed from: f */
    private final void m8396f() {
        AlterDialogFragment.f29350e.m11122a("还未发布是否要退出", "留下", "离开").m11137b(new C6025i()).show(getSupportFragmentManager(), "AlterDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m8394g() {
        List<BaseMedia> item = ((FeedbackImagePickView) m8417a(C5205R.C5207id.pickView)).getAdapter().getData();
        if (m8393h()) {
            Intrinsics.checkExpressionValueIsNotNull(item, "item");
            m8403b(item);
        }
    }

    /* renamed from: h */
    private final boolean m8393h() {
        List<BaseMedia> data = ((FeedbackImagePickView) m8417a(C5205R.C5207id.pickView)).getAdapter().getData();
        EditText etJinLiDes = (EditText) m8417a(C5205R.C5207id.etJinLiDes);
        Intrinsics.checkExpressionValueIsNotNull(etJinLiDes, "etJinLiDes");
        String obj = etJinLiDes.getText().toString();
        if (obj != null) {
            if (StringsKt.trim((CharSequence) obj).toString().length() == 0) {
                ToastUtils.m30052a("请输入经历", new Object[0]);
                return false;
            } else if (!data.isEmpty()) {
                return true;
            } else {
                ToastUtils.m30052a("请先选取照片", new Object[0]);
                return false;
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
    }

    @Nullable
    /* renamed from: a */
    public final List<PostImage> m8408a(@NotNull List<? extends BaseMedia> photoInfos) {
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

    /* renamed from: b */
    private final void m8403b(List<? extends BaseMedia> list) {
        this.f31285c = m8408a(list);
        this.f31286d = 0;
        this.f31287e = 0;
        showDialog("上传图片");
        List<? extends PostImage> list2 = this.f31285c;
        if (list2 == null) {
            Intrinsics.throwNpe();
        }
        int size = list2.size();
        String str = C1918ak.m30650w() + File.separator + "compress";
        FileUtils.m28815e(str);
        for (int i = 0; i < size; i++) {
            List<? extends PostImage> list3 = this.f31285c;
            if (list3 == null) {
                Intrinsics.throwNpe();
            }
            PostImage postImage = (PostImage) list3.get(i);
            Luban.m480a(this).m462a(postImage.getLocalPath()).m453b(100).m452b(str).m460a(C6026j.f31297a).m457a(new C6027k(postImage, size)).m466a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", FileDownloadModel.f27543e, "", "kotlin.jvm.PlatformType", "apply"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$j */
    /* loaded from: classes2.dex */
    public static final class C6026j implements CompressionPredicate {

        /* renamed from: a */
        public static final C6026j f31297a = new C6026j();

        C6026j() {
        }

        @Override // top.zibin.luban.CompressionPredicate
        /* renamed from: a */
        public final boolean mo484a(String str) {
            return !TextUtils.isEmpty(str);
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/PublishExperienceActivity$uploadImage$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$k */
    /* loaded from: classes2.dex */
    public static final class C6027k implements OnCompressListener {

        /* renamed from: b */
        final /* synthetic */ PostImage f31299b;

        /* renamed from: c */
        final /* synthetic */ int f31300c;

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo441a() {
        }

        C6027k(PostImage postImage, int i) {
            this.f31299b = postImage;
            this.f31300c = i;
        }

        /* compiled from: PublishExperienceActivity.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/PublishExperienceActivity$uploadImage$2$onSuccess$1", "Lcom/niming/weipa/net/AbsNoEHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$k$a */
        /* loaded from: classes2.dex */
        public static final class C6028a extends AbsNoEHttpCallback {
            C6028a() {
            }

            @Override // com.niming.weipa.p296d.AbsNoEHttpCallback
            /* renamed from: a */
            protected void mo7626a(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                if (result.isOk()) {
                    PublishExperienceActivity.this.f31286d++;
                    PostImage postImage = C6027k.this.f31299b;
                    String result2 = result.getResult();
                    Intrinsics.checkExpressionValueIsNotNull(result2, "result.result");
                    postImage.setUrl(new Regex("\"").replace(result2, ""));
                    PublishExperienceActivity.this.showDialog("上传图片中" + PublishExperienceActivity.this.f31286d + '/' + C6027k.this.f31300c);
                    if (PublishExperienceActivity.this.f31286d + PublishExperienceActivity.this.f31287e == C6027k.this.f31300c) {
                        PublishExperienceActivity publishExperienceActivity = PublishExperienceActivity.this;
                        publishExperienceActivity.f31288f = publishExperienceActivity.f31288f + result.getResultStr("file_path");
                        Message obtainMessage = PublishExperienceActivity.this.f31289g.obtainMessage();
                        obtainMessage.what = 2;
                        obtainMessage.obj = PublishExperienceActivity.this.f31288f;
                        PublishExperienceActivity.this.f31289g.sendMessage(obtainMessage);
                        return;
                    }
                    PublishExperienceActivity.this.f31288f = PublishExperienceActivity.this.f31288f + result.getResultStr("file_path") + ",";
                    return;
                }
                PublishExperienceActivity.this.f31287e++;
                if (PublishExperienceActivity.this.f31286d + PublishExperienceActivity.this.f31287e == C6027k.this.f31300c) {
                    PublishExperienceActivity.this.f31289g.sendEmptyMessage(3);
                }
            }
        }

        @Override // top.zibin.luban.OnCompressListener
        /* renamed from: a */
        public void mo440a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            HttpHelper2.m11293a().m11278a(file, "publish_image", new C6028a());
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
    public final void m8410a(String str) {
        FloorOrderListModel floorOrderListModel = this.f31284b;
        String str2 = null;
        String valueOf = String.valueOf(floorOrderListModel != null ? Integer.valueOf(floorOrderListModel.getFloor_post_id()) : null);
        EditText etJinLiDes = (EditText) m8417a(C5205R.C5207id.etJinLiDes);
        Intrinsics.checkExpressionValueIsNotNull(etJinLiDes, "etJinLiDes");
        String obj = etJinLiDes.getText().toString();
        if (obj != null) {
            String obj2 = StringsKt.trim((CharSequence) obj).toString();
            FloorOrderListModel floorOrderListModel2 = this.f31284b;
            if (floorOrderListModel2 != null) {
                str2 = floorOrderListModel2.getOrder_sn();
            }
            m8409a(valueOf, obj2, str, String.valueOf(str2));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/PublishExperienceActivity$floorFeelCreate$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.PublishExperienceActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6018b extends AbsHttpCallback {
        C6018b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.m30052a("发布成功", new Object[0]);
                PublishExperienceActivity.this.finish();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            PublishExperienceActivity.this.dismissDialog();
        }
    }

    /* renamed from: a */
    private final void m8409a(String str, String str2, String str3, String str4) {
        HttpHelper2.m11293a().m11259a(str, str2, str3, str4, new C6018b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            ArrayList<BaseMedia> a = Boxing.m31910a(intent);
            if (!ObjectUtils.m30709a((Collection) a) && a != null) {
                ((FeedbackImagePickView) m8417a(C5205R.C5207id.pickView)).setData(a);
            }
        } else if (i == 2) {
            if (intent == null) {
                Intrinsics.throwNpe();
            }
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(Boxing.f11935a);
            Intrinsics.checkExpressionValueIsNotNull(parcelableArrayListExtra, "data!!.getParcelableArra…ing.EXTRA_SELECTED_MEDIA)");
            ((FeedbackImagePickView) m8417a(C5205R.C5207id.pickView)).getAdapter().clear();
            ((FeedbackImagePickView) m8417a(C5205R.C5207id.pickView)).setData(parcelableArrayListExtra);
        }
    }
}
