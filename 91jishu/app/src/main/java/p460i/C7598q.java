package p460i;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7261l;

/* renamed from: i.q */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7598q {

    /* renamed from: a */
    private static final Logger f30271a = Logger.getLogger("okio.Okio");

    /* renamed from: b */
    public static final AbstractC7610z m558b(File file) {
        C7261l.m1863e(file, "$this$appendingSink");
        return C7597p.m565g(new FileOutputStream(file, true));
    }

    /* renamed from: c */
    public static final boolean m557c(AssertionError assertionError) {
        C7261l.m1863e(assertionError, "$this$isAndroidGetsocknameError");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            return message != null ? C7123q.m2127E(message, "getsockname failed", false, 2, null) : false;
        }
        return false;
    }

    /* renamed from: d */
    public static final AbstractC7610z m556d(File file, boolean z) {
        C7261l.m1863e(file, "$this$sink");
        return C7597p.m565g(new FileOutputStream(file, z));
    }

    /* renamed from: e */
    public static final AbstractC7610z m555e(OutputStream outputStream) {
        C7261l.m1863e(outputStream, "$this$sink");
        return new C7602t(outputStream, new C7572c0());
    }

    /* renamed from: f */
    public static final AbstractC7610z m554f(Socket socket) {
        C7261l.m1863e(socket, "$this$sink");
        C7568a0 c7568a0 = new C7568a0(socket);
        OutputStream outputStream = socket.getOutputStream();
        C7261l.m1864d(outputStream, "getOutputStream()");
        return c7568a0.m665v(new C7602t(outputStream, c7568a0));
    }

    /* renamed from: g */
    public static /* synthetic */ AbstractC7610z m553g(File file, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return C7597p.m566f(file, z);
    }

    /* renamed from: h */
    public static final AbstractC7570b0 m552h(File file) {
        C7261l.m1863e(file, "$this$source");
        return C7597p.m561k(new FileInputStream(file));
    }

    /* renamed from: i */
    public static final AbstractC7570b0 m551i(InputStream inputStream) {
        C7261l.m1863e(inputStream, "$this$source");
        return new C7596o(inputStream, new C7572c0());
    }

    /* renamed from: j */
    public static final AbstractC7570b0 m550j(Socket socket) {
        C7261l.m1863e(socket, "$this$source");
        C7568a0 c7568a0 = new C7568a0(socket);
        InputStream inputStream = socket.getInputStream();
        C7261l.m1864d(inputStream, "getInputStream()");
        return c7568a0.m664w(new C7596o(inputStream, c7568a0));
    }
}
