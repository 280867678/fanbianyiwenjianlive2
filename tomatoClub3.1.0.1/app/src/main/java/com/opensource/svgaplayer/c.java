package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.HashMap;
import kotlin.jvm.internal.h;

/* compiled from: SVGADynamicEntity.kt */
/* loaded from: classes2.dex */
public final class c {
    private HashMap<String, Boolean> a = new HashMap<>();
    private HashMap<String, Bitmap> b = new HashMap<>();
    private HashMap<String, String> c = new HashMap<>();
    private HashMap<String, TextPaint> d = new HashMap<>();
    private HashMap<String, StaticLayout> e = new HashMap<>();
    private HashMap<String, xt<Canvas, Integer, Boolean>> f = new HashMap<>();
    private boolean g;

    public final HashMap<String, xt<Canvas, Integer, Boolean>> a() {
        return this.f;
    }

    public final HashMap<String, Boolean> b() {
        return this.a;
    }

    public final HashMap<String, Bitmap> c() {
        return this.b;
    }

    public final HashMap<String, StaticLayout> d() {
        return this.e;
    }

    public final HashMap<String, String> e() {
        return this.c;
    }

    public final HashMap<String, TextPaint> f() {
        return this.d;
    }

    public final boolean g() {
        return this.g;
    }

    public final void a(boolean z) {
        this.g = z;
    }

    public final void a(Bitmap bitmap, String str) {
        h.b(bitmap, "bitmap");
        h.b(str, "forKey");
        this.b.put(str, bitmap);
    }

    public final void a(String str, TextPaint textPaint, String str2) {
        h.b(str, "text");
        h.b(textPaint, "textPaint");
        h.b(str2, "forKey");
        this.g = true;
        this.c.put(str2, str);
        this.d.put(str2, textPaint);
    }
}
