package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.o */
/* loaded from: classes2.dex */
public class C4839o {

    /* renamed from: a */
    public DexLoader f33586a;

    /* renamed from: b */
    public Object f33587b = null;

    public C4839o(DexLoader dexLoader) {
        this.f33586a = null;
        this.f33586a = dexLoader;
    }

    /* renamed from: a */
    public Object m7861a(Context context, Object obj, Bundle bundle) {
        DexLoader dexLoader = this.f33586a;
        if (dexLoader != null) {
            this.f33587b = dexLoader.newInstance("com.tencent.tbs.cache.TbsVideoCacheTaskProxy", new Class[]{Context.class, Object.class, Bundle.class}, context, obj, bundle);
        }
        return this.f33587b;
    }

    /* renamed from: a */
    public void m7862a() {
        DexLoader dexLoader = this.f33586a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f33587b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "pauseTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: a */
    public void m7860a(boolean z) {
        DexLoader dexLoader = this.f33586a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f33587b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "removeTask", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    /* renamed from: b */
    public void m7859b() {
        DexLoader dexLoader = this.f33586a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f33587b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "resumeTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: c */
    public void m7858c() {
        DexLoader dexLoader = this.f33586a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f33587b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "stopTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: d */
    public long m7857d() {
        DexLoader dexLoader = this.f33586a;
        if (dexLoader == null) {
            return 0L;
        }
        Object invokeMethod = dexLoader.invokeMethod(this.f33587b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getContentLength", new Class[0], new Object[0]);
        if (invokeMethod instanceof Long) {
            return ((Long) invokeMethod).longValue();
        }
        return 0L;
    }

    /* renamed from: e */
    public int m7856e() {
        DexLoader dexLoader = this.f33586a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f33587b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getDownloadedSize", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }

    /* renamed from: f */
    public int m7855f() {
        DexLoader dexLoader = this.f33586a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f33587b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getProgress", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }
}
