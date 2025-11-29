package com.niming.weipa.ui.publish;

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
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing.model.entity.impl.VideoMedia;
import com.bilibili.boxing_impl.ui.BoxingActivity;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.l0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.base.b;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.db.PublishDateDao;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.PostImage;
import com.niming.weipa.model.PublishFloorModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.notice.ListItemDialogFragment;
import com.niming.weipa.notice.TitleDialogFragment;
import com.niming.weipa.ui.feedback.widget.FeedbackImagePickView;
import com.niming.weipa.ui.feedback.widget.b;
import com.niming.weipa.ui.focus_on.activity.ChooseLouFenAddressActivity;
import com.niming.weipa.ui.profile.activity.MyDateActivity;
import com.niming.weipa.ui.publish.OrderSuccessActivity;
import com.niming.weipa.ui.publish.PlayVideoActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.CBoxingViewActivity;
import com.niming.weipa.widget.TipView;
import com.niming.weipa.widget.YEditText;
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
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PublishPaDateActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 K2\u00020\u0001:\u0001KB\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0012\u0010(\u001a\u00020'2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017H\u0002J\u000e\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+J\u001c\u0010,\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010$2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020.0$J\b\u0010/\u001a\u00020\u000eH\u0002J\b\u00100\u001a\u00020\u0004H\u0016J\b\u00101\u001a\u00020'H\u0002J\u0012\u00102\u001a\u00020'2\b\u00103\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u00104\u001a\u00020'H\u0002J\b\u00105\u001a\u00020'H\u0002J\u0012\u00106\u001a\u00020'2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\b\u00109\u001a\u00020'H\u0002J\u0010\u0010:\u001a\u00020'2\u0006\u0010;\u001a\u00020\u0017H\u0002J\"\u0010<\u001a\u00020'2\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u00042\b\u0010;\u001a\u0004\u0018\u00010?H\u0014J\b\u0010@\u001a\u00020'H\u0016J\u0010\u0010A\u001a\u00020'2\u0006\u0010B\u001a\u00020\u0010H\u0002J\b\u0010C\u001a\u00020'H\u0002J\u0010\u0010D\u001a\u00020'2\u0006\u0010E\u001a\u00020\u000eH\u0002J\b\u0010F\u001a\u00020'H\u0002J\b\u0010G\u001a\u00020'H\u0002J\b\u0010H\u001a\u00020'H\u0002J\u0016\u0010H\u001a\u00020'2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020.0$H\u0002J\b\u0010I\u001a\u00020'H\u0002J\u0010\u0010I\u001a\u00020'2\u0006\u0010J\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u000e\u0010\u001f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/niming/weipa/ui/publish/PublishPaDateActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "errorTemp", "", "floorHttpResult", "Lcom/niming/weipa/net/AbsHttpCallback;", "getFloorHttpResult", "()Lcom/niming/weipa/net/AbsHttpCallback;", "setFloorHttpResult", "(Lcom/niming/weipa/net/AbsHttpCallback;)V", "handler", "Landroid/os/Handler;", "imagesLoaded", "", "isDraft", "", "()Z", "setDraft", "(Z)V", "isUpdateFloor", "setUpdateFloor", "originPublishFloorModel", "Lcom/niming/weipa/model/PublishFloorModel;", "getOriginPublishFloorModel", "()Lcom/niming/weipa/model/PublishFloorModel;", "setOriginPublishFloorModel", "(Lcom/niming/weipa/model/PublishFloorModel;)V", "publishFloorModel", "getPublishFloorModel", "setPublishFloorModel", "serviceChange", "successTemp", "checkExistsImage", "imgUrl", "photoInfos", "", "Lcom/bilibili/boxing/model/entity/impl/ImageMedia;", "chooseAddress", "", "floorPublish", "getNoMoreThanTwoDigits", "number", "", "getPostImages", "Lcom/niming/weipa/model/PostImage;", "Lcom/bilibili/boxing/model/entity/BaseMedia;", "getRuleRate", "getViewRes", "initOption", "initResumeData", com.liulishuo.filedownloader.services.f.f7999b, "initRvMMImages", "initRvMMVideo", "initView", "savedInstanceState", "Landroid/os/Bundle;", "initViewTitle", "intentSuccessActivity", "data", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onBackPressed", "optionData", "isPublish", "saveDraft", "showCheckVipAlterDialog", FirebaseAnalytics.b.N, "showDraft", "showTypeDialog", "uploadImage", "uploadVideo", "videoUri", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class PublishPaDateActivity extends BaseActivity {
    private static final int A0 = 3;
    private static final int B0 = 4;
    private static final int C0 = 5;
    @NotNull
    public static final String D0 = "高端外围";
    @NotNull
    public static final String E0 = "楼凤洗浴";
    private static final int F0 = 1;
    private static final int G0 = 2;
    private static final int H0 = 3;
    private static final int I0 = 4;
    public static final a J0 = new a(null);
    private static final int z0 = 2;
    @Nullable
    private PublishFloorModel o0;
    @Nullable
    private PublishFloorModel p0;
    private boolean q0;
    private boolean r0;
    private int s0;
    private int t0;
    private String u0 = "";
    private int v0 = 1;
    private final Handler w0 = new Handler(new c());
    @NotNull
    private com.niming.weipa.e.a x0 = new b();
    private HashMap y0;

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public static /* synthetic */ void a(a aVar, Context context, PublishFloorModel publishFloorModel, boolean z, boolean z2, int i, Object obj) {
            if ((i & 2) != 0) {
                publishFloorModel = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                z2 = false;
            }
            aVar.a(context, publishFloorModel, z, z2);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Context context, @Nullable PublishFloorModel publishFloorModel, boolean z, boolean z2) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, PublishPaDateActivity.class);
            intent.putExtra("publishFloorModel", publishFloorModel);
            intent.putExtra("isUpdateFloor", z);
            intent.putExtra("isDraft", z2);
            context.startActivity(intent);
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            PublishPaDateActivity.this.dismissDialog();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                PublishFloorModel parseObject = (PublishFloorModel) com.niming.framework.b.g.b(result.getData(), PublishFloorModel.class);
                if (PublishPaDateActivity.this.h()) {
                    PublishFloorModel d2 = PublishPaDateActivity.this.d();
                    if (d2 != null) {
                        PublishDateDao.INSTANCE.deleteByCreateTime(d2.getCreateTime());
                    }
                    PublishFloorModel g = PublishPaDateActivity.this.g();
                    if (g != null) {
                        g.setCreateTime(System.currentTimeMillis());
                    }
                }
                PublishPaDateActivity.this.finish();
                PublishPaDateActivity publishPaDateActivity = PublishPaDateActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                publishPaDateActivity.e(parseObject);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    static final class c implements Handler.Callback {
        c() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            List split$default;
            int i = message.what;
            if (i == 2) {
                Object obj = message.obj;
                if (obj != null) {
                    String str = (String) obj;
                    PublishPaDateActivity.this.showDialog("2/3\n图片上传完成");
                    PublishFloorModel g = PublishPaDateActivity.this.g();
                    if (g != null) {
                        g.setImages(str);
                    }
                    PublishFloorModel g2 = PublishPaDateActivity.this.g();
                    if (g2 != null) {
                        split$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{','}, false, 0, 6, (Object) null);
                        g2.setCover((String) split$default.get(0));
                    }
                    PublishPaDateActivity.this.showDialog("3/3\n正在发布...");
                    PublishPaDateActivity publishPaDateActivity = PublishPaDateActivity.this;
                    publishPaDateActivity.c(publishPaDateActivity.g());
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (i == 3) {
                ToastUtils.b("图片上传失败", new Object[0]);
                PublishPaDateActivity.this.dismissDialog();
            } else if (i == 4) {
                Object obj2 = message.obj;
                if (obj2 != null) {
                    String a2 = PublishPaDateActivity.this.a(((Float) obj2).floatValue() * 100);
                    PublishPaDateActivity publishPaDateActivity2 = PublishPaDateActivity.this;
                    publishPaDateActivity2.showDialog("1/3\n上传进度" + a2 + '%');
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                }
            } else if (i == 5) {
                Object obj3 = message.obj;
                if (obj3 != null) {
                    PublishPaDateActivity.this.dismissDialog();
                    ToastUtils.c((String) obj3, new Object[0]);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
            }
            return false;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements View.OnClickListener {
        d() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishPaDateActivity.this.d(true);
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        public final void a(TextView textView) {
            PublishPaDateActivity.this.r();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        public final void a(TextView textView) {
            PublishPaDateActivity.this.r();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g extends Lambda implements Function1<ImageView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        public final void a(ImageView imageView) {
            PublishPaDateActivity.this.r();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        public final void a(TextView textView) {
            PublishPaDateActivity.this.j();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i extends Lambda implements Function1<TextView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        public final void a(TextView textView) {
            PublishPaDateActivity.this.j();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends Lambda implements Function1<ImageView, Unit> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j() {
            super(1);
            PublishPaDateActivity.this = r1;
        }

        public final void a(ImageView imageView) {
            PublishPaDateActivity.this.j();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k implements TextWatcher {
        k() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable editable) {
            if (String.valueOf(editable).length() == 0) {
                TextView etDiKouNum = (TextView) PublishPaDateActivity.this.a(R.id.etDiKouNum);
                Intrinsics.checkExpressionValueIsNotNull(etDiKouNum, "etDiKouNum");
                etDiKouNum.setText("");
            } else if (Float.parseFloat(String.valueOf(editable)) < 0) {
                ToastUtils.c("钻石数量不能小于0", new Object[0]);
            } else if (PublishPaDateActivity.this.v0 != 0) {
                TextView etDiKouNum2 = (TextView) PublishPaDateActivity.this.a(R.id.etDiKouNum);
                Intrinsics.checkExpressionValueIsNotNull(etDiKouNum2, "etDiKouNum");
                etDiKouNum2.setText(String.valueOf(Float.parseFloat(String.valueOf(editable)) / PublishPaDateActivity.this.v0));
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class l implements TextWatcher {
        l() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable editable) {
            CharSequence trim;
            TextView tvTitleStr = (TextView) PublishPaDateActivity.this.a(R.id.tvTitleStr);
            Intrinsics.checkExpressionValueIsNotNull(tvTitleStr, "tvTitleStr");
            StringBuilder sb = new StringBuilder();
            sb.append("标题信息(");
            String valueOf = String.valueOf(editable);
            if (valueOf != null) {
                trim = StringsKt__StringsKt.trim((CharSequence) valueOf);
                sb.append(trim.toString().length());
                sb.append("/20)");
                tvTitleStr.setText(sb.toString());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class m implements TextWatcher {
        m() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable editable) {
            CharSequence trim;
            TextView tvDetailDes = (TextView) PublishPaDateActivity.this.a(R.id.tvDetailDes);
            Intrinsics.checkExpressionValueIsNotNull(tvDetailDes, "tvDetailDes");
            StringBuilder sb = new StringBuilder();
            sb.append("详细描述*(");
            String valueOf = String.valueOf(editable);
            if (valueOf != null) {
                trim = StringsKt__StringsKt.trim((CharSequence) valueOf);
                sb.append(trim.toString().length());
                sb.append("/200)");
                tvDetailDes.setText(sb.toString());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class p implements View.OnClickListener {
        p() {
            PublishPaDateActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishPaDateActivity.this.onBackPressed();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class q extends Lambda implements Function1<Activity, Unit> {
        public static final q o0 = new q();

        q() {
            super(1);
        }

        public final void a(@NotNull Activity it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            a.a(PublishPaDateActivity.J0, it, null, false, false, 14, null);
            it.finish();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Activity activity) {
            a(activity);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class r extends Lambda implements Function1<Activity, Unit> {
        public static final r o0 = new r();

        r() {
            super(1);
        }

        public final void a(@NotNull Activity it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyDateActivity.r0.a(it);
            it.finish();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Activity activity) {
            a(activity);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class s implements AlterDialogFragment.b {
        s() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            VipDetailActivity4.a aVar = VipDetailActivity4.t0;
            Activity activity = ((com.niming.framework.base.BaseActivity) PublishPaDateActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class t implements TitleDialogFragment.b {
        t() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.notice.TitleDialogFragment.b
        public void a() {
            PublishPaDateActivity.this.finish();
        }

        @Override // com.niming.weipa.notice.TitleDialogFragment.b
        public void b() {
            PublishPaDateActivity.this.p();
            PublishPaDateActivity.this.finish();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class u implements ListItemDialogFragment.c {
        u() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.notice.ListItemDialogFragment.c
        public void a(int i) {
            if (i == 0) {
                TextView tvTypeContent = (TextView) PublishPaDateActivity.this.a(R.id.tvTypeContent);
                Intrinsics.checkExpressionValueIsNotNull(tvTypeContent, "tvTypeContent");
                tvTypeContent.setText(PublishPaDateActivity.D0);
            } else if (i == 1) {
                TextView tvTypeContent2 = (TextView) PublishPaDateActivity.this.a(R.id.tvTypeContent);
                Intrinsics.checkExpressionValueIsNotNull(tvTypeContent2, "tvTypeContent");
                tvTypeContent2.setText(PublishPaDateActivity.E0);
            }
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class v implements top.zibin.luban.c {

        /* renamed from: a */
        public static final v f9079a = new v();

        v() {
        }

        @Override // top.zibin.luban.c
        public final boolean a(String str) {
            return !TextUtils.isEmpty(str) && new File(str).exists();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class x extends com.niming.weipa.e.b {
        x() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.e.b
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String resultStr = result.getResultStr("file_path");
                PublishFloorModel g = PublishPaDateActivity.this.g();
                if (g != null) {
                    g.setVideo(resultStr);
                }
                LogUtils.b("uploadVideo  resultStr = " + resultStr);
                PublishPaDateActivity.this.s();
            } else {
                Message obtainMessage = PublishPaDateActivity.this.w0.obtainMessage();
                obtainMessage.what = 5;
                obtainMessage.obj = result.getMessage();
                PublishPaDateActivity.this.w0.sendMessage(obtainMessage);
            }
            LogUtils.b("uploadVideo onSuccess result = " + result.getData());
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class y implements b.c {
        y() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.lzy.okgo.request.base.b.c
        public final void uploadProgress(Progress progress) {
            LogUtils.b("uploadProgress progress = " + progress.currentSize + ",fraction = " + (progress.fraction * 100));
            Message obtainMessage = PublishPaDateActivity.this.w0.obtainMessage();
            obtainMessage.obj = Float.valueOf(progress.fraction);
            obtainMessage.what = 4;
            PublishPaDateActivity.this.w0.sendMessage(obtainMessage);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, @Nullable PublishFloorModel publishFloorModel, boolean z, boolean z2) {
        J0.a(context, publishFloorModel, z, z2);
    }

    private final String k() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        Intrinsics.checkExpressionValueIsNotNull(authLoginDeviceModel, "authLoginDeviceModel");
        AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
        Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
        AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
        Intrinsics.checkExpressionValueIsNotNull(rule, "authLoginDeviceModel.config.rule");
        String service_change = rule.getService_change();
        return service_change != null ? service_change : "1";
    }

    private final void l() {
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvType), 0L, new e(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvTypeContent), 0L, new f(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivTypeArrow), 0L, new g(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvAddress), 0L, new h(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvAddressContent), 0L, new i(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(R.id.ivAddressArrow), 0L, new j(), 1, null);
        TextView tvTip2 = (TextView) a(R.id.tvTip2);
        Intrinsics.checkExpressionValueIsNotNull(tvTip2, "tvTip2");
        tvTip2.setText("(服务定金:" + this.v0 + "钻石抵扣1元)");
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        if (userInfo2.getIs_user_auth() == 1) {
            YEditText etDiamondNum = (YEditText) a(R.id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum, "etDiamondNum");
            etDiamondNum.setFocusableInTouchMode(true);
            YEditText etDiamondNum2 = (YEditText) a(R.id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum2, "etDiamondNum");
            etDiamondNum2.setFocusable(true);
        } else {
            YEditText etDiamondNum3 = (YEditText) a(R.id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum3, "etDiamondNum");
            etDiamondNum3.setHint("认证用户才能设置钻石数呢");
            YEditText etDiamondNum4 = (YEditText) a(R.id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum4, "etDiamondNum");
            etDiamondNum4.setFocusable(false);
            YEditText etDiamondNum5 = (YEditText) a(R.id.etDiamondNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiamondNum5, "etDiamondNum");
            etDiamondNum5.setFocusableInTouchMode(false);
        }
        ((YEditText) a(R.id.etDiamondNum)).addTextChangedListener(new k());
        ((YEditText) a(R.id.etTitleContent)).addTextChangedListener(new l());
        ((YEditText) a(R.id.etTitleContent)).clearFocus();
        ((YEditText) a(R.id.etDetailDesContent)).addTextChangedListener(new m());
        ((TextView) a(R.id.tvPublish)).setOnClickListener(new d());
    }

    private final void m() {
        ((FeedbackImagePickView) a(R.id.rvMMImages)).setFeedbackImagePickAdapterListener(new n());
        ((FeedbackImagePickView) a(R.id.rvMMImages)).setMaxCount(5);
        if (this.q0) {
            PublishFloorModel publishFloorModel = this.o0;
            List<String> list = null;
            String images = publishFloorModel != null ? publishFloorModel.getImages() : null;
            if (images != null) {
                list = StringsKt__StringsKt.split$default((CharSequence) images, new String[]{","}, false, 0, 6, (Object) null);
            }
            ArrayList a2 = com.niming.weipa.utils.j.a(new ImageMedia[0]);
            if (list != null) {
                for (String str : list) {
                    ImageMedia imageMedia = new ImageMedia();
                    imageMedia.setPath(str);
                    a2.add(imageMedia);
                }
            }
            FeedbackImagePickView feedbackImagePickView = (FeedbackImagePickView) a(R.id.rvMMImages);
            if (a2 != null) {
                feedbackImagePickView.setData(a2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bilibili.boxing.model.entity.BaseMedia>");
        }
    }

    private final void n() {
        ((FeedbackImagePickView) a(R.id.rvMMVideo)).setFeedbackImagePickAdapterListener(new o());
        ((FeedbackImagePickView) a(R.id.rvMMVideo)).setMaxCount(1);
        if (this.q0) {
            PublishFloorModel publishFloorModel = this.o0;
            List<String> list = null;
            String video = publishFloorModel != null ? publishFloorModel.getVideo() : null;
            if (video != null) {
                list = StringsKt__StringsKt.split$default((CharSequence) video, new String[]{","}, false, 0, 6, (Object) null);
            }
            ArrayList a2 = com.niming.weipa.utils.j.a(new VideoMedia[0]);
            if (list != null) {
                for (String str : list) {
                    VideoMedia videoMedia = new VideoMedia();
                    videoMedia.setPath(str);
                    a2.add(videoMedia);
                }
            }
            FeedbackImagePickView feedbackImagePickView = (FeedbackImagePickView) a(R.id.rvMMVideo);
            if (a2 != null) {
                feedbackImagePickView.setData(a2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bilibili.boxing.model.entity.BaseMedia>");
        }
    }

    private final void o() {
        initTitle((TitleView) a(R.id.titleView), "发布约啪信息");
        TitleView titleView = (TitleView) a(R.id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        titleView.getBackLayout().setOnClickListener(new p());
        if (this.q0) {
            TextView tvPublish = (TextView) a(R.id.tvPublish);
            Intrinsics.checkExpressionValueIsNotNull(tvPublish, "tvPublish");
            tvPublish.setText("更新");
            return;
        }
        TextView tvPublish2 = (TextView) a(R.id.tvPublish);
        Intrinsics.checkExpressionValueIsNotNull(tvPublish2, "tvPublish");
        tvPublish2.setText("发布");
    }

    public final void p() {
        PublishFloorModel publishFloorModel = this.o0;
        if (publishFloorModel == null) {
            return;
        }
        if (this.r0) {
            PublishDateDao.INSTANCE.updateData(publishFloorModel);
        } else {
            PublishDateDao.INSTANCE.save(publishFloorModel);
        }
    }

    private final void q() {
        String str;
        String str2;
        String str3;
        if (this.r0) {
            str3 = "是否更新草稿 \n以便下次发布";
            str2 = "更新草稿";
            str = "更新";
        } else {
            str3 = "是否保存草稿 \n以便下次发布";
            str2 = "保存草稿";
            str = "保存";
        }
        TitleDialogFragment.a.a(TitleDialogFragment.A0, str3, str2, null, str, 4, null).b(new t()).show(getSupportFragmentManager(), "TitleDialogFragment");
    }

    public final void r() {
        ListItemDialogFragment.v0.a(com.niming.weipa.utils.j.a(D0, E0)).b(new u()).show(getSupportFragmentManager(), "showTypeDialog");
    }

    public final void s() {
        List<BaseMedia> item = ((FeedbackImagePickView) a(R.id.rvMMImages)).getAdapter().getData();
        if (item.size() == 0) {
            ToastUtils.c("请选择图片", new Object[0]);
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(item, "item");
        d(item);
    }

    private final void t() {
        if (((FeedbackImagePickView) a(R.id.rvMMVideo)).getAdapter().getData().size() == 0) {
            s();
            return;
        }
        BaseMedia baseMedia = ((FeedbackImagePickView) a(R.id.rvMMVideo)).getAdapter().getData().get(0);
        Intrinsics.checkExpressionValueIsNotNull(baseMedia, "baseMedia");
        String path = baseMedia.getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "baseMedia.path");
        c(path);
    }

    public View a(int i2) {
        if (this.y0 == null) {
            this.y0 = new HashMap();
        }
        View view = (View) this.y0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.y0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.y0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_publish_sex_date;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("publishFloorModel");
        this.q0 = getIntent().getBooleanExtra("isUpdateFloor", false);
        this.r0 = getIntent().getBooleanExtra("isDraft", false);
        this.v0 = Integer.parseInt(k());
        if (serializableExtra != null) {
            this.p0 = (PublishFloorModel) serializableExtra;
        }
        ((TipView) a(R.id.topView)).setTip("通过官方认证的发布者，发布信息无需审核，直接展示");
        o();
        m();
        n();
        l();
        PublishFloorModel publishFloorModel = this.p0;
        if (publishFloorModel != null) {
            this.o0 = publishFloorModel != null ? publishFloorModel.clone(publishFloorModel) : null;
            d(this.o0);
            return;
        }
        this.o0 = new PublishFloorModel();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        String str;
        String stringExtra;
        super.onActivityResult(i2, i3, intent);
        if (i2 == ChooseLouFenAddressActivity.x0.a() && i3 == ChooseLouFenAddressActivity.x0.b()) {
            String str2 = "";
            if (intent == null || (str = intent.getStringExtra("province")) == null) {
                str = str2;
            }
            if (!(intent == null || (stringExtra = intent.getStringExtra("city")) == null)) {
                str2 = stringExtra;
            }
            if (str.length() > 0) {
                TextView tvAddressContent = (TextView) a(R.id.tvAddressContent);
                Intrinsics.checkExpressionValueIsNotNull(tvAddressContent, "tvAddressContent");
                tvAddressContent.setText(str + '.' + str2);
            } else {
                TextView tvAddressContent2 = (TextView) a(R.id.tvAddressContent);
                Intrinsics.checkExpressionValueIsNotNull(tvAddressContent2, "tvAddressContent");
                tvAddressContent2.setText(String.valueOf(str2));
            }
            LogUtils.b("province = " + str + "  city = " + str2);
        } else if (i2 == 1) {
            ArrayList<BaseMedia> a2 = com.bilibili.boxing.b.a(intent);
            if (!k0.a((Collection) a2) && a2 != null) {
                ((FeedbackImagePickView) a(R.id.rvMMImages)).setData(a2);
            }
        } else if (i2 == 2) {
            if (intent == null) {
                Intrinsics.throwNpe();
            }
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(com.bilibili.boxing.b.f3345b);
            Intrinsics.checkExpressionValueIsNotNull(parcelableArrayListExtra, "data!!.getParcelableArra…ing.EXTRA_SELECTED_MEDIA)");
            ((FeedbackImagePickView) a(R.id.rvMMImages)).getAdapter().clear();
            ((FeedbackImagePickView) a(R.id.rvMMImages)).setData(parcelableArrayListExtra);
        } else if (i2 == 3) {
            ArrayList<BaseMedia> a3 = com.bilibili.boxing.b.a(intent);
            if (a3 != null) {
                ((FeedbackImagePickView) a(R.id.rvMMVideo)).setData(a3);
            }
        } else if (i2 == 4) {
            if (intent == null) {
                Intrinsics.throwNpe();
            }
            ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra(com.bilibili.boxing.b.f3345b);
            Intrinsics.checkExpressionValueIsNotNull(parcelableArrayListExtra2, "data!!.getParcelableArra…ing.EXTRA_SELECTED_MEDIA)");
            ((FeedbackImagePickView) a(R.id.rvMMVideo)).getAdapter().clear();
            ((FeedbackImagePickView) a(R.id.rvMMVideo)).setData(parcelableArrayListExtra2);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.q0) {
            super.onBackPressed();
            return;
        }
        boolean z = false;
        d(false);
        PublishFloorModel publishFloorModel = this.o0;
        if (publishFloorModel != null) {
            publishFloorModel.setLocalVideo(TypeIntrinsics.asMutableList(((FeedbackImagePickView) a(R.id.rvMMVideo)).getAdapter().getData()));
        }
        PublishFloorModel publishFloorModel2 = this.o0;
        if (publishFloorModel2 != null) {
            publishFloorModel2.setLocalImages(TypeIntrinsics.asMutableList(((FeedbackImagePickView) a(R.id.rvMMImages)).getAdapter().getData()));
        }
        boolean z2 = true;
        LogUtils.b("publishFloorModel = " + String.valueOf(this.o0));
        PublishFloorModel publishFloorModel3 = this.o0;
        PublishFloorModel publishFloorModel4 = this.o0;
        if (publishFloorModel4 != null) {
            z2 = publishFloorModel4.checkIsNull();
        }
        PublishFloorModel publishFloorModel5 = this.o0;
        if (publishFloorModel5 != null) {
            z = publishFloorModel5.checkIsSame(publishFloorModel5, this.p0);
        }
        if (z2 || z) {
            super.onBackPressed();
        } else {
            q();
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/niming/weipa/ui/publish/PublishPaDateActivity$uploadImage$2", "Ltop/zibin/luban/OnCompressListener;", "onError", "", "e", "", "onStart", "onSuccess", "file", "Ljava/io/File;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class w implements top.zibin.luban.g {

        /* renamed from: b */
        final /* synthetic */ PostImage f9081b;

        /* renamed from: c */
        final /* synthetic */ int f9082c;

        /* compiled from: PublishPaDateActivity.kt */
        /* loaded from: classes2.dex */
        public static final class a extends com.niming.weipa.e.b {
            a() {
                w.this = r1;
            }

            @Override // com.niming.weipa.e.b
            protected void onSuccess(@NotNull Result result) {
                Intrinsics.checkParameterIsNotNull(result, "result");
                if (result.isOk()) {
                    PublishPaDateActivity.this.s0++;
                    PostImage postImage = w.this.f9081b;
                    String result2 = result.getResult();
                    Intrinsics.checkExpressionValueIsNotNull(result2, "result.result");
                    postImage.setUrl(new Regex("\"").replace(result2, ""));
                    PublishPaDateActivity.this.showDialog("2/3\n上传图片中" + PublishPaDateActivity.this.s0 + '/' + w.this.f9082c);
                    int i = PublishPaDateActivity.this.s0 + PublishPaDateActivity.this.t0;
                    w wVar = w.this;
                    if (i == wVar.f9082c) {
                        PublishPaDateActivity publishPaDateActivity = PublishPaDateActivity.this;
                        publishPaDateActivity.u0 = publishPaDateActivity.u0 + result.getResultStr("file_path");
                        Message obtainMessage = PublishPaDateActivity.this.w0.obtainMessage();
                        obtainMessage.what = 2;
                        obtainMessage.obj = PublishPaDateActivity.this.u0;
                        PublishPaDateActivity.this.w0.sendMessage(obtainMessage);
                        return;
                    }
                    PublishPaDateActivity.this.u0 = PublishPaDateActivity.this.u0 + result.getResultStr("file_path") + ",";
                    return;
                }
                PublishPaDateActivity.this.t0++;
                int i2 = PublishPaDateActivity.this.s0 + PublishPaDateActivity.this.t0;
                w wVar2 = w.this;
                if (i2 == wVar2.f9082c) {
                    PublishPaDateActivity.this.w0.sendEmptyMessage(3);
                }
            }
        }

        w(PostImage postImage, int i) {
            PublishPaDateActivity.this = r1;
            this.f9081b = postImage;
            this.f9082c = i;
        }

        @Override // top.zibin.luban.g
        public void a(@NotNull File file) {
            Intrinsics.checkParameterIsNotNull(file, "file");
            if (PublishPaDateActivity.this.i()) {
                file.exists();
            }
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

    public final void e(PublishFloorModel publishFloorModel) {
        String str;
        String str2;
        if (publishFloorModel.getIs_attest() == 1) {
            str = "已发布，预计5分钟后在约啪展示…";
            str2 = "";
        } else {
            str = "已发布，审核通过后在约啪展示";
            str2 = "温馨提示：获得官方认证的发布者，发布\n信息无需审核直接展示，快去认证吧";
        }
        OrderSuccessActivity.Build btnTwoClick = new OrderSuccessActivity.Build(this.q0 ? "更新成功" : "发布成功", str, str2, "继续发布", "我的约啪").setBtnOneClick((Function1<? super Activity, Unit>) q.o0).setBtnTwoClick((Function1<? super Activity, Unit>) r.o0);
        OrderSuccessActivity.a aVar = OrderSuccessActivity.q0;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.a(activity, btnTwoClick);
    }

    public final void j() {
        ChooseLouFenAddressActivity.a aVar = ChooseLouFenAddressActivity.x0;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        ChooseLouFenAddressActivity.a.a(aVar, activity, null, false, false, 10, null);
    }

    @Nullable
    public final PublishFloorModel d() {
        return this.p0;
    }

    @Nullable
    public final PublishFloorModel g() {
        return this.o0;
    }

    public final boolean h() {
        return this.r0;
    }

    public final boolean i() {
        return this.q0;
    }

    private final void d(PublishFloorModel publishFloorModel) {
        String decide_coins;
        List<ImageMedia> list = null;
        ((YEditText) a(R.id.etTitleContent)).setText(publishFloorModel != null ? publishFloorModel.getTitle() : null);
        TextView tvTypeContent = (TextView) a(R.id.tvTypeContent);
        Intrinsics.checkExpressionValueIsNotNull(tvTypeContent, "tvTypeContent");
        tvTypeContent.setText(publishFloorModel != null ? publishFloorModel.getLocalType() : null);
        TextView tvAddressContent = (TextView) a(R.id.tvAddressContent);
        Intrinsics.checkExpressionValueIsNotNull(tvAddressContent, "tvAddressContent");
        tvAddressContent.setText(publishFloorModel != null ? publishFloorModel.getLocalProvinceCity() : null);
        ((YEditText) a(R.id.etMMNum)).setText(publishFloorModel != null ? publishFloorModel.getPeople() : null);
        ((YEditText) a(R.id.etMMAgeContent)).setText(publishFloorModel != null ? publishFloorModel.getAge() : null);
        ((YEditText) a(R.id.etServiceContent)).setText(publishFloorModel != null ? publishFloorModel.getServing() : null);
        ((YEditText) a(R.id.etServicePriceContent)).setText(publishFloorModel != null ? publishFloorModel.getServing_money() : null);
        ((YEditText) a(R.id.etDetailDesContent)).setText(publishFloorModel != null ? publishFloorModel.getServing_intro() : null);
        ((YEditText) a(R.id.etContactContent)).setText(publishFloorModel != null ? publishFloorModel.getContact() : null);
        ((YEditText) a(R.id.etDetailAddressContent)).setText(publishFloorModel != null ? publishFloorModel.getMilieu() : null);
        ((YEditText) a(R.id.etDiamondNum)).setText(publishFloorModel != null ? publishFloorModel.getDecide_coins() : null);
        if (TextUtils.isEmpty(publishFloorModel != null ? publishFloorModel.getDecide_coins() : null)) {
            TextView etDiKouNum = (TextView) a(R.id.etDiKouNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiKouNum, "etDiKouNum");
            etDiKouNum.setText("");
        } else {
            TextView etDiKouNum2 = (TextView) a(R.id.etDiKouNum);
            Intrinsics.checkExpressionValueIsNotNull(etDiKouNum2, "etDiKouNum");
            etDiKouNum2.setText(String.valueOf((publishFloorModel == null || (decide_coins = publishFloorModel.getDecide_coins()) == null) ? null : Float.valueOf(Float.parseFloat(decide_coins) / this.v0)));
        }
        FeedbackImagePickView feedbackImagePickView = (FeedbackImagePickView) a(R.id.rvMMVideo);
        List<VideoMedia> localVideo = publishFloorModel != null ? publishFloorModel.getLocalVideo() : null;
        if (localVideo != null) {
            feedbackImagePickView.setData(localVideo);
            FeedbackImagePickView feedbackImagePickView2 = (FeedbackImagePickView) a(R.id.rvMMImages);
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

    public final void c(boolean z) {
        this.q0 = z;
    }

    public final void b(@Nullable PublishFloorModel publishFloorModel) {
        this.o0 = publishFloorModel;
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

    public final void b(boolean z) {
        this.r0 = z;
    }

    private final void b(String str) {
        AlterDialogFragment b2 = AlterDialogFragment.z0.a(str, "开通VIP", "取消").b(new s());
        androidx.fragment.app.g supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Intrinsics.throwNpe();
        }
        b2.show(supportFragmentManager, "AlterDialogFragment");
    }

    public final void a(@Nullable PublishFloorModel publishFloorModel) {
        this.p0 = publishFloorModel;
    }

    @NotNull
    public final String a(float f2) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String format = decimalFormat.format(Float.valueOf(f2));
        Intrinsics.checkExpressionValueIsNotNull(format, "format.format(number)");
        return format;
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class n implements b.a {
        n() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.ui.feedback.widget.b.a
        public void a() {
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            int e = ((FeedbackImagePickView) PublishPaDateActivity.this.a(R.id.rvMMImages)).getAdapter().e() - ((FeedbackImagePickView) PublishPaDateActivity.this.a(R.id.rvMMImages)).getAdapter().getData().size();
            if (e > 0) {
                boxingConfig.d(e).f(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder).c(com.wechat.zeroone_twenty_five_0125.R.drawable.icon_img_placeholder);
                com.bilibili.boxing.b.a(boxingConfig).a(((com.niming.framework.base.BaseActivity) PublishPaDateActivity.this).activity, BoxingActivity.class).a(((com.niming.framework.base.BaseActivity) PublishPaDateActivity.this).activity, 1);
            }
        }

        @Override // com.niming.weipa.ui.feedback.widget.b.a
        public void a(@Nullable BaseMedia baseMedia, int i) {
            BoxingConfig boxingConfig = new BoxingConfig(BoxingConfig.Mode.MULTI_IMG);
            boxingConfig.a(BoxingConfig.ViewMode.PRE_EDIT).d(((FeedbackImagePickView) PublishPaDateActivity.this.a(R.id.rvMMImages)).getAdapter().e());
            com.bilibili.boxing.b a2 = com.bilibili.boxing.b.a(boxingConfig);
            Activity activity = ((com.niming.framework.base.BaseActivity) PublishPaDateActivity.this).activity;
            List<BaseMedia> data = ((FeedbackImagePickView) PublishPaDateActivity.this.a(R.id.rvMMImages)).getAdapter().getData();
            if (data != null) {
                a2.a(activity, CBoxingViewActivity.class, (ArrayList) data, i).a(((com.niming.framework.base.BaseActivity) PublishPaDateActivity.this).activity, 2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<out com.bilibili.boxing.model.entity.BaseMedia?>");
        }
    }

    /* compiled from: PublishPaDateActivity.kt */
    /* loaded from: classes2.dex */
    public static final class o implements b.a {
        o() {
            PublishPaDateActivity.this = r1;
        }

        @Override // com.niming.weipa.ui.feedback.widget.b.a
        public void a() {
            AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
            Intrinsics.checkExpressionValueIsNotNull(authLoginDeviceModel, "authLoginDeviceModel");
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule, "authLoginDeviceModel.config.rule");
            int floor_upload_limit = rule.getFloor_upload_limit();
            BoxingConfig h = new BoxingConfig(BoxingConfig.Mode.VIDEO).h(com.wechat.zeroone_twenty_five_0125.R.drawable.ic_boxing_play);
            h.a(floor_upload_limit * 1024 * 1024);
            com.bilibili.boxing.b.a(h).a(((com.niming.framework.base.BaseActivity) PublishPaDateActivity.this).activity, BoxingActivity.class).a(((com.niming.framework.base.BaseActivity) PublishPaDateActivity.this).activity, 3);
        }

        @Override // com.niming.weipa.ui.feedback.widget.b.a
        public void a(@Nullable BaseMedia baseMedia, int i) {
            String path;
            int lastIndexOf$default;
            if (!(baseMedia == null || (path = baseMedia.getPath()) == null)) {
                lastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, "/", 0, false, 6, (Object) null);
                Integer.valueOf(lastIndexOf$default);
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
            PlayVideoActivity.a aVar = PlayVideoActivity.s0;
            Activity activity = ((com.niming.framework.base.BaseActivity) PublishPaDateActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, videoInfo2);
        }
    }

    private final void c(String str) {
        File file = new File(str);
        if (!file.exists()) {
            s();
            return;
        }
        showDialog("1/3\n上传视频中");
        com.niming.weipa.e.c.b().a(file, "publish_video", new x(), new y());
    }

    public final void a(@NotNull com.niming.weipa.e.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.x0 = aVar;
    }

    private final boolean a(String str, List<? extends ImageMedia> list) {
        for (ImageMedia imageMedia : list) {
            if (Intrinsics.areEqual(str, imageMedia.getPath())) {
                return true;
            }
        }
        return false;
    }

    public final void c(PublishFloorModel publishFloorModel) {
        if (this.q0) {
            com.niming.weipa.e.c.b().a(publishFloorModel, String.valueOf(publishFloorModel != null ? Integer.valueOf(publishFloorModel.getId()) : null), this.x0);
        } else {
            com.niming.weipa.e.c.b().a(publishFloorModel, this.x0);
        }
    }

    public final void d(boolean z) {
        CharSequence trim;
        CharSequence trim2;
        CharSequence trim3;
        List split$default;
        String str;
        CharSequence trim4;
        CharSequence trim5;
        CharSequence trim6;
        CharSequence trim7;
        CharSequence trim8;
        CharSequence trim9;
        CharSequence trim10;
        CharSequence trim11;
        CharSequence trim12;
        YEditText etTitleContent = (YEditText) a(R.id.etTitleContent);
        Intrinsics.checkExpressionValueIsNotNull(etTitleContent, "etTitleContent");
        String valueOf = String.valueOf(etTitleContent.getText());
        if (valueOf != null) {
            trim = StringsKt__StringsKt.trim((CharSequence) valueOf);
            String obj = trim.toString();
            if (!(obj.length() == 0) || !z) {
                TextView tvTypeContent = (TextView) a(R.id.tvTypeContent);
                Intrinsics.checkExpressionValueIsNotNull(tvTypeContent, "tvTypeContent");
                String obj2 = tvTypeContent.getText().toString();
                if (obj2 != null) {
                    trim2 = StringsKt__StringsKt.trim((CharSequence) obj2);
                    String obj3 = trim2.toString();
                    int i2 = -1;
                    if (Intrinsics.areEqual(obj3, D0)) {
                        i2 = 1;
                    } else if (Intrinsics.areEqual(obj3, E0)) {
                        i2 = 2;
                    }
                    if (!(obj3.length() == 0) || !z) {
                        TextView tvAddressContent = (TextView) a(R.id.tvAddressContent);
                        Intrinsics.checkExpressionValueIsNotNull(tvAddressContent, "tvAddressContent");
                        String obj4 = tvAddressContent.getText().toString();
                        if (obj4 != null) {
                            trim3 = StringsKt__StringsKt.trim((CharSequence) obj4);
                            String obj5 = trim3.toString();
                            split$default = StringsKt__StringsKt.split$default((CharSequence) obj5, new String[]{"."}, false, 0, 6, (Object) null);
                            String str2 = "";
                            if (split$default.size() == 1) {
                                str = (String) split$default.get(0);
                            } else if (split$default.size() == 2) {
                                str2 = (String) split$default.get(0);
                                str = (String) split$default.get(1);
                            } else {
                                str = str2;
                            }
                            if (str2.length() == 0) {
                                if ((str.length() == 0) && z) {
                                    ToastUtils.c("请选择地区", new Object[0]);
                                    return;
                                }
                            }
                            YEditText etMMNum = (YEditText) a(R.id.etMMNum);
                            Intrinsics.checkExpressionValueIsNotNull(etMMNum, "etMMNum");
                            String valueOf2 = String.valueOf(etMMNum.getText());
                            if (valueOf2 != null) {
                                trim4 = StringsKt__StringsKt.trim((CharSequence) valueOf2);
                                String obj6 = trim4.toString();
                                if (!(obj6.length() == 0) || !z) {
                                    YEditText etMMAgeContent = (YEditText) a(R.id.etMMAgeContent);
                                    Intrinsics.checkExpressionValueIsNotNull(etMMAgeContent, "etMMAgeContent");
                                    String valueOf3 = String.valueOf(etMMAgeContent.getText());
                                    if (valueOf3 != null) {
                                        trim5 = StringsKt__StringsKt.trim((CharSequence) valueOf3);
                                        String obj7 = trim5.toString();
                                        if (!(obj7.length() == 0) || !z) {
                                            YEditText etServiceContent = (YEditText) a(R.id.etServiceContent);
                                            Intrinsics.checkExpressionValueIsNotNull(etServiceContent, "etServiceContent");
                                            String valueOf4 = String.valueOf(etServiceContent.getText());
                                            if (valueOf4 != null) {
                                                trim6 = StringsKt__StringsKt.trim((CharSequence) valueOf4);
                                                String obj8 = trim6.toString();
                                                if (!(obj8.length() == 0) || !z) {
                                                    YEditText etServicePriceContent = (YEditText) a(R.id.etServicePriceContent);
                                                    Intrinsics.checkExpressionValueIsNotNull(etServicePriceContent, "etServicePriceContent");
                                                    String valueOf5 = String.valueOf(etServicePriceContent.getText());
                                                    if (valueOf5 != null) {
                                                        trim7 = StringsKt__StringsKt.trim((CharSequence) valueOf5);
                                                        String obj9 = trim7.toString();
                                                        if (!(obj9.length() == 0) || !z) {
                                                            YEditText etDetailDesContent = (YEditText) a(R.id.etDetailDesContent);
                                                            Intrinsics.checkExpressionValueIsNotNull(etDetailDesContent, "etDetailDesContent");
                                                            String valueOf6 = String.valueOf(etDetailDesContent.getText());
                                                            if (valueOf6 != null) {
                                                                trim8 = StringsKt__StringsKt.trim((CharSequence) valueOf6);
                                                                String obj10 = trim8.toString();
                                                                if (!(obj10.length() == 0) || !z) {
                                                                    YEditText etContactContent = (YEditText) a(R.id.etContactContent);
                                                                    Intrinsics.checkExpressionValueIsNotNull(etContactContent, "etContactContent");
                                                                    String valueOf7 = String.valueOf(etContactContent.getText());
                                                                    if (valueOf7 != null) {
                                                                        trim9 = StringsKt__StringsKt.trim((CharSequence) valueOf7);
                                                                        String obj11 = trim9.toString();
                                                                        if (!(obj11.length() == 0) || !z) {
                                                                            YEditText etDetailAddressContent = (YEditText) a(R.id.etDetailAddressContent);
                                                                            Intrinsics.checkExpressionValueIsNotNull(etDetailAddressContent, "etDetailAddressContent");
                                                                            String valueOf8 = String.valueOf(etDetailAddressContent.getText());
                                                                            if (valueOf8 != null) {
                                                                                trim10 = StringsKt__StringsKt.trim((CharSequence) valueOf8);
                                                                                String obj12 = trim10.toString();
                                                                                if (!(obj12.length() == 0) || !z) {
                                                                                    YEditText etDiamondNum = (YEditText) a(R.id.etDiamondNum);
                                                                                    Intrinsics.checkExpressionValueIsNotNull(etDiamondNum, "etDiamondNum");
                                                                                    String valueOf9 = String.valueOf(etDiamondNum.getText());
                                                                                    if (valueOf9 != null) {
                                                                                        trim11 = StringsKt__StringsKt.trim((CharSequence) valueOf9);
                                                                                        String obj13 = trim11.toString();
                                                                                        TextView etDiKouNum = (TextView) a(R.id.etDiKouNum);
                                                                                        Intrinsics.checkExpressionValueIsNotNull(etDiKouNum, "etDiKouNum");
                                                                                        String obj14 = etDiKouNum.getText().toString();
                                                                                        if (obj14 != null) {
                                                                                            trim12 = StringsKt__StringsKt.trim((CharSequence) obj14);
                                                                                            String obj15 = trim12.toString();
                                                                                            if (((FeedbackImagePickView) a(R.id.rvMMImages)).getAdapter().getData().size() != 0 || !z) {
                                                                                                PublishFloorModel publishFloorModel = this.o0;
                                                                                                if (publishFloorModel != null) {
                                                                                                    publishFloorModel.setTitle(obj);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel2 = this.o0;
                                                                                                if (publishFloorModel2 != null) {
                                                                                                    publishFloorModel2.setType(i2);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel3 = this.o0;
                                                                                                if (publishFloorModel3 != null) {
                                                                                                    publishFloorModel3.setLocalType(obj3);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel4 = this.o0;
                                                                                                if (publishFloorModel4 != null) {
                                                                                                    publishFloorModel4.setProvince(str2);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel5 = this.o0;
                                                                                                if (publishFloorModel5 != null) {
                                                                                                    publishFloorModel5.setCity(str);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel6 = this.o0;
                                                                                                if (publishFloorModel6 != null) {
                                                                                                    publishFloorModel6.setLocalProvinceCity(obj5);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel7 = this.o0;
                                                                                                if (publishFloorModel7 != null) {
                                                                                                    publishFloorModel7.setPeople(obj6);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel8 = this.o0;
                                                                                                if (publishFloorModel8 != null) {
                                                                                                    publishFloorModel8.setAge(obj7);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel9 = this.o0;
                                                                                                if (publishFloorModel9 != null) {
                                                                                                    publishFloorModel9.setServing(obj8);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel10 = this.o0;
                                                                                                if (publishFloorModel10 != null) {
                                                                                                    publishFloorModel10.setServing_money(obj9);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel11 = this.o0;
                                                                                                if (publishFloorModel11 != null) {
                                                                                                    publishFloorModel11.setServing_intro(obj10);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel12 = this.o0;
                                                                                                if (publishFloorModel12 != null) {
                                                                                                    publishFloorModel12.setContact(obj11);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel13 = this.o0;
                                                                                                if (publishFloorModel13 != null) {
                                                                                                    publishFloorModel13.setMilieu(obj12);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel14 = this.o0;
                                                                                                if (publishFloorModel14 != null) {
                                                                                                    publishFloorModel14.setDecide_coins(obj13);
                                                                                                }
                                                                                                PublishFloorModel publishFloorModel15 = this.o0;
                                                                                                if (publishFloorModel15 != null) {
                                                                                                    publishFloorModel15.setSub_money(obj15.length() == 0 ? 0.0f : Float.parseFloat(obj15));
                                                                                                }
                                                                                                if (z) {
                                                                                                    t();
                                                                                                    return;
                                                                                                }
                                                                                                return;
                                                                                            }
                                                                                            ToastUtils.c("请选择MM照片", new Object[0]);
                                                                                            return;
                                                                                        }
                                                                                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                                                    }
                                                                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                                                }
                                                                                ToastUtils.c("请输入详细地址", new Object[0]);
                                                                                return;
                                                                            }
                                                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                                        }
                                                                        ToastUtils.c("请输入联系方式", new Object[0]);
                                                                        return;
                                                                    }
                                                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                                }
                                                                ToastUtils.c("请输入楼凤描述", new Object[0]);
                                                                return;
                                                            }
                                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                        }
                                                        ToastUtils.c("请输入服务价格", new Object[0]);
                                                        return;
                                                    }
                                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                                }
                                                ToastUtils.c("请输入服务项目", new Object[0]);
                                                return;
                                            }
                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                        }
                                        ToastUtils.c("请输入年龄", new Object[0]);
                                        return;
                                    }
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                }
                                ToastUtils.c("请输入人数", new Object[0]);
                                return;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    ToastUtils.c("请选择类型", new Object[0]);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            ToastUtils.c("请输入标题", new Object[0]);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @NotNull
    public final com.niming.weipa.e.a c() {
        return this.x0;
    }

    private final void d(List<? extends BaseMedia> list) {
        List<PostImage> c2 = c(list);
        showDialog("2/3\n上传图片中");
        this.s0 = 0;
        this.t0 = 0;
        this.u0 = "";
        if (c2 == null) {
            Intrinsics.throwNpe();
        }
        int size = c2.size();
        String str = l0.g() + File.separator + "compress";
        a0.b(str);
        for (int i2 = 0; i2 < size; i2++) {
            PostImage postImage = c2.get(i2);
            if (this.q0) {
                PublishFloorModel publishFloorModel = this.o0;
                if (publishFloorModel == null) {
                    Intrinsics.throwNpe();
                }
                if (publishFloorModel.getLocalImages() != null) {
                    String localPath = postImage.getLocalPath();
                    Intrinsics.checkExpressionValueIsNotNull(localPath, "postImage.localPath");
                    PublishFloorModel publishFloorModel2 = this.o0;
                    if (publishFloorModel2 == null) {
                        Intrinsics.throwNpe();
                    }
                    List<ImageMedia> localImages = publishFloorModel2.getLocalImages();
                    Intrinsics.checkExpressionValueIsNotNull(localImages, "publishFloorModel!!.localImages");
                    if (a(localPath, localImages)) {
                        this.s0++;
                        if (this.s0 + this.t0 == size) {
                            this.u0 = this.u0 + postImage.getLocalPath();
                            Message obtainMessage = this.w0.obtainMessage();
                            obtainMessage.what = 2;
                            obtainMessage.obj = this.u0;
                            this.w0.sendMessage(obtainMessage);
                        } else {
                            this.u0 += postImage.getLocalPath() + ",";
                        }
                    }
                }
            }
            top.zibin.luban.f.d(this).b(postImage.getLocalPath()).a(100).c(str).a(v.f9079a).a(new w(postImage, size)).b();
        }
    }
}
