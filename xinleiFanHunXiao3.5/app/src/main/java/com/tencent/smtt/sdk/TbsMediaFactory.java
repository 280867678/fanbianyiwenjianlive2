package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes9.dex */
public class TbsMediaFactory {

    /* renamed from: a */
    private Context f3539a;

    /* renamed from: b */
    private C8600u f3540b = null;

    /* renamed from: c */
    private DexLoader f3541c = null;

    public TbsMediaFactory(Context context) {
        this.f3539a = null;
        this.f3539a = context.getApplicationContext();
        m956a();
    }

    /* renamed from: a */
    private void m956a() {
        if (this.f3539a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.f3540b == null) {
            C8561f.m822a(true).m824a(this.f3539a, false, false);
            this.f3540b = C8561f.m822a(true).m826a();
            C8600u uVar = this.f3540b;
            if (uVar != null) {
                this.f3541c = uVar.m594b();
            }
        }
        if (this.f3540b == null || this.f3541c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f3540b != null && (dexLoader = this.f3541c) != null) {
            return new TbsMediaPlayer(new C8589p(dexLoader, this.f3539a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
