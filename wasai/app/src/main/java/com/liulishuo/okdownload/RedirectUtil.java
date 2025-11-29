package com.liulishuo.okdownload;

import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import java.io.IOException;
import java.net.ProtocolException;

/* renamed from: com.liulishuo.okdownload.f */
/* loaded from: classes.dex */
public class RedirectUtil {
    /* renamed from: a */
    public static boolean m7015a(int i) {
        return i == 301 || i == 302 || i == 303 || i == 300 || i == 307 || i == 308;
    }

    /* renamed from: a */
    public static String m7014a(DownloadConnection.AbstractC3613a aVar, int i) throws IOException {
        String b = aVar.mo7248b("Location");
        if (b != null) {
            return b;
        }
        throw new ProtocolException("Response code is " + i + " but can't find Location field");
    }
}
