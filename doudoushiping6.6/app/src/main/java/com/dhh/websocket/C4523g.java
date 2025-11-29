package com.dhh.websocket;

import okhttp3.AbstractC19983ag;
import okio.ByteString;

/* renamed from: com.dhh.websocket.g */
/* loaded from: classes2.dex */
public class C4523g {

    /* renamed from: a */
    private AbstractC19983ag f13176a;

    /* renamed from: b */
    private String f13177b;

    /* renamed from: c */
    private ByteString f13178c;

    /* renamed from: d */
    private boolean f13179d;

    /* renamed from: e */
    private boolean f13180e;

    private C4523g() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4523g(AbstractC19983ag agVar, boolean z) {
        this.f13176a = agVar;
        this.f13179d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4523g(AbstractC19983ag agVar, String str) {
        this.f13176a = agVar;
        this.f13177b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4523g(AbstractC19983ag agVar, ByteString byteString) {
        this.f13176a = agVar;
        this.f13178c = byteString;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C4523g m55480a() {
        C4523g gVar = new C4523g();
        gVar.f13180e = true;
        return gVar;
    }

    /* renamed from: b */
    public AbstractC19983ag m55476b() {
        return this.f13176a;
    }

    /* renamed from: a */
    public void m55478a(AbstractC19983ag agVar) {
        this.f13176a = agVar;
    }

    /* renamed from: c */
    public String m55475c() {
        return this.f13177b;
    }

    /* renamed from: a */
    public void m55479a(String str) {
        this.f13177b = str;
    }

    /* renamed from: d */
    public ByteString m55474d() {
        return this.f13178c;
    }

    /* renamed from: a */
    public void m55477a(ByteString byteString) {
        this.f13178c = byteString;
    }

    /* renamed from: e */
    public boolean m55473e() {
        return this.f13179d;
    }

    /* renamed from: f */
    public boolean m55472f() {
        return this.f13180e;
    }
}
