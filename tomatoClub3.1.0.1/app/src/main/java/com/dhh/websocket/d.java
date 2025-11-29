package com.dhh.websocket;

import okhttp3.WebSocket;
import okio.ByteString;

/* compiled from: WebSocketInfo.java */
/* loaded from: classes.dex */
public class d {
    private WebSocket a;
    private String b;
    private ByteString c;
    private boolean d;
    private boolean e;

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d f() {
        d dVar = new d();
        dVar.e = true;
        return dVar;
    }

    public ByteString a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public WebSocket c() {
        return this.a;
    }

    public boolean d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(WebSocket webSocket, boolean z) {
        this.a = webSocket;
        this.d = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(WebSocket webSocket, String str) {
        this.a = webSocket;
        this.b = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(WebSocket webSocket, ByteString byteString) {
        this.a = webSocket;
        this.c = byteString;
    }
}
