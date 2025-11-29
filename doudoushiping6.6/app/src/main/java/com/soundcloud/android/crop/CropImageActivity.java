package com.soundcloud.android.crop;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.opengl.GLES10;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.soundcloud.android.crop.AbstractActivityC11800e;
import com.soundcloud.android.crop.C11794b;
import com.soundcloud.android.crop.ImageViewTouchBase;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes5.dex */
public class CropImageActivity extends AbstractActivityC11800e {

    /* renamed from: a */
    private static final int f39960a = 2048;

    /* renamed from: b */
    private static final int f39961b = 4096;

    /* renamed from: c */
    private final Handler f39962c = new Handler();

    /* renamed from: d */
    private int f39963d;

    /* renamed from: e */
    private int f39964e;

    /* renamed from: f */
    private int f39965f;

    /* renamed from: g */
    private int f39966g;

    /* renamed from: h */
    private int f39967h;

    /* renamed from: i */
    private Uri f39968i;

    /* renamed from: j */
    private Uri f39969j;

    /* renamed from: k */
    private boolean f39970k;

    /* renamed from: l */
    private int f39971l;

    /* renamed from: m */
    private C11803f f39972m;

    /* renamed from: n */
    private CropImageView f39973n;

    /* renamed from: o */
    private HighlightView f39974o;

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onSearchRequested() {
        return false;
    }

    @Override // com.soundcloud.android.crop.AbstractActivityC11800e
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo32785a(AbstractActivityC11800e.AbstractC11802b bVar) {
        super.mo32785a(bVar);
    }

    @Override // com.soundcloud.android.crop.AbstractActivityC11800e
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo32784b(AbstractActivityC11800e.AbstractC11802b bVar) {
        super.mo32784b(bVar);
    }

