package e.j.b.s;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import e.j.b.j;
import e.j.b.o.a;

/* compiled from: UPCEANExtensionSupport.java */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f11245c = {1, 1, 2};

    /* renamed from: a  reason: collision with root package name */
    public final u f11246a = new u();

    /* renamed from: b  reason: collision with root package name */
    public final v f11247b = new v();

    public j a(int i2, a aVar, int i3) throws NotFoundException {
        int[] a2 = x.a(aVar, i3, false, f11245c);
        try {
            return this.f11247b.a(i2, aVar, a2);
        } catch (ReaderException unused) {
            return this.f11246a.a(i2, aVar, a2);
        }
    }
}
