package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.o */
/* loaded from: classes2.dex */
public class UMTTTwoTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34846f;

    public UMTTTwoTracker(Context context) {
        super("umtt2");
        this.f34846f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        Class<?> cls;
        try {
            if (!FieldManager.m7128b("header_tracking_umtt") || (cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent")) == null) {
                return null;
            }
            return (String) cls.getMethod("getUmtt2", Context.class).invoke(cls, this.f34846f);
        } catch (Throwable unused) {
            return null;
        }
    }
}
