package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* renamed from: com.tencent.smtt.sdk.r */
/* loaded from: classes4.dex */
public class C2636r {

    /* renamed from: a */
    public DexLoader f1794a;

    /* renamed from: b */
    public Object f1795b = null;

    public C2636r(DexLoader dexLoader) {
        this.f1794a = null;
        this.f1794a = dexLoader;
    }

    /* renamed from: a */
    public Object m474a(Context context, Object obj, Bundle bundle) {
        DexLoader dexLoader = this.f1794a;
        if (dexLoader != null) {
            this.f1795b = dexLoader.newInstance("com.tencent.tbs.cache.TbsVideoCacheTaskProxy", new Class[]{Context.class, Object.class, Bundle.class}, context, obj, bundle);
        }
        return this.f1795b;
    }

    /* renamed from: a */
    public void m475a() {
        DexLoader dexLoader = this.f1794a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f1795b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "pauseTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: a */
    public void m473a(boolean z) {
        DexLoader dexLoader = this.f1794a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f1795b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "removeTask", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    /* renamed from: b */
    public void m472b() {
        DexLoader dexLoader = this.f1794a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f1795b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "resumeTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: c */
    public void m471c() {
        DexLoader dexLoader = this.f1794a;
        if (dexLoader != null) {
            dexLoader.invokeMethod(this.f1795b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "stopTask", new Class[0], new Object[0]);
        }
    }

    /* renamed from: d */
    public long m470d() {
        DexLoader dexLoader = this.f1794a;
        if (dexLoader == null) {
            return 0L;
        }
        Object invokeMethod = dexLoader.invokeMethod(this.f1795b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getContentLength", new Class[0], new Object[0]);
        if (invokeMethod instanceof Long) {
            return ((Long) invokeMethod).longValue();
        }
        return 0L;
    }

    /* renamed from: e */
    public int m469e() {
        DexLoader dexLoader = this.f1794a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f1795b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getDownloadedSize", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }

    /* renamed from: f */
    public int m468f() {
        DexLoader dexLoader = this.f1794a;
        if (dexLoader != null) {
            Object invokeMethod = dexLoader.invokeMethod(this.f1795b, "com.tencent.tbs.cache.TbsVideoCacheTaskProxy", "getProgress", new Class[0], new Object[0]);
            if (invokeMethod instanceof Integer) {
                return ((Integer) invokeMethod).intValue();
            }
        }
        return 0;
    }
}
