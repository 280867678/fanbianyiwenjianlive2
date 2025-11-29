package p007b.p012b.p013a.p016c;

import com.koushikdutta.async.http.Headers$1;
import com.koushikdutta.async.http.Multimap;
import com.koushikdutta.async.util.TaggedList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: b.b.a.c.b */
public class C0642b {

    /* renamed from: a */
    public final Multimap f213a = new Headers$1(this);

    public C0642b() {
    }

    public C0642b(Map<String, List<String>> map) {
        for (String str : map.keySet()) {
            if (str != null) {
                mo11330a(str, map.get(str));
            }
        }
    }

    /* renamed from: a */
    public C0642b mo11328a(String str) {
        if (str != null) {
            String[] split = str.trim().split(":", 2);
            if (split.length == 2) {
                mo11329a(split[0].trim(), split[1].trim());
            } else {
                mo11329a(split[0].trim(), "");
            }
        }
        return this;
    }

    /* renamed from: a */
    public C0642b mo11329a(String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.US);
        this.f213a.mo34572a(lowerCase, str2);
        ((TaggedList) this.f213a.get(lowerCase)).mo34613a(str);
        return this;
    }

    /* renamed from: a */
    public C0642b mo11330a(String str, List<String> list) {
        for (String str2 : list) {
            mo11329a(str, str2);
        }
        return this;
    }

    /* renamed from: a */
    public Multimap mo11331a() {
        return this.f213a;
    }

    /* renamed from: b */
    public C0642b mo11332b(String str, String str2) {
        if (str2 == null || (!str2.contains("\n") && !str2.contains("\r"))) {
            String lowerCase = str.toLowerCase(Locale.US);
            this.f213a.mo34574b(lowerCase, str2);
            ((TaggedList) this.f213a.get(lowerCase)).mo34613a(str);
            return this;
        }
        throw new IllegalArgumentException("value must not contain a new line or line feed");
    }

    /* renamed from: b */
    public String mo11333b(String str) {
        return this.f213a.mo34573b(str.toLowerCase(Locale.US));
    }

    /* renamed from: b */
    public StringBuilder mo11334b() {
        StringBuilder sb = new StringBuilder(256);
        for (String str : this.f213a.keySet()) {
            TaggedList taggedList = (TaggedList) this.f213a.get(str);
            Iterator it = taggedList.iterator();
            while (it.hasNext()) {
                sb.append((String) taggedList.mo34612a());
                sb.append(": ");
                sb.append((String) it.next());
                sb.append("\r\n");
            }
        }
        sb.append("\r\n");
        return sb;
    }

    /* renamed from: c */
    public String mo11335c(String str) {
        List<String> d = mo11336d(str.toLowerCase(Locale.US));
        if (d == null || d.size() == 0) {
            return null;
        }
        return d.get(0);
    }

    /* renamed from: d */
    public List<String> mo11336d(String str) {
        return (List) this.f213a.remove(str.toLowerCase(Locale.US));
    }

    /* renamed from: e */
    public String mo11337e(String str) {
        StringBuilder b = mo11334b();
        return b.insert(0, str + "\r\n").toString();
    }

    public String toString() {
        return mo11334b().toString();
    }
}
