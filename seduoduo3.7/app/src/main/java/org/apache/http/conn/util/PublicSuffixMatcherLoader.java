package org.apache.http.conn.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Arrays;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Consts;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public final class PublicSuffixMatcherLoader {

    /* renamed from: a */
    public static volatile PublicSuffixMatcher f42922a;

    /* renamed from: a */
    public static PublicSuffixMatcher m1761a(InputStream inputStream) throws IOException {
        return new PublicSuffixMatcher(new PublicSuffixListParser().m1769a(new InputStreamReader(inputStream, Consts.f42554a)));
    }

    /* renamed from: a */
    public static PublicSuffixMatcher m1760a(URL url) throws IOException {
        Args.m475a(url, "URL");
        InputStream openStream = url.openStream();
        try {
            return m1761a(openStream);
        } finally {
            openStream.close();
        }
    }

    /* renamed from: a */
    public static PublicSuffixMatcher m1762a() {
        if (f42922a == null) {
            synchronized (PublicSuffixMatcherLoader.class) {
                if (f42922a == null) {
                    URL resource = PublicSuffixMatcherLoader.class.getResource("/mozilla/public-suffix-list.txt");
                    if (resource != null) {
                        try {
                            f42922a = m1760a(resource);
                        } catch (IOException e) {
                            Log c = LogFactory.m2191c(PublicSuffixMatcherLoader.class);
                            if (c.mo2137b()) {
                                c.mo2131c("Failure loading public suffix list from default resource", e);
                            }
                        }
                    } else {
                        f42922a = new PublicSuffixMatcher(Arrays.asList("com"), null);
                    }
                }
            }
        }
        return f42922a;
    }
}
