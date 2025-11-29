package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: CircleSprite.java */
/* renamed from: z9  reason: default package */
/* loaded from: classes.dex */
public class z9 extends ca {
    @Override // defpackage.ca
    public void a(Canvas canvas, Paint paint) {
        if (b() != null) {
            canvas.drawCircle(b().centerX(), b().centerY(), Math.min(b().width(), b().height()) / 2, paint);
        }
    }
}
