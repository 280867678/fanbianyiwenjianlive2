package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1424ga;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.fa */
/* loaded from: classes6.dex */
public final class C1389fa {
    public static final Integer OooO0OO = 50;
    public String OooO00o;
    public LinkedHashMap<String, List<String>> OooO0O0 = new LinkedHashMap<>();

    /* renamed from: com.google.android.exoplayer2.util.fa$OooO */
    /* loaded from: classes6.dex */
    public class OooO implements AbstractC1635mb<List<C1424ga>> {
        public OooO(C1389fa faVar) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1635mb
        /* renamed from: a */
        public final AbstractC1529jb<List<C1424ga>> mo944a(int i) {
            return new C1494ib(new C1424ga.OooO00o());
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.fa$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1635mb<List<C1424ga>> {
        public OooO00o(C1389fa faVar) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1635mb
        /* renamed from: a */
        public final AbstractC1529jb<List<C1424ga>> mo944a(int i) {
            return new C1494ib(new C1424ga.OooO00o());
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.fa$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 implements AbstractC1635mb<List<C1424ga>> {
        public OooO0O0(C1389fa faVar) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1635mb
        /* renamed from: a */
        public final AbstractC1529jb<List<C1424ga>> mo944a(int i) {
            return new C1494ib(new C1424ga.OooO00o());
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.fa$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO implements AbstractC1635mb<List<C1424ga>> {
        public OooO0OO(C1389fa faVar) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1635mb
        /* renamed from: a */
        public final AbstractC1529jb<List<C1424ga>> mo944a(int i) {
            return new C1494ib(new C1424ga.OooO00o());
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.fa$OooO0o */
    /* loaded from: classes6.dex */
    public class OooO0o implements AbstractC1635mb<List<C1424ga>> {
        public OooO0o(C1389fa faVar) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1635mb
        /* renamed from: a */
        public final AbstractC1529jb<List<C1424ga>> mo944a(int i) {
            return new C1494ib(new C1424ga.OooO00o());
        }
    }

    public C1389fa(String str) {
        this.OooO00o = str + "Main";
    }

    public static String OooO(String str) {
        return ".YFlurrySenderIndex.info.".concat(String.valueOf(str));
    }

    public static void OooO0oo(String str) {
        C1780qb.OooO0Oo();
        C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Deleting Index File for " + str + " file name:" + C1742p9.OooO00o().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str))));
        File fileStreamPath = C1742p9.OooO00o().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        if (fileStreamPath.exists()) {
            boolean delete = fileStreamPath.delete();
            C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Found file for " + str + ". Deleted - " + delete);
        }
    }

    public static byte[] OooOO0o(String str) {
        Throwable th;
        byte[] bArr;
        DataInputStream dataInputStream;
        C1780qb.OooO0Oo();
        C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Reading block File for " + str + " file name:" + C1742p9.OooO00o().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str))));
        File fileStreamPath = C1742p9.OooO00o().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str)));
        DataInputStream dataInputStream2 = null;
        byte[] bArr2 = null;
        if (fileStreamPath.exists()) {
            C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " Found file.");
            try {
                dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
            } catch (Throwable th2) {
                th = th2;
                bArr = null;
            }
            try {
                int readUnsignedShort = dataInputStream.readUnsignedShort();
                if (readUnsignedShort == 0) {
                    return null;
                }
                bArr2 = new byte[readUnsignedShort];
                dataInputStream.readFully(bArr2);
                dataInputStream.readUnsignedShort();
                return bArr2;
            } catch (Throwable th3) {
                th = th3;
                bArr = bArr2;
                dataInputStream2 = dataInputStream;
                try {
                    C1779qa.OooO0Oo(6, "FlurryDataSenderIndex", "Error when loading persistent file", th);
                    C1780qb.OooO0o(dataInputStream2);
                    return bArr;
                } finally {
                    C1780qb.OooO0o(dataInputStream2);
                }
            }
        } else {
            C1779qa.OooO0OO(4, "FlurryDataSenderIndex", "Agent cache file doesn't exist.");
            return null;
        }
    }

    public final List<String> OooO00o() {
        return new ArrayList(this.OooO0O0.keySet());
    }

    public final synchronized List<String> OooO0O0(String str) {
        ArrayList arrayList;
        Throwable th;
        DataInputStream dataInputStream;
        int readUnsignedShort;
        C1780qb.OooO0Oo();
        C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " file name:" + C1742p9.OooO00o().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str))));
        File fileStreamPath = C1742p9.OooO00o().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        ArrayList arrayList2 = null;
        DataInputStream dataInputStream2 = null;
        if (fileStreamPath.exists()) {
            C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " Found file.");
            try {
                dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                try {
                    readUnsignedShort = dataInputStream.readUnsignedShort();
                } catch (Throwable th2) {
                    th = th2;
                    arrayList = null;
                }
            } catch (Throwable th3) {
                th = th3;
                arrayList = null;
            }
            if (readUnsignedShort == 0) {
                C1780qb.OooO0o(dataInputStream);
                return null;
            }
            arrayList = new ArrayList(readUnsignedShort);
            for (int i = 0; i < readUnsignedShort; i++) {
                try {
                    int readUnsignedShort2 = dataInputStream.readUnsignedShort();
                    C1779qa.OooO0OO(4, "FlurryDataSenderIndex", "read iter " + i + " dataLength = " + readUnsignedShort2);
                    byte[] bArr = new byte[readUnsignedShort2];
                    dataInputStream.readFully(bArr);
                    arrayList.add(new String(bArr));
                } catch (Throwable th4) {
                    th = th4;
                    dataInputStream2 = dataInputStream;
                    C1779qa.OooO0Oo(6, "FlurryDataSenderIndex", "Error when loading persistent file", th);
                    C1780qb.OooO0o(dataInputStream2);
                    arrayList2 = arrayList;
                    return arrayList2;
                }
            }
            dataInputStream.readUnsignedShort();
            C1780qb.OooO0o(dataInputStream);
            arrayList2 = arrayList;
        } else {
            C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Agent cache file doesn't exist.");
        }
        return arrayList2;
    }

    public final synchronized void OooO0OO(C1352ea eaVar, String str) {
        boolean z;
        C1779qa.OooO0OO(4, "FlurryDataSenderIndex", "addBlockInfo".concat(String.valueOf(str)));
        String str2 = eaVar.OooO00o;
        List<String> list = this.OooO0O0.get(str);
        if (list == null) {
            C1779qa.OooO0OO(4, "FlurryDataSenderIndex", "New Data Key");
            list = new LinkedList<>();
            z = true;
        } else {
            z = false;
        }
        list.add(str2);
        if (list.size() > OooO0OO.intValue()) {
            C1352ea.OooO0O0(list.get(0)).OooO0OO();
            list.remove(0);
        }
        this.OooO0O0.put(str, list);
        OooO0Oo(str, list, ".YFlurrySenderIndex.info.");
        if (z) {
            OooO0o();
        }
    }

    public final synchronized void OooO0Oo(String str, List<String> list, String str2) {
        C1780qb.OooO0Oo();
        C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Saving Index File for " + str + " file name:" + C1742p9.OooO00o().getFileStreamPath(OooO(str)));
        C1785qg qgVar = new C1785qg(C1742p9.OooO00o().getFileStreamPath(OooO(str)), str2, 1, new OooO0OO(this));
        ArrayList arrayList = new ArrayList();
        for (String str3 : list) {
            arrayList.add(new C1424ga(str3));
        }
        qgVar.OooO0O0(arrayList);
    }

    public final synchronized void OooO0o() {
        LinkedList linkedList = new LinkedList(this.OooO0O0.keySet());
        new C1785qg(C1742p9.OooO00o().getFileStreamPath(OooO(this.OooO00o)), ".YFlurrySenderIndex.info.", 1, new OooO0o(this)).OooO0OO();
        if (!linkedList.isEmpty()) {
            OooO0Oo(this.OooO00o, linkedList, this.OooO00o);
        }
    }

    public final boolean OooO0o0(String str, String str2) {
        boolean z;
        List<String> list = this.OooO0O0.get(str2);
        if (list != null) {
            C1352ea.OooO0O0(str).OooO0OO();
            z = list.remove(str);
        } else {
            z = false;
        }
        if (list == null || list.isEmpty()) {
            OooOOO0(str2);
        } else {
            this.OooO0O0.put(str2, list);
            OooO0Oo(str2, list, ".YFlurrySenderIndex.info.");
        }
        return z;
    }

    public final void OooO0oO(String str) {
        List<String> OooO0O02 = OooO0O0(str);
        if (OooO0O02 == null) {
            C1779qa.OooOO0o("FlurryDataSenderIndex", "No old file to replace");
            return;
        }
        for (String str2 : OooO0O02) {
            byte[] OooOO0o = OooOO0o(str2);
            if (OooOO0o == null) {
                C1779qa.OooO0OO(6, "FlurryDataSenderIndex", "File does not exist");
            } else {
                C1780qb.OooO0Oo();
                C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Saving Block File for " + str2 + " file name:" + C1742p9.OooO00o().getFileStreamPath(C1352ea.OooO00o(str2)));
                C1352ea.OooO0O0(str2).OooO0O0(new C1352ea(OooOO0o));
                C1780qb.OooO0Oo();
                C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Deleting  block File for " + str2 + " file name:" + C1742p9.OooO00o().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str2))));
                File fileStreamPath = C1742p9.OooO00o().getFileStreamPath(".flurrydatasenderblock.".concat(String.valueOf(str2)));
                if (fileStreamPath.exists()) {
                    boolean delete = fileStreamPath.delete();
                    C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Found file for " + str2 + ". Deleted - " + delete);
                }
            }
        }
        OooO0Oo(str, OooO0O02, ".YFlurrySenderIndex.info.");
        OooO0oo(str);
    }

    public final synchronized List<String> OooOO0(String str) {
        C1780qb.OooO0Oo();
        C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "Reading Index File for " + str + " file name:" + C1742p9.OooO00o().getFileStreamPath(OooO(str)));
        List<C1424ga> list = (List) new C1785qg(C1742p9.OooO00o().getFileStreamPath(OooO(str)), ".YFlurrySenderIndex.info.", 1, new OooO0O0(this)).OooO00o();
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (C1424ga gaVar : list) {
            arrayList.add(gaVar.OooO00o);
        }
        return arrayList;
    }

    public final List<String> OooOO0O(String str) {
        List<String> list = this.OooO0O0.get(str);
        if (list == null) {
            return Collections.emptyList();
        }
        return new ArrayList(list);
    }

    public final synchronized boolean OooOOO0(String str) {
        boolean OooO0OO2;
        C1780qb.OooO0Oo();
        C1785qg qgVar = new C1785qg(C1742p9.OooO00o().getFileStreamPath(OooO(str)), ".YFlurrySenderIndex.info.", 1, new OooO(this));
        List<String> OooOO0O = OooOO0O(str);
        if (OooOO0O != null && !OooOO0O.isEmpty()) {
            C1779qa.OooO0OO(4, "FlurryDataSenderIndex", "discardOutdatedBlocksForDataKey: notSentBlocks = " + OooOO0O.size());
            for (String str2 : OooOO0O) {
                C1352ea.OooO0O0(str2).OooO0OO();
                C1779qa.OooO0OO(4, "FlurryDataSenderIndex", "discardOutdatedBlocksForDataKey: removed block = ".concat(String.valueOf(str2)));
            }
        }
        this.OooO0O0.remove(str);
        OooO0OO2 = qgVar.OooO0OO();
        OooO0o();
        return OooO0OO2;
    }
}
