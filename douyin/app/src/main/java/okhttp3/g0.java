package okhttp3;

import javax.annotation.Nullable;
import okio.ByteString;

/* compiled from: WebSocket.java */
/* loaded from: classes2.dex */
public interface g0 {

    /* compiled from: WebSocket.java */
    /* loaded from: classes2.dex */
    public interface a {
        g0 a(b0 b0Var, h0 h0Var);
    }

    long a();

    boolean a(int i, @Nullable String str);

    boolean a(String str);

    boolean a(ByteString byteString);

    void cancel();

    b0 x();
}
