package com.amap.api.p213a.p214a;

import android.content.Context;
import dalvik.system.DexFile;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.amap.api.a.a.ho */
/* loaded from: classes.dex */
public abstract class BaseLoader extends ClassLoader {

    /* renamed from: a */
    protected final Context f10081a;

    /* renamed from: e */
    protected SDKInfo f10085e;

    /* renamed from: f */
    protected String f10086f;

    /* renamed from: b */
    protected final Map<String, Class<?>> f10082b = new HashMap();

    /* renamed from: c */
    protected DexFile f10083c = null;

    /* renamed from: d */
    volatile boolean f10084d = true;

    /* renamed from: g */
    protected volatile boolean f10087g = false;

    /* renamed from: h */
    protected volatile boolean f10088h = false;

    public BaseLoader(Context context, SDKInfo glVar, boolean z) {
        super(context.getClassLoader());
        this.f10081a = context;
        this.f10085e = glVar;
    }

    /* renamed from: a */
    public boolean m14696a() {
        return this.f10083c != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m14695b() {
        try {
            synchronized (this.f10082b) {
                this.f10082b.clear();
            }
            if (this.f10083c != null) {
                if (this.f10088h) {
                    synchronized (this.f10083c) {
                        this.f10083c.wait();
                    }
                }
                this.f10087g = true;
                this.f10083c.close();
            }
        } catch (Throwable th) {
            C2127hw.m14617a(th, "BaseLoader", "releaseDexFile()");
        }
    }
}
