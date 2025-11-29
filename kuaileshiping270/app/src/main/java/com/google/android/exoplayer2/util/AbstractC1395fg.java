package com.google.android.exoplayer2.util;

import android.os.SystemClock;
import org.json.JSONException;

/* renamed from: com.google.android.exoplayer2.util.fg */
/* loaded from: classes6.dex */
public abstract class AbstractC1395fg implements AbstractC1499ig {
    public AbstractC1465hg OooO0OO;
    public long OooO00o = System.currentTimeMillis();
    public long OooO0O0 = SystemClock.elapsedRealtime();
    public boolean OooO0Oo = true;

    public AbstractC1395fg(AbstractC1465hg hgVar) {
        this.OooO0OO = hgVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    public final long OooO00o() {
        return this.OooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    public final String OooO0O0() {
        try {
            return this.OooO0OO.mo939a().toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    public final byte OooO0OO() {
        return (byte) ((!this.OooO0Oo ? 1 : 0) | 128);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    public final boolean OooO0Oo() {
        return this.OooO0Oo;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    /* renamed from: c */
    public final long mo962c() {
        return this.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    /* renamed from: f */
    public final AbstractC1465hg mo961f() {
        return this.OooO0OO;
    }
}
