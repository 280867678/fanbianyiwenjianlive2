package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.PushMessageHandler;
import java.util.List;

/* renamed from: com.xiaomi.mipush.sdk.n */
/* loaded from: classes2.dex */
public class C6278n implements PushMessageHandler.AbstractC6215a {

    /* renamed from: a */
    private String f23923a;

    /* renamed from: b */
    private long f23924b;

    /* renamed from: c */
    private String f23925c;

    /* renamed from: d */
    private List<String> f23926d;

    /* renamed from: e */
    private String f23927e;

    /* renamed from: a */
    public String m2790a() {
        return this.f23923a;
    }

    /* renamed from: a */
    public void m2789a(long j) {
        this.f23924b = j;
    }

    /* renamed from: a */
    public void m2788a(String str) {
        this.f23923a = str;
    }

    /* renamed from: a */
    public void m2787a(List<String> list) {
        this.f23926d = list;
    }

    /* renamed from: b */
    public List<String> m2786b() {
        return this.f23926d;
    }

    /* renamed from: b */
    public void m2785b(String str) {
        this.f23925c = str;
    }

    /* renamed from: c */
    public long m2784c() {
        return this.f23924b;
    }

    /* renamed from: c */
    public void m2783c(String str) {
        this.f23927e = str;
    }

    /* renamed from: d */
    public String m2782d() {
        return this.f23925c;
    }

    /* renamed from: e */
    public String m2781e() {
        return this.f23927e;
    }

    public String toString() {
        return "command={" + this.f23923a + "}, resultCode={" + this.f23924b + "}, reason={" + this.f23925c + "}, category={" + this.f23927e + "}, commandArguments={" + this.f23926d + "}";
    }
}
