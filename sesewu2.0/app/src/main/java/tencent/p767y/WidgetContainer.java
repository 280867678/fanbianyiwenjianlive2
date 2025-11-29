package tencent.p767y;

import java.util.ArrayList;
import tencent.p736x.C6317c;

/* renamed from: tencent.y.l */
/* loaded from: classes.dex */
public class WidgetContainer extends ConstraintWidget {

    /* renamed from: C0 */
    public ArrayList<ConstraintWidget> f25809C0 = new ArrayList<>();

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: B */
    public void mo1119B(C6317c cVar) {
        super.mo1119B(cVar);
        int size = this.f25809C0.size();
        for (int i = 0; i < size; i++) {
            this.f25809C0.get(i).mo1119B(cVar);
        }
    }

    /* renamed from: L */
    public void mo1118L() {
        ArrayList<ConstraintWidget> arrayList = this.f25809C0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget dVar = this.f25809C0.get(i);
                if (dVar instanceof WidgetContainer) {
                    ((WidgetContainer) dVar).mo1118L();
                }
            }
        }
    }

    /* renamed from: a */
    public void m1117a(ConstraintWidget dVar) {
        this.f25809C0.add(dVar);
        ConstraintWidget dVar2 = dVar.f25663M;
        if (dVar2 != null) {
            ((WidgetContainer) dVar2).f25809C0.remove(dVar);
            dVar.f25663M = null;
        }
        dVar.f25663M = this;
    }

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: z */
    public void mo1116z() {
        this.f25809C0.clear();
        super.mo1116z();
    }
}
