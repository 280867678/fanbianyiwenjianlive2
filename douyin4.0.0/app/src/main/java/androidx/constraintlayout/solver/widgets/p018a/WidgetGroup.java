package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.Chain;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.a.o */
/* loaded from: classes.dex */
public class WidgetGroup {

    /* renamed from: b */
    static int f3188b;

    /* renamed from: g */
    private static final boolean f3189g = false;

    /* renamed from: c */
    int f3191c;

    /* renamed from: e */
    int f3193e;

    /* renamed from: a */
    ArrayList<ConstraintWidget> f3190a = new ArrayList<>();

    /* renamed from: d */
    boolean f3192d = false;

    /* renamed from: f */
    ArrayList<C0402a> f3194f = null;

    /* renamed from: h */
    private int f3195h = -1;

    public WidgetGroup(int i) {
        this.f3191c = -1;
        this.f3193e = 0;
        int i2 = f3188b;
        f3188b = i2 + 1;
        this.f3191c = i2;
        this.f3193e = i;
    }

    /* renamed from: a */
    public int m40955a() {
        return this.f3193e;
    }

    /* renamed from: b */
    public int m40945b() {
        return this.f3191c;
    }

    /* renamed from: a */
    public boolean m40949a(ConstraintWidget constraintWidget) {
        if (this.f3190a.contains(constraintWidget)) {
            return false;
        }
        this.f3190a.add(constraintWidget);
        return true;
    }

    /* renamed from: a */
    public void m40946a(boolean z) {
        this.f3192d = z;
    }

    /* renamed from: c */
    public boolean m40943c() {
        return this.f3192d;
    }

    /* renamed from: g */
    private String m40939g() {
        int i = this.f3193e;
        return i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown";
    }

    public String toString() {
        Iterator<ConstraintWidget> it;
        String str = m40939g() + " [" + this.f3191c + "] <";
        while (this.f3190a.iterator().hasNext()) {
            str = str + " " + it.next().m41145F();
        }
        return str + " >";
    }

    /* renamed from: a */
    public void m40952a(int i, WidgetGroup oVar) {
        Iterator<ConstraintWidget> it = this.f3190a.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            oVar.m40949a(next);
            if (i == 0) {
                next.f3050aW = oVar.m40945b();
            } else {
                next.f3051aX = oVar.m40945b();
            }
        }
        this.f3195h = oVar.f3191c;
    }

    /* renamed from: d */
    public void m40942d() {
        this.f3190a.clear();
    }

    /* renamed from: a */
    private int m40953a(int i, ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour y = constraintWidget.m41024y(i);
        if (y != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && y != ConstraintWidget.DimensionBehaviour.MATCH_PARENT && y != ConstraintWidget.DimensionBehaviour.FIXED) {
            return -1;
        }
        if (i == 0) {
            return constraintWidget.m41142I();
        }
        return constraintWidget.m41139L();
    }

    /* renamed from: a */
    public int m40951a(LinearSystem eVar, int i) {
        if (this.f3190a.size() == 0) {
            return 0;
        }
        return m40950a(eVar, this.f3190a, i);
    }

    /* renamed from: a */
    private int m40950a(LinearSystem eVar, ArrayList<ConstraintWidget> arrayList, int i) {
        ConstraintWidgetContainer dVar = (ConstraintWidgetContainer) arrayList.get(0).m41150A();
        eVar.m41392b();
        dVar.mo40805a(eVar, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).mo40805a(eVar, false);
        }
        if (i == 0 && dVar.f3257bd > 0) {
            Chain.m40916a(dVar, eVar, arrayList, 0);
        }
        if (i == 1 && dVar.f3258be > 0) {
            Chain.m40916a(dVar, eVar, arrayList, 1);
        }
        try {
            eVar.m41376g();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f3194f = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.f3194f.add(new C0402a(arrayList.get(i3), eVar, i));
        }
        if (i == 0) {
            int b = eVar.m41386b(dVar.f3021T);
            int b2 = eVar.m41386b(dVar.f3023V);
            eVar.m41392b();
            return b2 - b;
        }
        int b3 = eVar.m41386b(dVar.f3022U);
        int b4 = eVar.m41386b(dVar.f3024W);
        eVar.m41392b();
        return b4 - b3;
    }

    /* renamed from: a */
    public void m40954a(int i) {
        this.f3193e = i;
    }

    /* renamed from: e */
    public void m40941e() {
        if (this.f3194f != null && this.f3192d) {
            for (int i = 0; i < this.f3194f.size(); i++) {
                this.f3194f.get(i).m40938a();
            }
        }
    }

    /* renamed from: a */
    public boolean m40948a(WidgetGroup oVar) {
        for (int i = 0; i < this.f3190a.size(); i++) {
            if (oVar.m40944b(this.f3190a.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private boolean m40944b(ConstraintWidget constraintWidget) {
        return this.f3190a.contains(constraintWidget);
    }

    /* renamed from: f */
    public int m40940f() {
        return this.f3190a.size();
    }

    /* renamed from: a */
    public void m40947a(ArrayList<WidgetGroup> arrayList) {
        int size = this.f3190a.size();
        if (this.f3195h != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                WidgetGroup oVar = arrayList.get(i);
                if (this.f3195h == oVar.f3191c) {
                    m40952a(this.f3193e, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WidgetGroup.java */
    /* renamed from: androidx.constraintlayout.solver.widgets.a.o$a */
    /* loaded from: classes.dex */
    public class C0402a {

        /* renamed from: a */
        WeakReference<ConstraintWidget> f3196a;

        /* renamed from: b */
        int f3197b;

        /* renamed from: c */
        int f3198c;

        /* renamed from: d */
        int f3199d;

        /* renamed from: e */
        int f3200e;

        /* renamed from: f */
        int f3201f;

        /* renamed from: g */
        int f3202g;

        public C0402a(ConstraintWidget constraintWidget, LinearSystem eVar, int i) {
            this.f3196a = new WeakReference<>(constraintWidget);
            this.f3197b = eVar.m41386b(constraintWidget.f3021T);
            this.f3198c = eVar.m41386b(constraintWidget.f3022U);
            this.f3199d = eVar.m41386b(constraintWidget.f3023V);
            this.f3200e = eVar.m41386b(constraintWidget.f3024W);
            this.f3201f = eVar.m41386b(constraintWidget.f3025X);
            this.f3202g = i;
        }

        /* renamed from: a */
        public void m40938a() {
            ConstraintWidget constraintWidget = this.f3196a.get();
            if (constraintWidget != null) {
                constraintWidget.m41117a(this.f3197b, this.f3198c, this.f3199d, this.f3200e, this.f3201f, this.f3202g);
            }
        }
    }
}
