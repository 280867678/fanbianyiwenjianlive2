package org.apache.commons.codec;

import java.util.Comparator;

/* loaded from: classes3.dex */
public class StringEncoderComparator implements Comparator {

    /* renamed from: a */
    public final StringEncoder f42265a = null;

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        try {
            return ((Comparable) this.f42265a.mo2214a(obj)).compareTo((Comparable) this.f42265a.mo2214a(obj2));
        } catch (EncoderException unused) {
            return 0;
        }
    }
}
