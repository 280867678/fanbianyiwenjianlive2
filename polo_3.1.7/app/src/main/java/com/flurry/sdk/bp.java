package com.flurry.sdk;

import com.flurry.sdk.bq;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public final class bp {

    /* renamed from: a  reason: collision with root package name */
    public static final Integer f1682a = 50;

    /* renamed from: b  reason: collision with root package name */
    public String f1683b;

    /* renamed from: c  reason: collision with root package name */
    public LinkedHashMap<String, List<String>> f1684c = new LinkedHashMap<>();

    public bp(String str) {
        this.f1683b = str + "Main";
    }

    public static void c(String str) {
        dz.a();
        cy.a(5, "FlurryDataSenderIndex", "Deleting Index File for " + str + " file name:" + b.a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str))));
        File fileStreamPath = b.a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        if (fileStreamPath.exists()) {
            boolean delete = fileStreamPath.delete();
            cy.a(5, "FlurryDataSenderIndex", "Found file for " + str + ". Deleted - " + delete);
        }
    }

    public static String d(String str) {
        return ".YFlurrySenderIndex.info.".concat(String.valueOf(str));
    }

    public static byte[] g(String str) {
        DataInputStream dataInputStream;
        Throwable th;
        int readUnsignedShort;
        dz.a();
        cy.a(5, "FlurryDataSenderIndex", "Reading block File for " + str + " file name:" + b.a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str))));
        File fileStreamPath = b.a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str)));
        byte[] bArr = null;
        if (fileStreamPath.exists()) {
            cy.a(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " Found file.");
            try {
                dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                try {
                    readUnsignedShort = dataInputStream.readUnsignedShort();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        cy.a(6, "FlurryDataSenderIndex", "Error when loading persistent file", th);
                        return bArr;
                    } finally {
                        dz.a(dataInputStream);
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
            cy.a(4, "FlurryDataSenderIndex", "Agent cache file doesn't exist.");
        }
        return bArr;
    }

    private synchronized boolean h(String str) {
        boolean b2;
        dz.a();
        l lVar = new l(b.a().getFileStreamPath(d(str)), ".YFlurrySenderIndex.info.", 1, new dv<List<bq>>() { // from class: com.flurry.sdk.bp.5
            @Override // com.flurry.sdk.dv
            public final ds<List<bq>> a(int i2) {
                return new dr(new bq.a());
            }
        });
        List<String> f2 = f(str);
        if (f2 != null && !f2.isEmpty()) {
            cy.a(4, "FlurryDataSenderIndex", "discardOutdatedBlocksForDataKey: notSentBlocks = " + f2.size());
            for (String str2 : f2) {
                bo.b(str2).b();
                cy.a(4, "FlurryDataSenderIndex", "discardOutdatedBlocksForDataKey: removed block = ".concat(String.valueOf(str2)));
            }
        }
        this.f1684c.remove(str);
        b2 = lVar.b();
        b();
        return b2;
    }

    public final synchronized List<String> a(String str) {
        Throwable th;
        DataInputStream dataInputStream;
        dz.a();
        cy.a(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " file name:" + b.a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str))));
        File fileStreamPath = b.a().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        ArrayList arrayList = null;
        if (fileStreamPath.exists()) {
            cy.a(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " Found file.");
            try {
                dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                try {
                    int readUnsignedShort = dataInputStream.readUnsignedShort();
                    if (readUnsignedShort == 0) {
                        dz.a(dataInputStream);
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList(readUnsignedShort);
                    for (int i2 = 0; i2 < readUnsignedShort; i2++) {
                        try {
                            int readUnsignedShort2 = dataInputStream.readUnsignedShort();
                            cy.a(4, "FlurryDataSenderIndex", "read iter " + i2 + " dataLength = " + readUnsignedShort2);
                            byte[] bArr = new byte[readUnsignedShort2];
                            dataInputStream.readFully(bArr);
                            arrayList2.add(new String(bArr));
                        } catch (Throwable th2) {
                            th = th2;
                            arrayList = arrayList2;
                            cy.a(6, "FlurryDataSenderIndex", "Error when loading persistent file", th);
                            dz.a(dataInputStream);
                            return arrayList;
                        }
                    }
                    dataInputStream.readUnsignedShort();
                    dz.a(dataInputStream);
                    arrayList = arrayList2;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                dataInputStream = null;
            }
        } else {
            cy.a(5, "FlurryDataSenderIndex", "Agent cache file doesn't exist.");
        }
        return arrayList;
    }

    public final void b(String str) {
        List<String> a2 = a(str);
        if (a2 == null) {
            cy.c("FlurryDataSenderIndex", "No old file to replace");
            return;
        }
        for (String str2 : a2) {
            byte[] g2 = g(str2);
            if (g2 == null) {
                cy.a(6, "FlurryDataSenderIndex", "File does not exist");
            } else {
                dz.a();
                cy.a(5, "FlurryDataSenderIndex", "Saving Block File for " + str2 + " file name:" + b.a().getFileStreamPath(bo.a(str2)));
                bo.b(str2).a(new bo(g2));
                dz.a();
                cy.a(5, "FlurryDataSenderIndex", "Deleting  block File for " + str2 + " file name:" + b.a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str2))));
                File fileStreamPath = b.a().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str2)));
                if (fileStreamPath.exists()) {
                    boolean delete = fileStreamPath.delete();
                    cy.a(5, "FlurryDataSenderIndex", "Found file for " + str2 + ". Deleted - " + delete);
                }
            }
        }
        a(str, a2, ".YFlurrySenderIndex.info.");
        c(str);
    }

    public final synchronized List<String> e(String str) {
        dz.a();
        cy.a(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " file name:" + b.a().getFileStreamPath(d(str)));
        List<bq> list = (List) new l(b.a().getFileStreamPath(d(str)), ".YFlurrySenderIndex.info.", 1, new dv<List<bq>>() { // from class: com.flurry.sdk.bp.2
            @Override // com.flurry.sdk.dv
            public final ds<List<bq>> a(int i2) {
                return new dr(new bq.a());
            }
        }).a();
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (bq bqVar : list) {
            arrayList.add(bqVar.f1690a);
        }
        return arrayList;
    }

    public final List<String> f(String str) {
        List<String> list = this.f1684c.get(str);
        if (list == null) {
            return Collections.emptyList();
        }
        return new ArrayList(list);
    }

    private synchronized void b() {
        LinkedList linkedList = new LinkedList(this.f1684c.keySet());
        new l(b.a().getFileStreamPath(d(this.f1683b)), ".YFlurrySenderIndex.info.", 1, new dv<List<bq>>() { // from class: com.flurry.sdk.bp.4
            @Override // com.flurry.sdk.dv
            public final ds<List<bq>> a(int i2) {
                return new dr(new bq.a());
            }
        }).b();
        if (!linkedList.isEmpty()) {
            a(this.f1683b, linkedList, this.f1683b);
        }
    }

    private synchronized void a(String str, List<String> list, String str2) {
        dz.a();
        cy.a(5, "FlurryDataSenderIndex", "Saving Index File for " + str + " file name:" + b.a().getFileStreamPath(d(str)));
        l lVar = new l(b.a().getFileStreamPath(d(str)), str2, 1, new dv<List<bq>>() { // from class: com.flurry.sdk.bp.3
            @Override // com.flurry.sdk.dv
            public final ds<List<bq>> a(int i2) {
                return new dr(new bq.a());
            }
        });
        ArrayList arrayList = new ArrayList();
        for (String str3 : list) {
            arrayList.add(new bq(str3));
        }
        lVar.a(arrayList);
    }

    public final synchronized void a(bo boVar, String str) {
        boolean z;
        cy.a(4, "FlurryDataSenderIndex", "addBlockInfo".concat(String.valueOf(str)));
        String str2 = boVar.f1677a;
        List<String> list = this.f1684c.get(str);
        if (list == null) {
            cy.a(4, "FlurryDataSenderIndex", "New Data Key");
            list = new LinkedList<>();
            z = true;
        } else {
            z = false;
        }
        list.add(str2);
        if (list.size() > f1682a.intValue()) {
            bo.b(list.get(0)).b();
            list.remove(0);
        }
        this.f1684c.put(str, list);
        a(str, list, ".YFlurrySenderIndex.info.");
        if (z) {
            b();
        }
    }

    public final boolean a(String str, String str2) {
        boolean z;
        List<String> list = this.f1684c.get(str2);
        if (list != null) {
            bo.b(str).b();
            z = list.remove(str);
        } else {
            z = false;
        }
        if (list == null || list.isEmpty()) {
            h(str2);
        } else {
            this.f1684c.put(str2, list);
            a(str2, list, ".YFlurrySenderIndex.info.");
        }
        return z;
    }

    public final List<String> a() {
        return new ArrayList(this.f1684c.keySet());
    }
}
