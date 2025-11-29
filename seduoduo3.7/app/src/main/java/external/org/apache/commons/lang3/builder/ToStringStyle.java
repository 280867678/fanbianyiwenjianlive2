package external.org.apache.commons.lang3.builder;

import external.org.apache.commons.lang3.ClassUtils;
import external.org.apache.commons.lang3.ObjectUtils;
import external.org.apache.commons.lang3.SystemUtils;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public abstract class ToStringStyle implements Serializable {

    /* renamed from: a */
    public static final ToStringStyle f35310a = new DefaultToStringStyle();

    /* renamed from: b */
    public static final ToStringStyle f35311b = new MultiLineToStringStyle();

    /* renamed from: c */
    public static final ToStringStyle f35312c = new NoFieldNameToStringStyle();

    /* renamed from: d */
    public static final ToStringStyle f35313d = new ShortPrefixToStringStyle();

    /* renamed from: e */
    public static final ToStringStyle f35314e = new SimpleToStringStyle();

    /* renamed from: f */
    public static final ThreadLocal<WeakHashMap<Object, Object>> f35315f = new ThreadLocal<>();

    /* renamed from: g */
    public boolean f35316g = true;

    /* renamed from: h */
    public boolean f35317h = true;

    /* renamed from: i */
    public boolean f35318i = false;

    /* renamed from: j */
    public boolean f35319j = true;

    /* renamed from: k */
    public String f35320k = "[";

    /* renamed from: l */
    public String f35321l = "]";

    /* renamed from: m */
    public String f35322m = "=";

    /* renamed from: n */
    public boolean f35323n = false;

    /* renamed from: o */
    public boolean f35324o = false;

    /* renamed from: p */
    public String f35325p = ",";

    /* renamed from: q */
    public String f35326q = "{";

    /* renamed from: r */
    public String f35327r = ",";

    /* renamed from: s */
    public boolean f35328s = true;

    /* renamed from: t */
    public String f35329t = "}";

    /* renamed from: u */
    public boolean f35330u = true;

    /* renamed from: v */
    public String f35331v = "<null>";

    /* renamed from: w */
    public String f35332w = "<size=";

    /* renamed from: x */
    public String f35333x = ">";

    /* renamed from: y */
    public String f35334y = "<";

    /* renamed from: z */
    public String f35335z = ">";

    /* loaded from: classes2.dex */
    private static final class DefaultToStringStyle extends ToStringStyle {
    }

    /* loaded from: classes2.dex */
    private static final class MultiLineToStringStyle extends ToStringStyle {
        public MultiLineToStringStyle() {
            m5974b("[");
            m5957c(SystemUtils.f35226G + "  ");
            m5977a(true);
            m6003a(SystemUtils.f35226G + "]");
        }
    }

    /* loaded from: classes2.dex */
    private static final class NoFieldNameToStringStyle extends ToStringStyle {
        public NoFieldNameToStringStyle() {
            m5953c(false);
        }
    }

    /* loaded from: classes2.dex */
    private static final class ShortPrefixToStringStyle extends ToStringStyle {
        public ShortPrefixToStringStyle() {
            m5950e(true);
            m5951d(false);
        }
    }

    /* loaded from: classes2.dex */
    private static final class SimpleToStringStyle extends ToStringStyle {
        public SimpleToStringStyle() {
            m5960b(false);
            m5951d(false);
            m5953c(false);
            m5974b("");
            m6003a("");
        }
    }

    /* renamed from: a */
    public static boolean m6004a(Object obj) {
        Map<Object, Object> c = m5959c();
        return c != null && c.containsKey(obj);
    }

    /* renamed from: b */
    public static void m5975b(Object obj) {
        if (obj != null) {
            if (m5959c() == null) {
                f35315f.set(new WeakHashMap<>());
            }
            m5959c().put(obj, null);
        }
    }

    /* renamed from: c */
    public static Map<Object, Object> m5959c() {
        return f35315f.get();
    }

    /* renamed from: d */
    public void m5952d(StringBuffer stringBuffer, String str, Object obj) {
        stringBuffer.append(this.f35326q);
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            Object obj2 = Array.get(obj, i);
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            if (obj2 == null) {
                m5955c(stringBuffer, str);
            } else {
                m5991a(stringBuffer, str, obj2, this.f35328s);
            }
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: e */
    public void m5950e(boolean z) {
        this.f35318i = z;
    }

    /* renamed from: c */
    public static void m5958c(Object obj) {
        Map<Object, Object> c;
        if (obj != null && (c = m5959c()) != null) {
            c.remove(obj);
            if (c.isEmpty()) {
                f35315f.remove();
            }
        }
    }

    /* renamed from: a */
    public void m6001a(StringBuffer stringBuffer, Object obj) {
        if (!this.f35324o) {
            m5956c(stringBuffer);
        }
        m6002a(stringBuffer);
        m5958c(obj);
    }

    /* renamed from: b */
    public void m5970b(StringBuffer stringBuffer, String str, Object obj) {
        stringBuffer.append(obj);
    }

    /* renamed from: b */
    public void m5963b(StringBuffer stringBuffer, String str, Object[] objArr) {
        m5971b(stringBuffer, str, objArr.length);
    }

    /* renamed from: b */
    public void m5964b(StringBuffer stringBuffer, String str, long[] jArr) {
        m5971b(stringBuffer, str, jArr.length);
    }

    /* renamed from: c */
    public void m5956c(StringBuffer stringBuffer) {
        int length = stringBuffer.length();
        int length2 = this.f35325p.length();
        if (length > 0 && length2 > 0 && length >= length2) {
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length2) {
                    z = true;
                    break;
                } else if (stringBuffer.charAt((length - 1) - i) != this.f35325p.charAt((length2 - 1) - i)) {
                    break;
                } else {
                    i++;
                }
            }
            if (z) {
                stringBuffer.setLength(length - length2);
            }
        }
    }

    /* renamed from: a */
    public void m5992a(StringBuffer stringBuffer, String str, Object obj, Boolean bool) {
        m5972b(stringBuffer, str);
        if (obj == null) {
            m5955c(stringBuffer, str);
        } else {
            m5991a(stringBuffer, str, obj, m6006a(bool));
        }
        m6000a(stringBuffer, str);
    }

    /* renamed from: b */
    public void m5965b(StringBuffer stringBuffer, String str, int[] iArr) {
        m5971b(stringBuffer, str, iArr.length);
    }

    /* renamed from: b */
    public void m5962b(StringBuffer stringBuffer, String str, short[] sArr) {
        m5971b(stringBuffer, str, sArr.length);
    }

    /* renamed from: d */
    public void m5951d(boolean z) {
        this.f35319j = z;
    }

    /* renamed from: b */
    public void m5969b(StringBuffer stringBuffer, String str, byte[] bArr) {
        m5971b(stringBuffer, str, bArr.length);
    }

    /* renamed from: b */
    public void m5968b(StringBuffer stringBuffer, String str, char[] cArr) {
        m5971b(stringBuffer, str, cArr.length);
    }

    /* renamed from: c */
    public void m5954c(StringBuffer stringBuffer, String str, Object obj) {
        stringBuffer.append(this.f35334y);
        stringBuffer.append(m6005a(obj.getClass()));
        stringBuffer.append(this.f35335z);
    }

    /* renamed from: a */
    public void m5991a(StringBuffer stringBuffer, String str, Object obj, boolean z) {
        if (!m6004a(obj) || (obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof Character)) {
            m5975b(obj);
            try {
                if (obj instanceof Collection) {
                    if (z) {
                        m5990a(stringBuffer, str, (Collection) obj);
                    } else {
                        m5971b(stringBuffer, str, ((Collection) obj).size());
                    }
                } else if (obj instanceof Map) {
                    if (z) {
                        m5989a(stringBuffer, str, (Map) obj);
                    } else {
                        m5971b(stringBuffer, str, ((Map) obj).size());
                    }
                } else if (obj instanceof long[]) {
                    if (z) {
                        m5981a(stringBuffer, str, (long[]) obj);
                    } else {
                        m5964b(stringBuffer, str, (long[]) obj);
                    }
                } else if (obj instanceof int[]) {
                    if (z) {
                        m5982a(stringBuffer, str, (int[]) obj);
                    } else {
                        m5965b(stringBuffer, str, (int[]) obj);
                    }
                } else if (obj instanceof short[]) {
                    if (z) {
                        m5979a(stringBuffer, str, (short[]) obj);
                    } else {
                        m5962b(stringBuffer, str, (short[]) obj);
                    }
                } else if (obj instanceof byte[]) {
                    if (z) {
                        m5986a(stringBuffer, str, (byte[]) obj);
                    } else {
                        m5969b(stringBuffer, str, (byte[]) obj);
                    }
                } else if (obj instanceof char[]) {
                    if (z) {
                        m5985a(stringBuffer, str, (char[]) obj);
                    } else {
                        m5968b(stringBuffer, str, (char[]) obj);
                    }
                } else if (obj instanceof double[]) {
                    if (z) {
                        m5984a(stringBuffer, str, (double[]) obj);
                    } else {
                        m5967b(stringBuffer, str, (double[]) obj);
                    }
                } else if (obj instanceof float[]) {
                    if (z) {
                        m5983a(stringBuffer, str, (float[]) obj);
                    } else {
                        m5966b(stringBuffer, str, (float[]) obj);
                    }
                } else if (obj instanceof boolean[]) {
                    if (z) {
                        m5978a(stringBuffer, str, (boolean[]) obj);
                    } else {
                        m5961b(stringBuffer, str, (boolean[]) obj);
                    }
                } else if (obj.getClass().isArray()) {
                    if (z) {
                        m5980a(stringBuffer, str, (Object[]) obj);
                    } else {
                        m5963b(stringBuffer, str, (Object[]) obj);
                    }
                } else if (z) {
                    m5970b(stringBuffer, str, obj);
                } else {
                    m5954c(stringBuffer, str, obj);
                }
            } finally {
                m5958c(obj);
            }
        } else {
            m5993a(stringBuffer, str, obj);
        }
    }

    /* renamed from: b */
    public void m5967b(StringBuffer stringBuffer, String str, double[] dArr) {
        m5971b(stringBuffer, str, dArr.length);
    }

    /* renamed from: b */
    public void m5966b(StringBuffer stringBuffer, String str, float[] fArr) {
        m5971b(stringBuffer, str, fArr.length);
    }

    /* renamed from: b */
    public void m5961b(StringBuffer stringBuffer, String str, boolean[] zArr) {
        m5971b(stringBuffer, str, zArr.length);
    }

    /* renamed from: c */
    public void m5955c(StringBuffer stringBuffer, String str) {
        stringBuffer.append(this.f35331v);
    }

    /* renamed from: b */
    public void m5973b(StringBuffer stringBuffer) {
        stringBuffer.append(this.f35325p);
    }

    /* renamed from: c */
    public void m5953c(boolean z) {
        this.f35316g = z;
    }

    /* renamed from: b */
    public void m5972b(StringBuffer stringBuffer, String str) {
        if (this.f35316g && str != null) {
            stringBuffer.append(str);
            stringBuffer.append(this.f35322m);
        }
    }

    /* renamed from: c */
    public void m5957c(String str) {
        if (str == null) {
            str = "";
        }
        this.f35325p = str;
    }

    /* renamed from: b */
    public void m5971b(StringBuffer stringBuffer, String str, int i) {
        stringBuffer.append(this.f35332w);
        stringBuffer.append(i);
        stringBuffer.append(this.f35333x);
    }

    /* renamed from: b */
    public void m5960b(boolean z) {
        this.f35317h = z;
    }

    /* renamed from: b */
    public void m5974b(String str) {
        if (str == null) {
            str = "";
        }
        this.f35320k = str;
    }

    /* renamed from: b */
    public String m5976b() {
        return this.f35331v;
    }

    /* renamed from: a */
    public void m5993a(StringBuffer stringBuffer, String str, Object obj) {
        ObjectUtils.m6049a(stringBuffer, obj);
    }

    /* renamed from: a */
    public void m5990a(StringBuffer stringBuffer, String str, Collection<?> collection) {
        stringBuffer.append(collection);
    }

    /* renamed from: a */
    public void m5989a(StringBuffer stringBuffer, String str, Map<?, ?> map) {
        stringBuffer.append(map);
    }

    /* renamed from: a */
    public void m5994a(StringBuffer stringBuffer, String str, long j) {
        stringBuffer.append(j);
    }

    /* renamed from: a */
    public void m5995a(StringBuffer stringBuffer, String str, int i) {
        stringBuffer.append(i);
    }

    /* renamed from: a */
    public void m5988a(StringBuffer stringBuffer, String str, short s) {
        stringBuffer.append((int) s);
    }

    /* renamed from: a */
    public void m5999a(StringBuffer stringBuffer, String str, byte b) {
        stringBuffer.append((int) b);
    }

    /* renamed from: a */
    public void m5998a(StringBuffer stringBuffer, String str, char c) {
        stringBuffer.append(c);
    }

    /* renamed from: a */
    public void m5997a(StringBuffer stringBuffer, String str, double d) {
        stringBuffer.append(d);
    }

    /* renamed from: a */
    public void m5996a(StringBuffer stringBuffer, String str, float f) {
        stringBuffer.append(f);
    }

    /* renamed from: a */
    public void m5987a(StringBuffer stringBuffer, String str, boolean z) {
        stringBuffer.append(z);
    }

    /* renamed from: a */
    public void m5980a(StringBuffer stringBuffer, String str, Object[] objArr) {
        stringBuffer.append(this.f35326q);
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            if (obj == null) {
                m5955c(stringBuffer, str);
            } else {
                m5991a(stringBuffer, str, obj, this.f35328s);
            }
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: a */
    public void m5981a(StringBuffer stringBuffer, String str, long[] jArr) {
        stringBuffer.append(this.f35326q);
        for (int i = 0; i < jArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            m5994a(stringBuffer, str, jArr[i]);
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: a */
    public void m5982a(StringBuffer stringBuffer, String str, int[] iArr) {
        stringBuffer.append(this.f35326q);
        for (int i = 0; i < iArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            m5995a(stringBuffer, str, iArr[i]);
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: a */
    public void m5979a(StringBuffer stringBuffer, String str, short[] sArr) {
        stringBuffer.append(this.f35326q);
        for (int i = 0; i < sArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            m5988a(stringBuffer, str, sArr[i]);
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: a */
    public void m5986a(StringBuffer stringBuffer, String str, byte[] bArr) {
        stringBuffer.append(this.f35326q);
        for (int i = 0; i < bArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            m5999a(stringBuffer, str, bArr[i]);
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: a */
    public void m5985a(StringBuffer stringBuffer, String str, char[] cArr) {
        stringBuffer.append(this.f35326q);
        for (int i = 0; i < cArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            m5998a(stringBuffer, str, cArr[i]);
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: a */
    public void m5984a(StringBuffer stringBuffer, String str, double[] dArr) {
        stringBuffer.append(this.f35326q);
        for (int i = 0; i < dArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            m5997a(stringBuffer, str, dArr[i]);
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: a */
    public void m5983a(StringBuffer stringBuffer, String str, float[] fArr) {
        stringBuffer.append(this.f35326q);
        for (int i = 0; i < fArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            m5996a(stringBuffer, str, fArr[i]);
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: a */
    public void m5978a(StringBuffer stringBuffer, String str, boolean[] zArr) {
        stringBuffer.append(this.f35326q);
        for (int i = 0; i < zArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(this.f35327r);
            }
            m5987a(stringBuffer, str, zArr[i]);
        }
        stringBuffer.append(this.f35329t);
    }

    /* renamed from: a */
    public void m6002a(StringBuffer stringBuffer) {
        stringBuffer.append(this.f35321l);
    }

    /* renamed from: a */
    public void m6000a(StringBuffer stringBuffer, String str) {
        m5973b(stringBuffer);
    }

    /* renamed from: a */
    public boolean m6006a(Boolean bool) {
        if (bool == null) {
            return this.f35330u;
        }
        return bool.booleanValue();
    }

    /* renamed from: a */
    public String m6005a(Class<?> cls) {
        return ClassUtils.m6062a(cls);
    }

    /* renamed from: a */
    public void m6003a(String str) {
        if (str == null) {
            str = "";
        }
        this.f35321l = str;
    }

    /* renamed from: a */
    public void m5977a(boolean z) {
        this.f35323n = z;
    }
}
