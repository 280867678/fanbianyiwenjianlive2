package b.b.a;

import b.b.a.F;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class A extends F.d {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ F f50b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(F f, int i) {
        super(i);
        this.f50b = f;
    }

    @Override // b.b.a.F.d
    public F.d a(p pVar, n nVar) {
        ArrayList arrayList;
        arrayList = this.f50b.l;
        arrayList.add(Integer.valueOf(nVar.d()));
        return null;
    }
}
