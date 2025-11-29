package com.p232b;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.text.TextUtils;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.b.by */
/* loaded from: classes.dex */
public final class CoManager {

    /* renamed from: d */
    private Context f12720d;

    /* renamed from: c */
    private String f12719c = "com.amap.opensdk.co.CoManager";

    /* renamed from: e */
    private Object f12721e = null;

    /* renamed from: a */
    boolean f12717a = false;

    /* renamed from: b */
    boolean f12718b = false;

    /* renamed from: f */
    private int f12722f = -1;

    /* renamed from: g */
    private boolean f12723g = false;

    public CoManager(Context context) {
        this.f12720d = context;
    }

    /* renamed from: a */
    private static String m12304a(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sv", "4.3.0");
            jSONObject.put("als", "S128DF1572465B890OE3F7A13167KLEI");
            jSONObject.put("pn", C2627dd.m11855c(context));
            jSONObject.put("ak", C2627dd.m11852f(context));
            jSONObject.put("ud", C2641dh.m11813h(context));
            jSONObject.put("au", C2641dh.m11820b(context));
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static String m12303a(C2586bx bxVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (bxVar == null) {
                return null;
            }
            C2585bw c = bxVar.m12322c();
            C2585bw d = bxVar.m12320d();
            if (c != null) {
                jSONObject.put("mainCgi", c.m12348a());
            }
            if (d != null) {
                jSONObject.put("mainCgi2", d.m12348a());
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSCoManager", "buildCgiJsonStr");
            return null;
        }
    }

    /* renamed from: a */
    private void m12301a(C2586bx bxVar, List<ScanResult> list, AMapLocationServer aMapLocationServer, int i) {
        try {
            if (m12294d() && C2613cu.m11995a(aMapLocationServer)) {
                m12293e();
                if (this.f12721e != null) {
                    String a = m12303a(bxVar);
                    ScanResult[] a2 = m12299a(list);
                    if (i == 1) {
                        C2609cp.m12067a(this.f12721e, "trainingFps", new Class[]{String.class, ScanResult[].class}, new Object[]{a, a2});
                    } else if (i == 2) {
                        C2609cp.m12067a(this.f12721e, "correctOfflineLocation", new Class[]{String.class, ScanResult[].class, Double.TYPE, Double.TYPE}, new Object[]{a, a2, Double.valueOf(aMapLocationServer.getLatitude()), Double.valueOf(aMapLocationServer.getLongitude())});
                    } else {
                        return;
                    }
                    this.f12718b = true;
                }
            }
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("action-");
            sb.append(1 == i ? "training" : "correct");
            C2607cm.m12093a(th, "APSCoManager", sb.toString());
        }
    }

    /* renamed from: a */
    private static void m12300a(String str, String str2, String str3) {
        if (!str2.endsWith(File.separator)) {
            str2 = str2 + File.separator;
        }
        C2613cu.m11966e(str2);
        C2613cu.m11979b(str, str2 + str3);
    }

    /* renamed from: a */
    private static ScanResult[] m12299a(List<ScanResult> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            ScanResult[] scanResultArr = new ScanResult[list.size()];
            for (int i = 0; i < list.size(); i++) {
                scanResultArr[i] = list.get(i);
            }
            return scanResultArr;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSCoManager", "buildScanResults");
            return null;
        }
    }

    /* renamed from: d */
    private boolean m12294d() {
        if (!C2605cl.m12152C()) {
            m12296c();
            return false;
        } else if (C2605cl.m12151D()) {
            return true;
        } else {
            if (this.f12718b) {
                try {
                    if (this.f12721e != null) {
                        C2609cp.m12066a(this.f12721e, "destroyOfflineLoc", new Object[0]);
                    }
                } catch (Throwable th) {
                    C2607cm.m12093a(th, "APSCoManager", "destroyOffline");
                }
                this.f12718b = false;
            }
            return false;
        }
    }

