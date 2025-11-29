package com.hex.wanshiwu.v2.nidongde.aiqu.category;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AiQuCategoryListFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.category.AiQuCategoryListFragment$initCategory$4 */
/* loaded from: classes2.dex */
public /* synthetic */ class AiQuCategoryListFragment$initCategory$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AiQuCategoryListFragment$initCategory$4(AiQuCategoryListFragment aiQuCategoryListFragment) {
        super(1, aiQuCategoryListFragment, AiQuCategoryListFragment.class, "onFirstCategoryChange", "onFirstCategoryChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(String str) {
        m14337a(str);
        return Unit.f40224a;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.hex.wanshiwu.v2.nidongde.aiqu.category.AiQuCategoryListFragment.a(com.hex.wanshiwu.v2.nidongde.aiqu.category.AiQuCategoryListFragment, java.lang.String):void
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.ArrayIndexOutOfBoundsException: 3
        	at java.util.ArrayList.add(ArrayList.java:463)
        	at jadx.core.utils.ListUtils.safeReplace(ListUtils.java:82)
        	at jadx.core.dex.visitors.InlineMethods.lambda$updateUsageInfo$0(InlineMethods.java:157)
        	at jadx.core.dex.nodes.InsnNode.visitInsns(InsnNode.java:295)
        	at jadx.core.dex.visitors.InlineMethods.updateUsageInfo(InlineMethods.java:149)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:122)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:74)
        	... 1 more
        */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final void m14337a(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.m3923c(r2, r0)
            java.lang.Object r0 = r1.f40549c
            com.hex.wanshiwu.v2.nidongde.aiqu.category.AiQuCategoryListFragment r0 = (com.hex.wanshiwu.p345v2.nidongde.aiqu.category.AiQuCategoryListFragment) r0
            com.hex.wanshiwu.p345v2.nidongde.aiqu.category.AiQuCategoryListFragment.m14349a(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.aiqu.category.AiQuCategoryListFragment$initCategory$4.m14337a(java.lang.String):void");
    }
}
