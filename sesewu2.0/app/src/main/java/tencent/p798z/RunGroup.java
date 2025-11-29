package tencent.p798z;

import java.util.ArrayList;

/* renamed from: tencent.z.k */
/* loaded from: classes.dex */
public class RunGroup {

    /* renamed from: c */
    public static int f26812c;

    /* renamed from: a */
    public WidgetRun f26813a;

    /* renamed from: b */
    public ArrayList<WidgetRun> f26814b = new ArrayList<>();

    public RunGroup(WidgetRun mVar, int i) {
        this.f26813a = null;
        f26812c++;
        this.f26813a = mVar;
    }

    /* renamed from: a */
    public final long m456a(DependencyNode fVar, long j) {
        WidgetRun mVar = fVar.f26792d;
        if (mVar instanceof HelperReferences) {
            return j;
        }
        int size = fVar.f26799k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            AbstractC7116d dVar = fVar.f26799k.get(i);
            if (dVar instanceof DependencyNode) {
                DependencyNode fVar2 = (DependencyNode) dVar;
                if (fVar2.f26792d != mVar) {
                    j2 = Math.min(j2, m456a(fVar2, fVar2.f26794f + j));
                }
            }
        }
        if (fVar != mVar.f26825i) {
            return j2;
        }
        long j3 = j - mVar.mo444j();
        return Math.min(Math.min(j2, m456a(mVar.f26824h, j3)), j3 - mVar.f26824h.f26794f);
    }

    /* renamed from: b */
    public final long m455b(DependencyNode fVar, long j) {
        WidgetRun mVar = fVar.f26792d;
        if (mVar instanceof HelperReferences) {
            return j;
        }
        int size = fVar.f26799k.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            AbstractC7116d dVar = fVar.f26799k.get(i);
            if (dVar instanceof DependencyNode) {
                DependencyNode fVar2 = (DependencyNode) dVar;
                if (fVar2.f26792d != mVar) {
                    j2 = Math.max(j2, m455b(fVar2, fVar2.f26794f + j));
                }
            }
        }
        if (fVar != mVar.f26824h) {
            return j2;
        }
        long j3 = j + mVar.mo444j();
        return Math.max(Math.max(j2, m455b(mVar.f26825i, j3)), j3 - mVar.f26825i.f26794f);
    }
}
