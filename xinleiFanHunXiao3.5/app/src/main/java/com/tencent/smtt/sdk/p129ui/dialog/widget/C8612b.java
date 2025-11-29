package com.tencent.smtt.sdk.p129ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.StateListDrawable;
import android.widget.Button;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.b */
/* loaded from: classes9.dex */
public class C8612b extends Button {

    /* renamed from: a */
    private int f3928a;

    /* renamed from: b */
    private int f3929b;

    /* renamed from: c */
    private float f3930c;

    /* renamed from: d */
    private float f3931d;

    /* renamed from: e */
    private float f3932e;

    /* renamed from: f */
    private float f3933f;

    /* renamed from: g */
    private C8613c f3934g;

    /* renamed from: h */
    private C8613c f3935h;

    /* renamed from: i */
    private C8613c f3936i;

    public C8612b(Context context, float f, float f2, float f3, float f4, int i) {
        super(context);
        this.f3934g = null;
        this.f3935h = null;
        this.f3936i = null;
        this.f3930c = f;
        this.f3931d = f2;
        this.f3932e = f3;
        this.f3933f = f4;
        this.f3928a = i;
        this.f3929b = Color.parseColor("#D0D0D0");
        m532a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8612b(Context context, int i, int i2) {
        this(context, r5, r5, r5, r5, i2);
        float f = i;
    }

    /* renamed from: a */
    public void m532a() {
        this.f3934g = new C8613c(this.f3928a, this.f3930c, this.f3931d, this.f3932e, this.f3933f);
        this.f3934g.m531a(getWidth(), getHeight());
        this.f3935h = new C8613c(1342177280 | (this.f3928a & 16777215), this.f3930c, this.f3931d, this.f3932e, this.f3933f);
        this.f3935h.m531a(getWidth(), getHeight());
        this.f3936i = new C8613c(this.f3929b, this.f3930c, this.f3931d, this.f3932e, this.f3933f);
        this.f3936i.m531a(getWidth(), getHeight());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.f3934g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.f3935h);
        stateListDrawable.addState(new int[]{-16842910}, this.f3936i);
        setBackgroundDrawable(stateListDrawable);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C8613c cVar = this.f3934g;
        if (cVar != null) {
            cVar.m531a(i3 - i, i4 - i2);
        }
        C8613c cVar2 = this.f3935h;
        if (cVar2 != null) {
            cVar2.m531a(i3 - i, i4 - i2);
        }
        C8613c cVar3 = this.f3936i;
        if (cVar3 != null) {
            cVar3.m531a(i3 - i, i4 - i2);
        }
    }
}
