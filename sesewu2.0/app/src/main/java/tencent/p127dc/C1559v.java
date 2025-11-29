package tencent.p127dc;

import com.qq.ssw6.R;
import java.util.HashMap;
import java.util.Map;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p522q2.CircleCrop;
import tencent.p583s1.outline;
import tencent.p801z2.RequestOptions;

/* compiled from: AppConst.java */
/* renamed from: tencent.dc.v */
/* loaded from: classes.dex */
public class C1559v {

    /* renamed from: a */
    public static final RequestOptions f7744a;

    /* renamed from: b */
    public static final RequestOptions f7745b;

    /* renamed from: c */
    public static Map<String, String> f7746c;

    /* renamed from: d */
    public static String f7747d = "http://124.156.133.116:8089";

    /* renamed from: e */
    public static String f7748e = "";

    static {
        DiskCacheStrategy kVar = DiskCacheStrategy.f11255a;
        f7744a = ((RequestOptions) outline.m3625h()).mo429h().mo421p(R.drawable.mm_image_holder).mo432e(kVar);
        f7745b = ((RequestOptions) outline.m3625h()).mo429h().mo421p(R.drawable.mm_image_holder).mo432e(kVar).mo415v(new CircleCrop());
        HashMap hashMap = new HashMap();
        f7746c = hashMap;
        hashMap.put("User-Agent", "com.yulong.tomMovie.MainApplication/1.2.4 (Linux;Android 8.1.0) ExoPlayerLib/2.11.1");
    }
}
