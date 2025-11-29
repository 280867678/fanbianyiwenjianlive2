package org.java_websocket.p584c;

/* renamed from: org.java_websocket.c.d */
/* loaded from: classes.dex */
public class C21143d extends C21146g implements AbstractC21141b {

    /* renamed from: a */
    private String f65635a = "*";

    @Override // org.java_websocket.p584c.AbstractC21141b
    /* renamed from: a */
    public void mo2767a(String str) throws IllegalArgumentException {
        if (str != null) {
            this.f65635a = str;
            return;
        }
        throw new IllegalArgumentException("http resource descriptor must not be null");
    }

    @Override // org.java_websocket.p584c.AbstractC21140a
    /* renamed from: a */
    public String mo2768a() {
        return this.f65635a;
    }
}
