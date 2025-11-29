package e.t.a.h.f.i.b;

import android.text.TextUtils;

/* compiled from: IMGText.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public String f13107a;

    /* renamed from: b  reason: collision with root package name */
    public int f13108b;

    public c(String str, int i2) {
        this.f13108b = -1;
        this.f13107a = str;
        this.f13108b = i2;
    }

    public int a() {
        return this.f13108b;
    }

    public String b() {
        return this.f13107a;
    }

    public boolean c() {
        return TextUtils.isEmpty(this.f13107a);
    }

    public String toString() {
        return "IMGText{text='" + this.f13107a + "', color=" + this.f13108b + '}';
    }
}
