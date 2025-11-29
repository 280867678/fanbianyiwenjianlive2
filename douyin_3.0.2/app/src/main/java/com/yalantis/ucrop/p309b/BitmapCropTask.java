package com.yalantis.ucrop.p309b;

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
import com.yalantis.ucrop.p308a.BitmapCropCallback;
import com.yalantis.ucrop.p310c.BitmapLoadUtils;
import com.yalantis.ucrop.p310c.C5882e;
import com.yalantis.ucrop.p310c.C5883f;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* renamed from: com.yalantis.ucrop.b.a */
/* loaded from: classes2.dex */
public class BitmapCropTask extends AsyncTask<Void, Void, Throwable> {

    /* renamed from: a */
    private static final String f31358a = "BitmapCropTask";

    /* renamed from: b */
    private final WeakReference<Context> f31359b;

    /* renamed from: c */
    private Bitmap f31360c;

    /* renamed from: d */
    private final RectF f31361d;

    /* renamed from: e */
    private final RectF f31362e;

    /* renamed from: f */
    private float f31363f;

    /* renamed from: g */
    private float f31364g;

    /* renamed from: h */
    private final int f31365h;

    /* renamed from: i */
    private final int f31366i;

    /* renamed from: j */
    private final Bitmap.CompressFormat f31367j;

    /* renamed from: k */
    private final int f31368k;

    /* renamed from: l */
    private final String f31369l;

    /* renamed from: m */
    private final String f31370m;

    /* renamed from: n */
    private final ExifInfo f31371n;

    /* renamed from: o */
    private final BitmapCropCallback f31372o;

    /* renamed from: p */
    private int f31373p;

    /* renamed from: q */
    private int f31374q;

    /* renamed from: r */
    private int f31375r;

    /* renamed from: s */
    private int f31376s;

    public BitmapCropTask(@NonNull Context context, @Nullable Bitmap bitmap, @NonNull ImageState cVar, @NonNull CropParameters aVar, @Nullable BitmapCropCallback aVar2) {
        this.f31359b = new WeakReference<>(context);
        this.f31360c = bitmap;
        this.f31361d = cVar.m4171a();
        this.f31362e = cVar.m4170b();
        this.f31363f = cVar.m4169c();
        this.f31364g = cVar.m4168d();
        this.f31365h = aVar.m4184a();
        this.f31366i = aVar.m4183b();
        this.f31367j = aVar.m4182c();
        this.f31368k = aVar.m4181d();
        this.f31369l = aVar.m4180e();
        this.f31370m = aVar.m4179f();
        this.f31371n = aVar.m4178g();
        this.f31372o = aVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.f31360c;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.f31362e.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            m4280a();
            this.f31360c = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* renamed from: a */
    private boolean m4280a() throws IOException {
        Bitmap bitmap;
        if (this.f31365h > 0 && this.f31366i > 0) {
            float width = this.f31361d.width() / this.f31363f;
            float height = this.f31361d.height() / this.f31363f;
            if (width > this.f31365h || height > this.f31366i) {
                float min = Math.min(this.f31365h / width, this.f31366i / height);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f31360c, Math.round(bitmap.getWidth() * min), Math.round(this.f31360c.getHeight() * min), false);
                Bitmap bitmap2 = this.f31360c;
                if (bitmap2 != createScaledBitmap) {
                    bitmap2.recycle();
                }
                this.f31360c = createScaledBitmap;
                this.f31363f /= min;
            }
        }
        if (this.f31364g != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f31364g, this.f31360c.getWidth() / 2, this.f31360c.getHeight() / 2);
            Bitmap bitmap3 = this.f31360c;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.f31360c.getHeight(), matrix, true);
            Bitmap bitmap4 = this.f31360c;
            if (bitmap4 != createBitmap) {
                bitmap4.recycle();
            }
            this.f31360c = createBitmap;
        }
        this.f31375r = Math.round((this.f31361d.left - this.f31362e.left) / this.f31363f);
        this.f31376s = Math.round((this.f31361d.top - this.f31362e.top) / this.f31363f);
        this.f31373p = Math.round(this.f31361d.width() / this.f31363f);
        this.f31374q = Math.round(this.f31361d.height() / this.f31363f);
        boolean a = m4275a(this.f31373p, this.f31374q);
        Log.i(f31358a, "Should crop: " + a);
        if (a) {
            ExifInterface exifInterface = new ExifInterface(this.f31369l);
            m4271a(Bitmap.createBitmap(this.f31360c, this.f31375r, this.f31376s, this.f31373p, this.f31374q));
            if (!this.f31367j.equals(Bitmap.CompressFormat.JPEG)) {
                return true;
            }
            C5883f.m4210a(exifInterface, this.f31373p, this.f31374q, this.f31370m);
            return true;
        }
        C5882e.m4217a(this.f31369l, this.f31370m);
        return false;
    }

    /* renamed from: a */
    private void m4271a(@NonNull Bitmap bitmap) throws FileNotFoundException {
        Context context = this.f31359b.get();
        if (context != null) {
            OutputStream outputStream = null;
            try {
                outputStream = context.getContentResolver().openOutputStream(Uri.fromFile(new File(this.f31370m)));
                bitmap.compress(this.f31367j, this.f31368k, outputStream);
                bitmap.recycle();
            } finally {
                BitmapLoadUtils.m4230a(outputStream);
            }
        }
    }

    /* renamed from: a */
    private boolean m4275a(int i, int i2) {
        int round = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.f31365h > 0 && this.f31366i > 0) {
            return true;
        }
        float f = round;
        return Math.abs(this.f31361d.left - this.f31362e.left) > f || Math.abs(this.f31361d.top - this.f31362e.top) > f || Math.abs(this.f31361d.bottom - this.f31362e.bottom) > f || Math.abs(this.f31361d.right - this.f31362e.right) > f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(@Nullable Throwable th) {
        BitmapCropCallback aVar = this.f31372o;
        if (aVar == null) {
            return;
        }
        if (th == null) {
            this.f31372o.mo4302a(Uri.fromFile(new File(this.f31370m)), this.f31375r, this.f31376s, this.f31373p, this.f31374q);
            return;
        }
        aVar.mo4301a(th);
    }
}
