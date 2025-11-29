package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

public class TbsMediaFactory {

    /* renamed from: a */
    private Context f2289a = null;

    /* renamed from: b */
    private C4699u f2290b = null;

    /* renamed from: c */
    private DexLoader f2291c = null;

    public TbsMediaFactory(Context context) {
        this.f2289a = context.getApplicationContext();
        m2408a();
    }

    /* renamed from: a */
    private void m2408a() {
        if (this.f2289a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.f2290b == null) {
            C4660f.m2539a(true).mo52303a(this.f2289a, false, false);
            this.f2290b = C4660f.m2539a(true).mo52302a();
            C4699u uVar = this.f2290b;
            if (uVar != null) {
                this.f2291c = uVar.mo52445b();
            }
        }
        if (this.f2290b == null || this.f2291c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f2290b != null && (dexLoader = this.f2291c) != null) {
            return new TbsMediaPlayer(new C4688p(dexLoader, this.f2289a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
