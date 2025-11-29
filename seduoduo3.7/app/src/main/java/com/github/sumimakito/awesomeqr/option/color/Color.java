package com.github.sumimakito.awesomeqr.option.color;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: Color.kt */
/* loaded from: classes.dex */
public final class Color {

    /* renamed from: a */
    public boolean f13217a;

    /* renamed from: b */
    public int f13218b;

    /* renamed from: c */
    public int f13219c;

    /* renamed from: d */
    public int f13220d;

    public Color() {
        this(false, 0, 0, 0, 15, null);
    }

    public Color(boolean z, int i, int i2, int i3) {
        this.f13217a = z;
        this.f13218b = i;
        this.f13219c = i2;
        this.f13220d = i3;
    }

    /* renamed from: a */
    public final boolean m31299a() {
        return this.f13217a;
    }

    /* renamed from: b */
    public final int m31297b() {
        return this.f13218b;
    }

    /* renamed from: c */
    public final int m31295c() {
        return this.f13220d;
    }

    /* renamed from: d */
    public final int m31294d() {
        return this.f13219c;
    }

    public /* synthetic */ Color(boolean z, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? (int) 4294949802L : i, (i4 & 4) != 0 ? (int) 4294967295L : i2, (i4 & 8) != 0 ? (int) 4293227379L : i3);
    }

    /* renamed from: a */
    public final void m31298a(int i) {
        this.f13220d = i;
    }

    /* renamed from: b */
    public final void m31296b(int i) {
        this.f13219c = i;
    }
}
