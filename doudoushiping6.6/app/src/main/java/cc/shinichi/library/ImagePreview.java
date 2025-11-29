package cc.shinichi.library;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0242p;
import android.text.TextUtils;
import android.util.Log;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.view.ImagePreviewActivity;
import cc.shinichi.library.view.p036a.AbstractC1056a;
import cc.shinichi.library.view.p036a.AbstractC1057b;
import cc.shinichi.library.view.p036a.AbstractC1058c;
import cc.shinichi.library.view.p036a.AbstractC1059d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ImagePreview {
    @AbstractC0203aa

    /* renamed from: a */
    public static final int f3002a = C1007R.C1011layout.sh_default_progress_layout;

    /* renamed from: b */
    private static final int f3003b = 1500;

    /* renamed from: c */
    private WeakReference<Context> f3006c;

    /* renamed from: d */
    private List<ImageInfo> f3007d;

    /* renamed from: w */
    private AbstractC1056a f3026w;

    /* renamed from: x */
    private AbstractC1057b f3027x;

    /* renamed from: y */
    private AbstractC1058c f3028y;

    /* renamed from: z */
    private AbstractC1059d f3029z;

    /* renamed from: e */
    private int f3008e = 0;

    /* renamed from: f */
    private String f3009f = "Download";

    /* renamed from: g */
    private float f3010g = 1.0f;

    /* renamed from: h */
    private float f3011h = 3.0f;

    /* renamed from: i */
    private float f3012i = 5.0f;

    /* renamed from: j */
    private boolean f3013j = true;

    /* renamed from: k */
    private boolean f3014k = false;

    /* renamed from: l */
    private boolean f3015l = true;

    /* renamed from: m */
    private int f3016m = 200;

    /* renamed from: n */
    private boolean f3017n = false;

    /* renamed from: o */
    private boolean f3018o = false;

    /* renamed from: p */
    private boolean f3019p = true;

    /* renamed from: q */
    private boolean f3020q = false;

    /* renamed from: r */
    private LoadStrategy f3021r = LoadStrategy.Default;
    @AbstractC0242p

    /* renamed from: s */
    private int f3022s = C1007R.C1009drawable.shape_indicator_bg;
    @AbstractC0242p

    /* renamed from: t */
    private int f3023t = C1007R.C1009drawable.ic_action_close;
    @AbstractC0242p

    /* renamed from: u */
    private int f3024u = C1007R.C1009drawable.icon_download_new;
    @AbstractC0242p

    /* renamed from: v */
    private int f3025v = C1007R.C1009drawable.load_failed;
    @AbstractC0203aa

    /* renamed from: A */
    private int f3004A = -1;

    /* renamed from: B */
    private long f3005B = 0;

    /* loaded from: classes2.dex */
    public enum LoadStrategy {
        AlwaysOrigin,
        AlwaysThumb,
        NetworkAuto,
        Default
    }

    @Deprecated
    /* renamed from: c */
    public ImagePreview m70318c(int i) {
        return this;
    }

    @Deprecated
    /* renamed from: c */
    public ImagePreview m70317c(boolean z) {
        return this;
    }

    /* renamed from: a */
    public static ImagePreview m70337a() {
        return C1006a.f3031a;
    }

    /* renamed from: a */
    public ImagePreview m70333a(@AbstractC0208af Context context) {
        this.f3006c = new WeakReference<>(context);
        return this;
    }

    /* renamed from: b */
    public List<ImageInfo> m70324b() {
        return this.f3007d;
    }

    /* renamed from: a */
    public ImagePreview m70326a(@AbstractC0208af List<ImageInfo> list) {
        this.f3007d = list;
        return this;
    }

    /* renamed from: b */
    public ImagePreview m70321b(@AbstractC0208af List<String> list) {
        this.f3007d = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ImageInfo imageInfo = new ImageInfo();
            imageInfo.setThumbnailUrl(list.get(i));
            imageInfo.setOriginUrl(list.get(i));
            this.f3007d.add(imageInfo);
        }
        return this;
    }

    /* renamed from: a */
    public ImagePreview m70327a(@AbstractC0208af String str) {
        this.f3007d = new ArrayList();
        ImageInfo imageInfo = new ImageInfo();
        imageInfo.setThumbnailUrl(str);
        imageInfo.setOriginUrl(str);
        this.f3007d.add(imageInfo);
        return this;
    }

    /* renamed from: c */
    public int m70319c() {
        return this.f3008e;
    }

    /* renamed from: a */
    public ImagePreview m70336a(int i) {
        this.f3008e = i;
        return this;
    }

    /* renamed from: d */
    public boolean m70316d() {
        return this.f3015l;
    }

    /* renamed from: a */
    public ImagePreview m70325a(boolean z) {
        this.f3015l = z;
        return this;
    }

    /* renamed from: e */
    public boolean m70313e() {
        return this.f3014k;
    }

    /* renamed from: b */
    public ImagePreview m70320b(boolean z) {
        this.f3014k = z;
        return this;
    }

    /* renamed from: b */
    public boolean m70323b(int i) {
        List<ImageInfo> b = m70324b();
        if (b == null || b.size() == 0 || b.get(i).getOriginUrl().equalsIgnoreCase(b.get(i).getThumbnailUrl())) {
            return false;
        }
        if (this.f3021r == LoadStrategy.Default) {
            return true;
        }
        if (!(this.f3021r == LoadStrategy.NetworkAuto || this.f3021r == LoadStrategy.AlwaysThumb || this.f3021r != LoadStrategy.AlwaysOrigin)) {
        }
        return false;
    }

    /* renamed from: f */
    public String m70310f() {
        if (TextUtils.isEmpty(this.f3009f)) {
            this.f3009f = "Download";
        }
        return this.f3009f;
    }

    /* renamed from: b */
    public ImagePreview m70322b(@AbstractC0208af String str) {
        this.f3009f = str;
        return this;
    }

    @Deprecated
    /* renamed from: a */
    public ImagePreview m70335a(int i, int i2, int i3) {
        if (i3 <= i2 || i2 <= i || i <= 0) {
            throw new IllegalArgumentException("max must greater to medium, medium must greater to min!");
        }
        this.f3010g = i;
        this.f3011h = i2;
        this.f3012i = i3;
        return this;
    }

    /* renamed from: g */
    public float m70307g() {
        return this.f3010g;
    }

    /* renamed from: h */
    public float m70304h() {
        return this.f3011h;
    }

    /* renamed from: i */
    public float m70301i() {
        return this.f3012i;
    }

    /* renamed from: j */
    public int m70300j() {
        return this.f3016m;
    }

    /* renamed from: d */
    public ImagePreview m70315d(int i) {
        if (i >= 0) {
            this.f3016m = i;
            return this;
        }
        throw new IllegalArgumentException("zoomTransitionDuration must greater 0");
    }

    /* renamed from: k */
    public LoadStrategy m70299k() {
        return this.f3021r;
    }

    /* renamed from: a */
    public ImagePreview m70332a(LoadStrategy loadStrategy) {
        this.f3021r = loadStrategy;
        return this;
    }

    /* renamed from: l */
    public boolean m70298l() {
        return this.f3017n;
    }

    /* renamed from: d */
    public ImagePreview m70314d(boolean z) {
        this.f3017n = z;
        return this;
    }

    /* renamed from: m */
    public boolean m70297m() {
        return this.f3018o;
    }

    /* renamed from: e */
    public ImagePreview m70311e(boolean z) {
        this.f3018o = z;
        return this;
    }

    /* renamed from: n */
    public boolean m70296n() {
        return this.f3019p;
    }

    /* renamed from: f */
    public ImagePreview m70308f(boolean z) {
        this.f3019p = z;
        return this;
    }

    /* renamed from: o */
    public boolean m70295o() {
        return this.f3020q;
    }

    /* renamed from: g */
    public ImagePreview m70305g(boolean z) {
        this.f3020q = z;
        return this;
    }

    /* renamed from: p */
    public int m70294p() {
        return this.f3022s;
    }

    /* renamed from: e */
    public ImagePreview m70312e(int i) {
        this.f3022s = i;
        return this;
    }

    /* renamed from: q */
    public int m70293q() {
        return this.f3023t;
    }

    /* renamed from: f */
    public ImagePreview m70309f(@AbstractC0242p int i) {
        this.f3023t = i;
        return this;
    }

    /* renamed from: r */
    public int m70292r() {
        return this.f3024u;
    }

    /* renamed from: g */
    public ImagePreview m70306g(@AbstractC0242p int i) {
        this.f3024u = i;
        return this;
    }

    /* renamed from: s */
    public boolean m70291s() {
        return this.f3013j;
    }

    /* renamed from: h */
    public ImagePreview m70302h(boolean z) {
        this.f3013j = z;
        return this;
    }

    /* renamed from: t */
    public int m70290t() {
        return this.f3025v;
    }

    /* renamed from: h */
    public ImagePreview m70303h(int i) {
        this.f3025v = i;
        return this;
    }

    /* renamed from: u */
    public AbstractC1056a m70289u() {
        return this.f3026w;
    }

    /* renamed from: a */
    public ImagePreview m70331a(AbstractC1056a aVar) {
        this.f3026w = aVar;
        return this;
    }

    /* renamed from: v */
    public AbstractC1057b m70288v() {
        return this.f3027x;
    }

    /* renamed from: a */
    public ImagePreview m70330a(AbstractC1057b bVar) {
        this.f3027x = bVar;
        return this;
    }

    /* renamed from: w */
    public AbstractC1058c m70287w() {
        return this.f3028y;
    }

    /* renamed from: a */
    public ImagePreview m70329a(AbstractC1058c cVar) {
        this.f3028y = cVar;
        return this;
    }

    /* renamed from: x */
    public AbstractC1059d m70286x() {
        return this.f3029z;
    }

    /* renamed from: a */
    private ImagePreview m70328a(AbstractC1059d dVar) {
        this.f3029z = dVar;
        return this;
    }

    /* renamed from: y */
    public int m70285y() {
        return this.f3004A;
    }

    /* renamed from: a */
    public ImagePreview m70334a(int i, AbstractC1059d dVar) {
        m70328a(dVar);
        this.f3004A = i;
        return this;
    }

    /* renamed from: z */
    public void m70284z() {
        this.f3007d = null;
        this.f3008e = 0;
        this.f3010g = 1.0f;
        this.f3011h = 3.0f;
        this.f3012i = 5.0f;
        this.f3016m = 200;
        this.f3015l = true;
        this.f3014k = false;
        this.f3017n = false;
        this.f3019p = true;
        this.f3013j = true;
        this.f3020q = false;
        this.f3023t = C1007R.C1009drawable.ic_action_close;
        this.f3024u = C1007R.C1009drawable.icon_download_new;
        this.f3025v = C1007R.C1009drawable.load_failed;
        this.f3021r = LoadStrategy.Default;
        this.f3009f = "Download";
        WeakReference<Context> weakReference = this.f3006c;
        if (weakReference != null) {
            weakReference.clear();
            this.f3006c = null;
        }
        this.f3026w = null;
        this.f3027x = null;
        this.f3028y = null;
        this.f3004A = -1;
        this.f3005B = 0L;
    }

    /* renamed from: A */
    public void m70338A() {
        if (System.currentTimeMillis() - this.f3005B <= 1500) {
            Log.e(ImagePreviewActivity.f3059a, "---忽略多次快速点击---");
            return;
        }
        WeakReference<Context> weakReference = this.f3006c;
        if (weakReference != null) {
            Context context = weakReference.get();
            if (context == null) {
                throw new IllegalArgumentException("You must call 'setContext(Context context)' first!");
            } else if (context instanceof Activity) {
                if (Build.VERSION.SDK_INT >= 17) {
                    Activity activity = (Activity) context;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        m70284z();
                        return;
                    }
                } else if (((Activity) context).isFinishing()) {
                    m70284z();
                    return;
                }
                List<ImageInfo> list = this.f3007d;
                if (list == null || list.size() == 0) {
                    throw new IllegalArgumentException("Do you forget to call 'setImageInfoList(List<ImageInfo> imageInfoList)' ?");
                } else if (this.f3008e < this.f3007d.size()) {
                    this.f3005B = System.currentTimeMillis();
                    ImagePreviewActivity.m70105a(context);
                } else {
                    throw new IllegalArgumentException("index out of range!");
                }
            } else {
                throw new IllegalArgumentException("context must be a Activity!");
            }
        } else {
            throw new IllegalArgumentException("You must call 'setContext(Context context)' first!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc.shinichi.library.ImagePreview$a */
    /* loaded from: classes2.dex */
    public static class C1006a {

        /* renamed from: a */
        private static ImagePreview f3031a = new ImagePreview();

        private C1006a() {
        }
    }
}
