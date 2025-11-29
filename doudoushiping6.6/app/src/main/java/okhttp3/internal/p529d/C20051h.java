package okhttp3.internal.p529d;

import javax.annotation.Nullable;
import okhttp3.AbstractC19979ae;
import okhttp3.C20160x;
import okio.AbstractC20178e;

/* renamed from: okhttp3.internal.d.h */
/* loaded from: classes3.dex */
public final class C20051h extends AbstractC19979ae {
    @Nullable

    /* renamed from: a */
    private final String f61787a;

    /* renamed from: b */
    private final long f61788b;

    /* renamed from: c */
    private final AbstractC20178e f61789c;

    public C20051h(@Nullable String str, long j, AbstractC20178e eVar) {
        this.f61787a = str;
        this.f61788b = j;
        this.f61789c = eVar;
    }

    @Override // okhttp3.AbstractC19979ae
    /* renamed from: a */
    public C20160x mo344a() {
        String str = this.f61787a;
        if (str != null) {
            return C20160x.m7622b(str);
        }
        return null;
    }

    @Override // okhttp3.AbstractC19979ae
    /* renamed from: b */
    public long mo343b() {
        return this.f61788b;
    }

    @Override // okhttp3.AbstractC19979ae
    /* renamed from: c */
    public AbstractC20178e mo342c() {
        return this.f61789c;
    }
}
