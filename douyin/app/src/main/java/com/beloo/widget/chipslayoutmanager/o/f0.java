package com.beloo.widget.chipslayoutmanager.o;

import androidx.annotation.NonNull;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.o;
import java.util.List;

/* compiled from: SkipLastRowStrategy.java */
/* loaded from: classes.dex */
public class f0 extends g0 {

    /* renamed from: b  reason: collision with root package name */
    private boolean f3272b;

    public f0(@NonNull q qVar, boolean z) {
        super(qVar);
        this.f3272b = z;
    }

    @Override // com.beloo.widget.chipslayoutmanager.o.g0, com.beloo.widget.chipslayoutmanager.o.q
    public void a(a aVar, List<o> list) {
        if (!this.f3272b || aVar.J()) {
            super.a(aVar, list);
        }
    }
}
