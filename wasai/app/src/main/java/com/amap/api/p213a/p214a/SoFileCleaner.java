package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* renamed from: com.amap.api.a.a.ii */
/* loaded from: classes.dex */
public final class SoFileCleaner {

    /* renamed from: a */
    private IExecutor f10174a;

    /* renamed from: b */
    private FileProvider f10175b;

    /* renamed from: c */
    private Context f10176c;

    public SoFileCleaner(IExecutor icVar, FileProvider hzVar, Context context) {
        this.f10174a = icVar;
        this.f10175b = hzVar;
        this.f10176c = context;
    }

    /* renamed from: a */
    public final void m14556a(String str) {
        RunnableC2134a aVar = new RunnableC2134a(2, this.f10176c, this.f10175b, str);
        IExecutor icVar = this.f10174a;
        if (icVar != null) {
            icVar.m14574a(aVar);
        }
    }

    /* compiled from: SoFileCleaner.java */
    /* renamed from: com.amap.api.a.a.ii$a */
    /* loaded from: classes.dex */
    static class RunnableC2134a implements Runnable {

        /* renamed from: a */
        private int f10177a = 2;

        /* renamed from: b */
        private WeakReference<Context> f10178b;

        /* renamed from: c */
        private FileProvider f10179c;

        /* renamed from: d */
        private String f10180d;

        public RunnableC2134a(int i, Context context, FileProvider hzVar, String str) {
            if (context != null) {
                this.f10178b = new WeakReference<>(context);
            }
            this.f10179c = hzVar;
            this.f10180d = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            WeakReference<Context> weakReference;
            int i = this.f10177a;
            FileProvider hzVar = this.f10179c;
            if (hzVar != null) {
                if (i == 1) {
                    str = hzVar.m14605a();
                } else if (i == 2) {
                    str = hzVar.m14600a(this.f10180d);
                }
                if (!TextUtils.isEmpty(str) && (weakReference = this.f10178b) != null && weakReference.get() != null) {
                    FileProvider.m14587e(str);
                    if (this.f10177a == 1) {
                        SoFileManager.m14529c(this.f10178b.get());
                        return;
                    } else {
                        SoFileManager.m14528d(this.f10178b.get());
                        return;
                    }
                } else {
                    return;
                }
            }
            str = null;
            if (!TextUtils.isEmpty(str)) {
            }
        }
    }
}
