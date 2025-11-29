package com.jbzd.like.xb.ui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import com.alipay.sdk.widget.C1721d;
import com.niming.weipa.utils.C6545i;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MenuDialog.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B*\u0012#\b\u0002\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\u0010\tJ\b\u0010\u0018\u001a\u00020\u000bH\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR#\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0013\u0010\u0014R,\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, m3940d2 = {"Lcom/jbzd/like/xb/ui/dialog/MenuDialog;", "Landroidx/fragment/app/DialogFragment;", "submit", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "type", "", "(Lkotlin/jvm/functions/Function1;)V", "alertDialog", "Landroidx/appcompat/app/AlertDialog;", "getAlertDialog", "()Landroidx/appcompat/app/AlertDialog;", "alertDialog$delegate", "Lkotlin/Lazy;", "contentView", "Landroid/view/View;", "kotlin.jvm.PlatformType", "getContentView", "()Landroid/view/View;", "contentView$delegate", "getSubmit", "()Lkotlin/jvm/functions/Function1;", "createDialog", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.a.a.a.a.a.a  reason: from Kotlin metadata and invalid package */
/* loaded from: classes.dex */
public final class MenuDialog extends DialogFragment {

    /* renamed from: a */
    static final /* synthetic */ KProperty[] f10621a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MenuDialog.class), "contentView", "getContentView()Landroid/view/View;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MenuDialog.class), "alertDialog", "getAlertDialog()Landroidx/appcompat/app/AlertDialog;"))};

    /* renamed from: b */
    private final Lazy f10622b;

    /* renamed from: c */
    private final Lazy f10623c;
    @NotNull

    /* renamed from: d */
    private final Function1<String, Unit> f10624d;

    /* renamed from: e */
    private HashMap f10625e;

    public MenuDialog() {
        this(null, 1, null);
    }

    /* renamed from: c */
    private final View m33476c() {
        Lazy lazy = this.f10622b;
        KProperty kProperty = f10621a[0];
        return (View) lazy.getValue();
    }

    /* renamed from: e */
    private final AlertDialog m33474e() {
        Lazy lazy = this.f10623c;
        KProperty kProperty = f10621a[1];
        return (AlertDialog) lazy.getValue();
    }

    /* renamed from: a */
    public View m33479a(int i) {
        if (this.f10625e == null) {
            this.f10625e = new HashMap();
        }
        View view = (View) this.f10625e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f10625e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m33477b() {
        HashMap hashMap = this.f10625e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m33477b();
    }

    /* compiled from: MenuDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.a.a.a.a.a.a$1 */
    /* loaded from: classes.dex */
    static final class C15141 extends Lambda implements Function1<String, Unit> {

        /* renamed from: a */
        public static final C15141 f10626a = new C15141();

        C15141() {
            super(1);
        }

        /* renamed from: a */
        public final void m33473a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m33473a(str);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MenuDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.a.a.a.a.a.a$c */
    /* loaded from: classes.dex */
    public static final class C1517c extends Lambda implements Function1<TextView, Unit> {
        C1517c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m33470a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m33470a(TextView textView) {
            MenuDialog.this.m33480a().invoke("rest");
            MenuDialog.this.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MenuDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.a.a.a.a.a.a$d */
    /* loaded from: classes.dex */
    public static final class C1518d extends Lambda implements Function1<TextView, Unit> {
        C1518d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m33469a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m33469a(TextView textView) {
            MenuDialog.this.m33480a().invoke("recharge");
            MenuDialog.this.dismissAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MenuDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.a.a.a.a.a.a$e */
    /* loaded from: classes.dex */
    public static final class C1519e extends Lambda implements Function1<TextView, Unit> {
        C1519e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m33468a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m33468a(TextView textView) {
            MenuDialog.this.m33480a().invoke(C1721d.f11593q);
            MenuDialog.this.dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MenuDialog(@NotNull Function1<? super String, Unit> submit) {
        Intrinsics.checkParameterIsNotNull(submit, "submit");
        this.f10624d = submit;
        this.f10622b = LazyKt.lazy(new C1516b());
        this.f10623c = LazyKt.lazy(new C1515a());
    }

    public /* synthetic */ MenuDialog(C15141 r1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C15141.f10626a : r1);
    }

    @NotNull
    /* renamed from: a */
    public final Function1<String, Unit> m33480a() {
        return this.f10624d;
    }

    /* compiled from: MenuDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m3940d2 = {"<anonymous>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.a.a.a.a.a.a$b */
    /* loaded from: classes.dex */
    static final class C1516b extends Lambda implements Functions<View> {
        C1516b() {
            super(0);
        }

        /* renamed from: a */
        public final View invoke() {
            return LayoutInflater.from(MenuDialog.this.getContext()).inflate(R.layout.dialog_menu, (ViewGroup) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final AlertDialog m33475d() {
        AlertDialog b = new AlertDialog.C0112a(requireContext(), R.style.dialog_center).m43599b(m33476c()).m43603b();
        Intrinsics.checkExpressionValueIsNotNull(b, "AlertDialog.Builder(requ…ew)\n            .create()");
        C6545i.m6557a(m33476c().findViewById(R.id.btnRest), 0L, new C1517c(), 1, null);
        C6545i.m6557a(m33476c().findViewById(R.id.btnRecharge), 0L, new C1518d(), 1, null);
        C6545i.m6557a(m33476c().findViewById(R.id.btnExit), 0L, new C1519e(), 1, null);
        Window window = b.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.windowAnimations = R.style.small_show_animation;
        }
        return b;
    }

    /* compiled from: MenuDialog.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "Landroidx/appcompat/app/AlertDialog;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.a.a.a.a.a.a$a */
    /* loaded from: classes.dex */
    static final class C1515a extends Lambda implements Functions<AlertDialog> {
        C1515a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final AlertDialog invoke() {
            return MenuDialog.this.m33475d();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        return m33474e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.onViewCreated(view, bundle);
    }
}
