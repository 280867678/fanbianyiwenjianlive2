package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.C1389fa;
import com.google.android.exoplayer2.util.C1995wa;
import com.google.android.exoplayer2.util.C1996wb;
import com.google.android.exoplayer2.util.C2068ya;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.da */
/* loaded from: classes6.dex */
public abstract class AbstractC1316da extends C2106zb {
    public final String OooOO0o;
    public AbstractC1279ca OooOOO;
    public C1389fa OooOOOo;
    public AbstractC1893tg<C1527j9> OooOOo;
    public Set<String> OooOOOO = new HashSet();
    public C1563k9 OooOOo0 = C1856sg.OooO00o().OooO0O0;
    public String OooOOO0 = "AnalyticsData_";

    /* renamed from: com.google.android.exoplayer2.util.da$OooO */
    /* loaded from: classes6.dex */
    public class OooO extends AbstractRunnableC1888tb {
        public final /* synthetic */ int OooO0o;
        public final /* synthetic */ String OooO0oO;
        public final /* synthetic */ String OooO0oo;

        public OooO(int i, String str, String str2) {
            this.OooO0o = i;
            this.OooO0oO = str;
            this.OooO0oo = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            AbstractC1279ca caVar = AbstractC1316da.this.OooOOO;
            if (caVar != null) {
                if (this.OooO0o == 200) {
                    caVar.mo942a();
                } else {
                    caVar.OooO0O0();
                }
            }
            if (!AbstractC1316da.this.OooOOOo.OooO0o0(this.OooO0oO, this.OooO0oo)) {
                String str = AbstractC1316da.this.OooOO0o;
                C1779qa.OooO0OO(6, str, "Internal error. Block wasn't deleted with id = " + this.OooO0oO);
            }
            if (!AbstractC1316da.this.OooOOOO.remove(this.OooO0oO)) {
                String str2 = AbstractC1316da.this.OooOO0o;
                C1779qa.OooO0OO(6, str2, "Internal error. Block with id = " + this.OooO0oO + " was not in progress state");
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.da$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements AbstractC1893tg<C1527j9> {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1893tg
        public final /* synthetic */ void OooO00o(C1527j9 j9Var) {
            C1527j9 j9Var2 = j9Var;
            String str = AbstractC1316da.this.OooOO0o;
            C1779qa.OooOOO(str, "NetworkAvailabilityChanged : NetworkAvailable = " + j9Var2.OooO00o);
            if (j9Var2.OooO00o) {
                AbstractC1316da.this.OooO0O0();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.da$OooO0O0 */
    /* loaded from: classes6.dex */
    public class OooO0O0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ byte[] OooO0o;
        public final /* synthetic */ String OooO0oO;
        public final /* synthetic */ String OooO0oo;

        public OooO0O0(byte[] bArr, String str, String str2) {
            this.OooO0o = bArr;
            this.OooO0oO = str;
            this.OooO0oo = str2;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            AbstractC1316da.this.OooOo0O(this.OooO0o, this.OooO0oO, this.OooO0oo);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.da$OooO0OO */
    /* loaded from: classes6.dex */
    public class OooO0OO extends AbstractRunnableC1888tb {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            AbstractC1316da.this.OooOo0o();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.da$OooO0o */
    /* loaded from: classes6.dex */
    public class OooO0o implements C1995wa.OooO0O0<byte[], String> {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ String OooO0O0;
        public final /* synthetic */ String OooO0OO;

        /* renamed from: com.google.android.exoplayer2.util.da$OooO0o$OooO00o */
        /* loaded from: classes6.dex */
        public class OooO00o extends AbstractRunnableC1888tb {
            public final /* synthetic */ int OooO0o;
            public final /* synthetic */ String OooO0oO;

            public OooO00o(int i, String str) {
                this.OooO0o = i;
                this.OooO0oO = str;
            }

            @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
            public final void OooO00o() throws Exception {
                AbstractC1316da.this.OooOOoo(this.OooO0o, AbstractC1316da.OooOOo0(this.OooO0oO), OooO0o.this.OooO00o);
            }
        }

        public OooO0o(String str, String str2, String str3) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
            this.OooO0OO = str3;
        }

        @Override // com.google.android.exoplayer2.util.C1995wa.OooO0O0
        public final /* synthetic */ void OooO00o(C1995wa<byte[], String> waVar, String str) {
            String str2 = str;
            int i = waVar.OooOo0;
            if (i != 200) {
                AbstractC1316da.this.OooOO0O(new OooO00o(i, str2));
            }
            if ((i < 200 || i >= 300) && i != 400) {
                String str3 = AbstractC1316da.this.OooOO0o;
                C1779qa.OooOOOO(str3, "Analytics report sent with error " + this.OooO0O0);
                AbstractC1316da daVar = AbstractC1316da.this;
                daVar.OooOO0O(new OooOO0(this.OooO00o));
                return;
            }
            String str4 = AbstractC1316da.this.OooOO0o;
            C1779qa.OooOOOO(str4, "Analytics report sent to " + this.OooO0O0);
            String str5 = AbstractC1316da.this.OooOO0o;
            C1779qa.OooO0OO(3, str5, "FlurryDataSender: report " + this.OooO00o + " sent. HTTP response: " + i);
            String str6 = AbstractC1316da.this.OooOO0o;
            StringBuilder sb = new StringBuilder("FlurryDataSender:");
            sb.append(AbstractC1316da.OooOOo0(str2));
            C1779qa.OooO0OO(3, str6, sb.toString());
            if (str2 != null) {
                C1779qa.OooO0OO(3, AbstractC1316da.this.OooOO0o, "HTTP response: ".concat(String.valueOf(str2)));
            }
            AbstractC1316da daVar2 = AbstractC1316da.this;
            daVar2.OooOO0O(new OooO(i, this.OooO00o, this.OooO0OO));
            AbstractC1316da.this.OooO0O0();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.da$OooOO0 */
    /* loaded from: classes6.dex */
    public class OooOO0 extends AbstractRunnableC1888tb {
        public final /* synthetic */ String OooO0o;

        public OooOO0(String str) {
            this.OooO0o = str;
        }

        @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
        public final void OooO00o() {
            AbstractC1279ca caVar = AbstractC1316da.this.OooOOO;
            if (caVar != null) {
                caVar.OooO0O0();
            }
            if (!AbstractC1316da.this.OooOOOO.remove(this.OooO0o)) {
                String str = AbstractC1316da.this.OooOO0o;
                C1779qa.OooO0OO(6, str, "Internal error. Block with id = " + this.OooO0o + " was not in progress state");
            }
        }
    }

    public AbstractC1316da(String str, String str2) {
        super(str2, C1996wb.OooO00o(C1996wb.OooO0O0.REPORTS));
        OooO00o oooO00o = new OooO00o();
        this.OooOOo = oooO00o;
        this.OooOO0o = str2;
        this.OooOOo0.OooOo00(oooO00o);
        this.OooOOOo = new C1389fa(str);
    }

    public static /* synthetic */ String OooOOo0(String str) {
        if (str != null && str.contains("<body>") && str.contains("</body>")) {
            return str.substring(str.indexOf("<body>") + 6, str.indexOf("</body>"));
        }
        StringBuilder sb = new StringBuilder("Can not parse http error message: ");
        if (str == null) {
            str = "NULL";
        }
        sb.append(str);
        return sb.toString();
    }

    public final void OooO0O0() {
        OooOO0O(new OooO0OO());
    }

    public abstract void OooOOoo(int i, String str, String str2);

    public abstract String OooOo();

    public final void OooOo0(byte[] bArr, String str, String str2) {
        if (bArr == null || bArr.length == 0) {
            C1779qa.OooO0OO(6, this.OooOO0o, "Report that has to be sent is EMPTY or NULL");
            return;
        }
        OooOO0O(new OooO0O0(bArr, str, str2));
        OooO0O0();
    }

    public final void OooOo00(AbstractC1279ca caVar) {
        this.OooOOO = caVar;
    }

    public final void OooOo0O(byte[] bArr, String str, String str2) {
        String str3 = this.OooOOO0 + str + "_" + str2;
        C1352ea eaVar = new C1352ea(bArr);
        String str4 = eaVar.OooO00o;
        C1352ea.OooO0O0(str4).OooO0O0(eaVar);
        C1779qa.OooO0OO(5, this.OooOO0o, "Saving Block File " + str4 + " at " + C1742p9.OooO00o().getFileStreamPath(C1352ea.OooO00o(str4)));
        this.OooOOOo.OooO0OO(eaVar, str3);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [byte[], RequestObjectType] */
    public final void OooOo0o() {
        if (!C1564ka.OooO00o()) {
            C1779qa.OooO0OO(5, this.OooOO0o, "Reports were not sent! No Internet connection!");
            return;
        }
        List<String> OooO00o2 = this.OooOOOo.OooO00o();
        if (OooO00o2.isEmpty()) {
            C1779qa.OooO0OO(4, this.OooOO0o, "No more reports to send.");
            return;
        }
        for (String str : OooO00o2) {
            if (OooOoO0()) {
                List<String> OooOO0O = this.OooOOOo.OooOO0O(str);
                String str2 = this.OooOO0o;
                C1779qa.OooO0OO(4, str2, "Number of not sent blocks = " + OooOO0O.size());
                for (String str3 : OooOO0O) {
                    if (!this.OooOOOO.contains(str3)) {
                        if (OooOoO0()) {
                            C1352ea OooO00o3 = C1352ea.OooO0O0(str3).OooO00o();
                            if (OooO00o3 == null) {
                                C1779qa.OooO0OO(6, this.OooOO0o, "Internal ERROR! Cannot read!");
                                this.OooOOOo.OooO0o0(str3, str);
                            } else {
                                ?? r6 = OooO00o3.OooO0O0;
                                if (r6 == 0 || r6.length == 0) {
                                    C1779qa.OooO0OO(6, this.OooOO0o, "Internal ERROR! Report is empty!");
                                    this.OooOOOo.OooO0o0(str3, str);
                                } else {
                                    C1779qa.OooO0OO(5, this.OooOO0o, "Reading block info ".concat(String.valueOf(str3)));
                                    this.OooOOOO.add(str3);
                                    String OooOo = OooOo();
                                    String str4 = this.OooOO0o;
                                    C1779qa.OooO0OO(4, str4, "FlurryDataSender: start upload data with id = " + str3 + " to " + OooOo);
                                    C1995wa waVar = new C1995wa();
                                    waVar.OooOO0 = OooOo;
                                    waVar.OooO0o = 100000;
                                    waVar.OooOO0O = C2068ya.OooO0OO.kPost;
                                    waVar.OooO0O0("Content-Type", "application/octet-stream");
                                    waVar.OooO0O0("X-Flurry-Api-Key", C2067y9.OooO00o().OooO0O0());
                                    waVar.OooOooO = new C1390fb();
                                    waVar.OooOooo = new C1565kb();
                                    waVar.OooOoo0 = r6;
                                    C1812r8 r8Var = C1856sg.OooO00o().OooO0oo;
                                    waVar.OooOo = r8Var != null && r8Var.OooOOOO;
                                    waVar.OooOoOO = new OooO0o(str3, OooOo, str);
                                    C1599la.OooO0o().OooO0OO(this, waVar);
                                }
                            }
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public final int OooOoO() {
        return this.OooOOOO.size();
    }

    public final boolean OooOoO0() {
        return OooOoO() <= 5;
    }

    /* renamed from: a */
    public final void m966a() {
        C1389fa faVar = this.OooOOOo;
        String str = faVar.OooO00o;
        ArrayList<String> arrayList = new ArrayList();
        File fileStreamPath = C1742p9.OooO00o().getFileStreamPath(".FlurrySenderIndex.info.".concat(String.valueOf(str)));
        C1779qa.OooO0OO(5, "FlurryDataSenderIndex", "isOldIndexFilePresent: for " + str + fileStreamPath.exists());
        if (fileStreamPath.exists()) {
            List<String> OooO0O02 = faVar.OooO0O0(str);
            if (OooO0O02 != null && OooO0O02.size() > 0) {
                arrayList.addAll(OooO0O02);
                for (String str2 : arrayList) {
                    faVar.OooO0oO(str2);
                }
            }
            C1389fa.OooO0oo(str);
        } else {
            List<C1424ga> list = (List) new C1785qg(C1742p9.OooO00o().getFileStreamPath(C1389fa.OooO(faVar.OooO00o)), str, 1, new C1389fa.OooO00o(faVar)).OooO00o();
            if (list == null) {
                C1779qa.OooOO0o("FlurryDataSenderIndex", "New main file also not found. returning..");
                OooO0O0();
            }
            for (C1424ga gaVar : list) {
                arrayList.add(gaVar.OooO00o);
            }
        }
        for (String str3 : arrayList) {
            List<String> OooOO02 = faVar.OooOO0(str3);
            if (OooOO02 != null && !OooOO02.isEmpty()) {
                faVar.OooO0O0.put(str3, OooOO02);
            }
        }
        OooO0O0();
    }
}
