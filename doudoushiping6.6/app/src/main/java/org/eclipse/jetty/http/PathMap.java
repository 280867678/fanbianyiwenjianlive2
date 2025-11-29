package org.eclipse.jetty.http;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.StringMap;

/* loaded from: classes.dex */
public class PathMap extends HashMap implements Externalizable {

    /* renamed from: a */
    private static String f63284a = ":,";
    C20526a _default;
    List _defaultSingletonList;
    final Set _entrySet;
    final StringMap _exactMap;
    boolean _nodefault;
    C20526a _prefixDefault;
    final StringMap _prefixMap;
    final StringMap _suffixMap;

    public static void setPathSpecSeparators(String str) {
        f63284a = str;
    }

    public PathMap() {
        super(11);
        this._prefixMap = new StringMap();
        this._suffixMap = new StringMap();
        this._exactMap = new StringMap();
        this._defaultSingletonList = null;
        this._prefixDefault = null;
        this._default = null;
        this._nodefault = false;
        this._entrySet = entrySet();
    }

    public PathMap(boolean z) {
        super(11);
        this._prefixMap = new StringMap();
        this._suffixMap = new StringMap();
        this._exactMap = new StringMap();
        this._defaultSingletonList = null;
        this._prefixDefault = null;
        this._default = null;
        this._nodefault = false;
        this._entrySet = entrySet();
        this._nodefault = z;
    }

    public PathMap(int i) {
        super(i);
        this._prefixMap = new StringMap();
        this._suffixMap = new StringMap();
        this._exactMap = new StringMap();
        this._defaultSingletonList = null;
        this._prefixDefault = null;
        this._default = null;
        this._nodefault = false;
        this._entrySet = entrySet();
    }

