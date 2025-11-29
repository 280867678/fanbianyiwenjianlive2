package com.google.android.exoplayer2.util;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class oO00000 extends o0o0000 {
    public final oO0Oo OooOoo;
    public final o00O0O0 OooOoo0;

    public oO00000(o000OO00 o000oo00, ooo0Oo0 ooo0oo0, oO0Oo oo0oo) {
        super(o000oo00, ooo0oo0);
        this.OooOoo = oo0oo;
        o00O0O0 o00o0o0 = new o00O0O0(o000oo00, this, new o0OOO0("__container", ooo0oo0.OooOOO(), false));
        this.OooOoo0 = o00o0o0;
        o00o0o0.OooO0O0(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.google.android.exoplayer2.util.o0o0000, com.google.android.exoplayer2.util.o00O0O0O
    public void OooO0Oo(RectF rectF, Matrix matrix, boolean z) {
        super.OooO0Oo(rectF, matrix, z);
        this.OooOoo0.OooO0Oo(rectF, this.OooOOO0, z);
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    public void OooOOo(@NonNull Canvas canvas, Matrix matrix, int i) {
        this.OooOoo0.OooO0o(canvas, matrix, i);
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    @Nullable
    public o0OO000 OooOo00() {
        o0OO000 OooOo00 = super.OooOo00();
        return OooOo00 != null ? OooOo00 : this.OooOoo.OooOo00();
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    @Nullable
    public oO00O0o OooOo0O() {
        oO00O0o OooOo0O = super.OooOo0O();
        return OooOo0O != null ? OooOo0O : this.OooOoo.OooOo0O();
    }

    @Override // com.google.android.exoplayer2.util.o0o0000
    public void Oooo000(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2) {
        this.OooOoo0.OooO0OO(o0o00ooo, i, list, o0o00ooo2);
    }
}
