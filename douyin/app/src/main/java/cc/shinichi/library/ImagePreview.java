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
import cc.shinichi.library.view.b.b;
import cc.shinichi.library.view.b.c;
import cc.shinichi.library.view.b.d;
import com.niming.framework.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ImagePreview {
    public static final int A = 1003;
    @LayoutRes
    public static final int B = R.layout.sh_default_progress_layout;
    private static final int x = 1500;
    public static final int y = 1001;
    public static final int z = 1002;

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<Context> f2830a;

    /* renamed from: b  reason: collision with root package name */
    private List<ImageInfo> f2831b;
    private cc.shinichi.library.view.b.a r;
    private b s;
    private c t;
    private d u;

    /* renamed from: c  reason: collision with root package name */
    private int f2832c = 0;

    /* renamed from: d  reason: collision with root package name */
    private String f2833d = "Download";
    private float e = 1.0f;
    private float f = 3.0f;
    private float g = 5.0f;
    private boolean h = true;
    private boolean i = false;
    private boolean j = true;
    private int k = 200;
    private boolean l = false;
    private boolean m = true;
    private LoadStrategy n = LoadStrategy.Default;
    @DrawableRes
    private int o = R.drawable.ic_action_close;
    @DrawableRes
    private int p = R.drawable.icon_download_new;
    @DrawableRes
    private int q = R.drawable.load_failed;
    @LayoutRes
    private int v = -1;
    private long w = 0;

    /* loaded from: classes.dex */
    public enum LoadStrategy {
        AlwaysOrigin,
        AlwaysThumb,
        NetworkAuto,
        Default
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static ImagePreview f2834a = new ImagePreview();

        private a() {
        }
    }

    public static ImagePreview x() {
        return a.f2834a;
    }

    public ImagePreview a(@NonNull Context context) {
        this.f2830a = new WeakReference<>(context);
        return this;
    }

    public ImagePreview b(@NonNull List<String> list) {
        this.f2831b = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ImageInfo imageInfo = new ImageInfo();
            imageInfo.setThumbnailUrl(list.get(i));
            imageInfo.setOriginUrl(list.get(i));
            this.f2831b.add(imageInfo);
        }
        return this;
    }

    public ImagePreview c(boolean z2) {
        this.i = z2;
        return this;
    }

    public ImagePreview d(boolean z2) {
        this.j = z2;
        return this;
    }

    public ImagePreview e(int i) {
        this.f2832c = i;
        return this;
    }

    public int f() {
        return this.q;
    }

    @Deprecated
    public ImagePreview f(int i) {
        return this;
    }

    @Deprecated
    public ImagePreview f(boolean z2) {
        return this;
    }

    public String g() {
        if (TextUtils.isEmpty(this.f2833d)) {
            this.f2833d = "Download";
        }
        return this.f2833d;
    }

    public List<ImageInfo> h() {
        return this.f2831b;
    }

    public int i() {
        return this.f2832c;
    }

    public LoadStrategy j() {
        return this.n;
    }

    public float k() {
        return this.g;
    }

    public float l() {
        return this.f;
    }

    public float m() {
        return this.e;
    }

    public d n() {
        return this.u;
    }

    public int o() {
        return this.v;
    }

    public int p() {
        return this.k;
    }

    public boolean q() {
        return this.m;
    }

    public boolean r() {
        return this.l;
    }

    public boolean s() {
        return this.i;
    }

    public boolean t() {
        return this.j;
    }

    public boolean u() {
        return this.h;
    }

    public void v() {
        this.f2831b = null;
        this.f2832c = 0;
        this.e = 1.0f;
        this.f = 3.0f;
        this.g = 5.0f;
        this.k = 200;
        this.j = true;
        this.i = false;
        this.l = false;
        this.m = true;
        this.h = true;
        this.o = R.drawable.ic_action_close;
        this.p = R.drawable.icon_download_new;
        this.q = R.drawable.load_failed;
        this.n = LoadStrategy.Default;
        this.f2833d = "Download";
        WeakReference<Context> weakReference = this.f2830a;
        if (weakReference != null) {
            weakReference.clear();
            this.f2830a = null;
        }
        this.r = null;
        this.s = null;
        this.t = null;
        this.v = -1;
        this.w = 0L;
    }

    public void w() {
        if (System.currentTimeMillis() - this.w <= 1500) {
            Log.e(ImagePreviewActivity.N0, "---忽略多次快速点击---");
            return;
        }
        WeakReference<Context> weakReference = this.f2830a;
        if (weakReference != null) {
            Context context = weakReference.get();
            if (context == null) {
                throw new IllegalArgumentException("You must call 'setContext(Context context)' first!");
            } else if (context instanceof Activity) {
                if (Build.VERSION.SDK_INT >= 17) {
                    Activity activity = (Activity) context;
                    if (activity.isFinishing() || activity.isDestroyed()) {
                        v();
                        return;
                    }
                } else if (((Activity) context).isFinishing()) {
                    v();
                    return;
                }
                List<ImageInfo> list = this.f2831b;
                if (list == null || list.size() == 0) {
                    throw new IllegalArgumentException("Do you forget to call 'setImageInfoList(List<ImageInfo> imageInfoList)' ?");
                } else if (this.f2832c < this.f2831b.size()) {
                    this.w = System.currentTimeMillis();
                    ImagePreviewActivity.a(context);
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

    public ImagePreview a(@NonNull List<ImageInfo> list) {
        this.f2831b = list;
        return this;
    }

    public ImagePreview c(@DrawableRes int i) {
        this.p = i;
        return this;
    }

    public int d() {
        return this.o;
    }

    public int e() {
        return this.p;
    }

    public boolean a(int i) {
        List<ImageInfo> h = h();
        if (h == null || h.size() == 0 || h.get(i).getOriginUrl().equalsIgnoreCase(h.get(i).getThumbnailUrl())) {
            return false;
        }
        LoadStrategy loadStrategy = this.n;
        if (loadStrategy == LoadStrategy.Default) {
            return true;
        }
        if (!(loadStrategy == LoadStrategy.NetworkAuto || loadStrategy == LoadStrategy.AlwaysThumb || loadStrategy != LoadStrategy.AlwaysOrigin)) {
        }
        return false;
    }

    public c c() {
        return this.t;
    }

    public ImagePreview d(int i) {
        this.q = i;
        return this;
    }

    public ImagePreview e(boolean z2) {
        this.h = z2;
        return this;
    }

    public ImagePreview g(int i) {
        if (i >= 0) {
            this.k = i;
            return this;
        }
        throw new IllegalArgumentException("zoomTransitionDuration must greater 0");
    }

    public ImagePreview b(@NonNull String str) {
        this.f2831b = new ArrayList();
        ImageInfo imageInfo = new ImageInfo();
        imageInfo.setThumbnailUrl(str);
        imageInfo.setOriginUrl(str);
        this.f2831b.add(imageInfo);
        return this;
    }

    public ImagePreview a(@NonNull String str) {
        this.f2833d = str;
        return this;
    }

    public ImagePreview b(boolean z2) {
        this.l = z2;
        return this;
    }

    public ImagePreview a(int i, int i2, int i3) {
        if (i3 <= i2 || i2 <= i || i <= 0) {
            throw new IllegalArgumentException("max must greater to medium, medium must greater to min!");
        }
        this.e = i;
        this.f = i2;
        this.g = i3;
        return this;
    }

    public ImagePreview b(@DrawableRes int i) {
        this.o = i;
        return this;
    }

    public b b() {
        return this.s;
    }

    public ImagePreview a(LoadStrategy loadStrategy) {
        this.n = loadStrategy;
        return this;
    }

    public ImagePreview a(boolean z2) {
        this.m = z2;
        return this;
    }

    public cc.shinichi.library.view.b.a a() {
        return this.r;
    }

    public ImagePreview a(cc.shinichi.library.view.b.a aVar) {
        this.r = aVar;
        return this;
    }

    public ImagePreview a(b bVar) {
        this.s = bVar;
        return this;
    }

    public ImagePreview a(c cVar) {
        this.t = cVar;
        return this;
    }

    private ImagePreview a(d dVar) {
        this.u = dVar;
        return this;
    }

    public ImagePreview a(int i, d dVar) {
        a(dVar);
        this.v = i;
        return this;
    }
}