    @Override // com.soundcloud.android.crop.AbstractActivityC11800e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m32878b();
        m32874c();
        m32872d();
        if (this.f39972m == null) {
            finish();
        } else {
            m32866g();
        }
    }

    @TargetApi(19)
    /* renamed from: b */
    private void m32878b() {
        requestWindowFeature(1);
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().clearFlags(67108864);
        }
    }

    /* renamed from: c */
    private void m32874c() {
        setContentView(C11789R.C11792layout.crop__activity_crop);
        this.f39973n = (CropImageView) findViewById(C11789R.C11791id.crop_image);
        CropImageView cropImageView = this.f39973n;
        cropImageView.f39989c = this;
        cropImageView.setRecycler(new ImageViewTouchBase.AbstractC11788a() { // from class: com.soundcloud.android.crop.CropImageActivity.1
            @Override // com.soundcloud.android.crop.ImageViewTouchBase.AbstractC11788a
            /* renamed from: a */
            public void mo32818a(Bitmap bitmap) {
                bitmap.recycle();
                System.gc();
            }
        });
        findViewById(C11789R.C11791id.btn_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.soundcloud.android.crop.CropImageActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CropImageActivity.this.setResult(0);
                CropImageActivity.this.finish();
            }
        });
        findViewById(C11789R.C11791id.btn_done).setOnClickListener(new View.OnClickListener() { // from class: com.soundcloud.android.crop.CropImageActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CropImageActivity.this.m32864h();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context, com.soundcloud.android.crop.CropImageActivity] */
    /* renamed from: d */
    private void m32872d() {
        Throwable th;
        InputStream inputStream;
        IOException e;
        OutOfMemoryError e2;
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.f39963d = extras.getInt(C11794b.AbstractC11795a.f40055a);
            this.f39964e = extras.getInt(C11794b.AbstractC11795a.f40056b);
            this.f39965f = extras.getInt(C11794b.AbstractC11795a.f40057c);
            this.f39966g = extras.getInt(C11794b.AbstractC11795a.f40058d);
            this.f39969j = (Uri) extras.getParcelable("output");
        }
        this.f39968i = intent.getData();
        if (this.f39968i != null) {
            ContentResolver contentResolver = getContentResolver();
            ?? r1 = this.f39968i;
            this.f39967h = C11796c.m32792a(C11796c.m32795a(this, contentResolver, r1));
            try {
                try {
                    this.f39971l = m32883a(this.f39968i);
                    inputStream = getContentResolver().openInputStream(this.f39968i);
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inSampleSize = this.f39971l;
                        this.f39972m = new C11803f(BitmapFactory.decodeStream(inputStream, null, options), this.f39967h);
                        r1 = inputStream;
                    } catch (IOException e3) {
                        e = e3;
                        C11799d.m32786a("Error reading image: " + e.getMessage(), e);
                        m32879a(e);
                        r1 = inputStream;
                        C11796c.m32793a((Closeable) r1);
                    } catch (OutOfMemoryError e4) {
                        e2 = e4;
                        C11799d.m32786a("OOM reading image: " + e2.getMessage(), e2);
                        m32879a(e2);
                        r1 = inputStream;
                        C11796c.m32793a((Closeable) r1);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C11796c.m32793a((Closeable) r1);
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                inputStream = null;
            } catch (OutOfMemoryError e6) {
                e2 = e6;
                inputStream = null;
            } catch (Throwable th3) {
                th = th3;
                r1 = 0;
                C11796c.m32793a((Closeable) r1);
                throw th;
            }
            C11796c.m32793a((Closeable) r1);
        }
    }

    /* renamed from: a */
    private int m32883a(Uri uri) throws IOException {
        Throwable th;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        InputStream inputStream = null;
        try {
            InputStream openInputStream = getContentResolver().openInputStream(uri);
            try {
                BitmapFactory.decodeStream(openInputStream, null, options);
                C11796c.m32793a(openInputStream);
                int e = m32870e();
                while (true) {
                    if (options.outHeight / i <= e && options.outWidth / i <= e) {
                        return i;
                    }
                    i <<= 1;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = openInputStream;
                C11796c.m32793a(inputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: e */
    private int m32870e() {
        int f = m32868f();
        if (f == 0) {
            return 2048;
        }
        return Math.min(f, 4096);
    }

    /* renamed from: f */
    private int m32868f() {
        int[] iArr = new int[1];
        GLES10.glGetIntegerv(3379, iArr, 0);
        return iArr[0];
    }

    /* renamed from: g */
    private void m32866g() {
        if (!isFinishing()) {
            this.f39973n.setImageRotateBitmapResetBase(this.f39972m, true);
            C11796c.m32794a(this, null, getResources().getString(C11789R.string.crop__wait), new Runnable() { // from class: com.soundcloud.android.crop.CropImageActivity.4
                @Override // java.lang.Runnable
                public void run() {
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    CropImageActivity.this.f39962c.post(new Runnable() { // from class: com.soundcloud.android.crop.CropImageActivity.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (CropImageActivity.this.f39973n.getScale() == 1.0f) {
                                CropImageActivity.this.f39973n.m32821d();
                            }
                            countDownLatch.countDown();
                        }
                    });
                    try {
                        countDownLatch.await();
                        new C11784a().m32862a();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }, this.f39962c);
        }
    }

    /* renamed from: com.soundcloud.android.crop.CropImageActivity$a */
    /* loaded from: classes5.dex */
    private class C11784a {
        private C11784a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m32860b() {
            int i;
            if (CropImageActivity.this.f39972m != null) {
                HighlightView highlightView = new HighlightView(CropImageActivity.this.f39973n);
                int f = CropImageActivity.this.f39972m.m32772f();
                int e = CropImageActivity.this.f39972m.m32773e();
                boolean z = false;
                Rect rect = new Rect(0, 0, f, e);
                int min = (Math.min(f, e) * 4) / 5;
                if (CropImageActivity.this.f39963d == 0 || CropImageActivity.this.f39964e == 0) {
                    i = min;
                } else if (CropImageActivity.this.f39963d > CropImageActivity.this.f39964e) {
                    i = (CropImageActivity.this.f39964e * min) / CropImageActivity.this.f39963d;
                } else {
                    min = (CropImageActivity.this.f39963d * min) / CropImageActivity.this.f39964e;
                    i = min;
                }
                int i2 = (f - min) / 2;
                int i3 = (e - i) / 2;
                RectF rectF = new RectF(i2, i3, i2 + min, i3 + i);
                Matrix unrotatedMatrix = CropImageActivity.this.f39973n.getUnrotatedMatrix();
                if (!(CropImageActivity.this.f39963d == 0 || CropImageActivity.this.f39964e == 0)) {
                    z = true;
                }
                highlightView.m32850a(unrotatedMatrix, rect, rectF, z);
                CropImageActivity.this.f39973n.m32859a(highlightView);
            }
        }

        /* renamed from: a */
        public void m32862a() {
            CropImageActivity.this.f39962c.post(new Runnable() { // from class: com.soundcloud.android.crop.CropImageActivity.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C11784a.this.m32860b();
                    CropImageActivity.this.f39973n.invalidate();
                    if (CropImageActivity.this.f39973n.f39987a.size() == 1) {
                        CropImageActivity.this.f39974o = CropImageActivity.this.f39973n.f39987a.get(0);
                        CropImageActivity.this.f39974o.m32848a(true);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m32864h() {
        int i;
        HighlightView highlightView = this.f39974o;
        if (highlightView != null && !this.f39970k) {
            this.f39970k = true;
            Rect a = highlightView.m32855a(this.f39971l);
            int width = a.width();
            int height = a.height();
            int i2 = this.f39965f;
            if (i2 > 0 && (i = this.f39966g) > 0 && (width > i2 || height > i)) {
                float f = width / height;
                int i3 = this.f39965f;
                int i4 = this.f39966g;
                if (i3 / i4 > f) {
                    width = (int) ((i4 * f) + 0.5f);
                    height = i4;
                } else {
                    height = (int) ((i3 / f) + 0.5f);
                    width = i3;
                }
            }
            try {
                Bitmap a2 = m32884a(a, width, height);
                if (a2 != null) {
                    this.f39973n.setImageRotateBitmapResetBase(new C11803f(a2, this.f39967h), true);
                    this.f39973n.m32821d();
                    this.f39973n.f39987a.clear();
                }
                m32885a(a2);
            } catch (IllegalArgumentException e) {
                m32879a(e);
                finish();
            }
        }
    }

    /* renamed from: a */
    private void m32885a(final Bitmap bitmap) {
        if (bitmap != null) {
            C11796c.m32794a(this, null, getResources().getString(C11789R.string.crop__saving), new Runnable() { // from class: com.soundcloud.android.crop.CropImageActivity.5
                @Override // java.lang.Runnable
                public void run() {
                    CropImageActivity.this.m32877b(bitmap);
                }
            }, this.f39962c);
        } else {
            finish();
        }
    }

    /* renamed from: a */
    private Bitmap m32884a(Rect rect, int i, int i2) {
        InputStream inputStream;
        Throwable th;
        Bitmap bitmap;
        IOException e;
        OutOfMemoryError e2;
        Rect rect2;
        m32863i();
        InputStream inputStream2 = null;
        try {
            try {
                inputStream = getContentResolver().openInputStream(this.f39968i);
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
            }
            try {
                BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(inputStream, false);
                int width = newInstance.getWidth();
                int height = newInstance.getHeight();
                if (this.f39967h != 0) {
                    Matrix matrix = new Matrix();
                    matrix.setRotate(-this.f39967h);
                    RectF rectF = new RectF();
                    matrix.mapRect(rectF, new RectF(rect));
                    float f = 0.0f;
                    float f2 = rectF.left < 0.0f ? width : 0.0f;
                    if (rectF.top < 0.0f) {
                        f = height;
                    }
                    rectF.offset(f2, f);
                    rect2 = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                } else {
                    rect2 = rect;
                }
                try {
                    Bitmap decodeRegion = newInstance.decodeRegion(rect2, new BitmapFactory.Options());
                    if (rect2.width() > i || rect2.height() > i2) {
                        Matrix matrix2 = new Matrix();
                        matrix2.postScale(i / rect2.width(), i2 / rect2.height());
                        decodeRegion = Bitmap.createBitmap(decodeRegion, 0, 0, decodeRegion.getWidth(), decodeRegion.getHeight(), matrix2, true);
                    }
                    C11796c.m32793a(inputStream);
                    return decodeRegion;
                } catch (IllegalArgumentException e3) {
                    throw new IllegalArgumentException("Rectangle " + rect2 + " is outside of the image (" + width + C16737c.f52602r + height + C16737c.f52602r + this.f39967h + ")", e3);
                }
            } catch (IOException e4) {
                e = e4;
                bitmap = null;
                inputStream2 = inputStream;
                C11799d.m32786a("Error cropping image: " + e.getMessage(), e);
                m32879a(e);
                C11796c.m32793a(inputStream2);
                return bitmap;
            } catch (OutOfMemoryError e5) {
                e2 = e5;
                bitmap = null;
                inputStream2 = inputStream;
                C11799d.m32786a("OOM cropping image: " + e2.getMessage(), e2);
                m32879a(e2);
                C11796c.m32793a(inputStream2);
                return bitmap;
            } catch (Throwable th3) {
                th = th3;
                C11796c.m32793a(inputStream);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            bitmap = null;
        } catch (OutOfMemoryError e7) {
            e2 = e7;
            bitmap = null;
        }
    }

    /* renamed from: i */
    private void m32863i() {
        this.f39973n.mo32823c();
        C11803f fVar = this.f39972m;
        if (fVar != null) {
            fVar.m32771g();
        }
        System.gc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m32877b(final Bitmap bitmap) {
        if (this.f39969j != null) {
            OutputStream outputStream = null;
            try {
                try {
                    outputStream = getContentResolver().openOutputStream(this.f39969j);
                    if (outputStream != null) {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, outputStream);
                    }
                } catch (IOException e) {
                    m32879a(e);
                    C11799d.m32786a("Cannot open file: " + this.f39969j, e);
                }
                C11796c.m32791a(C11796c.m32795a(this, getContentResolver(), this.f39968i), C11796c.m32795a(this, getContentResolver(), this.f39969j));
                m32876b(this.f39969j);
            } finally {
                C11796c.m32793a(outputStream);
            }
        }
        this.f39962c.post(new Runnable() { // from class: com.soundcloud.android.crop.CropImageActivity.6
            @Override // java.lang.Runnable
            public void run() {
                CropImageActivity.this.f39973n.mo32823c();
                bitmap.recycle();
            }
        });
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.soundcloud.android.crop.AbstractActivityC11800e, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C11803f fVar = this.f39972m;
        if (fVar != null) {
            fVar.m32771g();
        }
    }

    /* renamed from: a */
    public boolean m32886a() {
        return this.f39970k;
    }

    /* renamed from: b */
    private void m32876b(Uri uri) {
        setResult(-1, new Intent().putExtra("output", uri));
    }

    /* renamed from: a */
    private void m32879a(Throwable th) {
        setResult(404, new Intent().putExtra("error", th));
    }
}
