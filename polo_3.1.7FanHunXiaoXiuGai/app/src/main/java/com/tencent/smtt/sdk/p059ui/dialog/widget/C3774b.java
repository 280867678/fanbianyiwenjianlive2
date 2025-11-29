package com.tencent.smtt.sdk.p059ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.StateListDrawable;
import android.support.p001v4.view.ViewCompat;
import android.widget.Button;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.b */
/* loaded from: classes2.dex */
public class C3774b extends Button {

    /* renamed from: a */
    public int f11333a;

    /* renamed from: b */
    public int f11334b;

    /* renamed from: c */
    public float f11335c;

    /* renamed from: d */
    public float f11336d;

    /* renamed from: e */
    public float f11337e;

    /* renamed from: f */
    public float f11338f;

    /* renamed from: g */
    public C3775c f11339g;

    /* renamed from: h */
    public C3775c f11340h;

    /* renamed from: i */
    public C3775c f11341i;

    public C3774b(Context context, float f, float f2, float f3, float f4, int i) {
        super(context);
        this.f11339g = null;
        this.f11340h = null;
        this.f11341i = null;
        this.f11335c = f;
        this.f11336d = f2;
        this.f11337e = f3;
        this.f11338f = f4;
        this.f11333a = i;
        this.f11334b = Color.parseColor("#D0D0D0");
        m11472a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3774b(android.content.Context r8, int r9, int r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.p059ui.dialog.widget.C3774b.<init>(android.content.Context, int, int):void");
    }

    /* renamed from: a */
    public void m11472a() {
        this.f11339g = new C3775c(this.f11333a, this.f11335c, this.f11336d, this.f11337e, this.f11338f);
        this.f11339g.m11471a(getWidth(), getHeight());
        this.f11340h = new C3775c(1342177280 | (this.f11333a & ViewCompat.MEASURED_SIZE_MASK), this.f11335c, this.f11336d, this.f11337e, this.f11338f);
        this.f11340h.m11471a(getWidth(), getHeight());
        this.f11341i = new C3775c(this.f11334b, this.f11335c, this.f11336d, this.f11337e, this.f11338f);
        this.f11341i.m11471a(getWidth(), getHeight());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.f11339g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.f11340h);
        stateListDrawable.addState(new int[]{-16842910}, this.f11341i);
        setBackgroundDrawable(stateListDrawable);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C3775c cVar = this.f11339g;
        if (cVar != null) {
            cVar.m11471a(i3 - i, i4 - i2);
        }
        C3775c cVar2 = this.f11340h;
        if (cVar2 != null) {
            cVar2.m11471a(i3 - i, i4 - i2);
        }
        C3775c cVar3 = this.f11341i;
        if (cVar3 != null) {
            cVar3.m11471a(i3 - i, i4 - i2);
        }
    }
}
