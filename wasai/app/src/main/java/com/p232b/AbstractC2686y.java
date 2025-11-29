package com.p232b;

import android.content.Context;
import dalvik.system.DexFile;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BaseLoader.java */
/* renamed from: com.b.y */
/* loaded from: classes.dex */
abstract class AbstractC2686y extends ClassLoader {

    /* renamed from: a */
    protected final Context f13354a;

    /* renamed from: e */
    protected C2651dn f13358e;

    /* renamed from: f */
    protected String f13359f;

    /* renamed from: b */
    protected final Map<String, Class<?>> f13355b = new HashMap();

    /* renamed from: c */
    protected DexFile f13356c = null;

    /* renamed from: d */
    volatile boolean f13357d = true;

    /* renamed from: g */
    protected volatile boolean f13360g = false;

    /* renamed from: h */
    protected volatile boolean f13361h = false;

    public AbstractC2686y(Context context, C2651dn dnVar) {
        super(context.getClassLoader());
        this.f13354a = context;
        this.f13358e = dnVar;
    }

    /* renamed from: a */
    public final boolean m11583a() {
        return this.f13356c != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final void m11582b() {
        try {
            synchronized (this.f13355b) {
                this.f13355b.clear();
            }
            if (this.f13356c != null) {
                if (this.f13361h) {
                    synchronized (this.f13356c) {
                        this.f13356c.wait();
                    }
                }
                this.f13360g = true;
                this.f13356c.close();
            }
        } catch (Throwable th) {
            C2660h.m11693a(th, "BaseLoader", "releaseDexFile()");
        }
    }
}
