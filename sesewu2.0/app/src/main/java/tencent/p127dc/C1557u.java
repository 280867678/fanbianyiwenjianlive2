package tencent.p127dc;

import android.util.Pair;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p583s1.outline;
import tencent.p801z2.RequestOptions;

/* compiled from: AppConst.java */
/* renamed from: tencent.dc.u */
/* loaded from: classes.dex */
public class C1557u {

    /* renamed from: a */
    public static final RequestOptions f7726a = ((RequestOptions) outline.m3625h()).mo429h().mo421p(R.drawable.man_man_lu_place_holder_portrait).mo432e(DiskCacheStrategy.f11255a);

    /* renamed from: b */
    public static String f7727b = "https://manmanlu-install.oss-accelerate.aliyuncs.com/host.txt";

    /* renamed from: c */
    public static String f7728c = "";

    /* renamed from: d */
    public static String f7729d = "";

    /* renamed from: e */
    public static String f7730e = "";

    /* renamed from: f */
    public static String f7731f = "1.2.8";

    /* renamed from: g */
    public static int f7732g = 12;

    /* renamed from: h */
    public static String f7733h = "";

    /* renamed from: i */
    public static String f7734i = "okhttp/3.12.0";

    /* renamed from: j */
    public static String f7735j = "";

    /* renamed from: k */
    public static String f7736k = "93686A15FF879BC703B3EFAF72E0D22C4AB17229";

    /* renamed from: l */
    public static List<Pair<String, String>> f7737l = new ArrayList();

    /* renamed from: m */
    public static HashMap<String, String> f7738m = new HashMap<>();

    static {
        f7737l.add(new Pair<>("%E9%9F%A9%E6%BC%AB", "4"));
        f7737l.add(new Pair<>("%E5%8D%95%E8%A1%8C%E6%9C%AC", "1"));
        f7737l.add(new Pair<>("%E5%90%8C%E4%BA%BA", "3"));
        f7737l.add(new Pair<>("COS", "6"));
        f7737l.add(new Pair<>("CG%E5%9C%88", "5"));
        f7737l.add(new Pair<>("%E7%9F%AD%E7%AF%87", "2"));
        f7738m.put("platform", "Android");
        f7738m.put("version", f7731f);
        f7738m.put("user-agent", f7734i);
    }
}
