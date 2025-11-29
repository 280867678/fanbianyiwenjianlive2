package kotlin.p512k;

import java.util.concurrent.TimeUnit;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u00052\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0001*\u001e\b\u0007\u0010\u0007\"\u00020\u00042\u00020\u0004B\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\nB\u0002\b\u000b¨\u0006\f"}, m10020e = {"convertDurationUnit", "", "value", "sourceUnit", "Ljava/util/concurrent/TimeUnit;", "Lkotlin/time/DurationUnit;", "targetUnit", "DurationUnit", "Lkotlin/SinceKotlin;", "version", "1.3", "Lkotlin/time/ExperimentalTime;", "kotlin-stdlib"}, m10019f = "kotlin/time/DurationUnitKt", m10017h = 1)
/* renamed from: kotlin.k.k */
/* loaded from: classes.dex */
class C19627k {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static /* synthetic */ void m10435a() {
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19629m
    /* renamed from: a */
    public static final double m10434a(double d, @AbstractC21186d TimeUnit sourceUnit, @AbstractC21186d TimeUnit targetUnit) {
        C19563ae.m10736f(sourceUnit, "sourceUnit");
        C19563ae.m10736f(targetUnit, "targetUnit");
        long convert = targetUnit.convert(1L, sourceUnit);
        if (convert > 0) {
            double d2 = convert;
            Double.isNaN(d2);
            return d * d2;
        }
        double convert2 = sourceUnit.convert(1L, targetUnit);
        Double.isNaN(convert2);
        return d / convert2;
    }
}
