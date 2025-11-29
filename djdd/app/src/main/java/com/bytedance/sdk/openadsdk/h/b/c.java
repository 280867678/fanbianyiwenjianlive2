package com.bytedance.sdk.openadsdk.h.b;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: VideoProxyDB.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    private static volatile c f3201b;

    /* renamed from: c  reason: collision with root package name */
    private final d f3203c;

    /* renamed from: e  reason: collision with root package name */
    private volatile SQLiteStatement f3205e;

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray<Map<String, a>> f3202a = new SparseArray<>(2);

    /* renamed from: d  reason: collision with root package name */
    private final Executor f3204d = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingDeque());

    private c(Context context) {
        this.f3203c = new d(StubApp.getOrigApplicationContext(context.getApplicationContext()));
        this.f3202a.put(0, new ConcurrentHashMap());
        this.f3202a.put(1, new ConcurrentHashMap());
    }

    /* renamed from: ًًًٍٍٍَِِِّّّّٖٜٖٜٟٜٓٓٞٓٔٞٞٔٝٙٝٚٞٓٞٞٞٔٙٗ  reason: not valid java name and contains not printable characters */
    private static int m2159(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 158396929;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍُُُُْْٜٕٜٟٜٖٕٖٕ٘٘ٞٝٗ٘ٚٚٔٛٗٔٞٙٝٞٙٓٔ  reason: not valid java name and contains not printable characters */
    private static String m2160(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40053));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34697));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34223));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private String b(int i2) {
        if (i2 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i2 << 1);
        sb.append(m2160("鱊").intern());
        for (int i3 = 1; i3 < i2; i3++) {
            sb.append(m2160("鱙螶").intern());
        }
        return sb.toString();
    }

    public static c a(Context context) {
        if (f3201b == null) {
            synchronized (c.class) {
                if (f3201b == null) {
                    f3201b = new c(context);
                }
            }
        }
        return f3201b;
    }

    public a a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, a> map = this.f3202a.get(i2);
        a aVar = map == null ? null : map.get(str);
        if (aVar != null) {
            return aVar;
        }
        try {
            Cursor query = this.f3203c.getReadableDatabase().query(m2160("鰃蟠藋ﾚ鰚蟖藇ﾋ鰁蟹藰ﾗ鰐蟨藋ﾚ鰇蟖藛").intern(), null, m2160("鰞蟬藖ￂ鱊螩藮ﾱ鰱螩藉ﾓ鰔蟮薒\uffc0").intern(), new String[]{str, String.valueOf(i2)}, null, null, null, m2160("鱄").intern());
            if (query != null) {
                if (query.getCount() > 0 && query.moveToNext()) {
                    aVar = new a(query.getString(query.getColumnIndex(m2160("鰞蟬藖").intern())), query.getString(query.getColumnIndex(m2160("鰘蟠藂ﾚ").intern())), query.getInt(query.getColumnIndex(m2160("鰖蟦藁ﾋ鰐蟧藛ﾳ鰐蟧藈ﾋ鰝").intern())), i2, query.getString(query.getColumnIndex(m2160("鰐蟱藛ﾍ鰔").intern())));
                }
                query.close();
            }
            if (!(aVar == null || map == null)) {
                map.put(str, aVar);
            }
            return aVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(final a aVar) {
        if (aVar != null) {
            Map<String, a> map = this.f3202a.get(aVar.f3189d);
            if (map != null) {
                map.put(aVar.f3186a, aVar);
            }
            this.f3204d.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.b.c.1
                /* renamed from: ًٌٌٌََُِِِِّّّّٕٟٕٖٖٟٟٔٔٚٗٗٓٙٚٓٞٔ٘ٛٚٞٚٙ٘  reason: not valid java name and contains not printable characters */
                private static String m2161(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 35056));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 5476));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 26983));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًٌٍٍََُِّّّّٕٜٜٟٜٖٖٕٚٚٓٝٗٙٝٔٙٚٞٙٗٛٙٗٞٝٓ  reason: not valid java name and contains not printable characters */
                private static int m2162(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-921382119);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (c.this.f3205e == null) {
                            c.this.f3205e = c.this.f3203c.getWritableDatabase().compileStatement(m2161("袹ᔪ椴ﾺ袢ᔰ楇ﾶ袾ᔰ椨\uffdf袆ᔍ椃ﾚ袟ᔻ椏ﾋ袄ᔔ椸ﾗ袕ᔅ椃ﾚ袂ᔻ椓\uffdf裘ᔏ椂ﾆ補ᔉ椎ﾒ袕ᕈ椄ﾐ袞ᔐ椂ﾑ袄ᔨ椂ﾑ袗ᔐ椏ￓ袖ᔈ椆ﾘ補ᔁ椟ﾋ袂ᔅ楎\uffdf袦ᔥ椫ﾪ袵ᔷ楏\uffc0補ᕛ楋\uffc0補ᕛ楋\uffc0裙").intern());
                        } else {
                            c.this.f3205e.clearBindings();
                        }
                        c.this.f3205e.bindString(1, aVar.f3186a);
                        c.this.f3205e.bindString(2, aVar.f3187b);
                        c.this.f3205e.bindLong(3, aVar.f3188c);
                        c.this.f3205e.bindLong(4, aVar.f3189d);
                        c.this.f3205e.bindString(5, aVar.f3190e);
                        c.this.f3205e.executeInsert();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    public void a(Collection<String> collection, int i2) {
        if (collection != null && !collection.isEmpty()) {
            String[] strArr = new String[collection.size() + 1];
            int i3 = -1;
            Map<String, a> map = this.f3202a.get(i2);
            for (String str : collection) {
                if (map != null) {
                    map.remove(str);
                }
                i3++;
                strArr[i3] = str;
            }
            strArr[i3 + 1] = String.valueOf(i2);
            try {
                SQLiteDatabase writableDatabase = this.f3203c.getWritableDatabase();
                String intern = m2160("鰃蟠藋ﾚ鰚蟖藇ﾋ鰁蟹藰ﾗ鰐蟨藋ﾚ鰇蟖藛").intern();
                writableDatabase.delete(intern, m2160("鰞蟬藖\uffdf鰼蟇薇").intern() + b(strArr.length) + m2160("鱜螩藮ﾱ鰱螩").intern() + m2160("鰓蟥藎ﾘ").intern() + m2160("鱈螶").intern(), strArr);
            } catch (Throwable unused) {
            }
        }
    }

    public void a(final int i2) {
        Map<String, a> map = this.f3202a.get(i2);
        if (map != null) {
            map.clear();
        }
        this.f3204d.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.h.b.c.2
            /* renamed from: ٌٌٌٌٍٍََََُِِّْٜٜٟٟٖٟٟٜٟٖٖٖٚٛٗٓٙٗٙٚٔٓٓ٘ٔ  reason: not valid java name and contains not printable characters */
            private static int m2163(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 2100316068;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٍََُِّٜٖٖٜٕٖٜٖٚٓٓٝٗٚٓٝٙ٘ٓٞ٘٘ٗٙٛٝٗٙٝٚ  reason: not valid java name and contains not printable characters */
            private static String m2164(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 9620));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 30505));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 13918));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    c.this.f3203c.getWritableDatabase().delete(m2164("◢着㘺ﾚ◻睶㘶ﾋ◠睙㘁ﾗ◱睈㘺ﾚ◦睶㘪").intern(), m2164("◲睅㘿ﾘ▩眖").intern(), new String[]{String.valueOf(i2)});
                } catch (Throwable unused) {
                }
            }
        });
    }
}
