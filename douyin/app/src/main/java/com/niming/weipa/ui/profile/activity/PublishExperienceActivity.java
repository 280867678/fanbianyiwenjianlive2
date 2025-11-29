package com.niming.weipa.ui.profile.activity;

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
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing_impl.ui.BoxingActivity;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.l0;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.FloorOrderListModel;
import com.niming.weipa.model.PostImage;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.feedback.widget.FeedbackImagePickView;
import com.niming.weipa.ui.feedback.widget.b;
import com.niming.weipa.utils.CBoxingViewActivity;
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
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PublishExperienceActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 .2\u00020\u0001:\u0001.B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\u001c\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010 \u001a\u00020\u0016H\u0002J\b\u0010!\u001a\u00020\u0016H\u0002J\b\u0010\"\u001a\u00020\u0016H\u0002J\u0012\u0010#\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\"\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010+\u001a\u00020\u0016H\u0016J\b\u0010,\u001a\u00020\u0016H\u0002J\b\u0010-\u001a\u00020\u0016H\u0002J\u0016\u0010-\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/niming/weipa/ui/profile/activity/PublishExperienceActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "errorTemp", "", "floorOrderListModel", "Lcom/niming/weipa/model/FloorOrderListModel;", "getFloorOrderListModel", "()Lcom/niming/weipa/model/FloorOrderListModel;", "setFloorOrderListModel", "(Lcom/niming/weipa/model/FloorOrderListModel;)V", "handler", "Landroid/os/Handler;", "imagesLoaded", "", "postImages", "", "Lcom/niming/weipa/model/PostImage;", "successTemp", "checkData", "", "floorFeelCreate", "", "floor_post_id", "comment_msg", "comment_image", "order_sn", "floorFeelPublish", "getPostImages", "photoInfos", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "getViewRes", "initDescribe", "initLouFen", "initPickView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "showCheckSaveDialog", "uploadImage", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class PublishExperienceActivity extends BaseActivity {
    private static final int v0 = 1;
    private static final int w0 = 2;
    private static final int x0 = 2;
    private static final int y0 = 3;
    public static final a z0 = new a(null);
    @Nullable
    private FloorOrderListModel o0;
    private List<? extends PostImage> p0;
    private int q0;
    private int r0;
    private String s0 = "";
    private final Handler t0 = new Handler(new c());
    private HashMap u0;

    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull FloorOrderListModel floorOrderListModel) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(floorOrderListModel, "floorOrderListModel");
            context.startActivity(new Intent(context, PublishExperienceActivity.class).putExtra("floorOrderListModel", floorOrderListModel));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            PublishExperienceActivity.this.dismissDialog();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.c("发布成功", new Object[0]);
                PublishExperienceActivity.this.finish();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    static final class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 2) {
                Object obj = message.obj;
                if (obj != null) {
                    PublishExperienceActivity.this.showDialog("图片上传完成");
                    PublishExperienceActivity.this.b((String) obj);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (i == 3) {
                ToastUtils.b("图片上传失败", new Object[0]);
                PublishExperienceActivity.this.dismissDialog();
            }
            return false;
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements TextWatcher {
        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s) {
            Intrinsics.checkParameterIsNotNull(s, "s");
            TextView tvJinLin = (TextView) PublishExperienceActivity.this.a(R.id.tvJinLin);
            Intrinsics.checkExpressionValueIsNotNull(tvJinLin, "tvJinLin");
            tvJinLin.setText("经历描述(" + s.toString().length() + "/200)");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s, int i, int i2, int i3) {
            Intrinsics.checkParameterIsNotNull(s, "s");
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishExperienceActivity.this.onBackPressed();
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    static final class g extends Lambda implements Function1<TextView, Unit> {
        g() {
            super(1);
        }

        public final void a(TextView textView) {
            PublishExperienceActivity.this.k();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    static final class h extends Lambda implements Function1<View, Unit> {
        h() {
            super(1);
        }

        public final void a(View view) {
            KeyboardUtils.b((EditText) PublishExperienceActivity.this.a(R.id.etJinLiDes));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            a(view);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i implements AlterDialogFragment.b {
        i() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
            PublishExperienceActivity.this.finish();
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j implements top.zibin.luban.c {

        /* renamed from: a  reason: collision with root package name */
        public static final j f8960a = new j();

        j() {
        }

        @Override // top.zibin.luban.c
        public final boolean a(String str) {
            return !TextUtils.isEmpty(str);
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/niming/weipa/ui/profile/activity/PublishExperienceActivity$uploadImage$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class k implements top.zibin.luban.g {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PostImage f8962b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f8963c;

        /* compiled from: PublishExperienceActivity.kt */
        /* loaded from: classes2.dex */
        public static final class a extends com.niming.weipa.e.b {
            a() {
            }

            @Override // com.niming.weipa.e.b
            protected void onSuccess(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                if (result.isOk()) {
                    PublishExperienceActivity.this.q0++;
                    PostImage postImage = k.this.f8962b;
                    String result2 = result.getResult();
                    Intrinsics.checkExpressionValueIsNotNull(result2, "result.result");
                    postImage.setUrl(new Regex("\"").replace(result2, ""));
                    PublishExperienceActivity.this.showDialog("上传图片中" + PublishExperienceActivity.this.q0 + '/' + k.this.f8963c);
                    int i = PublishExperienceActivity.this.q0 + PublishExperienceActivity.this.r0;
                    k kVar = k.this;
                    if (i == kVar.f8963c) {
                        PublishExperienceActivity publishExperienceActivity = PublishExperienceActivity.this;
                        publishExperienceActivity.s0 = publishExperienceActivity.s0 + result.getResultStr("file_path");
                        Message obtainMessage = PublishExperienceActivity.this.t0.obtainMessage();
                        obtainMessage.what = 2;
                        obtainMessage.obj = PublishExperienceActivity.this.s0;
                        PublishExperienceActivity.this.t0.sendMessage(obtainMessage);
                        return;
                    }
                    PublishExperienceActivity.this.s0 = PublishExperienceActivity.this.s0 + result.getResultStr("file_path") + ",";
                    return;
                }
                PublishExperienceActivity.this.r0++;
                int i2 = PublishExperienceActivity.this.q0 + PublishExperienceActivity.this.r0;
                k kVar2 = k.this;
                if (i2 == kVar2.f8963c) {
                    PublishExperienceActivity.this.t0.sendEmptyMessage(3);
                }
            }
        }

        k(PostImage postImage, int i) {
            this.f8962b = postImage;
            this.f8963c = i;
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            com.niming.weipa.e.c.b().a(file, "publish_image", new a());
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

    @JvmStatic
    public static final void a(@NotNull Context context, @NotNull FloorOrderListModel floorOrderListModel) {
        z0.a(context, floorOrderListModel);
    }

    private final void g() {
        ((EditText) a(R.id.etJinLiDes)).addTextChangedListener(new d());
    }

    private final void h() {
        FloorOrderListModel.FloorPostInfoBean floor_post_info;
        FloorOrderListModel.FloorPostInfoBean floor_post_info2;
        FloorOrderListModel.FloorPostInfoBean floor_post_info3;
        FloorOrderListModel.FloorPostInfoBean floor_post_info4;
        Activity activity = this.activity;
        FloorOrderListModel floorOrderListModel = this.o0;
        String str = null;
        com.niming.weipa.c.a.b(activity, (floorOrderListModel == null || (floor_post_info4 = floorOrderListModel.getFloor_post_info()) == null) ? null : floor_post_info4.getCover(), (ImageView) a(R.id.ivFloorAvatar));
        TextView tvContent = (TextView) a(R.id.tvContent);
        Intrinsics.checkExpressionValueIsNotNull(tvContent, "tvContent");
        FloorOrderListModel floorOrderListModel2 = this.o0;
        tvContent.setText((floorOrderListModel2 == null || (floor_post_info3 = floorOrderListModel2.getFloor_post_info()) == null) ? null : floor_post_info3.getTitle());
        TextView tvAddress = (TextView) a(R.id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        FloorOrderListModel floorOrderListModel3 = this.o0;
        tvAddress.setText((floorOrderListModel3 == null || (floor_post_info2 = floorOrderListModel3.getFloor_post_info()) == null) ? null : floor_post_info2.getServing_money());
        TextView tvAddress2 = (TextView) a(R.id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress2, "tvAddress");
        FloorOrderListModel floorOrderListModel4 = this.o0;
        if (!(floorOrderListModel4 == null || (floor_post_info = floorOrderListModel4.getFloor_post_info()) == null)) {
            str = floor_post_info.getPlace();
        }
        tvAddress2.setText(str);
    }

    private final void i() {
        ((FeedbackImagePickView) a(R.id.pickView)).setFeedbackImagePickAdapterListener(new e());
        ((FeedbackImagePickView) a(R.id.pickView)).setMaxCount(9);
    }

    private final void j() {
        AlterDialogFragment.z0.a("还未发布是否要退出", "留下", "离开").b(new i()).show(getSupportFragmentManager(), "AlterDialogFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        List<BaseMedia> item = ((FeedbackImagePickView) a(R.id.pickView)).getAdapter().getData();
        if (d()) {
            Intrinsics.checkExpressionValueIsNotNull(item, "item");
            d(item);
        }
    }

    public View a(int i2) {
        if (this.u0 == null) {
            this.u0 = new HashMap();
        }
        View view = (View) this.u0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.u0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.u0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_publish_experience;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        this.o0 = (FloorOrderListModel) getIntent().getSerializableExtra("floorOrderListModel");
        initTitle((TitleView) a(R.id.titleView), "发布体验");
        h();
        g();
        i();
        TitleView titleView = (TitleView) a(R.id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getBackLayout().setOnClickListener(new f());
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvPublish), 0L, new g(), 1, null);
        com.niming.weipa.utils.i.a(a(R.id.viewSpace), 0L, new h(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1) {
            ArrayList<BaseMedia> a2 = com.bilibili.boxing.b.a(intent);
            if (!k0.a((Collection) a2) && a2 != null) {
                ((FeedbackImagePickView) a(R.id.pickView)).setData(a2);
            }
        } else if (i2 == 2) {
            if (intent == null) {
                Intrinsics.throwNpe();
            }
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(com.bilibili.boxing.b.f3345b);
            Intrinsics.checkExpressionValueIsNotNull(parcelableArrayListExtra, "data!!.getParcelableArra…ing.EXTRA_SELECTED_MEDIA)");
            ((FeedbackImagePickView) a(R.id.pickView)).getAdapter().clear();
            ((FeedbackImagePickView) a(R.id.pickView)).setData(parcelableArrayListExtra);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        CharSequence trim;
        List<BaseMedia> data = ((FeedbackImagePickView) a(R.id.pickView)).getAdapter().getData();
        EditText etJinLiDes = (EditText) a(R.id.etJinLiDes);
        Intrinsics.checkExpressionValueIsNotNull(etJinLiDes, "etJinLiDes");
        String obj = etJinLiDes.getText().toString();
        if (obj != null) {
            trim = StringsKt__StringsKt.trim((CharSequence) obj);
            if (!(trim.toString().length() == 0) || !data.isEmpty()) {
                j();
            } else {
                super.onBackPressed();
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
    }

    private final boolean d() {
        CharSequence trim;
        List<BaseMedia> data = ((FeedbackImagePickView) a(R.id.pickView)).getAdapter().getData();
        EditText etJinLiDes = (EditText) a(R.id.etJinLiDes);
        Intrinsics.checkExpressionValueIsNotNull(etJinLiDes, "etJinLiDes");
        String obj = etJinLiDes.getText().toString();
        if (obj != null) {
            trim = StringsKt__StringsKt.trim((CharSequence) obj);
            if (trim.toString().length() == 0) {
                ToastUtils.c("请输入经历", new Object[0]);
                return false;
            } else if (!data.isEmpty()) {
                return true;
            } else {
                ToastUtils.c("请先选取照片", new Object[0]);
                return false;
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
    }

    @Nullable
    public final FloorOrderListModel c() {
        return this.o0;
    }

    @Nullable
    public final List<PostImage> c(@NotNull List<? extends BaseMedia> photoInfos) {
        Intrinsics.checkParameterIsNotNull(photoInfos, "photoInfos");
        ArrayList arrayList = new ArrayList();
        int size = photoInfos.size();
        int i2 = 0;
        while (i2 < size) {
            PostImage postImage = new PostImage();
            int i3 = i2 + 1;
            postImage.setIndex(i3);
            postImage.setLocalPath(((BaseMedia) photoInfos.get(i2)).getPath());
            arrayList.add(postImage);
            i2 = i3;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        CharSequence trim;
        FloorOrderListModel floorOrderListModel = this.o0;
        String str2 = null;
        String valueOf = String.valueOf(floorOrderListModel != null ? Integer.valueOf(floorOrderListModel.getFloor_post_id()) : null);
        EditText etJinLiDes = (EditText) a(R.id.etJinLiDes);
        Intrinsics.checkExpressionValueIsNotNull(etJinLiDes, "etJinLiDes");
        String obj = etJinLiDes.getText().toString();
        if (obj != null) {
            trim = StringsKt__StringsKt.trim((CharSequence) obj);
            String obj2 = trim.toString();
            FloorOrderListModel floorOrderListModel2 = this.o0;
            if (floorOrderListModel2 != null) {
                str2 = floorOrderListModel2.getOrder_sn();
            }
            a(valueOf, obj2, str, String.valueOf(str2));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    public final void a(@Nullable FloorOrderListModel floorOrderListModel) {
        this.o0 = floorOrderListModel;
    }

    private final void a(String str, String str2, String str3, String str4) {
        com.niming.weipa.e.c.b().a(str, str2, str3, str4, new b());
    }

    private final void d(List<? extends BaseMedia> list) {
        this.p0 = c(list);
        this.q0 = 0;
        this.r0 = 0;
        showDialog("上传图片");
        List<? extends PostImage> list2 = this.p0;
        if (list2 == null) {
            Intrinsics.throwNpe();
        }
        int size = list2.size();
        String str = l0.g() + File.separator + "compress";
        a0.b(str);
        for (int i2 = 0; i2 < size; i2++) {
            List<? extends PostImage> list3 = this.p0;
            if (list3 == null) {
                Intrinsics.throwNpe();
            }
            PostImage postImage = (PostImage) list3.get(i2);
            top.zibin.luban.f.d(this).b(postImage.getLocalPath()).a(100).c(str).a(j.f8960a).a(new k(postImage, size)).b();
        }
    }

    /* compiled from: PublishExperienceActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements b.a {
        e() {
        }

        @Override // com.niming.weipa.ui.feedback.widget.b.a
        public void a() {
            KeyboardUtils.a((EditText) PublishExperienceActivity.this.a(R.id.etJinLiDes));
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            int e = ((FeedbackImagePickView) PublishExperienceActivity.this.a(R.id.pickView)).getAdapter().e() - ((FeedbackImagePickView) PublishExperienceActivity.this.a(R.id.pickView)).getAdapter().getData().size();
            if (e > 0) {
                boxingConfig.d(e).f(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder).c(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder);
                com.bilibili.boxing.b.a(boxingConfig).a(((com.niming.framework.base.BaseActivity) PublishExperienceActivity.this).activity, BoxingActivity.class).a(((com.niming.framework.base.BaseActivity) PublishExperienceActivity.this).activity, 1);
            }
        }

        @Override // com.niming.weipa.ui.feedback.widget.b.a
        public void a(@Nullable BaseMedia baseMedia, int i) {
            KeyboardUtils.a((EditText) PublishExperienceActivity.this.a(R.id.etJinLiDes));
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            boxingConfig.a(BoxingConfig.ViewMode.PRE_EDIT).d(((FeedbackImagePickView) PublishExperienceActivity.this.a(R.id.pickView)).getAdapter().e());
            com.bilibili.boxing.b a2 = com.bilibili.boxing.b.a(boxingConfig);
            Activity activity = ((com.niming.framework.base.BaseActivity) PublishExperienceActivity.this).activity;
            List<BaseMedia> data = ((FeedbackImagePickView) PublishExperienceActivity.this.a(R.id.pickView)).getAdapter().getData();
            if (data != null) {
                a2.a(activity, CBoxingViewActivity.class, (ArrayList) data, i).a(((com.niming.framework.base.BaseActivity) PublishExperienceActivity.this).activity, 2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<out com.bilibili.boxing.model.entity.BaseMedia?>");
        }
    }
}
