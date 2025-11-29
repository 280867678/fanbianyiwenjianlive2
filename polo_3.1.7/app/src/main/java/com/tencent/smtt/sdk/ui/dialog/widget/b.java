package com.tencent.smtt.sdk.ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.StateListDrawable;
import android.support.v4.view.ViewCompat;
import android.widget.Button;

/* loaded from: classes2.dex */
public class b extends Button {

    /* renamed from: a  reason: collision with root package name */
    public int f7205a;

    /* renamed from: b  reason: collision with root package name */
    public int f7206b;

    /* renamed from: c  reason: collision with root package name */
    public float f7207c;

    /* renamed from: d  reason: collision with root package name */
    public float f7208d;

    /* renamed from: e  reason: collision with root package name */
    public float f7209e;

    /* renamed from: f  reason: collision with root package name */
    public float f7210f;

    /* renamed from: g  reason: collision with root package name */
    public c f7211g;

    /* renamed from: h  reason: collision with root package name */
    public c f7212h;

    /* renamed from: i  reason: collision with root package name */
    public c f7213i;

    public b(Context context, float f2, float f3, float f4, float f5, int i2) {
        super(context);
        this.f7211g = null;
        this.f7212h = null;
        this.f7213i = null;
        this.f7207c = f2;
        this.f7208d = f3;
        this.f7209e = f4;
        this.f7210f = f5;
        this.f7205a = i2;
        this.f7206b = Color.parseColor("#D0D0D0");
        a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b(android.content.Context r8, int r9, int r10) {
        /*
            r7 = this;
            float r5 = (float) r9
            r0 = r7
            r1 = r8
            r2 = r5
            r3 = r5
            r4 = r5
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.ui.dialog.widget.b.<init>(android.content.Context, int, int):void");
    }

    public void a() {
        this.f7211g = new c(this.f7205a, this.f7207c, this.f7208d, this.f7209e, this.f7210f);
        this.f7211g.a(getWidth(), getHeight());
        this.f7212h = new c(1342177280 | (this.f7205a & ViewCompat.MEASURED_SIZE_MASK), this.f7207c, this.f7208d, this.f7209e, this.f7210f);
        this.f7212h.a(getWidth(), getHeight());
        this.f7213i = new c(this.f7206b, this.f7207c, this.f7208d, this.f7209e, this.f7210f);
        this.f7213i.a(getWidth(), getHeight());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.f7211g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.f7212h);
        stateListDrawable.addState(new int[]{-16842910}, this.f7213i);
        setBackgroundDrawable(stateListDrawable);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        c cVar = this.f7211g;
        if (cVar != null) {
            cVar.a(i4 - i2, i5 - i3);
        }
        c cVar2 = this.f7212h;
        if (cVar2 != null) {
            cVar2.a(i4 - i2, i5 - i3);
        }
        c cVar3 = this.f7213i;
        if (cVar3 != null) {
            cVar3.a(i4 - i2, i5 - i3);
        }
    }
}
