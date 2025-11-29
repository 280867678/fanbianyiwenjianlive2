package d.l.c;

import java.net.UnknownHostException;

/* loaded from: classes.dex */
final class d6 {

    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        h4 f10149a;

        /* renamed from: b  reason: collision with root package name */
        String f10150b;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(Exception exc) {
        m5680a(exc);
        boolean z = exc instanceof d5;
        Exception exc2 = exc;
        if (z) {
            d5 d5Var = (d5) exc;
            exc2 = exc;
            if (d5Var.a() != null) {
                exc2 = d5Var.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        String str = exc2.getClass().getSimpleName() + ":" + message;
        int a2 = u4.a(exc2);
        if (a2 != 0) {
            aVar.f10149a = h4.a(h4.GSLB_REQUEST_SUCCESS.a() + a2);
        }
        if (aVar.f10149a == null) {
            aVar.f10149a = h4.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.f10149a == h4.GSLB_TCP_ERR_OTHER) {
            aVar.f10150b = str;
        }
        return aVar;
    }

    /* renamed from: a  reason: collision with other method in class */
    private static void m5680a(Exception exc) {
        if (exc == null) {
            throw new NullPointerException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a b(Exception exc) {
        h4 h4Var;
        h4 h4Var2;
        Throwable cause;
        m5680a(exc);
        boolean z = exc instanceof d5;
        Exception exc2 = exc;
        if (z) {
            d5 d5Var = (d5) exc;
            exc2 = exc;
            if (d5Var.a() != null) {
                exc2 = d5Var.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a2 = u4.a(exc2);
        String str = exc2.getClass().getSimpleName() + ":" + message;
        if (a2 != 0) {
            aVar.f10149a = h4.a(h4.CONN_SUCCESS.a() + a2);
            if (aVar.f10149a == h4.CONN_BOSH_ERR && (cause = exc2.getCause()) != null && (cause instanceof UnknownHostException)) {
                h4Var2 = h4.CONN_BOSH_UNKNOWNHOST;
            }
            h4Var = aVar.f10149a;
            if (h4Var != h4.CONN_TCP_ERR_OTHER || h4Var == h4.CONN_XMPP_ERR || h4Var == h4.CONN_BOSH_ERR) {
                aVar.f10150b = str;
            }
            return aVar;
        }
        h4Var2 = h4.CONN_XMPP_ERR;
        aVar.f10149a = h4Var2;
        h4Var = aVar.f10149a;
        if (h4Var != h4.CONN_TCP_ERR_OTHER) {
        }
        aVar.f10150b = str;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a c(Exception exc) {
        h4 h4Var;
        h4 h4Var2;
        m5680a(exc);
        boolean z = exc instanceof d5;
        Exception exc2 = exc;
        if (z) {
            d5 d5Var = (d5) exc;
            exc2 = exc;
            if (d5Var.a() != null) {
                exc2 = d5Var.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a2 = u4.a(exc2);
        String str = exc2.getClass().getSimpleName() + ":" + message;
        if (a2 == 105) {
            h4Var2 = h4.BIND_TCP_READ_TIMEOUT;
        } else if (a2 == 199) {
            h4Var2 = h4.BIND_TCP_ERR;
        } else if (a2 != 499) {
            h4Var2 = a2 != 109 ? a2 != 110 ? h4.BIND_XMPP_ERR : h4.BIND_TCP_BROKEN_PIPE : h4.BIND_TCP_CONNRESET;
        } else {
            aVar.f10149a = h4.BIND_BOSH_ERR;
            if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                h4Var2 = h4.BIND_BOSH_ITEM_NOT_FOUND;
            }
            h4Var = aVar.f10149a;
            if (h4Var != h4.BIND_TCP_ERR || h4Var == h4.BIND_XMPP_ERR || h4Var == h4.BIND_BOSH_ERR) {
                aVar.f10150b = str;
            }
            return aVar;
        }
        aVar.f10149a = h4Var2;
        h4Var = aVar.f10149a;
        if (h4Var != h4.BIND_TCP_ERR) {
        }
        aVar.f10150b = str;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a d(Exception exc) {
        h4 h4Var;
        h4 h4Var2;
        m5680a(exc);
        boolean z = exc instanceof d5;
        Exception exc2 = exc;
        if (z) {
            d5 d5Var = (d5) exc;
            exc2 = exc;
            if (d5Var.a() != null) {
                exc2 = d5Var.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        int a2 = u4.a(exc2);
        String str = exc2.getClass().getSimpleName() + ":" + message;
        if (a2 == 105) {
            h4Var2 = h4.CHANNEL_TCP_READTIMEOUT;
        } else if (a2 == 199) {
            h4Var2 = h4.CHANNEL_TCP_ERR;
        } else if (a2 != 499) {
            h4Var2 = a2 != 109 ? a2 != 110 ? h4.CHANNEL_XMPPEXCEPTION : h4.CHANNEL_TCP_BROKEN_PIPE : h4.CHANNEL_TCP_CONNRESET;
        } else {
            aVar.f10149a = h4.CHANNEL_BOSH_EXCEPTION;
            if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                h4Var2 = h4.CHANNEL_BOSH_ITEMNOTFIND;
            }
            h4Var = aVar.f10149a;
            if (h4Var != h4.CHANNEL_TCP_ERR || h4Var == h4.CHANNEL_XMPPEXCEPTION || h4Var == h4.CHANNEL_BOSH_EXCEPTION) {
                aVar.f10150b = str;
            }
            return aVar;
        }
        aVar.f10149a = h4Var2;
        h4Var = aVar.f10149a;
        if (h4Var != h4.CHANNEL_TCP_ERR) {
        }
        aVar.f10150b = str;
        return aVar;
    }
}
