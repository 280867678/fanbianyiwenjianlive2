package tencent.p561ra;

import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonDeserializationContext;
import tencent.p468oa.JsonDeserializer;
import tencent.p468oa.JsonSerializationContext;
import tencent.p468oa.JsonSerializer;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.m */
/* loaded from: classes.dex */
public final class TreeTypeAdapter<T> extends AbstractC4102z<T> {

    /* renamed from: a */
    public final JsonSerializer<T> f19778a;

    /* renamed from: b */
    public final JsonDeserializer<T> f19779b;

    /* renamed from: c */
    public final C4098j f19780c;

    /* renamed from: d */
    public final TypeToken<T> f19781d;

    /* renamed from: e */
    public final TreeTypeAdapter<T>.C5109b f19782e = new C5109b(this, null);

    /* renamed from: f */
    public AbstractC4102z<T> f19783f;

    /* compiled from: TreeTypeAdapter.java */
    /* renamed from: tencent.ra.m$b */
    /* loaded from: classes.dex */
    public final class C5109b implements JsonSerializationContext, JsonDeserializationContext {
        public C5109b(TreeTypeAdapter mVar, C5108a aVar) {
        }
    }

    public TreeTypeAdapter(JsonSerializer<T> vVar, JsonDeserializer<T> nVar, C4098j jVar, TypeToken<T> aVar, TypeAdapterFactory a0Var) {
        this.f19778a = vVar;
        this.f19779b = nVar;
        this.f19780c = jVar;
        this.f19781d = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public T mo3803a(tencent.p685va.JsonReader r4) {
        /*
            r3 = this;
            tencent.oa.n<T> r0 = r3.f19779b
            r1 = 0
            if (r0 != 0) goto L19
            tencent.oa.z<T> r0 = r3.f19783f
            if (r0 == 0) goto La
            goto L14
        La:
            tencent.oa.j r0 = r3.f19780c
            tencent.ua.a<T> r2 = r3.f19781d
            tencent.oa.z r0 = r0.m5366e(r1, r2)
            r3.f19783f = r0
        L14:
            java.lang.Object r4 = r0.mo3803a(r4)
            return r4
        L19:
            r4.mo2257w0()     // Catch: java.lang.NumberFormatException -> L28 java.io.IOException -> L2f tencent.p685va.MalformedJsonException -> L36 java.io.EOFException -> L3d
            r0 = 0
            tencent.oa.z<tencent.oa.o> r2 = tencent.p561ra.TypeAdapters.f19810X     // Catch: java.io.EOFException -> L26 java.lang.NumberFormatException -> L28 java.io.IOException -> L2f tencent.p685va.MalformedJsonException -> L36
            java.lang.Object r4 = r2.mo3803a(r4)     // Catch: java.io.EOFException -> L26 java.lang.NumberFormatException -> L28 java.io.IOException -> L2f tencent.p685va.MalformedJsonException -> L36
            tencent.oa.o r4 = (tencent.p468oa.JsonElement) r4     // Catch: java.io.EOFException -> L26 java.lang.NumberFormatException -> L28 java.io.IOException -> L2f tencent.p685va.MalformedJsonException -> L36
            goto L43
        L26:
            r4 = move-exception
            goto L3f
        L28:
            r4 = move-exception
            tencent.oa.w r0 = new tencent.oa.w
            r0.<init>(r4)
            throw r0
        L2f:
            r4 = move-exception
            tencent.oa.p r0 = new tencent.oa.p
            r0.<init>(r4)
            throw r0
        L36:
            r4 = move-exception
            tencent.oa.w r0 = new tencent.oa.w
            r0.<init>(r4)
            throw r0
        L3d:
            r4 = move-exception
            r0 = 1
        L3f:
            if (r0 == 0) goto L5a
            tencent.oa.q r4 = tencent.p468oa.JsonNull.f16361a
        L43:
            java.util.Objects.requireNonNull(r4)
            boolean r0 = r4 instanceof tencent.p468oa.JsonNull
            if (r0 == 0) goto L4b
            return r1
        L4b:
            tencent.oa.n<T> r0 = r3.f19779b
            tencent.ua.a<T> r1 = r3.f19781d
            java.lang.reflect.Type r1 = r1.getType()
            tencent.ra.m<T>$b r2 = r3.f19782e
            java.lang.Object r4 = r0.m5359a(r4, r1, r2)
            return r4
        L5a:
            tencent.oa.w r0 = new tencent.oa.w
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p561ra.TreeTypeAdapter.mo3803a(tencent.va.a):java.lang.Object");
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, T t) {
        JsonSerializer<T> vVar = this.f19778a;
        if (vVar == null) {
            AbstractC4102z<T> zVar = this.f19783f;
            if (zVar == null) {
                zVar = this.f19780c.m5366e(null, this.f19781d);
                this.f19783f = zVar;
            }
            zVar.mo3802b(cVar, t);
        } else if (t == null) {
            cVar.mo2247d0();
        } else {
            TypeAdapters.f19810X.mo3802b(cVar, vVar.m5352a(t, this.f19781d.getType(), this.f19782e));
        }
    }
}
