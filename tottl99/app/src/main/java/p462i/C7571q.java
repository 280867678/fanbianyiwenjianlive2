package p462i;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7234l;

/* renamed from: i.q */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7571q {

    /* renamed from: a */
    private static final Logger f27422a = Logger.getLogger("okio.Okio");

    /* renamed from: b */
    public static final AbstractC7583z m32204b(File file) {
        C7234l.m30617e(file, "$this$appendingSink");
        return C7570p.m32197g(new FileOutputStream(file, true));
    }

    /* renamed from: c */
    public static final boolean m32205c(AssertionError assertionError) {
        C7234l.m30617e(assertionError, "$this$isAndroidGetsocknameError");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            return message != null ? C7096q.m30333E(message, "getsockname failed", false, 2, null) : false;
        }
        return false;
    }

    /* renamed from: d */
    public static final AbstractC7583z m32206d(File file, boolean z) {
        C7234l.m30617e(file, "$this$sink");
        return C7570p.m32197g(new FileOutputStream(file, z));
    }

    /* renamed from: e */
    public static final AbstractC7583z m32207e(OutputStream outputStream) {
        C7234l.m30617e(outputStream, "$this$sink");
        return new C7575t(outputStream, new C7545c0());
    }

    /* renamed from: f */
    public static final AbstractC7583z m32208f(Socket socket) {
        C7234l.m30617e(socket, "$this$sink");
        C7541a0 c7541a0 = new C7541a0(socket);
        OutputStream outputStream = socket.getOutputStream();
        C7234l.m30616d(outputStream, "getOutputStream()");
        return c7541a0.mo25961v(new C7575t(outputStream, c7541a0));
    }

    /* renamed from: g */
    public static /* synthetic */ AbstractC7583z m32209g(File file, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return C7570p.m32196f(file, z);
    }

    /* renamed from: h */
    public static final AbstractC7543b0 m32210h(File file) {
        C7234l.m30617e(file, "$this$source");
        return C7570p.m32201k(new FileInputStream(file));
    }

    /* renamed from: i */
    public static final AbstractC7543b0 m32211i(InputStream inputStream) {
        C7234l.m30617e(inputStream, "$this$source");
        return new C7569o(inputStream, new C7545c0());
    }

    /* renamed from: j */
    public static final AbstractC7543b0 m32212j(Socket socket) {
        C7234l.m30617e(socket, "$this$source");
        C7541a0 c7541a0 = new C7541a0(socket);
        InputStream inputStream = socket.getInputStream();
        C7234l.m30616d(inputStream, "getInputStream()");
        return c7541a0.mo25962w(new C7569o(inputStream, c7541a0));
    }
}
