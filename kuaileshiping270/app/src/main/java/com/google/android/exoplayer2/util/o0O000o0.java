package com.google.android.exoplayer2.util;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class o0O000o0 {
    public final AssetManager OooO0Oo;
    @Nullable
    public o000O0 OooO0o0;
    public final o0O0O0O<String> OooO00o = new o0O0O0O<>();
    public final Map<o0O0O0O<String>, Typeface> OooO0O0 = new HashMap();
    public final Map<String, Typeface> OooO0OO = new HashMap();
    public String OooO0o = ".ttf";

    public o0O000o0(Drawable.Callback callback, @Nullable o000O0 o000o0) {
        this.OooO0o0 = o000o0;
        if (!(callback instanceof View)) {
            oO0OO0O.OooO0OO("LottieDrawable must be inside of a view for images to work.");
            this.OooO0Oo = null;
            return;
        }
        this.OooO0Oo = ((View) callback).getContext().getAssets();
    }

    public final Typeface OooO00o(String str) {
        String OooO0O0;
        Typeface typeface = this.OooO0OO.get(str);
        if (typeface != null) {
            return typeface;
        }
        Typeface typeface2 = null;
        o000O0 o000o0 = this.OooO0o0;
        if (o000o0 != null) {
            typeface2 = o000o0.OooO00o(str);
        }
        o000O0 o000o02 = this.OooO0o0;
        if (!(o000o02 == null || typeface2 != null || (OooO0O0 = o000o02.OooO0O0(str)) == null)) {
            typeface2 = Typeface.createFromAsset(this.OooO0Oo, OooO0O0);
        }
        if (typeface2 == null) {
            typeface2 = Typeface.createFromAsset(this.OooO0Oo, "fonts/" + str + this.OooO0o);
        }
        this.OooO0OO.put(str, typeface2);
        return typeface2;
    }

    public Typeface OooO0O0(String str, String str2) {
        this.OooO00o.OooO0O0(str, str2);
        Typeface typeface = this.OooO0O0.get(this.OooO00o);
        if (typeface != null) {
            return typeface;
        }
        Typeface OooO0Oo = OooO0Oo(OooO00o(str), str2);
        this.OooO0O0.put(this.OooO00o, OooO0Oo);
        return OooO0Oo;
    }

    public void OooO0OO(@Nullable o000O0 o000o0) {
        this.OooO0o0 = o000o0;
    }

    public final Typeface OooO0Oo(Typeface typeface, String str) {
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        int i = (!contains || !contains2) ? contains ? 2 : contains2 ? 1 : 0 : 3;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
