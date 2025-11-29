package com.tencent.smtt.sdk.ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.Button;

public class b extends Button {
    private int a;
    private int b;
    private float c;
    private float d;
    private float e;
    private float f;
    private c g;
    private c h;
    private c i;

    public b(Context context, float f, float f2, float f3, float f4, int i) {
        super(context);
        this.g = null;
        this.h = null;
        this.i = null;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.a = i;
        this.b = Color.parseColor("#D0D0D0");
        a();
    }

    public b(Context context, int i, int i2) {
        float f = (float) i;
        this(context, f, f, f, f, i2);
    }

    public void a() {
        this.g = new c(this.a, this.c, this.d, this.e, this.f);
        this.g.a(getWidth(), getHeight());
        this.h = new c(1342177280 | (this.a & 16777215), this.c, this.d, this.e, this.f);
        this.h.a(getWidth(), getHeight());
        this.i = new c(this.b, this.c, this.d, this.e, this.f);
        this.i.a(getWidth(), getHeight());
        Drawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.h);
        stateListDrawable.addState(new int[]{-16842910}, this.i);
        setBackgroundDrawable(stateListDrawable);
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c cVar = this.g;
        if (cVar != null) {
            cVar.a(i3 - i, i4 - i2);
        }
        cVar = this.h;
        if (cVar != null) {
            cVar.a(i3 - i, i4 - i2);
        }
        cVar = this.i;
        if (cVar != null) {
            cVar.a(i3 - i, i4 - i2);
        }
    }
}
