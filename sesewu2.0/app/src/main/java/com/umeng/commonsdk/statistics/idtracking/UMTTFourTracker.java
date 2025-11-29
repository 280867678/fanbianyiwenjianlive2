package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.l */
/* loaded from: classes.dex */
public class UMTTFourTracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4670a = "umtt4";

    /* renamed from: b */
    private Context f4671b;

    public UMTTFourTracker(Context context) {
        super(f4670a);
        this.f4671b = context;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: ClassNotFoundException -> 0x002a
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public java.lang.String mo10218f() {
        /*
            r7 = this;
            r0 = 0
            java.lang.String r1 = "header_tracking_umtt"
            com.umeng.commonsdk.config.FieldManager.allow(r1)
            r1 = move-result
            if (r1 == 0) goto L2a
            java.lang.String r1 = "com.umeng.commonsdk.internal.utils.SDStorageAgent"
            java.lang.Class.forName(r1)
            r1 = move-result
            java.lang.String r2 = "getUmtt4"
            r3 = 1
            java.lang.Class[] r4 = new java.lang.Class[r3]
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            r6 = 0
            r4[r6] = r5
            r1.getMethod(r2, r4)
            r2 = move-result
            java.lang.Object[] r3 = new java.lang.Object[r3]
            android.content.Context r4 = r7.f4671b
            r3[r6] = r4
            r2.invoke(r1, r3)
            r1 = move-result
            java.lang.String r1 = (java.lang.String) r1
            r0 = r1
        L2a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.idtracking.UMTTFourTracker.mo10218f():java.lang.String");
    }
}