    public PathMap(Map map) {
        this._prefixMap = new StringMap();
        this._suffixMap = new StringMap();
        this._exactMap = new StringMap();
        this._defaultSingletonList = null;
        this._prefixDefault = null;
        this._default = null;
        this._nodefault = false;
        putAll(map);
        this._entrySet = entrySet();
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(new HashMap(this));
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        putAll((HashMap) objectInput.readObject());
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        String obj3 = obj.toString();
        if ("".equals(obj3.trim())) {
            C20526a aVar = new C20526a("", obj2);
            aVar.m5803a("");
            this._exactMap.put("", (Object) aVar);
            return super.put("", obj2);
        }
        StringTokenizer stringTokenizer = new StringTokenizer(obj3, f63284a);
        Object obj4 = null;
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.startsWith("/") || nextToken.startsWith("*.")) {
                Object put = super.put(nextToken, obj2);
                C20526a aVar2 = new C20526a(nextToken, obj2);
                if (aVar2.getKey().equals(nextToken)) {
                    if (nextToken.equals("/*")) {
                        this._prefixDefault = aVar2;
                    } else if (nextToken.endsWith("/*")) {
                        String substring = nextToken.substring(0, nextToken.length() - 2);
                        aVar2.m5803a(substring);
                        this._prefixMap.put(substring, (Object) aVar2);
                        this._exactMap.put(substring, (Object) aVar2);
                        this._exactMap.put(nextToken.substring(0, nextToken.length() - 1), (Object) aVar2);
                    } else if (nextToken.startsWith("*.")) {
                        this._suffixMap.put(nextToken.substring(2), (Object) aVar2);
                    } else if (!nextToken.equals("/")) {
                        aVar2.m5803a(nextToken);
                        this._exactMap.put(nextToken, (Object) aVar2);
                    } else if (this._nodefault) {
                        this._exactMap.put(nextToken, (Object) aVar2);
                    } else {
                        this._default = aVar2;
                        this._defaultSingletonList = Collections.singletonList(this._default);
                    }
                }
                obj4 = put;
            } else {
                throw new IllegalArgumentException("PathSpec " + nextToken + ". must start with '/' or '*.'");
            }
        }
        return obj4;
    }

    public Object match(String str) {
        C20526a match = getMatch(str);
        if (match != null) {
            return match.getValue();
        }
        return null;
    }

    public C20526a getMatch(String str) {
        Map.Entry entry;
        Map.Entry entry2;
        Map.Entry entry3;
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i = 0;
        if (length == 1 && str.charAt(0) == '/' && (entry3 = (Map.Entry) this._exactMap.get("")) != null) {
            return (C20526a) entry3;
        }
        Map.Entry entry4 = this._exactMap.getEntry(str, 0, length);
        if (entry4 != null) {
            return (C20526a) entry4.getValue();
        }
        int i2 = length;
        do {
            i2 = str.lastIndexOf(47, i2 - 1);
            if (i2 >= 0) {
                entry2 = this._prefixMap.getEntry(str, 0, i2);
            } else {
                C20526a aVar = this._prefixDefault;
                if (aVar != null) {
                    return aVar;
                }
                do {
                    i = str.indexOf(46, i + 1);
                    if (i <= 0) {
                        return this._default;
                    }
                    entry = this._suffixMap.getEntry(str, i + 1, (length - i) - 1);
                } while (entry == null);
                return (C20526a) entry.getValue();
            }
        } while (entry2 == null);
        return (C20526a) entry2.getValue();
    }

    public Object getLazyMatches(String str) {
        Object obj = null;
        if (str == null) {
            return LazyList.getList(null);
        }
        int length = str.length();
        int i = 0;
        Map.Entry entry = this._exactMap.getEntry(str, 0, length);
        if (entry != null) {
            obj = LazyList.add(null, entry.getValue());
        }
        int i2 = length - 1;
        while (true) {
            i2 = str.lastIndexOf(47, i2 - 1);
            if (i2 < 0) {
                break;
            }
            Map.Entry entry2 = this._prefixMap.getEntry(str, 0, i2);
            if (entry2 != null) {
                obj = LazyList.add(obj, entry2.getValue());
            }
        }
        C20526a aVar = this._prefixDefault;
        if (aVar != null) {
            obj = LazyList.add(obj, aVar);
        }
        while (true) {
            i = str.indexOf(46, i + 1);
            if (i <= 0) {
                break;
            }
            Map.Entry entry3 = this._suffixMap.getEntry(str, i + 1, (length - i) - 1);
            if (entry3 != null) {
                obj = LazyList.add(obj, entry3.getValue());
            }
        }
        C20526a aVar2 = this._default;
        if (aVar2 == null) {
            return obj;
        }
        if (obj == null) {
            return this._defaultSingletonList;
        }
        return LazyList.add(obj, aVar2);
    }

    public List getMatches(String str) {
        return LazyList.getList(getLazyMatches(str));
    }

    public boolean containsMatch(String str) {
        C20526a match = getMatch(str);
        return match != null && !match.equals(this._default);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        if (obj != null) {
            String str = (String) obj;
            if (str.equals("/*")) {
                this._prefixDefault = null;
            } else if (str.endsWith("/*")) {
                this._prefixMap.remove(str.substring(0, str.length() - 2));
                this._exactMap.remove(str.substring(0, str.length() - 1));
                this._exactMap.remove(str.substring(0, str.length() - 2));
            } else if (str.startsWith("*.")) {
                this._suffixMap.remove(str.substring(2));
            } else if (str.equals("/")) {
                this._default = null;
                this._defaultSingletonList = null;
            } else {
                this._exactMap.remove(str);
            }
        }
        return super.remove(obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        this._exactMap.clear();
        this._prefixMap.clear();
        this._suffixMap.clear();
        this._default = null;
        this._defaultSingletonList = null;
        super.clear();
    }

    public static boolean match(String str, String str2) throws IllegalArgumentException {
        return match(str, str2, false);
    }

    public static boolean match(String str, String str2, boolean z) throws IllegalArgumentException {
        char charAt = str.charAt(0);
        if (charAt == '/') {
            if ((!z && str.length() == 1) || str.equals(str2) || m5805a(str, str2)) {
                return true;
            }
        } else if (charAt == '*') {
            return str2.regionMatches((str2.length() - str.length()) + 1, str, 1, str.length() - 1);
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m5805a(String str, String str2) {
        int length = str.length() - 2;
        return str.endsWith("/*") && str2.regionMatches(0, str, 0, length) && (str2.length() == length || '/' == str2.charAt(length));
    }

    public static String pathMatch(String str, String str2) {
        char charAt = str.charAt(0);
        if (charAt == '/') {
            if (str.length() == 1 || str.equals(str2)) {
                return str2;
            }
            if (m5805a(str, str2)) {
                return str2.substring(0, str.length() - 2);
            }
            return null;
        } else if (charAt != '*' || !str2.regionMatches(str2.length() - (str.length() - 1), str, 1, str.length() - 1)) {
            return null;
        } else {
            return str2;
        }
    }

    public static String pathInfo(String str, String str2) {
        if ("".equals(str)) {
            return str2;
        }
        if (str.charAt(0) != '/' || str.length() == 1) {
            return null;
        }
        boolean a = m5805a(str, str2);
        if ((!str.equals(str2) || a) && a && str2.length() != str.length() - 2) {
            return str2.substring(str.length() - 2);
        }
        return null;
    }

    public static String relativePath(String str, String str2, String str3) {
        String pathInfo = pathInfo(str2, str3);
        if (pathInfo == null) {
            pathInfo = str3;
        }
        if (pathInfo.startsWith("./")) {
            pathInfo = pathInfo.substring(2);
        }
        if (str.endsWith("/")) {
            if (pathInfo.startsWith("/")) {
                return str + pathInfo.substring(1);
            }
            return str + pathInfo;
        } else if (pathInfo.startsWith("/")) {
            return str + pathInfo;
        } else {
            return str + "/" + pathInfo;
        }
    }

    /* renamed from: org.eclipse.jetty.http.PathMap$a */
    /* loaded from: classes.dex */
    public static class C20526a implements Map.Entry {

        /* renamed from: a */
        private final Object f63285a;

        /* renamed from: b */
        private final Object f63286b;

        /* renamed from: c */
        private String f63287c;

        /* renamed from: d */
        private transient String f63288d;

        C20526a(Object obj, Object obj2) {
            this.f63285a = obj;
            this.f63286b = obj2;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f63285a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f63286b;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException();
        }

        public String toString() {
            if (this.f63288d == null) {
                this.f63288d = this.f63285a + "=" + this.f63286b;
            }
            return this.f63288d;
        }

        /* renamed from: a */
        public String m5804a() {
            return this.f63287c;
        }

        /* renamed from: a */
        void m5803a(String str) {
            this.f63287c = str;
        }
    }
}
