package io.rx_cache2.internal.cache;

import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import javax.inject.Inject;

public final class RetrieveRecord extends Action {
    private final String encryptKey;
    private final EvictRecord evictRecord;
    private final HasRecordExpired hasRecordExpired;

    @Inject
    public RetrieveRecord(Memory memory, Persistence persistence, EvictRecord evictRecord, HasRecordExpired hasRecordExpired, String str) {
        super(memory, persistence);
        this.evictRecord = evictRecord;
        this.hasRecordExpired = hasRecordExpired;
        this.encryptKey = str;
    }

    <T> io.rx_cache2.internal.Record<T> retrieveRecord(java.lang.String r5, java.lang.String r6, java.lang.String r7, boolean r8, java.lang.Long r9, boolean r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = r4.composeKey(r5, r6, r7);
        r1 = r4.memory;
        r1 = r1.getIfPresent(r0);
        r2 = 0;
        if (r1 == 0) goto L_0x0013;
    L_0x000d:
        r10 = io.rx_cache2.Source.MEMORY;
        r1.setSource(r10);
        goto L_0x0025;
    L_0x0013:
        r1 = r4.persistence;	 Catch:{ Exception -> 0x0052 }
        r3 = r4.encryptKey;	 Catch:{ Exception -> 0x0052 }
        r1 = r1.retrieveRecord(r0, r10, r3);	 Catch:{ Exception -> 0x0052 }
        r10 = io.rx_cache2.Source.PERSISTENCE;	 Catch:{ Exception -> 0x0052 }
        r1.setSource(r10);	 Catch:{ Exception -> 0x0052 }
        r10 = r4.memory;	 Catch:{ Exception -> 0x0052 }
        r10.put(r0, r1);	 Catch:{ Exception -> 0x0052 }
    L_0x0025:
        r1.setLifeTime(r9);
        r9 = r4.hasRecordExpired;
        r9 = r9.hasRecordExpired(r1);
        if (r9 == 0) goto L_0x0051;
    L_0x0030:
        r9 = r7.isEmpty();
        if (r9 != 0) goto L_0x003c;
    L_0x0036:
        r9 = r4.evictRecord;
        r9.evictRecordMatchingDynamicKeyGroup(r5, r6, r7);
        goto L_0x004d;
    L_0x003c:
        r7 = r6.isEmpty();
        if (r7 != 0) goto L_0x0048;
    L_0x0042:
        r7 = r4.evictRecord;
        r7.evictRecordsMatchingDynamicKey(r5, r6);
        goto L_0x004d;
    L_0x0048:
        r6 = r4.evictRecord;
        r6.evictRecordsMatchingProviderKey(r5);
    L_0x004d:
        if (r8 == 0) goto L_0x0050;
    L_0x004f:
        goto L_0x0051;
    L_0x0050:
        r1 = r2;
    L_0x0051:
        return r1;
    L_0x0052:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.rx_cache2.internal.cache.RetrieveRecord.retrieveRecord(java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Long, boolean):io.rx_cache2.internal.Record<T>");
    }
}
