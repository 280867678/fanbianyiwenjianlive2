package com.yalantis.ucrop.p390m;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import com.yalantis.ucrop.p388k.AbstractC6819a;
import com.yalantis.ucrop.p389l.C6825b;
import com.yalantis.ucrop.p389l.C6826c;
import com.yalantis.ucrop.p389l.C6827d;
import com.yalantis.ucrop.p391n.C6831a;
import com.yalantis.ucrop.p391n.C6835e;
import com.yalantis.ucrop.p391n.C6836f;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* renamed from: com.yalantis.ucrop.m.a */
/* loaded from: classes.dex */
public class AsyncTaskC6828a extends AsyncTask<Void, Void, Throwable> {

    /* renamed from: a */
    private final WeakReference<Context> f25639a;

    /* renamed from: b */
    private Bitmap f25640b;

    /* renamed from: c */
    private final RectF f25641c;

    /* renamed from: d */
    private final RectF f25642d;

    /* renamed from: e */
    private float f25643e;

    /* renamed from: f */
    private float f25644f;

    /* renamed from: g */
    private final int f25645g;

    /* renamed from: h */
    private final int f25646h;

    /* renamed from: i */
    private final Bitmap.CompressFormat f25647i;

    /* renamed from: j */
    private final int f25648j;

    /* renamed from: k */
    private final String f25649k;

    /* renamed from: l */
    private final String f25650l;

    /* renamed from: m */
    private final C6826c f25651m;

    /* renamed from: n */
    private final AbstractC6819a f25652n;

    /* renamed from: o */
    private int f25653o;

    /* renamed from: p */
    private int f25654p;

    /* renamed from: q */
    private int f25655q;

    /* renamed from: r */
    private int f25656r;

    public AsyncTaskC6828a(Context context, Bitmap bitmap, C6827d c6827d, C6825b c6825b, AbstractC6819a abstractC6819a) {
        this.f25639a = new WeakReference<>(context);
        this.f25640b = bitmap;
        this.f25641c = c6827d.mo24375a();
        this.f25642d = c6827d.mo24377c();
        this.f25643e = c6827d.mo24378d();
        this.f25644f = c6827d.mo24376b();
        this.f25645g = c6825b.mo24371f();
        this.f25646h = c6825b.mo24372g();
        this.f25647i = c6825b.mo24366a();
        this.f25648j = c6825b.mo24367b();
        this.f25649k = c6825b.mo24369d();
        this.f25650l = c6825b.mo24370e();
        this.f25651m = c6825b.mo24368c();
        this.f25652n = abstractC6819a;
    }

    /* renamed from: a */
    private boolean m29649a() {
        Bitmap bitmap;
        if (this.f25645g > 0 && this.f25646h > 0) {
            float width = this.f25641c.width() / this.f25643e;
            float height = this.f25641c.height() / this.f25643e;
            int i = this.f25645g;
            if (width > i || height > this.f25646h) {
                float min = Math.min(i / width, this.f25646h / height);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(this.f25640b, Math.round(bitmap.getWidth() * min), Math.round(this.f25640b.getHeight() * min), false);
                Bitmap bitmap2 = this.f25640b;
                if (bitmap2 != createScaledBitmap) {
                    bitmap2.recycle();
                }
                this.f25640b = createScaledBitmap;
                this.f25643e /= min;
            }
        }
        if (this.f25644f != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f25644f, this.f25640b.getWidth() / 2, this.f25640b.getHeight() / 2);
            Bitmap bitmap3 = this.f25640b;
            Bitmap createBitmap = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.f25640b.getHeight(), matrix, true);
            Bitmap bitmap4 = this.f25640b;
            if (bitmap4 != createBitmap) {
                bitmap4.recycle();
            }
            this.f25640b = createBitmap;
        }
        this.f25655q = Math.round((this.f25641c.left - this.f25642d.left) / this.f25643e);
        this.f25656r = Math.round((this.f25641c.top - this.f25642d.top) / this.f25643e);
        this.f25653o = Math.round(this.f25641c.width() / this.f25643e);
        int round = Math.round(this.f25641c.height() / this.f25643e);
        this.f25654p = round;
        boolean m29651e = m29651e(this.f25653o, round);
        Log.i("BitmapCropTask", "Should crop: " + m29651e);
        if (!m29651e) {
            C6835e.m29675a(this.f25649k, this.f25650l);
            return false;
        }
        ExifInterface exifInterface = new ExifInterface(this.f25649k);
        m29650d(Bitmap.createBitmap(this.f25640b, this.f25655q, this.f25656r, this.f25653o, this.f25654p));
        if (!this.f25647i.equals(Bitmap.CompressFormat.JPEG)) {
            return true;
        }
        C6836f.m29683b(exifInterface, this.f25653o, this.f25654p, this.f25650l);
        return true;
    }

    /* renamed from: d */
    private void m29650d(Bitmap bitmap) {
        Context context = this.f25639a.get();
        if (context == null) {
            return;
        }
        OutputStream outputStream = null;
        try {
            outputStream = context.getContentResolver().openOutputStream(Uri.fromFile(new File(this.f25650l)));
            bitmap.compress(this.f25647i, this.f25648j, outputStream);
            bitmap.recycle();
        } finally {
            C6831a.m29662c(outputStream);
        }
    }

    /* renamed from: e */
    private boolean m29651e(int i, int i2) {
        int round = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.f25645g <= 0 || this.f25646h <= 0) {
            float f = round;
            return Math.abs(this.f25641c.left - this.f25642d.left) > f || Math.abs(this.f25641c.top - this.f25642d.top) > f || Math.abs(this.f25641c.bottom - this.f25642d.bottom) > f || Math.abs(this.f25641c.right - this.f25642d.right) > f;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: b */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.f25640b;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.f25642d.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            m29649a();
            this.f25640b = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(Throwable th) {
        AbstractC6819a abstractC6819a = this.f25652n;
        if (abstractC6819a != null) {
            if (th != null) {
                abstractC6819a.mo24339b(th);
                return;
            }
            this.f25652n.mo24338a(Uri.fromFile(new File(this.f25650l)), this.f25655q, this.f25656r, this.f25653o, this.f25654p);
        }
    }
}
