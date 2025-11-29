package com.tencent.liteav.g;

import android.media.MediaFormat;
import android.os.Build;
import com.tencent.liteav.c.i;
import com.tencent.liteav.d.g;

/* compiled from: VideoOutputListConfig.java */
/* loaded from: classes2.dex */
public class s extends i {
    private static s v;
    public int t;
    public int u;

    private s() {
    }

    private g f(g gVar) {
        int i = gVar.b;
        gVar.b = gVar.a;
        gVar.a = i;
        return gVar;
    }

    public static s r() {
        if (v == null) {
            v = new s();
        }
        return v;
    }

    public g a(boolean z) {
        g gVar = new g();
        gVar.c = 0;
        int i = this.u;
        if (i == 0) {
            gVar.a = 360;
            gVar.b = 640;
        } else if (i == 1) {
            gVar.a = 480;
            gVar.b = 640;
        } else if (i == 2) {
            gVar.a = 540;
            gVar.b = 960;
        } else if (i == 3) {
            gVar.a = 720;
            gVar.b = 1280;
        }
        return z ? f(gVar) : gVar;
    }

    public void d(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.a = mediaFormat.getInteger("sample-rate");
            this.b = mediaFormat.getInteger("channel-count");
        }
    }
}
