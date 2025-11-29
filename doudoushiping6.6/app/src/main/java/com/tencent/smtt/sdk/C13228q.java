package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.q */
/* loaded from: classes5.dex */
class C13228q {

    /* renamed from: a */
    private DexLoader f46276a;

    /* renamed from: b */
    private Object f46277b = null;

    public C13228q(DexLoader dexLoader) {
        this.f46276a = null;
        this.f46276a = dexLoader;
    }

    /* renamed from: a */
    public Object m26845a(Context context, Object obj, Bundle bundle) {
        DexLoader dexLoader = this.f46276a;
        if (dexLoader != null) {
            this.f46277b = dexLoader.newInstance("com.tencent.tbs.cache.TbsVideoCacheTaskProxy", new Class[]{Context.class, Object.class, Bundle.class}, context, obj, bundle);
        }
        return this.f46277b;
    }

    /* renamed from: a */
    public void m26846a() {
        DexLoader dexLoader = this.f46276a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f46277b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "pauseTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: a */
    public void m26844a(boolean z) {
        DexLoader dexLoader = this.f46276a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f46277b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "removeTask", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    /* renamed from: b */
    public void m26843b() {
        DexLoader dexLoader = this.f46276a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f46277b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "resumeTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: c */
    public void m26842c() {
        DexLoader dexLoader = this.f46276a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f46277b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "stopTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: d */
    public long m26841d() {
        DexLoader dexLoader = this.f46276a;
        if (dexLoader == null) {
            return 0L;
        }
        Object invokeMethod = dexLoader.invokeMethod(this.f46277b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getContentLength", new Class[0], new Object[0]);
        if (invokeMethod instanceof Long) {
            return ((Long) invokeMethod).longValue();
        }
        return 0L;
    }

    /* renamed from: e */
    public int m26840e() {
        DexLoader dexLoader = this.f46276a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f46277b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getDownloadedSize", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }

    /* renamed from: f */
    public int m26839f() {
        DexLoader dexLoader = this.f46276a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f46277b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getProgress", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }
}
