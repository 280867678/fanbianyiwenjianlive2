package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.r50;
import com.google.android.exoplayer2.util.v50;
import com.google.android.exoplayer2.util.z50;
import com.google.android.exoplayer2.util.za0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public final class cb0 {
    public final boolean OooO;
    public final Method OooO00o;
    public final s50 OooO0O0;
    public final String OooO0OO;
    @Nullable
    public final String OooO0Oo;
    @Nullable
    public final u50 OooO0o;
    @Nullable
    public final r50 OooO0o0;
    public final boolean OooO0oO;
    public final boolean OooO0oo;
    public final za0<?>[] OooOO0;
    public final boolean OooOO0O;

    /* loaded from: classes6.dex */
    public static final class OooO00o {
        public static final Pattern OooOo = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
        public static final Pattern OooOoO0 = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
        public boolean OooO;
        public final eb0 OooO00o;
        public final Method OooO0O0;
        public final Annotation[] OooO0OO;
        public final Annotation[][] OooO0Oo;
        public boolean OooO0o;
        public final Type[] OooO0o0;
        public boolean OooO0oO;
        public boolean OooO0oo;
        public boolean OooOO0;
        public boolean OooOO0O;
        public boolean OooOO0o;
        @Nullable
        public String OooOOO;
        public boolean OooOOO0;
        public boolean OooOOOO;
        public boolean OooOOOo;
        @Nullable
        public String OooOOo;
        public boolean OooOOo0;
        @Nullable
        public r50 OooOOoo;
        @Nullable
        public Set<String> OooOo0;
        @Nullable
        public u50 OooOo00;
        @Nullable
        public za0<?>[] OooOo0O;
        public boolean OooOo0o;

        public OooO00o(eb0 eb0Var, Method method) {
            this.OooO00o = eb0Var;
            this.OooO0O0 = method;
            this.OooO0OO = method.getAnnotations();
            this.OooO0o0 = method.getGenericParameterTypes();
            this.OooO0Oo = method.getParameterAnnotations();
        }

        public static Class<?> OooO00o(Class<?> cls) {
            return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
        }

        public static Set<String> OooO0oo(String str) {
            Matcher matcher = OooOo.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        public final void OooO(int i, String str) {
            if (!OooOoO0.matcher(str).matches()) {
                throw ib0.OooOOOO(this.OooO0O0, i, "@Path parameter name must match %s. Found: %s", OooOo.pattern(), str);
            } else if (!this.OooOo0.contains(str)) {
                throw ib0.OooOOOO(this.OooO0O0, i, "URL \"%s\" does not contain \"{%s}\".", this.OooOOo, str);
            }
        }

        public cb0 OooO0O0() {
            for (Annotation annotation : this.OooO0OO) {
                OooO0o0(annotation);
            }
            if (this.OooOOO != null) {
                if (!this.OooOOOO) {
                    if (this.OooOOo0) {
                        throw ib0.OooOOO0(this.OooO0O0, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    } else if (this.OooOOOo) {
                        throw ib0.OooOOO0(this.OooO0O0, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                int length = this.OooO0Oo.length;
                this.OooOo0O = new za0[length];
                int i = length - 1;
                int i2 = 0;
                while (true) {
                    boolean z = true;
                    if (i2 >= length) {
                        break;
                    }
                    za0<?>[] za0VarArr = this.OooOo0O;
                    Type type = this.OooO0o0[i2];
                    Annotation[] annotationArr = this.OooO0Oo[i2];
                    if (i2 != i) {
                        z = false;
                    }
                    za0VarArr[i2] = OooO0o(i2, type, annotationArr, z);
                    i2++;
                }
                if (this.OooOOo == null && !this.OooOOO0) {
                    throw ib0.OooOOO0(this.OooO0O0, "Missing either @%s URL or @Url parameter.", this.OooOOO);
                } else if (!this.OooOOOo && !this.OooOOo0 && !this.OooOOOO && this.OooO0oo) {
                    throw ib0.OooOOO0(this.OooO0O0, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                } else if (this.OooOOOo && !this.OooO0o) {
                    throw ib0.OooOOO0(this.OooO0O0, "Form-encoded method must contain at least one @Field.", new Object[0]);
                } else if (!this.OooOOo0 || this.OooO0oO) {
                    return new cb0(this);
                } else {
                    throw ib0.OooOOO0(this.OooO0O0, "Multipart method must contain at least one @Part.", new Object[0]);
                }
            } else {
                throw ib0.OooOOO0(this.OooO0O0, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
        }

        public final r50 OooO0OO(String[] strArr) {
            r50.OooO00o oooO00o = new r50.OooO00o();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw ib0.OooOOO0(this.OooO0O0, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(substring)) {
                    try {
                        this.OooOo00 = u50.OooO0OO(trim);
                    } catch (IllegalArgumentException e) {
                        throw ib0.OooOOO(this.OooO0O0, e, "Malformed content type: %s", trim);
                    }
                } else {
                    oooO00o.OooO00o(substring, trim);
                }
            }
            return oooO00o.OooO0Oo();
        }

        public final void OooO0Oo(String str, String str2, boolean z) {
            String str3 = this.OooOOO;
            if (str3 == null) {
                this.OooOOO = str;
                this.OooOOOO = z;
                if (!str2.isEmpty()) {
                    int indexOf = str2.indexOf(63);
                    if (indexOf != -1 && indexOf < str2.length() - 1) {
                        String substring = str2.substring(indexOf + 1);
                        if (OooOo.matcher(substring).find()) {
                            throw ib0.OooOOO0(this.OooO0O0, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                        }
                    }
                    this.OooOOo = str2;
                    this.OooOo0 = OooO0oo(str2);
                    return;
                }
                return;
            }
            throw ib0.OooOOO0(this.OooO0O0, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }

        @Nullable
        public final za0<?> OooO0o(int i, Type type, @Nullable Annotation[] annotationArr, boolean z) {
            za0<?> za0Var;
            if (annotationArr != null) {
                za0Var = null;
                for (Annotation annotation : annotationArr) {
                    za0<?> OooO0oO = OooO0oO(i, type, annotationArr, annotation);
                    if (OooO0oO != null) {
                        if (za0Var == null) {
                            za0Var = OooO0oO;
                        } else {
                            throw ib0.OooOOOO(this.OooO0O0, i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                    }
                }
            } else {
                za0Var = null;
            }
            if (za0Var != null) {
                return za0Var;
            }
            if (z) {
                try {
                    if (ib0.OooO0oo(type) == AbstractC1476hu.class) {
                        this.OooOo0o = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw ib0.OooOOOO(this.OooO0O0, i, "No Retrofit annotation found.", new Object[0]);
        }

        public final void OooO0o0(Annotation annotation) {
            if (annotation instanceof yb0) {
                OooO0Oo("DELETE", ((yb0) annotation).value(), false);
            } else if (annotation instanceof cc0) {
                OooO0Oo("GET", ((cc0) annotation).value(), false);
            } else if (annotation instanceof dc0) {
                OooO0Oo("HEAD", ((dc0) annotation).value(), false);
            } else if (annotation instanceof ic0) {
                OooO0Oo("PATCH", ((ic0) annotation).value(), true);
            } else if (annotation instanceof jc0) {
                OooO0Oo("POST", ((jc0) annotation).value(), true);
            } else if (annotation instanceof kc0) {
                OooO0Oo("PUT", ((kc0) annotation).value(), true);
            } else if (annotation instanceof hc0) {
                OooO0Oo("OPTIONS", ((hc0) annotation).value(), false);
            } else if (annotation instanceof ec0) {
                ec0 ec0Var = (ec0) annotation;
                OooO0Oo(ec0Var.method(), ec0Var.path(), ec0Var.hasBody());
            } else if (annotation instanceof gc0) {
                String[] value = ((gc0) annotation).value();
                if (value.length != 0) {
                    this.OooOOoo = OooO0OO(value);
                    return;
                }
                throw ib0.OooOOO0(this.OooO0O0, "@Headers annotation is empty.", new Object[0]);
            } else if (!(annotation instanceof bc0)) {
            } else {
                if (!this.OooOOo0) {
                    this.OooOOOo = true;
                    return;
                }
                throw ib0.OooOOO0(this.OooO0O0, "Only one encoding annotation is allowed.", new Object[0]);
            }
        }

        @Nullable
        public final za0<?> OooO0oO(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof sc0) {
                OooOO0(i, type);
                if (this.OooOOO0) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "Multiple @Url method annotations found.", new Object[0]);
                } else if (this.OooO) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.OooOO0) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "A @Url parameter must not come after a @Query.", new Object[0]);
                } else if (this.OooOO0O) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.OooOO0o) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.OooOOo == null) {
                    this.OooOOO0 = true;
                    if (type == s50.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                        return new za0.Oooo0(this.OooO0O0, i);
                    }
                    throw ib0.OooOOOO(this.OooO0O0, i, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                } else {
                    throw ib0.OooOOOO(this.OooO0O0, i, "@Url cannot be used with @%s URL", this.OooOOO);
                }
            } else if (annotation instanceof nc0) {
                OooOO0(i, type);
                if (this.OooOO0) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "A @Path parameter must not come after a @Query.", new Object[0]);
                } else if (this.OooOO0O) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                } else if (this.OooOO0o) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                } else if (this.OooOOO0) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "@Path parameters may not be used with @Url.", new Object[0]);
                } else if (this.OooOOo != null) {
                    this.OooO = true;
                    nc0 nc0Var = (nc0) annotation;
                    String value = nc0Var.value();
                    OooO(i, value);
                    return new za0.OooOOO(this.OooO0O0, i, value, this.OooO00o.OooO(type, annotationArr), nc0Var.encoded());
                } else {
                    throw ib0.OooOOOO(this.OooO0O0, i, "@Path can only be used with relative url on @%s", this.OooOOO);
                }
            } else if (annotation instanceof oc0) {
                OooOO0(i, type);
                oc0 oc0Var = (oc0) annotation;
                String value2 = oc0Var.value();
                boolean encoded = oc0Var.encoded();
                Class<?> OooO0oo = ib0.OooO0oo(type);
                this.OooOO0 = true;
                if (Iterable.class.isAssignableFrom(OooO0oo)) {
                    if (type instanceof ParameterizedType) {
                        return new za0.OooOOOO(value2, this.OooO00o.OooO(ib0.OooO0oO(0, (ParameterizedType) type), annotationArr), encoded).OooO0OO();
                    }
                    Method method = this.OooO0O0;
                    throw ib0.OooOOOO(method, i, OooO0oo.getSimpleName() + " must include generic type (e.g., " + OooO0oo.getSimpleName() + "<String>)", new Object[0]);
                } else if (OooO0oo.isArray()) {
                    return new za0.OooOOOO(value2, this.OooO00o.OooO(OooO00o(OooO0oo.getComponentType()), annotationArr), encoded).OooO0O0();
                } else {
                    return new za0.OooOOOO(value2, this.OooO00o.OooO(type, annotationArr), encoded);
                }
            } else if (annotation instanceof qc0) {
                OooOO0(i, type);
                boolean encoded2 = ((qc0) annotation).encoded();
                Class<?> OooO0oo2 = ib0.OooO0oo(type);
                this.OooOO0O = true;
                if (Iterable.class.isAssignableFrom(OooO0oo2)) {
                    if (type instanceof ParameterizedType) {
                        return new za0.OooOo(this.OooO00o.OooO(ib0.OooO0oO(0, (ParameterizedType) type), annotationArr), encoded2).OooO0OO();
                    }
                    Method method2 = this.OooO0O0;
                    throw ib0.OooOOOO(method2, i, OooO0oo2.getSimpleName() + " must include generic type (e.g., " + OooO0oo2.getSimpleName() + "<String>)", new Object[0]);
                } else if (OooO0oo2.isArray()) {
                    return new za0.OooOo(this.OooO00o.OooO(OooO00o(OooO0oo2.getComponentType()), annotationArr), encoded2).OooO0O0();
                } else {
                    return new za0.OooOo(this.OooO00o.OooO(type, annotationArr), encoded2);
                }
            } else if (annotation instanceof pc0) {
                OooOO0(i, type);
                Class<?> OooO0oo3 = ib0.OooO0oo(type);
                this.OooOO0o = true;
                if (Map.class.isAssignableFrom(OooO0oo3)) {
                    Type OooO = ib0.OooO(type, OooO0oo3, Map.class);
                    if (OooO instanceof ParameterizedType) {
                        ParameterizedType parameterizedType = (ParameterizedType) OooO;
                        Type OooO0oO = ib0.OooO0oO(0, parameterizedType);
                        if (String.class == OooO0oO) {
                            return new za0.OooOo00(this.OooO0O0, i, this.OooO00o.OooO(ib0.OooO0oO(1, parameterizedType), annotationArr), ((pc0) annotation).encoded());
                        }
                        Method method3 = this.OooO0O0;
                        throw ib0.OooOOOO(method3, i, "@QueryMap keys must be of type String: " + OooO0oO, new Object[0]);
                    }
                    throw ib0.OooOOOO(this.OooO0O0, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                throw ib0.OooOOOO(this.OooO0O0, i, "@QueryMap parameter type must be Map.", new Object[0]);
            } else if (annotation instanceof fc0) {
                OooOO0(i, type);
                String value3 = ((fc0) annotation).value();
                Class<?> OooO0oo4 = ib0.OooO0oo(type);
                if (Iterable.class.isAssignableFrom(OooO0oo4)) {
                    if (type instanceof ParameterizedType) {
                        return new za0.OooOO0(value3, this.OooO00o.OooO(ib0.OooO0oO(0, (ParameterizedType) type), annotationArr)).OooO0OO();
                    }
                    Method method4 = this.OooO0O0;
                    throw ib0.OooOOOO(method4, i, OooO0oo4.getSimpleName() + " must include generic type (e.g., " + OooO0oo4.getSimpleName() + "<String>)", new Object[0]);
                } else if (OooO0oo4.isArray()) {
                    return new za0.OooOO0(value3, this.OooO00o.OooO(OooO00o(OooO0oo4.getComponentType()), annotationArr)).OooO0O0();
                } else {
                    return new za0.OooOO0(value3, this.OooO00o.OooO(type, annotationArr));
                }
            } else if (annotation instanceof zb0) {
                OooOO0(i, type);
                if (this.OooOOOo) {
                    zb0 zb0Var = (zb0) annotation;
                    String value4 = zb0Var.value();
                    boolean encoded3 = zb0Var.encoded();
                    this.OooO0o = true;
                    Class<?> OooO0oo5 = ib0.OooO0oo(type);
                    if (Iterable.class.isAssignableFrom(OooO0oo5)) {
                        if (type instanceof ParameterizedType) {
                            return new za0.OooO0o(value4, this.OooO00o.OooO(ib0.OooO0oO(0, (ParameterizedType) type), annotationArr), encoded3).OooO0OO();
                        }
                        Method method5 = this.OooO0O0;
                        throw ib0.OooOOOO(method5, i, OooO0oo5.getSimpleName() + " must include generic type (e.g., " + OooO0oo5.getSimpleName() + "<String>)", new Object[0]);
                    } else if (OooO0oo5.isArray()) {
                        return new za0.OooO0o(value4, this.OooO00o.OooO(OooO00o(OooO0oo5.getComponentType()), annotationArr), encoded3).OooO0O0();
                    } else {
                        return new za0.OooO0o(value4, this.OooO00o.OooO(type, annotationArr), encoded3);
                    }
                } else {
                    throw ib0.OooOOOO(this.OooO0O0, i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
            } else if (annotation instanceof ac0) {
                OooOO0(i, type);
                if (this.OooOOOo) {
                    Class<?> OooO0oo6 = ib0.OooO0oo(type);
                    if (Map.class.isAssignableFrom(OooO0oo6)) {
                        Type OooO2 = ib0.OooO(type, OooO0oo6, Map.class);
                        if (OooO2 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType2 = (ParameterizedType) OooO2;
                            Type OooO0oO2 = ib0.OooO0oO(0, parameterizedType2);
                            if (String.class == OooO0oO2) {
                                ra0 OooO3 = this.OooO00o.OooO(ib0.OooO0oO(1, parameterizedType2), annotationArr);
                                this.OooO0o = true;
                                return new za0.OooO(this.OooO0O0, i, OooO3, ((ac0) annotation).encoded());
                            }
                            Method method6 = this.OooO0O0;
                            throw ib0.OooOOOO(method6, i, "@FieldMap keys must be of type String: " + OooO0oO2, new Object[0]);
                        }
                        throw ib0.OooOOOO(this.OooO0O0, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw ib0.OooOOOO(this.OooO0O0, i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                throw ib0.OooOOOO(this.OooO0O0, i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
            } else if (annotation instanceof lc0) {
                OooOO0(i, type);
                if (this.OooOOo0) {
                    lc0 lc0Var = (lc0) annotation;
                    this.OooO0oO = true;
                    String value5 = lc0Var.value();
                    Class<?> OooO0oo7 = ib0.OooO0oo(type);
                    if (!value5.isEmpty()) {
                        r50 OooO0oO3 = r50.OooO0oO("Content-Disposition", "form-data; name=\"" + value5 + "\"", "Content-Transfer-Encoding", lc0Var.encoding());
                        if (Iterable.class.isAssignableFrom(OooO0oo7)) {
                            if (type instanceof ParameterizedType) {
                                Type OooO0oO4 = ib0.OooO0oO(0, (ParameterizedType) type);
                                if (!v50.OooO0O0.class.isAssignableFrom(ib0.OooO0oo(OooO0oO4))) {
                                    return new za0.OooOO0O(this.OooO0O0, i, OooO0oO3, this.OooO00o.OooO0oO(OooO0oO4, annotationArr, this.OooO0OO)).OooO0OO();
                                }
                                throw ib0.OooOOOO(this.OooO0O0, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                            }
                            Method method7 = this.OooO0O0;
                            throw ib0.OooOOOO(method7, i, OooO0oo7.getSimpleName() + " must include generic type (e.g., " + OooO0oo7.getSimpleName() + "<String>)", new Object[0]);
                        } else if (OooO0oo7.isArray()) {
                            Class<?> OooO00o = OooO00o(OooO0oo7.getComponentType());
                            if (!v50.OooO0O0.class.isAssignableFrom(OooO00o)) {
                                return new za0.OooOO0O(this.OooO0O0, i, OooO0oO3, this.OooO00o.OooO0oO(OooO00o, annotationArr, this.OooO0OO)).OooO0O0();
                            }
                            throw ib0.OooOOOO(this.OooO0O0, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        } else if (!v50.OooO0O0.class.isAssignableFrom(OooO0oo7)) {
                            return new za0.OooOO0O(this.OooO0O0, i, OooO0oO3, this.OooO00o.OooO0oO(type, annotationArr, this.OooO0OO));
                        } else {
                            throw ib0.OooOOOO(this.OooO0O0, i, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                    } else if (Iterable.class.isAssignableFrom(OooO0oo7)) {
                        if (!(type instanceof ParameterizedType)) {
                            Method method8 = this.OooO0O0;
                            throw ib0.OooOOOO(method8, i, OooO0oo7.getSimpleName() + " must include generic type (e.g., " + OooO0oo7.getSimpleName() + "<String>)", new Object[0]);
                        } else if (v50.OooO0O0.class.isAssignableFrom(ib0.OooO0oo(ib0.OooO0oO(0, (ParameterizedType) type)))) {
                            return za0.Oooo000.OooO00o.OooO0OO();
                        } else {
                            throw ib0.OooOOOO(this.OooO0O0, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                    } else if (OooO0oo7.isArray()) {
                        if (v50.OooO0O0.class.isAssignableFrom(OooO0oo7.getComponentType())) {
                            return za0.Oooo000.OooO00o.OooO0O0();
                        }
                        throw ib0.OooOOOO(this.OooO0O0, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    } else if (v50.OooO0O0.class.isAssignableFrom(OooO0oo7)) {
                        return za0.Oooo000.OooO00o;
                    } else {
                        throw ib0.OooOOOO(this.OooO0O0, i, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                } else {
                    throw ib0.OooOOOO(this.OooO0O0, i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
            } else if (annotation instanceof mc0) {
                OooOO0(i, type);
                if (this.OooOOo0) {
                    this.OooO0oO = true;
                    Class<?> OooO0oo8 = ib0.OooO0oo(type);
                    if (Map.class.isAssignableFrom(OooO0oo8)) {
                        Type OooO4 = ib0.OooO(type, OooO0oo8, Map.class);
                        if (OooO4 instanceof ParameterizedType) {
                            ParameterizedType parameterizedType3 = (ParameterizedType) OooO4;
                            Type OooO0oO5 = ib0.OooO0oO(0, parameterizedType3);
                            if (String.class == OooO0oO5) {
                                Type OooO0oO6 = ib0.OooO0oO(1, parameterizedType3);
                                if (!v50.OooO0O0.class.isAssignableFrom(ib0.OooO0oo(OooO0oO6))) {
                                    return new za0.OooOOO0(this.OooO0O0, i, this.OooO00o.OooO0oO(OooO0oO6, annotationArr, this.OooO0OO), ((mc0) annotation).encoding());
                                }
                                throw ib0.OooOOOO(this.OooO0O0, i, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                            }
                            Method method9 = this.OooO0O0;
                            throw ib0.OooOOOO(method9, i, "@PartMap keys must be of type String: " + OooO0oO5, new Object[0]);
                        }
                        throw ib0.OooOOOO(this.OooO0O0, i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                    }
                    throw ib0.OooOOOO(this.OooO0O0, i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                throw ib0.OooOOOO(this.OooO0O0, i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
            } else if (!(annotation instanceof xb0)) {
                return null;
            } else {
                OooOO0(i, type);
                if (this.OooOOOo || this.OooOOo0) {
                    throw ib0.OooOOOO(this.OooO0O0, i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                } else if (!this.OooO0oo) {
                    try {
                        ra0 OooO0oO7 = this.OooO00o.OooO0oO(type, annotationArr, this.OooO0OO);
                        this.OooO0oo = true;
                        return new za0.OooO0OO(this.OooO0O0, i, OooO0oO7);
                    } catch (RuntimeException e) {
                        throw ib0.OooOOOo(this.OooO0O0, e, i, "Unable to create @Body converter for %s", type);
                    }
                } else {
                    throw ib0.OooOOOO(this.OooO0O0, i, "Multiple @Body method annotations found.", new Object[0]);
                }
            }
        }

        public final void OooOO0(int i, Type type) {
            if (ib0.OooOO0(type)) {
                throw ib0.OooOOOO(this.OooO0O0, i, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }
    }

    public cb0(OooO00o oooO00o) {
        this.OooO00o = oooO00o.OooO0O0;
        this.OooO0O0 = oooO00o.OooO00o.OooO0OO;
        this.OooO0OO = oooO00o.OooOOO;
        this.OooO0Oo = oooO00o.OooOOo;
        this.OooO0o0 = oooO00o.OooOOoo;
        this.OooO0o = oooO00o.OooOo00;
        this.OooO0oO = oooO00o.OooOOOO;
        this.OooO0oo = oooO00o.OooOOOo;
        this.OooO = oooO00o.OooOOo0;
        this.OooOO0 = oooO00o.OooOo0O;
        this.OooOO0O = oooO00o.OooOo0o;
    }

    public static cb0 OooO0O0(eb0 eb0Var, Method method) {
        return new OooO00o(eb0Var, method).OooO0O0();
    }

    public z50 OooO00o(Object[] objArr) throws IOException {
        za0<?>[] za0VarArr = this.OooOO0;
        int length = objArr.length;
        if (length == za0VarArr.length) {
            bb0 bb0Var = new bb0(this.OooO0OO, this.OooO0O0, this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO0oO, this.OooO0oo, this.OooO);
            if (this.OooOO0O) {
                length--;
            }
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(objArr[i]);
                za0VarArr[i].OooO00o(bb0Var, objArr[i]);
            }
            z50.OooO00o OooO = bb0Var.OooO();
            OooO.OooO0oo(va0.class, new va0(this.OooO00o, arrayList));
            return OooO.OooO0O0();
        }
        throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + za0VarArr.length + ")");
    }
}
