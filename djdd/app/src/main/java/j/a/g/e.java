package j.a.g;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import j.a.c;
import j.a.i.d;

/* compiled from: SkinSDCardLoader.java */
/* loaded from: classes.dex */
public abstract class e implements c.AbstractC0345c {
    @Override // j.a.c.AbstractC0345c
    public ColorStateList a(Context context, String str, int i2) {
        return null;
    }

    @Override // j.a.c.AbstractC0345c
    public String a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String b2 = b(context, str);
        if (!d.a(b2)) {
            return null;
        }
        String a2 = c.n().a(b2);
        Resources b3 = c.n().b(b2);
        if (b3 == null || TextUtils.isEmpty(a2)) {
            return null;
        }
        j.a.e.a.d.e().a(b3, a2, str, this);
        return str;
    }

    @Override // j.a.c.AbstractC0345c
    public Drawable b(Context context, String str, int i2) {
        return null;
    }

    protected abstract String b(Context context, String str);

    @Override // j.a.c.AbstractC0345c
    public ColorStateList c(Context context, String str, int i2) {
        return null;
    }

    @Override // j.a.c.AbstractC0345c
    public String d(Context context, String str, int i2) {
        return null;
    }
}
