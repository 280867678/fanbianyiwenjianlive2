package com.tencent.smtt.sdk.p107ui.dialog.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.StateListDrawable;
import android.support.p002v4.view.ViewCompat;
import android.widget.Button;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.b */
public class C4711b extends Button {

    /* renamed from: a */
    private int f2678a;

    /* renamed from: b */
    private int f2679b;

    /* renamed from: c */
    private float f2680c;

    /* renamed from: d */
    private float f2681d;

    /* renamed from: e */
    private float f2682e;

    /* renamed from: f */
    private float f2683f;

    /* renamed from: g */
    private C4712c f2684g;

    /* renamed from: h */
    private C4712c f2685h;

    /* renamed from: i */
    private C4712c f2686i;

    public C4711b(Context context, float f, float f2, float f3, float f4, int i) {
        super(context);
        this.f2684g = null;
        this.f2685h = null;
        this.f2686i = null;
        this.f2680c = f;
        this.f2681d = f2;
        this.f2682e = f3;
        this.f2683f = f4;
        this.f2678a = i;
        this.f2679b = Color.parseColor("#D0D0D0");
        mo52486a();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    public C4711b(Context context, int i, int i2) {
        this(context, r5, r5, r5, r5, i2);
        float f = (float) i;
    }

    /* renamed from: a */
    public void mo52486a() {
        this.f2684g = new C4712c(this.f2678a, this.f2680c, this.f2681d, this.f2682e, this.f2683f);
        this.f2684g.mo52488a(getWidth(), getHeight());
        this.f2685h = new C4712c(1342177280 | (this.f2678a & ViewCompat.MEASURED_SIZE_MASK), this.f2680c, this.f2681d, this.f2682e, this.f2683f);
        this.f2685h.mo52488a(getWidth(), getHeight());
        this.f2686i = new C4712c(this.f2679b, this.f2680c, this.f2681d, this.f2682e, this.f2683f);
        this.f2686i.mo52488a(getWidth(), getHeight());
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, -16842919}, this.f2684g);
        stateListDrawable.addState(new int[]{16842910, 16842919}, this.f2685h);
        stateListDrawable.addState(new int[]{-16842910}, this.f2686i);
        setBackgroundDrawable(stateListDrawable);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C4712c cVar = this.f2684g;
        if (cVar != null) {
            cVar.mo52488a(i3 - i, i4 - i2);
        }
        C4712c cVar2 = this.f2685h;
        if (cVar2 != null) {
            cVar2.mo52488a(i3 - i, i4 - i2);
        }
        C4712c cVar3 = this.f2686i;
        if (cVar3 != null) {
            cVar3.mo52488a(i3 - i, i4 - i2);
        }
    }
}
