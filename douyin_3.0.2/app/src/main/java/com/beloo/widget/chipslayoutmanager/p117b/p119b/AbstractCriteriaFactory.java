package com.beloo.widget.chipslayoutmanager.p117b.p119b;

import androidx.annotation.IntRange;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.b.a */
/* loaded from: classes.dex */
public abstract class AbstractCriteriaFactory implements ICriteriaFactory {

    /* renamed from: a */
    int f10296a;

    /* renamed from: b */
    int f10297b;

    /* renamed from: a */
    public void m28326a(@IntRange(from = 0) int i) {
        if (i >= 0) {
            this.f10296a = i;
            return;
        }
        throw new IllegalArgumentException("additional height can't be negative");
    }

    /* renamed from: b */
    public void m28325b(int i) {
        this.f10297b = i;
    }
}
