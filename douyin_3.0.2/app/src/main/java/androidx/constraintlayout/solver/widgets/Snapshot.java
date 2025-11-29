package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.o */
/* loaded from: classes.dex */
public class Snapshot {

    /* renamed from: a */
    private int f2290a;

    /* renamed from: b */
    private int f2291b;

    /* renamed from: c */
    private int f2292c;

    /* renamed from: d */
    private int f2293d;

    /* renamed from: e */
    private ArrayList<C0310a> f2294e = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Snapshot.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.o$a */
    /* loaded from: classes.dex */
    public static class C0310a {

        /* renamed from: a */
        private ConstraintAnchor f2295a;

        /* renamed from: b */
        private ConstraintAnchor f2296b;

        /* renamed from: c */
        private int f2297c;

        /* renamed from: d */
        private ConstraintAnchor.Strength f2298d;

        /* renamed from: e */
        private int f2299e;

        public C0310a(ConstraintAnchor constraintAnchor) {
            this.f2295a = constraintAnchor;
            this.f2296b = constraintAnchor.m37023g();
            this.f2297c = constraintAnchor.m37025e();
            this.f2298d = constraintAnchor.m37024f();
            this.f2299e = constraintAnchor.m37021i();
        }

        /* renamed from: a */
        public void m36738a(ConstraintWidget constraintWidget) {
            this.f2295a = constraintWidget.mo36797a(this.f2295a.m37026d());
            ConstraintAnchor constraintAnchor = this.f2295a;
            if (constraintAnchor != null) {
                this.f2296b = constraintAnchor.m37023g();
                this.f2297c = this.f2295a.m37025e();
                this.f2298d = this.f2295a.m37024f();
                this.f2299e = this.f2295a.m37021i();
                return;
            }
            this.f2296b = null;
            this.f2297c = 0;
            this.f2298d = ConstraintAnchor.Strength.STRONG;
            this.f2299e = 0;
        }

        /* renamed from: b */
        public void m36737b(ConstraintWidget constraintWidget) {
            constraintWidget.mo36797a(this.f2295a.m37026d()).m37036a(this.f2296b, this.f2297c, this.f2298d, this.f2299e);
        }
    }

    public Snapshot(ConstraintWidget constraintWidget) {
        this.f2290a = constraintWidget.m36999K();
        this.f2291b = constraintWidget.m36998L();
        this.f2292c = constraintWidget.m36997M();
        this.f2293d = constraintWidget.m36993Q();
        ArrayList<ConstraintAnchor> al = constraintWidget.mo36794al();
        int size = al.size();
        for (int i = 0; i < size; i++) {
            this.f2294e.add(new C0310a(al.get(i)));
        }
    }

    /* renamed from: a */
    public void m36740a(ConstraintWidget constraintWidget) {
        this.f2290a = constraintWidget.m36999K();
        this.f2291b = constraintWidget.m36998L();
        this.f2292c = constraintWidget.m36997M();
        this.f2293d = constraintWidget.m36993Q();
        int size = this.f2294e.size();
        for (int i = 0; i < size; i++) {
            this.f2294e.get(i).m36738a(constraintWidget);
        }
    }

    /* renamed from: b */
    public void m36739b(ConstraintWidget constraintWidget) {
        constraintWidget.m36909l(this.f2290a);
        constraintWidget.m36908m(this.f2291b);
        constraintWidget.m36899r(this.f2292c);
        constraintWidget.m36898s(this.f2293d);
        int size = this.f2294e.size();
        for (int i = 0; i < size; i++) {
            this.f2294e.get(i).m36737b(constraintWidget);
        }
    }
}
