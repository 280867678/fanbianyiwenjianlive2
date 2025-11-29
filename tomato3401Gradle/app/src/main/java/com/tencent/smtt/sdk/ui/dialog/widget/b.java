package com.tencent.smtt.sdk.ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.StateListDrawable;
import android.support.v4.view.ViewCompat;
import android.widget.Button;

/* loaded from: classes3.dex */
public class b extends Button {

    /* renamed from: a  reason: collision with root package name */
    private int f1889a;

    /* renamed from: b  reason: collision with root package name */
    private int f1890b;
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
        this.f1889a = i;
        this.f1890b = Color.parseColor("#D0D0D0");
        a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(Context context, int i, int i2) {
        this(context, r5, r5, r5, r5, i2);
        float f = i;
    }

    public void a() {
        this.g = new c(this.f1889a, this.c, this.d, this.e, this.f);
        this.g.a(getWidth(), getHeight());
        this.h = new c(1342177280 | (this.f1889a & ViewCompat.MEASURED_SIZE_MASK), this.c, this.d, this.e, this.f);
        this.h.a(getWidth(), getHeight());
        this.i = new c(this.f1890b, this.c, this.d, this.e, this.f);
        this.i.a(getWidth(), getHeight());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.h);
        stateListDrawable.addState(new int[]{-16842910}, this.i);
        setBackgroundDrawable(stateListDrawable);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c cVar = this.g;
        if (cVar != null) {
            cVar.a(i3 - i, i4 - i2);
        }
        c cVar2 = this.h;
        if (cVar2 != null) {
            cVar2.a(i3 - i, i4 - i2);
        }
        c cVar3 = this.i;
        if (cVar3 != null) {
            cVar3.a(i3 - i, i4 - i2);
        }
    }
}
