package org.jsoup.p589b;

import co.tinode.tinodesdk.model.MsgGetMeta;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.umeng.p412qq.handler.QQConstant;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p421e.p425d.C16323b;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.C21226a;
import org.jsoup.nodes.C21227b;
import org.jsoup.nodes.Element;
import org.jsoup.p588a.C21200b;

/* renamed from: org.jsoup.b.b */
/* loaded from: classes.dex */
public class C21206b {

    /* renamed from: a */
    private Set<C21210d> f65817a = new HashSet();

    /* renamed from: b */
    private Map<C21210d, Set<C21207a>> f65818b = new HashMap();

    /* renamed from: c */
    private Map<C21210d, Map<C21207a, C21208b>> f65819c = new HashMap();

    /* renamed from: d */
    private Map<C21210d, Map<C21207a, Set<C21209c>>> f65820d = new HashMap();

    /* renamed from: e */
    private boolean f65821e = false;

    /* renamed from: a */
    public static C21206b m2503a() {
        return new C21206b();
    }

    /* renamed from: b */
    public static C21206b m2493b() {
        return new C21206b().m2494a("b", "em", "i", "strong", "u");
    }

    /* renamed from: c */
    public static C21206b m2488c() {
        return new C21206b().m2494a("a", "b", "blockquote", C6639b.f21511g, "cite", C16323b.f50960t, "dd", "dl", C16443b.f51501m, "em", "i", "li", "ol", "p", "pre", "q", "small", C6639b.f21510f, "strike", "strong", MsgGetMeta.SUB, "sup", "u", "ul").m2497a("a", "href").m2497a("blockquote", "cite").m2497a("q", "cite").m2499a("a", "href", "ftp", "http", "https", "mailto").m2499a("blockquote", "cite", "http", "https").m2499a("cite", "cite", "http", "https").m2500a("a", "rel", "nofollow");
    }

    /* renamed from: d */
    public static C21206b m2486d() {
        return m2488c().m2494a(C16323b.f50959s).m2497a(C16323b.f50959s, "align", "alt", "height", "src", "title", "width").m2499a(C16323b.f50959s, "src", "http", "https");
    }

    /* renamed from: e */
    public static C21206b m2485e() {
        return new C21206b().m2494a("a", "b", "blockquote", C6639b.f21511g, "caption", "cite", C16323b.f50960t, "col", "colgroup", "dd", C6639b.f21508d, "dl", C16443b.f51501m, "em", "h1", "h2", "h3", "h4", "h5", "h6", "i", C16323b.f50959s, "li", "ol", "p", "pre", "q", "small", C6639b.f21510f, "strike", "strong", MsgGetMeta.SUB, "sup", "table", "tbody", "td", "tfoot", "th", "thead", "tr", "u", "ul").m2497a("a", "href", "title").m2497a("blockquote", "cite").m2497a("col", C6639b.f21510f, "width").m2497a("colgroup", C6639b.f21510f, "width").m2497a(C16323b.f50959s, "align", "alt", "height", "src", "title", "width").m2497a("ol", C6639b.f21503L, "type").m2497a("q", "cite").m2497a("table", QQConstant.f50556d, "width").m2497a("td", "abbr", "axis", "colspan", "rowspan", "width").m2497a("th", "abbr", "axis", "colspan", "rowspan", "scope", "width").m2497a("ul", "type").m2499a("a", "href", "ftp", "http", "https", "mailto").m2499a("blockquote", "cite", "http", "https").m2499a("cite", "cite", "http", "https").m2499a(C16323b.f50959s, "src", "http", "https").m2499a("q", "cite", "http", "https");
    }

    /* renamed from: a */
    public C21206b m2494a(String... strArr) {
        C21220c.m2337a((Object) strArr);
        for (String str : strArr) {
            C21220c.m2335a(str);
            this.f65817a.add(C21210d.m2481a(str));
        }
        return this;
    }

