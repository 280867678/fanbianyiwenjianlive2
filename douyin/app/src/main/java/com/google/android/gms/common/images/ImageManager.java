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
import b.b.g;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.h;
import com.google.android.gms.internal.base.j;
import com.google.android.gms.internal.base.o;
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
    private static final Object i = new Object();
    private static HashSet<Uri> j = new HashSet<>();
    private static ImageManager k;

    /* renamed from: a  reason: collision with root package name */
    private final Context f5956a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f5957b = new o(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private final ExecutorService f5958c = Executors.newFixedThreadPool(4);

    /* renamed from: d  reason: collision with root package name */
    private final b f5959d = null;
    private final j e = new j();
    private final Map<com.google.android.gms.common.images.b, ImageReceiver> f = new HashMap();
    private final Map<Uri, ImageReceiver> g = new HashMap();
    private final Map<Uri, Long> h = new HashMap();

    /* loaded from: classes.dex */
    public interface a {
        void a(Uri uri, Drawable drawable, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends g<com.google.android.gms.common.images.c, Bitmap> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // b.b.g
        public final /* synthetic */ void a(boolean z, com.google.android.gms.common.images.c cVar, Bitmap bitmap, Bitmap bitmap2) {
            super.a(z, cVar, bitmap, bitmap2);
        }

        @Override // b.b.g
        protected final /* synthetic */ int b(com.google.android.gms.common.images.c cVar, Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            return bitmap2.getHeight() * bitmap2.getRowBytes();
        }
    }

    /* loaded from: classes.dex */
    private final class c implements Runnable {
        private final Uri o0;
        private final ParcelFileDescriptor p0;

        public c(Uri uri, ParcelFileDescriptor parcelFileDescriptor) {
            this.o0 = uri;
            this.p0 = parcelFileDescriptor;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.google.android.gms.common.internal.d.b("LoadBitmapFromDiskRunnable can't be executed in the main thread");
            ParcelFileDescriptor parcelFileDescriptor = this.p0;
            boolean z = false;
            Bitmap bitmap = null;
            if (parcelFileDescriptor != null) {
                try {
                    bitmap = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor());
                } catch (OutOfMemoryError e) {
                    String valueOf = String.valueOf(this.o0);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
                    sb.append("OOM while loading bitmap for uri: ");
                    sb.append(valueOf);
                    Log.e("ImageManager", sb.toString(), e);
                    z = true;
                }
                try {
                    this.p0.close();
                } catch (IOException e2) {
                    Log.e("ImageManager", "closed failed", e2);
                }
            } else {
                bitmap = null;
                z = false;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ImageManager.this.f5957b.post(new e(this.o0, bitmap, z, countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                String valueOf2 = String.valueOf(this.o0);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 32);
                sb2.append("Latch interrupted while posting ");
                sb2.append(valueOf2);
                Log.w("ImageManager", sb2.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class d implements Runnable {
        private final com.google.android.gms.common.images.b o0;

        public d(com.google.android.gms.common.images.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.google.android.gms.common.internal.d.a("LoadImageRunnable must be executed on the main thread");
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.f.get(this.o0);
            if (imageReceiver != null) {
                ImageManager.this.f.remove(this.o0);
                imageReceiver.b(this.o0);
            }
            com.google.android.gms.common.images.b bVar = this.o0;
            com.google.android.gms.common.images.c cVar = bVar.f5962a;
            if (cVar.f5966a == null) {
                bVar.a(ImageManager.this.f5956a, ImageManager.this.e, true);
                return;
            }
            Bitmap a2 = ImageManager.this.a(cVar);
            if (a2 != null) {
                this.o0.a(ImageManager.this.f5956a, a2, true);
                return;
            }
            Long l = (Long) ImageManager.this.h.get(cVar.f5966a);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                    this.o0.a(ImageManager.this.f5956a, ImageManager.this.e, true);
                    return;
                }
                ImageManager.this.h.remove(cVar.f5966a);
            }
            this.o0.a(ImageManager.this.f5956a, ImageManager.this.e);
            ImageReceiver imageReceiver2 = (ImageReceiver) ImageManager.this.g.get(cVar.f5966a);
            if (imageReceiver2 == null) {
                imageReceiver2 = new ImageReceiver(cVar.f5966a);
                ImageManager.this.g.put(cVar.f5966a, imageReceiver2);
            }
            imageReceiver2.a(this.o0);
            if (!(this.o0 instanceof com.google.android.gms.common.images.e)) {
                ImageManager.this.f.put(this.o0, imageReceiver2);
            }
            synchronized (ImageManager.i) {
                if (!ImageManager.j.contains(cVar.f5966a)) {
                    ImageManager.j.add(cVar.f5966a);
                    imageReceiver2.a();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    private final class e implements Runnable {
        private final Uri o0;
        private final Bitmap p0;
        private final CountDownLatch q0;
        private boolean r0;

        public e(Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
            this.o0 = uri;
            this.p0 = bitmap;
            this.r0 = z;
            this.q0 = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.google.android.gms.common.internal.d.a("OnBitmapLoadedRunnable must be executed in the main thread");
            boolean z = this.p0 != null;
            if (ImageManager.this.f5959d != null) {
                if (this.r0) {
                    ImageManager.this.f5959d.b();
                    System.gc();
                    this.r0 = false;
                    ImageManager.this.f5957b.post(this);
                    return;
                } else if (z) {
                    ImageManager.this.f5959d.a(new com.google.android.gms.common.images.c(this.o0), this.p0);
                }
            }
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.g.remove(this.o0);
            if (imageReceiver != null) {
                ArrayList arrayList = imageReceiver.p0;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    com.google.android.gms.common.images.b bVar = (com.google.android.gms.common.images.b) arrayList.get(i);
                    if (z) {
                        bVar.a(ImageManager.this.f5956a, this.p0, false);
                    } else {
                        ImageManager.this.h.put(this.o0, Long.valueOf(SystemClock.elapsedRealtime()));
                        bVar.a(ImageManager.this.f5956a, ImageManager.this.e, false);
                    }
                    if (!(bVar instanceof com.google.android.gms.common.images.e)) {
                        ImageManager.this.f.remove(bVar);
                    }
                }
            }
            this.q0.countDown();
            synchronized (ImageManager.i) {
                ImageManager.j.remove(this.o0);
            }
        }
    }

    private ImageManager(Context context, boolean z) {
        this.f5956a = context.getApplicationContext();
    }

    public static ImageManager a(Context context) {
        if (k == null) {
            k = new ImageManager(context, false);
        }
        return k;
    }

    @KeepName
    /* loaded from: classes.dex */
    private final class ImageReceiver extends ResultReceiver {
        private final Uri o0;
        private final ArrayList<com.google.android.gms.common.images.b> p0 = new ArrayList<>();

        ImageReceiver(Uri uri) {
            super(new o(Looper.getMainLooper()));
            this.o0 = uri;
        }

        public final void a(com.google.android.gms.common.images.b bVar) {
            com.google.android.gms.common.internal.d.a("ImageReceiver.addImageRequest() must be called in the main thread");
            this.p0.add(bVar);
        }

        public final void b(com.google.android.gms.common.images.b bVar) {
            com.google.android.gms.common.internal.d.a("ImageReceiver.removeImageRequest() must be called in the main thread");
            this.p0.remove(bVar);
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) {
            ImageManager.this.f5958c.execute(new c(this.o0, (ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor")));
        }

        public final void a() {
            Intent intent = new Intent(h.f6008c);
            intent.putExtra(h.f6009d, this.o0);
            intent.putExtra(h.e, this);
            intent.putExtra(h.f, 3);
            ImageManager.this.f5956a.sendBroadcast(intent);
        }
    }

    public final void a(ImageView imageView, Uri uri) {
        a(new com.google.android.gms.common.images.d(imageView, uri));
    }

    public final void a(ImageView imageView, int i2) {
        a(new com.google.android.gms.common.images.d(imageView, i2));
    }

    public final void a(ImageView imageView, Uri uri, int i2) {
        com.google.android.gms.common.images.d dVar = new com.google.android.gms.common.images.d(imageView, uri);
        dVar.f5964c = i2;
        a(dVar);
    }

    public final void a(a aVar, Uri uri) {
        a(new com.google.android.gms.common.images.e(aVar, uri));
    }

    public final void a(a aVar, Uri uri, int i2) {
        com.google.android.gms.common.images.e eVar = new com.google.android.gms.common.images.e(aVar, uri);
        eVar.f5964c = i2;
        a(eVar);
    }

    private final void a(com.google.android.gms.common.images.b bVar) {
        com.google.android.gms.common.internal.d.a("ImageManager.loadImage() must be called in the main thread");
        new d(bVar).run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap a(com.google.android.gms.common.images.c cVar) {
        b bVar = this.f5959d;
        if (bVar == null) {
            return null;
        }
        return bVar.b((b) cVar);
    }
}
