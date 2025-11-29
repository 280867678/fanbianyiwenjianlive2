package b.b.a;

import b.b.a.F;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class C implements F.b<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ F f40a;

    public C(F f) {
        this.f40a = f;
    }

    public void a(byte[] bArr) {
        ArrayList arrayList;
        arrayList = this.f40a.l;
        arrayList.add(bArr);
    }
}
