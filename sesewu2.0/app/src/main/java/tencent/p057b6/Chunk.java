package tencent.p057b6;

import java.util.Objects;
import tencent.p679v4.Format;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DataSpec;
import tencent.p712w6.Loader;
import tencent.p712w6.StatsDataSource;
import tencent.p804z5.LoadEventInfo;

/* renamed from: tencent.b6.f */
/* loaded from: classes.dex */
public abstract class Chunk implements Loader.AbstractC6146e {

    /* renamed from: a */
    public final long f5884a = LoadEventInfo.m221a();

    /* renamed from: b */
    public final DataSpec f5885b;

    /* renamed from: c */
    public final int f5886c;

    /* renamed from: d */
    public final Format f5887d;

    /* renamed from: e */
    public final int f5888e;

    /* renamed from: f */
    public final Object f5889f;

    /* renamed from: g */
    public final long f5890g;

    /* renamed from: h */
    public final long f5891h;

    /* renamed from: i */
    public final StatsDataSource f5892i;

    public Chunk(AbstractC6127k kVar, DataSpec mVar, int i, Format y0Var, int i2, Object obj, long j, long j2) {
        this.f5892i = new StatsDataSource(kVar);
        Objects.requireNonNull(mVar);
        this.f5885b = mVar;
        this.f5886c = i;
        this.f5887d = y0Var;
        this.f5888e = i2;
        this.f5889f = obj;
        this.f5890g = j;
        this.f5891h = j2;
    }
}
