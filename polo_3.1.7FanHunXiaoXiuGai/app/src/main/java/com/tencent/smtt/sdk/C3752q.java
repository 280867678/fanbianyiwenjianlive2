package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.q */
/* loaded from: classes2.dex */
public class C3752q {

    /* renamed from: a */
    public DexLoader f11224a;

    /* renamed from: b */
    public Object f11225b = null;

    public C3752q(DexLoader dexLoader) {
        this.f11224a = null;
        this.f11224a = dexLoader;
    }

    /* renamed from: a */
    public Object m11584a(Context context, Object obj, Bundle bundle) {
        DexLoader dexLoader = this.f11224a;
        if (dexLoader != null) {
            this.f11225b = dexLoader.newInstance("com.tencent.tbs.cache.TbsVideoCacheTaskProxy", new Class[]{Context.class, Object.class, Bundle.class}, context, obj, bundle);
        }
        return this.f11225b;
    }

    /* renamed from: a */
    public void m11585a() {
        DexLoader dexLoader = this.f11224a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f11225b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "pauseTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: a */
    public void m11583a(boolean z) {
        DexLoader dexLoader = this.f11224a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f11225b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "removeTask", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    /* renamed from: b */
    public void m11582b() {
        DexLoader dexLoader = this.f11224a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f11225b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "resumeTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: c */
    public void m11581c() {
        DexLoader dexLoader = this.f11224a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f11225b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "stopTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: d */
    public long m11580d() {
        DexLoader dexLoader = this.f11224a;
        if (dexLoader == null) {
            return 0L;
        }
        Object invokeMethod = dexLoader.invokeMethod(this.f11225b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getContentLength", new Class[0], new Object[0]);
        if (invokeMethod instanceof Long) {
            return ((Long) invokeMethod).longValue();
        }
        return 0L;
    }

    /* renamed from: e */
    public int m11579e() {
        DexLoader dexLoader = this.f11224a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f11225b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getDownloadedSize", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }

    /* renamed from: f */
    public int m11578f() {
        DexLoader dexLoader = this.f11224a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f11225b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getProgress", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }
}
