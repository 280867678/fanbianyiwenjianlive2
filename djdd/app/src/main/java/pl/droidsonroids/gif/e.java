package pl.droidsonroids.gif;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.k0;
import a.b.a.p;
import a.b.a.q;
import a.b.a.x;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.widget.MediaController;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: GifDrawable.java */
/* loaded from: classes.dex */
public class e extends Drawable implements Animatable, MediaController.MediaPlayerControl {

    /* renamed from: a  reason: collision with root package name */
    final ScheduledThreadPoolExecutor f13170a;

    /* renamed from: b  reason: collision with root package name */
    volatile boolean f13171b;

    /* renamed from: c  reason: collision with root package name */
    long f13172c;

    /* renamed from: d  reason: collision with root package name */
    private final Rect f13173d;

    /* renamed from: e  reason: collision with root package name */
    protected final Paint f13174e;

    /* renamed from: f  reason: collision with root package name */
    final Bitmap f13175f;

    /* renamed from: g  reason: collision with root package name */
    final GifInfoHandle f13176g;

    /* renamed from: h  reason: collision with root package name */
    final ConcurrentLinkedQueue<pl.droidsonroids.gif.a> f13177h;

    /* renamed from: i  reason: collision with root package name */
    private ColorStateList f13178i;

    /* renamed from: j  reason: collision with root package name */
    private PorterDuffColorFilter f13179j;

    /* renamed from: k  reason: collision with root package name */
    private PorterDuff.Mode f13180k;
    final boolean l;
    final m m;
    private final s n;
    private final Rect o;
    ScheduledFuture<?> p;
    private int q;
    private int r;
    private pl.droidsonroids.gif.v.b s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GifDrawable.java */
    /* loaded from: classes.dex */
    public class a extends t {
        a(e eVar) {
            super(eVar);
        }

        @Override // pl.droidsonroids.gif.t
        public void a() {
            if (e.this.f13176g.u()) {
                e.this.start();
            }
        }
    }

    /* compiled from: GifDrawable.java */
    /* loaded from: classes.dex */
    class b extends t {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f13182b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e eVar, int i2) {
            super(eVar);
            this.f13182b = i2;
        }

        @Override // pl.droidsonroids.gif.t
        public void a() {
            e eVar = e.this;
            eVar.f13176g.b(this.f13182b, eVar.f13175f);
            this.f13228a.m.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    /* compiled from: GifDrawable.java */
    /* loaded from: classes.dex */
    class c extends t {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f13184b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e eVar, int i2) {
            super(eVar);
            this.f13184b = i2;
        }

        @Override // pl.droidsonroids.gif.t
        public void a() {
            e eVar = e.this;
            eVar.f13176g.a(this.f13184b, eVar.f13175f);
            e.this.m.sendEmptyMessageAtTime(-1, 0L);
        }
    }

    public e(@g0 Resources resources, @p @k0 int i2) throws Resources.NotFoundException, IOException {
        this(resources.openRawResourceFd(i2));
        float a2 = k.a(resources, i2);
        this.r = (int) (this.f13176g.g() * a2);
        this.q = (int) (this.f13176g.n() * a2);
    }

    private void t() {
        ScheduledFuture<?> scheduledFuture = this.p;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.m.removeMessages(-1);
    }

    private void u() {
        this.f13171b = false;
        this.m.removeMessages(-1);
        this.f13176g.t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) {
        if (this.l) {
            this.f13172c = 0L;
            this.m.sendEmptyMessageAtTime(-1, 0L);
            return;
        }
        t();
        this.p = this.f13170a.schedule(this.n, Math.max(j2, 0L), TimeUnit.MILLISECONDS);
    }

    public void b(@q(from = 0.0d, fromInclusive = false) float f2) {
        this.f13176g.a(f2);
    }

    @h0
    public String c() {
        return this.f13176g.b();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return m() > 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return m() > 1;
    }

    public Bitmap d(@x(from = 0, to = 2147483647L) int i2) {
        Bitmap e2;
        if (i2 >= 0) {
            synchronized (this.f13176g) {
                this.f13176g.b(i2, this.f13175f);
                e2 = e();
            }
            this.m.sendEmptyMessageAtTime(-1, 0L);
            return e2;
        }
        throw new IllegalArgumentException("Position is not positive");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@g0 Canvas canvas) {
        boolean z;
        if (this.f13179j == null || this.f13174e.getColorFilter() != null) {
            z = false;
        } else {
            this.f13174e.setColorFilter(this.f13179j);
            z = true;
        }
        pl.droidsonroids.gif.v.b bVar = this.s;
        if (bVar == null) {
            canvas.drawBitmap(this.f13175f, this.o, this.f13173d, this.f13174e);
        } else {
            bVar.a(canvas, this.f13174e, this.f13175f);
        }
        if (z) {
            this.f13174e.setColorFilter(null);
        }
        if (this.l && this.f13171b) {
            long j2 = this.f13172c;
            if (j2 != Long.MIN_VALUE) {
                long max = Math.max(0L, j2 - SystemClock.uptimeMillis());
                this.f13172c = Long.MIN_VALUE;
                this.f13170a.remove(this.n);
                this.p = this.f13170a.schedule(this.n, max, TimeUnit.MILLISECONDS);
            }
        }
    }

