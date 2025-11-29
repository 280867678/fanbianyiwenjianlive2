package com.beloo.widget.chipslayoutmanager.p124b.p126b;

import androidx.annotation.IntRange;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.a */
/* loaded from: classes.dex */
public abstract class AbstractCriteriaFactory implements ICriteriaFactory {

    /* renamed from: a */
    int f11826a;

    /* renamed from: b */
    int f11827b;

    /* renamed from: a */
    public void m32174a(@IntRange(from = 0) int i) {
        if (i >= 0) {
            this.f11826a = i;
            return;
        }
        throw new IllegalArgumentException("additional height can't be negative");
    }

    /* renamed from: b */
    public void m32173b(int i) {
        this.f11827b = i;
    }
}
