package cd;

import android.support.constraint.solver.widgets.ConstraintAnchor;
import android.support.constraint.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: cd.̗̖̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22691 {

    /* renamed from: ̗̗̗̖̖̖  reason: not valid java name and contains not printable characters */
    int f68674;

    /* renamed from: ̗̗̗̖̗̖  reason: not valid java name and contains not printable characters */
    List<ConstraintWidget> f68675;

    /* renamed from: ̗̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    public List<ConstraintWidget> f68676;

    /* renamed from: ̗̗̗̗̖̗  reason: not valid java name and contains not printable characters */
    List<ConstraintWidget> f68677;

    /* renamed from: ̗̗̗̗̖̙  reason: not valid java name and contains not printable characters */
    HashSet<ConstraintWidget> f68678;

    /* renamed from: ̗̗̗̗̙̙  reason: not valid java name and contains not printable characters */
    List<ConstraintWidget> f68679;

    /* renamed from: ̗̗̗̙̖̖  reason: not valid java name and contains not printable characters */
    int f68680;

    /* renamed from: ̗̗̗̙̗̖  reason: not valid java name and contains not printable characters */
    HashSet<ConstraintWidget> f68681;

    /* renamed from: ̗̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    List<ConstraintWidget> f68682;

    /* renamed from: ̗̗̗̙̗̙  reason: not valid java name and contains not printable characters */
    public final int[] f68683;

    /* renamed from: ̗̗̗̙̙̗  reason: not valid java name and contains not printable characters */
    public boolean f68684;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22691(List<ConstraintWidget> list) {
        this.f68674 = -1;
        this.f68680 = -1;
        this.f68684 = false;
        this.f68683 = new int[]{this.f68674, this.f68680};
        this.f68682 = new ArrayList();
        this.f68675 = new ArrayList();
        this.f68678 = new HashSet<>();
        this.f68681 = new HashSet<>();
        this.f68677 = new ArrayList();
        this.f68679 = new ArrayList();
        this.f68676 = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22691(List<ConstraintWidget> list, boolean z) {
        this.f68674 = -1;
        this.f68680 = -1;
        this.f68684 = false;
        this.f68683 = new int[]{this.f68674, this.f68680};
        this.f68682 = new ArrayList();
        this.f68675 = new ArrayList();
        this.f68678 = new HashSet<>();
        this.f68681 = new HashSet<>();
        this.f68677 = new ArrayList();
        this.f68679 = new ArrayList();
        this.f68676 = list;
        this.f68684 = z;
    }

    /* renamed from: ̗̖̖̙  reason: not valid java name and contains not printable characters */
    public List<ConstraintWidget> m73050(int i) {
        if (i == 0) {
            return this.f68682;
        }
        if (i == 1) {
            return this.f68675;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̙̙̙  reason: not valid java name and contains not printable characters */
    public Set<ConstraintWidget> m73053(int i) {
        if (i == 0) {
            return this.f68678;
        }
        if (i == 1) {
            return this.f68681;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̗ */
    public void m69202(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            this.f68678.add(constraintWidget);
        } else if (i == 1) {
            this.f68681.add(constraintWidget);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̗̖̖̖  reason: not valid java name and contains not printable characters */
    public List<ConstraintWidget> m73051() {
        if (!this.f68677.isEmpty()) {
            return this.f68677;
        }
        int size = this.f68676.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.f68676.get(i);
            if (!constraintWidget.̗̗̖̖̖̖) {
                m69203((ArrayList) this.f68677, constraintWidget);
            }
        }
        this.f68679.clear();
        this.f68679.addAll(this.f68676);
        this.f68679.removeAll(this.f68677);
        return this.f68677;
    }

    /* renamed from: ̗ */
    private void m69203(ArrayList<ConstraintWidget> arrayList, ConstraintWidget constraintWidget) {
        if (!constraintWidget.̗̗̙̙̗̗) {
            arrayList.add(constraintWidget);
            constraintWidget.̗̗̙̙̗̗ = true;
            if (!constraintWidget.̖̗̗̖()) {
                if (constraintWidget instanceof C22705) {
                    C22705 r0 = (C22705) constraintWidget;
                    int i = r0.f68737;
                    for (int i2 = 0; i2 < i; i2++) {
                        m69203(arrayList, r0.f68738[i2]);
                    }
                }
                int length = constraintWidget.̗̙̗̗̗̖.length;
                for (int i3 = 0; i3 < length; i3++) {
                    ConstraintAnchor constraintAnchor = constraintWidget.̗̙̗̗̗̖[i3].̗̙̖̗̖̗;
                    if (constraintAnchor != null) {
                        ConstraintWidget constraintWidget2 = constraintAnchor.̗̖̙̗̖̗;
                        if (!(constraintAnchor == null || constraintWidget2 == constraintWidget.̗̙̙̙̖())) {
                            m69203(arrayList, constraintWidget2);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̗̙̙̗  reason: not valid java name and contains not printable characters */
    public void m73052() {
        int size = this.f68679.size();
        for (int i = 0; i < size; i++) {
            m69201(this.f68679.get(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* renamed from: ̙̗ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m69201(android.support.constraint.solver.widgets.ConstraintWidget r7) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cd.C22691.m69201(android.support.constraint.solver.widgets.ConstraintWidget):void");
    }
}
