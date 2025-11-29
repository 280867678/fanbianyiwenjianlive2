package com.tencent.smtt.sdk.p378ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.StateListDrawable;
import android.widget.Button;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.b */
/* loaded from: classes2.dex */
public class C4863b extends Button {

    /* renamed from: a */
    public int f33701a;

    /* renamed from: b */
    public int f33702b;

    /* renamed from: c */
    public float f33703c;

    /* renamed from: d */
    public float f33704d;

    /* renamed from: e */
    public float f33705e;

    /* renamed from: f */
    public float f33706f;

    /* renamed from: g */
    public C4864c f33707g;

    /* renamed from: h */
    public C4864c f33708h;

    /* renamed from: i */
    public C4864c f33709i;

    public C4863b(Context context, float f, float f2, float f3, float f4, int i) {
        super(context);
        this.f33707g = null;
        this.f33708h = null;
        this.f33709i = null;
        this.f33703c = f;
        this.f33704d = f2;
        this.f33705e = f3;
        this.f33706f = f4;
        this.f33701a = i;
        this.f33702b = Color.parseColor("#D0D0D0");
        m7739a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C4863b(android.content.Context r8, int r9, int r10) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.p378ui.dialog.widget.C4863b.<init>(android.content.Context, int, int):void");
    }

    /* renamed from: a */
    public void m7739a() {
        this.f33707g = new C4864c(this.f33701a, this.f33703c, this.f33704d, this.f33705e, this.f33706f);
        this.f33707g.m7738a(getWidth(), getHeight());
        this.f33708h = new C4864c(1342177280 | (this.f33701a & 16777215), this.f33703c, this.f33704d, this.f33705e, this.f33706f);
        this.f33708h.m7738a(getWidth(), getHeight());
        this.f33709i = new C4864c(this.f33702b, this.f33703c, this.f33704d, this.f33705e, this.f33706f);
        this.f33709i.m7738a(getWidth(), getHeight());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.f33707g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.f33708h);
        stateListDrawable.addState(new int[]{-16842910}, this.f33709i);
        setBackgroundDrawable(stateListDrawable);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C4864c cVar = this.f33707g;
        if (cVar != null) {
            cVar.m7738a(i3 - i, i4 - i2);
        }
        C4864c cVar2 = this.f33708h;
        if (cVar2 != null) {
            cVar2.m7738a(i3 - i, i4 - i2);
        }
        C4864c cVar3 = this.f33709i;
        if (cVar3 != null) {
            cVar3.m7738a(i3 - i, i4 - i2);
        }
    }
}
