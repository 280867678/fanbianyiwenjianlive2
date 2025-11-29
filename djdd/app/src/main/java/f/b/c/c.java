package f.b.c;

import android.content.Context;
import com.ali.auth.third.core.model.Constants;
import d.b.a.q.p.z.b;
import f.b.c.e;
import f.c.g.a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: RemoteConfig.java */
/* loaded from: classes.dex */
public class c {
    private static Map<String, Integer> A = null;
    public static final String TB_SPEED_TS_ENABLE = "tsEnable";
    public static final String TB_SPEED_U_LAND = "preUland";
    private static c z;

    /* renamed from: a  reason: collision with root package name */
    private Map<String, String> f11448a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f11449b = true;

    /* renamed from: c  reason: collision with root package name */
    public boolean f11450c = false;

    /* renamed from: d  reason: collision with root package name */
    public long f11451d = 24;

    /* renamed from: e  reason: collision with root package name */
    public boolean f11452e = true;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public boolean f11453f = true;

    /* renamed from: g  reason: collision with root package name */
    public boolean f11454g = true;

    /* renamed from: h  reason: collision with root package name */
    public boolean f11455h = true;

    /* renamed from: i  reason: collision with root package name */
    public boolean f11456i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f11457j = false;

    /* renamed from: k  reason: collision with root package name */
    public boolean f11458k = true;
    public long l = 10;
    public String m = "";
    public String n = "";
    public String o = "";
    public String p = "";
    public String q = "";
    public long r = 20;
    public int s = 2;
    public boolean t = false;
    public int u = -1;
    public int v = -1;
    public final Set<String> w = new HashSet();
    public final Set<String> x = new HashSet();
    public boolean y = true;

    static {
        HashMap hashMap = new HashMap();
        A = hashMap;
        hashMap.put("2G", 32768);
        A.put("3G", Integer.valueOf((int) b.STANDARD_BUFFER_SIZE_BYTES));
        A.put("4G", 524288);
        A.put("WIFI", 524288);
        A.put("UNKONWN", 131072);
        A.put("NET_NO", 131072);
    }

    public static c c() {
        if (z == null) {
            synchronized (c.class) {
                if (z == null) {
                    z = new c();
                }
            }
        }
        return z;
    }

    public Integer a(String str) {
        if (d.a(str)) {
            return null;
        }
        return A.get(str);
    }

