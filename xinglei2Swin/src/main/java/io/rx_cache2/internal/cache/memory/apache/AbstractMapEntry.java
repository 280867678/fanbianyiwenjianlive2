package io.rx_cache2.internal.cache.memory.apache;

import java.util.Map.Entry;

public abstract class AbstractMapEntry<K, V> extends AbstractKeyValue<K, V> implements Entry<K, V> {
    protected AbstractMapEntry(K k, V v) {
        super(k, v);
    }

    public V setValue(V v) {
        return super.setValue(v);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
        r4 = this;
        r0 = 1;
        if (r5 != r4) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r5 instanceof java.util.Map.Entry;
        r2 = 0;
        if (r1 != 0) goto L_0x000a;
    L_0x0009:
        return r2;
    L_0x000a:
        r5 = (java.util.Map.Entry) r5;
        r1 = r4.getKey();
        if (r1 != 0) goto L_0x0019;
    L_0x0012:
        r1 = r5.getKey();
        if (r1 != 0) goto L_0x0043;
    L_0x0018:
        goto L_0x0027;
    L_0x0019:
        r1 = r4.getKey();
        r3 = r5.getKey();
        r1 = r1.equals(r3);
        if (r1 == 0) goto L_0x0043;
    L_0x0027:
        r1 = r4.getValue();
        if (r1 != 0) goto L_0x0034;
    L_0x002d:
        r5 = r5.getValue();
        if (r5 != 0) goto L_0x0043;
    L_0x0033:
        goto L_0x0044;
    L_0x0034:
        r1 = r4.getValue();
        r5 = r5.getValue();
        r5 = r1.equals(r5);
        if (r5 == 0) goto L_0x0043;
    L_0x0042:
        goto L_0x0044;
    L_0x0043:
        r0 = 0;
    L_0x0044:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.cache.memory.apache.AbstractMapEntry.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int i = 0;
        int hashCode = getKey() == null ? 0 : getKey().hashCode();
        if (getValue() != null) {
            i = getValue().hashCode();
        }
        return hashCode ^ i;
    }
}
