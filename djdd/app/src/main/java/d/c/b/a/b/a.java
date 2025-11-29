package d.c.b.a.b;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LruCache;
import android.widget.ImageView;
import d.c.b.a.b.d;
import d.c.b.a.e.r;

/* compiled from: DefaultImageCache.java */
/* loaded from: classes.dex */
public class a implements d.g {

    /* renamed from: a  reason: collision with root package name */
    protected LruCache<String, Bitmap> f7301a = new C0186a(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16);

    /* compiled from: DefaultImageCache.java */
    /* renamed from: d.c.b.a.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0186a extends LruCache<String, Bitmap> {
        C0186a(int i2) {
            super(i2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public int sizeOf(String str, Bitmap bitmap) {
            return bitmap.getRowBytes() * bitmap.getHeight();
        }
    }

    @Override // d.c.b.a.b.d.g
    public Bitmap a(String str) {
        try {
            return this.f7301a.get(str);
        } catch (Throwable th) {
            r.a(th, "DefaultImageCache get bitmap error", new Object[0]);
            return null;
        }
    }

    @Override // d.c.b.a.b.d.g
    public String a(String str, int i2, int i3, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // d.c.b.a.b.d.g
    public void a(String str, Bitmap bitmap) {
        if (!TextUtils.isEmpty(str) && bitmap != null) {
            try {
                this.f7301a.put(str, bitmap);
            } catch (Throwable th) {
                r.a(th, "DefaultImageCache put bitmap error", new Object[0]);
            }
        }
    }
}
