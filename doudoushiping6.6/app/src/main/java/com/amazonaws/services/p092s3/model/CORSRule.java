package com.amazonaws.services.p092s3.model;

import java.util.Arrays;
import java.util.List;

/* renamed from: com.amazonaws.services.s3.model.CORSRule */
/* loaded from: classes2.dex */
public class CORSRule {

    /* renamed from: a */
    private String f8597a;

    /* renamed from: b */
    private List<AllowedMethods> f8598b;

    /* renamed from: c */
    private List<String> f8599c;

    /* renamed from: d */
    private int f8600d;

    /* renamed from: e */
    private List<String> f8601e;

    /* renamed from: f */
    private List<String> f8602f;

    /* renamed from: a */
    public void m62954a(String str) {
        this.f8597a = str;
    }

    /* renamed from: a */
    public String m62956a() {
        return this.f8597a;
    }

    /* renamed from: b */
    public CORSRule m62948b(String str) {
        this.f8597a = str;
        return this;
    }

    /* renamed from: a */
    public void m62953a(List<AllowedMethods> list) {
        this.f8598b = list;
    }

    /* renamed from: a */
    public void m62952a(AllowedMethods... allowedMethodsArr) {
        this.f8598b = Arrays.asList(allowedMethodsArr);
    }

    /* renamed from: b */
    public List<AllowedMethods> m62950b() {
        return this.f8598b;
    }

    /* renamed from: b */
    public CORSRule m62947b(List<AllowedMethods> list) {
        this.f8598b = list;
        return this;
    }

    /* renamed from: c */
    public void m62944c(List<String> list) {
        this.f8599c = list;
    }

    /* renamed from: a */
    public void m62951a(String... strArr) {
        this.f8599c = Arrays.asList(strArr);
    }

    /* renamed from: c */
    public List<String> m62945c() {
        return this.f8599c;
    }

    /* renamed from: d */
    public CORSRule m62941d(List<String> list) {
        this.f8599c = list;
        return this;
    }

    /* renamed from: a */
    public void m62955a(int i) {
        this.f8600d = i;
    }

    /* renamed from: d */
    public int m62942d() {
        return this.f8600d;
    }

    /* renamed from: b */
    public CORSRule m62949b(int i) {
        this.f8600d = i;
        return this;
    }

    /* renamed from: e */
    public void m62939e(List<String> list) {
        this.f8601e = list;
    }

    /* renamed from: b */
    public void m62946b(String... strArr) {
        this.f8601e = Arrays.asList(strArr);
    }

    /* renamed from: e */
    public List<String> m62940e() {
        return this.f8601e;
    }

    /* renamed from: f */
    public CORSRule m62937f(List<String> list) {
        this.f8601e = list;
        return this;
    }

    /* renamed from: g */
    public void m62936g(List<String> list) {
        this.f8602f = list;
    }

    /* renamed from: c */
    public void m62943c(String... strArr) {
        this.f8602f = Arrays.asList(strArr);
    }

    /* renamed from: f */
    public List<String> m62938f() {
        return this.f8602f;
    }

    /* renamed from: h */
    public CORSRule m62935h(List<String> list) {
        this.f8602f = list;
        return this;
    }

    /* renamed from: com.amazonaws.services.s3.model.CORSRule$AllowedMethods */
    /* loaded from: classes2.dex */
    public enum AllowedMethods {
        GET("GET"),
        PUT("PUT"),
        HEAD("HEAD"),
        POST("POST"),
        DELETE("DELETE");
        
        private final String AllowedMethod;

        AllowedMethods(String str) {
            this.AllowedMethod = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.AllowedMethod;
        }

        public static AllowedMethods fromValue(String str) throws IllegalArgumentException {
            AllowedMethods[] values;
            for (AllowedMethods allowedMethods : values()) {
                String allowedMethods2 = allowedMethods.toString();
                if (allowedMethods2 == null && str == null) {
                    return allowedMethods;
                }
                if (allowedMethods2 != null && allowedMethods2.equals(str)) {
                    return allowedMethods;
                }
            }
            throw new IllegalArgumentException("Cannot create enum from " + str + " value!");
        }
    }
}
