package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.q */
class C4689q {

    /* renamed from: a */
    private DexLoader f2569a = null;

    /* renamed from: b */
    private Object f2570b = null;

    public C4689q(DexLoader dexLoader) {
        this.f2569a = dexLoader;
    }

    /* renamed from: a */
    public Object mo52418a(Context context, Object obj, Bundle bundle) {
        DexLoader dexLoader = this.f2569a;
        if (dexLoader != null) {
            this.f2570b = dexLoader.newInstance("com.tencent.tbs.cache.TbsVideoCacheTaskProxy", new Class[]{Context.class, Object.class, Bundle.class}, context, obj, bundle);
        }
        return this.f2570b;
    }

    /* renamed from: a */
    public void mo52419a() {
        DexLoader dexLoader = this.f2569a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f2570b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "pauseTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: a */
    public void mo52420a(boolean z) {
        DexLoader dexLoader = this.f2569a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f2570b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "removeTask", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    /* renamed from: b */
    public void mo52421b() {
        DexLoader dexLoader = this.f2569a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f2570b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "resumeTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: c */
    public void mo52422c() {
        DexLoader dexLoader = this.f2569a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f2570b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "stopTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: d */
    public long mo52423d() {
        DexLoader dexLoader = this.f2569a;
        if (dexLoader == null) {
            return 0;
        }
        Object invokeMethod = dexLoader.invokeMethod(this.f2570b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getContentLength", new Class[0], new Object[0]);
        if (invokeMethod instanceof Long) {
            return ((Long) invokeMethod).longValue();
        }
        return 0;
    }

    /* renamed from: e */
    public int mo52424e() {
        DexLoader dexLoader = this.f2569a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f2570b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getDownloadedSize", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }

    /* renamed from: f */
    public int mo52425f() {
        DexLoader dexLoader = this.f2569a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f2570b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getProgress", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }
}
