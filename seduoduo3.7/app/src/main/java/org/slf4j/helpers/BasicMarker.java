package org.slf4j.helpers;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Marker;

/* loaded from: classes3.dex */
public class BasicMarker implements Marker {

    /* renamed from: a */
    public static String f44429a = "[ ";

    /* renamed from: b */
    public static String f44430b = " ]";

    /* renamed from: c */
    public static String f44431c = ", ";

    /* renamed from: d */
    public final String f44432d;

    /* renamed from: e */
    public List f44433e;

    /* renamed from: a */
    public synchronized boolean m272a() {
        boolean z;
        if (this.f44433e != null) {
            if (this.f44433e.size() > 0) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    /* renamed from: b */
    public synchronized Iterator m271b() {
        if (this.f44433e != null) {
            return this.f44433e.iterator();
        }
        return Collections.EMPTY_LIST.iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof Marker)) {
            return this.f44432d.equals(((Marker) obj).getName());
        }
        return false;
    }

    @Override // org.slf4j.Marker
    public String getName() {
        return this.f44432d;
    }

    public int hashCode() {
        return this.f44432d.hashCode();
    }

    public String toString() {
        if (!m272a()) {
            return getName();
        }
        Iterator b = m271b();
        StringBuffer stringBuffer = new StringBuffer(getName());
        stringBuffer.append(' ');
        stringBuffer.append(f44429a);
        while (b.hasNext()) {
            stringBuffer.append(((Marker) b.next()).getName());
            if (b.hasNext()) {
                stringBuffer.append(f44431c);
            }
        }
        stringBuffer.append(f44430b);
        return stringBuffer.toString();
    }
}
