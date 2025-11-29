package com.zzhoujay.richtext;

import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* loaded from: classes2.dex */
public class ImageHolder {
    private String a;
    private String b;
    private final int c;
    private int d;
    private int e;
    private ScaleType f;
    private int g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k = false;
    private tp l;
    private Drawable m;
    private Drawable n;
    private String o;

    /* loaded from: classes2.dex */
    public enum ScaleType {
        none(0),
        center(1),
        center_crop(2),
        center_inside(3),
        fit_center(4),
        fit_start(5),
        fit_end(6),
        fit_xy(7),
        fit_auto(8);
        
        int value;

        ScaleType(int i) {
            this.value = i;
        }

        public int intValue() {
            return this.value;
        }

        public static ScaleType valueOf(int i) {
            return values()[i];
        }
    }

    /* loaded from: classes2.dex */
    public static class a {
        private int a;
        private int b;
        private float c = 1.0f;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public int a() {
            return (int) (this.c * this.b);
        }

        public int b() {
            return (int) (this.c * this.a);
        }

        public boolean c() {
            return this.c > 0.0f && this.a > 0 && this.b > 0;
        }
    }

    public ImageHolder(String str, int i, c cVar, TextView textView) {
        this.a = str;
        this.c = i;
        nq nqVar = cVar.v;
        this.o = nqVar == null ? "" : nqVar.getClass().getName();
        l();
        this.i = cVar.e;
        if (cVar.c) {
            this.d = Integer.MAX_VALUE;
            this.e = Integer.MIN_VALUE;
            this.f = ScaleType.fit_auto;
        } else {
            this.f = cVar.f;
            this.d = cVar.h;
            this.e = cVar.i;
        }
        this.j = !cVar.l;
        this.l = new tp(cVar.s);
        this.m = cVar.w.a(this, cVar, textView);
        this.n = cVar.x.a(this, cVar, textView);
    }

    private void l() {
        this.b = dq.a(this.o + this.a);
    }

    public void a(int i) {
        this.e = i;
    }

    public void b(int i) {
        this.g = i;
    }

    public int c() {
        return this.e;
    }

    public String d() {
        return this.b;
    }

    public Drawable e() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageHolder)) {
            return false;
        }
        ImageHolder imageHolder = (ImageHolder) obj;
        if (this.c != imageHolder.c || this.d != imageHolder.d || this.e != imageHolder.e || this.f != imageHolder.f || this.g != imageHolder.g || this.h != imageHolder.h || this.i != imageHolder.i || this.j != imageHolder.j || this.k != imageHolder.k || !this.o.equals(imageHolder.o) || !this.a.equals(imageHolder.a) || !this.b.equals(imageHolder.b) || !this.l.equals(imageHolder.l)) {
            return false;
        }
        Drawable drawable = this.m;
        if (drawable == null ? imageHolder.m != null : !drawable.equals(imageHolder.m)) {
            return false;
        }
        Drawable drawable2 = this.n;
        Drawable drawable3 = imageHolder.n;
        return drawable2 != null ? drawable2.equals(drawable3) : drawable3 == null;
    }

    public ScaleType f() {
        return this.f;
    }

    public String g() {
        return this.a;
    }

    public int h() {
        return this.d;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f.hashCode()) * 31) + this.g) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
        tp tpVar = this.l;
        int i = 0;
        int hashCode2 = (hashCode + (tpVar != null ? tpVar.hashCode() : 0)) * 31;
        Drawable drawable = this.m;
        int hashCode3 = (hashCode2 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.n;
        if (drawable2 != null) {
            i = drawable2.hashCode();
        }
        return ((hashCode3 + i) * 31) + this.o.hashCode();
    }

    public boolean i() {
        return this.i;
    }

    public boolean j() {
        return this.k;
    }

    public boolean k() {
        return this.j;
    }

    public String toString() {
        return "ImageHolder{source='" + this.a + "', key='" + this.b + "', position=" + this.c + ", width=" + this.d + ", height=" + this.e + ", scaleType=" + this.f + ", imageState=" + this.g + ", autoFix=" + this.h + ", autoPlay=" + this.i + ", show=" + this.j + ", isGif=" + this.k + ", borderHolder=" + this.l + ", placeHolder=" + this.m + ", errorImage=" + this.n + ", prefixCode=" + this.o + '}';
    }

    public void a(boolean z) {
        this.k = z;
    }

    public Drawable b() {
        return this.n;
    }

    public void c(int i) {
        this.d = i;
    }

    public tp a() {
        return this.l;
    }
}
