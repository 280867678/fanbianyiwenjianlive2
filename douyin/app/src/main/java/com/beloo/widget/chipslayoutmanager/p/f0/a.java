package com.beloo.widget.chipslayoutmanager.p.f0;

import androidx.annotation.IntRange;

/* compiled from: AbstractCriteriaFactory.java */
/* loaded from: classes.dex */
public abstract class a implements o {

    /* renamed from: a  reason: collision with root package name */
    int f3301a;

    /* renamed from: b  reason: collision with root package name */
    int f3302b;

    public void a(@IntRange(from = 0) int i) {
        if (i >= 0) {
            this.f3301a = i;
            return;
        }
        throw new IllegalArgumentException("additional height can't be negative");
    }

    public void b(int i) {
        this.f3302b = i;
    }
}
