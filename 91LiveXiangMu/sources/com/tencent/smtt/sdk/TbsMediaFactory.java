package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes3.dex */
public class TbsMediaFactory {

    /* renamed from: a  reason: collision with root package name */
    private Context f764a;

    /* renamed from: b  reason: collision with root package name */
    private u f765b = null;
    private DexLoader c = null;

    public TbsMediaFactory(Context context) {
        this.f764a = null;
        this.f764a = context.getApplicationContext();
        a();
    }

    private void a() {
        if (this.f764a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.f765b == null) {
            f.a(true).a(this.f764a, false, false);
            this.f765b = f.a(true).a();
            u uVar = this.f765b;
            if (uVar != null) {
                this.c = uVar.b();
            }
        }
        if (this.f765b == null || this.c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f765b != null && (dexLoader = this.c) != null) {
            return new TbsMediaPlayer(new p(dexLoader, this.f764a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
