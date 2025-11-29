package com.google.android.exoplayer2.trackselection;

import android.support.annotation.AbstractC0209ag;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.trackselection.g */
/* loaded from: classes4.dex */
public final class C6689g {

    /* renamed from: a */
    public final int f21839a;

    /* renamed from: b */
    private final AbstractC6687f[] f21840b;

    /* renamed from: c */
    private int f21841c;

    public C6689g(AbstractC6687f... fVarArr) {
        this.f21840b = fVarArr;
        this.f21839a = fVarArr.length;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public AbstractC6687f m48320a(int i) {
        return this.f21840b[i];
    }

    /* renamed from: a */
    public AbstractC6687f[] m48321a() {
        return (AbstractC6687f[]) this.f21840b.clone();
    }

    public int hashCode() {
        if (this.f21841c == 0) {
            this.f21841c = 527 + Arrays.hashCode(this.f21840b);
        }
        return this.f21841c;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f21840b, ((C6689g) obj).f21840b);
    }
}
