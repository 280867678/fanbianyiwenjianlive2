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
import com.google.android.gms.common.internal.C2851d;
import com.google.android.gms.common.internal.C2869h;
import com.google.android.gms.internal.base.C3046j;
import com.google.android.gms.internal.base.HandlerC3051o;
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
    private static final Object f19348a = new Object();

    /* renamed from: b */
    private static HashSet<Uri> f19349b = new HashSet<>();

    /* renamed from: c */
    private static ImageManager f19350c;

    /* renamed from: d */
    private final Context f19351d;

    /* renamed from: e */
    private final Handler f19352e = new HandlerC3051o(Looper.getMainLooper());

    /* renamed from: f */
    private final ExecutorService f19353f = Executors.newFixedThreadPool(4);

    /* renamed from: g */
    private final C2781b f19354g = null;

    /* renamed from: h */
    private final C3046j f19355h = new C3046j();

    /* renamed from: i */
    private final Map<AbstractC2786b, ImageReceiver> f19356i = new HashMap();

    /* renamed from: j */
    private final Map<Uri, ImageReceiver> f19357j = new HashMap();

    /* renamed from: k */
    private final Map<Uri, Long> f19358k = new HashMap();

    /* renamed from: com.google.android.gms.common.images.ImageManager$a */
    /* loaded from: classes.dex */
    public interface AbstractC2780a {
        /* renamed from: a */
        void m19104a(Uri uri, Drawable drawable, boolean z);
    }

    /* renamed from: a */
    public static ImageManager m19126a(Context context) {
        if (f19350c == null) {
            f19350c = new ImageManager(context, false);
        }
        return f19350c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.images.ImageManager$b */
    /* loaded from: classes.dex */
    public static final class C2781b extends LruCache<C2787c, Bitmap> {
        @Override // androidx.p013b.LruCache
        /* renamed from: b */
        protected final /* synthetic */ int mo19102b(C2787c cVar, Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            return bitmap2.getHeight() * bitmap2.getRowBytes();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.p013b.LruCache
        /* renamed from: a */
        public final /* synthetic */ void mo19103a(boolean z, C2787c cVar, Bitmap bitmap, Bitmap bitmap2) {
            super.mo19103a(z, cVar, bitmap, bitmap2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.gms.common.images.ImageManager$d */
    /* loaded from: classes.dex */
    public final class RunnableC2783d implements Runnable {

        /* renamed from: a */
        private final AbstractC2786b f19365a;

        public RunnableC2783d(AbstractC2786b bVar) {
            this.f19365a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2851d.m18996a("LoadImageRunnable must be executed on the main thread");
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.f19356i.get(this.f19365a);
            if (imageReceiver != null) {
                ImageManager.this.f19356i.remove(this.f19365a);
                imageReceiver.m19105b(this.f19365a);
            }
            C2787c cVar = this.f19365a.f19378a;
            if (cVar.f19385a == null) {
                this.f19365a.m19090a(ImageManager.this.f19351d, ImageManager.this.f19355h, true);
                return;
            }
            Bitmap a = ImageManager.this.m19117a(cVar);
            if (a != null) {
                this.f19365a.m19092a(ImageManager.this.f19351d, a, true);
                return;
            }
            Long l = (Long) ImageManager.this.f19358k.get(cVar.f19385a);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                    this.f19365a.m19090a(ImageManager.this.f19351d, ImageManager.this.f19355h, true);
                    return;
                }
                ImageManager.this.f19358k.remove(cVar.f19385a);
            }
            this.f19365a.m19091a(ImageManager.this.f19351d, ImageManager.this.f19355h);
            ImageReceiver imageReceiver2 = (ImageReceiver) ImageManager.this.f19357j.get(cVar.f19385a);
            if (imageReceiver2 == null) {
                imageReceiver2 = new ImageReceiver(cVar.f19385a);
                ImageManager.this.f19357j.put(cVar.f19385a, imageReceiver2);
            }
            imageReceiver2.m19106a(this.f19365a);
            if (!(this.f19365a instanceof C2789e)) {
                ImageManager.this.f19356i.put(this.f19365a, imageReceiver2);
            }
            synchronized (ImageManager.f19348a) {
                if (!ImageManager.f19349b.contains(cVar.f19385a)) {
                    ImageManager.f19349b.add(cVar.f19385a);
                    imageReceiver2.m19108a();
                }
            }
        }
    }

    /* renamed from: com.google.android.gms.common.images.ImageManager$c */
    /* loaded from: classes.dex */
    private final class RunnableC2782c implements Runnable {

        /* renamed from: a */
        private final Uri f19362a;

        /* renamed from: b */
        private final ParcelFileDescriptor f19363b;

        public RunnableC2782c(Uri uri, ParcelFileDescriptor parcelFileDescriptor) {
            this.f19362a = uri;
            this.f19363b = parcelFileDescriptor;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2851d.m18992b("LoadBitmapFromDiskRunnable can't be executed in the main thread");
            ParcelFileDescriptor parcelFileDescriptor = this.f19363b;
            boolean z = false;
            Bitmap bitmap = null;
            if (parcelFileDescriptor != null) {
                try {
                    bitmap = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor());
                } catch (OutOfMemoryError e) {
                    String valueOf = String.valueOf(this.f19362a);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
                    sb.append("OOM while loading bitmap for uri: ");
                    sb.append(valueOf);
                    Log.e("ImageManager", sb.toString(), e);
                    z = true;
                }
                try {
                    this.f19363b.close();
                } catch (IOException e2) {
                    Log.e("ImageManager", "closed failed", e2);
                }
            } else {
                bitmap = null;
                z = false;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ImageManager.this.f19352e.post(new RunnableC2784e(this.f19362a, bitmap, z, countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                String valueOf2 = String.valueOf(this.f19362a);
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
        private final Uri f19359a;

        /* renamed from: b */
        private final ArrayList<AbstractC2786b> f19360b = new ArrayList<>();

        ImageReceiver(Uri uri) {
            super(new HandlerC3051o(Looper.getMainLooper()));
            this.f19359a = uri;
        }

        /* renamed from: a */
        public final void m19106a(AbstractC2786b bVar) {
            C2851d.m18996a("ImageReceiver.addImageRequest() must be called in the main thread");
            this.f19360b.add(bVar);
        }

        /* renamed from: b */
        public final void m19105b(AbstractC2786b bVar) {
            C2851d.m18996a("ImageReceiver.removeImageRequest() must be called in the main thread");
            this.f19360b.remove(bVar);
        }

        /* renamed from: a */
        public final void m19108a() {
            Intent intent = new Intent(C2869h.f19559c);
            intent.putExtra(C2869h.f19560d, this.f19359a);
            intent.putExtra(C2869h.f19561e, this);
            intent.putExtra(C2869h.f19562f, 3);
            ImageManager.this.f19351d.sendBroadcast(intent);
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) {
            ImageManager.this.f19353f.execute(new RunnableC2782c(this.f19359a, (ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor")));
        }
    }

    /* renamed from: com.google.android.gms.common.images.ImageManager$e */
    /* loaded from: classes.dex */
    private final class RunnableC2784e implements Runnable {

        /* renamed from: a */
        private final Uri f19367a;

        /* renamed from: b */
        private final Bitmap f19368b;

        /* renamed from: c */
        private final CountDownLatch f19369c;

        /* renamed from: d */
        private boolean f19370d;

        public RunnableC2784e(Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
            this.f19367a = uri;
            this.f19368b = bitmap;
            this.f19370d = z;
            this.f19369c = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2851d.m18996a("OnBitmapLoadedRunnable must be executed in the main thread");
            boolean z = this.f19368b != null;
            if (ImageManager.this.f19354g != null) {
                if (this.f19370d) {
                    ImageManager.this.f19354g.m37321a();
                    System.gc();
                    this.f19370d = false;
                    ImageManager.this.f19352e.post(this);
                    return;
                } else if (z) {
                    ImageManager.this.f19354g.m37318a(new C2787c(this.f19367a), this.f19368b);
                }
            }
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.f19357j.remove(this.f19367a);
            if (imageReceiver != null) {
                ArrayList arrayList = imageReceiver.f19360b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    AbstractC2786b bVar = (AbstractC2786b) arrayList.get(i);
                    if (z) {
                        bVar.m19092a(ImageManager.this.f19351d, this.f19368b, false);
                    } else {
                        ImageManager.this.f19358k.put(this.f19367a, Long.valueOf(SystemClock.elapsedRealtime()));
                        bVar.m19090a(ImageManager.this.f19351d, ImageManager.this.f19355h, false);
                    }
                    if (!(bVar instanceof C2789e)) {
                        ImageManager.this.f19356i.remove(bVar);
                    }
                }
            }
            this.f19369c.countDown();
            synchronized (ImageManager.f19348a) {
                ImageManager.f19349b.remove(this.f19367a);
            }
        }
    }

    private ImageManager(Context context, boolean z) {
        this.f19351d = context.getApplicationContext();
    }

    /* renamed from: a */
    public final void m19124a(ImageView imageView, Uri uri) {
        m19118a(new C2788d(imageView, uri));
    }

    /* renamed from: a */
    public final void m19125a(ImageView imageView, int i) {
        m19118a(new C2788d(imageView, i));
    }

    /* renamed from: a */
    public final void m19123a(ImageView imageView, Uri uri, int i) {
        C2788d dVar = new C2788d(imageView, uri);
        dVar.f19379b = i;
        m19118a(dVar);
    }

    /* renamed from: a */
    public final void m19122a(AbstractC2780a aVar, Uri uri) {
        m19118a(new C2789e(aVar, uri));
    }

    /* renamed from: a */
    public final void m19121a(AbstractC2780a aVar, Uri uri, int i) {
        C2789e eVar = new C2789e(aVar, uri);
        eVar.f19379b = i;
        m19118a(eVar);
    }

    /* renamed from: a */
    private final void m19118a(AbstractC2786b bVar) {
        C2851d.m18996a("ImageManager.loadImage() must be called in the main thread");
        new RunnableC2783d(bVar).run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final Bitmap m19117a(C2787c cVar) {
        C2781b bVar = this.f19354g;
        if (bVar == null) {
            return null;
        }
        return bVar.m37319a((C2781b) cVar);
    }
}
