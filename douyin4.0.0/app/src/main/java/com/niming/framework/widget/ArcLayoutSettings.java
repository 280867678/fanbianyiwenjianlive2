package com.niming.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.niming.framework.C5124R;

/* renamed from: com.niming.framework.widget.a */
/* loaded from: classes2.dex */
public class ArcLayoutSettings {

    /* renamed from: a */
    public static final int f28867a = 0;

    /* renamed from: b */
    public static final int f28868b = 1;

    /* renamed from: c */
    public static final int f28869c = 0;

    /* renamed from: d */
    public static final int f28870d = 1;

    /* renamed from: e */
    public static final int f28871e = 2;

    /* renamed from: f */
    public static final int f28872f = 3;

    /* renamed from: g */
    private boolean f28873g;

    /* renamed from: h */
    private float f28874h;

    /* renamed from: i */
    private float f28875i;

    /* renamed from: j */
    private int f28876j;

    /* renamed from: a */
    private static float m11722a(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArcLayoutSettings(Context context, AttributeSet attributeSet) {
        boolean z = true;
        this.f28873g = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5124R.styleable.ArcLayout, 0, 0);
        this.f28874h = obtainStyledAttributes.getDimension(C5124R.styleable.ArcLayout_arc_height, m11722a(context, 10));
        this.f28873g = obtainStyledAttributes.getInt(C5124R.styleable.ArcLayout_arc_cropDirection, 0) != 0 ? false : z;
        this.f28876j = obtainStyledAttributes.getInt(C5124R.styleable.ArcLayout_arc_position, 0);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public float m11724a() {
        return this.f28875i;
    }

    /* renamed from: a */
    public void m11723a(float f) {
        this.f28875i = f;
    }

    /* renamed from: b */
    public boolean m11721b() {
        return this.f28873g;
    }

    /* renamed from: c */
    public float m11720c() {
        return this.f28874h;
    }

    /* renamed from: d */
    public int m11719d() {
        return this.f28876j;
    }
}
