package com.tencent.liteav.p376g;

import android.media.MediaFormat;
import android.os.Build;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p373d.C12588g;

/* renamed from: com.tencent.liteav.g.s */
/* loaded from: classes5.dex */
public class C12749s extends C12573i {

    /* renamed from: v */
    private static C12749s f44259v;

    /* renamed from: t */
    public int f44260t;

    /* renamed from: u */
    public int f44261u;

    /* renamed from: r */
    public static C12749s m28483r() {
        if (f44259v == null) {
            f44259v = new C12749s();
        }
        return f44259v;
    }

    private C12749s() {
    }

    /* renamed from: a */
    public C12588g m28486a(boolean z) {
        C12588g gVar = new C12588g();
        gVar.f43457c = 0;
        int i = this.f44261u;
        if (i == 0) {
            gVar.f43455a = 360;
            gVar.f43456b = 640;
        } else if (i == 1) {
            gVar.f43455a = 480;
            gVar.f43456b = 640;
        } else if (i == 2) {
            gVar.f43455a = 540;
            gVar.f43456b = 960;
        } else if (i == 3) {
            gVar.f43455a = 720;
            gVar.f43456b = C10678bc.f36266a;
        }
        return z ? m28484f(gVar) : gVar;
    }

    /* renamed from: f */
    private C12588g m28484f(C12588g gVar) {
        int i = gVar.f43456b;
        gVar.f43456b = gVar.f43455a;
        gVar.f43455a = i;
        return gVar;
    }

    /* renamed from: d */
    public void m28485d(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f43351a = mediaFormat.getInteger("sample-rate");
            this.f43352b = mediaFormat.getInteger("channel-count");
        }
    }
}
