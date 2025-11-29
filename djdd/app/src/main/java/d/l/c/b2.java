package d.l.c;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class b2 {

    /* loaded from: classes.dex */
    public static class a extends a2 {
        public a() {
            super(1);
        }

        @Override // d.l.c.a2
        public String a(Context context, String str, List<s> list) {
            URL url;
            if (list == null) {
                url = new URL(str);
            } else {
                Uri.Builder buildUpon = Uri.parse(str).buildUpon();
                for (s sVar : list) {
                    buildUpon.appendQueryParameter(sVar.a(), sVar.b());
                }
                url = new URL(buildUpon.toString());
            }
            return t.a(context, url);
        }
    }

    static int a(int i2, int i3) {
        return (((i3 + 243) / 1448) * 132) + 1080 + i2 + i3;
    }

    static int a(int i2, int i3, int i4) {
        return (((i3 + 200) / 1448) * 132) + 1011 + i3 + i2 + i4;
    }

    private static int a(a2 a2Var, String str, List<s> list, String str2) {
        if (a2Var.a() == 1) {
            return a(str.length(), a(str2));
        }
        if (a2Var.a() != 2) {
            return -1;
        }
        return a(str.length(), a(list), a(str2));
    }

    static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    static int a(List<s> list) {
        int i2 = 0;
        for (s sVar : list) {
            if (!TextUtils.isEmpty(sVar.a())) {
                i2 += sVar.a().length();
            }
            if (!TextUtils.isEmpty(sVar.b())) {
                i2 += sVar.b().length();
            }
        }
        return i2 * 2;
    }

    public static String a(Context context, String str, List<s> list) {
        return a(context, str, list, new a(), true);
    }

    public static String a(Context context, String str, List<s> list, a2 a2Var, boolean z) {
        t1 t1Var;
        String str2;
        IOException e2;
        if (t.b(context)) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                if (z) {
                    t1 a2 = x1.a().m5969a(str);
                    if (a2 != null) {
                        arrayList = a2.a(str);
                    }
                    t1Var = a2;
                } else {
                    t1Var = null;
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
                Iterator<String> it = arrayList.iterator();
                String str3 = null;
                while (it.hasNext()) {
                    String next = it.next();
                    ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                    } catch (IOException e3) {
                        e2 = e3;
                        str2 = str3;
                    }
                    if (!a2Var.m5609a(context, next, (List<s>) arrayList2)) {
                        break;
                    }
                    str2 = a2Var.a(context, next, (List<s>) arrayList2);
                    try {
                    } catch (IOException e4) {
                        e2 = e4;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        if (t1Var == null) {
                            return str2;
                        }
                        try {
                            t1Var.a(next, System.currentTimeMillis() - currentTimeMillis, a(a2Var, next, arrayList2, str2));
                            return str2;
                        } catch (IOException e5) {
                            e2 = e5;
                        }
                    } else if (t1Var != null) {
                        str3 = str2;
                        try {
                            t1Var.a(next, System.currentTimeMillis() - currentTimeMillis, a(a2Var, next, arrayList2, str2), null);
                        } catch (IOException e6) {
                            e2 = e6;
                            str2 = str3;
                        }
                    } else {
                        str3 = str2;
                    }
                    if (t1Var != null) {
                        str3 = str2;
                        t1Var.a(next, System.currentTimeMillis() - currentTimeMillis, a(a2Var, next, arrayList2, str2), e2);
                    } else {
                        str3 = str2;
                    }
                    e2.printStackTrace();
                }
                return str3;
            } catch (MalformedURLException e7) {
                e7.printStackTrace();
            }
        }
        return null;
    }
}
