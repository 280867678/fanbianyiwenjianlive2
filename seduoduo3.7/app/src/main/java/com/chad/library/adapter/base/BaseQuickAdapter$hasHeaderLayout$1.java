package com.chad.library.adapter.base;

import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseQuickAdapter.kt */
/* loaded from: classes.dex */
public final /* synthetic */ class BaseQuickAdapter$hasHeaderLayout$1 extends MutablePropertyReference0 {
    @Override // kotlin.reflect.KProperty0
    @Nullable
    public Object get() {
        return BaseQuickAdapter.m31970c((BaseQuickAdapter) this.f40549c);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public String getName() {
        return "mHeaderLayout";
    }

    @Override // kotlin.jvm.internal.CallableReference
    /* renamed from: h */
    public KDeclarationContainer mo3914h() {
        return Reflection.m3910a(BaseQuickAdapter.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    /* renamed from: j */
    public String mo3946j() {
        return "getMHeaderLayout()Landroid/widget/LinearLayout;";
    }
}
