package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes2.dex */
public class TbsMediaFactory {

    /* renamed from: a */
    public Context f33359a;

    /* renamed from: b */
    public C4844s f33360b = null;

    /* renamed from: c */
    public DexLoader f33361c = null;

    public TbsMediaFactory(Context context) {
        this.f33359a = null;
        this.f33359a = context.getApplicationContext();
        m8117a();
    }

    /* renamed from: a */
    private void m8117a() {
        if (this.f33359a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.f33360b == null) {
            C4810d.m8036a(true).m8038a(this.f33359a, false, false);
            this.f33360b = C4810d.m8036a(true).m8040a();
            C4844s sVar = this.f33360b;
            if (sVar != null) {
                this.f33361c = sVar.m7836b();
            }
        }
        if (this.f33360b == null || this.f33361c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f33360b != null && (dexLoader = this.f33361c) != null) {
            return new TbsMediaPlayer(new C4838n(dexLoader, this.f33359a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
