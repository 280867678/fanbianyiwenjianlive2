package tencent.p804z5;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import tencent.p712w6.DataSpec;

/* renamed from: tencent.z5.x */
/* loaded from: classes.dex */
public final class LoadEventInfo {

    /* renamed from: b */
    public static final AtomicLong f27222b = new AtomicLong();

    /* renamed from: a */
    public final long f27223a;

    public LoadEventInfo(long j, DataSpec mVar, long j2) {
        Uri uri = mVar.f23474a;
        Collections.emptyMap();
        this.f27223a = 0L;
    }

    /* renamed from: a */
    public static long m221a() {
        return f27222b.getAndIncrement();
    }

    public LoadEventInfo(long j, DataSpec mVar, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.f27223a = j3;
    }
}
