package com.airbnb.lottie.p051b;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.view.View;
import com.airbnb.lottie.C2474c;
import com.airbnb.lottie.C2522e;
import com.airbnb.lottie.model.C2593g;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.airbnb.lottie.b.a */
/* loaded from: classes2.dex */
public class C2471a {

    /* renamed from: d */
    private final AssetManager f4754d;
    @AbstractC0209ag

    /* renamed from: e */
    private C2474c f4755e;

    /* renamed from: a */
    private final C2593g<String> f4751a = new C2593g<>();

    /* renamed from: b */
    private final Map<C2593g<String>, Typeface> f4752b = new HashMap();

    /* renamed from: c */
    private final Map<String, Typeface> f4753c = new HashMap();

    /* renamed from: f */
    private String f4756f = ".ttf";

    public C2471a(Drawable.Callback callback, @AbstractC0209ag C2474c cVar) {
        this.f4755e = cVar;
        if (!(callback instanceof View)) {
            Log.w(C2522e.f4797a, "LottieDrawable must be inside of a view for images to work.");
            this.f4754d = null;
            return;
        }
        this.f4754d = ((View) callback).getContext().getAssets();
    }

    /* renamed from: a */
    public void m67660a(@AbstractC0209ag C2474c cVar) {
        this.f4755e = cVar;
    }

    /* renamed from: a */
    public void m67659a(String str) {
        this.f4756f = str;
    }

    /* renamed from: a */
    public Typeface m67658a(String str, String str2) {
        this.f4751a.m67261a(str, str2);
        Typeface typeface = this.f4752b.get(this.f4751a);
        if (typeface != null) {
            return typeface;
        }
        Typeface a = m67661a(m67657b(str), str2);
        this.f4752b.put(this.f4751a, a);
        return a;
    }

    /* renamed from: b */
    private Typeface m67657b(String str) {
        String b;
        Typeface typeface = this.f4753c.get(str);
        if (typeface != null) {
            return typeface;
        }
        Typeface typeface2 = null;
        C2474c cVar = this.f4755e;
        if (cVar != null) {
            typeface2 = cVar.m67650a(str);
        }
        C2474c cVar2 = this.f4755e;
        if (!(cVar2 == null || typeface2 != null || (b = cVar2.m67649b(str)) == null)) {
            typeface2 = Typeface.createFromAsset(this.f4754d, b);
        }
        if (typeface2 == null) {
            typeface2 = Typeface.createFromAsset(this.f4754d, "fonts/" + str + this.f4756f);
        }
        this.f4753c.put(str, typeface2);
        return typeface2;
    }

    /* renamed from: a */
    private Typeface m67661a(Typeface typeface, String str) {
        boolean contains = str.contains("Italic");
        boolean contains2 = str.contains("Bold");
        int i = (!contains || !contains2) ? contains ? 2 : contains2 ? 1 : 0 : 3;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
