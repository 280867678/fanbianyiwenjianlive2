package tencent.p740x3;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: tencent.x3.c7 */
/* loaded from: classes.dex */
public final class C6371c7 extends AbstractRunnableC6484l2 {

    /* renamed from: a */
    public final /* synthetic */ List f24159a;

    /* renamed from: b */
    public final /* synthetic */ C6355b7 f24160b;

    public C6371c7(C6355b7 b7Var, List list) {
        this.f24160b = b7Var;
        this.f24159a = list;
    }

    @Override // tencent.p740x3.AbstractRunnableC6484l2
    /* renamed from: a */
    public final void mo1479a() {
        this.f24159a.size();
        ArrayList arrayList = new ArrayList();
        for (File file : this.f24159a) {
            if (file.exists()) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        AbstractC6652x6 x6Var = this.f24160b.f24143j;
        if (x6Var != null) {
            x6Var.mo1482b(arrayList);
        }
    }
}
