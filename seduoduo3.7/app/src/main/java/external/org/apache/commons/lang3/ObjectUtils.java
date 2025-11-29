package external.org.apache.commons.lang3;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class ObjectUtils {

    /* renamed from: a */
    public static final Null f35211a = new Null();

    /* loaded from: classes2.dex */
    public static class Null implements Serializable {
    }

    /* renamed from: a */
    public static boolean m6050a(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    /* renamed from: a */
    public static void m6049a(StringBuffer stringBuffer, Object obj) {
        if (obj != null) {
            stringBuffer.append(obj.getClass().getName());
            stringBuffer.append('@');
            stringBuffer.append(Integer.toHexString(System.identityHashCode(obj)));
            return;
        }
        throw new NullPointerException("Cannot get the toString of a null identity");
    }
}
