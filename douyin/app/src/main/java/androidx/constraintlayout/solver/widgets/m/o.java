package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.e;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.b;
import androidx.constraintlayout.solver.widgets.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: WidgetGroup.java */
/* loaded from: classes.dex */
public class o {
    private static final boolean g = false;
    static int h;

    /* renamed from: b  reason: collision with root package name */
    int f539b;

    /* renamed from: d  reason: collision with root package name */
    int f541d;

    /* renamed from: a  reason: collision with root package name */
    ArrayList<ConstraintWidget> f538a = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    boolean f540c = false;
    ArrayList<a> e = null;
    private int f = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WidgetGroup.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<ConstraintWidget> f542a;

        /* renamed from: b  reason: collision with root package name */
        int f543b;

        /* renamed from: c  reason: collision with root package name */
        int f544c;

        /* renamed from: d  reason: collision with root package name */
        int f545d;
        int e;
        int f;
        int g;

        public a(ConstraintWidget constraintWidget, e eVar, int i) {
            this.f542a = new WeakReference<>(constraintWidget);
            this.f543b = eVar.b(constraintWidget.J);
            this.f544c = eVar.b(constraintWidget.K);
            this.f545d = eVar.b(constraintWidget.L);
            this.e = eVar.b(constraintWidget.M);
            this.f = eVar.b(constraintWidget.N);
            this.g = i;
        }

        public void a() {
            ConstraintWidget constraintWidget = this.f542a.get();
            if (constraintWidget != null) {
                constraintWidget.a(this.f543b, this.f544c, this.f545d, this.e, this.f, this.g);
            }
        }
    }

    public o(int i) {
        this.f539b = -1;
        this.f541d = 0;
        int i2 = h;
        h = i2 + 1;
        this.f539b = i2;
        this.f541d = i;
    }

    private String g() {
        int i = this.f541d;
        return i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown";
    }

    public boolean a(ConstraintWidget constraintWidget) {
        if (this.f538a.contains(constraintWidget)) {
            return false;
        }
        this.f538a.add(constraintWidget);
        return true;
    }

    public void b() {
        this.f538a.clear();
    }

    public int c() {
        return this.f539b;
    }

    public int d() {
        return this.f541d;
    }

    public boolean e() {
        return this.f540c;
    }

    public int f() {
        return this.f538a.size();
    }

    public String toString() {
        Iterator<ConstraintWidget> it;
        String str = g() + " [" + this.f539b + "] <";
        while (this.f538a.iterator().hasNext()) {
            str = str + " " + it.next().k();
        }
        return str + " >";
    }

    private boolean b(ConstraintWidget constraintWidget) {
        return this.f538a.contains(constraintWidget);
    }

    public void a(boolean z) {
        this.f540c = z;
    }

    public void a(int i, o oVar) {
        Iterator<ConstraintWidget> it = this.f538a.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            oVar.a(next);
            if (i == 0) {
                next.K0 = oVar.c();
            } else {
                next.L0 = oVar.c();
            }
        }
        this.f = oVar.f539b;
    }

    private int a(int i, ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour b2 = constraintWidget.b(i);
        if (b2 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && b2 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT && b2 != ConstraintWidget.DimensionBehaviour.FIXED) {
            return -1;
        }
        if (i == 0) {
            return constraintWidget.P();
        }
        return constraintWidget.o();
    }

    public int a(e eVar, int i) {
        if (this.f538a.size() == 0) {
            return 0;
        }
        return a(eVar, this.f538a, i);
    }

    private int a(e eVar, ArrayList<ConstraintWidget> arrayList, int i) {
        int b2;
        int b3;
        d dVar = (d) arrayList.get(0).D();
        eVar.n();
        dVar.a(eVar, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).a(eVar, false);
        }
        if (i == 0 && dVar.z1 > 0) {
            b.a(dVar, eVar, arrayList, 0);
        }
        if (i == 1 && dVar.A1 > 0) {
            b.a(dVar, eVar, arrayList, 1);
        }
        try {
            eVar.m();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.e = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.e.add(new a(arrayList.get(i3), eVar, i));
        }
        if (i == 0) {
            b2 = eVar.b(dVar.J);
            b3 = eVar.b(dVar.L);
            eVar.n();
        } else {
            b2 = eVar.b(dVar.K);
            b3 = eVar.b(dVar.M);
            eVar.n();
        }
        return b3 - b2;
    }

    public void a(int i) {
        this.f541d = i;
    }

    public void a() {
        if (this.e != null && this.f540c) {
            for (int i = 0; i < this.e.size(); i++) {
                this.e.get(i).a();
            }
        }
    }

    public boolean a(o oVar) {
        for (int i = 0; i < this.f538a.size(); i++) {
            if (oVar.b(this.f538a.get(i))) {
                return true;
            }
        }
        return false;
    }

    public void a(ArrayList<o> arrayList) {
        int size = this.f538a.size();
        if (this.f != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                o oVar = arrayList.get(i);
                if (this.f == oVar.f539b) {
                    a(this.f541d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }
}
