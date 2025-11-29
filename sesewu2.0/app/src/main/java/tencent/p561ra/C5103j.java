package tencent.p561ra;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.ExclusionStrategy;
import tencent.p468oa.FieldAttributes;
import tencent.p468oa.FieldNamingStrategy;
import tencent.p468oa.JsonSyntaxException;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p530qa.C4569g;
import tencent.p530qa.Excluder;
import tencent.p530qa.ObjectConstructor;
import tencent.p623ta.ReflectionAccessor;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* compiled from: ReflectiveTypeAdapterFactory.java */
/* renamed from: tencent.ra.j */
/* loaded from: classes.dex */
public final class C5103j implements TypeAdapterFactory {

    /* renamed from: a */
    public final C4569g f19764a;

    /* renamed from: b */
    public final FieldNamingStrategy f19765b;

    /* renamed from: c */
    public final Excluder f19766c;

    /* renamed from: d */
    public final JsonAdapterAnnotationTypeAdapterFactory f19767d;

    /* renamed from: e */
    public final ReflectionAccessor f19768e = ReflectionAccessor.f20594a;

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: tencent.ra.j$a */
    /* loaded from: classes.dex */
    public static final class C5104a<T> extends AbstractC4102z<T> {

        /* renamed from: a */
        public final ObjectConstructor<T> f19769a;

        /* renamed from: b */
        public final Map<String, AbstractC5105b> f19770b;

        public C5104a(ObjectConstructor<T> tVar, Map<String, AbstractC5105b> map) {
            this.f19769a = tVar;
            this.f19770b = map;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public T mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            T a = this.f19769a.mo4551a();
            try {
                aVar.mo2265q();
                while (aVar.mo2272d0()) {
                    AbstractC5105b bVar = this.f19770b.get(aVar.mo2264q0());
                    if (bVar != null && bVar.f19773c) {
                        bVar.mo3809a(aVar, a);
                    }
                    aVar.mo2280B0();
                }
                aVar.mo2276T();
                return a;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, T t) {
            if (t == null) {
                cVar.mo2247d0();
                return;
            }
            cVar.mo2237s();
            try {
                for (AbstractC5105b bVar : this.f19770b.values()) {
                    if (bVar.mo3807c(t)) {
                        cVar.mo2250W(bVar.f19771a);
                        bVar.mo3808b(cVar, t);
                    }
                }
                cVar.mo2251T();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: tencent.ra.j$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC5105b {

        /* renamed from: a */
        public final String f19771a;

        /* renamed from: b */
        public final boolean f19772b;

        /* renamed from: c */
        public final boolean f19773c;

        public AbstractC5105b(String str, boolean z, boolean z2) {
            this.f19771a = str;
            this.f19772b = z;
            this.f19773c = z2;
        }

        /* renamed from: a */
        public abstract void mo3809a(JsonReader aVar, Object obj);

        /* renamed from: b */
        public abstract void mo3808b(JsonWriter cVar, Object obj);

        /* renamed from: c */
        public abstract boolean mo3807c(Object obj);
    }

    public C5103j(C4569g gVar, FieldNamingStrategy dVar, Excluder oVar, JsonAdapterAnnotationTypeAdapterFactory dVar2) {
        this.f19764a = gVar;
        this.f19765b = dVar;
        this.f19766c = oVar;
        this.f19767d = dVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018b A[SYNTHETIC] */
    @Override // tencent.p468oa.TypeAdapterFactory
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> tencent.p468oa.AbstractC4102z<T> mo3804a(tencent.p468oa.C4098j r37, tencent.p654ua.TypeToken<T> r38) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p561ra.C5103j.mo3804a(tencent.oa.j, tencent.ua.a):tencent.oa.z");
    }

    /* renamed from: b */
    public boolean m3810b(Field field, boolean z) {
        boolean z2;
        Excluder oVar = this.f19766c;
        Class<?> type = field.getType();
        if (oVar.m4561c(type) || oVar.m4562b(type, z)) {
            return false;
        }
        if ((field.getModifiers() & 136) != 0 || field.isSynthetic() || oVar.m4561c(field.getType())) {
            z2 = true;
            break;
        }
        List<ExclusionStrategy> list = z ? oVar.f18074a : oVar.f18075b;
        if (!list.isEmpty()) {
            FieldAttributes bVar = new FieldAttributes(field);
            for (ExclusionStrategy aVar : list) {
                if (aVar.m5374b(bVar)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        return !z2;
    }
}
