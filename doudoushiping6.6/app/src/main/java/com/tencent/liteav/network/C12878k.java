package com.tencent.liteav.network;

import android.content.Context;
import android.os.Handler;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import java.util.Iterator;
import java.util.Vector;

/* renamed from: com.tencent.liteav.network.k */
/* loaded from: classes5.dex */
public class C12878k {

    /* renamed from: a */
    private String f44871a = "";

    /* renamed from: b */
    private String f44872b = "";

    /* renamed from: c */
    private int f44873c = 0;

    /* renamed from: d */
    private String f44874d = "";

    /* renamed from: e */
    private Handler f44875e;

    /* renamed from: com.tencent.liteav.network.k$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12885a {
        /* renamed from: a */
        void mo28098a(int i, String str, Vector<C12869e> vector);
    }

    public C12878k(Context context) {
        if (context != null) {
            this.f44875e = new Handler(context.getMainLooper());
        }
    }

    /* renamed from: a */
    public String m28114a() {
        return this.f44871a;
    }

    /* renamed from: b */
    public String m28105b() {
        return this.f44872b;
    }

    /* renamed from: c */
    public int m28102c() {
        return this.f44873c;
    }

    /* renamed from: d */
    public String m28100d() {
        return this.f44874d;
    }

    /* renamed from: a */
    public int m28109a(String str, int i, final AbstractC12885a aVar) {
        this.f44871a = "";
        this.f44872b = "";
        this.f44873c = 0;
        this.f44874d = "";
        if (str == null || str.isEmpty()) {
            return -1;
        }
        final String streamIDByStreamUrl = TXCCommonUtil.getStreamIDByStreamUrl(str);
        if (streamIDByStreamUrl == null || streamIDByStreamUrl.isEmpty()) {
            return -2;
        }
        final String a = m28108a("bizid", str);
        final String a2 = m28108a("txSecret", str);
        final String a3 = m28108a("txTime", str);
        if (!m28106a(true, a, a3, a2)) {
            return -3;
        }
        m28107a(streamIDByStreamUrl, a, a2, a3, i, new AbstractC12885a() { // from class: com.tencent.liteav.network.k.1
            @Override // com.tencent.liteav.network.C12878k.AbstractC12885a
            /* renamed from: a */
            public void mo28098a(int i2, String str2, Vector<C12869e> vector) {
                C12878k.this.f44871a = streamIDByStreamUrl;
                C12878k.this.f44872b = a;
                C12878k.this.f44873c = i2;
                C12878k.this.f44874d = str2;
                if (vector == null || vector.isEmpty()) {
                    AbstractC12885a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo28098a(i2, str2, null);
                        return;
                    }
                    return;
                }
                Vector<C12869e> vector2 = new Vector<>();
                Iterator<C12869e> it2 = vector.iterator();
                while (it2.hasNext()) {
                    C12869e next = it2.next();
                    String str3 = next.f44839a;
                    if (str3.indexOf("?") != -1) {
                        str3 = str3.substring(0, str3.indexOf("?"));
                    }
                    vector2.add(new C12869e(str3 + "?txSecret=" + a2 + "&txTime=" + a3 + "&bizid=" + a, next.f44840b));
                }
                if (aVar != null) {
                    Iterator<C12869e> it3 = vector2.iterator();
                    while (it3.hasNext()) {
                        C12869e next2 = it3.next();
                        TXCLog.m29916e("TXRTMPAccUrlFetcher", "accurl = " + next2.f44839a + " quic = " + next2.f44840b);
                    }
                    aVar.mo28098a(i2, str2, vector2);
                }
            }
        });
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m28106a(boolean z, String str, String str2, String str3) {
        return z ? str != null && !str.isEmpty() && str2 != null && !str2.isEmpty() && str3 != null && !str3.isEmpty() : (str == null || str2 == null || str3 == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public long m28099e() {
        return C12451b.m29990a().m29981a("Network", "AccRetryCountWithoutSecret");
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [com.tencent.liteav.network.k$2] */
    /* renamed from: a */
    private void m28107a(final String str, final String str2, final String str3, final String str4, final int i, final AbstractC12885a aVar) {
        new Thread("getRTMPAccUrl") { // from class: com.tencent.liteav.network.k.2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01fd A[Catch: Exception -> 0x0240, TryCatch #0 {Exception -> 0x0240, blocks: (B:59:0x01e8, B:61:0x01ee, B:63:0x01fd, B:65:0x0202, B:67:0x0208, B:69:0x0217, B:70:0x021b, B:72:0x0221, B:73:0x022b, B:75:0x0231), top: B:91:0x01e8 }] */
            /* JADX WARN: Removed duplicated region for block: B:91:0x01e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r12v0 */
            /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
            /* JADX WARN: Type inference failed for: r12v3 */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 635
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.network.C12878k.C128802.run():void");
            }
        }.start();
    }

    /* renamed from: a */
    private String m28108a(String str, String str2) {
        String[] split;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return null;
        }
        String lowerCase = str.toLowerCase();
        for (String str3 : str2.split("[?&]")) {
            if (str3.indexOf("=") != -1) {
                String[] split2 = str3.split("[=]");
                if (split2.length == 2) {
                    String str4 = split2[0];
                    String str5 = split2[1];
                    if (str4 != null && str4.toLowerCase().equalsIgnoreCase(lowerCase)) {
                        return str5;
                    }
                } else {
                    continue;
                }
            }
        }
        return "";
    }
}
