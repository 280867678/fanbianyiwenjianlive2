package com.one.cucumber.p292ui.mine.promote;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.AsyncTask;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.content.ContextCompat;
import com.one.cucumber.C8607R;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10634ao;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10708m;
import com.success.wtsecret.base.C11999d;
import java.io.File;

@AbstractC0213ak(m72228b = 3)
@SuppressLint({"LogNotTimber"})
/* renamed from: com.one.cucumber.ui.mine.promote.a */
/* loaded from: classes4.dex */
public class AsyncTaskC9999a extends AsyncTask<Void, Void, Exception> {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private final Context f33634a;

    /* renamed from: b */
    private final String f33635b;

    /* renamed from: c */
    private final AbstractC10000a f33636c;

    /* renamed from: d */
    private final File f33637d;

    /* renamed from: e */
    private final int f33638e;

    /* renamed from: f */
    private final int f33639f;

    /* renamed from: com.one.cucumber.ui.mine.promote.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10000a {
        /* renamed from: a */
        void mo38468a();

        /* renamed from: a */
        void mo38467a(Exception exc);
    }

    public AsyncTaskC9999a(@AbstractC0208af Context context, @AbstractC0208af File file, @AbstractC0208af String str, @AbstractC0209ag AbstractC10000a aVar) {
        this.f33634a = context;
        this.f33635b = str;
        this.f33636c = aVar;
        this.f33637d = file;
        this.f33638e = ContextCompat.getColor(this.f33634a, C8607R.color.dd_theme);
        this.f33639f = ContextCompat.getColor(this.f33634a, C8607R.color.white);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Exception doInBackground(Void... voidArr) {
        Exception e;
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        int i = 1;
        try {
            try {
                if (!C11999d.m31839a(this.f33635b)) {
                    Resources resources = this.f33634a.getResources();
                    Matrix matrix = new Matrix();
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    Bitmap decodeResource = BitmapFactory.decodeResource(resources, C8607R.C8609drawable.mine_promote_welfare);
                    bitmap = decodeResource.copy(Bitmap.Config.ARGB_8888, true);
                    try {
                        try {
                            Canvas canvas = new Canvas(bitmap);
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            C10708m.m36152a(decodeResource);
                            Bitmap decodeResource2 = BitmapFactory.decodeResource(resources, C8607R.mipmap.ic_launcher);
                            float f = width;
                            float f2 = 0.14f * f;
                            matrix.setScale(f2 / decodeResource2.getWidth(), f2 / decodeResource2.getHeight());
                            float f3 = 0.04f * f;
                            matrix.postTranslate(f3, f3);
                            canvas.drawBitmap(decodeResource2, matrix, null);
                            C10708m.m36152a(decodeResource2);
                            paint.setColor(this.f33638e);
                            float f4 = height;
                            float f5 = 0.035f * f4;
                            m38471a(f5, paint);
                            paint.setFakeBoldText(true);
                            float f6 = f2 + f3;
                            float f7 = (0.03f * f) + f6;
                            float a = C10708m.m36166a(f3, f6, paint);
                            String b = C10680c.m36314b(this.f33634a);
                            if (b == null) {
                                b = this.f33634a.getString(C8607R.string.app_name);
                            }
                            canvas.drawText(b, f7, a, paint);
                            paint.setFakeBoldText(false);
                            Bitmap decodeResource3 = BitmapFactory.decodeResource(resources, C8607R.C8609drawable.qrod);
                            float f8 = 0.32f * f;
                            matrix.reset();
                            matrix.setScale(f8 / decodeResource3.getWidth(), f8 / decodeResource3.getHeight());
                            float f9 = 0.11f * f;
                            float f10 = 0.73f * f4;
                            matrix.postTranslate(f9, f10);
                            canvas.drawBitmap(decodeResource3, matrix, null);
                            C10708m.m36152a(decodeResource3);
                            int i2 = (int) (0.8f * f8);
                            Bitmap decodeResource4 = BitmapFactory.decodeResource(resources, C8607R.mipmap.ic_launcher);
                            Bitmap a2 = C10634ao.m36547a(this.f33635b, i2, decodeResource4);
                            try {
                                if (a2 != null) {
                                    float f11 = (f8 - i2) / 2.0f;
                                    float f12 = f9 + f11;
                                    float f13 = f11 + f10;
                                    matrix.reset();
                                    matrix.setTranslate(f12, f13);
                                    canvas.drawBitmap(a2, matrix, null);
                                    Bitmap[] bitmapArr = new Bitmap[2];
                                    bitmapArr[0] = a2;
                                    i = 1;
                                    bitmapArr[1] = decodeResource4;
                                    C10708m.m36152a(bitmapArr);
                                    float f14 = 0.028f * f4;
                                    float f15 = (((f8 - f5) - f14) - (0.01f * f4)) / 2.0f;
                                    paint.setColor(this.f33639f);
                                    m38471a(f5, paint);
                                    float f16 = f9 + f8 + (0.06f * f);
                                    float f17 = f10 + f15;
                                    canvas.drawText("扫一扫二维码", f16, C10708m.m36166a(f17, f5 + f17, paint), paint);
                                    String myInviteCode = C10633an.m36595a().m36558l().getMyInviteCode();
                                    if (!C11999d.m31839a(myInviteCode)) {
                                        paint.setColor(this.f33638e);
                                        m38471a(f14, paint);
                                        float f18 = f10 + f8;
                                        float f19 = f18 - f15;
                                        canvas.drawText(String.format("邀请码: %s", myInviteCode), f16, C10708m.m36166a(f19, f19 - f14, paint), paint);
                                        String home_website = C10633an.m36595a().m36553q().getHome_website();
                                        if (!C11999d.m31839a(home_website)) {
                                            float f20 = 0.025f * f4;
                                            paint.setColor(this.f33639f);
                                            m38471a(f20, paint);
                                            float f21 = f18 + (f4 * 0.015f);
                                            for (String str : C10708m.m36154a(this.f33634a.getString(C8607R.string.f_visit_website, home_website), f - (2.0f * f9), paint)) {
                                                canvas.drawText(str, f9, C10708m.m36166a(f21, f21 + f20, paint), paint);
                                                f21 += 5.0f + f20;
                                            }
                                            if (C10708m.m36160a(bitmap, this.f33637d)) {
                                                C10708m.m36152a(bitmap);
                                                return null;
                                            }
                                            throw new IllegalStateException("save qr bitmap to " + this.f33637d + " failed");
                                        }
                                        throw new IllegalStateException("website is empty");
                                    }
                                    throw new IllegalStateException("invite code is empty");
                                }
                                throw new IllegalStateException("generate qrCode bitmap failed");
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            bitmap2 = bitmap;
                            try {
                                e.printStackTrace();
                                C10708m.m36152a(bitmap2);
                                return e;
                            } catch (Throwable th2) {
                                th = th2;
                                i = 1;
                                bitmap = bitmap2;
                                Bitmap[] bitmapArr2 = new Bitmap[i];
                                bitmapArr2[0] = bitmap;
                                C10708m.m36152a(bitmapArr2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } else {
                    try {
                        throw new IllegalStateException("qrCode content is empty");
                    } catch (Throwable th4) {
                        th = th4;
                        bitmap = null;
                    }
                }
                i = 1;
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th5) {
            th = th5;
            bitmap = bitmap2;
            Bitmap[] bitmapArr22 = new Bitmap[i];
            bitmapArr22[0] = bitmap;
            C10708m.m36152a(bitmapArr22);
            throw th;
        }
        Bitmap[] bitmapArr222 = new Bitmap[i];
        bitmapArr222[0] = bitmap;
        C10708m.m36152a(bitmapArr222);
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(Exception exc) {
        super.onPostExecute(exc);
        if (exc != null) {
            C10708m.m36157a(this.f33637d);
            AbstractC10000a aVar = this.f33636c;
            if (aVar != null) {
                aVar.mo38467a(exc);
                return;
            }
            return;
        }
        C10708m.m36163a(this.f33634a, this.f33637d);
        AbstractC10000a aVar2 = this.f33636c;
        if (aVar2 != null) {
            aVar2.mo38468a();
        }
    }

    /* renamed from: a */
    private void m38471a(float f, Paint paint) {
        paint.setTextSize(1.0f);
        float f2 = 1.0f;
        while (true) {
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            if (fontMetrics.descent - fontMetrics.ascent <= f) {
                f2 += 1.0f;
                paint.setTextSize(f2);
            } else {
                return;
            }
        }
    }
}
