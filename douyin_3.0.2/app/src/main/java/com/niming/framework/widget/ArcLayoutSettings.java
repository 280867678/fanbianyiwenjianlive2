package com.niming.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.niming.framework.C4728R;

/* renamed from: com.niming.framework.widget.a */
/* loaded from: classes2.dex */
public class ArcLayoutSettings {

    /* renamed from: a */
    public static final int f26657a = 0;

    /* renamed from: b */
    public static final int f26658b = 1;

    /* renamed from: c */
    public static final int f26659c = 0;

    /* renamed from: d */
    public static final int f26660d = 1;

    /* renamed from: e */
    public static final int f26661e = 2;

    /* renamed from: f */
    public static final int f26662f = 3;

    /* renamed from: g */
    private boolean f26663g;

    /* renamed from: h */
    private float f26664h;

    /* renamed from: i */
    private float f26665i;

    /* renamed from: j */
    private int f26666j;

    /* renamed from: a */
    private static float m9342a(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArcLayoutSettings(Context context, AttributeSet attributeSet) {
        boolean z = true;
        this.f26663g = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4728R.styleable.ArcLayout, 0, 0);
        this.f26664h = obtainStyledAttributes.getDimension(C4728R.styleable.ArcLayout_arc_height, m9342a(context, 10));
        this.f26663g = obtainStyledAttributes.getInt(C4728R.styleable.ArcLayout_arc_cropDirection, 0) != 0 ? false : z;
        this.f26666j = obtainStyledAttributes.getInt(C4728R.styleable.ArcLayout_arc_position, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public float m9344a() {
        return this.f26665i;
    }

    /* renamed from: a */
    public void m9343a(float f) {
        this.f26665i = f;
    }

    /* renamed from: b */
    public boolean m9341b() {
        return this.f26663g;
    }

    /* renamed from: c */
    public float m9340c() {
        return this.f26664h;
    }

    /* renamed from: d */
    public int m9339d() {
        return this.f26666j;
    }
}
