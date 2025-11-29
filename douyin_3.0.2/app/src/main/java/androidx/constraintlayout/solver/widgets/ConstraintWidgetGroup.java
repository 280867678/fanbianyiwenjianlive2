package androidx.constraintlayout.solver.widgets;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: androidx.constraintlayout.solver.widgets.g */
/* loaded from: classes.dex */
public class ConstraintWidgetGroup {

    /* renamed from: a */
    public List<ConstraintWidget> f2220a;

    /* renamed from: b */
    int f2221b;

    /* renamed from: c */
    int f2222c;

    /* renamed from: d */
    public boolean f2223d;

    /* renamed from: e */
    public final int[] f2224e;

    /* renamed from: f */
    List<ConstraintWidget> f2225f;

    /* renamed from: g */
    List<ConstraintWidget> f2226g;

    /* renamed from: h */
    HashSet<ConstraintWidget> f2227h;

    /* renamed from: i */
    HashSet<ConstraintWidget> f2228i;

    /* renamed from: j */
    List<ConstraintWidget> f2229j;

    /* renamed from: k */
    List<ConstraintWidget> f2230k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintWidgetGroup(List<ConstraintWidget> list) {
        this.f2221b = -1;
        this.f2222c = -1;
        this.f2223d = false;
        this.f2224e = new int[]{this.f2221b, this.f2222c};
        this.f2225f = new ArrayList();
        this.f2226g = new ArrayList();
        this.f2227h = new HashSet<>();
        this.f2228i = new HashSet<>();
        this.f2229j = new ArrayList();
        this.f2230k = new ArrayList();
        this.f2220a = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintWidgetGroup(List<ConstraintWidget> list, boolean z) {
        this.f2221b = -1;
        this.f2222c = -1;
        this.f2223d = false;
        this.f2224e = new int[]{this.f2221b, this.f2222c};
        this.f2225f = new ArrayList();
        this.f2226g = new ArrayList();
        this.f2227h = new HashSet<>();
        this.f2228i = new HashSet<>();
        this.f2229j = new ArrayList();
        this.f2230k = new ArrayList();
        this.f2220a = list;
        this.f2223d = z;
    }

    /* renamed from: a */
    public List<ConstraintWidget> m36806a(int i) {
        if (i == 0) {
            return this.f2225f;
        }
        if (i == 1) {
            return this.f2226g;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Set<ConstraintWidget> m36801b(int i) {
        if (i == 0) {
            return this.f2227h;
        }
        if (i == 1) {
            return this.f2228i;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m36804a(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            this.f2227h.add(constraintWidget);
        } else if (i == 1) {
            this.f2228i.add(constraintWidget);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<ConstraintWidget> m36807a() {
        if (!this.f2229j.isEmpty()) {
            return this.f2229j;
        }
        int size = this.f2220a.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f2220a.get(i);
            if (!constraintWidget.f2088aF) {
                m36803a((ArrayList) this.f2229j, constraintWidget);
            }
        }
        this.f2230k.clear();
        this.f2230k.addAll(this.f2220a);
        this.f2230k.removeAll(this.f2229j);
        return this.f2229j;
    }

    /* renamed from: a */
    private void m36803a(ArrayList<ConstraintWidget> arrayList, ConstraintWidget constraintWidget) {
        if (!constraintWidget.f2090aH) {
            arrayList.add(constraintWidget);
            constraintWidget.f2090aH = true;
            if (!constraintWidget.m36895u()) {
                if (constraintWidget instanceof Helper) {
                    Helper iVar = (Helper) constraintWidget;
                    int i = iVar.f2248aS;
                    for (int i2 = 0; i2 < i; i2++) {
                        m36803a(arrayList, iVar.f2247aR[i2]);
                    }
                }
                int length = constraintWidget.f2082Z.length;
                for (int i3 = 0; i3 < length; i3++) {
                    ConstraintAnchor constraintAnchor = constraintWidget.f2082Z[i3].f2022f;
                    if (constraintAnchor != null) {
                        ConstraintWidget constraintWidget2 = constraintAnchor.f2020d;
                        if (!(constraintAnchor == null || constraintWidget2 == constraintWidget.m37011B())) {
                            m36803a(arrayList, constraintWidget2);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m36802b() {
        int size = this.f2230k.size();
        for (int i = 0; i < size; i++) {
            m36805a(this.f2230k.get(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m36805a(androidx.constraintlayout.solver.widgets.ConstraintWidget r7) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidgetGroup.m36805a(androidx.constraintlayout.solver.widgets.ConstraintWidget):void");
    }
}
