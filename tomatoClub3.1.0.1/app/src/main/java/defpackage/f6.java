package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.NonNull;

/* compiled from: TrackRectDrawable.java */
/* renamed from: f6  reason: default package */
/* loaded from: classes.dex */
public class f6 extends d6 {
    public f6(@NonNull ColorStateList colorStateList) {
        super(colorStateList);
    }

    @Override // defpackage.d6
    void a(Canvas canvas, Paint paint) {
        canvas.drawRect(getBounds(), paint);
    }
}
