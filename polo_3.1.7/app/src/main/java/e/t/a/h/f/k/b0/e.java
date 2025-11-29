package e.t.a.h.f.k.b0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import g.i.a.c;
import g.i.b.d;
import java.util.HashMap;

/* compiled from: SVGADynamicEntity.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public HashMap<String, Boolean> f13153a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    public HashMap<String, Bitmap> f13154b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    public HashMap<String, String> f13155c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    public HashMap<String, TextPaint> f13156d = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    public HashMap<String, StaticLayout> f13157e = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    public HashMap<String, BoringLayout> f13158f = new HashMap<>();

    /* renamed from: g  reason: collision with root package name */
    public HashMap<String, c<Canvas, Integer, Boolean>> f13159g = new HashMap<>();

    /* renamed from: h  reason: collision with root package name */
    public HashMap<String, int[]> f13160h = new HashMap<>();

    /* renamed from: i  reason: collision with root package name */
    public HashMap<String, a> f13161i = new HashMap<>();
    public HashMap<String, g.i.a.e<Canvas, Integer, Integer, Integer, Boolean>> j = new HashMap<>();
    public boolean k;

    public final HashMap<String, BoringLayout> a() {
        return this.f13158f;
    }

    public final HashMap<String, c<Canvas, Integer, Boolean>> b() {
        return this.f13159g;
    }

    public final HashMap<String, g.i.a.e<Canvas, Integer, Integer, Integer, Boolean>> c() {
        return this.j;
    }

    public final HashMap<String, Boolean> d() {
        return this.f13153a;
    }

    public final HashMap<String, a> e() {
        return this.f13161i;
    }

    public final HashMap<String, Bitmap> f() {
        return this.f13154b;
    }

    public final HashMap<String, StaticLayout> g() {
        return this.f13157e;
    }

    public final HashMap<String, String> h() {
        return this.f13155c;
    }

    public final HashMap<String, TextPaint> i() {
        return this.f13156d;
    }

    public final HashMap<String, int[]> j() {
        return this.f13160h;
    }

    public final boolean k() {
        return this.k;
    }

    public final void a(boolean z) {
        this.k = z;
    }

    public final void a(Bitmap bitmap, String str) {
        d.b(bitmap, "bitmap");
        d.b(str, "forKey");
        this.f13154b.put(str, bitmap);
    }

    public final void a(String str, TextPaint textPaint, String str2) {
        d.b(str, "text");
        d.b(textPaint, "textPaint");
        d.b(str2, "forKey");
        this.k = true;
        this.f13155c.put(str2, str);
        this.f13156d.put(str2, textPaint);
    }
}
