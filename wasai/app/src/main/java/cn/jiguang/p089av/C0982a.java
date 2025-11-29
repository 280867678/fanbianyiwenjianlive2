package cn.jiguang.p089av;

import cn.jiguang.internal.JConstants;
import java.util.List;
import java.util.Map;

/* renamed from: cn.jiguang.av.a */
/* loaded from: classes.dex */
public class C0982a {

    /* renamed from: k */
    public Map<String, C0985d> f5404k;

    /* renamed from: o */
    public List<String> f5408o;

    /* renamed from: p */
    public List<String> f5409p;

    /* renamed from: w */
    public List<String> f5416w;

    /* renamed from: a */
    public boolean f5394a = true;

    /* renamed from: b */
    public boolean f5395b = true;

    /* renamed from: c */
    public boolean f5396c = true;

    /* renamed from: d */
    public boolean f5397d = true;

    /* renamed from: e */
    public boolean f5398e = false;

    /* renamed from: f */
    public int f5399f = 5;

    /* renamed from: g */
    public long f5400g = 1800000;

    /* renamed from: h */
    public boolean f5401h = true;

    /* renamed from: i */
    public boolean f5402i = true;

    /* renamed from: j */
    public int f5403j = 0;

    /* renamed from: l */
    public long f5405l = JConstants.HOUR;

    /* renamed from: m */
    public long f5406m = JConstants.HOUR;

    /* renamed from: n */
    public String f5407n = "disable";

    /* renamed from: q */
    public long f5410q = 1800000;

    /* renamed from: r */
    public long f5411r = 1800000;

    /* renamed from: s */
    public long f5412s = 7200000;

    /* renamed from: t */
    public boolean f5413t = false;

    /* renamed from: u */
    public boolean f5414u = false;

    /* renamed from: v */
    public int f5415v = 0;

    public String toString() {
        return "JWakeConfigInfo{wakeEnableByAppKey=" + this.f5394a + ", beWakeEnableByAppKey=" + this.f5395b + ", wakeEnableByUId=" + this.f5396c + ", beWakeEnableByUId=" + this.f5397d + ", ignorLocal=" + this.f5398e + ", maxWakeCount=" + this.f5399f + ", wakeInterval=" + this.f5400g + ", wakeTimeEnable=" + this.f5401h + ", noWakeTimeConfig=" + this.f5402i + ", apiType=" + this.f5403j + ", wakeTypeInfoMap=" + this.f5404k + ", wakeConfigInterval=" + this.f5405l + ", wakeReportInterval=" + this.f5406m + ", config='" + this.f5407n + "', pkgList=" + this.f5408o + ", blackPackageList=" + this.f5409p + ", accountWakeInterval=" + this.f5410q + ", dactivityWakeInterval=" + this.f5411r + ", activityWakeInterval=" + this.f5412s + ", wakeReportEnable=" + this.f5413t + ", beWakeReportEnable=" + this.f5414u + ", appUnsupportedWakeupType=" + this.f5415v + ", blacklistThirdPackage=" + this.f5416w + '}';
    }
}
