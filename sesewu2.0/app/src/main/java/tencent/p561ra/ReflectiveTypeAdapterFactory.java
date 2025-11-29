package tencent.p561ra;

import java.lang.reflect.Field;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p561ra.C5103j;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.i */
/* loaded from: classes.dex */
public class ReflectiveTypeAdapterFactory extends C5103j.AbstractC5105b {

    /* renamed from: d */
    public final /* synthetic */ Field f19758d;

    /* renamed from: e */
    public final /* synthetic */ boolean f19759e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC4102z f19760f;

    /* renamed from: g */
    public final /* synthetic */ C4098j f19761g;

    /* renamed from: h */
    public final /* synthetic */ TypeToken f19762h;

    /* renamed from: i */
    public final /* synthetic */ boolean f19763i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectiveTypeAdapterFactory(C5103j jVar, String str, boolean z, boolean z2, Field field, boolean z3, AbstractC4102z zVar, C4098j jVar2, TypeToken aVar, boolean z4) {
        super(str, z, z2);
        this.f19758d = field;
        this.f19759e = z3;
        this.f19760f = zVar;
        this.f19761g = jVar2;
        this.f19762h = aVar;
        this.f19763i = z4;
    }

    @Override // tencent.p561ra.C5103j.AbstractC5105b
    /* renamed from: a */
    public void mo3809a(JsonReader aVar, Object obj) {
        Object a = this.f19760f.mo3803a(aVar);
        if (a != null || !this.f19763i) {
            this.f19758d.set(obj, a);
        }
    }

    @Override // tencent.p561ra.C5103j.AbstractC5105b
    /* renamed from: b */
    public void mo3808b(JsonWriter cVar, Object obj) {
        (this.f19759e ? this.f19760f : new TypeAdapterRuntimeTypeWrapper(this.f19761g, this.f19760f, this.f19762h.getType())).mo3802b(cVar, this.f19758d.get(obj));
    }

    @Override // tencent.p561ra.C5103j.AbstractC5105b
    /* renamed from: c */
    public boolean mo3807c(Object obj) {
        return this.f19772b && this.f19758d.get(obj) != obj;
    }
}
