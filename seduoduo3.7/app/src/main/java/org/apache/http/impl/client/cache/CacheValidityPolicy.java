package org.apache.http.impl.client.cache;

import java.util.Date;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpRequest;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.utils.DateUtils;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes3.dex */
public class CacheValidityPolicy {
    /* renamed from: a */
    public long m1348a(HttpCacheEntry httpCacheEntry, Date date) {
        return m1339e(httpCacheEntry) + m1344b(httpCacheEntry, date);
    }

    /* renamed from: b */
    public long m1345b(HttpCacheEntry httpCacheEntry) {
        Header[] b;
        long j = 0;
        for (Header header : httpCacheEntry.m2074b("Age")) {
            long j2 = IjkMediaMeta.AV_CH_WIDE_LEFT;
            try {
                long parseLong = Long.parseLong(header.getValue());
                if (parseLong >= 0) {
                    j2 = parseLong;
                }
            } catch (NumberFormatException unused) {
            }
            if (j2 > j) {
                j = j2;
            }
        }
        return j;
    }

    /* renamed from: c */
    public long m1343c(HttpCacheEntry httpCacheEntry) {
        Date c = httpCacheEntry.m2073c();
        if (c == null) {
            return IjkMediaMeta.AV_CH_WIDE_LEFT;
        }
        long time = httpCacheEntry.m2068h().getTime() - c.getTime();
        if (time < 0) {
            return 0L;
        }
        return time / 1000;
    }

    /* renamed from: d */
    public boolean m1340d(HttpCacheEntry httpCacheEntry, Date date) {
        return m1348a(httpCacheEntry, date) < m1335h(httpCacheEntry);
    }

    /* renamed from: e */
    public boolean m1338e(HttpCacheEntry httpCacheEntry, Date date) {
        for (Header header : httpCacheEntry.m2074b("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                if ("stale-while-revalidate".equalsIgnoreCase(headerElement.getName())) {
                    try {
                        if (m1342c(httpCacheEntry, date) <= Integer.parseInt(headerElement.getValue())) {
                            return true;
                        }
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public long m1337f(HttpCacheEntry httpCacheEntry) {
        long c = m1343c(httpCacheEntry);
        long b = m1345b(httpCacheEntry);
        return c > b ? c : b;
    }

    /* renamed from: g */
    public Date m1336g(HttpCacheEntry httpCacheEntry) {
        Header a = httpCacheEntry.m2076a("Expires");
        if (a == null) {
            return null;
        }
        return DateUtils.m1955a(a.getValue());
    }

    /* renamed from: h */
    public long m1335h(HttpCacheEntry httpCacheEntry) {
        Date g;
        long j = m1333j(httpCacheEntry);
        if (j > -1) {
            return j;
        }
        Date c = httpCacheEntry.m2073c();
        if (c == null || (g = m1336g(httpCacheEntry)) == null) {
            return 0L;
        }
        return (g.getTime() - c.getTime()) / 1000;
    }

    /* renamed from: i */
    public Date m1334i(HttpCacheEntry httpCacheEntry) {
        Header a = httpCacheEntry.m2076a("Last-Modified");
        if (a == null) {
            return null;
        }
        return DateUtils.m1955a(a.getValue());
    }

    /* renamed from: j */
    public long m1333j(HttpCacheEntry httpCacheEntry) {
        HeaderElement[] c;
        Header[] b = httpCacheEntry.m2074b("Cache-Control");
        int length = b.length;
        long j = -1;
        int i = 0;
        while (i < length) {
            long j2 = j;
            for (HeaderElement headerElement : b[i].mo668c()) {
                if ("max-age".equals(headerElement.getName()) || "s-maxage".equals(headerElement.getName())) {
                    try {
                        long parseLong = Long.parseLong(headerElement.getValue());
                        if (j2 == -1 || parseLong < j2) {
                            j2 = parseLong;
                        }
                    } catch (NumberFormatException unused) {
                        j2 = 0;
                    }
                }
            }
            i++;
            j = j2;
        }
        return j;
    }

    /* renamed from: k */
    public long m1332k(HttpCacheEntry httpCacheEntry) {
        return (httpCacheEntry.m2068h().getTime() - httpCacheEntry.m2071e().getTime()) / 1000;
    }

    /* renamed from: l */
    public boolean m1331l(HttpCacheEntry httpCacheEntry) {
        return httpCacheEntry.m2076a("Content-Length") != null;
    }

    /* renamed from: m */
    public boolean m1330m(HttpCacheEntry httpCacheEntry) {
        return m1349a(httpCacheEntry, "must-revalidate");
    }

    /* renamed from: n */
    public boolean m1329n(HttpCacheEntry httpCacheEntry) {
        return m1349a(httpCacheEntry, "proxy-revalidate");
    }

    /* renamed from: a */
    public boolean m1347a(HttpCacheEntry httpCacheEntry, Date date, float f, long j) {
        return m1348a(httpCacheEntry, date) < m1350a(httpCacheEntry, f, j);
    }

    /* renamed from: d */
    public long m1341d(HttpCacheEntry httpCacheEntry) {
        Header a = httpCacheEntry.m2076a("Content-Length");
        if (a == null) {
            return -1L;
        }
        try {
            return Long.parseLong(a.getValue());
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* renamed from: a */
    public long m1350a(HttpCacheEntry httpCacheEntry, float f, long j) {
        Date c = httpCacheEntry.m2073c();
        Date i = m1334i(httpCacheEntry);
        if (c == null || i == null) {
            return j;
        }
        long time = c.getTime() - i.getTime();
        if (time < 0) {
            return 0L;
        }
        return f * ((float) (time / 1000));
    }

    /* renamed from: b */
    public long m1344b(HttpCacheEntry httpCacheEntry, Date date) {
        return (date.getTime() - httpCacheEntry.m2068h().getTime()) / 1000;
    }

    /* renamed from: c */
    public long m1342c(HttpCacheEntry httpCacheEntry, Date date) {
        long a = m1348a(httpCacheEntry, date);
        long h = m1335h(httpCacheEntry);
        if (a <= h) {
            return 0L;
        }
        return a - h;
    }

    /* renamed from: e */
    public long m1339e(HttpCacheEntry httpCacheEntry) {
        return m1337f(httpCacheEntry) + m1332k(httpCacheEntry);
    }

    /* renamed from: a */
    public boolean m1352a(HttpRequest httpRequest, HttpCacheEntry httpCacheEntry, Date date) {
        long c = m1342c(httpCacheEntry, date);
        return m1346a(httpRequest.mo740a("Cache-Control"), c) || m1346a(httpCacheEntry.m2074b("Cache-Control"), c);
    }

    /* renamed from: a */
    public final boolean m1346a(Header[] headerArr, long j) {
        HeaderElement headerElement;
        boolean z = false;
        for (Header header : headerArr) {
            HeaderElement[] c = header.mo668c();
            int length = c.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if ("stale-if-error".equals(c[i].getName())) {
                        try {
                            if (j <= Integer.parseInt(headerElement.getValue())) {
                                z = true;
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            continue;
                        }
                    }
                    i++;
                }
            }
        }
        return z;
    }

    /* renamed from: a */
    public boolean m1351a(HttpCacheEntry httpCacheEntry) {
        return !m1331l(httpCacheEntry) || (httpCacheEntry.m2069g() != null && m1341d(httpCacheEntry) == httpCacheEntry.m2069g().length());
    }

    /* renamed from: a */
    public boolean m1349a(HttpCacheEntry httpCacheEntry, String str) {
        for (Header header : httpCacheEntry.m2074b("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                if (str.equalsIgnoreCase(headerElement.getName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
