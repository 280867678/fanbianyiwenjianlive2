package com.tencent.liteav.g;

import android.media.MediaFormat;
import android.os.Build;
import com.tencent.liteav.c.i;
import com.tencent.liteav.d.g;

/* compiled from: VideoOutputListConfig.java */
/* loaded from: classes3.dex */
public class s extends i {
    private static s v;
    public int t;
    public int u;

    public static s r() {
        if (v == null) {
            v = new s();
        }
        return v;
    }

    private s() {
    }

    public g a(boolean z) {
        g gVar = new g();
        gVar.c = 0;
        int i = this.u;
        if (i == 0) {
            gVar.f1001a = 360;
            gVar.f1002b = 640;
        } else if (i == 1) {
            gVar.f1001a = 480;
            gVar.f1002b = 640;
        } else if (i == 2) {
            gVar.f1001a = 540;
            gVar.f1002b = 960;
        } else if (i == 3) {
            gVar.f1001a = 720;
            gVar.f1002b = 1280;
        }
        return z ? f(gVar) : gVar;
    }

    private g f(g gVar) {
        int i = gVar.f1002b;
        gVar.f1002b = gVar.f1001a;
        gVar.f1001a = i;
        return gVar;
    }

    public void d(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.f974a = mediaFormat.getInteger("sample-rate");
            this.f975b = mediaFormat.getInteger("channel-count");
        }
    }
}
