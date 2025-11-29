package com.tencent.smtt.sdk.p034ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.StateListDrawable;
import android.widget.Button;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.b */
/* loaded from: classes4.dex */
public class C2657b extends Button {

    /* renamed from: a */
    public int f1899a;

    /* renamed from: b */
    public int f1900b;

    /* renamed from: c */
    public float f1901c;

    /* renamed from: d */
    public float f1902d;

    /* renamed from: e */
    public float f1903e;

    /* renamed from: f */
    public float f1904f;

    /* renamed from: g */
    public C2658c f1905g;

    /* renamed from: h */
    public C2658c f1906h;

    /* renamed from: i */
    public C2658c f1907i;

    public C2657b(Context context, float f, float f2, float f3, float f4, int i) {
        super(context);
        this.f1905g = null;
        this.f1906h = null;
        this.f1907i = null;
        this.f1901c = f;
        this.f1902d = f2;
        this.f1903e = f3;
        this.f1904f = f4;
        this.f1899a = i;
        this.f1900b = Color.parseColor("#D0D0D0");
        m368a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C2657b(android.content.Context r8, int r9, int r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.p034ui.dialog.widget.C2657b.<init>(android.content.Context, int, int):void");
    }

    /* renamed from: a */
    public void m368a() {
        C2658c cVar = new C2658c(this.f1899a, this.f1901c, this.f1902d, this.f1903e, this.f1904f);
        this.f1905g = cVar;
        cVar.m367a(getWidth(), getHeight());
        C2658c cVar2 = new C2658c(1342177280 | (this.f1899a & 16777215), this.f1901c, this.f1902d, this.f1903e, this.f1904f);
        this.f1906h = cVar2;
        cVar2.m367a(getWidth(), getHeight());
        C2658c cVar3 = new C2658c(this.f1900b, this.f1901c, this.f1902d, this.f1903e, this.f1904f);
        this.f1907i = cVar3;
        cVar3.m367a(getWidth(), getHeight());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.f1905g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.f1906h);
        stateListDrawable.addState(new int[]{-16842910}, this.f1907i);
        setBackgroundDrawable(stateListDrawable);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C2658c cVar = this.f1905g;
        if (cVar != null) {
            cVar.m367a(i3 - i, i4 - i2);
        }
        C2658c cVar2 = this.f1906h;
        if (cVar2 != null) {
            cVar2.m367a(i3 - i, i4 - i2);
        }
        C2658c cVar3 = this.f1907i;
        if (cVar3 != null) {
            cVar3.m367a(i3 - i, i4 - i2);
        }
    }
}