    public void e(@x(from = 0, to = 65535) int i2) {
        this.f13176g.c(i2);
    }

    public int f() {
        return this.f13176g.c();
    }

    public int g() {
        int d2 = this.f13176g.d();
        return (d2 == 0 || d2 < this.f13176g.h()) ? d2 : d2 - 1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f13174e.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f13174e.getColorFilter();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        return this.f13176g.e();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        return this.f13176g.f();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (!this.f13176g.q() || this.f13174e.getAlpha() < 255) ? -2 : -1;
    }

    @g0
    public g h() {
        return g.a(this.f13176g.j());
    }

    public int i() {
        return this.f13175f.getRowBytes() * this.f13175f.getHeight();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return this.f13171b;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f13171b;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        return super.isStateful() || ((colorStateList = this.f13178i) != null && colorStateList.isStateful());
    }

    public long j() {
        return this.f13176g.m();
    }

    public int k() {
        return this.f13176g.h();
    }

    public long l() {
        return this.f13176g.i();
    }

    public int m() {
        return this.f13176g.k();
    }

    @g0
    public final Paint n() {
        return this.f13174e;
    }

    @h0
    public pl.droidsonroids.gif.v.b o() {
        return this.s;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f13173d.set(rect);
        pl.droidsonroids.gif.v.b bVar = this.s;
        if (bVar != null) {
            bVar.a(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f13178i;
        if (colorStateList == null || (mode = this.f13180k) == null) {
            return false;
        }
        this.f13179j = a(colorStateList, mode);
        return true;
    }

    public boolean p() {
        return this.f13176g.p();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        stop();
    }

    public boolean q() {
        return this.f13176g.r();
    }

    public void r() {
        u();
        this.f13175f.recycle();
    }

    public void s() {
        this.f13170a.execute(new a(this));
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(@x(from = 0, to = 2147483647L) int i2) {
        if (i2 >= 0) {
            this.f13170a.execute(new b(this, i2));
            return;
        }
        throw new IllegalArgumentException("Position is not positive");
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@x(from = 0, to = 255) int i2) {
        this.f13174e.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@h0 ColorFilter colorFilter) {
        this.f13174e.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public void setDither(boolean z) {
        this.f13174e.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f13174e.setFilterBitmap(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f13178i = colorStateList;
        this.f13179j = a(colorStateList, this.f13180k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@g0 PorterDuff.Mode mode) {
        this.f13180k = mode;
        this.f13179j = a(this.f13178i, mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (!this.l) {
            if (z) {
                if (z2) {
                    s();
                }
                if (visible) {
                    start();
                }
            } else if (visible) {
                stop();
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public void start() {
        synchronized (this) {
            if (!this.f13171b) {
                this.f13171b = true;
                a(this.f13176g.v());
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        synchronized (this) {
            if (this.f13171b) {
                this.f13171b = false;
                t();
                this.f13176g.w();
            }
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, error: %d", Integer.valueOf(this.f13176g.n()), Integer.valueOf(this.f13176g.g()), Integer.valueOf(this.f13176g.k()), Integer.valueOf(this.f13176g.j()));
    }

    public void b(@x(from = 0, to = 2147483647L) int i2) {
        if (i2 >= 0) {
            this.f13170a.execute(new c(this, i2));
            return;
        }
        throw new IndexOutOfBoundsException("Frame index is not positive");
    }

    public Bitmap c(@x(from = 0, to = 2147483647L) int i2) {
        Bitmap e2;
        if (i2 >= 0) {
            synchronized (this.f13176g) {
                this.f13176g.a(i2, this.f13175f);
                e2 = e();
            }
            this.m.sendEmptyMessageAtTime(-1, 0L);
            return e2;
        }
        throw new IndexOutOfBoundsException("Frame index is not positive");
    }

    public Bitmap e() {
        Bitmap bitmap = this.f13175f;
        Bitmap copy = bitmap.copy(bitmap.getConfig(), this.f13175f.isMutable());
        if (Build.VERSION.SDK_INT >= 12) {
            copy.setHasAlpha(this.f13175f.hasAlpha());
        }
        return copy;
    }

    public long b() {
        int i2;
        long a2 = this.f13176g.a();
        if (Build.VERSION.SDK_INT >= 19) {
            i2 = this.f13175f.getAllocationByteCount();
        } else {
            i2 = i();
        }
        return a2 + i2;
    }

    public e(@g0 AssetManager assetManager, @g0 String str) throws IOException {
        this(assetManager.openFd(str));
    }

    public e(@g0 String str) throws IOException {
        this(new GifInfoHandle(str), null, null, true);
    }

    @h0
    public static e a(@g0 Resources resources, @p @k0 int i2) {
        try {
            return new e(resources, i2);
        } catch (IOException unused) {
            return null;
        }
    }

    public e(@g0 File file) throws IOException {
        this(file.getPath());
    }

    public void a(@g0 int[] iArr) {
        this.f13175f.getPixels(iArr, 0, this.f13176g.n(), 0, 0, this.f13176g.n(), this.f13176g.g());
    }

    public e(@g0 InputStream inputStream) throws IOException {
        this(new GifInfoHandle(inputStream), null, null, true);
    }

    public int a(int i2, int i3) {
        if (i2 >= this.f13176g.n()) {
            throw new IllegalArgumentException("x must be < width");
        } else if (i3 < this.f13176g.g()) {
            return this.f13175f.getPixel(i2, i3);
        } else {
            throw new IllegalArgumentException("y must be < height");
        }
    }

    public boolean b(pl.droidsonroids.gif.a aVar) {
        return this.f13177h.remove(aVar);
    }

    @q(from = 0.0d)
    public float d() {
        pl.droidsonroids.gif.v.b bVar = this.s;
        return bVar instanceof pl.droidsonroids.gif.v.a ? ((pl.droidsonroids.gif.v.a) bVar).a() : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public e(@g0 AssetFileDescriptor assetFileDescriptor) throws IOException {
        this(new GifInfoHandle(assetFileDescriptor), null, null, true);
    }

    public e(@g0 FileDescriptor fileDescriptor) throws IOException {
        this(new GifInfoHandle(fileDescriptor), null, null, true);
    }

    public e(@g0 byte[] bArr) throws IOException {
        this(new GifInfoHandle(bArr), null, null, true);
    }

    public e(@g0 ByteBuffer byteBuffer) throws IOException {
        this(new GifInfoHandle(byteBuffer), null, null, true);
    }

    public e(@h0 ContentResolver contentResolver, @g0 Uri uri) throws IOException {
        this(GifInfoHandle.a(contentResolver, uri), null, null, true);
    }

    public void a(@g0 pl.droidsonroids.gif.a aVar) {
        this.f13177h.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(GifInfoHandle gifInfoHandle, e eVar, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, boolean z) {
        this.f13171b = true;
        this.f13172c = Long.MIN_VALUE;
        this.f13173d = new Rect();
        this.f13174e = new Paint(6);
        this.f13177h = new ConcurrentLinkedQueue<>();
        this.n = new s(this);
        this.l = z;
        this.f13170a = scheduledThreadPoolExecutor == null ? i.a() : scheduledThreadPoolExecutor;
        this.f13176g = gifInfoHandle;
        Bitmap bitmap = null;
        if (eVar != null) {
            synchronized (eVar.f13176g) {
                if (!eVar.f13176g.r() && eVar.f13176g.g() >= this.f13176g.g() && eVar.f13176g.n() >= this.f13176g.n()) {
                    eVar.u();
                    Bitmap bitmap2 = eVar.f13175f;
                    bitmap2.eraseColor(0);
                    bitmap = bitmap2;
                }
            }
        }
        if (bitmap == null) {
            this.f13175f = Bitmap.createBitmap(this.f13176g.n(), this.f13176g.g(), Bitmap.Config.ARGB_8888);
        } else {
            this.f13175f = bitmap;
        }
        if (Build.VERSION.SDK_INT >= 12) {
            this.f13175f.setHasAlpha(!gifInfoHandle.q());
        }
        this.o = new Rect(0, 0, this.f13176g.n(), this.f13176g.g());
        this.m = new m(this);
        this.n.a();
        this.q = this.f13176g.n();
        this.r = this.f13176g.g();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public int a(@x(from = 0) int i2) {
        return this.f13176g.a(i2);
    }

    public void a(@q(from = 0.0d) float f2) {
        this.s = new pl.droidsonroids.gif.v.a(f2);
    }

    public void a(@h0 pl.droidsonroids.gif.v.b bVar) {
        this.s = bVar;
    }
}
