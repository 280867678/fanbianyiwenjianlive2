package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.C5127v;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.ser.impl.c */
/* loaded from: classes2.dex */
public final class C5069c {

    /* renamed from: a */
    private final C5070a[] f14970a;

    /* renamed from: b */
    private final int f14971b;

    /* renamed from: c */
    private final int f14972c;

    /* renamed from: a */
    private static final int m52933a(int i) {
        int i2 = 8;
        while (i2 < (i <= 64 ? i + i : i + (i >> 2))) {
            i2 += i2;
        }
        return i2;
    }

    public C5069c(Map<C5127v, AbstractC4926g<Object>> map) {
        int a = m52933a(map.size());
        this.f14971b = a;
        this.f14972c = a - 1;
        C5070a[] aVarArr = new C5070a[a];
        for (Map.Entry<C5127v, AbstractC4926g<Object>> entry : map.entrySet()) {
            C5127v key = entry.getKey();
            int hashCode = key.hashCode() & this.f14972c;
            aVarArr[hashCode] = new C5070a(aVarArr[hashCode], key, entry.getValue());
        }
        this.f14970a = aVarArr;
    }

    /* renamed from: a */
    public static C5069c m52930a(HashMap<C5127v, AbstractC4926g<Object>> hashMap) {
        return new C5069c(hashMap);
    }

    /* renamed from: a */
    public int m52934a() {
        return this.f14971b;
    }

    /* renamed from: a */
    public AbstractC4926g<Object> m52932a(JavaType javaType) {
        C5070a aVar = this.f14970a[C5127v.m52512b(javaType) & this.f14972c];
        if (aVar == null) {
            return null;
        }
        if (aVar.m52927a(javaType)) {
            return aVar.f14973a;
        }
        do {
            aVar = aVar.f14974b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.m52927a(javaType));
        return aVar.f14973a;
    }

    /* renamed from: a */
    public AbstractC4926g<Object> m52931a(Class<?> cls) {
        C5070a aVar = this.f14970a[C5127v.m52511b(cls) & this.f14972c];
        if (aVar == null) {
            return null;
        }
        if (aVar.m52926a(cls)) {
            return aVar.f14973a;
        }
        do {
            aVar = aVar.f14974b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.m52926a(cls));
        return aVar.f14973a;
    }

    /* renamed from: b */
    public AbstractC4926g<Object> m52929b(JavaType javaType) {
        C5070a aVar = this.f14970a[C5127v.m52515a(javaType) & this.f14972c];
        if (aVar == null) {
            return null;
        }
        if (aVar.m52925b(javaType)) {
            return aVar.f14973a;
        }
        do {
            aVar = aVar.f14974b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.m52925b(javaType));
        return aVar.f14973a;
    }

    /* renamed from: b */
    public AbstractC4926g<Object> m52928b(Class<?> cls) {
        C5070a aVar = this.f14970a[C5127v.m52514a(cls) & this.f14972c];
        if (aVar == null) {
            return null;
        }
        if (aVar.m52924b(cls)) {
            return aVar.f14973a;
        }
        do {
            aVar = aVar.f14974b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.m52924b(cls));
        return aVar.f14973a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.databind.ser.impl.c$a */
    /* loaded from: classes3.dex */
    public static final class C5070a {

        /* renamed from: a */
        public final AbstractC4926g<Object> f14973a;

        /* renamed from: b */
        public final C5070a f14974b;

        /* renamed from: c */
        protected final Class<?> f14975c;

        /* renamed from: d */
        protected final JavaType f14976d;

        /* renamed from: e */
        protected final boolean f14977e;

        public C5070a(C5070a aVar, C5127v vVar, AbstractC4926g<Object> gVar) {
            this.f14974b = aVar;
            this.f14973a = gVar;
            this.f14977e = vVar.m52516a();
            this.f14975c = vVar.m52513b();
            this.f14976d = vVar.m52510c();
        }

        /* renamed from: a */
        public boolean m52926a(Class<?> cls) {
            return this.f14975c == cls && this.f14977e;
        }

        /* renamed from: b */
        public boolean m52924b(Class<?> cls) {
            return this.f14975c == cls && !this.f14977e;
        }

        /* renamed from: a */
        public boolean m52927a(JavaType javaType) {
            return this.f14977e && javaType.equals(this.f14976d);
        }

        /* renamed from: b */
        public boolean m52925b(JavaType javaType) {
            return !this.f14977e && javaType.equals(this.f14976d);
        }
    }
}
