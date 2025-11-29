package com;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* compiled from: ۢۖۖۖۢۖۢۖۖۖۢۢۖۢۢۢۖۢۢۢۖۖۖۖۢۢۖۢۖۢ */
/* renamed from: com.ge */
/* loaded from: classes6.dex */
public final class C5200ge {

    /* renamed from: a */
    public static final Logger f15460a = Logger.getLogger(C5200ge.class.getName());

    /* renamed from: a */
    public static AbstractC2608ak m52357a(InputStream inputStream) {
        return m52356a(inputStream, new C3991cl());
    }

    /* renamed from: a */
    public static AbstractC2608ak m52356a(InputStream inputStream, C3991cl clVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (clVar != null) {
            return new C5199gd(clVar, inputStream);
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    /* renamed from: a */
    public static AbstractC2609al m52359a(AbstractC2608ak akVar) {
        return new C7699is(akVar);
    }

    /* renamed from: a */
    public static AbstractC3988ci m52354a(Socket socket) {
        if (socket != null) {
            C5181gL gLVar = new C5181gL(socket);
            OutputStream outputStream = socket.getOutputStream();
            if (outputStream != null) {
                return new C11406qm(gLVar, new C5159fq(gLVar, outputStream));
            }
            throw new IllegalArgumentException("out == null");
        }
        throw new IllegalArgumentException("socket == null");
    }

    /* renamed from: a */
    public static AbstractC7633hz m52358a(AbstractC3988ci ciVar) {
        return new C7549hA(ciVar);
    }

    /* renamed from: a */
    public static boolean m52355a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: b */
    public static AbstractC2608ak m52353b(Socket socket) {
        if (socket != null) {
            C5181gL gLVar = new C5181gL(socket);
            return new C11389qV(gLVar, m52356a(socket.getInputStream(), gLVar));
        }
        throw new IllegalArgumentException("socket == null");
    }
}
