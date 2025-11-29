package b.b.a;

import b.b.a.F;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class E implements F.b<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ F f42a;

    public E(F f) {
        this.f42a = f;
    }

    public void a(byte[] bArr) {
        ArrayList arrayList;
        arrayList = this.f42a.l;
        arrayList.add(new String(bArr));
    }
}
