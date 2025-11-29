package tencent.p762xp;

import java.util.ArrayList;
import java.util.List;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p461o3.AbstractApplicationC3661k;

/* renamed from: tencent.xp.f */
/* loaded from: classes.dex */
public class SPRepo {

    /* renamed from: b */
    public static SPRepo f25591b;

    /* renamed from: c */
    public static SharedPreferencesUtil f25592c;

    /* renamed from: a */
    public List<String> f25593a = new ArrayList(10);

    public SPRepo() {
        AbstractApplicationC3661k kVar = AbstractApplicationC3661k.f15444c;
        if (SharedPreferencesUtil.f6188d == null) {
            synchronized (SharedPreferencesUtil.class) {
                if (SharedPreferencesUtil.f6188d == null) {
                    SharedPreferencesUtil.f6188d = new SharedPreferencesUtil(kVar);
                }
            }
        }
        f25592c = SharedPreferencesUtil.f6188d;
        this.f25593a.add("https://ssw110.xyz");
        this.f25593a.add("https://ssw119.xyz");
        this.f25593a.add("https://ssw120.xyz");
        this.f25593a.add("https://ssw135.xyz");
        this.f25593a.add("http://sswexa.xyz");
        this.f25593a.add("http://sswexb.xyz");
        this.f25593a.add("http://sswexc.xyz");
        this.f25593a.add("http://sswexd.xyz");
    }

    /* renamed from: e */
    public static SPRepo m1193e() {
        if (f25591b == null) {
            synchronized (SharedPreferencesUtil.class) {
                if (f25591b == null) {
                    f25591b = new SPRepo();
                }
            }
        }
        return f25591b;
    }

    /* renamed from: a */
    public String m1197a() {
        return f25592c.f6189a.getString("sp_key_available_domain", "https://ssw110.xyz");
    }

    /* renamed from: b */
    public Long m1196b() {
        return Long.valueOf(f25592c.f6189a.getLong("sp_first_enter_main_activity_time", 0L));
    }

    /* renamed from: c */
    public String m1195c() {
        return f25592c.f6189a.getString("sp_key_hei_ke_ji_content", "");
    }

    /* renamed from: d */
    public String m1194d() {
        return f25592c.f6189a.getString("sp_key_ni_dong_de_content", "");
    }

    /* renamed from: f */
    public boolean m1192f() {
        return f25592c.m9644a("sp_upload_video_status", Boolean.FALSE).booleanValue();
    }
}
