package tencent.p081bu;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p081bu.BuiltInConverters;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.C2805v;
import tencent.p332jt.MultipartBody;
import tencent.p583s1.outline;

/* compiled from: ParameterHandler.java */
/* renamed from: tencent.bu.w */
/* loaded from: classes.dex */
public abstract class AbstractC1201w<T> {

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$a */
    /* loaded from: classes.dex */
    public static final class C1202a<T> extends AbstractC1201w<T> {

        /* renamed from: a */
        public final Method f6311a;

        /* renamed from: b */
        public final int f6312b;

        /* renamed from: c */
        public final Converter<T, AbstractC2790h0> f6313c;

        public C1202a(Method method, int i, Converter<T, AbstractC2790h0> hVar) {
            this.f6311a = method;
            this.f6312b = i;
            this.f6313c = hVar;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable T t) {
            if (t != null) {
                try {
                    yVar.f6366k = this.f6313c.mo2205a(t);
                } catch (IOException e) {
                    Method method = this.f6311a;
                    int i = this.f6312b;
                    throw Utils.m9589m(method, e, i, "Unable to convert " + t + " to RequestBody", new Object[0]);
                }
            } else {
                throw Utils.m9590l(this.f6311a, this.f6312b, "Body parameter value must not be null.", new Object[0]);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$b */
    /* loaded from: classes.dex */
    public static final class C1203b<T> extends AbstractC1201w<T> {

        /* renamed from: a */
        public final String f6314a;

        /* renamed from: b */
        public final Converter<T, String> f6315b;

        /* renamed from: c */
        public final boolean f6316c;

        public C1203b(String str, Converter<T, String> hVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f6314a = str;
            this.f6315b = hVar;
            this.f6316c = z;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable T t) {
            String a;
            if (t != null && (a = this.f6315b.mo2205a(t)) != null) {
                yVar.m9569a(this.f6314a, a, this.f6316c);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$c */
    /* loaded from: classes.dex */
    public static final class C1204c<T> extends AbstractC1201w<Map<String, T>> {

        /* renamed from: a */
        public final Method f6317a;

        /* renamed from: b */
        public final int f6318b;

        /* renamed from: c */
        public final boolean f6319c;

        public C1204c(Method method, int i, Converter<T, String> hVar, boolean z) {
            this.f6317a = method;
            this.f6318b = i;
            this.f6319c = z;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable Object obj) {
            Map map = (Map) obj;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String obj2 = value.toString();
                            if (obj2 != null) {
                                yVar.m9569a(str, obj2, this.f6319c);
                            } else {
                                Method method = this.f6317a;
                                int i = this.f6318b;
                                throw Utils.m9590l(method, i, "Field map value '" + value + "' converted to null by " + BuiltInConverters.C1171d.class.getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            throw Utils.m9590l(this.f6317a, this.f6318b, outline.m3661E("Field map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw Utils.m9590l(this.f6317a, this.f6318b, "Field map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.m9590l(this.f6317a, this.f6318b, "Field map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$d */
    /* loaded from: classes.dex */
    public static final class C1205d<T> extends AbstractC1201w<T> {

        /* renamed from: a */
        public final String f6320a;

        /* renamed from: b */
        public final Converter<T, String> f6321b;

        public C1205d(String str, Converter<T, String> hVar) {
            Objects.requireNonNull(str, "name == null");
            this.f6320a = str;
            this.f6321b = hVar;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable T t) {
            String a;
            if (t != null && (a = this.f6321b.mo2205a(t)) != null) {
                yVar.m9568b(this.f6320a, a);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$e */
    /* loaded from: classes.dex */
    public static final class C1206e<T> extends AbstractC1201w<Map<String, T>> {

        /* renamed from: a */
        public final Method f6322a;

        /* renamed from: b */
        public final int f6323b;

        public C1206e(Method method, int i, Converter<T, String> hVar) {
            this.f6322a = method;
            this.f6323b = i;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable Object obj) {
            Map map = (Map) obj;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            yVar.m9568b(str, value.toString());
                        } else {
                            throw Utils.m9590l(this.f6322a, this.f6323b, outline.m3661E("Header map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw Utils.m9590l(this.f6322a, this.f6323b, "Header map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.m9590l(this.f6322a, this.f6323b, "Header map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$f */
    /* loaded from: classes.dex */
    public static final class C1207f extends AbstractC1201w<C2805v> {

        /* renamed from: a */
        public final Method f6324a;

        /* renamed from: b */
        public final int f6325b;

        public C1207f(Method method, int i) {
            this.f6324a = method;
            this.f6325b = i;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable C2805v vVar) {
            C2805v vVar2 = vVar;
            if (vVar2 != null) {
                C2805v.C2806a aVar = yVar.f6361f;
                Objects.requireNonNull(aVar);
                int g = vVar2.m7601g();
                for (int i = 0; i < g; i++) {
                    aVar.m7596c(vVar2.m7604d(i), vVar2.m7600h(i));
                }
                return;
            }
            throw Utils.m9590l(this.f6324a, this.f6325b, "Headers parameter must not be null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$g */
    /* loaded from: classes.dex */
    public static final class C1208g<T> extends AbstractC1201w<T> {

        /* renamed from: a */
        public final Method f6326a;

        /* renamed from: b */
        public final int f6327b;

        /* renamed from: c */
        public final C2805v f6328c;

        /* renamed from: d */
        public final Converter<T, AbstractC2790h0> f6329d;

        public C1208g(Method method, int i, C2805v vVar, Converter<T, AbstractC2790h0> hVar) {
            this.f6326a = method;
            this.f6327b = i;
            this.f6328c = vVar;
            this.f6329d = hVar;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable T t) {
            if (t != null) {
                try {
                    AbstractC2790h0 a = this.f6329d.mo2205a(t);
                    C2805v vVar = this.f6328c;
                    MultipartBody.C2809a aVar = yVar.f6364i;
                    Objects.requireNonNull(aVar);
                    aVar.f12323c.add(MultipartBody.C2810b.m7562a(vVar, a));
                } catch (IOException e) {
                    Method method = this.f6326a;
                    int i = this.f6327b;
                    throw Utils.m9590l(method, i, "Unable to convert " + t + " to RequestBody", e);
                }
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$h */
    /* loaded from: classes.dex */
    public static final class C1209h<T> extends AbstractC1201w<Map<String, T>> {

        /* renamed from: a */
        public final Method f6330a;

        /* renamed from: b */
        public final int f6331b;

        /* renamed from: c */
        public final Converter<T, AbstractC2790h0> f6332c;

        /* renamed from: d */
        public final String f6333d;

        public C1209h(Method method, int i, Converter<T, AbstractC2790h0> hVar, String str) {
            this.f6330a = method;
            this.f6331b = i;
            this.f6332c = hVar;
            this.f6333d = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable Object obj) {
            Map map = (Map) obj;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String[] strArr = {"Content-Disposition", outline.m3661E("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", this.f6333d};
                            MultipartBody.C2809a aVar = yVar.f6364i;
                            Objects.requireNonNull(aVar);
                            aVar.f12323c.add(MultipartBody.C2810b.m7562a(C2805v.m7602f(strArr), (AbstractC2790h0) this.f6332c.mo2205a(value)));
                        } else {
                            throw Utils.m9590l(this.f6330a, this.f6331b, outline.m3661E("Part map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw Utils.m9590l(this.f6330a, this.f6331b, "Part map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.m9590l(this.f6330a, this.f6331b, "Part map was null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$i */
    /* loaded from: classes.dex */
    public static final class C1210i<T> extends AbstractC1201w<T> {

        /* renamed from: a */
        public final Method f6334a;

        /* renamed from: b */
        public final int f6335b;

        /* renamed from: c */
        public final String f6336c;

        /* renamed from: d */
        public final Converter<T, String> f6337d;

        /* renamed from: e */
        public final boolean f6338e;

        public C1210i(Method method, int i, String str, Converter<T, String> hVar, boolean z) {
            this.f6334a = method;
            this.f6335b = i;
            Objects.requireNonNull(str, "name == null");
            this.f6336c = str;
            this.f6337d = hVar;
            this.f6338e = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo9572a(tencent.p081bu.RequestBuilder r18, @javax.annotation.Nullable T r19) {
            /*
                Method dump skipped, instructions count: 275
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p081bu.AbstractC1201w.C1210i.mo9572a(tencent.bu.y, java.lang.Object):void");
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$j */
    /* loaded from: classes.dex */
    public static final class C1211j<T> extends AbstractC1201w<T> {

        /* renamed from: a */
        public final String f6339a;

        /* renamed from: b */
        public final Converter<T, String> f6340b;

        /* renamed from: c */
        public final boolean f6341c;

        public C1211j(String str, Converter<T, String> hVar, boolean z) {
            Objects.requireNonNull(str, "name == null");
            this.f6339a = str;
            this.f6340b = hVar;
            this.f6341c = z;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable T t) {
            String a;
            if (t != null && (a = this.f6340b.mo2205a(t)) != null) {
                yVar.m9567c(this.f6339a, a, this.f6341c);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$k */
    /* loaded from: classes.dex */
    public static final class C1212k<T> extends AbstractC1201w<Map<String, T>> {

        /* renamed from: a */
        public final Method f6342a;

        /* renamed from: b */
        public final int f6343b;

        /* renamed from: c */
        public final boolean f6344c;

        public C1212k(Method method, int i, Converter<T, String> hVar, boolean z) {
            this.f6342a = method;
            this.f6343b = i;
            this.f6344c = z;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable Object obj) {
            Map map = (Map) obj;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str != null) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String obj2 = value.toString();
                            if (obj2 != null) {
                                yVar.m9567c(str, obj2, this.f6344c);
                            } else {
                                Method method = this.f6342a;
                                int i = this.f6343b;
                                throw Utils.m9590l(method, i, "Query map value '" + value + "' converted to null by " + BuiltInConverters.C1171d.class.getName() + " for key '" + str + "'.", new Object[0]);
                            }
                        } else {
                            throw Utils.m9590l(this.f6342a, this.f6343b, outline.m3661E("Query map contained null value for key '", str, "'."), new Object[0]);
                        }
                    } else {
                        throw Utils.m9590l(this.f6342a, this.f6343b, "Query map contained null key.", new Object[0]);
                    }
                }
                return;
            }
            throw Utils.m9590l(this.f6342a, this.f6343b, "Query map was null", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$l */
    /* loaded from: classes.dex */
    public static final class C1213l<T> extends AbstractC1201w<T> {

        /* renamed from: a */
        public final boolean f6345a;

        public C1213l(Converter<T, String> hVar, boolean z) {
            this.f6345a = z;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable T t) {
            if (t != null) {
                yVar.m9567c(t.toString(), null, this.f6345a);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$m */
    /* loaded from: classes.dex */
    public static final class C1214m extends AbstractC1201w<MultipartBody.C2810b> {

        /* renamed from: a */
        public static final C1214m f6346a = new C1214m();

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable MultipartBody.C2810b bVar) {
            MultipartBody.C2810b bVar2 = bVar;
            if (bVar2 != null) {
                MultipartBody.C2809a aVar = yVar.f6364i;
                Objects.requireNonNull(aVar);
                aVar.f12323c.add(bVar2);
            }
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$n */
    /* loaded from: classes.dex */
    public static final class C1215n extends AbstractC1201w<Object> {

        /* renamed from: a */
        public final Method f6347a;

        /* renamed from: b */
        public final int f6348b;

        public C1215n(Method method, int i) {
            this.f6347a = method;
            this.f6348b = i;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable Object obj) {
            if (obj != null) {
                Objects.requireNonNull(yVar);
                yVar.f6358c = obj.toString();
                return;
            }
            throw Utils.m9590l(this.f6347a, this.f6348b, "@Url parameter is null.", new Object[0]);
        }
    }

    /* compiled from: ParameterHandler.java */
    /* renamed from: tencent.bu.w$o */
    /* loaded from: classes.dex */
    public static final class C1216o<T> extends AbstractC1201w<T> {

        /* renamed from: a */
        public final Class<T> f6349a;

        public C1216o(Class<T> cls) {
            this.f6349a = cls;
        }

        @Override // tencent.p081bu.AbstractC1201w
        /* renamed from: a */
        public void mo9572a(RequestBuilder yVar, @Nullable T t) {
            yVar.f6360e.m7658e(this.f6349a, t);
        }
    }

    /* renamed from: a */
    public abstract void mo9572a(RequestBuilder yVar, @Nullable T t);
}
