package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.q */
/* loaded from: classes9.dex */
class C8590q {

    /* renamed from: a */
    private DexLoader f3819a;

    /* renamed from: b */
    private Object f3820b = null;

    public C8590q(DexLoader dexLoader) {
        this.f3819a = null;
        this.f3819a = dexLoader;
    }

    /* renamed from: a */
    public Object m644a(Context context, Object obj, Bundle bundle) {
        DexLoader dexLoader = this.f3819a;
        if (dexLoader != null) {
            this.f3820b = dexLoader.newInstance("com.tencent.tbs.cache.TbsVideoCacheTaskProxy", new Class[]{Context.class, Object.class, Bundle.class}, context, obj, bundle);
        }
        return this.f3820b;
    }

    /* renamed from: a */
    public void m645a() {
        DexLoader dexLoader = this.f3819a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3820b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "pauseTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: a */
    public void m643a(boolean z) {
        DexLoader dexLoader = this.f3819a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3820b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "removeTask", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    /* renamed from: b */
    public void m642b() {
        DexLoader dexLoader = this.f3819a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3820b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "resumeTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: c */
    public void m641c() {
        DexLoader dexLoader = this.f3819a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f3820b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "stopTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: d */
    public long m640d() {
        DexLoader dexLoader = this.f3819a;
        if (dexLoader == null) {
            return 0L;
        }
        Object invokeMethod = dexLoader.invokeMethod(this.f3820b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getContentLength", new Class[0], new Object[0]);
        if (invokeMethod instanceof Long) {
            return ((Long) invokeMethod).longValue();
        }
        return 0L;
    }

    /* renamed from: e */
    public int m639e() {
        DexLoader dexLoader = this.f3819a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f3820b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getDownloadedSize", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }

    /* renamed from: f */
    public int m638f() {
        DexLoader dexLoader = this.f3819a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f3820b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getProgress", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }
}
