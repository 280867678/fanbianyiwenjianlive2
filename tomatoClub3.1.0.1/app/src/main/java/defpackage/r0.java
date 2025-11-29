package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.airbnb.lottie.c;
import com.airbnb.lottie.g;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ImageAssetManager.java */
/* renamed from: r0  reason: default package */
/* loaded from: classes.dex */
public class r0 {
    private static final Object f = new Object();
    private final Context a;
    private String b;
    @Nullable
    private c c;
    private final Map<String, g> d;
    private final Map<String, Bitmap> e = new HashMap();

    public r0(Drawable.Callback callback, String str, c cVar, Map<String, g> map) {
        String str2;
        this.b = str;
        if (!TextUtils.isEmpty(str)) {
            if (this.b.charAt(str2.length() - 1) != '/') {
                this.b += '/';
            }
        }
        if (!(callback instanceof View)) {
            Log.w("LOTTIE", "LottieDrawable must be inside of a view for images to work.");
            this.d = new HashMap();
            this.a = null;
            return;
        }
        this.a = ((View) callback).getContext();
        this.d = map;
        a(cVar);
    }

    public void a(@Nullable c cVar) {
        this.c = cVar;
    }

    @Nullable
    public Bitmap a(String str) {
        Bitmap bitmap = this.e.get(str);
        if (bitmap != null) {
            return bitmap;
        }
        g gVar = this.d.get(str);
        if (gVar == null) {
            return null;
        }
        c cVar = this.c;
        if (cVar != null) {
            Bitmap a = cVar.a(gVar);
            if (a != null) {
                a(str, a);
            }
            return a;
        }
        String a2 = gVar.a();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (!a2.startsWith("data:") || a2.indexOf("base64,") <= 0) {
            try {
                if (!TextUtils.isEmpty(this.b)) {
                    AssetManager assets = this.a.getAssets();
                    return a(str, BitmapFactory.decodeStream(assets.open(this.b + a2), null, options));
                }
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            } catch (IOException e) {
                Log.w("LOTTIE", "Unable to open asset.", e);
                return null;
            }
        } else {
            try {
                byte[] decode = Base64.decode(a2.substring(a2.indexOf(44) + 1), 0);
                return a(str, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
            } catch (IllegalArgumentException e2) {
                Log.w("LOTTIE", "data URL did not have correct base64 format.", e2);
                return null;
            }
        }
    }

    public void a() {
        synchronized (f) {
            Iterator<Map.Entry<String, Bitmap>> it2 = this.e.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().recycle();
                it2.remove();
            }
        }
    }

    public boolean a(Context context) {
        return (context == null && this.a == null) || (context != null && this.a.equals(context));
    }

    private Bitmap a(String str, @Nullable Bitmap bitmap) {
        Bitmap put;
        synchronized (f) {
            put = this.e.put(str, bitmap);
        }
        return put;
    }
}
