package com.alipay.apmobilesecuritysdk.common;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.e.h;
import java.util.ArrayList;
import java.util.List;

public final class a {
    public static boolean a(Context context) {
        List arrayList = new ArrayList();
        arrayList.add(h.e(context));
        return a(arrayList) || a(new RushTimeUtil$1());
    }

    private static boolean a(java.util.List<java.lang.String> r8) {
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
        r0 = new java.text.SimpleDateFormat;
        r1 = "yyyy-MM-dd HH:mm:ss";
        r0.<init>(r1);
        r1 = 0;
        r0.setLenient(r1);
        r2 = java.lang.Math.random();
        r4 = 4627448617123184640; // 0x4038000000000000 float:0.0 double:24.0;
        r2 = r2 * r4;
        r4 = 4633641066610819072; // 0x404e000000000000 float:0.0 double:60.0;
        r2 = r2 * r4;
        r2 = r2 * r4;
        r2 = (int) r2;
        r3 = 1;
        r2 = r2 * 1;
        r8 = r8.iterator();	 Catch:{ Exception -> 0x008a }
    L_0x0022:
        r4 = r8.hasNext();	 Catch:{ Exception -> 0x008a }
        if (r4 == 0) goto L_0x008a;	 Catch:{ Exception -> 0x008a }
    L_0x0028:
        r4 = r8.next();	 Catch:{ Exception -> 0x008a }
        r4 = (java.lang.String) r4;	 Catch:{ Exception -> 0x008a }
        r5 = "&";	 Catch:{ Exception -> 0x008a }
        r4 = r4.split(r5);	 Catch:{ Exception -> 0x008a }
        if (r4 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x008a }
    L_0x0036:
        r5 = r4.length;	 Catch:{ Exception -> 0x008a }
        r6 = 2;	 Catch:{ Exception -> 0x008a }
        if (r5 != r6) goto L_0x0022;	 Catch:{ Exception -> 0x008a }
    L_0x003a:
        r5 = new java.util.Date;	 Catch:{ Exception -> 0x008a }
        r5.<init>();	 Catch:{ Exception -> 0x008a }
        r6 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x008a }
        r6.<init>();	 Catch:{ Exception -> 0x008a }
        r7 = r4[r1];	 Catch:{ Exception -> 0x008a }
        r6.append(r7);	 Catch:{ Exception -> 0x008a }
        r7 = " 00:00:00";	 Catch:{ Exception -> 0x008a }
        r6.append(r7);	 Catch:{ Exception -> 0x008a }
        r6 = r6.toString();	 Catch:{ Exception -> 0x008a }
        r6 = r0.parse(r6);	 Catch:{ Exception -> 0x008a }
        r7 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x008a }
        r7.<init>();	 Catch:{ Exception -> 0x008a }
        r4 = r4[r3];	 Catch:{ Exception -> 0x008a }
        r7.append(r4);	 Catch:{ Exception -> 0x008a }
        r4 = " 23:59:59";	 Catch:{ Exception -> 0x008a }
        r7.append(r4);	 Catch:{ Exception -> 0x008a }
        r4 = r7.toString();	 Catch:{ Exception -> 0x008a }
        r4 = r0.parse(r4);	 Catch:{ Exception -> 0x008a }
        r7 = java.util.Calendar.getInstance();	 Catch:{ Exception -> 0x008a }
        r7.setTime(r4);	 Catch:{ Exception -> 0x008a }
        r4 = 13;	 Catch:{ Exception -> 0x008a }
        r7.add(r4, r2);	 Catch:{ Exception -> 0x008a }
        r4 = r7.getTime();	 Catch:{ Exception -> 0x008a }
        r6 = r5.after(r6);	 Catch:{ Exception -> 0x008a }
        if (r6 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x008a }
    L_0x0083:
        r4 = r5.before(r4);	 Catch:{ Exception -> 0x008a }
        if (r4 == 0) goto L_0x0022;
    L_0x0089:
        return r3;
    L_0x008a:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.apmobilesecuritysdk.common.a.a(java.util.List):boolean");
    }
}
