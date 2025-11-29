package okhttp3;

import javax.annotation.Nullable;
import okio.ByteString;

/* renamed from: okhttp3.ag */
/* loaded from: classes2.dex */
public interface WebSocket {

    /* compiled from: WebSocket.java */
    /* renamed from: okhttp3.ag$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6419a {
        /* renamed from: a */
        WebSocket mo907a(C6410ab abVar, WebSocketListener ahVar);
    }

    /* renamed from: a */
    C6410ab mo1238a();

    /* renamed from: a */
    boolean mo1237a(int i, @Nullable String str);

    /* renamed from: a */
    boolean mo1233a(String str);

    /* renamed from: a */
    boolean mo1229a(ByteString byteString);

    /* renamed from: b */
    long mo1227b();

    /* renamed from: c */
    void mo1226c();
}
