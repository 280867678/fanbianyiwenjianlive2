package b.b.a;

import b.b.a.F;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class y extends F.d {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ F f135b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(F f, int i) {
        super(i);
        this.f135b = f;
    }

    @Override // b.b.a.F.d
    public F.d a(p pVar, n nVar) {
        ArrayList arrayList;
        arrayList = this.f135b.l;
        arrayList.add(Byte.valueOf(nVar.a()));
        return null;
    }
}
