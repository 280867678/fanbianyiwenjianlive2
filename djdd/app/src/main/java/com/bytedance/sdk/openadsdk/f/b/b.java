package com.bytedance.sdk.openadsdk.f.b;

import android.content.Context;
import android.database.Cursor;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.f.b.c;
import com.bytedance.sdk.openadsdk.multipro.a.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: LogStatsCache.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f3063a;

    /* renamed from: b  reason: collision with root package name */
    private Context f3064b;

    /* renamed from: c  reason: collision with root package name */
    private AtomicBoolean f3065c = new AtomicBoolean(false);

    private b() {
        b();
    }

    public static b a() {
        if (f3063a == null) {
            synchronized (b.class) {
                if (f3063a == null) {
                    f3063a = new b();
                }
            }
        }
        return f3063a;
    }

    /* renamed from: ًًًًًٌٍُُُُُِّّّْْْٖٖٟٕٟٟٟٔٞٙٝٔٛٔ٘ٙٗٗٚٚٞ  reason: not valid java name and contains not printable characters */
    private static String m2065(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48467));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14760));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34125));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٍٍٍَُُُِّّْْٕٟٜٜٕٜٝٚٙٙٔٙٓٙٙٚٗٗٓٝٞ  reason: not valid java name and contains not printable characters */
    private static int m2066(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1156776271);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void b() {
        if (!this.f3065c.get() && n.a() != null) {
            this.f3064b = n.a();
            this.f3065c.set(true);
        }
    }

    public synchronized void c() {
        if (!this.f3065c.get()) {
            b();
        } else {
            try {
                a.a(this.f3064b, m2065("봿㧇蔪ﾌ봧㧉蔹ﾌ").intern(), m2065("봡㧍蔹ﾍ봪㦈蕳ￂ뵬").intern(), new String[]{String.valueOf(5)});
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized List<c.a> d() {
        LinkedList linkedList = new LinkedList();
        if (!this.f3065c.get()) {
            b();
            return linkedList;
        }
        Cursor a2 = a.a(this.f3064b, m2065("봿㧇蔪ﾌ봧㧉蔹ﾌ").intern(), new String[]{m2065("봺㧌").intern(), m2065("봥㧉蔡ﾊ봶").intern()}, m2065("봡㧍蔹ﾍ봪㦈蕱\uffc0").intern(), new String[]{String.valueOf(5)}, null, null, null);
        if (a2 != null) {
            while (a2.moveToNext()) {
                try {
                    linkedList.add(new c.a(a2.getString(a2.getColumnIndex(m2065("봺㧌").intern())), new JSONObject(a2.getString(a2.getColumnIndex(m2065("봥㧉蔡ﾊ봶").intern())))));
                } catch (Exception unused) {
                }
            }
            if (a2 != null) {
                a2.close();
            }
        }
        return linkedList;
    }
}
