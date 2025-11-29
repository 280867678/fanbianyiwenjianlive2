package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class x6 implements Runnable {
    private final /* synthetic */ boolean o0;
    private final /* synthetic */ i6 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x6(i6 i6Var, boolean z) {
        this.p0 = i6Var;
        this.o0 = z;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.google.android.gms.measurement.internal.i6.a(com.google.android.gms.measurement.internal.i6, boolean):void
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:76)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:51)
        Caused by: java.lang.ArrayIndexOutOfBoundsException: 42
        	at java.util.ArrayList.indexOf(ArrayList.java:321)
        	at jadx.core.utils.ListUtils.safeReplace(ListUtils.java:78)
        	at jadx.core.dex.visitors.InlineMethods.replaceClsUsage(InlineMethods.java:179)
        	at jadx.core.dex.visitors.InlineMethods.lambda$updateUsageInfo$0(InlineMethods.java:158)
        	at jadx.core.dex.nodes.InsnNode.visitInsns(InsnNode.java:295)
        	at jadx.core.dex.visitors.InlineMethods.updateUsageInfo(InlineMethods.java:149)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:122)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:74)
        	... 1 more
        */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            r2 = this;
            com.google.android.gms.measurement.internal.i6 r0 = r2.p0
            boolean r1 = r2.o0
            com.google.android.gms.measurement.internal.i6.a(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.x6.run():void");
    }
}
