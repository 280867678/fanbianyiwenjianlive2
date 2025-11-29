package tencent.p431n4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: tencent.n4.d */
/* loaded from: classes.dex */
public final class LogSourceMetrics {

    /* renamed from: c */
    public static final /* synthetic */ int f14288c = 0;

    /* renamed from: a */
    public final String f14289a;

    /* renamed from: b */
    public final List<LogEventDropped> f14290b;

    static {
        Collections.unmodifiableList(new ArrayList());
    }

    public LogSourceMetrics(String str, List<LogEventDropped> list) {
        this.f14289a = str;
        this.f14290b = list;
    }
}
