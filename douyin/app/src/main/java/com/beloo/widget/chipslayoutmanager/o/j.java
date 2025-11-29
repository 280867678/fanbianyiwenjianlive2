package com.beloo.widget.chipslayoutmanager.o;

/* compiled from: ColumnStrategyFactory.java */
/* loaded from: classes.dex */
public class j implements r {
    @Override // com.beloo.widget.chipslayoutmanager.o.r
    public q a(int i) {
        if (i == 2) {
            return new h();
        }
        if (i == 4) {
            return new g();
        }
        if (i == 5) {
            return new f();
        }
        if (i != 6) {
            return new l();
        }
        return new e();
    }
}
