package com.p232b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.ArrayList;
import org.slf4j.Marker;

/* compiled from: Req.java */
@SuppressLint({"NewApi"})
/* renamed from: com.b.ck */
/* loaded from: classes.dex */
public final class C2604ck {

    /* renamed from: J */
    public static String f12842J;

    /* renamed from: L */
    public static String f12843L;

    /* renamed from: a */
    public String f12857a = "1";

    /* renamed from: b */
    public short f12858b = 0;

    /* renamed from: c */
    public String f12859c = null;

    /* renamed from: d */
    public String f12860d = null;

    /* renamed from: e */
    public String f12861e = null;

    /* renamed from: f */
    public String f12862f = null;

    /* renamed from: g */
    public String f12863g = null;

    /* renamed from: h */
    public String f12864h = null;

    /* renamed from: i */
    public String f12865i = null;

    /* renamed from: j */
    public String f12866j = null;

    /* renamed from: k */
    public String f12867k = null;

    /* renamed from: l */
    public String f12868l = null;

    /* renamed from: m */
    public String f12869m = null;

    /* renamed from: n */
    public String f12870n = null;

    /* renamed from: o */
    public String f12871o = null;

    /* renamed from: p */
    public String f12872p = null;

    /* renamed from: q */
    public String f12873q = null;

    /* renamed from: r */
    public String f12874r = null;

    /* renamed from: s */
    public String f12875s = null;

    /* renamed from: t */
    public String f12876t = null;

    /* renamed from: u */
    public String f12877u = null;

    /* renamed from: v */
    public String f12878v = null;

    /* renamed from: w */
    public String f12879w = null;

    /* renamed from: x */
    public String f12880x = null;

    /* renamed from: y */
    public String f12881y = null;

    /* renamed from: z */
    public int f12882z = 0;

    /* renamed from: A */
    public String f12844A = null;

    /* renamed from: B */
    public String f12845B = null;

    /* renamed from: C */
    public ArrayList<C2585bw> f12846C = new ArrayList<>();

    /* renamed from: D */
    public String f12847D = null;

    /* renamed from: E */
    public String f12848E = null;

    /* renamed from: F */
    public ArrayList<ScanResult> f12849F = new ArrayList<>();

    /* renamed from: G */
    public String f12850G = null;

    /* renamed from: H */
    public String f12851H = null;

    /* renamed from: I */
    public byte[] f12852I = null;

    /* renamed from: N */
    private byte[] f12855N = null;

    /* renamed from: O */
    private int f12856O = 0;

    /* renamed from: K */
    public String f12853K = null;

    /* renamed from: M */
    public String f12854M = null;

