package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes5.dex */
public class TbsMediaFactory {

    /* renamed from: a */
    private Context f45996a;

    /* renamed from: b */
    private C13238u f45997b = null;

    /* renamed from: c */
    private DexLoader f45998c = null;

    public TbsMediaFactory(Context context) {
        this.f45996a = null;
        this.f45996a = context.getApplicationContext();
        m27157a();
    }

    /* renamed from: a */
    private void m27157a() {
        if (this.f45996a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.f45997b == null) {
            C13199f.m27023a(true).m27025a(this.f45996a, false, false);
            this.f45997b = C13199f.m27023a(true).m27027a();
            C13238u uVar = this.f45997b;
            if (uVar != null) {
                this.f45998c = uVar.m26795b();
            }
        }
        if (this.f45997b == null || this.f45998c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f45997b != null && (dexLoader = this.f45998c) != null) {
            return new TbsMediaPlayer(new C13227p(dexLoader, this.f45996a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
