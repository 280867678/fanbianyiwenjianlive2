package cc.shinichi.library;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.view.ImagePreviewActivity;
import cc.shinichi.library.view.p082a.OnBigImageClickListener;
import cc.shinichi.library.view.p082a.OnBigImageLongClickListener;
import cc.shinichi.library.view.p082a.OnBigImagePageChangeListener;
import cc.shinichi.library.view.p082a.OnOriginProgressListener;
import com.niming.framework.C5124R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ImagePreview {

    /* renamed from: a */
    public static final int f10085a = 1001;

    /* renamed from: b */
    public static final int f10086b = 1002;

    /* renamed from: c */
    public static final int f10087c = 1003;
    @LayoutRes

    /* renamed from: d */
    public static final int f10088d = C5124R.C5127layout.sh_default_progress_layout;

    /* renamed from: e */
    private static final int f10089e = 1500;

    /* renamed from: f */
    private WeakReference<Context> f10092f;

    /* renamed from: g */
    private List<ImageInfo> f10093g;

    /* renamed from: w */
    private OnBigImageClickListener f10109w;

    /* renamed from: x */
    private OnBigImageLongClickListener f10110x;

    /* renamed from: y */
    private OnBigImagePageChangeListener f10111y;

    /* renamed from: z */
    private OnOriginProgressListener f10112z;

    /* renamed from: h */
    private int f10094h = 0;

    /* renamed from: i */
    private String f10095i = "Download";

    /* renamed from: j */
    private float f10096j = 1.0f;

    /* renamed from: k */
    private float f10097k = 3.0f;

    /* renamed from: l */
    private float f10098l = 5.0f;

    /* renamed from: m */
    private boolean f10099m = true;

    /* renamed from: n */
    private boolean f10100n = false;

    /* renamed from: o */
    private boolean f10101o = true;

    /* renamed from: p */
    private int f10102p = 200;

    /* renamed from: q */
    private boolean f10103q = false;

    /* renamed from: r */
    private boolean f10104r = true;

    /* renamed from: s */
    private LoadStrategy f10105s = LoadStrategy.Default;
    @DrawableRes

    /* renamed from: t */
    private int f10106t = C5124R.C5125drawable.ic_action_close;
    @DrawableRes

    /* renamed from: u */
    private int f10107u = C5124R.C5125drawable.icon_download_new;
    @DrawableRes

    /* renamed from: v */
    private int f10108v = C5124R.C5125drawable.load_failed;
    @LayoutRes

    /* renamed from: A */
    private int f10090A = -1;

    /* renamed from: B */
    private long f10091B = 0;

    /* loaded from: classes.dex */
    public enum LoadStrategy {
        AlwaysOrigin,
        AlwaysThumb,
        NetworkAuto,
        Default
    }

    @Deprecated
    /* renamed from: c */
    public ImagePreview m34278c(int i) {
        return this;
    }

    @Deprecated
    /* renamed from: c */
    public ImagePreview m34277c(boolean z) {
        return this;
    }

    /* renamed from: a */
    public static ImagePreview m34297a() {
        return C1430a.f10114a;
    }

    /* renamed from: a */
    public ImagePreview m34293a(@NonNull Context context) {
        this.f10092f = new WeakReference<>(context);
        return this;
    }

    /* renamed from: b */
    public List<ImageInfo> m34284b() {
        return this.f10093g;
    }

    /* renamed from: a */
    public ImagePreview m34286a(@NonNull List<ImageInfo> list) {
        this.f10093g = list;
        return this;
    }

    /* renamed from: b */
    public ImagePreview m34281b(@NonNull List<String> list) {
        this.f10093g = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ImageInfo imageInfo = new ImageInfo();
            imageInfo.setThumbnailUrl(list.get(i));
            imageInfo.setOriginUrl(list.get(i));
            this.f10093g.add(imageInfo);
        }
        return this;
    }

    /* renamed from: a */
    public ImagePreview m34287a(@NonNull String str) {
        this.f10093g = new ArrayList();
        ImageInfo imageInfo = new ImageInfo();
        imageInfo.setThumbnailUrl(str);
        imageInfo.setOriginUrl(str);
        this.f10093g.add(imageInfo);
        return this;
    }

    /* renamed from: c */
    public int m34279c() {
        return this.f10094h;
    }

    /* renamed from: a */
    public ImagePreview m34296a(int i) {
        this.f10094h = i;
        return this;
    }

    /* renamed from: d */
    public boolean m34276d() {
        return this.f10101o;
    }

    /* renamed from: a */
    public ImagePreview m34285a(boolean z) {
        this.f10101o = z;
        return this;
    }

    /* renamed from: e */
    public boolean m34273e() {
        return this.f10100n;
    }

    /* renamed from: b */
    public ImagePreview m34280b(boolean z) {
        this.f10100n = z;
        return this;
    }

    /* renamed from: b */
    public boolean m34283b(int i) {
        List<ImageInfo> b = m34284b();
        if (b == null || b.size() == 0 || b.get(i).getOriginUrl().equalsIgnoreCase(b.get(i).getThumbnailUrl())) {
            return false;
        }
        if (this.f10105s == LoadStrategy.Default) {
            return true;
        }
        return (this.f10105s == LoadStrategy.NetworkAuto || this.f10105s == LoadStrategy.AlwaysThumb || this.f10105s != LoadStrategy.AlwaysOrigin) ? false : false;
    }

    /* renamed from: f */
    public String m34270f() {
        if (TextUtils.isEmpty(this.f10095i)) {
            this.f10095i = "Download";
        }
        return this.f10095i;
    }

    /* renamed from: b */
    public ImagePreview m34282b(@NonNull String str) {
        this.f10095i = str;
        return this;
    }

    /* renamed from: a */
    public ImagePreview m34295a(int i, int i2, int i3) {
        if (i3 <= i2 || i2 <= i || i <= 0) {
            throw new IllegalArgumentException("max must greater to medium, medium must greater to min!");
        }
        this.f10096j = i;
        this.f10097k = i2;
        this.f10098l = i3;
        return this;
    }

    /* renamed from: g */
    public float m34267g() {
        return this.f10096j;
    }

    /* renamed from: h */
    public float m34265h() {
        return this.f10097k;
    }

    /* renamed from: i */
    public float m34264i() {
        return this.f10098l;
    }

    /* renamed from: j */
    public int m34263j() {
        return this.f10102p;
    }

    /* renamed from: d */
    public ImagePreview m34275d(int i) {
        if (i >= 0) {
            this.f10102p = i;
            return this;
        }
        throw new IllegalArgumentException("zoomTransitionDuration must greater 0");
    }

    /* renamed from: k */
    public LoadStrategy m34262k() {
        return this.f10105s;
    }

    /* renamed from: a */
    public ImagePreview m34292a(LoadStrategy loadStrategy) {
        this.f10105s = loadStrategy;
        return this;
    }

    /* renamed from: l */
    public boolean m34261l() {
        return this.f10103q;
    }

    /* renamed from: d */
    public ImagePreview m34274d(boolean z) {
        this.f10103q = z;
        return this;
    }

    /* renamed from: m */
    public boolean m34260m() {
        return this.f10104r;
    }

    /* renamed from: e */
    public ImagePreview m34271e(boolean z) {
        this.f10104r = z;
        return this;
    }

    /* renamed from: n */
    public int m34259n() {
        return this.f10106t;
    }

    /* renamed from: e */
    public ImagePreview m34272e(@DrawableRes int i) {
        this.f10106t = i;
        return this;
    }

    /* renamed from: o */
    public int m34258o() {
        return this.f10107u;
    }

    /* renamed from: f */
    public ImagePreview m34269f(@DrawableRes int i) {
        this.f10107u = i;
        return this;
    }

    /* renamed from: p */
    public boolean m34257p() {
        return this.f10099m;
    }

    /* renamed from: f */
    public ImagePreview m34268f(boolean z) {
        this.f10099m = z;
        return this;
    }

    /* renamed from: q */
    public int m34256q() {
        return this.f10108v;
    }

    /* renamed from: g */
    public ImagePreview m34266g(int i) {
        this.f10108v = i;
        return this;
    }

    /* renamed from: r */
    public OnBigImageClickListener m34255r() {
        return this.f10109w;
    }

    /* renamed from: a */
    public ImagePreview m34291a(OnBigImageClickListener aVar) {
        this.f10109w = aVar;
        return this;
    }

    /* renamed from: s */
    public OnBigImageLongClickListener m34254s() {
        return this.f10110x;
    }

    /* renamed from: a */
    public ImagePreview m34290a(OnBigImageLongClickListener bVar) {
        this.f10110x = bVar;
        return this;
    }

    /* renamed from: t */
    public OnBigImagePageChangeListener m34253t() {
        return this.f10111y;
    }

    /* renamed from: a */
    public ImagePreview m34289a(OnBigImagePageChangeListener cVar) {
        this.f10111y = cVar;
        return this;
    }

    /* renamed from: u */
    public OnOriginProgressListener m34252u() {
        return this.f10112z;
    }

    /* renamed from: a */
    private ImagePreview m34288a(OnOriginProgressListener dVar) {
        this.f10112z = dVar;
        return this;
    }

    /* renamed from: v */
    public int m34251v() {
        return this.f10090A;
    }

    /* renamed from: a */
    public ImagePreview m34294a(int i, OnOriginProgressListener dVar) {
        m34288a(dVar);
        this.f10090A = i;
        return this;
    }

    /* renamed from: w */
    public void m34250w() {
        this.f10093g = null;
        this.f10094h = 0;
        this.f10096j = 1.0f;
        this.f10097k = 3.0f;
        this.f10098l = 5.0f;
        this.f10102p = 200;
        this.f10101o = true;
        this.f10100n = false;
        this.f10103q = false;
        this.f10104r = true;
        this.f10099m = true;
        this.f10106t = C5124R.C5125drawable.ic_action_close;
        this.f10107u = C5124R.C5125drawable.icon_download_new;
        this.f10108v = C5124R.C5125drawable.load_failed;
        this.f10105s = LoadStrategy.Default;
        this.f10095i = "Download";
        WeakReference<Context> weakReference = this.f10092f;
        if (weakReference != null) {
            weakReference.clear();
            this.f10092f = null;
        }
        this.f10109w = null;
        this.f10110x = null;
        this.f10111y = null;
        this.f10090A = -1;
        this.f10091B = 0L;
    }

    /* renamed from: x */
    public void m34249x() {
        if (System.currentTimeMillis() - this.f10091B <= 1500) {
            Log.e(ImagePreviewActivity.f10151a, "---忽略多次快速点击---");
            return;
        }
        WeakReference<Context> weakReference = this.f10092f;
        if (weakReference != null) {
            Context context = weakReference.get();
            if (context == null) {
                throw new IllegalArgumentException("You must call 'setContext(Context context)' first!");
            } else if (context instanceof Activity) {
                if (Build.VERSION.SDK_INT >= 17) {
                    Activity activity = (Activity) context;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        m34250w();
                        return;
                    }
                } else if (((Activity) context).isFinishing()) {
                    m34250w();
                    return;
                }
                List<ImageInfo> list = this.f10093g;
                if (list == null || list.size() == 0) {
                    throw new IllegalArgumentException("Do you forget to call 'setImageInfoList(List<ImageInfo> imageInfoList)' ?");
                } else if (this.f10094h < this.f10093g.size()) {
                    this.f10091B = System.currentTimeMillis();
                    ImagePreviewActivity.m34056a(context);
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
    /* loaded from: classes.dex */
    public static class C1430a {

        /* renamed from: a */
        private static ImagePreview f10114a = new ImagePreview();

        private C1430a() {
        }
    }
}
