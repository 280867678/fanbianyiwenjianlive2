package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.C5105g;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/* loaded from: classes3.dex */
public class TypeParser implements Serializable {
    private static final long serialVersionUID = 1;
    protected final TypeFactory _factory;

    public TypeParser(TypeFactory typeFactory) {
        this._factory = typeFactory;
    }

    public TypeParser withFactory(TypeFactory typeFactory) {
        return typeFactory == this._factory ? this : new TypeParser(typeFactory);
    }

    public JavaType parse(String str) throws IllegalArgumentException {
        C5085a aVar = new C5085a(str.trim());
        JavaType parseType = parseType(aVar);
        if (!aVar.hasMoreTokens()) {
            return parseType;
        }
        throw _problem(aVar, "Unexpected tokens after complete type");
    }

    protected JavaType parseType(C5085a aVar) throws IllegalArgumentException {
        if (aVar.hasMoreTokens()) {
            Class<?> findClass = findClass(aVar.nextToken(), aVar);
            if (aVar.hasMoreTokens()) {
                String nextToken = aVar.nextToken();
                if ("<".equals(nextToken)) {
                    return this._factory._fromClass(null, findClass, TypeBindings.create(findClass, parseTypes(aVar)));
                }
                aVar.m52856a(nextToken);
            }
            return this._factory._fromClass(null, findClass, TypeBindings.emptyBindings());
        }
        throw _problem(aVar, "Unexpected end-of-string");
    }

    protected List<JavaType> parseTypes(C5085a aVar) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        while (aVar.hasMoreTokens()) {
            arrayList.add(parseType(aVar));
            if (!aVar.hasMoreTokens()) {
                break;
            }
            String nextToken = aVar.nextToken();
            if (">".equals(nextToken)) {
                return arrayList;
            }
            if (!C16737c.f52602r.equals(nextToken)) {
                throw _problem(aVar, "Unexpected token '" + nextToken + "', expected ',' or '>')");
            }
        }
        throw _problem(aVar, "Unexpected end-of-string");
    }

    protected Class<?> findClass(String str, C5085a aVar) {
        try {
            return this._factory.findClass(str);
        } catch (Exception e) {
            C5105g.m52778b((Throwable) e);
            throw _problem(aVar, "Cannot locate class '" + str + "', problem: " + e.getMessage());
        }
    }

    protected IllegalArgumentException _problem(C5085a aVar, String str) {
        return new IllegalArgumentException(String.format("Failed to parse type '%s' (remaining: '%s'): %s", aVar.m52857a(), aVar.m52855b(), str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.type.TypeParser$a */
    /* loaded from: classes3.dex */
    public static final class C5085a extends StringTokenizer {

        /* renamed from: a */
        protected final String f15028a;

        /* renamed from: b */
        protected int f15029b;

        /* renamed from: c */
        protected String f15030c;

        public C5085a(String str) {
            super(str, "<,>", true);
            this.f15028a = str;
        }

        @Override // java.util.StringTokenizer
        public boolean hasMoreTokens() {
            return this.f15030c != null || super.hasMoreTokens();
        }

        @Override // java.util.StringTokenizer
        public String nextToken() {
            String str = this.f15030c;
            if (str != null) {
                this.f15030c = null;
                return str;
            }
            String nextToken = super.nextToken();
            this.f15029b += nextToken.length();
            return nextToken.trim();
        }

        /* renamed from: a */
        public void m52856a(String str) {
            this.f15030c = str;
        }

        /* renamed from: a */
        public String m52857a() {
            return this.f15028a;
        }

        /* renamed from: b */
        public String m52855b() {
            return this.f15028a.substring(this.f15029b);
        }
    }
}
