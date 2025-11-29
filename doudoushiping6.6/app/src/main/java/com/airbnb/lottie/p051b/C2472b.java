package com.airbnb.lottie.p051b;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.airbnb.lottie.AbstractC2514d;
import com.airbnb.lottie.C2522e;
import com.airbnb.lottie.C2551h;
import com.fasterxml.jackson.core.C4781d;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.airbnb.lottie.b.b */
/* loaded from: classes2.dex */
public class C2472b {

    /* renamed from: a */
    private static final Object f4757a = new Object();

    /* renamed from: b */
    private final Context f4758b;

    /* renamed from: c */
    private String f4759c;
    @AbstractC0209ag

    /* renamed from: d */
    private AbstractC2514d f4760d;

    /* renamed from: e */
    private final Map<String, C2551h> f4761e;

    /* renamed from: f */
    private final Map<String, Bitmap> f4762f = new HashMap();

    public C2472b(Drawable.Callback callback, String str, AbstractC2514d dVar, Map<String, C2551h> map) {
        String str2;
        this.f4759c = str;
        if (!TextUtils.isEmpty(str)) {
            if (this.f4759c.charAt(str2.length() - 1) != '/') {
                this.f4759c += C4781d.f14060a;
            }
        }
        if (!(callback instanceof View)) {
            Log.w(C2522e.f4797a, "LottieDrawable must be inside of a view for images to work.");
            this.f4761e = new HashMap();
            this.f4758b = null;
            return;
        }
        this.f4758b = ((View) callback).getContext();
        this.f4761e = map;
        m67654a(dVar);
    }

    /* renamed from: a */
    public void m67654a(@AbstractC0209ag AbstractC2514d dVar) {
        this.f4760d = dVar;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public Bitmap m67652a(String str, @AbstractC0209ag Bitmap bitmap) {
        if (bitmap == null) {
            return this.f4762f.remove(str);
        }
        return m67651b(str, bitmap);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public Bitmap m67653a(String str) {
        Bitmap bitmap = this.f4762f.get(str);
        if (bitmap != null) {
            return bitmap;
        }
        C2551h hVar = this.f4761e.get(str);
        if (hVar == null) {
            return null;
        }
        AbstractC2514d dVar = this.f4760d;
        if (dVar != null) {
            Bitmap a = dVar.m67578a(hVar);
            if (a != null) {
                m67651b(str, a);
            }
            return a;
        }
        String d = hVar.m67392d();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (!d.startsWith("data:") || d.indexOf("base64,") <= 0) {
            try {
                if (!TextUtils.isEmpty(this.f4759c)) {
                    AssetManager assets = this.f4758b.getAssets();
                    return m67651b(str, BitmapFactory.decodeStream(assets.open(this.f4759c + d), null, options));
                }
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            } catch (IOException e) {
                Log.w(C2522e.f4797a, "Unable to open asset.", e);
                return null;
            }
        } else {
            try {
                byte[] decode = Base64.decode(d.substring(d.indexOf(44) + 1), 0);
                return m67651b(str, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
            } catch (IllegalArgumentException e2) {
                Log.w(C2522e.f4797a, "data URL did not have correct base64 format.", e2);
                return null;
            }
        }
    }

    /* renamed from: a */
    public void m67656a() {
        synchronized (f4757a) {
            Iterator<Map.Entry<String, Bitmap>> it2 = this.f4762f.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().recycle();
                it2.remove();
            }
        }
    }

    /* renamed from: a */
    public boolean m67655a(Context context) {
        return (context == null && this.f4758b == null) || (context != null && this.f4758b.equals(context));
    }

    /* renamed from: b */
    private Bitmap m67651b(String str, @AbstractC0209ag Bitmap bitmap) {
        Bitmap put;
        synchronized (f4757a) {
            put = this.f4762f.put(str, bitmap);
        }
        return put;
    }
}
