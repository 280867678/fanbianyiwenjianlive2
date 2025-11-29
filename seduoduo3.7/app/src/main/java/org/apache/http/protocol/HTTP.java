package org.apache.http.protocol;

import java.nio.charset.Charset;
import org.apache.http.Consts;

/* loaded from: classes3.dex */
public final class HTTP {

    /* renamed from: a */
    public static final Charset f44174a = Consts.f42556c;

    /* renamed from: b */
    public static final Charset f44175b = Consts.f42555b;

    /* renamed from: a */
    public static boolean m523a(char c) {
        return c == ' ' || c == '\t' || c == '\r' || c == '\n';
    }
}
