package com.mixpanel.android.java_websocket.p274b;

/* renamed from: com.mixpanel.android.java_websocket.b.d */
/* loaded from: classes3.dex */
public class C8294d extends C8297g implements AbstractC8292b {

    /* renamed from: a */
    private String f26585a = "*";

    @Override // com.mixpanel.android.java_websocket.p274b.AbstractC8292b
    /* renamed from: a */
    public void mo43237a(String str) throws IllegalArgumentException {
        if (str != null) {
            this.f26585a = str;
            return;
        }
        throw new IllegalArgumentException("http resource descriptor must not be null");
    }

    @Override // com.mixpanel.android.java_websocket.p274b.AbstractC8291a
    /* renamed from: a */
    public String mo43238a() {
        return this.f26585a;
    }
}
