package tencent.p081bu;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import javax.annotation.Nullable;
import tencent.p081bu.AbstractC1201w;
import tencent.p081bu.BuiltInConverters;
import tencent.p081bu.HttpServiceMethod;
import tencent.p081bu.RequestFactory;
import tencent.p081bu.Utils;
import tencent.p177eu.Body;
import tencent.p177eu.DELETE;
import tencent.p177eu.Field;
import tencent.p177eu.FieldMap;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.GET;
import tencent.p177eu.HEAD;
import tencent.p177eu.HTTP;
import tencent.p177eu.Header;
import tencent.p177eu.HeaderMap;
import tencent.p177eu.Headers;
import tencent.p177eu.Multipart;
import tencent.p177eu.OPTIONS;
import tencent.p177eu.PATCH;
import tencent.p177eu.POST;
import tencent.p177eu.PUT;
import tencent.p177eu.Part;
import tencent.p177eu.PartMap;
import tencent.p177eu.Path;
import tencent.p177eu.Query;
import tencent.p177eu.QueryMap;
import tencent.p177eu.QueryName;
import tencent.p177eu.Tag;
import tencent.p177eu.Url;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;
import tencent.p332jt.C2805v;
import tencent.p332jt.HttpUrl;
import tencent.p332jt.MediaType;
import tencent.p332jt.MultipartBody;
import tencent.p517ps.Continuation;
import tencent.p583s1.outline;

