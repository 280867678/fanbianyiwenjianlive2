package tencent.p555r4;

import com.google.auto.value.AutoValue;
import tencent.p583s1.outline;

@AutoValue
/* renamed from: tencent.r4.b0 */
/* loaded from: classes.dex */
public abstract class EventStoreConfig {

    /* renamed from: a */
    public static final EventStoreConfig f18488a;

    static {
        Long l = 10485760L;
        Integer num = 200;
        Integer num2 = 10000;
        Long l2 = 604800000L;
        Integer num3 = 81920;
        String str = l == null ? " maxStorageSizeInBytes" : "";
        if (num == null) {
            str = outline.m3662D(str, " loadBatchSize");
        }
        if (num2 == null) {
            str = outline.m3662D(str, " criticalSectionEnterTimeoutMs");
        }
        if (l2 == null) {
            str = outline.m3662D(str, " eventCleanUpAge");
        }
        if (num3 == null) {
            str = outline.m3662D(str, " maxBlobByteSizePerRow");
        }
        if (str.isEmpty()) {
            f18488a = new AutoValue_EventStoreConfig(l.longValue(), num.intValue(), num2.intValue(), l2.longValue(), num3.intValue(), null);
            return;
        }
        throw new IllegalStateException(outline.m3662D("Missing required properties:", str));
    }

    /* renamed from: a */
    public abstract int mo4420a();

    /* renamed from: b */
    public abstract long mo4419b();

    /* renamed from: c */
    public abstract int mo4418c();

    /* renamed from: d */
    public abstract int mo4417d();

    /* renamed from: e */
    public abstract long mo4416e();
}
