package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class o0O00 {
    public static final Object OooO0o0 = new Object();
    public final Context OooO00o;
    public final String OooO0O0;
    @Nullable
    public o000O0Oo OooO0OO;
    public final Map<String, o000OOo0> OooO0Oo;

    public o0O00(Drawable.Callback callback, String str, o000O0Oo o000o0oo, Map<String, o000OOo0> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.OooO0O0 = str;
        } else {
            this.OooO0O0 = str + WebvttCueParser.CHAR_SLASH;
        }
        if (!(callback instanceof View)) {
            oO0OO0O.OooO0OO("LottieDrawable must be inside of a view for images to work.");
            this.OooO0Oo = new HashMap();
            this.OooO00o = null;
            return;
        }
        this.OooO00o = ((View) callback).getContext();
        this.OooO0Oo = map;
        OooO0Oo(o000o0oo);
    }

    @Nullable
    public Bitmap OooO00o(String str) {
        o000OOo0 o000ooo0 = this.OooO0Oo.get(str);
        if (o000ooo0 == null) {
            return null;
        }
        Bitmap OooO00o = o000ooo0.OooO00o();
        if (OooO00o != null) {
            return OooO00o;
        }
        o000O0Oo o000o0oo = this.OooO0OO;
        if (o000o0oo != null) {
            Bitmap OooO00o2 = o000o0oo.OooO00o(o000ooo0);
            if (OooO00o2 != null) {
                OooO0OO(str, OooO00o2);
            }
            return OooO00o2;
        }
        String OooO0O0 = o000ooo0.OooO0O0();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (!OooO0O0.startsWith("data:") || OooO0O0.indexOf("base64,") <= 0) {
            try {
                if (!TextUtils.isEmpty(this.OooO0O0)) {
                    AssetManager assets = this.OooO00o.getAssets();
                    try {
                        Bitmap OooOO0o = oOo00o00.OooOO0o(BitmapFactory.decodeStream(assets.open(this.OooO0O0 + OooO0O0), null, options), o000ooo0.OooO0o0(), o000ooo0.OooO0OO());
                        OooO0OO(str, OooOO0o);
                        return OooOO0o;
                    } catch (IllegalArgumentException e) {
                        oO0OO0O.OooO0Oo("Unable to decode image.", e);
                        return null;
                    }
                } else {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                }
            } catch (IOException e2) {
                oO0OO0O.OooO0Oo("Unable to open asset.", e2);
                return null;
            }
        } else {
            try {
                byte[] decode = Base64.decode(OooO0O0.substring(OooO0O0.indexOf(44) + 1), 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                OooO0OO(str, decodeByteArray);
                return decodeByteArray;
            } catch (IllegalArgumentException e3) {
                oO0OO0O.OooO0Oo("data URL did not have correct base64 format.", e3);
                return null;
            }
        }
    }

    public boolean OooO0O0(Context context) {
        return (context == null && this.OooO00o == null) || this.OooO00o.equals(context);
    }

    public final Bitmap OooO0OO(String str, @Nullable Bitmap bitmap) {
        synchronized (OooO0o0) {
            this.OooO0Oo.get(str).OooO0o(bitmap);
        }
        return bitmap;
    }

    public void OooO0Oo(@Nullable o000O0Oo o000o0oo) {
        this.OooO0OO = o000o0oo;
    }
}
