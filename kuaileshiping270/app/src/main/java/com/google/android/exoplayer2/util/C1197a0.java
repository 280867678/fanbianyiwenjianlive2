package com.google.android.exoplayer2.util;

import android.net.ParseException;
import com.google.gson.JsonParseException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;

/* renamed from: com.google.android.exoplayer2.util.a0 */
/* loaded from: classes3.dex */
public final class C1197a0 {
    public static final C1197a0 OooO00o = new C1197a0();

    public final C2057y OooO00o(Throwable th) {
        if (th == null) {
            return new C2057y(EnumC2094z.UNKNOWN);
        }
        if (th instanceof ta0) {
            return new C2057y(EnumC2094z.NETWORK_ERROR);
        }
        if ((th instanceof JsonParseException) || (th instanceof JSONException) || (th instanceof ParseException)) {
            return new C2057y(EnumC2094z.PARSE_ERROR);
        }
        if (th instanceof ConnectException) {
            return new C2057y(EnumC2094z.NETWORK_ERROR);
        }
        if (th instanceof SSLException) {
            return new C2057y(EnumC2094z.SSL_ERROR);
        }
        if (th instanceof ConnectTimeoutException) {
            return new C2057y(EnumC2094z.TIMEOUT_ERROR);
        }
        if (th instanceof SocketTimeoutException) {
            return new C2057y(EnumC2094z.TIMEOUT_ERROR);
        }
        if (th instanceof UnknownHostException) {
            return new C2057y(EnumC2094z.TIMEOUT_ERROR);
        }
        return th instanceof C2057y ? (C2057y) th : new C2057y(EnumC2094z.UNKNOWN);
    }
}
