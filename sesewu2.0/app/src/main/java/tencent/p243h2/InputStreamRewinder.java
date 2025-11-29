package tencent.p243h2;

import java.io.InputStream;
import tencent.p243h2.DataRewinder;
import tencent.p336k2.ArrayPool;
import tencent.p522q2.RecyclableBufferedInputStream;

/* renamed from: tencent.h2.k */
/* loaded from: classes.dex */
public final class InputStreamRewinder implements DataRewinder<InputStream> {

    /* renamed from: a */
    public final RecyclableBufferedInputStream f10071a;

    /* compiled from: InputStreamRewinder.java */
    /* renamed from: tencent.h2.k$a */
    /* loaded from: classes.dex */
    public static final class C2228a implements DataRewinder.AbstractC2223a<InputStream> {

        /* renamed from: a */
        public final ArrayPool f10072a;

        public C2228a(ArrayPool bVar) {
            this.f10072a = bVar;
        }

        @Override // tencent.p243h2.DataRewinder.AbstractC2223a
        /* renamed from: a */
        public Class<InputStream> mo4442a() {
            return InputStream.class;
        }

        @Override // tencent.p243h2.DataRewinder.AbstractC2223a
        /* renamed from: b */
        public DataRewinder<InputStream> mo4441b(InputStream inputStream) {
            return new InputStreamRewinder(inputStream, this.f10072a);
        }
    }

    public InputStreamRewinder(InputStream inputStream, ArrayPool bVar) {
        RecyclableBufferedInputStream xVar = new RecyclableBufferedInputStream(inputStream, bVar);
        this.f10071a = xVar;
        xVar.mark(5242880);
    }

    @Override // tencent.p243h2.DataRewinder
    /* renamed from: b */
    public void mo4443b() {
        this.f10071a.m4738q();
    }

    /* renamed from: c */
    public InputStream mo4444a() {
        this.f10071a.reset();
        return this.f10071a;
    }
}
