package b.b.a.c;

import com.koushikdutta.async.http.Multimap;
import com.koushikdutta.async.util.TaggedList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final Multimap f89a = new Multimap() { // from class: com.koushikdutta.async.http.Headers$1
        @Override // com.koushikdutta.async.http.Multimap
        public List<String> a() {
            return new TaggedList();
        }
    };

    public b() {
    }

    public b(Map<String, List<String>> map) {
        for (String str : map.keySet()) {
            if (str != null) {
                a(str, map.get(str));
            }
        }
    }

    public b a(String str) {
        if (str != null) {
            String[] split = str.trim().split(":", 2);
            if (split.length == 2) {
                a(split[0].trim(), split[1].trim());
            } else {
                a(split[0].trim(), "");
            }
        }
        return this;
    }

    public b a(String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.US);
        this.f89a.a(lowerCase, str2);
        ((TaggedList) this.f89a.get(lowerCase)).a(str);
        return this;
    }

    public b a(String str, List<String> list) {
        for (String str2 : list) {
            a(str, str2);
        }
        return this;
    }

    public Multimap a() {
        return this.f89a;
    }

    public b b(String str, String str2) {
        if (str2 == null || (!str2.contains("\n") && !str2.contains("\r"))) {
            String lowerCase = str.toLowerCase(Locale.US);
            this.f89a.b(lowerCase, str2);
            ((TaggedList) this.f89a.get(lowerCase)).a(str);
            return this;
        }
        throw new IllegalArgumentException("value must not contain a new line or line feed");
    }

    public String b(String str) {
        return this.f89a.b(str.toLowerCase(Locale.US));
    }

    public StringBuilder b() {
        StringBuilder sb = new StringBuilder(256);
        for (String str : this.f89a.keySet()) {
            TaggedList taggedList = (TaggedList) this.f89a.get(str);
            Iterator<T> it2 = taggedList.iterator();
            while (it2.hasNext()) {
                sb.append((String) taggedList.a());
                sb.append(": ");
                sb.append((String) it2.next());
                sb.append("\r\n");
            }
        }
        sb.append("\r\n");
        return sb;
    }

    public String c(String str) {
        List<String> d = d(str.toLowerCase(Locale.US));
        if (d == null || d.size() == 0) {
            return null;
        }
        return d.get(0);
    }

    public List<String> d(String str) {
        return this.f89a.remove(str.toLowerCase(Locale.US));
    }

    public String e(String str) {
        StringBuilder b2 = b();
        return b2.insert(0, str + "\r\n").toString();
    }

    public String toString() {
        return b().toString();
    }
}
