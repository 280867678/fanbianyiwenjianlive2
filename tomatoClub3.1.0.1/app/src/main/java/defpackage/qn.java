package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.tomato.ucrop.model.a;
import com.tomato.ucrop.model.c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* compiled from: BitmapCropTask.java */
/* renamed from: qn  reason: default package */
/* loaded from: classes2.dex */
public class qn extends AsyncTask<Void, Void, Throwable> {
    private final WeakReference<Context> a;
    private Bitmap b;
    private final RectF c;
    private final RectF d;
    private float e;
    private float f;
    private final int g;
    private final int h;
    private final Bitmap.CompressFormat i;
    private final int j;
    private final String k;
    private final String l;
    private final mn m;
    private int n;
    private int o;
    private int p;

    /* renamed from: q  reason: collision with root package name */
    private int f297q;

    public qn(@NonNull Context context, @Nullable Bitmap bitmap, @NonNull c cVar, @NonNull a aVar, @Nullable mn mnVar) {
        this.a = new WeakReference<>(context);
        this.b = bitmap;
        this.c = cVar.a();
        this.d = cVar.c();
        this.e = cVar.d();
        this.f = cVar.b();
        this.g = aVar.f();
        this.h = aVar.g();
        this.i = aVar.a();
        this.j = aVar.b();
        this.k = aVar.d();
        this.l = aVar.e();
        aVar.c();
        this.m = mnVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.d.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            a();
            this.b = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    private boolean a() throws IOException {
        Bitmap bitmap;
        if (this.g > 0 && this.h > 0) {
            float width = this.c.width() / this.e;
            float height = this.c.height() / this.e;
            if (width > this.g || height > this.h) {
                float min = Math.min(this.g / width, this.h / height);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.b, Math.round(bitmap.getWidth() * min), Math.round(this.b.getHeight() * min), false);
                Bitmap bitmap2 = this.b;
                if (bitmap2 != createScaledBitmap) {
                    bitmap2.recycle();
                }
                this.b = createScaledBitmap;
                this.e /= min;
            }
        }
        if (this.f != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f, this.b.getWidth() / 2, this.b.getHeight() / 2);
            Bitmap bitmap3 = this.b;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.b.getHeight(), matrix, true);
            Bitmap bitmap4 = this.b;
            if (bitmap4 != createBitmap) {
                bitmap4.recycle();
            }
            this.b = createBitmap;
        }
        this.p = Math.round((this.c.left - this.d.left) / this.e);
        this.f297q = Math.round((this.c.top - this.d.top) / this.e);
        this.n = Math.round(this.c.width() / this.e);
        this.o = Math.round(this.c.height() / this.e);
        boolean a = a(this.n, this.o);
        Log.i("BitmapCropTask", "Should crop: " + a);
        if (a) {
            ExifInterface exifInterface = new ExifInterface(this.k);
            a(Bitmap.createBitmap(this.b, this.p, this.f297q, this.n, this.o));
            if (!this.i.equals(Bitmap.CompressFormat.JPEG)) {
                return true;
            }
            xn.a(exifInterface, this.n, this.o, this.l);
            return true;
        }
        wn.a(this.k, this.l);
        return false;
    }

    private void a(@NonNull Bitmap bitmap) throws FileNotFoundException {
        Context context = this.a.get();
        if (context != null) {
            OutputStream outputStream = null;
            try {
                outputStream = context.getContentResolver().openOutputStream(Uri.fromFile(new File(this.l)));
                bitmap.compress(this.i, this.j, outputStream);
                bitmap.recycle();
            } finally {
                sn.a(outputStream);
            }
        }
    }

    private boolean a(int i, int i2) {
        int round = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.g > 0 && this.h > 0) {
            return true;
        }
        float f = round;
        return Math.abs(this.c.left - this.d.left) > f || Math.abs(this.c.top - this.d.top) > f || Math.abs(this.c.bottom - this.d.bottom) > f || Math.abs(this.c.right - this.d.right) > f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(@Nullable Throwable th) {
        mn mnVar = this.m;
        if (mnVar == null) {
            return;
        }
        if (th == null) {
            this.m.onBitmapCropped(Uri.fromFile(new File(this.l)), this.p, this.f297q, this.n, this.o);
            return;
        }
        mnVar.onCropFailure(th);
    }
}
