package com.googlecode.mp4parser;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.k */
/* loaded from: classes4.dex */
public class C7486k {

    /* renamed from: a */
    public static final String f24974a;

    /* renamed from: b */
    private static final Logger f24975b = Logger.getLogger(C7486k.class.getName());

    static {
        String str;
        try {
            str = new LineNumberReader(new InputStreamReader(C7486k.class.getResourceAsStream("/version.txt"))).readLine();
        } catch (IOException e) {
            f24975b.warning(e.getMessage());
            str = "unknown";
        }
        f24974a = str;
    }
}
