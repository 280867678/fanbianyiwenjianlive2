package com.xiaomi.push;

import com.xiaomi.mipush.sdk.C16737c;
import java.net.UnknownHostException;

/* renamed from: com.xiaomi.push.gc */
/* loaded from: classes5.dex */
final class C16982gc {

    /* renamed from: com.xiaomi.push.gc$a */
    /* loaded from: classes5.dex */
    static class C16983a {

        /* renamed from: a */
        EnumC16944ew f53458a;

        /* renamed from: b */
        String f53459b;

        C16983a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C16983a m20443a(Exception exc) {
        m20439e(exc);
        boolean z = exc instanceof C16973fw;
        Exception exc2 = exc;
        if (z) {
            C16973fw fwVar = (C16973fw) exc;
            exc2 = exc;
            if (fwVar.m20480a() != null) {
                exc2 = fwVar.m20480a();
            }
        }
        C16983a aVar = new C16983a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        String str = exc2.getClass().getSimpleName() + C16737c.f52579I + message;
        int a = C16939er.m20632a(exc2);
        if (a != 0) {
            aVar.f53458a = EnumC16944ew.m20629a(EnumC16944ew.GSLB_REQUEST_SUCCESS.m20630a() + a);
        }
        if (aVar.f53458a == null) {
            aVar.f53458a = EnumC16944ew.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.f53458a == EnumC16944ew.GSLB_TCP_ERR_OTHER) {
            aVar.f53459b = str;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C16983a m20442b(Exception exc) {
        EnumC16944ew ewVar;
        Throwable cause;
        m20439e(exc);
        boolean z = exc instanceof C16973fw;
        Exception exc2 = exc;
        if (z) {
            C16973fw fwVar = (C16973fw) exc;
            exc2 = exc;
            if (fwVar.m20480a() != null) {
                exc2 = fwVar.m20480a();
            }
        }
        C16983a aVar = new C16983a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a = C16939er.m20632a(exc2);
        String str = exc2.getClass().getSimpleName() + C16737c.f52579I + message;
        if (a != 0) {
            aVar.f53458a = EnumC16944ew.m20629a(EnumC16944ew.CONN_SUCCESS.m20630a() + a);
            if (aVar.f53458a == EnumC16944ew.CONN_BOSH_ERR && (cause = exc2.getCause()) != null && (cause instanceof UnknownHostException)) {
                ewVar = EnumC16944ew.CONN_BOSH_UNKNOWNHOST;
            }
            if (aVar.f53458a != EnumC16944ew.CONN_TCP_ERR_OTHER || aVar.f53458a == EnumC16944ew.CONN_XMPP_ERR || aVar.f53458a == EnumC16944ew.CONN_BOSH_ERR) {
                aVar.f53459b = str;
            }
            return aVar;
        }
        ewVar = EnumC16944ew.CONN_XMPP_ERR;
        aVar.f53458a = ewVar;
        if (aVar.f53458a != EnumC16944ew.CONN_TCP_ERR_OTHER) {
        }
        aVar.f53459b = str;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C16983a m20441c(Exception exc) {
        EnumC16944ew ewVar;
        m20439e(exc);
        boolean z = exc instanceof C16973fw;
        Exception exc2 = exc;
        if (z) {
            C16973fw fwVar = (C16973fw) exc;
            exc2 = exc;
            if (fwVar.m20480a() != null) {
                exc2 = fwVar.m20480a();
            }
        }
        C16983a aVar = new C16983a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a = C16939er.m20632a(exc2);
        String str = exc2.getClass().getSimpleName() + C16737c.f52579I + message;
        if (a == 105) {
            ewVar = EnumC16944ew.BIND_TCP_READ_TIMEOUT;
        } else if (a == 199) {
            ewVar = EnumC16944ew.BIND_TCP_ERR;
        } else if (a != 499) {
            ewVar = a != 109 ? a != 110 ? EnumC16944ew.BIND_XMPP_ERR : EnumC16944ew.BIND_TCP_BROKEN_PIPE : EnumC16944ew.BIND_TCP_CONNRESET;
        } else {
            aVar.f53458a = EnumC16944ew.BIND_BOSH_ERR;
            if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                ewVar = EnumC16944ew.BIND_BOSH_ITEM_NOT_FOUND;
            }
            if (aVar.f53458a != EnumC16944ew.BIND_TCP_ERR || aVar.f53458a == EnumC16944ew.BIND_XMPP_ERR || aVar.f53458a == EnumC16944ew.BIND_BOSH_ERR) {
                aVar.f53459b = str;
            }
            return aVar;
        }
        aVar.f53458a = ewVar;
        if (aVar.f53458a != EnumC16944ew.BIND_TCP_ERR) {
        }
        aVar.f53459b = str;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static C16983a m20440d(Exception exc) {
        EnumC16944ew ewVar;
        m20439e(exc);
        boolean z = exc instanceof C16973fw;
        Exception exc2 = exc;
        if (z) {
            C16973fw fwVar = (C16973fw) exc;
            exc2 = exc;
            if (fwVar.m20480a() != null) {
                exc2 = fwVar.m20480a();
            }
        }
        C16983a aVar = new C16983a();
        String message = exc2.getMessage();
        int a = C16939er.m20632a(exc2);
        String str = exc2.getClass().getSimpleName() + C16737c.f52579I + message;
        if (a == 105) {
            ewVar = EnumC16944ew.CHANNEL_TCP_READTIMEOUT;
        } else if (a == 199) {
            ewVar = EnumC16944ew.CHANNEL_TCP_ERR;
        } else if (a != 499) {
            ewVar = a != 109 ? a != 110 ? EnumC16944ew.CHANNEL_XMPPEXCEPTION : EnumC16944ew.CHANNEL_TCP_BROKEN_PIPE : EnumC16944ew.CHANNEL_TCP_CONNRESET;
        } else {
            aVar.f53458a = EnumC16944ew.CHANNEL_BOSH_EXCEPTION;
            if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                ewVar = EnumC16944ew.CHANNEL_BOSH_ITEMNOTFIND;
            }
            if (aVar.f53458a != EnumC16944ew.CHANNEL_TCP_ERR || aVar.f53458a == EnumC16944ew.CHANNEL_XMPPEXCEPTION || aVar.f53458a == EnumC16944ew.CHANNEL_BOSH_EXCEPTION) {
                aVar.f53459b = str;
            }
            return aVar;
        }
        aVar.f53458a = ewVar;
        if (aVar.f53458a != EnumC16944ew.CHANNEL_TCP_ERR) {
        }
        aVar.f53459b = str;
        return aVar;
    }

    /* renamed from: e */
    private static void m20439e(Exception exc) {
        if (exc == null) {
            throw new NullPointerException();
        }
    }
}
