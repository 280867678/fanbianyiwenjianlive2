package d.l.c;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class a3 extends b3 {

    /* renamed from: a  reason: collision with root package name */
    public static String f10044a = "";

    /* renamed from: b  reason: collision with root package name */
    public static String f10045b = "";

    public a3(Context context, int i2) {
        super(context, i2);
    }

    private String a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        String[] split = str2.split(",");
        if (split.length <= 10) {
            return str2;
        }
        int length = split.length;
        while (true) {
            length--;
            if (length < split.length - 10) {
                return str;
            }
            str = str + split[length];
        }
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public int mo6002a() {
        return 12;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a  reason: collision with other method in class */
    public q6 mo6002a() {
        return q6.BroadcastAction;
    }

    @Override // d.l.c.b3, d.l.c.j.a
    /* renamed from: a */
    public String mo6002a() {
        String str;
        if (!TextUtils.isEmpty(f10044a)) {
            str = "" + a(u2.f46a, f10044a);
            f10044a = "";
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(f10045b)) {
            return str;
        }
        String str2 = str + a(u2.f10910b, f10045b);
        f10045b = "";
        return str2;
    }
}
