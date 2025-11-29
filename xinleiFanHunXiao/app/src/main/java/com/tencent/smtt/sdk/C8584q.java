package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.q */
/* loaded from: classes12.dex */
class C8584q {

    /* renamed from: a */
    private DexLoader f3821a;

    /* renamed from: b */
    private Object f3822b = null;

    public C8584q(DexLoader dexLoader) {
        this.f3821a = null;
        this.f3821a = dexLoader;
    }

    /* renamed from: a */
    public Object m771a(Context context, Object obj, Bundle bundle) {
        DexLoader dexLoader = this.f3821a;
        if (dexLoader != null) {
            this.f3822b = dexLoader.newInstance("com.tencent.tbs.cache.TbsVideoCacheTaskProxy", new Class[]{Context.class, Object.class, Bundle.class}, context, obj, bundle);
        }
        return this.f3822b;
    }

    /* renamed from: a */
    public void m772a() {
        DexLoader dexLoader = this.f3821a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3822b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "pauseTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: a */
    public void m770a(boolean z) {
        DexLoader dexLoader = this.f3821a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3822b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "removeTask", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    /* renamed from: b */
    public void m769b() {
        DexLoader dexLoader = this.f3821a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3822b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "resumeTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: c */
    public void m768c() {
        DexLoader dexLoader = this.f3821a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3822b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "stopTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: d */
    public long m767d() {
        DexLoader dexLoader = this.f3821a;
        if (dexLoader == null) {
            return 0L;
        }
        Object invokeMethod = dexLoader.invokeMethod(this.f3822b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getContentLength", new Class[0], new Object[0]);
        if (invokeMethod instanceof Long) {
            return ((Long) invokeMethod).longValue();
        }
        return 0L;
    }

    /* renamed from: e */
    public int m766e() {
        DexLoader dexLoader = this.f3821a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f3822b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getDownloadedSize", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }

    /* renamed from: f */
    public int m765f() {
        DexLoader dexLoader = this.f3821a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f3822b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getProgress", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }
}
