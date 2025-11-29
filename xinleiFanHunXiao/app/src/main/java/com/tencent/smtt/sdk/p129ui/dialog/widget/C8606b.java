package com.tencent.smtt.sdk.p129ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.StateListDrawable;
import android.widget.Button;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.b */
/* loaded from: classes12.dex */
public class C8606b extends Button {

    /* renamed from: a */
    private int f3930a;

    /* renamed from: b */
    private int f3931b;

    /* renamed from: c */
    private float f3932c;

    /* renamed from: d */
    private float f3933d;

    /* renamed from: e */
    private float f3934e;

    /* renamed from: f */
    private float f3935f;

    /* renamed from: g */
    private C8607c f3936g;

    /* renamed from: h */
    private C8607c f3937h;

    /* renamed from: i */
    private C8607c f3938i;

    public C8606b(Context context, float f, float f2, float f3, float f4, int i) {
        super(context);
        this.f3936g = null;
        this.f3937h = null;
        this.f3938i = null;
        this.f3932c = f;
        this.f3933d = f2;
        this.f3934e = f3;
        this.f3935f = f4;
        this.f3930a = i;
        this.f3931b = Color.parseColor("#D0D0D0");
        m659a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C8606b(android.content.Context r8, int r9, int r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.p129ui.dialog.widget.C8606b.<init>(android.content.Context, int, int):void");
    }

    /* renamed from: a */
    public void m659a() {
        this.f3936g = new C8607c(this.f3930a, this.f3932c, this.f3933d, this.f3934e, this.f3935f);
        this.f3936g.m658a(getWidth(), getHeight());
        this.f3937h = new C8607c(1342177280 | (this.f3930a & 16777215), this.f3932c, this.f3933d, this.f3934e, this.f3935f);
        this.f3937h.m658a(getWidth(), getHeight());
        this.f3938i = new C8607c(this.f3931b, this.f3932c, this.f3933d, this.f3934e, this.f3935f);
        this.f3938i.m658a(getWidth(), getHeight());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.f3936g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.f3937h);
        stateListDrawable.addState(new int[]{-16842910}, this.f3938i);
        setBackgroundDrawable(stateListDrawable);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C8607c cVar = this.f3936g;
        if (cVar != null) {
            cVar.m658a(i3 - i, i4 - i2);
        }
        C8607c cVar2 = this.f3937h;
        if (cVar2 != null) {
            cVar2.m658a(i3 - i, i4 - i2);
        }
        C8607c cVar3 = this.f3938i;
        if (cVar3 != null) {
            cVar3.m658a(i3 - i, i4 - i2);
        }
    }
}
