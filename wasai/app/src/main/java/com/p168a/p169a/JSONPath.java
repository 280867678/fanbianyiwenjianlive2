package com.p168a.p169a;

import com.p168a.p169a.p172c.ParserConfig;
import com.p168a.p169a.p174d.FieldSerializer;
import com.p168a.p169a.p174d.JavaBeanSerializer;
import com.p168a.p169a.p174d.ObjectSerializer;
import com.p168a.p169a.p174d.SerializeConfig;
import com.p168a.p169a.p177f.IOUtils;
import com.p168a.p169a.p177f.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import org.slf4j.Marker;

/* renamed from: com.a.a.g */
/* loaded from: classes.dex */
public class JSONPath implements JSONAware {

    /* renamed from: a */
    private static int f7876a = 1024;

    /* renamed from: b */
    private static ConcurrentMap<String, JSONPath> f7877b = new ConcurrentHashMap(128, 0.75f, 1);

    /* renamed from: c */
    private final String f7878c;

    /* renamed from: d */
    private AbstractC1745s[] f7879d;

    /* renamed from: e */
    private SerializeConfig f7880e;

    /* renamed from: f */
    private ParserConfig f7881f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$c */
    /* loaded from: classes.dex */
    public interface AbstractC1729c {
        /* renamed from: a */
        boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$o */
    /* loaded from: classes.dex */
    public enum EnumC1741o {
        EQ,
        NE,
        GT,
        GE,
        LT,
        LE,
        LIKE,
        NOT_LIKE,
        RLIKE,
        NOT_RLIKE,
        IN,
        NOT_IN,
        BETWEEN,
        NOT_BETWEEN
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$s */
    /* loaded from: classes.dex */
    public interface AbstractC1745s {
        /* renamed from: a */
        Object mo16826a(JSONPath gVar, Object obj, Object obj2);
    }

    public JSONPath(String str) {
        this(str, SerializeConfig.m17049a(), ParserConfig.m17146a());
    }

    public JSONPath(String str, SerializeConfig axVar, ParserConfig iVar) {
        if (str == null || str.length() == 0) {
            throw new JSONPathException("json-path can not be null or empty");
        }
        this.f7878c = str;
        this.f7880e = axVar;
        this.f7881f = iVar;
    }

    /* renamed from: b */
    protected void m16847b() {
        if (this.f7879d == null) {
            if (Marker.ANY_MARKER.equals(this.f7878c)) {
                this.f7879d = new AbstractC1745s[]{C1750x.f7947a};
            } else {
                this.f7879d = new C1735i(this.f7878c).m16829j();
            }
        }
    }

    /* renamed from: a */
    public Object m16853a(Object obj) {
        if (obj == null) {
            return null;
        }
        m16847b();
        int i = 0;
        Object obj2 = obj;
        while (true) {
            AbstractC1745s[] sVarArr = this.f7879d;
            if (i >= sVarArr.length) {
                return obj2;
            }
            obj2 = sVarArr[i].mo16826a(this, obj, obj2);
            i++;
        }
    }

    /* renamed from: a */
    public static Object m16851a(Object obj, String str) {
        return m16848a(str).m16853a(obj);
    }

