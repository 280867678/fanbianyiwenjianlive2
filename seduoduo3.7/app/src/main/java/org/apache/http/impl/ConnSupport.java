package org.apache.http.impl;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import org.apache.http.config.ConnectionConfig;

/* loaded from: classes3.dex */
public final class ConnSupport {
    /* renamed from: a */
    public static CharsetDecoder m1681a(ConnectionConfig connectionConfig) {
        if (connectionConfig == null) {
            return null;
        }
        Charset c = connectionConfig.m1887c();
        CodingErrorAction e = connectionConfig.m1885e();
        CodingErrorAction g = connectionConfig.m1883g();
        if (c == null) {
            return null;
        }
        CharsetDecoder newDecoder = c.newDecoder();
        if (e == null) {
            e = CodingErrorAction.REPORT;
        }
        CharsetDecoder onMalformedInput = newDecoder.onMalformedInput(e);
        if (g == null) {
            g = CodingErrorAction.REPORT;
        }
        return onMalformedInput.onUnmappableCharacter(g);
    }

    /* renamed from: b */
    public static CharsetEncoder m1680b(ConnectionConfig connectionConfig) {
        Charset c;
        if (connectionConfig == null || (c = connectionConfig.m1887c()) == null) {
            return null;
        }
        CodingErrorAction e = connectionConfig.m1885e();
        CodingErrorAction g = connectionConfig.m1883g();
        CharsetEncoder newEncoder = c.newEncoder();
        if (e == null) {
            e = CodingErrorAction.REPORT;
        }
        CharsetEncoder onMalformedInput = newEncoder.onMalformedInput(e);
        if (g == null) {
            g = CodingErrorAction.REPORT;
        }
        return onMalformedInput.onUnmappableCharacter(g);
    }
}
