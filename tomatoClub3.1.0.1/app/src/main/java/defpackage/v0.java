package defpackage;

import android.support.annotation.RestrictTo;
import com.airbnb.lottie.model.content.j;
import java.util.List;

/* compiled from: FontCharacter.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: v0  reason: default package */
/* loaded from: classes.dex */
public class v0 {
    private final List<j> a;
    private final char b;
    private final double c;
    private final String d;
    private final String e;

    public v0(List<j> list, char c, double d, double d2, String str, String str2) {
        this.a = list;
        this.b = c;
        this.c = d2;
        this.d = str;
        this.e = str2;
    }

    public static int a(char c, String str, String str2) {
        return ((((0 + c) * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public double b() {
        return this.c;
    }

    public int hashCode() {
        return a(this.b, this.e, this.d);
    }

    public List<j> a() {
        return this.a;
    }
}
