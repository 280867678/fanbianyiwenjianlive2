package tencent.p686vb;

import android.app.Activity;
import android.widget.ImageView;
import com.qq.ssw6.R;
import tencent.p085c2.Glide;
import tencent.p305j2.DiskCacheStrategy;
import tencent.p345kb.L;
import tencent.p522q2.RoundedCorners;
import tencent.p562rb.OkHttpUtils;
import tencent.p583s1.outline;
import tencent.p768y0.Fragment;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.vb.a */
/* loaded from: classes.dex */
public class GlideUtil {

    /* renamed from: a */
    public static final RequestOptions f22554a;

    /* renamed from: b */
    public static final RequestOptions f22555b;

    /* renamed from: c */
    public static final RequestOptions f22556c;

    /* renamed from: d */
    public static final RequestOptions f22557d;

    /* renamed from: e */
    public static final RequestOptions f22558e;

    static {
        DiskCacheStrategy kVar = DiskCacheStrategy.f11255a;
        f22554a = ((RequestOptions) outline.m3625h()).mo429h().mo421p(R.drawable.image_place_holder_drawable).mo432e(kVar);
        f22555b = ((RequestOptions) outline.m3625h()).mo429h().mo421p(R.drawable.recommend_placeholder_drawable).mo432e(kVar);
        f22556c = new RequestOptions().mo432e(kVar);
        f22557d = new RequestOptions().mo432e(kVar).mo436a(new RequestOptions().m414w(new RoundedCorners((int) OkHttpUtils.m3777r(4.0f)), true));
        f22558e = new RequestOptions().mo429h().mo422o(Integer.MIN_VALUE, Integer.MIN_VALUE).mo421p(R.drawable.comic_pic_place_holder).mo432e(kVar);
    }

    /* renamed from: a */
    public static void m2234a(Fragment mVar, RequestOptions fVar, ImageView imageView, String str) {
        try {
            Glide.m9549e(mVar).mo8288m().mo8291I(str).mo436a(fVar).m9535G(imageView);
        } catch (Exception e) {
            L.m7373a(e.getMessage());
        }
    }

    /* renamed from: b */
    public static void m2233b(Activity activity, ImageView imageView, String str) {
        try {
            Glide.m9552b(activity).f6422f.m1917b(activity).mo8286p(str).mo436a(f22556c).m9535G(imageView);
        } catch (Exception e) {
            L.m7373a(e.getMessage());
        }
    }

    /* renamed from: c */
    public static void m2232c(Fragment mVar, ImageView imageView, String str) {
        try {
            Glide.m9549e(mVar).mo8286p(str).mo436a(f22556c).m9535G(imageView);
        } catch (Exception e) {
            L.m7373a(e.getMessage());
        }
    }
}
