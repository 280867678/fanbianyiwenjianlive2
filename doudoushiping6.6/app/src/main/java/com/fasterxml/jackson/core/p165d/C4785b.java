package com.fasterxml.jackson.core.p165d;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import java.util.HashSet;

/* renamed from: com.fasterxml.jackson.core.d.b */
/* loaded from: classes3.dex */
public class C4785b {

    /* renamed from: a */
    protected final Object f14148a;

    /* renamed from: b */
    protected String f14149b;

    /* renamed from: c */
    protected String f14150c;

    /* renamed from: d */
    protected HashSet<String> f14151d;

    private C4785b(Object obj) {
        this.f14148a = obj;
    }

    /* renamed from: a */
    public static C4785b m54546a(JsonParser jsonParser) {
        return new C4785b(jsonParser);
    }

    /* renamed from: a */
    public static C4785b m54547a(JsonGenerator jsonGenerator) {
        return new C4785b(jsonGenerator);
    }

    /* renamed from: a */
    public C4785b m54548a() {
        return new C4785b(this.f14148a);
    }

    /* renamed from: b */
    public void m54544b() {
        this.f14149b = null;
        this.f14150c = null;
        this.f14151d = null;
    }

    /* renamed from: c */
    public JsonLocation m54543c() {
        Object obj = this.f14148a;
        if (obj instanceof JsonParser) {
            return ((JsonParser) obj).mo52549k();
        }
        return null;
    }

    /* renamed from: d */
    public Object m54542d() {
        return this.f14148a;
    }

    /* renamed from: a */
    public boolean m54545a(String str) throws JsonParseException {
        String str2 = this.f14149b;
        if (str2 == null) {
            this.f14149b = str;
            return false;
        } else if (str.equals(str2)) {
            return true;
        } else {
            String str3 = this.f14150c;
            if (str3 == null) {
                this.f14150c = str;
                return false;
            } else if (str.equals(str3)) {
                return true;
            } else {
                if (this.f14151d == null) {
                    this.f14151d = new HashSet<>(16);
                    this.f14151d.add(this.f14149b);
                    this.f14151d.add(this.f14150c);
                }
                return !this.f14151d.add(str);
            }
        }
    }
}
