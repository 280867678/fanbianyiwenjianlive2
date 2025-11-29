package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.util.a0;
import com.google.android.exoplayer2.y;

/* compiled from: TrackSelectorResult.java */
/* loaded from: classes.dex */
public final class h {
    public final int a;
    public final y[] b;
    public final f c;
    public final Object d;

    public h(y[] yVarArr, e[] eVarArr, Object obj) {
        this.b = yVarArr;
        this.c = new f(eVarArr);
        this.d = obj;
        this.a = yVarArr.length;
    }

    public boolean a(int i) {
        return this.b[i] != null;
    }

    public boolean a(h hVar) {
        if (hVar == null || hVar.c.a != this.c.a) {
            return false;
        }
        for (int i = 0; i < this.c.a; i++) {
            if (!a(hVar, i)) {
                return false;
            }
        }
        return true;
    }

    public boolean a(h hVar, int i) {
        return hVar != null && a0.a(this.b[i], hVar.b[i]) && a0.a(this.c.a(i), hVar.c.a(i));
    }
}
