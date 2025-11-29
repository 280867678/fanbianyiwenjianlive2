package com.google.android.gms.common.images;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import android.widget.ImageView;
import androidx.p013b.LruCache;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.C3214d;
import com.google.android.gms.common.internal.C3232h;
import com.google.android.gms.internal.base.C3409j;
import com.google.android.gms.internal.base.HandlerC3414o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class ImageManager {

    /* renamed from: a */
    private static final Object f21374a = new Object();

    /* renamed from: b */
    private static HashSet<Uri> f21375b = new HashSet<>();

    /* renamed from: c */
    private static ImageManager f21376c;

    /* renamed from: d */
    private final Context f21377d;

    /* renamed from: e */
    private final Handler f21378e = new HandlerC3414o(Looper.getMainLooper());

    /* renamed from: f */
    private final ExecutorService f21379f = Executors.newFixedThreadPool(4);

    /* renamed from: g */
    private final C3144b f21380g = null;

    /* renamed from: h */
    private final C3409j f21381h = new C3409j();

    /* renamed from: i */
    private final Map<AbstractC3149b, ImageReceiver> f21382i = new HashMap();

    /* renamed from: j */
    private final Map<Uri, ImageReceiver> f21383j = new HashMap();

    /* renamed from: k */
    private final Map<Uri, Long> f21384k = new HashMap();

    /* renamed from: com.google.android.gms.common.images.ImageManager$a */
    /* loaded from: classes.dex */
    public interface AbstractC3143a {
        /* renamed from: a */
        void m21689a(Uri uri, Drawable drawable, boolean z);
    }

    /* renamed from: a */
    public static ImageManager m21711a(Context context) {
        if (f21376c == null) {
            f21376c = new ImageManager(context, false);
        }
        return f21376c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.images.ImageManager$b */
    /* loaded from: classes.dex */
    public static final class C3144b extends LruCache<C3150c, Bitmap> {
        @Override // androidx.p013b.LruCache
        /* renamed from: b */
        protected final /* synthetic */ int mo21687b(C3150c cVar, Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            return bitmap2.getHeight() * bitmap2.getRowBytes();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.p013b.LruCache
        /* renamed from: a */
        public final /* synthetic */ void mo21688a(boolean z, C3150c cVar, Bitmap bitmap, Bitmap bitmap2) {
            super.mo21688a(z, cVar, bitmap, bitmap2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.images.ImageManager$d */
    /* loaded from: classes.dex */
    public final class RunnableC3146d implements Runnable {

        /* renamed from: a */
        private final AbstractC3149b f21391a;

        public RunnableC3146d(AbstractC3149b bVar) {
            this.f21391a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3214d.m21581a("LoadImageRunnable must be executed on the main thread");
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.f21382i.get(this.f21391a);
            if (imageReceiver != null) {
                ImageManager.this.f21382i.remove(this.f21391a);
                imageReceiver.m21690b(this.f21391a);
            }
            C3150c cVar = this.f21391a.f21404a;
            if (cVar.f21411a == null) {
                this.f21391a.m21675a(ImageManager.this.f21377d, ImageManager.this.f21381h, true);
                return;
            }
            Bitmap a = ImageManager.this.m21702a(cVar);
            if (a != null) {
                this.f21391a.m21677a(ImageManager.this.f21377d, a, true);
                return;
            }
            Long l = (Long) ImageManager.this.f21384k.get(cVar.f21411a);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                    this.f21391a.m21675a(ImageManager.this.f21377d, ImageManager.this.f21381h, true);
                    return;
                }
                ImageManager.this.f21384k.remove(cVar.f21411a);
            }
            this.f21391a.m21676a(ImageManager.this.f21377d, ImageManager.this.f21381h);
            ImageReceiver imageReceiver2 = (ImageReceiver) ImageManager.this.f21383j.get(cVar.f21411a);
            if (imageReceiver2 == null) {
                imageReceiver2 = new ImageReceiver(cVar.f21411a);
                ImageManager.this.f21383j.put(cVar.f21411a, imageReceiver2);
            }
            imageReceiver2.m21691a(this.f21391a);
            if (!(this.f21391a instanceof C3152e)) {
                ImageManager.this.f21382i.put(this.f21391a, imageReceiver2);
            }
            synchronized (ImageManager.f21374a) {
                if (!ImageManager.f21375b.contains(cVar.f21411a)) {
                    ImageManager.f21375b.add(cVar.f21411a);
                    imageReceiver2.m21693a();
                }
            }
        }
    }

    /* renamed from: com.google.android.gms.common.images.ImageManager$c */
    /* loaded from: classes.dex */
    private final class RunnableC3145c implements Runnable {

        /* renamed from: a */
        private final Uri f21388a;

        /* renamed from: b */
        private final ParcelFileDescriptor f21389b;

        public RunnableC3145c(Uri uri, ParcelFileDescriptor parcelFileDescriptor) {
            this.f21388a = uri;
            this.f21389b = parcelFileDescriptor;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3214d.m21577b("LoadBitmapFromDiskRunnable can't be executed in the main thread");
            ParcelFileDescriptor parcelFileDescriptor = this.f21389b;
            boolean z = false;
            Bitmap bitmap = null;
            if (parcelFileDescriptor != null) {
                try {
                    bitmap = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor());
                } catch (OutOfMemoryError e) {
                    String valueOf = String.valueOf(this.f21388a);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
                    sb.append("OOM while loading bitmap for uri: ");
                    sb.append(valueOf);
                    Log.e("ImageManager", sb.toString(), e);
                    z = true;
                }
                try {
                    this.f21389b.close();
                } catch (IOException e2) {
                    Log.e("ImageManager", "closed failed", e2);
                }
            } else {
                bitmap = null;
                z = false;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ImageManager.this.f21378e.post(new RunnableC3147e(this.f21388a, bitmap, z, countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                String valueOf2 = String.valueOf(this.f21388a);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 32);
                sb2.append("Latch interrupted while posting ");
                sb2.append(valueOf2);
                Log.w("ImageManager", sb2.toString());
            }
        }
    }

    @KeepName
    /* loaded from: classes.dex */
    private final class ImageReceiver extends ResultReceiver {

        /* renamed from: a */
        private final Uri f21385a;

        /* renamed from: b */
        private final ArrayList<AbstractC3149b> f21386b = new ArrayList<>();

        ImageReceiver(Uri uri) {
            super(new HandlerC3414o(Looper.getMainLooper()));
            this.f21385a = uri;
        }

        /* renamed from: a */
        public final void m21691a(AbstractC3149b bVar) {
            C3214d.m21581a("ImageReceiver.addImageRequest() must be called in the main thread");
            this.f21386b.add(bVar);
        }

        /* renamed from: b */
        public final void m21690b(AbstractC3149b bVar) {
            C3214d.m21581a("ImageReceiver.removeImageRequest() must be called in the main thread");
            this.f21386b.remove(bVar);
        }

        /* renamed from: a */
        public final void m21693a() {
            Intent intent = new Intent(C3232h.f21585c);
            intent.putExtra(C3232h.f21586d, this.f21385a);
            intent.putExtra(C3232h.f21587e, this);
            intent.putExtra(C3232h.f21588f, 3);
            ImageManager.this.f21377d.sendBroadcast(intent);
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) {
            ImageManager.this.f21379f.execute(new RunnableC3145c(this.f21385a, (ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor")));
        }
    }

    /* renamed from: com.google.android.gms.common.images.ImageManager$e */
    /* loaded from: classes.dex */
    private final class RunnableC3147e implements Runnable {

        /* renamed from: a */
        private final Uri f21393a;

        /* renamed from: b */
        private final Bitmap f21394b;

        /* renamed from: c */
        private final CountDownLatch f21395c;

        /* renamed from: d */
        private boolean f21396d;

        public RunnableC3147e(Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
            this.f21393a = uri;
            this.f21394b = bitmap;
            this.f21396d = z;
            this.f21395c = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3214d.m21581a("OnBitmapLoadedRunnable must be executed in the main thread");
            boolean z = this.f21394b != null;
            if (ImageManager.this.f21380g != null) {
                if (this.f21396d) {
                    ImageManager.this.f21380g.m42243a();
                    System.gc();
                    this.f21396d = false;
                    ImageManager.this.f21378e.post(this);
                    return;
                } else if (z) {
                    ImageManager.this.f21380g.m42240a(new C3150c(this.f21393a), this.f21394b);
                }
            }
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.f21383j.remove(this.f21393a);
            if (imageReceiver != null) {
                ArrayList arrayList = imageReceiver.f21386b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    AbstractC3149b bVar = (AbstractC3149b) arrayList.get(i);
                    if (z) {
                        bVar.m21677a(ImageManager.this.f21377d, this.f21394b, false);
                    } else {
                        ImageManager.this.f21384k.put(this.f21393a, Long.valueOf(SystemClock.elapsedRealtime()));
                        bVar.m21675a(ImageManager.this.f21377d, ImageManager.this.f21381h, false);
                    }
                    if (!(bVar instanceof C3152e)) {
                        ImageManager.this.f21382i.remove(bVar);
                    }
                }
            }
            this.f21395c.countDown();
            synchronized (ImageManager.f21374a) {
                ImageManager.f21375b.remove(this.f21393a);
            }
        }
    }

    private ImageManager(Context context, boolean z) {
        this.f21377d = context.getApplicationContext();
    }

    /* renamed from: a */
    public final void m21709a(ImageView imageView, Uri uri) {
        m21703a(new C3151d(imageView, uri));
    }

    /* renamed from: a */
    public final void m21710a(ImageView imageView, int i) {
        m21703a(new C3151d(imageView, i));
    }

    /* renamed from: a */
    public final void m21708a(ImageView imageView, Uri uri, int i) {
        C3151d dVar = new C3151d(imageView, uri);
        dVar.f21405b = i;
        m21703a(dVar);
    }

    /* renamed from: a */
    public final void m21707a(AbstractC3143a aVar, Uri uri) {
        m21703a(new C3152e(aVar, uri));
    }

    /* renamed from: a */
    public final void m21706a(AbstractC3143a aVar, Uri uri, int i) {
        C3152e eVar = new C3152e(aVar, uri);
        eVar.f21405b = i;
        m21703a(eVar);
    }

    /* renamed from: a */
    private final void m21703a(AbstractC3149b bVar) {
        C3214d.m21581a("ImageManager.loadImage() must be called in the main thread");
        new RunnableC3146d(bVar).run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final Bitmap m21702a(C3150c cVar) {
        C3144b bVar = this.f21380g;
        if (bVar == null) {
            return null;
        }
        return bVar.m42241a((C3144b) cVar);
    }
}
