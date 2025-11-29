package com.yalantis.ucrop.p338b;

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
import com.yalantis.ucrop.model.CropParameters;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.p337a.BitmapCropCallback;
import com.yalantis.ucrop.p339c.BitmapLoadUtils;
import com.yalantis.ucrop.p339c.C6952e;
import com.yalantis.ucrop.p339c.C6953f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* renamed from: com.yalantis.ucrop.b.a */
/* loaded from: classes2.dex */
public class BitmapCropTask extends AsyncTask<Void, Void, Throwable> {

    /* renamed from: a */
    private static final String f34984a = "BitmapCropTask";

    /* renamed from: b */
    private final WeakReference<Context> f34985b;

    /* renamed from: c */
    private Bitmap f34986c;

    /* renamed from: d */
    private final RectF f34987d;

    /* renamed from: e */
    private final RectF f34988e;

    /* renamed from: f */
    private float f34989f;

    /* renamed from: g */
    private float f34990g;

    /* renamed from: h */
    private final int f34991h;

    /* renamed from: i */
    private final int f34992i;

    /* renamed from: j */
    private final Bitmap.CompressFormat f34993j;

    /* renamed from: k */
    private final int f34994k;

    /* renamed from: l */
    private final String f34995l;

    /* renamed from: m */
    private final String f34996m;

    /* renamed from: n */
    private final ExifInfo f34997n;

    /* renamed from: o */
    private final BitmapCropCallback f34998o;

    /* renamed from: p */
    private int f34999p;

    /* renamed from: q */
    private int f35000q;

    /* renamed from: r */
    private int f35001r;

    /* renamed from: s */
    private int f35002s;

    public BitmapCropTask(@NonNull Context context, @Nullable Bitmap bitmap, @NonNull ImageState cVar, @NonNull CropParameters aVar, @Nullable BitmapCropCallback aVar2) {
        this.f34985b = new WeakReference<>(context);
        this.f34986c = bitmap;
        this.f34987d = cVar.m4098a();
        this.f34988e = cVar.m4097b();
        this.f34989f = cVar.m4096c();
        this.f34990g = cVar.m4095d();
        this.f34991h = aVar.m4111a();
        this.f34992i = aVar.m4110b();
        this.f34993j = aVar.m4109c();
        this.f34994k = aVar.m4108d();
        this.f34995l = aVar.m4107e();
        this.f34996m = aVar.m4106f();
        this.f34997n = aVar.m4105g();
        this.f34998o = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.f34986c;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.f34988e.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            m4207a();
            this.f34986c = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* renamed from: a */
    private boolean m4207a() throws IOException {
        Bitmap bitmap;
        if (this.f34991h > 0 && this.f34992i > 0) {
            float width = this.f34987d.width() / this.f34989f;
            float height = this.f34987d.height() / this.f34989f;
            if (width > this.f34991h || height > this.f34992i) {
                float min = Math.min(this.f34991h / width, this.f34992i / height);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f34986c, Math.round(bitmap.getWidth() * min), Math.round(this.f34986c.getHeight() * min), false);
                Bitmap bitmap2 = this.f34986c;
                if (bitmap2 != createScaledBitmap) {
                    bitmap2.recycle();
                }
                this.f34986c = createScaledBitmap;
                this.f34989f /= min;
            }
        }
        if (this.f34990g != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f34990g, this.f34986c.getWidth() / 2, this.f34986c.getHeight() / 2);
            Bitmap bitmap3 = this.f34986c;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.f34986c.getHeight(), matrix, true);
            Bitmap bitmap4 = this.f34986c;
            if (bitmap4 != createBitmap) {
                bitmap4.recycle();
            }
            this.f34986c = createBitmap;
        }
        this.f35001r = Math.round((this.f34987d.left - this.f34988e.left) / this.f34989f);
        this.f35002s = Math.round((this.f34987d.top - this.f34988e.top) / this.f34989f);
        this.f34999p = Math.round(this.f34987d.width() / this.f34989f);
        this.f35000q = Math.round(this.f34987d.height() / this.f34989f);
        boolean a = m4202a(this.f34999p, this.f35000q);
        Log.i(f34984a, "Should crop: " + a);
        if (a) {
            ExifInterface exifInterface = new ExifInterface(this.f34995l);
            m4198a(Bitmap.createBitmap(this.f34986c, this.f35001r, this.f35002s, this.f34999p, this.f35000q));
            if (!this.f34993j.equals(Bitmap.CompressFormat.JPEG)) {
                return true;
            }
            C6953f.m4137a(exifInterface, this.f34999p, this.f35000q, this.f34996m);
            return true;
        }
        C6952e.m4144a(this.f34995l, this.f34996m);
        return false;
    }

    /* renamed from: a */
    private void m4198a(@NonNull Bitmap bitmap) throws FileNotFoundException {
        Context context = this.f34985b.get();
        if (context != null) {
            OutputStream outputStream = null;
            try {
                outputStream = context.getContentResolver().openOutputStream(Uri.fromFile(new File(this.f34996m)));
                bitmap.compress(this.f34993j, this.f34994k, outputStream);
                bitmap.recycle();
            } finally {
                BitmapLoadUtils.m4157a(outputStream);
            }
        }
    }

    /* renamed from: a */
    private boolean m4202a(int i, int i2) {
        int round = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.f34991h > 0 && this.f34992i > 0) {
            return true;
        }
        float f = round;
        return Math.abs(this.f34987d.left - this.f34988e.left) > f || Math.abs(this.f34987d.top - this.f34988e.top) > f || Math.abs(this.f34987d.bottom - this.f34988e.bottom) > f || Math.abs(this.f34987d.right - this.f34988e.right) > f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(@Nullable Throwable th) {
        BitmapCropCallback aVar = this.f34998o;
        if (aVar == null) {
            return;
        }
        if (th == null) {
            this.f34998o.mo4229a(Uri.fromFile(new File(this.f34996m)), this.f35001r, this.f35002s, this.f34999p, this.f35000q);
            return;
        }
        aVar.mo4228a(th);
    }
}
