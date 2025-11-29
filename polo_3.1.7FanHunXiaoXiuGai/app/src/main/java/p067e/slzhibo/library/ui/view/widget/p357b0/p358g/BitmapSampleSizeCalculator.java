package p067e.slzhibo.library.ui.view.widget.p357b0.p358g;

import android.graphics.BitmapFactory;
import kotlin.Pair;
import p509g.Tuples;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.g.a */
/* loaded from: classes2.dex */
public final class BitmapSampleSizeCalculator {

    /* renamed from: a */
    public static final BitmapSampleSizeCalculator f19089a = new BitmapSampleSizeCalculator();

    /* renamed from: a */
    public final int m2805a(BitmapFactory.Options options, int i, int i2) {
        Intrinsics.m373b(options, "options");
        Pair a = Tuples.m438a(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int intValue = ((Number) a.component1()).intValue();
        int intValue2 = ((Number) a.component2()).intValue();
        int i3 = 1;
        if (i2 > 0 && i > 0 && (intValue > i2 || intValue2 > i)) {
            int i4 = intValue / 2;
            int i5 = intValue2 / 2;
            while (i4 / i3 >= i2 && i5 / i3 >= i) {
                i3 *= 2;
            }
        }
        return i3;
    }
}