    public void b() {
        Map<String, String> a2 = i.a("mtopsdk_upload_switch");
        if (e.a(e.a.InfoEnable)) {
            e.c("mtopsdk.RemoteConfig", "[updateUploadRemoteConfig] uploadConfigItemsMap=" + a2);
        }
        if (a2 != null) {
            String str = a2.get("segmentRetryTimes");
            if (d.c(str)) {
                try {
                    int parseInt = Integer.parseInt(str);
                    if (parseInt >= 0) {
                        this.u = parseInt;
                    }
                } catch (Exception unused) {
                    e.e("mtopsdk.RemoteConfig", "[updateUploadRemoteConfig]parse segmentRetryTimes error,segmentRetryTimesStr=" + str);
                }
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.RemoteConfig", "[updateUploadRemoteConfig]remote segmentRetryTimesStr=" + str + ",segmentRetryTimes=" + this.u);
                }
            }
            String str2 = a2.get("uploadThreadNums");
            if (d.c(str)) {
                try {
                    int parseInt2 = Integer.parseInt(str2);
                    if (parseInt2 >= 0) {
                        this.v = parseInt2;
                    }
                } catch (Exception unused2) {
                    e.e("mtopsdk.RemoteConfig", "[updateUploadRemoteConfig]parse uploadThreadNums error,uploadThreadNumsStr=" + str2);
                }
                if (e.a(e.a.InfoEnable)) {
                    e.c("mtopsdk.RemoteConfig", "[updateUploadRemoteConfig]remote uploadThreadNumsStr=" + str2 + ",uploadThreadNums=" + this.v);
                }
            }
        }
    }

    public void a(String str, int i2) {
        if (!d.a(str) && i2 > 0) {
            A.put(str, Integer.valueOf(i2));
        }
    }

    public void a() {
        this.f11448a = i.a("mtopsdk_android_switch");
        if (e.a(e.a.InfoEnable)) {
            e.c("mtopsdk.RemoteConfig", "[updateRemoteConfig] configItemsMap=" + this.f11448a);
        }
        if (this.f11448a != null) {
            String a2 = a("enableErrorCodeMapping", Constants.SERVICE_SCOPE_FLAG_VALUE);
            this.f11449b = Constants.SERVICE_SCOPE_FLAG_VALUE.equals(a2);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setEnableErrorCodeMapping]remote enableErrorCodeMappingConfig=" + a2 + ",enableErrorCodeMapping=" + this.f11449b);
            }
            String a3 = a("enableBizErrorCodeMapping", "false");
            this.f11450c = Constants.SERVICE_SCOPE_FLAG_VALUE.equals(a3);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setEnableBizErrorCodeMapping]remote enableBizErrorCodeMappingConfig=" + a3 + ",enableBizErrorCodeMapping=" + this.f11450c);
            }
            String a4 = a("enableSpdy", Constants.SERVICE_SCOPE_FLAG_VALUE);
            this.f11452e = Constants.SERVICE_SCOPE_FLAG_VALUE.equals(a4);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setEnableSpdy]remote spdySwitchConfig=" + a4 + ",enableSpdy=" + this.f11452e);
            }
            String a5 = a("enableSsl", Constants.SERVICE_SCOPE_FLAG_VALUE);
            this.f11454g = Constants.SERVICE_SCOPE_FLAG_VALUE.equals(a5);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setEnableSsl]remote spdySslSwitchConfig=" + a5 + ",enableSsl=" + this.f11454g);
            }
            String a6 = a("enableCache", Constants.SERVICE_SCOPE_FLAG_VALUE);
            this.f11455h = Constants.SERVICE_SCOPE_FLAG_VALUE.equalsIgnoreCase(a6);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setEnableCache]remote cacheSwitchConfig=" + a6 + ",enableCache=" + this.f11455h);
            }
            String a7 = a("enableProperty", "false");
            this.f11456i = !"false".equalsIgnoreCase(a7);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setEnableProperty]remote mtopsdkPropertySwitchConfig=" + a7 + ",enableProperty=" + this.f11456i);
            }
            String a8 = a("degradeToSQLite", "false");
            this.f11457j = !"false".equalsIgnoreCase(a8);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setDegradeToSQLite]remote degradeToSQLiteConfig=" + a8 + ",degradeToSQLite=" + this.f11457j);
            }
            String a9 = a("enableNewExecutor", Constants.SERVICE_SCOPE_FLAG_VALUE);
            this.f11458k = Constants.SERVICE_SCOPE_FLAG_VALUE.equalsIgnoreCase(a9);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setEnableNewExecutor]remote enableNewExecutorConfig=" + a9 + ",enableNewExecutor=" + this.f11458k);
            }
            String a10 = a("apiLockInterval", (String) null);
            if (d.c(a10)) {
                try {
                    this.l = Long.parseLong(a10);
                } catch (Exception unused) {
                    e.b("mtopsdk.RemoteConfig", "[setApiLockInterval]parse apiLockIntervalConfig error,apiLockIntervalConfig=" + a10);
                }
            }
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setApiLockInterval]remote apiLockIntervalConfig=" + a10 + ",apiLockInterval=" + this.l);
            }
            String a11 = a("openPrefetch", "false");
            this.t = Constants.SERVICE_SCOPE_FLAG_VALUE.equalsIgnoreCase(a11);
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setPrefetch]remote openPrefetchConfig=" + a11 + ",prefetch=" + this.t);
            }
            try {
                a a12 = a.a(a.AbstractC0325a.INNER, (Context) null);
                if (a12.e().f11558e != null) {
                    g.a();
                    g.a(a12.e().f11558e, "MtopConfigStore", "", "openPrefetch", a11);
                } else {
                    e.b("mtopsdk.RemoteConfig", "[prefetch]context can't be null.wait INNER mtopInstance init.");
                }
            } catch (Exception unused2) {
                e.b("mtopsdk.RemoteConfig", "[prefetch]parse useSecAdapterConfig error,openPrefetchConfig=" + a11);
            }
            String a13 = a("antiAttackWaitInterval", (String) null);
            if (d.c(a13)) {
                try {
                    this.r = Long.parseLong(a13);
                } catch (Exception unused3) {
                    e.b("mtopsdk.RemoteConfig", "[setAntiAttackWaitInterval]parse antiAttackWaitIntervalConfig error,antiAttackWaitIntervalConfig=" + a13);
                }
            }
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setAntiAttackWaitInterval]remote antiAttackWaitIntervalConfig=" + a13 + ",antiAttackWaitInterval=" + this.r);
            }
            String a14 = a("bizErrorMappingCodeLength", (String) null);
            if (d.c(a14)) {
                try {
                    this.f11451d = Long.parseLong(a14);
                } catch (Exception unused4) {
                    e.b("mtopsdk.RemoteConfig", "[setBizErrorMappingCodeLength]parse bizErrorMappingCodeLengthConfig error,bizErrorMappingCodeLengthConfig=" + a14);
                }
            }
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[setBizErrorMappingCodeLength]remote bizErrorMappingCodeLengthConfig=" + a14 + ",bizErrorMappingCodeLength=" + this.f11451d);
            }
            this.m = a("individualApiLockInterval", "");
            this.n = a("degradeApiCacheList", "");
            this.o = a("removeCacheBlockList", "");
            this.p = a("degradeBizErrorMappingApiList", "");
            this.q = a("errorMappingMsg", "");
            String a15 = a("useSecurityAdapter", "");
            if (d.c(a15)) {
                try {
                    int parseInt = Integer.parseInt(a15);
                    if (parseInt != this.s) {
                        this.s = parseInt;
                        a a16 = a.a(a.AbstractC0325a.INNER, (Context) null);
                        if (a16.e().f11558e != null) {
                            g.a();
                            g.a(a16.e().f11558e, "MtopConfigStore", "", "useSecurityAdapter", a15);
                        } else {
                            e.b("mtopsdk.RemoteConfig", "[useSecurityAdapter]context can't be null.wait INNER mtopInstance init.");
                        }
                    }
                } catch (Exception unused5) {
                    e.b("mtopsdk.RemoteConfig", "[useSecurityAdapter]parse useSecAdapterConfig error,useSecAdapterConfig=" + a15);
                }
            }
            if (e.a(e.a.InfoEnable)) {
                e.c("mtopsdk.RemoteConfig", "[useSecurityAdapter]remote useSecurityAdapterSwitchConfig=" + a15 + ",useSecurityAdapter=" + this.s);
            }
            if (e.a(e.a.InfoEnable)) {
                StringBuilder sb = new StringBuilder((int) e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE);
                sb.append("[setOtherConfigItemKey] individualApiLockInterval =");
                sb.append(this.m);
                sb.append(", degradeApiCacheList =");
                sb.append(this.n);
                sb.append(", removeCacheBlockList =");
                sb.append(this.o);
                sb.append(", degradeBizErrorMappingApiList =");
                sb.append(this.p);
                sb.append(", errorMappingMsg =");
                sb.append(this.q);
                e.c("mtopsdk.RemoteConfig", sb.toString());
            }
        }
    }

    private String a(String str, String str2) {
        String str3 = null;
        try {
            if (this.f11448a != null) {
                str3 = this.f11448a.get(str);
            }
        } catch (Exception e2) {
            e.b("mtopsdk.RemoteConfig", "[getConfigItemByKey] get config item error; key=" + str, e2);
        }
        return str3 == null ? str2 : str3;
    }

    public void a(Context context) {
        String str = "";
        try {
            g.a();
            String a2 = g.a(context, "MtopConfigStore", str, "useSecurityAdapter");
            try {
                if (d.c(a2)) {
                    this.s = Integer.parseInt(a2);
                    if (e.a(e.a.InfoEnable)) {
                        e.c("mtopsdk.RemoteConfig", "[loadLocalConfig]local useSecurityAdapterSwitchConfig=" + a2 + ",useSecurityAdapter=" + this.s);
                    }
                }
                g.a();
                String a3 = g.a(context, "MtopConfigStore", str, "openPrefetch");
                if (d.c(a3)) {
                    this.t = Boolean.parseBoolean(a3);
                    if (e.a(e.a.InfoEnable)) {
                        e.c("mtopsdk.RemoteConfig", "[loadLocalConfig]local openPrefetchStr=" + a3 + ",prefetch=" + this.t);
                    }
                }
            } catch (Throwable unused) {
                str = a2;
                e.b("mtopsdk.RemoteConfig", "[loadLocalConfig]parse local useSecurityAdapter error, useSecAdapterStr=" + str);
            }
        } catch (Throwable unused2) {
        }
    }
}