    /* renamed from: b */
    public C21206b m2489b(String... strArr) {
        C21220c.m2337a((Object) strArr);
        for (String str : strArr) {
            C21220c.m2335a(str);
            C21210d a = C21210d.m2481a(str);
            if (this.f65817a.remove(a)) {
                this.f65818b.remove(a);
                this.f65819c.remove(a);
                this.f65820d.remove(a);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C21206b m2497a(String str, String... strArr) {
        C21220c.m2335a(str);
        C21220c.m2337a((Object) strArr);
        C21220c.m2332a(strArr.length > 0, "No attribute names supplied.");
        C21210d a = C21210d.m2481a(str);
        this.f65817a.add(a);
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            C21220c.m2335a(str2);
            hashSet.add(C21207a.m2484a(str2));
        }
        if (this.f65818b.containsKey(a)) {
            this.f65818b.get(a).addAll(hashSet);
        } else {
            this.f65818b.put(a, hashSet);
        }
        return this;
    }

    /* renamed from: b */
    public C21206b m2490b(String str, String... strArr) {
        C21220c.m2335a(str);
        C21220c.m2337a((Object) strArr);
        C21220c.m2332a(strArr.length > 0, "No attribute names supplied.");
        C21210d a = C21210d.m2481a(str);
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            C21220c.m2335a(str2);
            hashSet.add(C21207a.m2484a(str2));
        }
        if (this.f65817a.contains(a) && this.f65818b.containsKey(a)) {
            Set<C21207a> set = this.f65818b.get(a);
            set.removeAll(hashSet);
            if (set.isEmpty()) {
                this.f65818b.remove(a);
            }
        }
        if (str.equals(":all")) {
            for (C21210d dVar : this.f65818b.keySet()) {
                Set<C21207a> set2 = this.f65818b.get(dVar);
                set2.removeAll(hashSet);
                if (set2.isEmpty()) {
                    this.f65818b.remove(dVar);
                }
            }
        }
        return this;
    }

    /* renamed from: a */
    public C21206b m2500a(String str, String str2, String str3) {
        C21220c.m2335a(str);
        C21220c.m2335a(str2);
        C21220c.m2335a(str3);
        C21210d a = C21210d.m2481a(str);
        this.f65817a.add(a);
        C21207a a2 = C21207a.m2484a(str2);
        C21208b a3 = C21208b.m2483a(str3);
        if (this.f65819c.containsKey(a)) {
            this.f65819c.get(a).put(a2, a3);
        } else {
            HashMap hashMap = new HashMap();
            hashMap.put(a2, a3);
            this.f65819c.put(a, hashMap);
        }
        return this;
    }

    /* renamed from: a */
    public C21206b m2501a(String str, String str2) {
        C21220c.m2335a(str);
        C21220c.m2335a(str2);
        C21210d a = C21210d.m2481a(str);
        if (this.f65817a.contains(a) && this.f65819c.containsKey(a)) {
            C21207a a2 = C21207a.m2484a(str2);
            Map<C21207a, C21208b> map = this.f65819c.get(a);
            map.remove(a2);
            if (map.isEmpty()) {
                this.f65819c.remove(a);
            }
        }
        return this;
    }

    /* renamed from: a */
    public C21206b m2495a(boolean z) {
        this.f65821e = z;
        return this;
    }

    /* renamed from: a */
    public C21206b m2499a(String str, String str2, String... strArr) {
        Map<C21207a, Set<C21209c>> map;
        Set<C21209c> set;
        C21220c.m2335a(str);
        C21220c.m2335a(str2);
        C21220c.m2337a((Object) strArr);
        C21210d a = C21210d.m2481a(str);
        C21207a a2 = C21207a.m2484a(str2);
        if (this.f65820d.containsKey(a)) {
            map = this.f65820d.get(a);
        } else {
            HashMap hashMap = new HashMap();
            this.f65820d.put(a, hashMap);
            map = hashMap;
        }
        if (map.containsKey(a2)) {
            set = map.get(a2);
        } else {
            HashSet hashSet = new HashSet();
            map.put(a2, hashSet);
            set = hashSet;
        }
        for (String str3 : strArr) {
            C21220c.m2335a(str3);
            set.add(C21209c.m2482a(str3));
        }
        return this;
    }

    /* renamed from: b */
    public C21206b m2491b(String str, String str2, String... strArr) {
        C21220c.m2335a(str);
        C21220c.m2335a(str2);
        C21220c.m2337a((Object) strArr);
        C21210d a = C21210d.m2481a(str);
        C21207a a2 = C21207a.m2484a(str2);
        C21220c.m2332a(this.f65820d.containsKey(a), "Cannot remove a protocol that is not set.");
        Map<C21207a, Set<C21209c>> map = this.f65820d.get(a);
        C21220c.m2332a(map.containsKey(a2), "Cannot remove a protocol that is not set.");
        Set<C21209c> set = map.get(a2);
        for (String str3 : strArr) {
            C21220c.m2335a(str3);
            set.remove(C21209c.m2482a(str3));
        }
        if (set.isEmpty()) {
            map.remove(a2);
            if (map.isEmpty()) {
                this.f65820d.remove(a);
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m2502a(String str) {
        return this.f65817a.contains(C21210d.m2481a(str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m2498a(String str, Element element, C21226a aVar) {
        C21210d a = C21210d.m2481a(str);
        C21207a a2 = C21207a.m2484a(aVar.getKey());
        Set<C21207a> set = this.f65818b.get(a);
        if (set == null || !set.contains(a2)) {
            if (this.f65819c.get(a) != null) {
                C21227b b = m2492b(str);
                String a3 = aVar.getKey();
                if (b.m2108h(a3)) {
                    return b.m2115d(a3).equals(aVar.getValue());
                }
            }
            return !str.equals(":all") && m2498a(":all", element, aVar);
        } else if (!this.f65820d.containsKey(a)) {
            return true;
        } else {
            Map<C21207a, Set<C21209c>> map = this.f65820d.get(a);
            return !map.containsKey(a2) || m2496a(element, aVar, map.get(a2));
        }
    }

    /* renamed from: a */
    private boolean m2496a(Element element, C21226a aVar, Set<C21209c> set) {
        String b = element.mo2005b(aVar.getKey());
        if (b.length() == 0) {
            b = aVar.getValue();
        }
        if (!this.f65821e) {
            aVar.setValue(b);
        }
        for (C21209c cVar : set) {
            String cVar2 = cVar.toString();
            if (!cVar2.equals("#")) {
                if (C21200b.m2531a(b).startsWith(cVar2 + C16737c.f52579I)) {
                    return true;
                }
            } else if (m2487c(b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private boolean m2487c(String str) {
        return str.startsWith("#") && !str.matches(".*\\s.*");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C21227b m2492b(String str) {
        C21227b bVar = new C21227b();
        C21210d a = C21210d.m2481a(str);
        if (this.f65819c.containsKey(a)) {
            for (Map.Entry<C21207a, C21208b> entry : this.f65819c.get(a).entrySet()) {
                bVar.m2121b(entry.getKey().toString(), entry.getValue().toString());
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.jsoup.b.b$d */
    /* loaded from: classes.dex */
    public static class C21210d extends AbstractC21211e {
        C21210d(String str) {
            super(str);
        }

        /* renamed from: a */
        static C21210d m2481a(String str) {
            return new C21210d(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.jsoup.b.b$a */
    /* loaded from: classes.dex */
    public static class C21207a extends AbstractC21211e {
        C21207a(String str) {
            super(str);
        }

        /* renamed from: a */
        static C21207a m2484a(String str) {
            return new C21207a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.jsoup.b.b$b */
    /* loaded from: classes.dex */
    public static class C21208b extends AbstractC21211e {
        C21208b(String str) {
            super(str);
        }

        /* renamed from: a */
        static C21208b m2483a(String str) {
            return new C21208b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.jsoup.b.b$c */
    /* loaded from: classes.dex */
    public static class C21209c extends AbstractC21211e {
        C21209c(String str) {
            super(str);
        }

        /* renamed from: a */
        static C21209c m2482a(String str) {
            return new C21209c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.jsoup.b.b$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC21211e {

        /* renamed from: a */
        private String f65822a;

        AbstractC21211e(String str) {
            C21220c.m2337a((Object) str);
            this.f65822a = str;
        }

        public int hashCode() {
            String str = this.f65822a;
            return 31 + (str == null ? 0 : str.hashCode());
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            AbstractC21211e eVar = (AbstractC21211e) obj;
            String str = this.f65822a;
            if (str == null) {
                return eVar.f65822a == null;
            }
            return str.equals(eVar.f65822a);
        }

        public String toString() {
            return this.f65822a;
        }
    }
}
