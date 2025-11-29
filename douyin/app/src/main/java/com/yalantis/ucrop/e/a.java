package com.yalantis.ucrop.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.f.e;
import com.yalantis.ucrop.f.f;
import com.yalantis.ucrop.model.b;
import com.yalantis.ucrop.model.c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* compiled from: BitmapCropTask.java */
/* loaded from: classes2.dex */
public class a extends AsyncTask<Void, Void, Throwable> {
    private static final String s = "BitmapCropTask";

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f9745a;

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f9746b;

    /* renamed from: c  reason: collision with root package name */
    private final RectF f9747c;

    /* renamed from: d  reason: collision with root package name */
    private final RectF f9748d;
    private float e;
    private float f;
    private final int g;
    private final int h;
    private final Bitmap.CompressFormat i;
    private final int j;
    private final String k;
    private final String l;
    private final b m;
    private final com.yalantis.ucrop.d.a n;
    private int o;
    private int p;
    private int q;
    private int r;

    public a(@NonNull Context context, @Nullable Bitmap bitmap, @NonNull c cVar, @NonNull com.yalantis.ucrop.model.a aVar, @Nullable com.yalantis.ucrop.d.a aVar2) {
        this.f9745a = new WeakReference<>(context);
        this.f9746b = bitmap;
        this.f9747c = cVar.a();
        this.f9748d = cVar.c();
        this.e = cVar.d();
        this.f = cVar.b();
        this.g = aVar.f();
        this.h = aVar.g();
        this.i = aVar.a();
        this.j = aVar.b();
        this.k = aVar.d();
        this.l = aVar.e();
        this.m = aVar.c();
        this.n = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.f9746b;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.f9748d.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            a();
            this.f9746b = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    private boolean a() throws IOException {
        Bitmap bitmap;
        if (this.g > 0 && this.h > 0) {
            float width = this.f9747c.width() / this.e;
            float height = this.f9747c.height() / this.e;
            if (width > this.g || height > this.h) {
                float min = Math.min(this.g / width, this.h / height);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f9746b, Math.round(bitmap.getWidth() * min), Math.round(this.f9746b.getHeight() * min), false);
                Bitmap bitmap2 = this.f9746b;
                if (bitmap2 != createScaledBitmap) {
                    bitmap2.recycle();
                }
                this.f9746b = createScaledBitmap;
                this.e /= min;
            }
        }
        if (this.f != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f, this.f9746b.getWidth() / 2, this.f9746b.getHeight() / 2);
            Bitmap bitmap3 = this.f9746b;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.f9746b.getHeight(), matrix, true);
            Bitmap bitmap4 = this.f9746b;
            if (bitmap4 != createBitmap) {
                bitmap4.recycle();
            }
            this.f9746b = createBitmap;
        }
        this.q = Math.round((this.f9747c.left - this.f9748d.left) / this.e);
        this.r = Math.round((this.f9747c.top - this.f9748d.top) / this.e);
        this.o = Math.round(this.f9747c.width() / this.e);
        this.p = Math.round(this.f9747c.height() / this.e);
        boolean a2 = a(this.o, this.p);
        Log.i(s, "Should crop: " + a2);
        if (a2) {
            ExifInterface exifInterface = new ExifInterface(this.k);
            a(Bitmap.createBitmap(this.f9746b, this.q, this.r, this.o, this.p));
            if (!this.i.equals(Bitmap.CompressFormat.JPEG)) {
                return true;
            }
            f.a(exifInterface, this.o, this.p, this.l);
            return true;
        }
        e.a(this.k, this.l);
        return false;
    }

    private void a(@NonNull Bitmap bitmap) throws FileNotFoundException {
        Context context = this.f9745a.get();
        if (context != null) {
            OutputStream outputStream = null;
            try {
                outputStream = context.getContentResolver().openOutputStream(Uri.fromFile(new File(this.l)));
                bitmap.compress(this.i, this.j, outputStream);
                bitmap.recycle();
            } finally {
                com.yalantis.ucrop.f.a.a(outputStream);
            }
        }
    }

    private boolean a(int i, int i2) {
        int round = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.g > 0 && this.h > 0) {
            return true;
        }
        float f = round;
        return Math.abs(this.f9747c.left - this.f9748d.left) > f || Math.abs(this.f9747c.top - this.f9748d.top) > f || Math.abs(this.f9747c.bottom - this.f9748d.bottom) > f || Math.abs(this.f9747c.right - this.f9748d.right) > f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(@Nullable Throwable th) {
        com.yalantis.ucrop.d.a aVar = this.n;
        if (aVar == null) {
            return;
        }
        if (th == null) {
            this.n.a(Uri.fromFile(new File(this.l)), this.q, this.r, this.o, this.p);
            return;
        }
        aVar.a(th);
    }
}
