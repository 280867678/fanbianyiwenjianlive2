package tencent.p127dc;

import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import tencent.p159ec.InMemoryRepo;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p583s1.outline;
import tencent.p801z2.RequestOptions;

/* compiled from: AppConst.java */
/* renamed from: tencent.dc.p */
/* loaded from: classes.dex */
public class C1547p {

    /* renamed from: a */
    public static final RequestOptions f7674a = ((RequestOptions) outline.m3625h()).mo429h().mo421p(R.drawable.lsj_img_holder).mo432e(DiskCacheStrategy.f11255a);

    /* renamed from: b */
    public static String f7675b = "00000000-0000-0000-0000-000000000000";

    /* renamed from: c */
    public static String f7676c = "";

    /* renamed from: d */
    public static String f7677d = "5.1.8";

    /* renamed from: e */
    public static List<Integer> f7678e = new ArrayList();

    /* renamed from: f */
    public static String f7679f = "https://imagess.miweirong.top";

    /* renamed from: g */
    public static List<String> f7680g = new ArrayList();

    /* renamed from: h */
    public static List<String> f7681h = new ArrayList();

    /* renamed from: i */
    public static String f7682i = "https://app.clapic.me";

    static {
        f7680g.add("div");
        f7678e.add(1);
        f7678e.add(2);
        f7681h.add("https://app.clapic.me");
        f7681h.add("https://app.clapib.me");
        f7681h.add("https://app.clapid.me");
        f7681h.add("https://app.clapia.me");
    }

    /* renamed from: a */
    public static String m9082a() {
        return InMemoryRepo.m8890a().f8449a + ";SuiRui/d/ver=" + f7677d;
    }
}
