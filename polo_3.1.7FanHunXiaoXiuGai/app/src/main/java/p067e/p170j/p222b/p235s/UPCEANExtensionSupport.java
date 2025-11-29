package p067e.p170j.p222b.p235s;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.w */
/* loaded from: classes.dex */
public final class UPCEANExtensionSupport {

    /* renamed from: c */
    public static final int[] f16887c = {1, 1, 2};

    /* renamed from: a */
    public final UPCEANExtension2Support f16888a = new UPCEANExtension2Support();

    /* renamed from: b */
    public final UPCEANExtension5Support f16889b = new UPCEANExtension5Support();

    /* renamed from: a */
    public Result m5468a(int i, BitArray aVar, int i2) throws NotFoundException {
        int[] a = UPCEANReader.m5464a(aVar, i2, false, f16887c);
        try {
            return this.f16889b.m5473a(i, aVar, a);
        } catch (ReaderException unused) {
            return this.f16888a.m5477a(i, aVar, a);
        }
    }
}
