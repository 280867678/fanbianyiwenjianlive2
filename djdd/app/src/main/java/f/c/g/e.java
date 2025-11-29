package f.c.g;

import a.b.a.g0;
import f.b.c.d;
import f.b.c.e;
import f.b.c.i;
import f.c.c.m;
import f.c.e.c;
import f.c.f.a;
import f.c.g.a;
import f.d.c;
import java.util.HashMap;
import java.util.Map;

/* compiled from: MtopSetting.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    protected static final Map<String, a> f11588a = new HashMap();

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(String str) {
        if (!d.c(str)) {
            str = a.AbstractC0325a.INNER;
        }
        a aVar = a.f11575i.get(str);
        if (aVar == null) {
            synchronized (a.class) {
                aVar = a.f11575i.get(str);
                if (aVar == null) {
                    f.c.f.a aVar2 = f11588a.get(str);
                    if (aVar2 == null) {
                        synchronized (e.class) {
                            aVar2 = f11588a.get(str);
                            if (aVar2 == null) {
                                aVar2 = new f.c.f.a(str);
                                f11588a.put(str, aVar2);
                            }
                        }
                    }
                    return aVar2;
                }
            }
        }
        return aVar.e();
    }

    public static void b(String str, String str2) {
        f.c.f.a a2 = a(str);
        a2.o = str2;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + " [setAppVersion] appVersion=" + str2);
        }
    }

    public static void c(String str, String str2) {
        f.c.f.a a2 = a(str);
        a2.f11561h = str2;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + " [setAuthCode] authCode=" + str2);
        }
    }

    @Deprecated
    public static void d(String str) {
    }

    public static void d(String str, String str2) {
        if (!d.b(str2)) {
            f.c.f.a a2 = a(str);
            a2.s = str2;
            if (f.b.c.e.a(e.a.InfoEnable)) {
                f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + "[setPlaceId] set placeId succeed.placeId=" + str2);
            }
        }
    }

    @Deprecated
    public static void e(String str) {
        g(null, str);
    }

    public static void f(String str, String str2) {
        f.c.f.a a2 = a(str);
        a2.f11562i = str2;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + " [setWuaAuthCode] wuaAuthCode=" + str2);
        }
    }

    public static void g(String str, String str2) {
        if (d.c(str2)) {
            f.c.f.a a2 = a(str);
            a2.t = str2;
            if (f.b.c.e.a(e.a.InfoEnable)) {
                f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + " [setXOrangeQ] set xOrangeQ succeed.xOrangeQ=" + str2);
            }
        }
    }

    public static void e(String str, String str2) {
        if (!d.b(str2)) {
            f.c.f.a a2 = a(str);
            a2.r = str2;
            if (f.b.c.e.a(e.a.InfoEnable)) {
                f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + "[setRouterId] set routerId succeed.routerId=" + str2);
            }
        }
    }

    @Deprecated
    public static void b(String str) {
        b(null, str);
    }

    @Deprecated
    public static void c(String str) {
        c(null, str);
    }

    @Deprecated
    public static void b(String str, String str2, String str3) {
        a(null, str, str2, str3);
    }

    public static void b(String str, String str2, @g0 String str3, @g0 String str4) {
        if (str2 != null && str3 != null && str4 != null) {
            f.c.f.a a2 = a(str);
            if (f.b.c.e.a(e.a.InfoEnable)) {
                f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + "[setParam] set Param succeed.mtopParamType=" + str2 + ",key=" + str3 + ",value=" + str4);
            }
            char c2 = 65535;
            int hashCode = str2.hashCode();
            if (hashCode != 77406376) {
                if (hashCode != 1924418611) {
                    if (hashCode == 2127025805 && str2.equals(d.HEADER)) {
                        c2 = 0;
                    }
                } else if (str2.equals(d.ABTEST)) {
                    c2 = 2;
                }
            } else if (str2.equals(d.QUERY)) {
                c2 = 1;
            }
            if (c2 == 0) {
                a2.G.put(str3, str4);
            } else if (c2 == 1) {
                a2.H.put(str3, str4);
            } else if (c2 == 2) {
                a2.I.put(str3, str4);
            }
        }
    }

    public static void a(String str, int i2, int i3) {
        f.c.f.a a2 = a(str);
        a2.f11559f = i2;
        a2.f11560g = i3;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + " [setAppKeyIndex] onlineAppKeyIndex=" + i2 + ",dailyAppkeyIndex=" + i3);
        }
    }

    @Deprecated
    public static void a(int i2, int i3) {
        a((String) null, i2, i3);
    }

    public static void a(String str, String str2) {
        f.c.f.a a2 = a(str);
        a2.f11563j = str2;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + " [setAppKey] appKey=" + str2);
        }
    }

    public static void a(String str, String str2, String str3, String str4) {
        f.c.f.a a2 = a(str);
        if (d.c(str2)) {
            a2.M.a(f.c.d.d.ONLINE, str2);
        }
        if (d.c(str3)) {
            a2.M.a(f.c.d.d.PREPARE, str3);
        }
        if (d.c(str4)) {
            a2.M.a(f.c.d.d.TEST, str4);
        }
    }

    @Deprecated
    public static void a(c.a aVar, boolean z) {
        a((String) null, c.a(aVar), z);
    }

    public static void a(String str, int i2, boolean z) {
        if (i2 > 0) {
            f.c.f.a a2 = a(str);
            if (z) {
                a2.E.add(Integer.valueOf(i2));
            } else {
                a2.E.remove(Integer.valueOf(i2));
            }
        }
    }

    public static void a(String str, f.c.b.a aVar) {
        f.c.f.a a2 = a(str);
        a2.y = aVar;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + " [setAntiAttackHandler] set antiAttackHandler succeed.");
        }
    }

    public static void a(f.b.a.a aVar) {
        f.c.f.e.m().a(aVar);
        i.a(aVar);
        f.b.c.e.c("mtopsdk.MtopSetting", "[setMtopConfigListener] set MtopConfigListener succeed.");
        f.c.j.d.a(new n(aVar));
    }

    public static void a(f.b.b.a aVar) {
        if (aVar != null) {
            f.c.f.a.logAdapterImpl = aVar;
            if (f.b.c.e.a(e.a.InfoEnable)) {
                f.b.c.e.c("mtopsdk.MtopSetting", "[setLogAdapterImpl] set logAdapter succeed.logAdapterImpl=" + aVar);
            }
        }
    }

    @Deprecated
    public static void a(c.a.a.a aVar) {
        a((String) null, aVar);
    }

    public static void a(String str, c.a.a.a aVar) {
        if (aVar != null) {
            f.c.f.a a2 = a(str);
            a2.w = aVar;
            if (f.b.c.e.a(e.a.InfoEnable)) {
                f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + " [setCacheImpl] set CacheImpl succeed.cacheImpl=" + aVar);
            }
        }
    }

    public static void a(String str, f.e.a aVar) {
        f.c.f.a a2 = a(str);
        a2.l = aVar;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + "[setISignImpl] set ISign succeed.signImpl=" + aVar);
        }
    }

    public static void a(String str, f.c.i.a aVar) {
        f.c.f.a a2 = a(str);
        a2.x = aVar;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + "[setUploadStats] set IUploadStats succeed.uploadStats=" + aVar);
        }
    }

    public static void a(String str, c.a aVar) {
        if (aVar != null) {
            f.c.f.a a2 = a(str);
            a2.K = aVar;
            if (f.b.c.e.a(e.a.InfoEnable)) {
                f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + "[setCallFactoryImpl] set CallFactoryImpl succeed.callFactory=" + aVar);
            }
        }
    }

    public static void a(String str, String str2, boolean z) {
        if (str2 != null) {
            f.c.f.a a2 = a(str);
            if (f.b.c.e.a(e.a.InfoEnable)) {
                f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + "[setEnableProperty] set enableProperty succeed.property=" + str2 + ",enable=" + z);
            }
            char c2 = 65535;
            int hashCode = str2.hashCode();
            if (hashCode != -514993282) {
                if (hashCode != -309052356) {
                    if (hashCode == 1971193321 && str2.equals(c.ENABLE_NEW_DEVICE_ID)) {
                        c2 = 1;
                    }
                } else if (str2.equals(c.ENABLE_HEADER_URL_ENCODE)) {
                    c2 = 2;
                }
            } else if (str2.equals(c.ENABLE_NOTIFY_SESSION_RET)) {
                c2 = 0;
            }
            if (c2 == 0) {
                a2.B = z;
            } else if (c2 == 1) {
                a2.C = z;
            } else if (c2 == 2) {
                a2.D = z;
            }
        }
    }

    public static void a(String str, String str2, @g0 String str3) {
        if (str2 != null && str3 != null) {
            f.c.f.a a2 = a(str);
            if (f.b.c.e.a(e.a.InfoEnable)) {
                f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + "[removeParam] remove Param succeed.mtopParamType=" + str2 + ",key=" + str3);
            }
            char c2 = 65535;
            int hashCode = str2.hashCode();
            if (hashCode != 77406376) {
                if (hashCode != 1924418611) {
                    if (hashCode == 2127025805 && str2.equals(d.HEADER)) {
                        c2 = 0;
                    }
                } else if (str2.equals(d.ABTEST)) {
                    c2 = 2;
                }
            } else if (str2.equals(d.QUERY)) {
                c2 = 1;
            }
            if (c2 == 0) {
                a2.G.remove(str3);
            } else if (c2 == 1) {
                a2.H.remove(str3);
            } else if (c2 == 2) {
                a2.I.remove(str3);
            }
        }
    }

    public static void a(String str, @g0 m mVar) {
        f.c.f.a a2 = a(str);
        a2.N = mVar;
        if (f.b.c.e.a(e.a.InfoEnable)) {
            f.b.c.e.c("mtopsdk.MtopSetting", a2.f11554a + " [addMtopStatisListener] set MtopStatsListener succeed.");
        }
    }
}
