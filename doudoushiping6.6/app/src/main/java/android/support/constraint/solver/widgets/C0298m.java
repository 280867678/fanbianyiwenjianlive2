package android.support.constraint.solver.widgets;

import android.support.constraint.solver.widgets.ConstraintAnchor;
import java.util.ArrayList;

/* renamed from: android.support.constraint.solver.widgets.m */
/* loaded from: classes3.dex */
public class C0298m {

    /* renamed from: a */
    private int f951a;

    /* renamed from: b */
    private int f952b;

    /* renamed from: c */
    private int f953c;

    /* renamed from: d */
    private int f954d;

    /* renamed from: e */
    private ArrayList<C0299a> f955e = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.constraint.solver.widgets.m$a */
    /* loaded from: classes3.dex */
    public static class C0299a {

        /* renamed from: a */
        private ConstraintAnchor f956a;

        /* renamed from: b */
        private ConstraintAnchor f957b;

        /* renamed from: c */
        private int f958c;

        /* renamed from: d */
        private ConstraintAnchor.Strength f959d;

        /* renamed from: e */
        private int f960e;

        public C0299a(ConstraintAnchor constraintAnchor) {
            this.f956a = constraintAnchor;
            this.f957b = constraintAnchor.m71949g();
            this.f958c = constraintAnchor.m71951e();
            this.f959d = constraintAnchor.m71950f();
            this.f960e = constraintAnchor.m71947i();
        }

        /* renamed from: a */
        public void m71694a(ConstraintWidget constraintWidget) {
            this.f956a = constraintWidget.mo71752a(this.f956a.m71952d());
            ConstraintAnchor constraintAnchor = this.f956a;
            if (constraintAnchor != null) {
                this.f957b = constraintAnchor.m71949g();
                this.f958c = this.f956a.m71951e();
                this.f959d = this.f956a.m71950f();
                this.f960e = this.f956a.m71947i();
                return;
            }
            this.f957b = null;
            this.f958c = 0;
            this.f959d = ConstraintAnchor.Strength.STRONG;
            this.f960e = 0;
        }

        /* renamed from: b */
        public void m71693b(ConstraintWidget constraintWidget) {
            constraintWidget.mo71752a(this.f956a.m71952d()).m71962a(this.f957b, this.f958c, this.f959d, this.f960e);
        }
    }

    public C0298m(ConstraintWidget constraintWidget) {
        this.f951a = constraintWidget.m71929K();
        this.f952b = constraintWidget.m71928L();
        this.f953c = constraintWidget.m71927M();
        this.f954d = constraintWidget.m71923Q();
        ArrayList<ConstraintAnchor> al = constraintWidget.mo71749al();
        int size = al.size();
        for (int i = 0; i < size; i++) {
            this.f955e.add(new C0299a(al.get(i)));
        }
    }

    /* renamed from: a */
    public void m71696a(ConstraintWidget constraintWidget) {
        this.f951a = constraintWidget.m71929K();
        this.f952b = constraintWidget.m71928L();
        this.f953c = constraintWidget.m71927M();
        this.f954d = constraintWidget.m71923Q();
        int size = this.f955e.size();
        for (int i = 0; i < size; i++) {
            this.f955e.get(i).m71694a(constraintWidget);
        }
    }

    /* renamed from: b */
    public void m71695b(ConstraintWidget constraintWidget) {
        constraintWidget.m71845j(this.f951a);
        constraintWidget.m71844k(this.f952b);
        constraintWidget.m71837p(this.f953c);
        constraintWidget.m71835q(this.f954d);
        int size = this.f955e.size();
        for (int i = 0; i < size; i++) {
            this.f955e.get(i).m71693b(constraintWidget);
        }
    }
}
