package com.amap.api.p215b.p216a;

import android.content.Context;
import dalvik.system.DexFile;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BaseLoader.java */
/* renamed from: com.amap.api.b.a.as */
/* loaded from: classes.dex */
public abstract class AbstractC2247as extends ClassLoader {

    /* renamed from: a */
    protected final Context f11037a;

    /* renamed from: e */
    protected C2366r f11041e;

    /* renamed from: f */
    protected String f11042f;

    /* renamed from: b */
    protected final Map<String, Class<?>> f11038b = new HashMap();

    /* renamed from: c */
    protected DexFile f11039c = null;

    /* renamed from: d */
    volatile boolean f11040d = true;

    /* renamed from: g */
    protected volatile boolean f11043g = false;

    /* renamed from: h */
    protected volatile boolean f11044h = false;

    public AbstractC2247as(Context context, C2366r rVar, boolean z) {
        super(context.getClassLoader());
        this.f11037a = context;
        this.f11041e = rVar;
    }

    /* renamed from: a */
    public boolean m13573a() {
        return this.f11039c != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m13572b() {
        try {
            synchronized (this.f11038b) {
                this.f11038b.clear();
            }
            if (this.f11039c != null) {
                if (this.f11044h) {
                    synchronized (this.f11039c) {
                        this.f11039c.wait();
                    }
                }
                this.f11043g = true;
                this.f11039c.close();
            }
        } catch (Throwable th) {
            C2261ba.m13494a(th, "BaseLoader", "releaseDexFile()");
        }
    }
}
