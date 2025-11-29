package com.p168a.p169a.p171b;

import com.zhihu.matisse.filter.Filter;

/* renamed from: com.a.a.b.d */
/* loaded from: classes.dex */
final class Item {

    /* renamed from: a */
    int f7416a;

    /* renamed from: b */
    int f7417b;

    /* renamed from: c */
    int f7418c;

    /* renamed from: d */
    long f7419d;

    /* renamed from: e */
    String f7420e;

    /* renamed from: f */
    String f7421f;

    /* renamed from: g */
    String f7422g;

    /* renamed from: h */
    int f7423h;

    /* renamed from: i */
    Item f7424i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Item(int i, Item dVar) {
        this.f7416a = i;
        this.f7417b = dVar.f7417b;
        this.f7418c = dVar.f7418c;
        this.f7419d = dVar.f7419d;
        this.f7420e = dVar.f7420e;
        this.f7421f = dVar.f7421f;
        this.f7422g = dVar.f7422g;
        this.f7423h = dVar.f7423h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17372a(int i, String str, String str2, String str3) {
        this.f7417b = i;
        this.f7420e = str;
        this.f7421f = str2;
        this.f7422g = str3;
        switch (i) {
            case 1:
            case 7:
            case 8:
            case 13:
                this.f7423h = (i + str.hashCode()) & Filter.MAX;
                return;
            case 12:
                this.f7423h = (i + (str.hashCode() * str2.hashCode())) & Filter.MAX;
                return;
            default:
                this.f7423h = (i + (str.hashCode() * str2.hashCode() * str3.hashCode())) & Filter.MAX;
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17373a(int i) {
        this.f7417b = 3;
        this.f7418c = i;
        this.f7423h = Integer.MAX_VALUE & (this.f7417b + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m17371a(Item dVar) {
        switch (this.f7417b) {
            case 1:
            case 7:
            case 8:
            case 13:
                return dVar.f7420e.equals(this.f7420e);
            case 2:
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                return dVar.f7420e.equals(this.f7420e) && dVar.f7421f.equals(this.f7421f) && dVar.f7422g.equals(this.f7422g);
            case 3:
            case 4:
                return dVar.f7418c == this.f7418c;
            case 5:
            case 6:
            case 15:
                return dVar.f7419d == this.f7419d;
            case 12:
                return dVar.f7420e.equals(this.f7420e) && dVar.f7421f.equals(this.f7421f);
        }
    }
}
