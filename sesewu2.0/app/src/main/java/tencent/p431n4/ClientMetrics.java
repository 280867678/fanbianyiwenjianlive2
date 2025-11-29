package tencent.p431n4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: tencent.n4.a */
/* loaded from: classes.dex */
public final class ClientMetrics {

    /* renamed from: e */
    public static final /* synthetic */ int f14266e = 0;

    /* renamed from: a */
    public final TimeWindow f14267a;

    /* renamed from: b */
    public final List<LogSourceMetrics> f14268b;

    /* renamed from: c */
    public final GlobalMetrics f14269c;

    /* renamed from: d */
    public final String f14270d;

    /* compiled from: ClientMetrics.java */
    /* renamed from: tencent.n4.a$a */
    /* loaded from: classes.dex */
    public static final class C3386a {

        /* renamed from: a */
        public TimeWindow f14271a = null;

        /* renamed from: b */
        public List<LogSourceMetrics> f14272b = new ArrayList();

        /* renamed from: c */
        public GlobalMetrics f14273c = null;

        /* renamed from: d */
        public String f14274d = "";
    }

    static {
        Collections.unmodifiableList(new ArrayList());
    }

    public ClientMetrics(TimeWindow fVar, List<LogSourceMetrics> list, GlobalMetrics bVar, String str) {
        this.f14267a = fVar;
        this.f14268b = list;
        this.f14269c = bVar;
        this.f14270d = str;
    }
}
