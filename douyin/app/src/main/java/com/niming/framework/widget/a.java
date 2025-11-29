package com.niming.framework.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.niming.framework.R;

/* compiled from: ArcLayoutSettings.java */
/* loaded from: classes2.dex */
public class a {
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 3;

    /* renamed from: a  reason: collision with root package name */
    private boolean f8297a;

    /* renamed from: b  reason: collision with root package name */
    private float f8298b;

    /* renamed from: c  reason: collision with root package name */
    private float f8299c;

    /* renamed from: d  reason: collision with root package name */
    private int f8300d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, AttributeSet attributeSet) {
        boolean z = true;
        this.f8297a = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ArcLayout, 0, 0);
        this.f8298b = obtainStyledAttributes.getDimension(R.styleable.ArcLayout_arc_height, a(context, 10));
        this.f8297a = obtainStyledAttributes.getInt(R.styleable.ArcLayout_arc_cropDirection, 0) != 0 ? false : z;
        this.f8300d = obtainStyledAttributes.getInt(R.styleable.ArcLayout_arc_position, 0);
        obtainStyledAttributes.recycle();
    }

    private static float a(Context context, int i2) {
        return TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    public float b() {
        return this.f8299c;
    }

    public int c() {
        return this.f8300d;
    }

    public boolean d() {
        return this.f8297a;
    }

    public void a(float f2) {
        this.f8299c = f2;
    }

    public float a() {
        return this.f8298b;
    }
}
