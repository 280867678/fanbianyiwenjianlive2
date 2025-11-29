package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.maps.MapsInitializer;
import com.amap.api.p213a.p214a.CustomStyleRequest;

/* renamed from: com.amap.api.a.a.db */
/* loaded from: classes.dex */
public class CustomStyleTask implements Runnable {

    /* renamed from: a */
    private Context f9260a;

    /* renamed from: b */
    private IAMapDelegate f9261b;

    /* renamed from: c */
    private CustomStyleRequest f9262c;

    public CustomStyleTask(Context context, IAMapDelegate lmVar) {
        this.f9260a = context;
        this.f9261b = lmVar;
        if (this.f9262c == null) {
            this.f9262c = new CustomStyleRequest(this.f9260a, "");
        }
    }

    /* renamed from: a */
    public void m15647a(String str) {
        CustomStyleRequest daVar = this.f9262c;
        if (daVar != null) {
            daVar.m15649b(str);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        CustomStyleRequest.C2018a a;
        try {
            if (MapsInitializer.getNetWorkEnable()) {
                if (!(this.f9262c == null || (a = this.f9262c.m15110a()) == null || a.f9258a == null || this.f9261b == null)) {
                    this.f9261b.mo13928a(this.f9261b.getMapConfig().isCustomStyleEnable(), a.f9258a);
                }
                SDKLogHandler.m14818a(this.f9260a, C2044en.m15376e());
                this.f9261b.setRunLowFrame(false);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "CustomStyleTask", "download customStyle");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m15648a() {
        this.f9260a = null;
        if (this.f9262c != null) {
            this.f9262c = null;
        }
    }

    /* renamed from: b */
    public void m15646b() {
        ThreadUtil.m15451a().m15450a(this);
    }
}
