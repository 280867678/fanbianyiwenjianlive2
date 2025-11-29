package p067e.slzhibo.library.ui.view.widget.p357b0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.HashMap;
import p509g.p514i.p515a.AbstractC6238c;
import p509g.p514i.p515a.AbstractC6240e;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: e.t.a.h.f.k.b0.e */
/* loaded from: classes2.dex */
public final class SVGADynamicEntity {

    /* renamed from: a */
    public HashMap<String, Boolean> f19076a = new HashMap<>();

    /* renamed from: b */
    public HashMap<String, Bitmap> f19077b = new HashMap<>();

    /* renamed from: c */
    public HashMap<String, String> f19078c = new HashMap<>();

    /* renamed from: d */
    public HashMap<String, TextPaint> f19079d = new HashMap<>();

    /* renamed from: e */
    public HashMap<String, StaticLayout> f19080e = new HashMap<>();

    /* renamed from: f */
    public HashMap<String, BoringLayout> f19081f = new HashMap<>();

    /* renamed from: g */
    public HashMap<String, AbstractC6238c<Canvas, Integer, Boolean>> f19082g = new HashMap<>();

    /* renamed from: h */
    public HashMap<String, int[]> f19083h = new HashMap<>();

    /* renamed from: i */
    public HashMap<String, IClickAreaListener> f19084i = new HashMap<>();

    /* renamed from: j */
    public HashMap<String, AbstractC6240e<Canvas, Integer, Integer, Integer, Boolean>> f19085j = new HashMap<>();

    /* renamed from: k */
    public boolean f19086k;

    /* renamed from: a */
    public final HashMap<String, BoringLayout> m2822a() {
        return this.f19081f;
    }

    /* renamed from: b */
    public final HashMap<String, AbstractC6238c<Canvas, Integer, Boolean>> m2818b() {
        return this.f19082g;
    }

    /* renamed from: c */
    public final HashMap<String, AbstractC6240e<Canvas, Integer, Integer, Integer, Boolean>> m2817c() {
        return this.f19085j;
    }

    /* renamed from: d */
    public final HashMap<String, Boolean> m2816d() {
        return this.f19076a;
    }

    /* renamed from: e */
    public final HashMap<String, IClickAreaListener> m2815e() {
        return this.f19084i;
    }

    /* renamed from: f */
    public final HashMap<String, Bitmap> m2814f() {
        return this.f19077b;
    }

    /* renamed from: g */
    public final HashMap<String, StaticLayout> m2813g() {
        return this.f19080e;
    }

    /* renamed from: h */
    public final HashMap<String, String> m2812h() {
        return this.f19078c;
    }

    /* renamed from: i */
    public final HashMap<String, TextPaint> m2811i() {
        return this.f19079d;
    }

    /* renamed from: j */
    public final HashMap<String, int[]> m2810j() {
        return this.f19083h;
    }

    /* renamed from: k */
    public final boolean m2809k() {
        return this.f19086k;
    }

    /* renamed from: a */
    public final void m2819a(boolean z) {
        this.f19086k = z;
    }

    /* renamed from: a */
    public final void m2821a(Bitmap bitmap, String str) {
        Intrinsics.m373b(bitmap, "bitmap");
        Intrinsics.m373b(str, "forKey");
        this.f19077b.put(str, bitmap);
    }

    /* renamed from: a */
    public final void m2820a(String str, TextPaint textPaint, String str2) {
        Intrinsics.m373b(str, "text");
        Intrinsics.m373b(textPaint, "textPaint");
        Intrinsics.m373b(str2, "forKey");
        this.f19086k = true;
        this.f19078c.put(str2, str);
        this.f19079d.put(str2, textPaint);
    }
}
