package com.xiaomi.push;

import java.net.UnknownHostException;

/* renamed from: com.xiaomi.push.gv */
/* loaded from: classes2.dex */
final class C6529gv {

    /* renamed from: com.xiaomi.push.gv$a */
    /* loaded from: classes2.dex */
    static class C6530a {

        /* renamed from: a */
        EnumC6464ew f24807a;

        /* renamed from: a */
        String f24808a;

        C6530a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6530a m1700a(Exception exc) {
        m1699a(exc);
        boolean z = exc instanceof C6497fw;
        Exception exc2 = exc;
        if (z) {
            C6497fw fwVar = (C6497fw) exc;
            exc2 = exc;
            if (fwVar.m1824a() != null) {
                exc2 = fwVar.m1824a();
            }
        }
        C6530a aVar = new C6530a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        String str = exc2.getClass().getSimpleName() + ":" + message;
        int a = C6488fn.m1847a(exc2);
        if (a != 0) {
            aVar.f24807a = EnumC6464ew.m1980a(EnumC6464ew.GSLB_REQUEST_SUCCESS.m1981a() + a);
        }
        if (aVar.f24807a == null) {
            aVar.f24807a = EnumC6464ew.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.f24807a == EnumC6464ew.GSLB_TCP_ERR_OTHER) {
            aVar.f24808a = str;
        }
        return aVar;
    }

    /* renamed from: a */
    private static void m1699a(Exception exc) {
        if (exc == null) {
            throw new NullPointerException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C6530a m1698b(Exception exc) {
        EnumC6464ew ewVar;
        Throwable cause;
        m1699a(exc);
        boolean z = exc instanceof C6497fw;
        Exception exc2 = exc;
        if (z) {
            C6497fw fwVar = (C6497fw) exc;
            exc2 = exc;
            if (fwVar.m1824a() != null) {
                exc2 = fwVar.m1824a();
            }
        }
        C6530a aVar = new C6530a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a = C6488fn.m1847a(exc2);
        String str = exc2.getClass().getSimpleName() + ":" + message;
        if (a != 0) {
            aVar.f24807a = EnumC6464ew.m1980a(EnumC6464ew.CONN_SUCCESS.m1981a() + a);
            if (aVar.f24807a == EnumC6464ew.CONN_BOSH_ERR && (cause = exc2.getCause()) != null && (cause instanceof UnknownHostException)) {
                ewVar = EnumC6464ew.CONN_BOSH_UNKNOWNHOST;
            }
            if (aVar.f24807a != EnumC6464ew.CONN_TCP_ERR_OTHER || aVar.f24807a == EnumC6464ew.CONN_XMPP_ERR || aVar.f24807a == EnumC6464ew.CONN_BOSH_ERR) {
                aVar.f24808a = str;
            }
            return aVar;
        }
        ewVar = EnumC6464ew.CONN_XMPP_ERR;
        aVar.f24807a = ewVar;
        if (aVar.f24807a != EnumC6464ew.CONN_TCP_ERR_OTHER) {
        }
        aVar.f24808a = str;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C6530a m1697c(Exception exc) {
        EnumC6464ew ewVar;
        m1699a(exc);
        boolean z = exc instanceof C6497fw;
        Exception exc2 = exc;
        if (z) {
            C6497fw fwVar = (C6497fw) exc;
            exc2 = exc;
            if (fwVar.m1824a() != null) {
                exc2 = fwVar.m1824a();
            }
        }
        C6530a aVar = new C6530a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a = C6488fn.m1847a(exc2);
        String str = exc2.getClass().getSimpleName() + ":" + message;
        if (a == 105) {
            ewVar = EnumC6464ew.BIND_TCP_READ_TIMEOUT;
        } else if (a == 199) {
            ewVar = EnumC6464ew.BIND_TCP_ERR;
        } else if (a != 499) {
            switch (a) {
                case 109:
                    ewVar = EnumC6464ew.BIND_TCP_CONNRESET;
                    break;
                case 110:
                    ewVar = EnumC6464ew.BIND_TCP_BROKEN_PIPE;
                    break;
                default:
                    ewVar = EnumC6464ew.BIND_XMPP_ERR;
                    break;
            }
        } else {
            aVar.f24807a = EnumC6464ew.BIND_BOSH_ERR;
            if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                ewVar = EnumC6464ew.BIND_BOSH_ITEM_NOT_FOUND;
            }
            if (aVar.f24807a != EnumC6464ew.BIND_TCP_ERR || aVar.f24807a == EnumC6464ew.BIND_XMPP_ERR || aVar.f24807a == EnumC6464ew.BIND_BOSH_ERR) {
                aVar.f24808a = str;
            }
            return aVar;
        }
        aVar.f24807a = ewVar;
        if (aVar.f24807a != EnumC6464ew.BIND_TCP_ERR) {
        }
        aVar.f24808a = str;
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static C6530a m1696d(Exception exc) {
        EnumC6464ew ewVar;
        m1699a(exc);
        boolean z = exc instanceof C6497fw;
        Exception exc2 = exc;
        if (z) {
            C6497fw fwVar = (C6497fw) exc;
            exc2 = exc;
            if (fwVar.m1824a() != null) {
                exc2 = fwVar.m1824a();
            }
        }
        C6530a aVar = new C6530a();
        String message = exc2.getMessage();
        int a = C6488fn.m1847a(exc2);
        String str = exc2.getClass().getSimpleName() + ":" + message;
        if (a == 105) {
            ewVar = EnumC6464ew.CHANNEL_TCP_READTIMEOUT;
        } else if (a == 199) {
            ewVar = EnumC6464ew.CHANNEL_TCP_ERR;
        } else if (a != 499) {
            switch (a) {
                case 109:
                    ewVar = EnumC6464ew.CHANNEL_TCP_CONNRESET;
                    break;
                case 110:
                    ewVar = EnumC6464ew.CHANNEL_TCP_BROKEN_PIPE;
                    break;
                default:
                    ewVar = EnumC6464ew.CHANNEL_XMPPEXCEPTION;
                    break;
            }
        } else {
            aVar.f24807a = EnumC6464ew.CHANNEL_BOSH_EXCEPTION;
            if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                ewVar = EnumC6464ew.CHANNEL_BOSH_ITEMNOTFIND;
            }
            if (aVar.f24807a != EnumC6464ew.CHANNEL_TCP_ERR || aVar.f24807a == EnumC6464ew.CHANNEL_XMPPEXCEPTION || aVar.f24807a == EnumC6464ew.CHANNEL_BOSH_EXCEPTION) {
                aVar.f24808a = str;
            }
            return aVar;
        }
        aVar.f24807a = ewVar;
        if (aVar.f24807a != EnumC6464ew.CHANNEL_TCP_ERR) {
        }
        aVar.f24808a = str;
        return aVar;
    }
}
