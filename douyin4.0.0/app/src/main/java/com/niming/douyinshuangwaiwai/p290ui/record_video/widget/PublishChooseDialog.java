package com.niming.douyinshuangwaiwai.p290ui.record_video.widget;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.niming.framework.base.BaseDialogFragment;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PublishChooseDialog.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0003%&'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\bH\u0014J\b\u0010\u0019\u001a\u00020\u0017H\u0014J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0012\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010 \u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006("}, m3940d2 = {"Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "cancel", "", "dimamount", "", "isCancelableOutside", "", "isCancelablee", "isShowBottomCancel", "itemSelected", "", "onItemClickListener", "Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$OnItemClickListener;", "getOnItemClickListener", "()Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$OnItemClickListener;", "setOnItemClickListener", "(Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$OnItemClickListener;)V", "addContainerView", "Landroid/view/View;", "getDimAmount", "getGravity", "", "getIsCancelable", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initData", "view", "initView", "setOnItemClickListener1", "show", "activity", "Landroid/app/Activity;", "Builder", "Companion", "OnItemClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.douyinshuangwaiwai.ui.record_video.widget.PublishChooseDialog */
/* loaded from: classes2.dex */
public final class PublishChooseDialog extends BaseDialogFragment {

    /* renamed from: b */
    public static final C5118b f28666b = new C5118b(null);
    @NotNull

    /* renamed from: a */
    public AbstractC5119c f28667a;

    /* renamed from: d */
    private boolean[] f28668d;

    /* renamed from: e */
    private CharSequence f28669e;

    /* renamed from: f */
    private boolean f28670f;

    /* renamed from: g */
    private boolean f28671g;

    /* renamed from: h */
    private float f28672h;

    /* renamed from: i */
    private boolean f28673i;

    /* renamed from: j */
    private HashMap f28674j;

    /* compiled from: PublishChooseDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\b"}, m3940d2 = {"Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$OnItemClickListener;", "", "clickPublishImage", "", "publishChooseDialog", "Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog;", "clickPublishShoot", "clickPublishVideo", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.douyinshuangwaiwai.ui.record_video.widget.PublishChooseDialog$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5119c {
        /* renamed from: a */
        void m12206a(@NotNull PublishChooseDialog publishChooseDialog);

        /* renamed from: b */
        void m12205b(@NotNull PublishChooseDialog publishChooseDialog);

