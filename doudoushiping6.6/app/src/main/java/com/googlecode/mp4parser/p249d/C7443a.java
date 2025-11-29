package com.googlecode.mp4parser.p249d;

/* renamed from: com.googlecode.mp4parser.d.a */
/* loaded from: classes4.dex */
public class C7443a {

    /* renamed from: a */
    private C7443a f24790a;

    /* renamed from: b */
    private C7443a f24791b;

    /* renamed from: c */
    private Object f24792c;

    /* renamed from: a */
    public void m45212a(String str, Object obj) {
        C7443a aVar;
        if (str.length() == 0) {
            this.f24792c = obj;
            return;
        }
        if (str.charAt(0) == '0') {
            if (this.f24790a == null) {
                this.f24790a = new C7443a();
            }
            aVar = this.f24790a;
        } else {
            if (this.f24791b == null) {
                this.f24791b = new C7443a();
            }
            aVar = this.f24791b;
        }
        aVar.m45212a(str.substring(1), obj);
    }

    /* renamed from: a */
    public C7443a m45213a(int i) {
        if (i == 0) {
            return this.f24790a;
        }
        return this.f24791b;
    }

    /* renamed from: a */
    public Object m45214a() {
        return this.f24792c;
    }
}
