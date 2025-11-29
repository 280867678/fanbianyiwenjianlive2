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
import cc.shinichi.library.view.p080a.OnBigImageClickListener;
import cc.shinichi.library.view.p080a.OnBigImageLongClickListener;
import cc.shinichi.library.view.p080a.OnBigImagePageChangeListener;
import cc.shinichi.library.view.p080a.OnOriginProgressListener;
import com.niming.framework.C4728R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ImagePreview {

    /* renamed from: a */
    public static final int f8561a = 1001;

    /* renamed from: b */
    public static final int f8562b = 1002;

    /* renamed from: c */
    public static final int f8563c = 1003;
    @LayoutRes

    /* renamed from: d */
    public static final int f8564d = C4728R.C4731layout.sh_default_progress_layout;

    /* renamed from: e */
    private static final int f8565e = 1500;

    /* renamed from: f */
    private WeakReference<Context> f8568f;

    /* renamed from: g */
    private List<ImageInfo> f8569g;

    /* renamed from: w */
    private OnBigImageClickListener f8585w;

    /* renamed from: x */
    private OnBigImageLongClickListener f8586x;

    /* renamed from: y */
    private OnBigImagePageChangeListener f8587y;

    /* renamed from: z */
    private OnOriginProgressListener f8588z;

    /* renamed from: h */
    private int f8570h = 0;

    /* renamed from: i */
    private String f8571i = "Download";

    /* renamed from: j */
    private float f8572j = 1.0f;

    /* renamed from: k */
    private float f8573k = 3.0f;

    /* renamed from: l */
    private float f8574l = 5.0f;

    /* renamed from: m */
    private boolean f8575m = true;

    /* renamed from: n */
    private boolean f8576n = false;

    /* renamed from: o */
    private boolean f8577o = true;

    /* renamed from: p */
    private int f8578p = 200;

    /* renamed from: q */
    private boolean f8579q = false;

    /* renamed from: r */
    private boolean f8580r = true;

    /* renamed from: s */
    private LoadStrategy f8581s = LoadStrategy.Default;
    @DrawableRes

    /* renamed from: t */
    private int f8582t = C4728R.C4729drawable.ic_action_close;
    @DrawableRes

    /* renamed from: u */
    private int f8583u = C4728R.C4729drawable.icon_download_new;
    @DrawableRes

    /* renamed from: v */
    private int f8584v = C4728R.C4729drawable.load_failed;
    @LayoutRes

    /* renamed from: A */
    private int f8566A = -1;

    /* renamed from: B */
    private long f8567B = 0;

    /* loaded from: classes.dex */
    public enum LoadStrategy {
        AlwaysOrigin,
        AlwaysThumb,
        NetworkAuto,
        Default
    }

    @Deprecated
    /* renamed from: c */
    public ImagePreview m30421c(int i) {
        return this;
    }

    @Deprecated
    /* renamed from: c */
    public ImagePreview m30420c(boolean z) {
        return this;
    }

    /* renamed from: a */
    public static ImagePreview m30440a() {
        return C1225a.f8590a;
    }

    /* renamed from: a */
    public ImagePreview m30436a(@NonNull Context context) {
        this.f8568f = new WeakReference<>(context);
        return this;
    }

    /* renamed from: b */
    public List<ImageInfo> m30427b() {
        return this.f8569g;
    }

    /* renamed from: a */
    public ImagePreview m30429a(@NonNull List<ImageInfo> list) {
        this.f8569g = list;
        return this;
    }

    /* renamed from: b */
    public ImagePreview m30424b(@NonNull List<String> list) {
        this.f8569g = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ImageInfo imageInfo = new ImageInfo();
            imageInfo.setThumbnailUrl(list.get(i));
            imageInfo.setOriginUrl(list.get(i));
            this.f8569g.add(imageInfo);
        }
        return this;
    }

    /* renamed from: a */
    public ImagePreview m30430a(@NonNull String str) {
        this.f8569g = new ArrayList();
        ImageInfo imageInfo = new ImageInfo();
        imageInfo.setThumbnailUrl(str);
        imageInfo.setOriginUrl(str);
        this.f8569g.add(imageInfo);
        return this;
    }

    /* renamed from: c */
    public int m30422c() {
        return this.f8570h;
    }

    /* renamed from: a */
    public ImagePreview m30439a(int i) {
        this.f8570h = i;
        return this;
    }

    /* renamed from: d */
    public boolean m30419d() {
        return this.f8577o;
    }

    /* renamed from: a */
    public ImagePreview m30428a(boolean z) {
        this.f8577o = z;
        return this;
    }

    /* renamed from: e */
    public boolean m30416e() {
        return this.f8576n;
    }

    /* renamed from: b */
    public ImagePreview m30423b(boolean z) {
        this.f8576n = z;
        return this;
    }

    /* renamed from: b */
    public boolean m30426b(int i) {
        List<ImageInfo> b = m30427b();
        if (b == null || b.size() == 0 || b.get(i).getOriginUrl().equalsIgnoreCase(b.get(i).getThumbnailUrl())) {
            return false;
        }
        if (this.f8581s == LoadStrategy.Default) {
            return true;
        }
        return (this.f8581s == LoadStrategy.NetworkAuto || this.f8581s == LoadStrategy.AlwaysThumb || this.f8581s != LoadStrategy.AlwaysOrigin) ? false : false;
    }

    /* renamed from: f */
    public String m30413f() {
        if (TextUtils.isEmpty(this.f8571i)) {
            this.f8571i = "Download";
        }
        return this.f8571i;
    }

    /* renamed from: b */
    public ImagePreview m30425b(@NonNull String str) {
        this.f8571i = str;
        return this;
    }

    /* renamed from: a */
    public ImagePreview m30438a(int i, int i2, int i3) {
        if (i3 <= i2 || i2 <= i || i <= 0) {
            throw new IllegalArgumentException("max must greater to medium, medium must greater to min!");
        }
        this.f8572j = i;
        this.f8573k = i2;
        this.f8574l = i3;
        return this;
    }

    /* renamed from: g */
    public float m30410g() {
        return this.f8572j;
    }

    /* renamed from: h */
    public float m30408h() {
        return this.f8573k;
    }

    /* renamed from: i */
    public float m30407i() {
        return this.f8574l;
    }

    /* renamed from: j */
    public int m30406j() {
        return this.f8578p;
    }

    /* renamed from: d */
    public ImagePreview m30418d(int i) {
        if (i >= 0) {
            this.f8578p = i;
            return this;
        }
        throw new IllegalArgumentException("zoomTransitionDuration must greater 0");
    }

    /* renamed from: k */
    public LoadStrategy m30405k() {
        return this.f8581s;
    }

    /* renamed from: a */
    public ImagePreview m30435a(LoadStrategy loadStrategy) {
        this.f8581s = loadStrategy;
        return this;
    }

    /* renamed from: l */
    public boolean m30404l() {
        return this.f8579q;
    }

    /* renamed from: d */
    public ImagePreview m30417d(boolean z) {
        this.f8579q = z;
        return this;
    }

    /* renamed from: m */
    public boolean m30403m() {
        return this.f8580r;
    }

    /* renamed from: e */
    public ImagePreview m30414e(boolean z) {
        this.f8580r = z;
        return this;
    }

    /* renamed from: n */
    public int m30402n() {
        return this.f8582t;
    }

    /* renamed from: e */
    public ImagePreview m30415e(@DrawableRes int i) {
        this.f8582t = i;
        return this;
    }

    /* renamed from: o */
    public int m30401o() {
        return this.f8583u;
    }

    /* renamed from: f */
    public ImagePreview m30412f(@DrawableRes int i) {
        this.f8583u = i;
        return this;
    }

    /* renamed from: p */
    public boolean m30400p() {
        return this.f8575m;
    }

    /* renamed from: f */
    public ImagePreview m30411f(boolean z) {
        this.f8575m = z;
        return this;
    }

    /* renamed from: q */
    public int m30399q() {
        return this.f8584v;
    }

    /* renamed from: g */
    public ImagePreview m30409g(int i) {
        this.f8584v = i;
        return this;
    }

    /* renamed from: r */
    public OnBigImageClickListener m30398r() {
        return this.f8585w;
    }

    /* renamed from: a */
    public ImagePreview m30434a(OnBigImageClickListener aVar) {
        this.f8585w = aVar;
        return this;
    }

    /* renamed from: s */
    public OnBigImageLongClickListener m30397s() {
        return this.f8586x;
    }

    /* renamed from: a */
    public ImagePreview m30433a(OnBigImageLongClickListener bVar) {
        this.f8586x = bVar;
        return this;
    }

    /* renamed from: t */
    public OnBigImagePageChangeListener m30396t() {
        return this.f8587y;
    }

    /* renamed from: a */
    public ImagePreview m30432a(OnBigImagePageChangeListener cVar) {
        this.f8587y = cVar;
        return this;
    }

    /* renamed from: u */
    public OnOriginProgressListener m30395u() {
        return this.f8588z;
    }

    /* renamed from: a */
    private ImagePreview m30431a(OnOriginProgressListener dVar) {
        this.f8588z = dVar;
        return this;
    }

    /* renamed from: v */
    public int m30394v() {
        return this.f8566A;
    }

    /* renamed from: a */
    public ImagePreview m30437a(int i, OnOriginProgressListener dVar) {
        m30431a(dVar);
        this.f8566A = i;
        return this;
    }

    /* renamed from: w */
    public void m30393w() {
        this.f8569g = null;
        this.f8570h = 0;
        this.f8572j = 1.0f;
        this.f8573k = 3.0f;
        this.f8574l = 5.0f;
        this.f8578p = 200;
        this.f8577o = true;
        this.f8576n = false;
        this.f8579q = false;
        this.f8580r = true;
        this.f8575m = true;
        this.f8582t = C4728R.C4729drawable.ic_action_close;
        this.f8583u = C4728R.C4729drawable.icon_download_new;
        this.f8584v = C4728R.C4729drawable.load_failed;
        this.f8581s = LoadStrategy.Default;
        this.f8571i = "Download";
        WeakReference<Context> weakReference = this.f8568f;
        if (weakReference != null) {
            weakReference.clear();
            this.f8568f = null;
        }
        this.f8585w = null;
        this.f8586x = null;
        this.f8587y = null;
        this.f8566A = -1;
        this.f8567B = 0L;
    }

    /* renamed from: x */
    public void m30392x() {
        if (System.currentTimeMillis() - this.f8567B <= 1500) {
            Log.e(ImagePreviewActivity.f8627a, "---忽略多次快速点击---");
            return;
        }
        WeakReference<Context> weakReference = this.f8568f;
        if (weakReference != null) {
            Context context = weakReference.get();
            if (context == null) {
                throw new IllegalArgumentException("You must call 'setContext(Context context)' first!");
            } else if (context instanceof Activity) {
                if (Build.VERSION.SDK_INT >= 17) {
                    Activity activity = (Activity) context;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        m30393w();
                        return;
                    }
                } else if (((Activity) context).isFinishing()) {
                    m30393w();
                    return;
                }
                List<ImageInfo> list = this.f8569g;
                if (list == null || list.size() == 0) {
                    throw new IllegalArgumentException("Do you forget to call 'setImageInfoList(List<ImageInfo> imageInfoList)' ?");
                } else if (this.f8570h < this.f8569g.size()) {
                    this.f8567B = System.currentTimeMillis();
                    ImagePreviewActivity.m30199a(context);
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
    public static class C1225a {

        /* renamed from: a */
        private static ImagePreview f8590a = new ImagePreview();

        private C1225a() {
        }
    }
}
