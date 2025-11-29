package com.bytedance.sdk.openadsdk.core.widget.webview.a;

import a.b.a.g0;
import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.openadsdk.core.e.p;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.multipro.d.a;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TmplDbHelper.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static volatile c f2854a;

    /* renamed from: c  reason: collision with root package name */
    private LruCache<String, p> f2856c = new LruCache<String, p>(524288) { // from class: com.bytedance.sdk.openadsdk.core.widget.webview.a.c.1
        /* renamed from: ًًًٌٍُُُِّّّْْْٜٕٕٟٕٜٖٟٕٜٖٖٞٞٛٔٛٓٓٔٞٙٝٗٚ  reason: not valid java name and contains not printable characters */
        private static String m1881(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61762));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26583));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38174));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍٍٍَََُّّّْْْْْٖٜٕٜٜٖٖٟٕٕٗٞٝٙ٘ٛٛٔٗٛٙٛٔٚ  reason: not valid java name and contains not printable characters */
        private static int m1882(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 461785087;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public int sizeOf(String str, p pVar) {
            int i2 = 0;
            if (pVar != null) {
                if (!TextUtils.isEmpty(pVar.b())) {
                    try {
                        i2 = 0 + pVar.b().getBytes().length;
                    } catch (Throwable unused) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.c())) {
                    try {
                        i2 += pVar.c().getBytes().length;
                    } catch (Throwable unused2) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.a())) {
                    try {
                        i2 += pVar.a().getBytes().length;
                    } catch (Throwable unused3) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.d())) {
                    try {
                        i2 += pVar.d().getBytes().length;
                    } catch (Throwable unused4) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.f())) {
                    try {
                        i2 += pVar.f().getBytes().length;
                    } catch (Throwable unused5) {
                    }
                }
                if (!TextUtils.isEmpty(pVar.e())) {
                    try {
                        i2 += pVar.e().getBytes().length;
                    } catch (Throwable unused6) {
                    }
                }
            }
            return i2 > 0 ? i2 : super.sizeOf(str, pVar);
        }
    };

    /* renamed from: b  reason: collision with root package name */
    private Set<String> f2855b = Collections.synchronizedSet(new HashSet());

    private c() {
    }

    public static c a() {
        if (f2854a == null) {
            synchronized (c.class) {
                if (f2854a == null) {
                    f2854a = new c();
                }
            }
        }
        return f2854a;
    }

    public static String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(m1880("灌샫춡ﾾ灛샼췄ﾫ灎샻춨ﾺ瀯샰춢\uffdf灁샶춰\uffdf灊샡춭ﾬ灛샪췄").intern());
        sb.append(m1880("灻샜춉ﾏ灣샘춐ﾚ灐생춍ﾙ灩").intern());
        sb.append(m1880("瀯삑춻ﾖ火삙춭ﾱ灛샼춣ﾺ灝삙춴ﾭ灆샴춥ﾭ灖삙춯ﾺ灖삙춥ﾪ灛샶춭ﾱ灌샫춡ﾲ灊샷춰ￓ").intern());
        sb.append(m1880("災샐춐").intern());
        String intern = m1880("瀯샭춡ﾧ灛삙췈").intern();
        sb.append(intern);
        sb.append(m1880("灦생").intern());
        sb.append(m1880("瀯샭춡ﾧ灛삙춱ﾱ灆샨춱ﾺ瀣").intern());
        sb.append(m1880("灢생췑").intern());
        sb.append(intern);
        sb.append(m1880("灺샋춈").intern());
        String intern2 = m1880("瀯샭춡ﾧ灛삙췈\uffdf").intern();
        sb.append(intern2);
        sb.append(m1880("火샘춐ﾞ").intern());
        sb.append(intern2);
        sb.append(m1880("灹샜춖ﾌ灦샖춊").intern());
        sb.append(m1880("瀯샭춡ﾧ灛").intern());
        sb.append(m1880("瀦").intern());
        return sb.toString();
    }

    private boolean d() {
        Long l;
        boolean b2 = b.b();
        String intern = m1880("灼색춻ﾋ灪샔추ﾓ灮샍춁ﾠ火샜춈ﾚ灻샜").intern();
        String intern2 = m1880("火샜춈ﾚ灻샜춻ﾋ灦샔춁").intern();
        if (b2) {
            l = Long.valueOf(a.a(intern, intern2, 0L));
        } else {
            l = Long.valueOf(e().getLong(intern2, 0L));
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - l.longValue() < t.T_MS_WEEK) {
            return false;
        }
        if (b.b()) {
            a.a(intern, intern2, Long.valueOf(currentTimeMillis));
            return true;
        }
        e().edit().putLong(intern2, currentTimeMillis);
        return true;
    }

    private SharedPreferences e() {
        return n.a().getSharedPreferences(m1880("灼색춻ﾋ灪샔추ﾓ灮샍춁ﾠ火샜춈ﾚ灻샜").intern(), 0);
    }

    /* renamed from: ٌٌٍٍََََُِّّْْٜٟٖٕٟٖٔٞٚٚ٘ٞ٘٘ٓٔٚٚٝٙٗ٘ٞٝٓٔ  reason: not valid java name and contains not printable characters */
    private static int m1879(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-616532740);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍَُِِّّْْْٖٖٖٕٜٟٕٖٖٗٓٝٚٔٔٝٞٔٚٔٛٔٞٙٚ٘  reason: not valid java name and contains not printable characters */
    private static String m1880(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28687));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49337));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52708));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    @g0
    public List<p> b() {
        ArrayList arrayList = new ArrayList();
        Cursor a2 = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), m1880("灻샜춉ﾏ灣샘춐ﾚ灐생춍ﾙ灩").intern(), null, null, null, null, null, null);
        if (a2 != null) {
            while (a2.moveToNext()) {
                try {
                    String string = a2.getString(a2.getColumnIndex(m1880("災샐춐").intern()));
                    String string2 = a2.getString(a2.getColumnIndex(m1880("灦생").intern()));
                    String string3 = a2.getString(a2.getColumnIndex(m1880("灢생췑").intern()));
                    String string4 = a2.getString(a2.getColumnIndex(m1880("灺샋춈").intern()));
                    String string5 = a2.getString(a2.getColumnIndex(m1880("火샘춐ﾞ").intern()));
                    arrayList.add(new p().a(string).b(string2).c(string3).d(string4).e(string5).f(a2.getString(a2.getColumnIndex(m1880("灹샜춖ﾌ灦샖춊").intern()))));
                    this.f2856c.put(string2, arrayList.get(arrayList.size() - 1));
                    this.f2855b.add(string2);
                } finally {
                    if (a2 != null) {
                        a2.close();
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        p pVar = this.f2856c.get(String.valueOf(str));
        if (pVar != null) {
            return pVar;
        }
        Cursor a2 = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), m1880("灻샜춉ﾏ灣샘춐ﾚ灐생춍ﾙ灩").intern(), null, m1880("灦생췙\uffc0").intern(), new String[]{str}, null, null, null);
        if (a2 != null) {
            try {
                if (a2.moveToNext()) {
                    String string = a2.getString(a2.getColumnIndex(m1880("災샐춐").intern()));
                    String string2 = a2.getString(a2.getColumnIndex(m1880("灦생").intern()));
                    String string3 = a2.getString(a2.getColumnIndex(m1880("灢생췑").intern()));
                    String string4 = a2.getString(a2.getColumnIndex(m1880("灺샋춈").intern()));
                    p f2 = new p().a(string).b(string2).c(string3).d(string4).e(a2.getString(a2.getColumnIndex(m1880("火샘춐ﾞ").intern()))).f(a2.getString(a2.getColumnIndex(m1880("灹샜춖ﾌ灦샖춊").intern())));
                    this.f2856c.put(string2, f2);
                    this.f2855b.add(string2);
                    return f2;
                } else if (a2 != null) {
                    a2.close();
                }
            } finally {
                if (a2 != null) {
                    a2.close();
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(p pVar) {
        if (!TextUtils.isEmpty(pVar.b())) {
            Cursor a2 = com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), m1880("灻샜춉ﾏ灣샘춐ﾚ灐생춍ﾙ灩").intern(), null, m1880("灦생췙\uffc0").intern(), new String[]{pVar.b()}, null, null, null);
            boolean z = a2 != null && a2.getCount() > 0;
            if (a2 != null) {
                try {
                    a2.close();
                } catch (Throwable unused) {
                }
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(m1880("災샐춐").intern(), pVar.a());
            contentValues.put(m1880("灦생").intern(), pVar.b());
            contentValues.put(m1880("灢생췑").intern(), pVar.c());
            contentValues.put(m1880("灺샋춈").intern(), pVar.d());
            contentValues.put(m1880("火샘춐ﾞ").intern(), pVar.e());
            contentValues.put(m1880("灹샜춖ﾌ灦샖춊").intern(), pVar.f());
            String intern = m1880("灻샜춉ﾏ灣샘춐ﾚ灐생춍ﾙ灩").intern();
            if (z) {
                com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), intern, contentValues, m1880("灦생췙\uffc0").intern(), new String[]{pVar.b()});
            } else {
                com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), intern, contentValues);
            }
            this.f2856c.put(pVar.b(), pVar);
            this.f2855b.add(pVar.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Set<String> set) {
        if (!(set == null || set.isEmpty() || !d())) {
            ArrayList arrayList = new ArrayList();
            for (String str : this.f2855b) {
                if (!set.contains(str)) {
                    arrayList.add(str);
                }
            }
            String[] strArr = new String[0];
            if (arrayList.size() > 0) {
                com.bytedance.sdk.openadsdk.multipro.a.a.a(n.a(), m1880("灻샜춉ﾏ灣샘춐ﾚ灐생춍ﾙ灩").intern(), m1880("灦생췙\uffc0").intern(), (String[]) arrayList.toArray(strArr));
            }
        }
    }
}
