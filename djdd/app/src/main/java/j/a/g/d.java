package j.a.g;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.ali.auth.third.login.LoginConstants;
import j.a.c;

/* compiled from: SkinPrefixBuildInLoader.java */
/* loaded from: classes.dex */
public class d implements c.AbstractC0345c {
    @Override // j.a.c.AbstractC0345c
    public int a() {
        return 2;
    }

    @Override // j.a.c.AbstractC0345c
    public ColorStateList a(Context context, String str, int i2) {
        return null;
    }

    @Override // j.a.c.AbstractC0345c
    public String a(Context context, String str) {
        j.a.e.a.d.e().a(context.getResources(), context.getPackageName(), str, this);
        return str;
    }

    @Override // j.a.c.AbstractC0345c
    public Drawable b(Context context, String str, int i2) {
        return null;
    }

    @Override // j.a.c.AbstractC0345c
    public ColorStateList c(Context context, String str, int i2) {
        return null;
    }

    @Override // j.a.c.AbstractC0345c
    public String d(Context context, String str, int i2) {
        return str + LoginConstants.UNDER_LINE + context.getResources().getResourceEntryName(i2);
    }
}
