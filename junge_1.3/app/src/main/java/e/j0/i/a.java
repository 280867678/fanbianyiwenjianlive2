package e.j0.i;

import d.j.b.d;
import d.m.e;
import e.w;
import f.g;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public long f3156a = 262144;

    /* renamed from: b  reason: collision with root package name */
    public final g f3157b;

    public a(g gVar) {
        d.d(gVar, "source");
        this.f3157b = gVar;
    }

    public final w a() {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String b2 = b();
            if (b2.length() == 0) {
                break;
            }
            d.d(b2, "line");
            int i = e.i(b2, ':', 1, false, 4);
            if (i != -1) {
                String substring = b2.substring(0, i);
                d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                b2 = b2.substring(i + 1);
                d.c(b2, "(this as java.lang.String).substring(startIndex)");
                d.d(substring, "name");
                d.d(b2, "value");
                arrayList.add(substring);
            } else {
                if (b2.charAt(0) == ':') {
                    b2 = b2.substring(1);
                    d.c(b2, "(this as java.lang.String).substring(startIndex)");
                }
                d.d("", "name");
                d.d(b2, "value");
                arrayList.add("");
            }
            arrayList.add(e.x(b2).toString());
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new w((String[]) array, null);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final String b() {
        String i = this.f3157b.i(this.f3156a);
        this.f3156a -= i.length();
        return i;
    }
}