/* renamed from: tencent.bu.c0 */
/* loaded from: classes.dex */
public abstract class ServiceMethod<T> {
    /* renamed from: b */
    public static <T> ServiceMethod<T> m9602b(Retrofit b0Var, Method method) {
        Type type;
        boolean z;
        Type[] genericParameterTypes;
        String str;
        int i;
        int i2;
        AbstractC1201w<?> wVar;
        Type type2;
        String str2;
        int i3;
        Type type3;
        AbstractC1201w<?> wVar2;
        AbstractC1201w<?> wVar3;
        AbstractC1201w<?> wVar4;
        AbstractC1201w<?> cVar;
        String str3;
        RequestFactory.C1221a aVar = new RequestFactory.C1221a(b0Var, method);
        Annotation[] annotationArr = aVar.f6384c;
        int length = annotationArr.length;
        int i4 = 0;
        int i5 = 0;
        loop0: while (true) {
            String str4 = "HEAD";
            int i6 = 1;
            if (i5 < length) {
                Annotation annotation = annotationArr[i5];
                if (annotation instanceof DELETE) {
                    aVar.m9565b("DELETE", ((DELETE) annotation).value(), false);
                } else if (annotation instanceof GET) {
                    aVar.m9565b("GET", ((GET) annotation).value(), false);
                } else if (annotation instanceof HEAD) {
                    aVar.m9565b(str4, ((HEAD) annotation).value(), false);
                } else if (annotation instanceof PATCH) {
                    aVar.m9565b("PATCH", ((PATCH) annotation).value(), true);
                } else if (annotation instanceof POST) {
                    aVar.m9565b("POST", ((POST) annotation).value(), true);
                } else if (annotation instanceof PUT) {
                    aVar.m9565b("PUT", ((PUT) annotation).value(), true);
                } else if (annotation instanceof OPTIONS) {
                    aVar.m9565b("OPTIONS", ((OPTIONS) annotation).value(), false);
                } else if (annotation instanceof HTTP) {
                    HTTP hVar = (HTTP) annotation;
                    aVar.m9565b(hVar.method(), hVar.path(), hVar.hasBody());
                } else if (annotation instanceof Headers) {
                    String[] value = ((Headers) annotation).value();
                    if (value.length != 0) {
                        C2805v.C2806a aVar2 = new C2805v.C2806a();
                        int length2 = value.length;
                        for (int i7 = 0; i7 < length2; i7++) {
                            str3 = value[i7];
                            int indexOf = str3.indexOf(58);
                            if (indexOf == -1 || indexOf == 0 || indexOf == str3.length() - 1) {
                                break loop0;
                            }
                            String substring = str3.substring(0, indexOf);
                            String trim = str3.substring(indexOf + 1).trim();
                            if ("Content-Type".equalsIgnoreCase(substring)) {
                                try {
                                    aVar.f6401t = MediaType.m7569b(trim);
                                } catch (IllegalArgumentException e) {
                                    throw Utils.m9591k(aVar.f6383b, e, "Malformed content type: %s", trim);
                                }
                            } else {
                                aVar2.m7598a(substring, trim);
                            }
                        }
                        aVar.f6400s = new C2805v(aVar2);
                    } else {
                        throw Utils.m9592j(aVar.f6383b, "@Headers annotation is empty.", new Object[0]);
                    }
                } else if (annotation instanceof Multipart) {
                    if (!aVar.f6397p) {
                        aVar.f6398q = true;
                    } else {
                        throw Utils.m9592j(aVar.f6383b, "Only one encoding annotation is allowed.", new Object[0]);
                    }
                } else if (!(annotation instanceof FormUrlEncoded)) {
                    continue;
                } else if (!aVar.f6398q) {
                    aVar.f6397p = true;
                } else {
                    throw Utils.m9592j(aVar.f6383b, "Only one encoding annotation is allowed.", new Object[0]);
                }
                i5++;
            } else if (aVar.f6395n != null) {
                if (!aVar.f6396o) {
                    if (aVar.f6398q) {
                        throw Utils.m9592j(aVar.f6383b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    } else if (aVar.f6397p) {
                        throw Utils.m9592j(aVar.f6383b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length3 = aVar.f6385d.length;
                aVar.f6403v = new AbstractC1201w[length3];
                int i8 = length3 - 1;
                int i9 = 0;
                while (i4 < length3) {
                    AbstractC1201w<?>[] wVarArr = aVar.f6403v;
                    Type type4 = aVar.f6386e[i4];
                    Annotation[] annotationArr2 = aVar.f6385d[i4];
                    if (i4 != i8) {
                        i6 = i9;
                    }
                    if (annotationArr2 != null) {
                        int length4 = annotationArr2.length;
                        wVar = null;
                        while (i9 < length4) {
                            Annotation annotation2 = annotationArr2[i9];
                            length3 = length3;
                            i8 = i8;
                            if (annotation2 instanceof Url) {
                                aVar.m9564c(i4, type4);
                                if (aVar.f6394m) {
                                    throw Utils.m9590l(aVar.f6383b, i4, "Multiple @Url method annotations found.", new Object[0]);
                                } else if (aVar.f6390i) {
                                    throw Utils.m9590l(aVar.f6383b, i4, "@Path parameters may not be used with @Url.", new Object[0]);
                                } else if (aVar.f6391j) {
                                    throw Utils.m9590l(aVar.f6383b, i4, "A @Url parameter must not come after a @Query.", new Object[0]);
                                } else if (aVar.f6392k) {
                                    throw Utils.m9590l(aVar.f6383b, i4, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                } else if (aVar.f6393l) {
                                    throw Utils.m9590l(aVar.f6383b, i4, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                } else if (aVar.f6399r == null) {
                                    aVar.f6394m = true;
                                    if (type4 == HttpUrl.class || type4 == String.class || type4 == URI.class || ((type4 instanceof Class) && "android.net.Uri".equals(((Class) type4).getName()))) {
                                        wVar2 = new AbstractC1201w.C1215n(aVar.f6383b, i4);
                                        str2 = str4;
                                        i3 = length4;
                                        type3 = type4;
                                    } else {
                                        throw Utils.m9590l(aVar.f6383b, i4, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                    }
                                } else {
                                    throw Utils.m9590l(aVar.f6383b, i4, "@Url cannot be used with @%s URL", aVar.f6395n);
                                }
                            } else {
                                i3 = length4;
                                if (annotation2 instanceof Path) {
                                    aVar.m9564c(i4, type4);
                                    if (aVar.f6391j) {
                                        throw Utils.m9590l(aVar.f6383b, i4, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    } else if (aVar.f6392k) {
                                        throw Utils.m9590l(aVar.f6383b, i4, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    } else if (aVar.f6393l) {
                                        throw Utils.m9590l(aVar.f6383b, i4, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    } else if (aVar.f6394m) {
                                        throw Utils.m9590l(aVar.f6383b, i4, "@Path parameters may not be used with @Url.", new Object[0]);
                                    } else if (aVar.f6399r != null) {
                                        aVar.f6390i = true;
                                        Path sVar = (Path) annotation2;
                                        String value2 = sVar.value();
                                        if (!RequestFactory.C1221a.f6381y.matcher(value2).matches()) {
                                            throw Utils.m9590l(aVar.f6383b, i4, "@Path parameter name must match %s. Found: %s", RequestFactory.C1221a.f6380x.pattern(), value2);
                                        } else if (aVar.f6402u.contains(value2)) {
                                            aVar.f6382a.m9606f(type4, annotationArr2);
                                            annotationArr2 = annotationArr2;
                                            type3 = type4;
                                            wVar2 = new AbstractC1201w.C1210i(aVar.f6383b, i4, value2, BuiltInConverters.C1171d.f6261a, sVar.encoded());
                                        } else {
                                            throw Utils.m9590l(aVar.f6383b, i4, "URL \"%s\" does not contain \"{%s}\".", aVar.f6399r, value2);
                                        }
                                    } else {
                                        throw Utils.m9590l(aVar.f6383b, i4, "@Path can only be used with relative url on @%s", aVar.f6395n);
                                    }
                                } else {
                                    type3 = type4;
                                    if (annotation2 instanceof Query) {
                                        aVar.m9564c(i4, type3);
                                        Query tVar = (Query) annotation2;
                                        String value3 = tVar.value();
                                        boolean encoded = tVar.encoded();
                                        Class<?> f = Utils.m9596f(type3);
                                        aVar.f6391j = true;
                                        if (Iterable.class.isAssignableFrom(f)) {
                                            if (type3 instanceof ParameterizedType) {
                                                aVar.f6382a.m9606f(Utils.m9597e(0, (ParameterizedType) type3), annotationArr2);
                                                wVar2 = new ParameterHandler(new AbstractC1201w.C1211j(value3, BuiltInConverters.C1171d.f6261a, encoded));
                                            } else {
                                                throw Utils.m9590l(aVar.f6383b, i4, outline.m3597v(f, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                            }
                                        } else if (f.isArray()) {
                                            aVar.f6382a.m9606f(RequestFactory.C1221a.m9566a(f.getComponentType()), annotationArr2);
                                            wVar2 = new C1200v(new AbstractC1201w.C1211j(value3, BuiltInConverters.C1171d.f6261a, encoded));
                                        } else {
                                            aVar.f6382a.m9606f(type3, annotationArr2);
                                            wVar2 = new AbstractC1201w.C1211j(value3, BuiltInConverters.C1171d.f6261a, encoded);
                                        }
                                    } else if (annotation2 instanceof QueryName) {
                                        aVar.m9564c(i4, type3);
                                        boolean encoded2 = ((QueryName) annotation2).encoded();
                                        Class<?> f2 = Utils.m9596f(type3);
                                        aVar.f6392k = true;
                                        if (Iterable.class.isAssignableFrom(f2)) {
                                            if (type3 instanceof ParameterizedType) {
                                                aVar.f6382a.m9606f(Utils.m9597e(0, (ParameterizedType) type3), annotationArr2);
                                                wVar2 = new ParameterHandler(new AbstractC1201w.C1213l(BuiltInConverters.C1171d.f6261a, encoded2));
                                            } else {
                                                throw Utils.m9590l(aVar.f6383b, i4, outline.m3597v(f2, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                            }
                                        } else if (f2.isArray()) {
                                            aVar.f6382a.m9606f(RequestFactory.C1221a.m9566a(f2.getComponentType()), annotationArr2);
                                            wVar2 = new C1200v(new AbstractC1201w.C1213l(BuiltInConverters.C1171d.f6261a, encoded2));
                                        } else {
                                            aVar.f6382a.m9606f(type3, annotationArr2);
                                            str2 = str4;
                                            wVar2 = new AbstractC1201w.C1213l(BuiltInConverters.C1171d.f6261a, encoded2);
                                        }
                                    } else if (annotation2 instanceof QueryMap) {
                                        aVar.m9564c(i4, type3);
                                        Class<?> f3 = Utils.m9596f(type3);
                                        aVar.f6393l = true;
                                        if (Map.class.isAssignableFrom(f3)) {
                                            Type g = Utils.m9595g(type3, f3, Map.class);
                                            if (g instanceof ParameterizedType) {
                                                ParameterizedType parameterizedType = (ParameterizedType) g;
                                                Type e2 = Utils.m9597e(0, parameterizedType);
                                                if (String.class == e2) {
                                                    aVar.f6382a.m9606f(Utils.m9597e(1, parameterizedType), annotationArr2);
                                                    wVar2 = new AbstractC1201w.C1212k<>(aVar.f6383b, i4, BuiltInConverters.C1171d.f6261a, ((QueryMap) annotation2).encoded());
                                                } else {
                                                    throw Utils.m9590l(aVar.f6383b, i4, outline.m3659G("@QueryMap keys must be of type String: ", e2), new Object[0]);
                                                }
                                            } else {
                                                throw Utils.m9590l(aVar.f6383b, i4, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                            }
                                        } else {
                                            throw Utils.m9590l(aVar.f6383b, i4, "@QueryMap parameter type must be Map.", new Object[0]);
                                        }
                                    } else if (annotation2 instanceof Header) {
                                        aVar.m9564c(i4, type3);
                                        String value4 = ((Header) annotation2).value();
                                        Class<?> f4 = Utils.m9596f(type3);
                                        if (Iterable.class.isAssignableFrom(f4)) {
                                            if (type3 instanceof ParameterizedType) {
                                                aVar.f6382a.m9606f(Utils.m9597e(0, (ParameterizedType) type3), annotationArr2);
                                                wVar2 = new ParameterHandler(new AbstractC1201w.C1205d(value4, BuiltInConverters.C1171d.f6261a));
                                            } else {
                                                throw Utils.m9590l(aVar.f6383b, i4, outline.m3597v(f4, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                            }
                                        } else if (f4.isArray()) {
                                            aVar.f6382a.m9606f(RequestFactory.C1221a.m9566a(f4.getComponentType()), annotationArr2);
                                            wVar2 = new C1200v(new AbstractC1201w.C1205d(value4, BuiltInConverters.C1171d.f6261a));
                                        } else {
                                            aVar.f6382a.m9606f(type3, annotationArr2);
                                            str2 = str4;
                                            wVar2 = new AbstractC1201w.C1205d(value4, BuiltInConverters.C1171d.f6261a);
                                        }
                                    } else if (annotation2 instanceof HeaderMap) {
                                        if (type3 == C2805v.class) {
                                            cVar = new AbstractC1201w.C1207f(aVar.f6383b, i4);
                                            wVar2 = cVar;
                                        } else {
                                            aVar.m9564c(i4, type3);
                                            Class<?> f5 = Utils.m9596f(type3);
                                            if (Map.class.isAssignableFrom(f5)) {
                                                Type g2 = Utils.m9595g(type3, f5, Map.class);
                                                if (g2 instanceof ParameterizedType) {
                                                    ParameterizedType parameterizedType2 = (ParameterizedType) g2;
                                                    Type e3 = Utils.m9597e(0, parameterizedType2);
                                                    if (String.class == e3) {
                                                        aVar.f6382a.m9606f(Utils.m9597e(1, parameterizedType2), annotationArr2);
                                                        wVar2 = new AbstractC1201w.C1206e<>(aVar.f6383b, i4, BuiltInConverters.C1171d.f6261a);
                                                    } else {
                                                        throw Utils.m9590l(aVar.f6383b, i4, outline.m3659G("@HeaderMap keys must be of type String: ", e3), new Object[0]);
                                                    }
                                                } else {
                                                    throw Utils.m9590l(aVar.f6383b, i4, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                            } else {
                                                throw Utils.m9590l(aVar.f6383b, i4, "@HeaderMap parameter type must be Map.", new Object[0]);
                                            }
                                        }
                                    } else if (annotation2 instanceof Field) {
                                        aVar.m9564c(i4, type3);
                                        if (aVar.f6397p) {
                                            Field cVar2 = (Field) annotation2;
                                            String value5 = cVar2.value();
                                            boolean encoded3 = cVar2.encoded();
                                            aVar.f6387f = true;
                                            Class<?> f6 = Utils.m9596f(type3);
                                            if (Iterable.class.isAssignableFrom(f6)) {
                                                if (type3 instanceof ParameterizedType) {
                                                    aVar.f6382a.m9606f(Utils.m9597e(0, (ParameterizedType) type3), annotationArr2);
                                                    cVar = new ParameterHandler(new AbstractC1201w.C1203b(value5, BuiltInConverters.C1171d.f6261a, encoded3));
                                                } else {
                                                    throw Utils.m9590l(aVar.f6383b, i4, outline.m3597v(f6, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                                }
                                            } else if (f6.isArray()) {
                                                aVar.f6382a.m9606f(RequestFactory.C1221a.m9566a(f6.getComponentType()), annotationArr2);
                                                cVar = new C1200v(new AbstractC1201w.C1203b(value5, BuiltInConverters.C1171d.f6261a, encoded3));
                                            } else {
                                                aVar.f6382a.m9606f(type3, annotationArr2);
                                                wVar2 = new AbstractC1201w.C1203b(value5, BuiltInConverters.C1171d.f6261a, encoded3);
                                            }
                                            wVar2 = cVar;
                                        } else {
                                            throw Utils.m9590l(aVar.f6383b, i4, "@Field parameters can only be used with form encoding.", new Object[0]);
                                        }
                                    } else if (annotation2 instanceof FieldMap) {
                                        aVar.m9564c(i4, type3);
                                        if (aVar.f6397p) {
                                            Class<?> f7 = Utils.m9596f(type3);
                                            if (Map.class.isAssignableFrom(f7)) {
                                                Type g3 = Utils.m9595g(type3, f7, Map.class);
                                                if (g3 instanceof ParameterizedType) {
                                                    ParameterizedType parameterizedType3 = (ParameterizedType) g3;
                                                    Type e4 = Utils.m9597e(0, parameterizedType3);
                                                    if (String.class == e4) {
                                                        aVar.f6382a.m9606f(Utils.m9597e(1, parameterizedType3), annotationArr2);
                                                        BuiltInConverters.C1171d dVar = BuiltInConverters.C1171d.f6261a;
                                                        aVar.f6387f = true;
                                                        cVar = new AbstractC1201w.C1204c<>(aVar.f6383b, i4, dVar, ((FieldMap) annotation2).encoded());
                                                        wVar2 = cVar;
                                                    } else {
                                                        throw Utils.m9590l(aVar.f6383b, i4, outline.m3659G("@FieldMap keys must be of type String: ", e4), new Object[0]);
                                                    }
                                                } else {
                                                    throw Utils.m9590l(aVar.f6383b, i4, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                            } else {
                                                throw Utils.m9590l(aVar.f6383b, i4, "@FieldMap parameter type must be Map.", new Object[0]);
                                            }
                                        } else {
                                            throw Utils.m9590l(aVar.f6383b, i4, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                        }
                                    } else if (annotation2 instanceof Part) {
                                        aVar.m9564c(i4, type3);
                                        if (aVar.f6398q) {
                                            Part qVar = (Part) annotation2;
                                            aVar.f6388g = true;
                                            String value6 = qVar.value();
                                            Class<?> f8 = Utils.m9596f(type3);
                                            if (!value6.isEmpty()) {
                                                str2 = str4;
                                                C2805v f9 = C2805v.m7602f("Content-Disposition", outline.m3661E("form-data; name=\"", value6, "\""), "Content-Transfer-Encoding", qVar.encoding());
                                                if (Iterable.class.isAssignableFrom(f8)) {
                                                    if (type3 instanceof ParameterizedType) {
                                                        Type e5 = Utils.m9597e(0, (ParameterizedType) type3);
                                                        if (!MultipartBody.C2810b.class.isAssignableFrom(Utils.m9596f(e5))) {
                                                            wVar4 = new ParameterHandler(new AbstractC1201w.C1208g(aVar.f6383b, i4, f9, aVar.f6382a.m9608d(e5, annotationArr2, aVar.f6384c)));
                                                        } else {
                                                            throw Utils.m9590l(aVar.f6383b, i4, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                    } else {
                                                        throw Utils.m9590l(aVar.f6383b, i4, outline.m3597v(f8, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                                    }
                                                } else if (f8.isArray()) {
                                                    Class<?> a = RequestFactory.C1221a.m9566a(f8.getComponentType());
                                                    if (!MultipartBody.C2810b.class.isAssignableFrom(a)) {
                                                        wVar4 = new C1200v(new AbstractC1201w.C1208g(aVar.f6383b, i4, f9, aVar.f6382a.m9608d(a, annotationArr2, aVar.f6384c)));
                                                    } else {
                                                        throw Utils.m9590l(aVar.f6383b, i4, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                    }
                                                } else if (!MultipartBody.C2810b.class.isAssignableFrom(f8)) {
                                                    wVar2 = new AbstractC1201w.C1208g<>(aVar.f6383b, i4, f9, aVar.f6382a.m9608d(type3, annotationArr2, aVar.f6384c));
                                                } else {
                                                    throw Utils.m9590l(aVar.f6383b, i4, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                }
                                                wVar2 = wVar4;
                                            } else if (Iterable.class.isAssignableFrom(f8)) {
                                                if (!(type3 instanceof ParameterizedType)) {
                                                    throw Utils.m9590l(aVar.f6383b, i4, outline.m3597v(f8, new StringBuilder(), " must include generic type (e.g., ", "<String>)"), new Object[0]);
                                                } else if (MultipartBody.C2810b.class.isAssignableFrom(Utils.m9596f(Utils.m9597e(0, (ParameterizedType) type3)))) {
                                                    wVar2 = new ParameterHandler(AbstractC1201w.C1214m.f6346a);
                                                } else {
                                                    throw Utils.m9590l(aVar.f6383b, i4, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                }
                                            } else if (f8.isArray()) {
                                                if (MultipartBody.C2810b.class.isAssignableFrom(f8.getComponentType())) {
                                                    wVar2 = new C1200v(AbstractC1201w.C1214m.f6346a);
                                                } else {
                                                    throw Utils.m9590l(aVar.f6383b, i4, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                }
                                            } else if (MultipartBody.C2810b.class.isAssignableFrom(f8)) {
                                                wVar2 = AbstractC1201w.C1214m.f6346a;
                                            } else {
                                                throw Utils.m9590l(aVar.f6383b, i4, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                            }
                                        } else {
                                            throw Utils.m9590l(aVar.f6383b, i4, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                        }
                                    } else {
                                        str2 = str4;
                                        if (annotation2 instanceof PartMap) {
                                            aVar.m9564c(i4, type3);
                                            if (aVar.f6398q) {
                                                aVar.f6388g = true;
                                                Class<?> f10 = Utils.m9596f(type3);
                                                if (Map.class.isAssignableFrom(f10)) {
                                                    Type g4 = Utils.m9595g(type3, f10, Map.class);
                                                    if (g4 instanceof ParameterizedType) {
                                                        ParameterizedType parameterizedType4 = (ParameterizedType) g4;
                                                        Type e6 = Utils.m9597e(0, parameterizedType4);
                                                        if (String.class == e6) {
                                                            Type e7 = Utils.m9597e(1, parameterizedType4);
                                                            if (!MultipartBody.C2810b.class.isAssignableFrom(Utils.m9596f(e7))) {
                                                                wVar3 = new AbstractC1201w.C1209h<>(aVar.f6383b, i4, aVar.f6382a.m9608d(e7, annotationArr2, aVar.f6384c), ((PartMap) annotation2).encoding());
                                                            } else {
                                                                throw Utils.m9590l(aVar.f6383b, i4, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                            }
                                                        } else {
                                                            throw Utils.m9590l(aVar.f6383b, i4, outline.m3659G("@PartMap keys must be of type String: ", e6), new Object[0]);
                                                        }
                                                    } else {
                                                        throw Utils.m9590l(aVar.f6383b, i4, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                } else {
                                                    throw Utils.m9590l(aVar.f6383b, i4, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                            } else {
                                                throw Utils.m9590l(aVar.f6383b, i4, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                            }
                                        } else if (annotation2 instanceof Body) {
                                            aVar.m9564c(i4, type3);
                                            if (aVar.f6397p || aVar.f6398q) {
                                                throw Utils.m9590l(aVar.f6383b, i4, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                            } else if (!aVar.f6389h) {
                                                try {
                                                    Converter<T, AbstractC2790h0> d = aVar.f6382a.m9608d(type3, annotationArr2, aVar.f6384c);
                                                    aVar.f6389h = true;
                                                    wVar3 = new AbstractC1201w.C1202a<>(aVar.f6383b, i4, d);
                                                } catch (RuntimeException e8) {
                                                    throw Utils.m9589m(aVar.f6383b, e8, i4, "Unable to create @Body converter for %s", type3);
                                                }
                                            } else {
                                                throw Utils.m9590l(aVar.f6383b, i4, "Multiple @Body method annotations found.", new Object[0]);
                                            }
                                        } else if (annotation2 instanceof Tag) {
                                            aVar.m9564c(i4, type3);
                                            Class<?> f11 = Utils.m9596f(type3);
                                            for (int i10 = i4 - 1; i10 >= 0; i10--) {
                                                AbstractC1201w<?> wVar5 = aVar.f6403v[i10];
                                                if ((wVar5 instanceof AbstractC1201w.C1216o) && ((AbstractC1201w.C1216o) wVar5).f6349a.equals(f11)) {
                                                    Method method2 = aVar.f6383b;
                                                    StringBuilder T = outline.m3646T("@Tag type ");
                                                    T.append(f11.getName());
                                                    T.append(" is duplicate of parameter #");
                                                    T.append(i10 + 1);
                                                    T.append(" and would always overwrite its value.");
                                                    throw Utils.m9590l(method2, i4, T.toString(), new Object[0]);
                                                }
                                            }
                                            wVar3 = new AbstractC1201w.C1216o<>(f11);
                                        } else {
                                            wVar2 = null;
                                        }
                                        wVar2 = wVar3;
                                    }
                                }
                                str2 = str4;
                            }
                            if (wVar2 != null) {
                                if (wVar == null) {
                                    wVar = wVar2;
                                } else {
                                    throw Utils.m9590l(aVar.f6383b, i4, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                            }
                            i9++;
                            type4 = type3;
                            length4 = i3;
                            str4 = str2;
                        }
                        i2 = length3;
                        i = i8;
                        str = str4;
                        type2 = type4;
                    } else {
                        i2 = length3;
                        i = i8;
                        str = str4;
                        type2 = type4;
                        wVar = null;
                    }
                    if (wVar == null) {
                        if (i6 != 0) {
                            try {
                                if (Utils.m9596f(type2) == Continuation.class) {
                                    aVar.f6404w = true;
                                    wVar = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw Utils.m9590l(aVar.f6383b, i4, "No Retrofit annotation found.", new Object[0]);
                    }
                    wVarArr[i4] = wVar;
                    i4++;
                    i9 = 0;
                    i6 = 1;
                    length3 = i2;
                    i8 = i;
                    str4 = str;
                }
                String str5 = str4;
                if (aVar.f6399r != null || aVar.f6394m) {
                    boolean z2 = aVar.f6397p;
                    if (!z2 && !aVar.f6398q && !aVar.f6396o && aVar.f6389h) {
                        throw Utils.m9592j(aVar.f6383b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                    } else if (z2 && !aVar.f6387f) {
                        throw Utils.m9592j(aVar.f6383b, "Form-encoded method must contain at least one @Field.", new Object[0]);
                    } else if (!aVar.f6398q || aVar.f6388g) {
                        RequestFactory zVar = new RequestFactory(aVar);
                        Type genericReturnType = method.getGenericReturnType();
                        if (Utils.m9594h(genericReturnType)) {
                            throw Utils.m9592j(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
                        } else if (genericReturnType != Void.TYPE) {
                            boolean z3 = zVar.f6379k;
                            Annotation[] annotations = method.getAnnotations();
                            if (z3) {
                                Type type5 = ((ParameterizedType) method.getGenericParameterTypes()[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                                if (type5 instanceof WildcardType) {
                                    type5 = ((WildcardType) type5).getLowerBounds()[0];
                                }
                                if (Utils.m9596f(type5) != Response.class || !(type5 instanceof ParameterizedType)) {
                                    z = false;
                                } else {
                                    type5 = Utils.m9597e(0, (ParameterizedType) type5);
                                    z = true;
                                }
                                type = new Utils.C1176b(null, Call.class, type5);
                                if (!Utils.m9593i(annotations, SkipCallbackExecutor.class)) {
                                    Annotation[] annotationArr3 = new Annotation[annotations.length + 1];
                                    annotationArr3[0] = SkipCallbackExecutorImpl.f6264a;
                                    System.arraycopy(annotations, 0, annotationArr3, 1, annotations.length);
                                    annotations = annotationArr3;
                                }
                            } else {
                                type = method.getGenericReturnType();
                                z = false;
                            }
                            try {
                                CallAdapter<?, ?> a2 = b0Var.m9611a(type, annotations);
                                Type a3 = a2.mo9307a();
                                if (a3 == C2793i0.class) {
                                    StringBuilder T2 = outline.m3646T("'");
                                    T2.append(Utils.m9596f(a3).getName());
                                    T2.append("' is not a valid response body type. Did you mean ResponseBody?");
                                    throw Utils.m9592j(method, T2.toString(), new Object[0]);
                                } else if (a3 == Response.class) {
                                    throw Utils.m9592j(method, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                                } else if (!zVar.f6371c.equals(str5) || Void.class.equals(a3)) {
                                    try {
                                        Converter<AbstractC2797k0, T> e9 = b0Var.m9607e(a3, method.getAnnotations());
                                        AbstractC2791i.AbstractC2792a aVar3 = b0Var.f6244b;
                                        if (!z3) {
                                            return new HttpServiceMethod.C1187a(zVar, aVar3, e9, a2);
                                        }
                                        if (z) {
                                            return new HttpServiceMethod.C1189c(zVar, aVar3, e9, a2);
                                        }
                                        return new HttpServiceMethod.C1188b(zVar, aVar3, e9, a2, false);
                                    } catch (RuntimeException e10) {
                                        throw Utils.m9591k(method, e10, "Unable to create converter for %s", a3);
                                    }
                                } else {
                                    throw Utils.m9592j(method, "HEAD method must use Void as response type.", new Object[0]);
                                }
                            } catch (RuntimeException e11) {
                                throw Utils.m9591k(method, e11, "Unable to create call adapter for %s", type);
                            }
                        } else {
                            throw Utils.m9592j(method, "Service methods cannot return void.", new Object[0]);
                        }
                    } else {
                        throw Utils.m9592j(aVar.f6383b, "Multipart method must contain at least one @Part.", new Object[0]);
                    }
                } else {
                    throw Utils.m9592j(aVar.f6383b, "Missing either @%s URL or @Url parameter.", aVar.f6395n);
                }
            } else {
                throw Utils.m9592j(aVar.f6383b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
        }
        throw Utils.m9592j(aVar.f6383b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str3);
    }

    @Nullable
    /* renamed from: a */
    public abstract T mo9584a(Object[] objArr);
}
