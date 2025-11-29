package com.umeng.commonsdk.statistics.noise;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.OnImprintChangedListener;

/* loaded from: classes2.dex */
public class Defcon implements OnImprintChangedListener {

    /* renamed from: a */
    public static Defcon f34882a;

    /* renamed from: b */
    public int f34883b = 0;

    /* renamed from: a */
    public static synchronized Defcon m6479a(Context context) {
        Defcon defcon;
        synchronized (Defcon.class) {
            if (f34882a == null) {
                f34882a = new Defcon();
                f34882a.m6480a(Integer.valueOf(UMEnvelopeBuild.m7100a(context, "defcon", "0")).intValue());
            }
            defcon = f34882a;
        }
        return defcon;
    }

    /* renamed from: b */
    public boolean m6478b() {
        return this.f34883b != 0;
    }

    /* renamed from: a */
    public long m6481a() {
        int i = this.f34883b;
        if (i == 1) {
            return 14400000L;
        }
        if (i != 2) {
            return i != 3 ? 0L : 86400000L;
        }
        return 28800000L;
    }

    /* renamed from: a */
    public void m6480a(int i) {
        if (i >= 0 && i <= 3) {
            this.f34883b = i;
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.OnImprintChangedListener
    /* renamed from: a */
    public void mo6477a(ImprintHandler.C5065a aVar) {
        m6480a(Integer.valueOf(aVar.m6557a("defcon", String.valueOf(0))).intValue());
    }
}
