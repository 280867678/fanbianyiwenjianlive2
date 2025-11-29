package com.alipay.security.mobile.module.http;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.aa;
import com.alipay.android.phone.mrpc.core.h;
import com.alipay.android.phone.mrpc.core.w;
import com.alipay.security.mobile.module.http.constant.a;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

public class b implements a {
    private static b d;
    private static DataReportResult e;
    private w a = null;
    private BugTrackMessageService b = null;
    private DataReportService c = null;

    private b(Context context, String str) {
        aa aaVar = new aa();
        aaVar.a(str);
        this.a = new h(context);
        this.b = (BugTrackMessageService) this.a.a(BugTrackMessageService.class, aaVar);
        this.c = (DataReportService) this.a.a(DataReportService.class, aaVar);
    }

    public static synchronized b a(Context context, String str) {
        b bVar;
        synchronized (b.class) {
            if (d == null) {
                d = new b(context, str);
            }
            bVar = d;
        }
        return bVar;
    }

    public DataReportResult a(DataReportRequest dataReportRequest) {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.c != null) {
            e = null;
            new Thread(new c(this, dataReportRequest)).start();
            int i = a.a;
            while (e == null && i >= 0) {
                Thread.sleep(50);
                i -= 50;
            }
        }
        return e;
    }

    public boolean a(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.alipay.security.mobile.module.http.b.a(java.lang.String):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = com.alipay.security.mobile.module.a.a.a(r4);
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
        return r1;
        r0 = r3.b;
        if (r0 == 0) goto L_0x002e;
        r2 = 0;
        r4 = com.alipay.security.mobile.module.a.a.f(r4);
        r2 = r0.logCollect(r4);
        goto L_0x0017;
        r4 = com.alipay.security.mobile.module.a.a.a(r2);
        if (r4 != 0) goto L_0x002e;
        r4 = new org.json.JSONObject;
        r4.<init>(r2);
        r0 = "success";
        r4 = r4.get(r0);
        r4 = (java.lang.Boolean) r4;
        r1 = r4.booleanValue();
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.security.mobile.module.http.b.a(java.lang.String):boolean");
    }
}
