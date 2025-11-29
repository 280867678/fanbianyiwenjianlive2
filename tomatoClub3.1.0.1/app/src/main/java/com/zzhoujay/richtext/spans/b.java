package com.zzhoujay.richtext.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import android.view.View;
import java.util.List;

/* compiled from: ClickableImageSpan.java */
/* loaded from: classes2.dex */
public class b extends ImageSpan implements d {
    private float a;
    private final int b;
    private final List<String> c;
    private final pp d;
    private final op e;

    public b(Drawable drawable, b bVar, op opVar, pp ppVar) {
        super(drawable, bVar.getSource());
        this.c = bVar.c;
        this.b = bVar.b;
        this.e = opVar;
        this.d = ppVar;
    }

    public boolean a(int i) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return false;
        }
        Rect bounds = drawable.getBounds();
        float f = i;
        float f2 = this.a;
        return f <= ((float) bounds.right) + f2 && f >= ((float) bounds.left) + f2;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        this.a = f;
    }

    @Override // com.zzhoujay.richtext.spans.a, android.text.style.ClickableSpan
    public void onClick(View view) {
        op opVar = this.e;
        if (opVar != null) {
            opVar.a(this.c, this.b);
        }
    }

    @Override // com.zzhoujay.richtext.spans.c
    public boolean onLongClick(View view) {
        pp ppVar = this.d;
        return ppVar != null && ppVar.a(this.c, this.b);
    }

    public b a() {
        return new b(null, this.c, this.b, null, null);
    }

    public b(Drawable drawable, List<String> list, int i, op opVar, pp ppVar) {
        super(drawable, list.get(i));
        this.c = list;
        this.b = i;
        this.e = opVar;
        this.d = ppVar;
    }
}
