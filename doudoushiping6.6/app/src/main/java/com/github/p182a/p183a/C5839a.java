package com.github.p182a.p183a;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: com.github.a.a.a */
/* loaded from: classes4.dex */
public class C5839a {

    /* renamed from: a */
    private String f16878a;

    /* renamed from: b */
    private String[] f16879b;

    public C5839a(String str, String... strArr) {
        this.f16878a = str;
        this.f16879b = strArr;
    }

    /* renamed from: a */
    public String m51433a() {
        return this.f16878a;
    }

    /* renamed from: b */
    public String[] m51432b() {
        return this.f16879b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5839a)) {
            return false;
        }
        C5839a aVar = (C5839a) obj;
        return Objects.equals(this.f16878a, aVar.f16878a) && Arrays.equals(this.f16879b, aVar.f16879b);
    }

    public int hashCode() {
        return (this.f16878a.hashCode() * 47) + Arrays.hashCode(this.f16879b);
    }
}
