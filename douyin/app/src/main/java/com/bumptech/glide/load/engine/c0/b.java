package com.bumptech.glide.load.engine.c0;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.a0.j;
import com.bumptech.glide.load.engine.c0.d;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.util.l;
import java.util.HashMap;

/* compiled from: BitmapPreFiller.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final j f3788a;

    /* renamed from: b  reason: collision with root package name */
    private final e f3789b;

    /* renamed from: c  reason: collision with root package name */
    private final DecodeFormat f3790c;

    /* renamed from: d  reason: collision with root package name */
    private final Handler f3791d = new Handler(Looper.getMainLooper());
    private a e;

    public b(j jVar, e eVar, DecodeFormat decodeFormat) {
        this.f3788a = jVar;
        this.f3789b = eVar;
        this.f3790c = decodeFormat;
    }

    public void a(d.a... aVarArr) {
        Bitmap.Config config;
        a aVar = this.e;
        if (aVar != null) {
            aVar.b();
        }
        d[] dVarArr = new d[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            d.a aVar2 = aVarArr[i];
            if (aVar2.b() == null) {
                if (this.f3790c == DecodeFormat.PREFER_ARGB_8888) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                aVar2.a(config);
            }
            dVarArr[i] = aVar2.a();
        }
        this.e = new a(this.f3789b, this.f3788a, a(dVarArr));
        this.f3791d.post(this.e);
    }

    @VisibleForTesting
    c a(d... dVarArr) {
        long c2 = (this.f3788a.c() - this.f3788a.b()) + this.f3789b.c();
        int i = 0;
        for (d dVar : dVarArr) {
            i += dVar.c();
        }
        float f = ((float) c2) / i;
        HashMap hashMap = new HashMap();
        for (d dVar2 : dVarArr) {
            hashMap.put(dVar2, Integer.valueOf(Math.round(dVar2.c() * f) / a(dVar2)));
        }
        return new c(hashMap);
    }

    private static int a(d dVar) {
        return l.a(dVar.d(), dVar.b(), dVar.a());
    }
}
