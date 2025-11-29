package com.flurry.sdk;

import com.flurry.sdk.C1087bq;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.flurry.sdk.bp */
/* loaded from: classes.dex */
public final class C1081bp {

    /* renamed from: a */
    public static final Integer f2454a = 50;

    /* renamed from: b */
    public String f2455b;

    /* renamed from: c */
    public LinkedHashMap<String, List<String>> f2456c = new LinkedHashMap<>();

    public C1081bp(String str) {
        this.f2455b = str + "Main";
    }

    /* renamed from: c */
    public static void m19765c(String str) {
        C1200dz.m19513a();
        C1150cy.m19609a(5, "FlurryDataSenderIndex", "Deleting Index File for " + str + " file name:" + C1038b.m19815a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str))));
        File fileStreamPath = C1038b.m19815a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        if (fileStreamPath.exists()) {
            boolean delete = fileStreamPath.delete();
            C1150cy.m19609a(5, "FlurryDataSenderIndex", "Found file for " + str + ". Deleted - " + delete);
        }
    }

    /* renamed from: d */
    public static String m19764d(String str) {
        return ".YFlurrySenderIndex.info.".concat(String.valueOf(str));
    }

    /* renamed from: g */
    public static byte[] m19761g(String str) {
        DataInputStream dataInputStream;
        Throwable th;
        int readUnsignedShort;
        C1200dz.m19513a();
        C1150cy.m19609a(5, "FlurryDataSenderIndex", "Reading block File for " + str + " file name:" + C1038b.m19815a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str))));
        File fileStreamPath = C1038b.m19815a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str)));
        byte[] bArr = null;
        if (fileStreamPath.exists()) {
            C1150cy.m19609a(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " Found file.");
            try {
                dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                try {
                    readUnsignedShort = dataInputStream.readUnsignedShort();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C1150cy.m19608a(6, "FlurryDataSenderIndex", "Error when loading persistent file", th);
                        return bArr;
                    } finally {
                        C1200dz.m19510a(dataInputStream);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                dataInputStream = null;
            }
            if (readUnsignedShort == 0) {
                return null;
            }
            bArr = new byte[readUnsignedShort];
            dataInputStream.readFully(bArr);
            dataInputStream.readUnsignedShort();
        } else {
            C1150cy.m19609a(4, "FlurryDataSenderIndex", "Agent cache file doesn't exist.");
        }
        return bArr;
    }

    /* renamed from: h */
    private synchronized boolean m19760h(String str) {
        boolean b;
        C1200dz.m19513a();
        C1408l lVar = new C1408l(C1038b.m19815a().getFileStreamPath(m19764d(str)), ".YFlurrySenderIndex.info.", 1, new AbstractC1195dv<List<C1087bq>>() { // from class: com.flurry.sdk.bp.5
            @Override // com.flurry.sdk.AbstractC1195dv
            /* renamed from: a */
            public final AbstractC1190ds<List<C1087bq>> mo19523a(int i) {
                return new C1187dr(new C1087bq.C1088a());
            }
        });
        List<String> f = m19762f(str);
        if (f != null && !f.isEmpty()) {
            C1150cy.m19609a(4, "FlurryDataSenderIndex", "discardOutdatedBlocksForDataKey: notSentBlocks = " + f.size());
            for (String str2 : f) {
                C1076bo.m19773b(str2).m19301b();
                C1150cy.m19609a(4, "FlurryDataSenderIndex", "discardOutdatedBlocksForDataKey: removed block = ".concat(String.valueOf(str2)));
            }
        }
        this.f2456c.remove(str);
        b = lVar.m19301b();
        m19767b();
        return b;
    }

    /* renamed from: a */
    public final synchronized List<String> m19770a(String str) {
        Throwable th;
        DataInputStream dataInputStream;
        C1200dz.m19513a();
        C1150cy.m19609a(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " file name:" + C1038b.m19815a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str))));
        File fileStreamPath = C1038b.m19815a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        ArrayList arrayList = null;
        if (fileStreamPath.exists()) {
            C1150cy.m19609a(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " Found file.");
            try {
                dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                try {
                    int readUnsignedShort = dataInputStream.readUnsignedShort();
                    if (readUnsignedShort == 0) {
                        C1200dz.m19510a(dataInputStream);
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList(readUnsignedShort);
                    for (int i = 0; i < readUnsignedShort; i++) {
                        try {
                            int readUnsignedShort2 = dataInputStream.readUnsignedShort();
                            C1150cy.m19609a(4, "FlurryDataSenderIndex", "read iter " + i + " dataLength = " + readUnsignedShort2);
                            byte[] bArr = new byte[readUnsignedShort2];
                            dataInputStream.readFully(bArr);
                            arrayList2.add(new String(bArr));
                        } catch (Throwable th2) {
                            th = th2;
                            arrayList = arrayList2;
                            C1150cy.m19608a(6, "FlurryDataSenderIndex", "Error when loading persistent file", th);
                            C1200dz.m19510a(dataInputStream);
                            return arrayList;
                        }
                    }
                    dataInputStream.readUnsignedShort();
                    C1200dz.m19510a(dataInputStream);
                    arrayList = arrayList2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                dataInputStream = null;
            }
        } else {
            C1150cy.m19609a(5, "FlurryDataSenderIndex", "Agent cache file doesn't exist.");
        }
        return arrayList;
    }

    /* renamed from: b */
    public final void m19766b(String str) {
        List<String> a = m19770a(str);
        if (a == null) {
            C1150cy.m19597c("FlurryDataSenderIndex", "No old file to replace");
            return;
        }
        for (String str2 : a) {
            byte[] g = m19761g(str2);
            if (g == null) {
                C1150cy.m19609a(6, "FlurryDataSenderIndex", "File does not exist");
            } else {
                C1200dz.m19513a();
                C1150cy.m19609a(5, "FlurryDataSenderIndex", "Saving Block File for " + str2 + " file name:" + C1038b.m19815a().getFileStreamPath(C1076bo.m19774a(str2)));
                C1076bo.m19773b(str2).m19302a(new C1076bo(g));
                C1200dz.m19513a();
                C1150cy.m19609a(5, "FlurryDataSenderIndex", "Deleting  block File for " + str2 + " file name:" + C1038b.m19815a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str2))));
                File fileStreamPath = C1038b.m19815a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str2)));
                if (fileStreamPath.exists()) {
                    boolean delete = fileStreamPath.delete();
                    C1150cy.m19609a(5, "FlurryDataSenderIndex", "Found file for " + str2 + ". Deleted - " + delete);
                }
            }
        }
        m19768a(str, a, ".YFlurrySenderIndex.info.");
        m19765c(str);
    }

    /* renamed from: e */
    public final synchronized List<String> m19763e(String str) {
        C1200dz.m19513a();
        C1150cy.m19609a(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " file name:" + C1038b.m19815a().getFileStreamPath(m19764d(str)));
        List<C1087bq> list = (List) new C1408l(C1038b.m19815a().getFileStreamPath(m19764d(str)), ".YFlurrySenderIndex.info.", 1, new AbstractC1195dv<List<C1087bq>>() { // from class: com.flurry.sdk.bp.2
            @Override // com.flurry.sdk.AbstractC1195dv
            /* renamed from: a */
            public final AbstractC1190ds<List<C1087bq>> mo19523a(int i) {
                return new C1187dr(new C1087bq.C1088a());
            }
        }).m19303a();
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (C1087bq bqVar : list) {
            arrayList.add(bqVar.f2462a);
        }
        return arrayList;
    }

    /* renamed from: f */
    public final List<String> m19762f(String str) {
        List<String> list = this.f2456c.get(str);
        if (list == null) {
            return Collections.emptyList();
        }
        return new ArrayList(list);
    }

    /* renamed from: b */
    private synchronized void m19767b() {
        LinkedList linkedList = new LinkedList(this.f2456c.keySet());
        new C1408l(C1038b.m19815a().getFileStreamPath(m19764d(this.f2455b)), ".YFlurrySenderIndex.info.", 1, new AbstractC1195dv<List<C1087bq>>() { // from class: com.flurry.sdk.bp.4
            @Override // com.flurry.sdk.AbstractC1195dv
            /* renamed from: a */
            public final AbstractC1190ds<List<C1087bq>> mo19523a(int i) {
                return new C1187dr(new C1087bq.C1088a());
            }
        }).m19301b();
        if (!linkedList.isEmpty()) {
            m19768a(this.f2455b, linkedList, this.f2455b);
        }
    }

    /* renamed from: a */
    private synchronized void m19768a(String str, List<String> list, String str2) {
        C1200dz.m19513a();
        C1150cy.m19609a(5, "FlurryDataSenderIndex", "Saving Index File for " + str + " file name:" + C1038b.m19815a().getFileStreamPath(m19764d(str)));
        C1408l lVar = new C1408l(C1038b.m19815a().getFileStreamPath(m19764d(str)), str2, 1, new AbstractC1195dv<List<C1087bq>>() { // from class: com.flurry.sdk.bp.3
            @Override // com.flurry.sdk.AbstractC1195dv
            /* renamed from: a */
            public final AbstractC1190ds<List<C1087bq>> mo19523a(int i) {
                return new C1187dr(new C1087bq.C1088a());
            }
        });
        ArrayList arrayList = new ArrayList();
        for (String str3 : list) {
            arrayList.add(new C1087bq(str3));
        }
        lVar.m19302a(arrayList);
    }

    /* renamed from: a */
    public final synchronized void m19771a(C1076bo boVar, String str) {
        boolean z;
        C1150cy.m19609a(4, "FlurryDataSenderIndex", "addBlockInfo".concat(String.valueOf(str)));
        String str2 = boVar.f2449a;
        List<String> list = this.f2456c.get(str);
        if (list == null) {
            C1150cy.m19609a(4, "FlurryDataSenderIndex", "New Data Key");
            list = new LinkedList<>();
            z = true;
        } else {
            z = false;
        }
        list.add(str2);
        if (list.size() > f2454a.intValue()) {
            C1076bo.m19773b(list.get(0)).m19301b();
            list.remove(0);
        }
        this.f2456c.put(str, list);
        m19768a(str, list, ".YFlurrySenderIndex.info.");
        if (z) {
            m19767b();
        }
    }

    /* renamed from: a */
    public final boolean m19769a(String str, String str2) {
        boolean z;
        List<String> list = this.f2456c.get(str2);
        if (list != null) {
            C1076bo.m19773b(str).m19301b();
            z = list.remove(str);
        } else {
            z = false;
        }
        if (list == null || list.isEmpty()) {
            m19760h(str2);
        } else {
            this.f2456c.put(str2, list);
            m19768a(str2, list, ".YFlurrySenderIndex.info.");
        }
        return z;
    }

    /* renamed from: a */
    public final List<String> m19772a() {
        return new ArrayList(this.f2456c.keySet());
    }
}
