package tencent.p468oa;

import java.util.concurrent.atomic.AtomicLong;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonWriter;

/* compiled from: Gson.java */
/* renamed from: tencent.oa.h */
/* loaded from: classes.dex */
public class C4096h extends AbstractC4102z<AtomicLong> {

    /* renamed from: a */
    public final /* synthetic */ AbstractC4102z f16344a;

    public C4096h(AbstractC4102z zVar) {
        this.f16344a = zVar;
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public AtomicLong mo3803a(JsonReader aVar) {
        return new AtomicLong(((Number) this.f16344a.mo3803a(aVar)).longValue());
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, AtomicLong atomicLong) {
        this.f16344a.mo3802b(cVar, Long.valueOf(atomicLong.get()));
    }
}
