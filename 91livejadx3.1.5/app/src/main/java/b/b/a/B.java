package b.b.a;

import b.b.a.F;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class B extends F.d {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ F f39b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(F f, int i) {
        super(i);
        this.f39b = f;
    }

    @Override // b.b.a.F.d
    public F.d a(p pVar, n nVar) {
        ArrayList arrayList;
        arrayList = this.f39b.l;
        arrayList.add(Long.valueOf(nVar.e()));
        return null;
    }
}