        /* renamed from: c */
        void m12204c(@NotNull PublishChooseDialog publishChooseDialog);
    }

    /* renamed from: b */
    private final void m12234b(View view) {
    }

    /* renamed from: a */
    public View m12237a(int i) {
        if (this.f28674j == null) {
            this.f28674j = new HashMap();
        }
        View view = (View) this.f28674j.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28674j.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 80;
    }

    @Nullable
    /* renamed from: e */
    public final View m12232e() {
        return null;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_publish_choose;
    }

    /* renamed from: h */
    public void m12230h() {
        HashMap hashMap = this.f28674j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m12230h();
    }

    /* renamed from: a */
    public final void m12236a(@NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        if (activity instanceof FragmentActivity) {
            show(((FragmentActivity) activity).getSupportFragmentManager(), getClass().getSimpleName());
        }
    }

    /* compiled from: PublishChooseDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$Companion;", "", "()V", "newInstance", "Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog;", "builder", "Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$Builder;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.douyinshuangwaiwai.ui.record_video.widget.PublishChooseDialog$b */
    /* loaded from: classes2.dex */
    public static final class C5118b {
        private C5118b() {
        }

        public /* synthetic */ C5118b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final PublishChooseDialog m12207a(@NotNull C5117a builder) {
            Intrinsics.checkParameterIsNotNull(builder, "builder");
            Bundle bundle = new Bundle();
            bundle.putCharSequence("cancelled", builder.m12229a());
            bundle.putBoolean("isCancelableOutside", builder.m12217c());
            bundle.putBoolean("isCancelablee", builder.m12223b());
            bundle.putCharSequenceArrayList("items", builder.m12213e());
            bundle.putBooleanArray("itemSelected", builder.m12209g());
            bundle.putBoolean("isShowBottomCancel", builder.m12215d());
            PublishChooseDialog publishChooseDialog = new PublishChooseDialog();
            publishChooseDialog.setArguments(bundle);
            return publishChooseDialog;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return this.f28671g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return this.f28670f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return this.f28672h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(@Nullable Bundle bundle) {
        super.mo6184a(bundle);
        if (bundle != null) {
            this.f28669e = bundle.getCharSequence("cancelled");
            this.f28668d = bundle.getBooleanArray("itemSelected");
            this.f28673i = bundle.getBoolean("isShowBottomCancel", this.f28673i);
            this.f28670f = bundle.getBoolean("isCancelableOutside", this.f28670f);
            this.f28671g = bundle.getBoolean("isCancelablee", this.f28671g);
            this.f28672h = bundle.getFloat("dimamount", 0.5f);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(@Nullable View view) {
        if (view == null) {
            Intrinsics.throwNpe();
        }
        m12234b(view);
        ((ImageView) view.findViewById(R.id.ivCancel)).setOnClickListener(new View$OnClickListenerC5120d());
        ((LinearLayout) view.findViewById(R.id.llPublishShoot)).setOnClickListener(new View$OnClickListenerC5121e());
        ((LinearLayout) view.findViewById(R.id.llPublishVideo)).setOnClickListener(new View$OnClickListenerC5122f());
        ((LinearLayout) view.findViewById(R.id.llPublishImage)).setOnClickListener(new View$OnClickListenerC5123g());
    }

    /* compiled from: PublishChooseDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.douyinshuangwaiwai.ui.record_video.widget.PublishChooseDialog$d */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5120d implements View.OnClickListener {
        View$OnClickListenerC5120d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishChooseDialog.this.dismiss();
        }
    }

    /* compiled from: PublishChooseDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.douyinshuangwaiwai.ui.record_video.widget.PublishChooseDialog$e */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5121e implements View.OnClickListener {
        View$OnClickListenerC5121e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishChooseDialog.this.m12231g().m12206a(PublishChooseDialog.this);
        }
    }

    /* compiled from: PublishChooseDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.douyinshuangwaiwai.ui.record_video.widget.PublishChooseDialog$f */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5122f implements View.OnClickListener {
        View$OnClickListenerC5122f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishChooseDialog.this.m12231g().m12205b(PublishChooseDialog.this);
        }
    }

    /* compiled from: PublishChooseDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.douyinshuangwaiwai.ui.record_video.widget.PublishChooseDialog$g */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5123g implements View.OnClickListener {
        View$OnClickListenerC5123g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PublishChooseDialog.this.m12231g().m12204c(PublishChooseDialog.this);
        }
    }

    /* renamed from: a */
    public final void m12235a(@NotNull AbstractC5119c cVar) {
        Intrinsics.checkParameterIsNotNull(cVar, "<set-?>");
        this.f28667a = cVar;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC5119c m12231g() {
        AbstractC5119c cVar = this.f28667a;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onItemClickListener");
        }
        return cVar;
    }

    @NotNull
    /* renamed from: b */
    public final PublishChooseDialog m12233b(@NotNull AbstractC5119c onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.f28667a = onItemClickListener;
        return this;
    }

    /* compiled from: PublishChooseDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0018\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010$\u001a\u00020%J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0010J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u001c\u001a\u00020\u00002\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u001fJ\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006)"}, m3940d2 = {"Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog$Builder;", "", "()V", "cancel", "", "getCancel", "()Ljava/lang/CharSequence;", "setCancel", "(Ljava/lang/CharSequence;)V", "dimamount", "", "getDimamount", "()F", "setDimamount", "(F)V", "isCancelable", "", "()Z", "setCancelable", "(Z)V", "isCancelableOutside", "setCancelableOutside", "isShowBottomCancel", "setShowBottomCancel", "items", "Ljava/util/ArrayList;", "getItems", "()Ljava/util/ArrayList;", "setItems", "(Ljava/util/ArrayList;)V", "selected", "", "getSelected", "()[Z", "setSelected", "([Z)V", "build", "Lcom/niming/douyinshuangwaiwai/ui/record_video/widget/PublishChooseDialog;", "list", "setSelectedItem", "showBottomCancel", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.douyinshuangwaiwai.ui.record_video.widget.PublishChooseDialog$a */
    /* loaded from: classes2.dex */
    public static final class C5117a {
        @Nullable

        /* renamed from: a */
        private CharSequence f28675a;
        @Nullable

        /* renamed from: e */
        private ArrayList<CharSequence> f28679e;
        @Nullable

        /* renamed from: g */
        private boolean[] f28681g;

        /* renamed from: b */
        private boolean f28676b = true;

        /* renamed from: c */
        private boolean f28677c = true;

        /* renamed from: d */
        private boolean f28678d = true;

        /* renamed from: f */
        private float f28680f = 0.7f;

        @Nullable
        /* renamed from: a */
        public final CharSequence m12229a() {
            return this.f28675a;
        }

        /* renamed from: a */
        public final void m12227a(@Nullable CharSequence charSequence) {
            this.f28675a = charSequence;
        }

        /* renamed from: a */
        public final void m12225a(boolean z) {
            this.f28676b = z;
        }

        /* renamed from: b */
        public final boolean m12223b() {
            return this.f28676b;
        }

        /* renamed from: b */
        public final void m12219b(boolean z) {
            this.f28677c = z;
        }

        /* renamed from: c */
        public final boolean m12217c() {
            return this.f28677c;
        }

        /* renamed from: c */
        public final void m12216c(boolean z) {
            this.f28678d = z;
        }

        /* renamed from: d */
        public final boolean m12215d() {
            return this.f28678d;
        }

        /* renamed from: a */
        public final void m12226a(@Nullable ArrayList<CharSequence> arrayList) {
            this.f28679e = arrayList;
        }

        @Nullable
        /* renamed from: e */
        public final ArrayList<CharSequence> m12213e() {
            return this.f28679e;
        }

        /* renamed from: a */
        public final void m12228a(float f) {
            this.f28680f = f;
        }

        /* renamed from: f */
        public final float m12211f() {
            return this.f28680f;
        }

        /* renamed from: a */
        public final void m12224a(@Nullable boolean[] zArr) {
            this.f28681g = zArr;
        }

        @Nullable
        /* renamed from: g */
        public final boolean[] m12209g() {
            return this.f28681g;
        }

        @NotNull
        /* renamed from: d */
        public final C5117a m12214d(boolean z) {
            this.f28678d = z;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final C5117a m12218b(@NotNull boolean[] list) {
            Intrinsics.checkParameterIsNotNull(list, "list");
            this.f28681g = list;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final C5117a m12221b(@NotNull CharSequence cancel) {
            Intrinsics.checkParameterIsNotNull(cancel, "cancel");
            this.f28675a = cancel;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final C5117a m12212e(boolean z) {
            this.f28676b = z;
            return this;
        }

        @NotNull
        /* renamed from: f */
        public final C5117a m12210f(boolean z) {
            this.f28677c = z;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final C5117a m12222b(float f) {
            this.f28680f = f;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final C5117a m12220b(@NotNull ArrayList<CharSequence> list) {
            Intrinsics.checkParameterIsNotNull(list, "list");
            this.f28679e = list;
            return this;
        }

        @NotNull
        /* renamed from: h */
        public final PublishChooseDialog m12208h() {
            return PublishChooseDialog.f28666b.m12207a(this);
        }
    }
}