    /* renamed from: e */
    private void m12293e() {
        try {
            if (this.f12721e == null && !this.f12723g && C2605cl.m12148G()) {
                C2651dn a = C2607cm.m12094a("co", "1.0.0");
                this.f12723g = ReportUtil.m12048a(this.f12720d, a);
                if (this.f12723g) {
                    try {
                        this.f12721e = C2684x.m11592a(this.f12720d, a, this.f12719c, null, new Class[]{Context.class}, new Object[]{this.f12720d});
                        if (this.f12720d != null) {
                            String a2 = m12304a(this.f12720d);
                            if (this.f12721e != null) {
                                C2609cp.m12066a(this.f12721e, "init", a2);
                            }
                        }
                        String a3 = C2684x.m11594a(this.f12720d, a);
                        if (!TextUtils.isEmpty(a3)) {
                            StringBuffer stringBuffer = new StringBuffer();
                            String str = this.f12720d.getApplicationContext().getFilesDir().getAbsolutePath() + File.separator + "loc_cozip";
                            String substring = a3.substring(a3.lastIndexOf(File.separator) + 1, a3.lastIndexOf("."));
                            boolean c = C2613cu.m11972c(str, substring);
                            boolean b = C2611ct.m12014b(this.f12720d, "pref", "ok4", false);
                            if (!c || b) {
                                C2611ct.m12019a(this.f12720d, "pref", "ok4", false);
                                m12300a(a3, str, substring);
                            }
                            Context context = this.f12720d;
                            String a4 = C2653do.m11733a();
                            if (!TextUtils.isEmpty(a4)) {
                                stringBuffer.append(str);
                                stringBuffer.append(File.separator);
                                stringBuffer.append(substring);
                                stringBuffer.append(File.separator);
                                stringBuffer.append("libs");
                                stringBuffer.append(File.separator);
                                stringBuffer.append(a4);
                                stringBuffer.append(File.separator);
                                stringBuffer.append("libapssdk.so");
                                String stringBuffer2 = stringBuffer.toString();
                                File file = new File(stringBuffer2);
                                if (!file.exists()) {
                                    m12300a(a3, str, substring);
                                }
                                if (file.exists() && this.f12721e != null) {
                                    C2609cp.m12066a(this.f12721e, "loadSo", stringBuffer2);
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                } else {
                    this.f12723g = true;
                }
            }
            int F = C2605cl.m12149F();
            if (this.f12722f != F) {
                this.f12722f = F;
                if (this.f12721e != null) {
                    C2609cp.m12066a(this.f12721e, "setCloudConfigVersion", Integer.valueOf(F));
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSCoManager", "initOffLocation");
        }
    }

    /* renamed from: a */
    public final AMapLocationServer m12302a(C2586bx bxVar, List<ScanResult> list, AMapLocationServer aMapLocationServer) {
        String e;
        try {
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSCoManager", "getOffLoc");
        }
        if (!m12294d()) {
            return aMapLocationServer;
        }
        if (aMapLocationServer != null && aMapLocationServer.getErrorCode() == 7) {
            return aMapLocationServer;
        }
        m12293e();
        if (this.f12721e != null) {
            this.f12718b = true;
            Object a = C2609cp.m12067a(this.f12721e, "getOfflineLoc", new Class[]{String.class, ScanResult[].class, Boolean.TYPE}, new Object[]{m12303a(bxVar), m12299a(list), false});
            if (a != null) {
                JSONObject jSONObject = new JSONObject((String) a);
                AMapLocationServer aMapLocationServer2 = new AMapLocationServer("lbs");
                aMapLocationServer2.m12645b(jSONObject);
                if (C2613cu.m11995a(aMapLocationServer2)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    if (aMapLocationServer2.m12640e().equals("file")) {
                        e = "基站离线定位";
                    } else if (aMapLocationServer2.m12640e().equals("wifioff")) {
                        e = "WIFI离线定位";
                    } else {
                        stringBuffer.append("离线定位，");
                        e = aMapLocationServer2.m12640e();
                    }
                    stringBuffer.append(e);
                    stringBuffer.append("，在线定位失败原因:" + aMapLocationServer.getErrorInfo());
                    aMapLocationServer2.setLocationDetail(stringBuffer.toString());
                    aMapLocationServer2.setLocationType(8);
                }
                return aMapLocationServer2;
            }
        }
        return aMapLocationServer;
    }

    /* renamed from: a */
    public final void m12305a() {
        try {
            if (!C2605cl.m12152C()) {
                m12296c();
            } else if (!C2605cl.m12150E()) {
                if (this.f12717a) {
                    if (this.f12721e != null) {
                        C2609cp.m12066a(this.f12721e, "destroyCollect", new Object[0]);
                    }
                    this.f12717a = false;
                }
            } else if (!this.f12717a) {
                m12293e();
                if (this.f12721e != null) {
                    C2609cp.m12066a(this.f12721e, "startCollect", new Object[0]);
                    this.f12717a = true;
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSCoManager", "startCollection");
        }
    }

    /* renamed from: b */
    public final String m12298b() {
        try {
            if (!C2605cl.m12152C()) {
                m12296c();
                return null;
            } else if (this.f12721e != null) {
                return (String) C2609cp.m12066a(this.f12721e, "getCollectVersion", new Object[0]);
            } else {
                return null;
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSCoManager", "getCollectionVersion");
            return null;
        }
    }

    /* renamed from: b */
    public final void m12297b(C2586bx bxVar, List<ScanResult> list, AMapLocationServer aMapLocationServer) {
        try {
            m12301a(bxVar, list, aMapLocationServer, 1);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSCoManager", "trainingFps");
        }
    }

    /* renamed from: c */
    public final void m12296c() {
        try {
            if (this.f12721e != null) {
                C2609cp.m12066a(this.f12721e, "destroy", new Object[0]);
            }
            this.f12717a = false;
            this.f12718b = false;
            this.f12721e = null;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSCoManager", "destroy");
        }
    }

    /* renamed from: c */
    public final void m12295c(C2586bx bxVar, List<ScanResult> list, AMapLocationServer aMapLocationServer) {
        try {
            m12301a(bxVar, list, aMapLocationServer, 2);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSCoManager", "correctOffLoc");
        }
    }
}
