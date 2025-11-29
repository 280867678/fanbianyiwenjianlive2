package j.a.e.a;

import a.b.w.c.a.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v7.app.e;
import android.text.TextUtils;
import android.util.TypedValue;
import j.a.c;

/* compiled from: SkinCompatResources.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: f  reason: collision with root package name */
    private static volatile d f12825f;

    /* renamed from: a  reason: collision with root package name */
    private Resources f12826a;

    /* renamed from: d  reason: collision with root package name */
    private c.AbstractC0345c f12829d;

    /* renamed from: b  reason: collision with root package name */
    private String f12827b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f12828c = "";

    /* renamed from: e  reason: collision with root package name */
    private boolean f12830e = true;

    private d() {
    }

    public static d e() {
        if (f12825f == null) {
            synchronized (d.class) {
                if (f12825f == null) {
                    f12825f = new d();
                }
            }
        }
        return f12825f;
    }

    private ColorStateList f(Context context, int i2) {
        int j2;
        ColorStateList c2;
        ColorStateList b2;
        if (!f.i().e() && (b2 = f.i().b(i2)) != null) {
            return b2;
        }
        c.AbstractC0345c cVar = this.f12829d;
        if (cVar != null && (c2 = cVar.c(context, this.f12828c, i2)) != null) {
            return c2;
        }
        if (this.f12830e || (j2 = j(context, i2)) == 0) {
            return context.getResources().getColorStateList(i2);
        }
        return this.f12826a.getColorStateList(j2);
    }

    private Drawable g(Context context, int i2) {
        int j2;
        Drawable b2;
        Drawable c2;
        ColorStateList b3;
        if (!f.i().e() && (b3 = f.i().b(i2)) != null) {
            return new ColorDrawable(b3.getDefaultColor());
        }
        if (!f.i().f() && (c2 = f.i().c(i2)) != null) {
            return c2;
        }
        c.AbstractC0345c cVar = this.f12829d;
        if (cVar != null && (b2 = cVar.b(context, this.f12828c, i2)) != null) {
            return b2;
        }
        if (this.f12830e || (j2 = j(context, i2)) == 0) {
            return context.getResources().getDrawable(i2);
        }
        return this.f12826a.getDrawable(j2);
    }

    private Drawable h(Context context, int i2) {
        Drawable b2;
        Drawable c2;
        ColorStateList b3;
        if (!e.m()) {
            return g(context, i2);
        }
        if (!this.f12830e) {
            try {
                return b.b().a(context, i2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (!f.i().e() && (b3 = f.i().b(i2)) != null) {
            return new ColorDrawable(b3.getDefaultColor());
        }
        if (!f.i().f() && (c2 = f.i().c(i2)) != null) {
            return c2;
        }
        c.AbstractC0345c cVar = this.f12829d;
        return (cVar == null || (b2 = cVar.b(context, this.f12828c, i2)) == null) ? a.c(context, i2) : b2;
    }

    private XmlResourceParser i(Context context, int i2) {
        int j2;
        if (this.f12830e || (j2 = j(context, i2)) == 0) {
            return context.getResources().getXml(i2);
        }
        return this.f12826a.getXml(j2);
    }

    private int j(Context context, int i2) {
        String str = null;
        try {
            if (this.f12829d != null) {
                str = this.f12829d.d(context, this.f12828c, i2);
            }
            if (TextUtils.isEmpty(str)) {
                str = context.getResources().getResourceEntryName(i2);
            }
            return this.f12826a.getIdentifier(str, context.getResources().getResourceTypeName(i2), this.f12827b);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static XmlResourceParser k(Context context, int i2) {
        return e().i(context, i2);
    }

    public void a(c.AbstractC0345c cVar) {
        this.f12826a = c.n().d().getResources();
        this.f12827b = "";
        this.f12828c = "";
        this.f12829d = cVar;
        this.f12830e = true;
        f.i().b();
        b.b().a();
    }

    public Resources b() {
        return this.f12826a;
    }

    public boolean c() {
        return this.f12830e;
    }

    public void d() {
        a(c.n().h().get(-1));
    }

    public static Drawable d(Context context, int i2) {
        return e().h(context, i2);
    }

    @Deprecated
    public ColorStateList b(int i2) {
        return b(c.n().d(), i2);
    }

    @Deprecated
    public Drawable c(int i2) {
        return c(c.n().d(), i2);
    }

    public static ColorStateList b(Context context, int i2) {
        return e().f(context, i2);
    }

    public static Drawable c(Context context, int i2) {
        return e().g(context, i2);
    }

    public static void b(Context context, @a.b.a.c int i2, TypedValue typedValue, boolean z) {
        e().a(context, i2, typedValue, z);
    }

    private int e(Context context, int i2) {
        int j2;
        ColorStateList a2;
        ColorStateList b2;
        if (!f.i().e() && (b2 = f.i().b(i2)) != null) {
            return b2.getDefaultColor();
        }
        c.AbstractC0345c cVar = this.f12829d;
        if (cVar != null && (a2 = cVar.a(context, this.f12828c, i2)) != null) {
            return a2.getDefaultColor();
        }
        if (this.f12830e || (j2 = j(context, i2)) == 0) {
            return context.getResources().getColor(i2);
        }
        return this.f12826a.getColor(j2);
    }

    public void a(Resources resources, String str, String str2, c.AbstractC0345c cVar) {
        if (resources == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            a(cVar);
            return;
        }
        this.f12826a = resources;
        this.f12827b = str;
        this.f12828c = str2;
        this.f12829d = cVar;
        this.f12830e = false;
        f.i().b();
        b.b().a();
    }

    public String a() {
        return this.f12827b;
    }

    @Deprecated
    public int a(int i2) {
        return a(c.n().d(), i2);
    }

    private void a(Context context, @a.b.a.c int i2, TypedValue typedValue, boolean z) {
        int j2;
        if (this.f12830e || (j2 = j(context, i2)) == 0) {
            context.getResources().getValue(i2, typedValue, z);
        } else {
            this.f12826a.getValue(j2, typedValue, z);
        }
    }

    public static int a(Context context, int i2) {
        return e().e(context, i2);
    }
}
