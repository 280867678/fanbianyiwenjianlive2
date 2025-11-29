package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes2.dex */
public class TbsMediaFactory {

    /* renamed from: a  reason: collision with root package name */
    public Context f6891a;

    /* renamed from: b  reason: collision with root package name */
    public u f6892b = null;

    /* renamed from: c  reason: collision with root package name */
    public DexLoader f6893c = null;

    public TbsMediaFactory(Context context) {
        this.f6891a = null;
        this.f6891a = context.getApplicationContext();
        a();
    }

    private void a() {
        if (this.f6891a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.f6892b == null) {
            f.a(true).a(this.f6891a, false, false);
            this.f6892b = f.a(true).a();
            u uVar = this.f6892b;
            if (uVar != null) {
                this.f6893c = uVar.b();
            }
        }
        if (this.f6892b == null || this.f6893c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f6892b != null && (dexLoader = this.f6893c) != null) {
            return new TbsMediaPlayer(new p(dexLoader, this.f6891a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
