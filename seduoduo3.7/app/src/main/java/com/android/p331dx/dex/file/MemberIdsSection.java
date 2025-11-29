package com.android.p331dx.dex.file;

import com.android.dex.DexIndexOverflowException;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.android.dx.dex.file.MemberIdsSection */
/* loaded from: classes.dex */
public abstract class MemberIdsSection extends UniformItemSection {
    public MemberIdsSection(String str, DexFile dexFile) {
        super(str, dexFile, 4);
    }

    @Override // com.android.p331dx.dex.file.UniformItemSection
    /* renamed from: j */
    public void mo34110j() {
        if (mo34118d().size() <= 65536) {
            Iterator<? extends Item> it = mo34118d().iterator();
            int i = 0;
            while (it.hasNext()) {
                ((MemberIdItem) it.next()).m34200a(i);
                i++;
            }
            return;
        }
        throw new DexIndexOverflowException(m34191k());
    }

    /* renamed from: k */
    public final String m34191k() {
        TreeMap treeMap = new TreeMap();
        Iterator<? extends Item> it = mo34118d().iterator();
        while (it.hasNext()) {
            String k = ((MemberIdItem) it.next()).m34201h().m33760k();
            AtomicInteger atomicInteger = (AtomicInteger) treeMap.get(k);
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger();
                treeMap.put(k, atomicInteger);
            }
            atomicInteger.incrementAndGet();
        }
        Formatter formatter = new Formatter();
        try {
            formatter.format("Too many %1$s references to fit in one dex file: %2$d; max is %3$d.%nYou may try using multi-dex. If multi-dex is enabled then the list of classes for the main dex list is too large.%nReferences by package:", this instanceof MethodIdsSection ? "method" : "field", Integer.valueOf(mo34118d().size()), 65536);
            for (Map.Entry entry : treeMap.entrySet()) {
                formatter.format("%n%6d %s", Integer.valueOf(((AtomicInteger) entry.getValue()).get()), entry.getKey());
            }
            return formatter.toString();
        } finally {
            formatter.close();
        }
    }
}
