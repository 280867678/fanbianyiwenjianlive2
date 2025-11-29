package com.alipay.sdk.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.Closeable;

/* renamed from: com.alipay.sdk.util.h */
/* loaded from: classes.dex */
public class C2622h {
    /* renamed from: a */
    public static Drawable m35434a(String str, Context context) {
        return m35433a(str, context, 480);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:9:0x0032
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static android.graphics.drawable.Drawable m35433a(java.lang.String r2, android.content.Context r3, int r4) {
        /*
            r0 = 0
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L3a
            byte[] r2 = com.alipay.sdk.encrypt.C2584a.m35582a(r2)     // Catch: java.lang.Throwable -> L3a
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L3a
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Throwable -> L3b
            r2.<init>()     // Catch: java.lang.Throwable -> L3b
            if (r4 > 0) goto L13
            r4 = 240(0xf0, float:3.36E-43)
        L13:
            r2.inDensity = r4     // Catch: java.lang.Throwable -> L3b
            android.content.res.Resources r4 = r3.getResources()     // Catch: java.lang.Throwable -> L3b
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()     // Catch: java.lang.Throwable -> L3b
            int r4 = r4.densityDpi     // Catch: java.lang.Throwable -> L3b
            r2.inTargetDensity = r4     // Catch: java.lang.Throwable -> L3b
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r1, r0, r2)     // Catch: java.lang.Throwable -> L3b
            android.graphics.drawable.BitmapDrawable r4 = new android.graphics.drawable.BitmapDrawable     // Catch: java.lang.Throwable -> L3b
            android.content.res.Resources r3 = r3.getResources()     // Catch: java.lang.Throwable -> L3b
            r4.<init>(r3, r2)     // Catch: java.lang.Throwable -> L3b
            m35435a(r1)
            goto L3f
        L32:
            r2 = move-exception
            goto L36
        L34:
            r2 = move-exception
            r1 = r0
        L36:
            m35435a(r1)
            throw r2
        L3a:
            r1 = r0
        L3b:
            m35435a(r1)
            r4 = r0
        L3f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C2622h.m35433a(java.lang.String, android.content.Context, int):android.graphics.drawable.Drawable");
    }

    /* renamed from: a */
    public static void m35435a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
