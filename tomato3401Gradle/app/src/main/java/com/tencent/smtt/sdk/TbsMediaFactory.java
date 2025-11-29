package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes3.dex */
public class TbsMediaFactory {

    /* renamed from: a  reason: collision with root package name */
    private Context f1729a;

    /* renamed from: b  reason: collision with root package name */
    private u f1730b = null;
    private DexLoader c = null;

    public TbsMediaFactory(Context context) {
        this.f1729a = null;
        this.f1729a = context.getApplicationContext();
        a();
    }

    private void a() {
        if (this.f1729a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.f1730b == null) {
            f.a(true).a(this.f1729a, false, false);
            this.f1730b = f.a(true).a();
            u uVar = this.f1730b;
            if (uVar != null) {
                this.c = uVar.b();
            }
        }
        if (this.f1730b == null || this.c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f1730b != null && (dexLoader = this.c) != null) {
            return new TbsMediaPlayer(new p(dexLoader, this.f1729a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
