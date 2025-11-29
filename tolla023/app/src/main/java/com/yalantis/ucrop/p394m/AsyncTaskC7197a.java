package com.yalantis.ucrop.p394m;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import com.yalantis.ucrop.p392k.AbstractC7188a;
import com.yalantis.ucrop.p393l.C7194b;
import com.yalantis.ucrop.p393l.C7195c;
import com.yalantis.ucrop.p393l.C7196d;
import com.yalantis.ucrop.p395n.C7200a;
import com.yalantis.ucrop.p395n.C7204e;
import com.yalantis.ucrop.p395n.C7205f;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* renamed from: com.yalantis.ucrop.m.a */
/* loaded from: classes2.dex */
public class AsyncTaskC7197a extends AsyncTask<Void, Void, Throwable> {

    /* renamed from: a */
    private final WeakReference<Context> f29246a;

    /* renamed from: b */
    private Bitmap f29247b;

    /* renamed from: c */
    private final RectF f29248c;

    /* renamed from: d */
    private final RectF f29249d;

    /* renamed from: e */
    private float f29250e;

    /* renamed from: f */
    private float f29251f;

    /* renamed from: g */
    private final int f29252g;

    /* renamed from: h */
    private final int f29253h;

    /* renamed from: i */
    private final Bitmap.CompressFormat f29254i;

    /* renamed from: j */
    private final int f29255j;

    /* renamed from: k */
    private final String f29256k;

    /* renamed from: l */
    private final String f29257l;

    /* renamed from: m */
    private final C7195c f29258m;

    /* renamed from: n */
    private final AbstractC7188a f29259n;

    /* renamed from: o */
    private int f29260o;

    /* renamed from: p */
    private int f29261p;

    /* renamed from: q */
    private int f29262q;

    /* renamed from: r */
    private int f29263r;

    public AsyncTaskC7197a(Context context, Bitmap bitmap, C7196d c7196d, C7194b c7194b, AbstractC7188a abstractC7188a) {
        this.f29246a = new WeakReference<>(context);
        this.f29247b = bitmap;
        this.f29248c = c7196d.m2827a();
        this.f29249d = c7196d.m2825c();
        this.f29250e = c7196d.m2824d();
        this.f29251f = c7196d.m2826b();
        this.f29252g = c7194b.m2829f();
        this.f29253h = c7194b.m2828g();
        this.f29254i = c7194b.m2834a();
        this.f29255j = c7194b.m2833b();
        this.f29256k = c7194b.m2831d();
        this.f29257l = c7194b.m2830e();
        this.f29258m = c7194b.m2832c();
        this.f29259n = abstractC7188a;
    }

    /* renamed from: a */
    private boolean m2823a() {
        Bitmap bitmap;
        if (this.f29252g > 0 && this.f29253h > 0) {
            float width = this.f29248c.width() / this.f29250e;
            float height = this.f29248c.height() / this.f29250e;
            int i = this.f29252g;
            if (width > i || height > this.f29253h) {
                float min = Math.min(i / width, this.f29253h / height);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f29247b, Math.round(bitmap.getWidth() * min), Math.round(this.f29247b.getHeight() * min), false);
                Bitmap bitmap2 = this.f29247b;
                if (bitmap2 != createScaledBitmap) {
                    bitmap2.recycle();
                }
                this.f29247b = createScaledBitmap;
                this.f29250e /= min;
            }
        }
        if (this.f29251f != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f29251f, this.f29247b.getWidth() / 2, this.f29247b.getHeight() / 2);
            Bitmap bitmap3 = this.f29247b;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.f29247b.getHeight(), matrix, true);
            Bitmap bitmap4 = this.f29247b;
            if (bitmap4 != createBitmap) {
                bitmap4.recycle();
            }
            this.f29247b = createBitmap;
        }
        this.f29262q = Math.round((this.f29248c.left - this.f29249d.left) / this.f29250e);
        this.f29263r = Math.round((this.f29248c.top - this.f29249d.top) / this.f29250e);
        this.f29260o = Math.round(this.f29248c.width() / this.f29250e);
        int round = Math.round(this.f29248c.height() / this.f29250e);
        this.f29261p = round;
        boolean m2819e = m2819e(this.f29260o, round);
        Log.i("BitmapCropTask", "Should crop: " + m2819e);
        if (!m2819e) {
            C7204e.m2797a(this.f29256k, this.f29257l);
            return false;
        }
        ExifInterface exifInterface = new ExifInterface(this.f29256k);
        m2820d(Bitmap.createBitmap(this.f29247b, this.f29262q, this.f29263r, this.f29260o, this.f29261p));
        if (!this.f29254i.equals(Bitmap.CompressFormat.JPEG)) {
            return true;
        }
        C7205f.m2789b(exifInterface, this.f29260o, this.f29261p, this.f29257l);
        return true;
    }

    /* renamed from: d */
    private void m2820d(Bitmap bitmap) {
        Context context = this.f29246a.get();
        if (context == null) {
            return;
        }
        OutputStream outputStream = null;
        try {
            outputStream = context.getContentResolver().openOutputStream(Uri.fromFile(new File(this.f29257l)));
            bitmap.compress(this.f29254i, this.f29255j, outputStream);
            bitmap.recycle();
        } finally {
            C7200a.m2810c(outputStream);
        }
    }

    /* renamed from: e */
    private boolean m2819e(int i, int i2) {
        int round = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.f29252g <= 0 || this.f29253h <= 0) {
            float f = round;
            return Math.abs(this.f29248c.left - this.f29249d.left) > f || Math.abs(this.f29248c.top - this.f29249d.top) > f || Math.abs(this.f29248c.bottom - this.f29249d.bottom) > f || Math.abs(this.f29248c.right - this.f29249d.right) > f;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.f29247b;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.f29249d.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            m2823a();
            this.f29247b = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(Throwable th) {
        AbstractC7188a abstractC7188a = this.f29259n;
        if (abstractC7188a != null) {
            if (th != null) {
                abstractC7188a.mo2840b(th);
                return;
            }
            this.f29259n.mo2841a(Uri.fromFile(new File(this.f29257l)), this.f29262q, this.f29263r, this.f29260o, this.f29261p);
        }
    }
}
