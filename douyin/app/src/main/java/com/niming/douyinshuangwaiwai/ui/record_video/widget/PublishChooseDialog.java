package com.niming.douyinshuangwaiwai.ui.record_video.widget;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PublishChooseDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0003%&'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\bH\u0014J\b\u0010\u0019\u001a\u00020\u0017H\u0014J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0012\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010 \u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "cancel", "", "dimamount", "", "isCancelableOutside", "", "isCancelablee", "isShowBottomCancel", "itemSelected", "", "onItemClickListener", "Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$OnItemClickListener;", "getOnItemClickListener", "()Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$OnItemClickListener;", "setOnItemClickListener", "(Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$OnItemClickListener;)V", "addContainerView", "Landroid/view/View;", "getDimAmount", "getGravity", "", "getIsCancelable", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initData", "view", "initView", "setOnItemClickListener1", "show", "activity", "Landroid/app/Activity;", "Builder", "Companion", "OnItemClickListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class PublishChooseDialog extends BaseDialogFragment {
    public static final b y0 = new b(null);
    private boolean[] q0;
    private CharSequence r0;
    private boolean s0;
    private boolean t0;
    private float u0;
    private boolean v0;
    @NotNull
    public c w0;
    private HashMap x0;

    /* compiled from: PublishChooseDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private CharSequence f8234a;
        @Nullable
        private ArrayList<CharSequence> e;
        @Nullable
        private boolean[] g;

        /* renamed from: b  reason: collision with root package name */
        private boolean f8235b = true;

        /* renamed from: c  reason: collision with root package name */
        private boolean f8236c = true;

        /* renamed from: d  reason: collision with root package name */
        private boolean f8237d = true;
        private float f = 0.7f;

        /* renamed from: a  reason: collision with other method in class */
        public final void m1a(@Nullable CharSequence charSequence) {
            this.f8234a = charSequence;
        }

        @Nullable
        public final CharSequence b() {
            return this.f8234a;
        }

        /* renamed from: c  reason: collision with other method in class */
        public final void m5c(boolean z) {
            this.f8237d = z;
        }

        @Nullable
        public final ArrayList<CharSequence> d() {
            return this.e;
        }

        @Nullable
        public final boolean[] e() {
            return this.g;
        }

        public final boolean f() {
            return this.f8235b;
        }

        public final boolean g() {
            return this.f8236c;
        }

        public final boolean h() {
            return this.f8237d;
        }

        /* renamed from: a  reason: collision with other method in class */
        public final void m3a(boolean z) {
            this.f8235b = z;
        }

        /* renamed from: b  reason: collision with other method in class */
        public final void m4b(boolean z) {
            this.f8236c = z;
        }

        public final float c() {
            return this.f;
        }

        /* renamed from: a  reason: collision with other method in class */
        public final void m2a(@Nullable ArrayList<CharSequence> arrayList) {
            this.e = arrayList;
        }

        @NotNull
        public final a b(@NotNull boolean[] list) {
            Intrinsics.checkParameterIsNotNull(list, "list");
            this.g = list;
            return this;
        }

        @NotNull
        public final a c(boolean z) {
            this.f8237d = z;
            return this;
        }

        /* renamed from: a  reason: collision with other method in class */
        public final void m0a(float f) {
            this.f = f;
        }

        @NotNull
        public final a b(boolean z) {
            this.f8236c = z;
            return this;
        }

        public final void a(@Nullable boolean[] zArr) {
            this.g = zArr;
        }

        @NotNull
        public final a a(@NotNull CharSequence cancel) {
            Intrinsics.checkParameterIsNotNull(cancel, "cancel");
            this.f8234a = cancel;
            return this;
        }

        @NotNull
        public final a a(boolean z) {
            this.f8235b = z;
            return this;
        }

        @NotNull
        public final a a(float f) {
            this.f = f;
            return this;
        }

        @NotNull
        public final a a(@NotNull ArrayList<CharSequence> list) {
            Intrinsics.checkParameterIsNotNull(list, "list");
            this.e = list;
            return this;
        }

        @NotNull
        public final PublishChooseDialog a() {
            return PublishChooseDialog.y0.a(this);
        }
    }

    /* compiled from: PublishChooseDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        private b() {
        }

        @NotNull
        public final PublishChooseDialog a(@NotNull a builder) {
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            Bundle bundle = new Bundle();
            bundle.putCharSequence("cancelled", builder.b());
            bundle.putBoolean("isCancelableOutside", builder.g());
            bundle.putBoolean("isCancelablee", builder.f());
            bundle.putCharSequenceArrayList("items", builder.d());
            bundle.putBooleanArray("itemSelected", builder.e());
            bundle.putBoolean("isShowBottomCancel", builder.h());
            PublishChooseDialog publishChooseDialog = new PublishChooseDialog();
            publishChooseDialog.setArguments(bundle);
            return publishChooseDialog;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: PublishChooseDialog.kt */
    /* loaded from: classes2.dex */
    public interface c {
        void a(@NotNull PublishChooseDialog publishChooseDialog);

        void b(@NotNull PublishChooseDialog publishChooseDialog);

        void c(@NotNull PublishChooseDialog publishChooseDialog);
    }

    /* compiled from: PublishChooseDialog.kt */
    /* loaded from: classes2.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishChooseDialog.this.dismiss();
        }
    }

    /* compiled from: PublishChooseDialog.kt */
    /* loaded from: classes2.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishChooseDialog.this.q().a(PublishChooseDialog.this);
        }
    }

    /* compiled from: PublishChooseDialog.kt */
    /* loaded from: classes2.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishChooseDialog.this.q().c(PublishChooseDialog.this);
        }
    }

    /* compiled from: PublishChooseDialog.kt */
    /* loaded from: classes2.dex */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishChooseDialog.this.q().b(PublishChooseDialog.this);
        }
    }

    private final void b(View view) {
    }

    public View a(int i) {
        if (this.x0 == null) {
            this.x0 = new HashMap();
        }
        View view = (View) this.x0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.x0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(@Nullable Bundle bundle) {
        super.a(bundle);
        if (bundle != null) {
            this.r0 = bundle.getCharSequence("cancelled");
            this.q0 = bundle.getBooleanArray("itemSelected");
            this.v0 = bundle.getBoolean("isShowBottomCancel", this.v0);
            this.s0 = bundle.getBoolean("isCancelableOutside", this.s0);
            this.t0 = bundle.getBoolean("isCancelablee", this.t0);
            this.u0 = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @NotNull
    public final PublishChooseDialog b(@NotNull c onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.w0 = onItemClickListener;
        return this;
    }

    public final void c(@NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), PublishChooseDialog.class.getSimpleName());
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_publish_choose;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return this.u0;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 80;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean l() {
        return this.t0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public boolean n() {
        return this.s0;
    }

    public void o() {
        HashMap hashMap = this.x0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        o();
    }

    @Nullable
    public final View p() {
        return null;
    }

    @NotNull
    public final c q() {
        c cVar = this.w0;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onItemClickListener");
        }
        return cVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(@Nullable View view) {
        if (view == null) {
            Intrinsics.throwNpe();
        }
        b(view);
        ((ImageView) view.findViewById(R.id.ivCancel)).setOnClickListener(new d());
        ((LinearLayout) view.findViewById(R.id.llPublishShoot)).setOnClickListener(new e());
        ((LinearLayout) view.findViewById(R.id.llPublishVideo)).setOnClickListener(new f());
        ((LinearLayout) view.findViewById(R.id.llPublishImage)).setOnClickListener(new g());
    }

    public final void a(@NotNull c cVar) {
        Intrinsics.checkParameterIsNotNull(cVar, "<set-?>");
        this.w0 = cVar;
    }
}