    /* renamed from: a */
    private String m12156a(String str, int i) {
        String[] split = this.f12845B.split("\\*")[i].split(",");
        if ("lac".equals(str)) {
            return split[0];
        }
        if ("cellid".equals(str)) {
            return split[1];
        }
        if ("signal".equals(str)) {
            return split[2];
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (r0.length != 6) goto L_0x000f;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte[] m12157a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ":"
            java.lang.String[] r0 = r7.split(r0)
            r1 = 6
            byte[] r2 = new byte[r1]
            r3 = 0
            if (r0 == 0) goto L_0x000f
            int r4 = r0.length     // Catch: Throwable -> 0x003f
            if (r4 == r1) goto L_0x001c
        L_0x000f:
            java.lang.String[] r0 = new java.lang.String[r1]     // Catch: Throwable -> 0x003f
            r1 = 0
        L_0x0012:
            int r4 = r0.length     // Catch: Throwable -> 0x003f
            if (r1 >= r4) goto L_0x001c
            java.lang.String r4 = "0"
            r0[r1] = r4     // Catch: Throwable -> 0x003f
            int r1 = r1 + 1
            goto L_0x0012
        L_0x001c:
            r1 = 0
        L_0x001d:
            int r4 = r0.length     // Catch: Throwable -> 0x003f
            if (r1 >= r4) goto L_0x0059
            r4 = r0[r1]     // Catch: Throwable -> 0x003f
            int r4 = r4.length()     // Catch: Throwable -> 0x003f
            r5 = 2
            if (r4 <= r5) goto L_0x0031
            r4 = r0[r1]     // Catch: Throwable -> 0x003f
            java.lang.String r4 = r4.substring(r3, r5)     // Catch: Throwable -> 0x003f
            r0[r1] = r4     // Catch: Throwable -> 0x003f
        L_0x0031:
            r4 = r0[r1]     // Catch: Throwable -> 0x003f
            r5 = 16
            int r4 = java.lang.Integer.parseInt(r4, r5)     // Catch: Throwable -> 0x003f
            byte r4 = (byte) r4     // Catch: Throwable -> 0x003f
            r2[r1] = r4     // Catch: Throwable -> 0x003f
            int r1 = r1 + 1
            goto L_0x001d
        L_0x003f:
            r0 = move-exception
            java.lang.String r1 = "Req"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getMacBa "
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            com.p232b.C2607cm.m12093a(r0, r1, r7)
            java.lang.String r7 = "00:00:00:00:00:00"
            byte[] r2 = r6.m12157a(r7)
        L_0x0059:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2604ck.m12157a(java.lang.String):byte[]");
    }

    /* renamed from: b */
    private String m12155b(String str) {
        String str2 = this.f12844A;
        if (!str2.contains(str + ">")) {
            return "0";
        }
        String str3 = this.f12844A;
        int indexOf = str3.indexOf(str + ">");
        String str4 = this.f12844A;
        return this.f12844A.substring(indexOf + str.length() + 1, str4.indexOf("</" + str));
    }

    /* renamed from: a */
    public final void m12158a(Context context, boolean z, boolean z2, C2586bx bxVar, C2589bz bzVar, ConnectivityManager connectivityManager, String str, String str2) {
        String str3;
        NetworkInfo networkInfo;
        String str4;
        String str5;
        ArrayList<ScanResult> arrayList;
        int i;
        String str6 = "0";
        String f = C2627dd.m11852f(context);
        int f2 = C2613cu.m11965f();
        String str7 = "";
        String str8 = "";
        String str9 = "";
        this.f12853K = str2;
        String str10 = "api_serverSDK_130905";
        String str11 = "S128DF1572465B890OE3F7A13167KLEI";
        if (!z2) {
            str10 = "UC_nlp_20131029";
            str11 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int e = bxVar.m12319e();
        int f3 = bxVar.m12318f();
        TelephonyManager g = bxVar.m12317g();
        ArrayList<C2585bw> a = bxVar.m12347a();
        ArrayList<C2585bw> b = bxVar.m12326b();
        ArrayList<ScanResult> b2 = bzVar.m12286b();
        if (f3 == 2) {
            str6 = "1";
        }
        if (g != null) {
            if (TextUtils.isEmpty(C2607cm.f12956d)) {
                try {
                    C2607cm.f12956d = C2641dh.m11799v(context);
                } catch (Throwable th) {
                    str3 = "0";
                    C2607cm.m12093a(th, "Aps", "getApsReq part4");
                }
            }
            str3 = "0";
            if (TextUtils.isEmpty(C2607cm.f12956d)) {
                C2607cm.f12956d = "888888888888888";
            }
            if (TextUtils.isEmpty(C2607cm.f12957e)) {
                try {
                    C2607cm.f12957e = g.getSubscriberId();
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    C2607cm.m12093a(th2, "Aps", "getApsReq part2");
                }
            }
            if (TextUtils.isEmpty(C2607cm.f12957e)) {
                C2607cm.f12957e = "888888888888888";
            }
        } else {
            str3 = "0";
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            C2607cm.m12093a(th3, "Aps", "getApsReq part");
            networkInfo = null;
        }
        WifiInfo g2 = bzVar.m12280g();
        boolean a2 = C2589bz.m12289a(g2);
        if (C2613cu.m12000a(networkInfo) != -1) {
            str7 = C2613cu.m11982b(g);
            str8 = (!a2 || !bzVar.m12281f()) ? "1" : "2";
        }
        if (!a.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            switch (f3) {
                case 1:
                    str5 = str7;
                    C2585bw bwVar = a.get(0);
                    str4 = "0";
                    sb3.delete(0, sb3.length());
                    sb3.append("<mcc>");
                    sb3.append(bwVar.f12679a);
                    sb3.append("</mcc>");
                    sb3.append("<mnc>");
                    sb3.append(bwVar.f12680b);
                    sb3.append("</mnc>");
                    sb3.append("<lac>");
                    sb3.append(bwVar.f12681c);
                    sb3.append("</lac>");
                    sb3.append("<cellid>");
                    sb3.append(bwVar.f12682d);
                    sb3.append("</cellid>");
                    sb3.append("<signal>");
                    sb3.append(bwVar.f12688j);
                    sb3.append("</signal>");
                    String sb4 = sb3.toString();
                    int i2 = 1;
                    while (i2 < a.size()) {
                        C2585bw bwVar2 = a.get(i2);
                        sb.append(bwVar2.f12681c);
                        sb.append(",");
                        sb.append(bwVar2.f12682d);
                        sb.append(",");
                        sb.append(bwVar2.f12688j);
                        if (i2 < a.size() - 1) {
                            sb.append(Marker.ANY_MARKER);
                        }
                        i2++;
                        sb4 = sb4;
                    }
                    str9 = sb4;
                    break;
                case 2:
                    C2585bw bwVar3 = a.get(0);
                    str5 = str7;
                    sb3.delete(0, sb3.length());
                    sb3.append("<mcc>");
                    sb3.append(bwVar3.f12679a);
                    sb3.append("</mcc>");
                    sb3.append("<sid>");
                    sb3.append(bwVar3.f12685g);
                    sb3.append("</sid>");
                    sb3.append("<nid>");
                    sb3.append(bwVar3.f12686h);
                    sb3.append("</nid>");
                    sb3.append("<bid>");
                    sb3.append(bwVar3.f12687i);
                    sb3.append("</bid>");
                    if (bwVar3.f12684f > 0 && bwVar3.f12683e > 0) {
                        sb3.append("<lon>");
                        sb3.append(bwVar3.f12684f);
                        sb3.append("</lon>");
                        sb3.append("<lat>");
                        sb3.append(bwVar3.f12683e);
                        sb3.append("</lat>");
                    }
                    sb3.append("<signal>");
                    sb3.append(bwVar3.f12688j);
                    sb3.append("</signal>");
                    str9 = sb3.toString();
                    str4 = "0";
                    break;
                default:
                    str4 = "0";
                    str5 = str7;
                    break;
            }
            sb3.delete(0, sb3.length());
        } else {
            str4 = "0";
            str5 = str7;
        }
        if ((e & 4) != 4 || b.isEmpty()) {
            this.f12846C.clear();
        } else {
            this.f12846C.clear();
            this.f12846C.addAll(b);
        }
        if (bzVar.m12281f()) {
            if (a2) {
                sb2.append(bzVar.m12280g().getBSSID());
                sb2.append(",");
                int rssi = bzVar.m12280g().getRssi();
                if (rssi < -128 || rssi > 127) {
                    rssi = 0;
                }
                sb2.append(rssi);
                sb2.append(",");
                String ssid = g2.getSSID();
                try {
                    i = g2.getSSID().getBytes("UTF-8").length;
                } catch (Exception unused2) {
                    i = 32;
                }
                if (i >= 32) {
                    ssid = "unkwn";
                }
                sb2.append(ssid.replace(Marker.ANY_MARKER, "."));
            }
            if (!(b2 == null || (arrayList = this.f12849F) == null)) {
                arrayList.clear();
                this.f12849F.addAll(b2);
            }
        } else {
            bzVar.m12284c();
            ArrayList<ScanResult> arrayList2 = this.f12849F;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        if (!z) {
            this.f12858b = (short) 2;
        } else {
            this.f12858b = (short) 0;
        }
        this.f12859c = str10;
        this.f12860d = str11;
        this.f12862f = C2613cu.m11971d();
        this.f12863g = "android" + C2613cu.m11968e();
        this.f12864h = C2613cu.m11984b(context);
        this.f12865i = str6;
        this.f12866j = "0";
        this.f12867k = "0";
        this.f12868l = str4;
        this.f12869m = "0";
        this.f12870n = str3;
        this.f12871o = f;
        this.f12872p = C2607cm.f12956d;
        this.f12873q = C2607cm.f12957e;
        this.f12875s = String.valueOf(f2);
        this.f12876t = C2613cu.m11955i(context);
        this.f12878v = "4.3.0";
        this.f12879w = str;
        this.f12877u = "";
        this.f12880x = str5;
        this.f12881y = str8;
        this.f12882z = e;
        this.f12844A = str9;
        this.f12845B = sb.toString();
        this.f12847D = bxVar.m12313k();
        this.f12850G = C2589bz.m12276k();
        this.f12848E = sb2.toString();
        try {
            if (TextUtils.isEmpty(f12842J)) {
                f12842J = C2641dh.m11813h(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(f12843L)) {
                f12843L = C2641dh.m11820b(context);
            }
        } catch (Throwable unused4) {
        }
        sb.delete(0, sb.length());
        sb2.delete(0, sb2.length());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:190|195|367|196|197|200|(8:203|(1:205)(5:(1:208)|209|(1:211)|213|(2:215|(2:217|228)(4:218|(3:220|(1:399)(2:222|398)|224)|397|225))(1:(2:227|228)))|206|209|(0)|211|213|(0)(0))|229|(15:353|233|234|236|(1:269)(5:239|(1:241)|242|(3:244|(1:402)(7:246|(3:258|(1:260)|261)(6:252|(3:254|(1:256)|257)|263|(1:266)|267|401)|262|263|(1:266)|267|401)|268)|400)|270|(1:272)(11:274|376|275|276|277|278|279|(3:(1:283)|284|285)|281|284|285)|273|288|(1:290)(8:291|(1:293)(1:294)|295|(1:297)|298|(9:300|393|301|302|304|(1:306)|308|(2:312|404)(1:405)|313)|403|314)|315|372|316|(1:318)|(22:320|324|325|391|326|(1:328)|329|330|(3:389|332|333)|334|336|374|337|338|355|339|340|(1:342)(1:343)|344|(1:346)|347|348)(22:321|322|325|391|326|(0)|329|330|(0)|334|336|374|337|338|355|339|340|(0)(0)|344|(0)|347|348))|235|236|(0)|269|270|(0)(0)|273|288|(0)(0)|315|372|316|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x07c1, code lost:
        r0[r14] = 0;
        r2 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03ab A[Catch: Throwable -> 0x03c3, TryCatch #12 {Throwable -> 0x03c3, blocks: (B:180:0x03a3, B:182:0x03ab, B:183:0x03ae), top: B:373:0x03a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ae A[Catch: Throwable -> 0x03c3, TRY_LEAVE, TryCatch #12 {Throwable -> 0x03c3, blocks: (B:180:0x03a3, B:182:0x03ab, B:183:0x03ae), top: B:373:0x03a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03d6 A[Catch: Throwable -> 0x03ee, TryCatch #20 {Throwable -> 0x03ee, blocks: (B:188:0x03ce, B:190:0x03d6, B:191:0x03d9), top: B:388:0x03ce }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03d9 A[Catch: Throwable -> 0x03ee, TRY_LEAVE, TryCatch #20 {Throwable -> 0x03ee, blocks: (B:188:0x03ce, B:190:0x03d6, B:191:0x03d9), top: B:388:0x03ce }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x057d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x07ad  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x07b0 A[Catch: Throwable -> 0x07c1, TryCatch #11 {Throwable -> 0x07c1, blocks: (B:316:0x07a0, B:320:0x07b0, B:321:0x07b4), top: B:372:0x07a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x07b4 A[Catch: Throwable -> 0x07c1, TRY_LEAVE, TryCatch #11 {Throwable -> 0x07c1, blocks: (B:316:0x07a0, B:320:0x07b0, B:321:0x07b4), top: B:372:0x07a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x07d3 A[Catch: Throwable -> 0x07f4, TryCatch #22 {Throwable -> 0x07f4, blocks: (B:326:0x07cb, B:328:0x07d3, B:329:0x07dd), top: B:391:0x07cb }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x07e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] m12159a() {
        /*
            Method dump skipped, instructions count: 2141
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2604ck.m12159a():byte[]");
    }
}
