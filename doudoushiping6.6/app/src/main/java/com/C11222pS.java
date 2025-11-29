package com;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: ۖۖۖۢۖۖۢۖۢۢۖۖۖۢۢۢۢۢۢۢۖۢۖۢۖۢۢۖۢۖ */
/* renamed from: com.pS */
/* loaded from: classes6.dex */
public class C11222pS extends Thread {

    /* renamed from: a */
    public final /* synthetic */ String f38372a;

    /* renamed from: b */
    public final /* synthetic */ Context f38373b;

    /* renamed from: c */
    public final /* synthetic */ C11223pT f38374c;

    public C11222pS(C11223pT pTVar, String str, Context context) {
        this.f38374c = pTVar;
        this.f38372a = str;
        this.f38373b = context;
    }

    /* renamed from: a */
    public /* synthetic */ void m34215a(NinePatchDrawable ninePatchDrawable) {
        this.f38374c.setBackground(ninePatchDrawable);
    }

    /* renamed from: b */
    public /* synthetic */ void m34214b(NinePatchDrawable ninePatchDrawable) {
        this.f38374c.setBackground(ninePatchDrawable);
    }

    /* renamed from: c */
    public /* synthetic */ void m34213c(NinePatchDrawable ninePatchDrawable) {
        this.f38374c.setBackground(ninePatchDrawable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Handler handler;
        Runnable mQVar;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f38372a).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(3000);
            if (httpURLConnection.getResponseCode() == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
                inputStream.close();
                if (decodeStream == null) {
                    throw new IOException("decode Bitmap fail");
                } else if (decodeStream.getNinePatchChunk() != null) {
                    final NinePatchDrawable create9PatchDrawable = C5164fv.create9PatchDrawable(this.f38373b, decodeStream, (String) null);
                    handler = new Handler(Looper.getMainLooper());
                    mQVar = new Runnable() { // from class: com.ml
                        @Override // java.lang.Runnable
                        public final void run() {
                            C11222pS.this.m34215a(create9PatchDrawable);
                        }
                    };
                } else {
                    throw new IOException("No Patch Chunk");
                }
            } else {
                byte[] a = C11458rl.m33505a(this.f38373b.getClassLoader().getResourceAsStream("res/drawable/bilibili.png"));
                final NinePatchDrawable create9PatchDrawable2 = C5164fv.create9PatchDrawable(this.f38373b, BitmapFactory.decodeByteArray(a, 0, a.length), (String) null);
                handler = new Handler(Looper.getMainLooper());
                mQVar = new Runnable() { // from class: com.mQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        C11222pS.this.m34214b(create9PatchDrawable2);
                    }
                };
            }
            handler.post(mQVar);
        } catch (IOException e) {
            String str = this.f38374c.f38375a;
            if (e.getMessage() == null) {
                e.toString();
            } else {
                e.getMessage();
            }
            byte[] a2 = C11458rl.m33505a(this.f38373b.getClassLoader().getResourceAsStream("res/drawable/bilibili.png"));
            final NinePatchDrawable create9PatchDrawable3 = C5164fv.create9PatchDrawable(this.f38373b, BitmapFactory.decodeByteArray(a2, 0, a2.length), (String) null);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lx
                @Override // java.lang.Runnable
                public final void run() {
                    C11222pS.this.m34213c(create9PatchDrawable3);
                }
            });
        }
    }
}
