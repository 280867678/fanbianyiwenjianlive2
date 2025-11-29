package com.google.android.exoplayer2.util;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.LocaleList;
import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public class o00O00o0 extends Paint {
    public o00O00o0() {
    }

    @Override // android.graphics.Paint
    public void setTextLocales(@NonNull LocaleList localeList) {
    }

    public o00O00o0(int i) {
        super(i);
    }

    public o00O00o0(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public o00O00o0(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
