package p067e.slzhibo.library.ui.view.sticker.core;

import android.text.TextUtils;

/* renamed from: e.t.a.h.f.i.b.c */
/* loaded from: classes2.dex */
public class IMGText {

    /* renamed from: a */
    public String f19022a;

    /* renamed from: b */
    public int f19023b;

    public IMGText(String str, int i) {
        this.f19023b = -1;
        this.f19022a = str;
        this.f19023b = i;
    }

    /* renamed from: a */
    public int m2890a() {
        return this.f19023b;
    }

    /* renamed from: b */
    public String m2889b() {
        return this.f19022a;
    }

    /* renamed from: c */
    public boolean m2888c() {
        return TextUtils.isEmpty(this.f19022a);
    }

    public String toString() {
        return "IMGText{text='" + this.f19022a + "', color=" + this.f19023b + '}';
    }
}
