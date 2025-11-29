package p466i;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7603l;

/* renamed from: i.r */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7965r {

    /* renamed from: a */
    private static final Logger f31143a = Logger.getLogger("okio.Okio");

    /* renamed from: b */
    public static final AbstractC7932a0 m593b(File file) {
        C7603l.m1980e(file, "$this$appendingSink");
        return C7964q.m600g(new FileOutputStream(file, true));
    }

    /* renamed from: c */
    public static final boolean m592c(AssertionError assertionError) {
        C7603l.m1980e(assertionError, "$this$isAndroidGetsocknameError");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            return message != null ? C7465q.m2253F(message, "getsockname failed", false, 2, null) : false;
        }
        return false;
    }

    /* renamed from: d */
    public static final AbstractC7932a0 m591d(File file, boolean z) {
        C7603l.m1980e(file, "$this$sink");
        return C7964q.m600g(new FileOutputStream(file, z));
    }

    /* renamed from: e */
    public static final AbstractC7932a0 m590e(OutputStream outputStream) {
        C7603l.m1980e(outputStream, "$this$sink");
        return new C7969u(outputStream, new C7942d0());
    }

    /* renamed from: f */
    public static final AbstractC7932a0 m589f(Socket socket) {
        C7603l.m1980e(socket, "$this$sink");
        C7934b0 c7934b0 = new C7934b0(socket);
        OutputStream outputStream = socket.getOutputStream();
        C7603l.m1981d(outputStream, "getOutputStream()");
        return c7934b0.m711v(new C7969u(outputStream, c7934b0));
    }

    /* renamed from: g */
    public static /* synthetic */ AbstractC7932a0 m588g(File file, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return C7964q.m601f(file, z);
    }

    /* renamed from: h */
    public static final AbstractC7936c0 m587h(File file) {
        C7603l.m1980e(file, "$this$source");
        return C7964q.m596k(new FileInputStream(file));
    }

    /* renamed from: i */
    public static final AbstractC7936c0 m586i(InputStream inputStream) {
        C7603l.m1980e(inputStream, "$this$source");
        return new C7963p(inputStream, new C7942d0());
    }

    /* renamed from: j */
    public static final AbstractC7936c0 m585j(Socket socket) {
        C7603l.m1980e(socket, "$this$source");
        C7934b0 c7934b0 = new C7934b0(socket);
        InputStream inputStream = socket.getInputStream();
        C7603l.m1981d(inputStream, "getInputStream()");
        return c7934b0.m710w(new C7963p(inputStream, c7934b0));
    }
}
