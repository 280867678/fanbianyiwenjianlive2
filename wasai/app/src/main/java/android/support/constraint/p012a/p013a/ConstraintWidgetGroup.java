package android.support.constraint.p012a.p013a;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: android.support.constraint.a.a.h */
/* loaded from: classes.dex */
public class ConstraintWidgetGroup {

    /* renamed from: a */
    public List<ConstraintWidget> f409a;

    /* renamed from: b */
    int f410b;

    /* renamed from: c */
    int f411c;

    /* renamed from: d */
    public boolean f412d;

    /* renamed from: e */
    public final int[] f413e;

    /* renamed from: f */
    List<ConstraintWidget> f414f;

    /* renamed from: g */
    List<ConstraintWidget> f415g;

    /* renamed from: h */
    HashSet<ConstraintWidget> f416h;

    /* renamed from: i */
    HashSet<ConstraintWidget> f417i;

    /* renamed from: j */
    List<ConstraintWidget> f418j;

    /* renamed from: k */
    List<ConstraintWidget> f419k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintWidgetGroup(List<ConstraintWidget> list) {
        this.f410b = -1;
        this.f411c = -1;
        this.f412d = false;
        this.f413e = new int[]{this.f410b, this.f411c};
        this.f414f = new ArrayList();
        this.f415g = new ArrayList();
        this.f416h = new HashSet<>();
        this.f417i = new HashSet<>();
        this.f418j = new ArrayList();
        this.f419k = new ArrayList();
        this.f409a = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintWidgetGroup(List<ConstraintWidget> list, boolean z) {
        this.f410b = -1;
        this.f411c = -1;
        this.f412d = false;
        this.f413e = new int[]{this.f410b, this.f411c};
        this.f414f = new ArrayList();
        this.f415g = new ArrayList();
        this.f416h = new HashSet<>();
        this.f417i = new HashSet<>();
        this.f418j = new ArrayList();
        this.f419k = new ArrayList();
        this.f409a = list;
        this.f412d = z;
    }

    /* renamed from: a */
    public List<ConstraintWidget> m25968a(int i) {
        if (i == 0) {
            return this.f414f;
        }
        if (i == 1) {
            return this.f415g;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Set<ConstraintWidget> m25963b(int i) {
        if (i == 0) {
            return this.f416h;
        }
        if (i == 1) {
            return this.f417i;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25966a(ConstraintWidget fVar, int i) {
        if (i == 0) {
            this.f416h.add(fVar);
        } else if (i == 1) {
            this.f417i.add(fVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<ConstraintWidget> m25969a() {
        if (!this.f418j.isEmpty()) {
            return this.f418j;
        }
        int size = this.f409a.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget fVar = this.f409a.get(i);
            if (!fVar.f329W) {
                m25965a((ArrayList) this.f418j, fVar);
            }
        }
        this.f419k.clear();
        this.f419k.addAll(this.f409a);
        this.f419k.removeAll(this.f418j);
        return this.f418j;
    }

    /* renamed from: a */
    private void m25965a(ArrayList<ConstraintWidget> arrayList, ConstraintWidget fVar) {
        if (!fVar.f331Y) {
            arrayList.add(fVar);
            fVar.f331Y = true;
            if (!fVar.m26021h()) {
                if (fVar instanceof Helper) {
                    Helper jVar = (Helper) fVar;
                    int i = jVar.f431aj;
                    for (int i2 = 0; i2 < i; i2++) {
                        m25965a(arrayList, jVar.f430ai[i2]);
                    }
                }
                int length = fVar.f308A.length;
                for (int i3 = 0; i3 < length; i3++) {
                    ConstraintAnchor eVar = fVar.f308A[i3].f281c;
                    if (eVar != null) {
                        ConstraintWidget fVar2 = eVar.f279a;
                        if (!(eVar == null || fVar2 == fVar.m26015k())) {
                            m25965a(arrayList, fVar2);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25964b() {
        int size = this.f419k.size();
        for (int i = 0; i < size; i++) {
            m25967a(this.f419k.get(i));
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
    private void m25967a(android.support.constraint.p012a.p013a.ConstraintWidget r7) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.p012a.p013a.ConstraintWidgetGroup.m25967a(android.support.constraint.a.a.f):void");
    }
}
