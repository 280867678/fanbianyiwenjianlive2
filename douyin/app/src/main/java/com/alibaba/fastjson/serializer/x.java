package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.a;
import com.alibaba.fastjson.h.b;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;

/* compiled from: SerializeConfig.java */
/* loaded from: classes.dex */
public class x {

    /* renamed from: d  reason: collision with root package name */
    public static final x f3019d = new x();

    /* renamed from: c  reason: collision with root package name */
    public PropertyNamingStrategy f3022c;

    /* renamed from: b  reason: collision with root package name */
    protected String f3021b = a.DEFAULT_TYPE_KEY;

    /* renamed from: a  reason: collision with root package name */
    private final b<t> f3020a = new b<>(1024);

    public x() {
        this.f3020a.a(Boolean.class, f.f2998a);
        this.f3020a.a(Character.class, q.f3012a);
        this.f3020a.a(Byte.class, k.f3003a);
        this.f3020a.a(Short.class, k.f3003a);
        this.f3020a.a(Integer.class, k.f3003a);
        this.f3020a.a(Long.class, k.f3003a);
        this.f3020a.a(Float.class, s.f3013b);
        this.f3020a.a(Double.class, s.f3013b);
        this.f3020a.a(Number.class, s.f3013b);
        this.f3020a.a(BigDecimal.class, e.f2997a);
        this.f3020a.a(BigInteger.class, e.f2997a);
        this.f3020a.a(String.class, b0.f2991a);
        this.f3020a.a(Object[].class, b.f2990a);
        this.f3020a.a(Class.class, q.f3012a);
        this.f3020a.a(SimpleDateFormat.class, q.f3012a);
        this.f3020a.a(Locale.class, q.f3012a);
        this.f3020a.a(Currency.class, q.f3012a);
        this.f3020a.a(TimeZone.class, q.f3012a);
        this.f3020a.a(UUID.class, q.f3012a);
        this.f3020a.a(URI.class, q.f3012a);
        this.f3020a.a(URL.class, q.f3012a);
        this.f3020a.a(Pattern.class, q.f3012a);
        this.f3020a.a(Charset.class, q.f3012a);
    }

    public static final x b() {
        return f3019d;
    }

    public t a(Class<?> cls, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        t a2 = this.f3020a.a(cls);
        if (a2 != null) {
            return a2;
        }
        n nVar = new n(cls, i, null, z, z2, z3, z4, this.f3022c);
        this.f3020a.a(cls, nVar);
        return nVar;
    }

    public t b(Class<?> cls) {
        return a(cls, cls.getModifiers(), false, true, true, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alibaba.fastjson.serializer.t a(java.lang.Class<?> r9) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.x.a(java.lang.Class):com.alibaba.fastjson.serializer.t");
    }

    public boolean a(Type type, t tVar) {
        return this.f3020a.a(type, tVar);
    }

    public String a() {
        return this.f3021b;
    }

    public void a(String str) {
        this.f3021b = str;
    }
}
