package com.bumptech.glide.load.engine.p149d;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.engine.p147b.MemoryCache;
import com.bumptech.glide.load.engine.p149d.PreFillType;
import com.bumptech.glide.util.C2281l;
import java.util.HashMap;

/* renamed from: com.bumptech.glide.load.engine.d.b */
/* loaded from: classes.dex */
public final class BitmapPreFiller {

    /* renamed from: a */
    private final MemoryCache f13599a;

    /* renamed from: b */
    private final BitmapPool f13600b;

    /* renamed from: c */
    private final DecodeFormat f13601c;

    /* renamed from: d */
    private final Handler f13602d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    private BitmapPreFillRunner f13603e;

    public BitmapPreFiller(MemoryCache jVar, BitmapPool eVar, DecodeFormat decodeFormat) {
        this.f13599a = jVar;
        this.f13600b = eVar;
        this.f13601c = decodeFormat;
    }

    /* renamed from: a */
    public void m28088a(PreFillType.C2170a... aVarArr) {
        Bitmap.Config config;
        BitmapPreFillRunner aVar = this.f13603e;
        if (aVar != null) {
            aVar.m28095a();
        }
        PreFillType[] dVarArr = new PreFillType[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            PreFillType.C2170a aVar2 = aVarArr[i];
            if (aVar2.m28079a() == null) {
                if (this.f13601c == DecodeFormat.PREFER_ARGB_8888) {
                    config = Bitmap.Config.ARGB_8888;
                } else {
                    config = Bitmap.Config.RGB_565;
                }
                aVar2.m28077a(config);
            }
            dVarArr[i] = aVar2.m28076b();
        }
        this.f13603e = new BitmapPreFillRunner(this.f13600b, this.f13599a, m28087a(dVarArr));
        this.f13602d.post(this.f13603e);
    }

    @VisibleForTesting
    /* renamed from: a */
    PreFillQueue m28087a(PreFillType... dVarArr) {
        long b = (this.f13599a.mo28140b() - this.f13599a.mo28145a()) + this.f13600b.mo28207a();
        int i = 0;
        for (PreFillType dVar : dVarArr) {
            i += dVar.m28080d();
        }
        float f = ((float) b) / i;
        HashMap hashMap = new HashMap();
        for (PreFillType dVar2 : dVarArr) {
            hashMap.put(dVar2, Integer.valueOf(Math.round(dVar2.m28080d() * f) / m28089a(dVar2)));
        }
        return new PreFillQueue(hashMap);
    }

    /* renamed from: a */
    private static int m28089a(PreFillType dVar) {
        return C2281l.m27312a(dVar.m28083a(), dVar.m28082b(), dVar.m28081c());
    }
}
