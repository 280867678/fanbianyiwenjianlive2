package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes12.dex */
public class TbsMediaFactory {
    private Context a;
    private u b = null;
    private DexLoader c = null;

    public TbsMediaFactory(Context context) {
        this.a = null;
        this.a = context.getApplicationContext();
        a();
    }

    private void a() {
        if (this.a == null) {
            Log.e("TbsVideo", "TbsVideo needs context !!");
            return;
        }
        if (this.b == null) {
            f.a(true).a(this.a, false, false);
            this.b = f.a(true).a();
            u uVar = this.b;
            if (uVar != null) {
                this.c = uVar.b();
            }
        }
        if (this.b == null || this.c == null) {
            throw new RuntimeException("tbs core dex(s) load failure !!!");
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.b != null && (dexLoader = this.c) != null) {
            return new TbsMediaPlayer(new p(dexLoader, this.a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
