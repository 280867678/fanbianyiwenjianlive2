package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.sdk.openadsdk.core.f;

/* compiled from: DBAdapter.java */
/* loaded from: classes.dex */
public class e extends f {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile e f1991a;

    private e(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.f
    public /* bridge */ /* synthetic */ f.c a() {
        return super.a();
    }

    public static e a(Context context) {
        if (f1991a == null) {
            synchronized (e.class) {
                if (f1991a == null) {
                    f1991a = new e(context);
                }
            }
        }
        return f1991a;
    }
}
