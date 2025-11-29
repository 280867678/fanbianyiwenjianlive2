package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes2.dex */
public class TbsMediaFactory {

    /* renamed from: a */
    public Context f10944a;

    /* renamed from: b */
    public C3762u f10945b = null;

    /* renamed from: c */
    public DexLoader f10946c = null;

    public TbsMediaFactory(Context context) {
        this.f10944a = null;
        this.f10944a = context.getApplicationContext();
        m11896a();
    }

    /* renamed from: a */
    private void m11896a() {
        if (this.f10944a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.f10945b == null) {
            C3723f.m11762a(true).m11764a(this.f10944a, false, false);
            this.f10945b = C3723f.m11762a(true).m11766a();
            C3762u uVar = this.f10945b;
            if (uVar != null) {
                this.f10946c = uVar.m11534b();
            }
        }
        if (this.f10945b == null || this.f10946c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f10945b != null && (dexLoader = this.f10946c) != null) {
            return new TbsMediaPlayer(new C3751p(dexLoader, this.f10944a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
