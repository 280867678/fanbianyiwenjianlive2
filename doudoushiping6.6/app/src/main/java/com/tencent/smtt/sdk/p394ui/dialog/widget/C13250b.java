package com.tencent.smtt.sdk.p394ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.StateListDrawable;
import android.widget.Button;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.b */
/* loaded from: classes5.dex */
public class C13250b extends Button {

    /* renamed from: a */
    private int f46385a;

    /* renamed from: b */
    private int f46386b;

    /* renamed from: c */
    private float f46387c;

    /* renamed from: d */
    private float f46388d;

    /* renamed from: e */
    private float f46389e;

    /* renamed from: f */
    private float f46390f;

    /* renamed from: g */
    private C13251c f46391g;

    /* renamed from: h */
    private C13251c f46392h;

    /* renamed from: i */
    private C13251c f46393i;

    public C13250b(Context context, float f, float f2, float f3, float f4, int i) {
        super(context);
        this.f46391g = null;
        this.f46392h = null;
        this.f46393i = null;
        this.f46387c = f;
        this.f46388d = f2;
        this.f46389e = f3;
        this.f46390f = f4;
        this.f46385a = i;
        this.f46386b = Color.parseColor("#D0D0D0");
        m26733a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C13250b(android.content.Context r8, int r9, int r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.p394ui.dialog.widget.C13250b.<init>(android.content.Context, int, int):void");
    }

    /* renamed from: a */
    public void m26733a() {
        this.f46391g = new C13251c(this.f46385a, this.f46387c, this.f46388d, this.f46389e, this.f46390f);
        this.f46391g.m26732a(getWidth(), getHeight());
        this.f46392h = new C13251c(1342177280 | (this.f46385a & 16777215), this.f46387c, this.f46388d, this.f46389e, this.f46390f);
        this.f46392h.m26732a(getWidth(), getHeight());
        this.f46393i = new C13251c(this.f46386b, this.f46387c, this.f46388d, this.f46389e, this.f46390f);
        this.f46393i.m26732a(getWidth(), getHeight());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.f46391g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.f46392h);
        stateListDrawable.addState(new int[]{-16842910}, this.f46393i);
        setBackgroundDrawable(stateListDrawable);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C13251c cVar = this.f46391g;
        if (cVar != null) {
            cVar.m26732a(i3 - i, i4 - i2);
        }
        C13251c cVar2 = this.f46392h;
        if (cVar2 != null) {
            cVar2.m26732a(i3 - i, i4 - i2);
        }
        C13251c cVar3 = this.f46393i;
        if (cVar3 != null) {
            cVar3.m26732a(i3 - i, i4 - i2);
        }
    }
}
