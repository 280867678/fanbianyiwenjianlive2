package org.apache.http.conn.util;

import java.net.IDN;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public final class PublicSuffixMatcher {

    /* renamed from: a */
    public final Map<String, DomainType> f42920a;

    /* renamed from: b */
    public final Map<String, DomainType> f42921b;

    public PublicSuffixMatcher(Collection<String> collection, Collection<String> collection2) {
        this(DomainType.UNKNOWN, collection, collection2);
    }

    /* renamed from: a */
    public static boolean m1766a(Map<String, DomainType> map, String str, DomainType domainType) {
        DomainType domainType2;
        if (map == null || (domainType2 = map.get(str)) == null) {
            return false;
        }
        return domainType == null || domainType2.equals(domainType);
    }

    /* renamed from: b */
    public final boolean m1765b(String str, DomainType domainType) {
        return m1766a(this.f42921b, str, domainType);
    }

    /* renamed from: c */
    public final boolean m1764c(String str, DomainType domainType) {
        return m1766a(this.f42920a, str, domainType);
    }

    /* renamed from: d */
    public boolean m1763d(String str, DomainType domainType) {
        if (str == null) {
            return false;
        }
        if (str.startsWith(".")) {
            str = str.substring(1);
        }
        return m1767a(str, domainType) == null;
    }

    public PublicSuffixMatcher(DomainType domainType, Collection<String> collection, Collection<String> collection2) {
        Args.m475a(domainType, "Domain type");
        Args.m475a(collection, "Domain suffix rules");
        this.f42920a = new ConcurrentHashMap(collection.size());
        for (String str : collection) {
            this.f42920a.put(str, domainType);
        }
        this.f42921b = new ConcurrentHashMap();
        if (collection2 != null) {
            for (String str2 : collection2) {
                this.f42921b.put(str2, domainType);
            }
        }
    }

    /* renamed from: a */
    public String m1767a(String str, DomainType domainType) {
        String str2;
        if (str == null || str.startsWith(".")) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        String str3 = null;
        while (lowerCase != null) {
            String unicode = IDN.toUnicode(lowerCase);
            if (m1765b(unicode, domainType)) {
                return lowerCase;
            }
            if (m1764c(unicode, domainType)) {
                return str3;
            }
            int indexOf = lowerCase.indexOf(46);
            if (indexOf != -1) {
                str2 = lowerCase.substring(indexOf + 1);
            } else {
                str2 = null;
            }
            if (str2 != null) {
                if (m1764c("*." + IDN.toUnicode(str2), domainType)) {
                    return str3;
                }
            }
            str3 = lowerCase;
            lowerCase = str2;
        }
        return str3;
    }

    public PublicSuffixMatcher(Collection<PublicSuffixList> collection) {
        Args.m475a(collection, "Domain suffix lists");
        this.f42920a = new ConcurrentHashMap();
        this.f42921b = new ConcurrentHashMap();
        for (PublicSuffixList publicSuffixList : collection) {
            DomainType c = publicSuffixList.m1770c();
            for (String str : publicSuffixList.m1771b()) {
                this.f42920a.put(str, c);
            }
            List<String> a = publicSuffixList.m1772a();
            if (a != null) {
                for (String str2 : a) {
                    this.f42921b.put(str2, c);
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m1768a(String str) {
        return m1763d(str, null);
    }
}
