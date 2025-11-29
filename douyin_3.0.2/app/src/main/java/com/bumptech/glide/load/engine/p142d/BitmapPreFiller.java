package com.bumptech.glide.load.engine.p142d;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.engine.p140b.MemoryCache;
import com.bumptech.glide.load.engine.p142d.PreFillType;
import com.bumptech.glide.util.C1996l;
import java.util.HashMap;

/* renamed from: com.bumptech.glide.load.engine.d.b */
/* loaded from: classes.dex */
public final class BitmapPreFiller {

    /* renamed from: a */
    private final MemoryCache f11855a;

    /* renamed from: b */
    private final BitmapPool f11856b;

    /* renamed from: c */
    private final DecodeFormat f11857c;

    /* renamed from: d */
    private final Handler f11858d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private BitmapPreFillRunner f11859e;

    public BitmapPreFiller(MemoryCache jVar, BitmapPool eVar, DecodeFormat decodeFormat) {
        this.f11855a = jVar;
        this.f11856b = eVar;
        this.f11857c = decodeFormat;
    }

    /* renamed from: a */
    public void m24955a(PreFillType.C1885a... aVarArr) {
        Bitmap.Config config;
        BitmapPreFillRunner aVar = this.f11859e;
        if (aVar != null) {
            aVar.m24962a();
        }
        PreFillType[] dVarArr = new PreFillType[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            PreFillType.C1885a aVar2 = aVarArr[i];
            if (aVar2.m24946a() == null) {
                if (this.f11857c == DecodeFormat.PREFER_ARGB_8888) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                aVar2.m24944a(config);
            }
            dVarArr[i] = aVar2.m24943b();
        }
        this.f11859e = new BitmapPreFillRunner(this.f11856b, this.f11855a, m24954a(dVarArr));
        this.f11858d.post(this.f11859e);
    }

    @VisibleForTesting
    /* renamed from: a */
    PreFillQueue m24954a(PreFillType... dVarArr) {
        long b = (this.f11855a.mo25007b() - this.f11855a.mo25012a()) + this.f11856b.mo25074a();
        int i = 0;
        for (PreFillType dVar : dVarArr) {
            i += dVar.m24947d();
        }
        float f = ((float) b) / i;
        HashMap hashMap = new HashMap();
        for (PreFillType dVar2 : dVarArr) {
            hashMap.put(dVar2, Integer.valueOf(Math.round(dVar2.m24947d() * f) / m24956a(dVar2)));
        }
        return new PreFillQueue(hashMap);
    }

    /* renamed from: a */
    private static int m24956a(PreFillType dVar) {
        return C1996l.m24179a(dVar.m24950a(), dVar.m24949b(), dVar.m24948c());
    }
}
