package tencent.p465o7;

import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.s6 */
/* loaded from: classes.dex */
public abstract class AbstractC3943s6 implements Iterator {
    /* renamed from: a */
    public abstract byte mo5727a();

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return Byte.valueOf(mo5727a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