    /* renamed from: a */
    public static JSONPath m16848a(String str) {
        if (str != null) {
            JSONPath gVar = f7877b.get(str);
            if (gVar != null) {
                return gVar;
            }
            JSONPath gVar2 = new JSONPath(str);
            if (f7877b.size() >= f7876a) {
                return gVar2;
            }
            f7877b.putIfAbsent(str, gVar2);
            return f7877b.get(str);
        }
        throw new JSONPathException("jsonpath can not be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$i */
    /* loaded from: classes.dex */
    public static class C1735i {

        /* renamed from: a */
        private final String f7900a;

        /* renamed from: b */
        private int f7901b;

        /* renamed from: c */
        private char f7902c;

        /* renamed from: d */
        private int f7903d;

        /* renamed from: a */
        static boolean m16842a(char c) {
            return c == '-' || c == '+' || (c >= '0' && c <= '9');
        }

        public C1735i(String str) {
            this.f7900a = str;
            m16843a();
        }

        /* renamed from: a */
        void m16843a() {
            String str = this.f7900a;
            int i = this.f7901b;
            this.f7901b = i + 1;
            this.f7902c = str.charAt(i);
        }

        /* renamed from: b */
        boolean m16838b() {
            return this.f7901b >= this.f7900a.length();
        }

        /* renamed from: c */
        AbstractC1745s m16836c() {
            char c;
            boolean z = true;
            if (this.f7903d == 0 && this.f7900a.length() == 1) {
                if (m16842a(this.f7902c)) {
                    return new C1727a(this.f7902c - '0');
                }
                char c2 = this.f7902c;
                if ((c2 >= 'a' && c2 <= 'z') || ((c = this.f7902c) >= 'A' && c <= 'Z')) {
                    return new C1742p(Character.toString(this.f7902c), false);
                }
            }
            while (!m16838b()) {
                m16835d();
                char c3 = this.f7902c;
                if (c3 == '$') {
                    m16843a();
                } else if (c3 == '.' || c3 == '/') {
                    char c4 = this.f7902c;
                    m16843a();
                    if (c4 == '.' && this.f7902c == '.') {
                        m16843a();
                    } else {
                        z = false;
                    }
                    char c5 = this.f7902c;
                    if (c5 == '*') {
                        if (!m16838b()) {
                            m16843a();
                        }
                        return C1750x.f7947a;
                    } else if (m16842a(c5)) {
                        return m16839a(false);
                    } else {
                        String h = m16831h();
                        if (this.f7902c != '(') {
                            return new C1742p(h, z);
                        }
                        m16843a();
                        if (this.f7902c == ')') {
                            if (!m16838b()) {
                                m16843a();
                            }
                            if ("size".equals(h)) {
                                return C1746t.f7937a;
                            }
                            throw new UnsupportedOperationException();
                        }
                        throw new UnsupportedOperationException();
                    }
                } else if (c3 == '[') {
                    return m16839a(true);
                } else {
                    if (this.f7903d == 0) {
                        return new C1742p(m16831h(), false);
                    }
                    throw new UnsupportedOperationException();
                }
            }
            return null;
        }

        /* renamed from: d */
        public final void m16835d() {
            while (true) {
                char c = this.f7902c;
                if (c > ' ') {
                    return;
                }
                if (c == ' ' || c == '\r' || c == '\n' || c == '\t' || c == '\f' || c == '\b') {
                    m16843a();
                } else {
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
            r0 = r14.f7901b - 1;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        com.p168a.p169a.JSONPath.AbstractC1745s m16839a(boolean r15) {
            /*
                Method dump skipped, instructions count: 1147
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.JSONPath.C1735i.m16839a(boolean):com.a.a.g$s");
        }

        /* renamed from: e */
        protected long m16834e() {
            int i = this.f7901b - 1;
            char c = this.f7902c;
            if (c == '+' || c == '-') {
                m16843a();
            }
            while (true) {
                char c2 = this.f7902c;
                if (c2 < '0' || c2 > '9') {
                    break;
                }
                m16843a();
            }
            return Long.parseLong(this.f7900a.substring(i, this.f7901b - 1));
        }

        /* renamed from: a */
        protected double m16841a(long j) {
            int i = this.f7901b - 1;
            m16843a();
            while (true) {
                char c = this.f7902c;
                if (c < '0' || c > '9') {
                    break;
                }
                m16843a();
            }
            return Double.parseDouble(this.f7900a.substring(i, this.f7901b - 1)) + j;
        }

        /* renamed from: f */
        protected Object m16833f() {
            m16835d();
            if (m16842a(this.f7902c)) {
                return Long.valueOf(m16834e());
            }
            char c = this.f7902c;
            if (c == '\"' || c == '\'') {
                return m16830i();
            }
            if (c != 'n') {
                throw new UnsupportedOperationException();
            } else if ("null".equals(m16831h())) {
                return null;
            } else {
                throw new JSONPathException(this.f7900a);
            }
        }

        /* renamed from: g */
        protected EnumC1741o m16832g() {
            EnumC1741o oVar;
            char c = this.f7902c;
            if (c == '=') {
                m16843a();
                oVar = EnumC1741o.EQ;
            } else if (c == '!') {
                m16843a();
                m16837b('=');
                oVar = EnumC1741o.NE;
            } else if (c == '<') {
                m16843a();
                if (this.f7902c == '=') {
                    m16843a();
                    oVar = EnumC1741o.LE;
                } else {
                    oVar = EnumC1741o.LT;
                }
            } else if (c == '>') {
                m16843a();
                if (this.f7902c == '=') {
                    m16843a();
                    oVar = EnumC1741o.GE;
                } else {
                    oVar = EnumC1741o.GT;
                }
            } else {
                oVar = null;
            }
            if (oVar != null) {
                return oVar;
            }
            String h = m16831h();
            if ("not".equalsIgnoreCase(h)) {
                m16835d();
                String h2 = m16831h();
                if ("like".equalsIgnoreCase(h2)) {
                    return EnumC1741o.NOT_LIKE;
                }
                if ("rlike".equalsIgnoreCase(h2)) {
                    return EnumC1741o.NOT_RLIKE;
                }
                if ("in".equalsIgnoreCase(h2)) {
                    return EnumC1741o.NOT_IN;
                }
                if ("between".equalsIgnoreCase(h2)) {
                    return EnumC1741o.NOT_BETWEEN;
                }
                throw new UnsupportedOperationException();
            } else if ("like".equalsIgnoreCase(h)) {
                return EnumC1741o.LIKE;
            } else {
                if ("rlike".equalsIgnoreCase(h)) {
                    return EnumC1741o.RLIKE;
                }
                if ("in".equalsIgnoreCase(h)) {
                    return EnumC1741o.IN;
                }
                if ("between".equalsIgnoreCase(h)) {
                    return EnumC1741o.BETWEEN;
                }
                throw new UnsupportedOperationException();
            }
        }

        /* renamed from: h */
        String m16831h() {
            m16835d();
            char c = this.f7902c;
            if (c == '\\' || IOUtils.m16933a(c)) {
                StringBuilder sb = new StringBuilder();
                while (!m16838b()) {
                    char c2 = this.f7902c;
                    if (c2 == '\\') {
                        m16843a();
                        sb.append(this.f7902c);
                        if (m16838b()) {
                            break;
                        }
                        m16843a();
                    } else if (!IOUtils.m16924b(c2)) {
                        break;
                    } else {
                        sb.append(this.f7902c);
                        m16843a();
                    }
                }
                if (m16838b() && IOUtils.m16924b(this.f7902c)) {
                    sb.append(this.f7902c);
                }
                return sb.toString();
            }
            throw new JSONPathException("illeal jsonpath syntax. " + this.f7900a);
        }

        /* renamed from: i */
        String m16830i() {
            char c = this.f7902c;
            m16843a();
            int i = this.f7901b - 1;
            while (this.f7902c != c && !m16838b()) {
                m16843a();
            }
            String substring = this.f7900a.substring(i, m16838b() ? this.f7901b : this.f7901b - 1);
            m16837b(c);
            return substring;
        }

        /* renamed from: b */
        void m16837b(char c) {
            if (this.f7902c != c) {
                throw new JSONPathException("expect '" + c + ", but '" + this.f7902c + "'");
            } else if (!m16838b()) {
                m16843a();
            }
        }

        /* renamed from: j */
        public AbstractC1745s[] m16829j() {
            String str = this.f7900a;
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException();
            }
            AbstractC1745s[] sVarArr = new AbstractC1745s[8];
            while (true) {
                AbstractC1745s c = m16836c();
                if (c == null) {
                    break;
                }
                int i = this.f7903d;
                if (i == sVarArr.length) {
                    AbstractC1745s[] sVarArr2 = new AbstractC1745s[(i * 3) / 2];
                    System.arraycopy(sVarArr, 0, sVarArr2, 0, i);
                    sVarArr = sVarArr2;
                }
                int i2 = this.f7903d;
                this.f7903d = i2 + 1;
                sVarArr[i2] = c;
            }
            int i3 = this.f7903d;
            if (i3 == sVarArr.length) {
                return sVarArr;
            }
            AbstractC1745s[] sVarArr3 = new AbstractC1745s[i3];
            System.arraycopy(sVarArr, 0, sVarArr3, 0, i3);
            return sVarArr3;
        }

        /* renamed from: a */
        AbstractC1745s m16840a(String str) {
            int length = str.length();
            int i = 0;
            char charAt = str.charAt(0);
            int i2 = 1;
            int i3 = length - 1;
            char charAt2 = str.charAt(i3);
            int indexOf = str.indexOf(44);
            int i4 = -1;
            if (str.length() <= 2 || charAt != '\'' || charAt2 != '\'') {
                int indexOf2 = str.indexOf(58);
                if (indexOf == -1 && indexOf2 == -1) {
                    if (!TypeUtils.m16892a(str)) {
                        return new C1742p(str, false);
                    }
                    try {
                        return new C1727a(Integer.parseInt(str));
                    } catch (NumberFormatException unused) {
                        return new C1742p(str, false);
                    }
                } else if (indexOf != -1) {
                    String[] split = str.split(",");
                    int[] iArr = new int[split.length];
                    while (i < split.length) {
                        iArr[i] = Integer.parseInt(split[i]);
                        i++;
                    }
                    return new C1737k(iArr);
                } else if (indexOf2 != -1) {
                    String[] split2 = str.split(":");
                    int[] iArr2 = new int[split2.length];
                    for (int i5 = 0; i5 < split2.length; i5++) {
                        String str2 = split2[i5];
                        if (str2.length() != 0) {
                            iArr2[i5] = Integer.parseInt(str2);
                        } else if (i5 == 0) {
                            iArr2[i5] = 0;
                        } else {
                            throw new UnsupportedOperationException();
                        }
                    }
                    int i6 = iArr2[0];
                    if (iArr2.length > 1) {
                        i4 = iArr2[1];
                    }
                    if (iArr2.length == 3) {
                        i2 = iArr2[2];
                    }
                    if (i4 >= 0 && i4 < i6) {
                        throw new UnsupportedOperationException("end must greater than or equals start. start " + i6 + ",  end " + i4);
                    } else if (i2 > 0) {
                        return new C1743q(i6, i4, i2);
                    } else {
                        throw new UnsupportedOperationException("step must greater than zero : " + i2);
                    }
                } else {
                    throw new UnsupportedOperationException();
                }
            } else if (indexOf == -1) {
                return new C1742p(str.substring(1, i3), false);
            } else {
                String[] split3 = str.split(",");
                String[] strArr = new String[split3.length];
                while (i < split3.length) {
                    String str3 = split3[i];
                    strArr[i] = str3.substring(1, str3.length() - 1);
                    i++;
                }
                return new C1738l(strArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$t */
    /* loaded from: classes.dex */
    public static class C1746t implements AbstractC1745s {

        /* renamed from: a */
        public static final C1746t f7937a = new C1746t();

        C1746t() {
        }

        /* renamed from: b */
        public Integer mo16826a(JSONPath gVar, Object obj, Object obj2) {
            return Integer.valueOf(gVar.m16844c(obj2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$p */
    /* loaded from: classes.dex */
    public static class C1742p implements AbstractC1745s {

        /* renamed from: a */
        private final String f7929a;

        /* renamed from: b */
        private final boolean f7930b;

        public C1742p(String str, boolean z) {
            this.f7929a = str;
            this.f7930b = z;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1745s
        /* renamed from: a */
        public Object mo16826a(JSONPath gVar, Object obj, Object obj2) {
            if (!this.f7930b) {
                return gVar.m16849a(obj2, this.f7929a, true);
            }
            ArrayList arrayList = new ArrayList();
            gVar.m16850a(obj2, this.f7929a, arrayList);
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$l */
    /* loaded from: classes.dex */
    public static class C1738l implements AbstractC1745s {

        /* renamed from: a */
        private final String[] f7911a;

        public C1738l(String[] strArr) {
            this.f7911a = strArr;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1745s
        /* renamed from: a */
        public Object mo16826a(JSONPath gVar, Object obj, Object obj2) {
            ArrayList arrayList = new ArrayList(this.f7911a.length);
            for (String str : this.f7911a) {
                arrayList.add(gVar.m16849a(obj2, str, true));
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$x */
    /* loaded from: classes.dex */
    public static class C1750x implements AbstractC1745s {

        /* renamed from: a */
        public static C1750x f7947a = new C1750x();

        C1750x() {
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1745s
        /* renamed from: a */
        public Object mo16826a(JSONPath gVar, Object obj, Object obj2) {
            return gVar.m16845b(obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$a */
    /* loaded from: classes.dex */
    public static class C1727a implements AbstractC1745s {

        /* renamed from: a */
        private final int f7882a;

        public C1727a(int i) {
            this.f7882a = i;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1745s
        /* renamed from: a */
        public Object mo16826a(JSONPath gVar, Object obj, Object obj2) {
            return gVar.m16852a(obj2, this.f7882a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$k */
    /* loaded from: classes.dex */
    public static class C1737k implements AbstractC1745s {

        /* renamed from: a */
        private final int[] f7910a;

        public C1737k(int[] iArr) {
            this.f7910a = iArr;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1745s
        /* renamed from: a */
        public Object mo16826a(JSONPath gVar, Object obj, Object obj2) {
            ArrayList arrayList = new ArrayList(this.f7910a.length);
            int i = 0;
            while (true) {
                int[] iArr = this.f7910a;
                if (i >= iArr.length) {
                    return arrayList;
                }
                arrayList.add(gVar.m16852a(obj2, iArr[i]));
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$q */
    /* loaded from: classes.dex */
    public static class C1743q implements AbstractC1745s {

        /* renamed from: a */
        private final int f7931a;

        /* renamed from: b */
        private final int f7932b;

        /* renamed from: c */
        private final int f7933c;

        public C1743q(int i, int i2, int i3) {
            this.f7931a = i;
            this.f7932b = i2;
            this.f7933c = i3;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1745s
        /* renamed from: a */
        public Object mo16826a(JSONPath gVar, Object obj, Object obj2) {
            int intValue = C1746t.f7937a.mo16826a(gVar, obj, obj2).intValue();
            int i = this.f7931a;
            if (i < 0) {
                i += intValue;
            }
            int i2 = this.f7932b;
            if (i2 < 0) {
                i2 += intValue;
            }
            int i3 = ((i2 - i) / this.f7933c) + 1;
            if (i3 == -1) {
                return null;
            }
            ArrayList arrayList = new ArrayList(i3);
            while (i <= i2 && i < intValue) {
                arrayList.add(gVar.m16852a(obj2, i));
                i += this.f7933c;
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$m */
    /* loaded from: classes.dex */
    public static class C1739m implements AbstractC1729c {

        /* renamed from: a */
        private final String f7912a;

        public C1739m(String str) {
            this.f7912a = str;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            return gVar.m16849a(obj3, this.f7912a, false) != null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$n */
    /* loaded from: classes.dex */
    public static class C1740n implements AbstractC1729c {

        /* renamed from: a */
        private final String f7913a;

        public C1740n(String str) {
            this.f7913a = str;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            return gVar.m16849a(obj3, this.f7913a, false) == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$w */
    /* loaded from: classes.dex */
    public static class C1749w implements AbstractC1729c {

        /* renamed from: a */
        private final String f7944a;

        /* renamed from: b */
        private final Object f7945b;

        /* renamed from: c */
        private boolean f7946c;

        public C1749w(String str, Object obj, boolean z) {
            this.f7946c = true;
            if (obj != null) {
                this.f7944a = str;
                this.f7945b = obj;
                this.f7946c = z;
                return;
            }
            throw new IllegalArgumentException("value is null");
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            boolean equals = this.f7945b.equals(gVar.m16849a(obj3, this.f7944a, false));
            return !this.f7946c ? !equals : equals;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$f */
    /* loaded from: classes.dex */
    public static class C1732f implements AbstractC1729c {

        /* renamed from: a */
        private final String f7891a;

        /* renamed from: b */
        private final long[] f7892b;

        /* renamed from: c */
        private final boolean f7893c;

        public C1732f(String str, long[] jArr, boolean z) {
            this.f7891a = str;
            this.f7892b = jArr;
            this.f7893c = z;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            Object a = gVar.m16849a(obj3, this.f7891a, false);
            if (a == null) {
                return false;
            }
            if (a instanceof Number) {
                long longValue = ((Number) a).longValue();
                for (long j : this.f7892b) {
                    if (j == longValue) {
                        return !this.f7893c;
                    }
                }
            }
            return this.f7893c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$e */
    /* loaded from: classes.dex */
    public static class C1731e implements AbstractC1729c {

        /* renamed from: a */
        private final String f7887a;

        /* renamed from: b */
        private final long f7888b;

        /* renamed from: c */
        private final long f7889c;

        /* renamed from: d */
        private final boolean f7890d;

        public C1731e(String str, long j, long j2, boolean z) {
            this.f7887a = str;
            this.f7888b = j;
            this.f7889c = j2;
            this.f7890d = z;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            Object a = gVar.m16849a(obj3, this.f7887a, false);
            if (a == null) {
                return false;
            }
            if (a instanceof Number) {
                long longValue = ((Number) a).longValue();
                if (longValue >= this.f7888b && longValue <= this.f7889c) {
                    return !this.f7890d;
                }
            }
            return this.f7890d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$g */
    /* loaded from: classes.dex */
    public static class C1733g implements AbstractC1729c {

        /* renamed from: a */
        private final String f7894a;

        /* renamed from: b */
        private final Long[] f7895b;

        /* renamed from: c */
        private final boolean f7896c;

        public C1733g(String str, Long[] lArr, boolean z) {
            this.f7894a = str;
            this.f7895b = lArr;
            this.f7896c = z;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            int i = 0;
            Object a = gVar.m16849a(obj3, this.f7894a, false);
            if (a == null) {
                Long[] lArr = this.f7895b;
                int length = lArr.length;
                while (i < length) {
                    if (lArr[i] == null) {
                        return !this.f7896c;
                    }
                    i++;
                }
                return this.f7896c;
            }
            if (a instanceof Number) {
                long longValue = ((Number) a).longValue();
                Long[] lArr2 = this.f7895b;
                int length2 = lArr2.length;
                while (i < length2) {
                    Long l = lArr2[i];
                    if (l != null && l.longValue() == longValue) {
                        return !this.f7896c;
                    }
                    i++;
                }
            }
            return this.f7896c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$u */
    /* loaded from: classes.dex */
    public static class C1747u implements AbstractC1729c {

        /* renamed from: a */
        private final String f7938a;

        /* renamed from: b */
        private final String[] f7939b;

        /* renamed from: c */
        private final boolean f7940c;

        public C1747u(String str, String[] strArr, boolean z) {
            this.f7938a = str;
            this.f7939b = strArr;
            this.f7940c = z;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            String[] strArr;
            Object a = gVar.m16849a(obj3, this.f7938a, false);
            for (String str : this.f7939b) {
                if (str == a) {
                    return !this.f7940c;
                }
                if (str != null && str.equals(a)) {
                    return !this.f7940c;
                }
            }
            return this.f7940c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$h */
    /* loaded from: classes.dex */
    public static class C1734h implements AbstractC1729c {

        /* renamed from: a */
        private final String f7897a;

        /* renamed from: b */
        private final long f7898b;

        /* renamed from: c */
        private final EnumC1741o f7899c;

        public C1734h(String str, long j, EnumC1741o oVar) {
            this.f7897a = str;
            this.f7898b = j;
            this.f7899c = oVar;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            Object a = gVar.m16849a(obj3, this.f7897a, false);
            if (a == null || !(a instanceof Number)) {
                return false;
            }
            long longValue = ((Number) a).longValue();
            return this.f7899c == EnumC1741o.EQ ? longValue == this.f7898b : this.f7899c == EnumC1741o.NE ? longValue != this.f7898b : this.f7899c == EnumC1741o.GE ? longValue >= this.f7898b : this.f7899c == EnumC1741o.GT ? longValue > this.f7898b : this.f7899c == EnumC1741o.LE ? longValue <= this.f7898b : this.f7899c == EnumC1741o.LT && longValue < this.f7898b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$b */
    /* loaded from: classes.dex */
    public static class C1728b implements AbstractC1729c {

        /* renamed from: a */
        private final String f7883a;

        /* renamed from: b */
        private final double f7884b;

        /* renamed from: c */
        private final EnumC1741o f7885c;

        public C1728b(String str, double d, EnumC1741o oVar) {
            this.f7883a = str;
            this.f7884b = d;
            this.f7885c = oVar;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            Object a = gVar.m16849a(obj3, this.f7883a, false);
            if (a == null || !(a instanceof Number)) {
                return false;
            }
            double doubleValue = ((Number) a).doubleValue();
            return this.f7885c == EnumC1741o.EQ ? doubleValue == this.f7884b : this.f7885c == EnumC1741o.NE ? doubleValue != this.f7884b : this.f7885c == EnumC1741o.GE ? doubleValue >= this.f7884b : this.f7885c == EnumC1741o.GT ? doubleValue > this.f7884b : this.f7885c == EnumC1741o.LE ? doubleValue <= this.f7884b : this.f7885c == EnumC1741o.LT && doubleValue < this.f7884b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$j */
    /* loaded from: classes.dex */
    public static class C1736j implements AbstractC1729c {

        /* renamed from: a */
        private final String f7904a;

        /* renamed from: b */
        private final String f7905b;

        /* renamed from: c */
        private final String f7906c;

        /* renamed from: d */
        private final String[] f7907d;

        /* renamed from: e */
        private final int f7908e;

        /* renamed from: f */
        private final boolean f7909f;

        public C1736j(String str, String str2, String str3, String[] strArr, boolean z) {
            this.f7904a = str;
            this.f7905b = str2;
            this.f7906c = str3;
            this.f7907d = strArr;
            this.f7909f = z;
            int length = str2 != null ? str2.length() + 0 : 0;
            length = str3 != null ? length + str3.length() : length;
            if (strArr != null) {
                for (String str4 : strArr) {
                    length += str4.length();
                }
            }
            this.f7908e = length;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            int i;
            Object a = gVar.m16849a(obj3, this.f7904a, false);
            if (a == null) {
                return false;
            }
            String obj4 = a.toString();
            if (obj4.length() < this.f7908e) {
                return this.f7909f;
            }
            String str = this.f7905b;
            if (str == null) {
                i = 0;
            } else if (!obj4.startsWith(str)) {
                return this.f7909f;
            } else {
                i = this.f7905b.length() + 0;
            }
            String[] strArr = this.f7907d;
            if (strArr != null) {
                for (String str2 : strArr) {
                    int indexOf = obj4.indexOf(str2, i);
                    if (indexOf == -1) {
                        return this.f7909f;
                    }
                    i = indexOf + str2.length();
                }
            }
            String str3 = this.f7906c;
            if (str3 == null || obj4.endsWith(str3)) {
                return !this.f7909f;
            }
            return this.f7909f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$r */
    /* loaded from: classes.dex */
    public static class C1744r implements AbstractC1729c {

        /* renamed from: a */
        private final String f7934a;

        /* renamed from: b */
        private final Pattern f7935b;

        /* renamed from: c */
        private final boolean f7936c;

        public C1744r(String str, String str2, boolean z) {
            this.f7934a = str;
            this.f7935b = Pattern.compile(str2);
            this.f7936c = z;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            Object a = gVar.m16849a(obj3, this.f7934a, false);
            if (a == null) {
                return false;
            }
            boolean matches = this.f7935b.matcher(a.toString()).matches();
            return this.f7936c ? !matches : matches;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$v */
    /* loaded from: classes.dex */
    public static class C1748v implements AbstractC1729c {

        /* renamed from: a */
        private final String f7941a;

        /* renamed from: b */
        private final String f7942b;

        /* renamed from: c */
        private final EnumC1741o f7943c;

        public C1748v(String str, String str2, EnumC1741o oVar) {
            this.f7941a = str;
            this.f7942b = str2;
            this.f7943c = oVar;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1729c
        /* renamed from: a */
        public boolean mo16827a(JSONPath gVar, Object obj, Object obj2, Object obj3) {
            Object a = gVar.m16849a(obj3, this.f7941a, false);
            if (this.f7943c == EnumC1741o.EQ) {
                return this.f7942b.equals(a);
            }
            if (this.f7943c == EnumC1741o.NE) {
                return !this.f7942b.equals(a);
            }
            if (a == null) {
                return false;
            }
            int compareTo = this.f7942b.compareTo(a.toString());
            return this.f7943c == EnumC1741o.GE ? compareTo <= 0 : this.f7943c == EnumC1741o.GT ? compareTo < 0 : this.f7943c == EnumC1741o.LE ? compareTo >= 0 : this.f7943c == EnumC1741o.LT && compareTo > 0;
        }
    }

    /* compiled from: JSONPath.java */
    /* renamed from: com.a.a.g$d */
    /* loaded from: classes.dex */
    public static class C1730d implements AbstractC1745s {

        /* renamed from: a */
        private final AbstractC1729c f7886a;

        public C1730d(AbstractC1729c cVar) {
            this.f7886a = cVar;
        }

        @Override // com.p168a.p169a.JSONPath.AbstractC1745s
        /* renamed from: a */
        public Object mo16826a(JSONPath gVar, Object obj, Object obj2) {
            if (obj2 == null) {
                return null;
            }
            JSONArray bVar = new JSONArray();
            if (obj2 instanceof Iterable) {
                for (Object obj3 : (Iterable) obj2) {
                    if (this.f7886a.mo16827a(gVar, obj, obj2, obj3)) {
                        bVar.add(obj3);
                    }
                }
                return bVar;
            } else if (this.f7886a.mo16827a(gVar, obj, obj2, obj2)) {
                return obj2;
            } else {
                return null;
            }
        }
    }

    /* renamed from: a */
    protected Object m16852a(Object obj, int i) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (i >= 0) {
                if (i < list.size()) {
                    return list.get(i);
                }
                return null;
            } else if (Math.abs(i) <= list.size()) {
                return list.get(list.size() + i);
            } else {
                return null;
            }
        } else if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            if (i >= 0) {
                if (i < length) {
                    return Array.get(obj, i);
                }
                return null;
            } else if (Math.abs(i) <= length) {
                return Array.get(obj, length + i);
            } else {
                return null;
            }
        } else if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get(Integer.valueOf(i));
            return obj2 == null ? map.get(Integer.toString(i)) : obj2;
        } else {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: b */
    protected Collection<Object> m16845b(Object obj) {
        JavaBeanSerializer b = m16846b(obj.getClass());
        if (b != null) {
            try {
                return b.m17062a(obj);
            } catch (Exception e) {
                throw new JSONPathException("jsonpath error, path " + this.f7878c, e);
            }
        } else if (obj instanceof Map) {
            return ((Map) obj).values();
        } else {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: a */
    protected static boolean m16854a(Class<?> cls) {
        return cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class;
    }

    /* renamed from: a */
    protected Object m16849a(Object obj, String str, boolean z) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj2 = map.get(str);
            return (obj2 != null || !"size".equals(str)) ? obj2 : Integer.valueOf(map.size());
        }
        JavaBeanSerializer b = m16846b(obj.getClass());
        if (b != null) {
            try {
                return b.m17061a(obj, str);
            } catch (Exception e) {
                throw new JSONPathException("jsonpath error, path " + this.f7878c + ", segement " + str, e);
            }
        } else if (obj instanceof List) {
            List list = (List) obj;
            if ("size".equals(str)) {
                return Integer.valueOf(list.size());
            }
            JSONArray bVar = new JSONArray(list.size());
            for (int i = 0; i < list.size(); i++) {
                Object a = m16849a(list.get(i), str, z);
                if (a instanceof Collection) {
                    bVar.addAll((Collection) a);
                } else {
                    bVar.add(a);
                }
            }
            return bVar;
        } else {
            if (obj instanceof Enum) {
                Enum r7 = (Enum) obj;
                if ("name".equals(str)) {
                    return r7.name();
                }
                if ("ordinal".equals(str)) {
                    return Integer.valueOf(r7.ordinal());
                }
            }
            if (obj instanceof Calendar) {
                Calendar calendar = (Calendar) obj;
                if ("year".equals(str)) {
                    return Integer.valueOf(calendar.get(1));
                }
                if ("month".equals(str)) {
                    return Integer.valueOf(calendar.get(2));
                }
                if ("day".equals(str)) {
                    return Integer.valueOf(calendar.get(5));
                }
                if ("hour".equals(str)) {
                    return Integer.valueOf(calendar.get(11));
                }
                if ("minute".equals(str)) {
                    return Integer.valueOf(calendar.get(12));
                }
                if ("second".equals(str)) {
                    return Integer.valueOf(calendar.get(13));
                }
            }
            throw new JSONPathException("jsonpath error, path " + this.f7878c + ", segement " + str);
        }
    }

    /* renamed from: a */
    protected void m16850a(Object obj, String str, List<Object> list) {
        if (obj != null) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map.containsKey(str)) {
                    list.add(map.get(str));
                    return;
                }
                for (Object obj2 : map.values()) {
                    m16850a(obj2, str, list);
                }
                return;
            }
            JavaBeanSerializer b = m16846b(obj.getClass());
            if (b != null) {
                try {
                    FieldSerializer a = b.m17060a(str);
                    if (a != null) {
                        try {
                            list.add(a.m16966a(obj));
                        } catch (IllegalAccessException e) {
                            throw new JSONException("getFieldValue error." + str, e);
                        } catch (InvocationTargetException e2) {
                            throw new JSONException("getFieldValue error." + str, e2);
                        }
                    } else {
                        for (Object obj3 : b.m17062a(obj)) {
                            m16850a(obj3, str, list);
                        }
                    }
                } catch (Exception e3) {
                    throw new JSONPathException("jsonpath error, path " + this.f7878c + ", segement " + str, e3);
                }
            } else if (obj instanceof List) {
                List list2 = (List) obj;
                for (int i = 0; i < list2.size(); i++) {
                    m16850a(list2.get(i), str, list);
                }
            }
        }
    }

    /* renamed from: b */
    protected JavaBeanSerializer m16846b(Class<?> cls) {
        ObjectSerializer a = this.f7880e.m17047a(cls);
        if (a instanceof JavaBeanSerializer) {
            return (JavaBeanSerializer) a;
        }
        return null;
    }

    /* renamed from: c */
    int m16844c(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).size();
        }
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length;
        }
        if (obj.getClass().isArray()) {
            return Array.getLength(obj);
        }
        if (obj instanceof Map) {
            int i = 0;
            for (Object obj2 : ((Map) obj).values()) {
                if (obj2 != null) {
                    i++;
                }
            }
            return i;
        }
        JavaBeanSerializer b = m16846b(obj.getClass());
        if (b == null) {
            return -1;
        }
        try {
            return b.m17058b(obj);
        } catch (Exception e) {
            throw new JSONPathException("evalSize error : " + this.f7878c, e);
        }
    }

    @Override // com.p168a.p169a.JSONAware
    /* renamed from: a */
    public String mo16855a() {
        return JSON.m17447a((Object) this.f7878c);
    }
}
