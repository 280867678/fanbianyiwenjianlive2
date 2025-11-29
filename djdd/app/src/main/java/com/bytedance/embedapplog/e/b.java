package com.bytedance.embedapplog.e;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.b.e;
import com.bytedance.embedapplog.c.h;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.util.g;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {

    /* renamed from: d  reason: collision with root package name */
    private static int f1441d;

    /* renamed from: e  reason: collision with root package name */
    private static String f1442e;

    /* renamed from: f  reason: collision with root package name */
    private static String f1443f;

    /* renamed from: g  reason: collision with root package name */
    private static String f1444g;

    /* renamed from: h  reason: collision with root package name */
    private static String f1445h;

    /* renamed from: i  reason: collision with root package name */
    static final HashMap<String, com.bytedance.embedapplog.e.a> f1446i = new HashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private final h f1447a;

    /* renamed from: b  reason: collision with root package name */
    private final i f1448b;

    /* renamed from: c  reason: collision with root package name */
    private final a f1449c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a extends SQLiteOpenHelper {
        a(@Nullable Context context, @Nullable String str, @Nullable SQLiteDatabase.CursorFactory cursorFactory, int i2) {
            super(context, str, cursorFactory, i2);
        }

        /* renamed from: ًًًًٌٌٌٍَََََُُْْْٕٟٟٜٟٖٖٕٓٓٚٚ٘ٓٗٓٚٚٙٙٙٗ  reason: not valid java name and contains not printable characters */
        private static String m675(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14726));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56002));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20354));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍَُُِِِّّّّْْْٟٖٟٟٖٖٜٕٚٔ٘ٔٙٙٝٞٚٝٗٝٔٙ٘  reason: not valid java name and contains not printable characters */
        private static int m676(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-150885624);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.beginTransaction();
                for (com.bytedance.embedapplog.e.a aVar : b.f1446i.values()) {
                    String c2 = aVar.c();
                    if (c2 != null) {
                        sQLiteDatabase.execSQL(c2);
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (Exception e2) {
                com.bytedance.embedapplog.util.h.a(e2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            onUpgrade(sQLiteDatabase, i2, i3);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            com.bytedance.embedapplog.util.h.d(m675("㧩\udaac俗ﾏ㧡\udab0俣ﾛ㧣\udaee侢").intern() + i2 + m675("㦪\udae2").intern() + i3, null);
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<com.bytedance.embedapplog.e.a> it = b.f1446i.values().iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.execSQL(m675("㧂\uda90俍ﾯ㦦\uda96促ﾽ㧊\uda87侢ﾶ㧀\udae2俇ﾧ㧏\uda91俖ﾬ㦦").intern() + it.next().d());
                }
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
            } catch (Exception e2) {
                com.bytedance.embedapplog.util.h.a(e2);
            }
            onCreate(sQLiteDatabase);
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        String intern = m673("\uda9b噽Ṋﾺ\uda8b噬Ḧￕ\udae8噾Ṕﾰ\uda85嘘").intern();
        sb.append(intern);
        sb.append(i.o);
        String intern2 = m673("\udae8噯Ṏﾺ\uda9a噽Ḧ").intern();
        sb.append(intern2);
        String intern3 = m673("\udaad噎ṣﾑ\udabc噧Ṩﾞ\udaa5噝").intern();
        sb.append(intern3);
        sb.append(m673("\udae8嘅ḹ\uffdf\udae8噹Ṉﾻ\udae8").intern());
        String intern4 = m673("\udaa5噗Ṩﾖ\udabc噗Ṵﾠ\udabb噌ṧﾋ\udabd噋").intern();
        sb.append(intern4);
        sb.append(m673("\udaf5嘇").intern());
        f1442e = sb.toString();
        f1443f = m673("\uda9d器Ṃﾾ\uda9c噽Ḧ").intern() + i.o + m673("\udae8噫ṃﾫ\udae8").intern() + m673("\udaa5噗Ṩﾖ\udabc噗Ṵﾠ\udaa6噍ṫ").intern() + m673("\udae8嘅ḹ\uffdf\uda9f噰ṃﾭ\uda8d嘘").intern() + intern3 + m673("\udae8嘅ḹ\uffdf\uda89噶Ṃ\uffdf").intern() + intern4 + m673("\udae8嘅ḹ").intern();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(intern);
        sb2.append(i.o);
        sb2.append(intern2);
        sb2.append(m673("\udaac噙Ṳﾚ").intern());
        sb2.append(m673("\udaf4嘇Ḧﾰ\uda9a噼ṃﾭ\udae8噺ṟ\uffdf").intern());
        String intern5 = m673("\udaa4噗ṥﾞ\udaa4噧Ṳﾖ\udaa5噝ṙﾒ\udabb").intern();
        sb2.append(intern5);
        sb2.append(m673("\udae8噴ṏﾲ\uda81噬Ḧ\uffc0").intern());
        f1444g = sb2.toString();
        f1445h = m673("\uda8c噽Ṋﾺ\uda9c噽Ḧﾹ\uda9a噷ṋ\uffdf").intern() + i.o + intern2 + intern5 + m673("\udae8嘄ḻ\uffdf\udaf7").intern();
        a(new h());
        a(new c());
        a(new e(null, false, null));
        a(new f());
        a(new j());
        a(new g());
        a(new d("", new JSONObject()));
        a(new i());
    }

    public b(Application application, i iVar, h hVar) {
        this.f1449c = new a(application, m673("\udaaa噜ṙﾚ\udaa5噚ṣﾛ\uda97噌ṣﾞ\uda97噙ṡﾚ\udaa6噌Ḩﾛ\udaaa").intern(), null, 29);
        this.f1448b = iVar;
        this.f1447a = hVar;
    }

    private String a(com.bytedance.embedapplog.e.a aVar, String str, int i2) {
        return m673("\uda9b噽Ṋﾺ\uda8b噬Ḧￕ\udae8噾Ṕﾰ\uda85嘘").intern() + aVar.d() + m673("\udae8噯Ṏﾺ\uda9a噽Ḧ").intern() + m673("\udabb噝ṵﾌ\udaa1噗Ṩﾠ\udaa1噜").intern() + m673("\udaf5嘟").intern() + str + m673("\udaef嘘ṉﾭ\uda8c噽Ṕ\uffdf\uda8a噡Ḧ").intern() + m673("\udaa4噗ṥﾞ\udaa4噧Ṳﾖ\udaa5噝ṙﾒ\udabb").intern() + m673("\udae8噴ṏﾲ\uda81噬Ḧ").intern() + i2;
    }

    /* renamed from: ًًًٌٌٍَُُُُِّْْٜٖٟٖٕٗٛٞٛٗٙٝٔٔٝٚٔٝٙٞٓٚ٘ٛٙ  reason: not valid java name and contains not printable characters */
    private static String m673(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56008));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 22072));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7686));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًًًٌٍُِِّْٜٖٕٖٕٖٗٝٗٚٓٞٛٓ٘ٓٙٗٗ٘ٚٓٝٞٔٝ  reason: not valid java name and contains not printable characters */
    private static int m674(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-408139630);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private String a(com.bytedance.embedapplog.e.a aVar, String str, long j2) {
        return m673("\uda8c噽Ṋﾺ\uda9c噽Ḧﾹ\uda9a噷ṋ\uffdf").intern() + aVar.d() + m673("\udae8噯Ṏﾺ\uda9a噽Ḧ").intern() + m673("\udabb噝ṵﾌ\udaa1噗Ṩﾠ\udaa1噜").intern() + m673("\udaf5嘟").intern() + str + m673("\udaef嘘ṇﾱ\uda8c嘘").intern() + m673("\udaa4噗ṥﾞ\udaa4噧Ṳﾖ\udaa5噝ṙﾒ\udabb").intern() + m673("\udaf4嘅").intern() + j2;
    }

    private String a(long j2, int i2) {
        return m673("\uda9d器Ṃﾾ\uda9c噽Ḧﾏ\udaa9噛ṭ\uffdf\uda9b噽Ṓ\uffdf\uda97噞ṧﾖ\udaa4嘅").intern() + i2 + m673("\udae8噯Ṏﾺ\uda9a噽Ḧ").intern() + m673("\udaa4噗ṥﾞ\udaa4噧Ṳﾖ\udaa5噝ṙﾒ\udabb").intern() + m673("\udaf5").intern() + j2;
    }

    private static void a(com.bytedance.embedapplog.e.a aVar) {
        f1446i.put(aVar.d(), aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a7, code lost:
        if (r6[2].length() <= 0) goto L_0x00a9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0085, code lost:
        if (r6[0].length() <= 0) goto L_0x0091;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0195 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0134 A[Catch: all -> 0x01a3, Exception -> 0x01a6, TRY_LEAVE, TryCatch #18 {Exception -> 0x01a6, all -> 0x01a3, blocks: (B:44:0x0131, B:46:0x0134), top: B:102:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(org.json.JSONObject r25, com.bytedance.embedapplog.e.f r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.e.b.a(org.json.JSONObject, com.bytedance.embedapplog.e.f, boolean):boolean");
    }

    private boolean a(f fVar, boolean z) {
        return !fVar.l && z;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0126 A[Catch: all -> 0x00ee, Exception -> 0x00f4, TRY_ENTER, TRY_LEAVE, TryCatch #15 {Exception -> 0x00f4, all -> 0x00ee, blocks: (B:13:0x00e0, B:24:0x0126, B:29:0x0130), top: B:139:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0130 A[Catch: all -> 0x00ee, Exception -> 0x00f4, TRY_ENTER, TRY_LEAVE, TryCatch #15 {Exception -> 0x00f4, all -> 0x00ee, blocks: (B:13:0x00e0, B:24:0x0126, B:29:0x0130), top: B:139:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01c8 A[Catch: all -> 0x0188, Exception -> 0x018e, TRY_ENTER, TryCatch #18 {Exception -> 0x018e, all -> 0x0188, blocks: (B:36:0x0183, B:50:0x01c8, B:54:0x01e3), top: B:133:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0213 A[Catch: all -> 0x02ae, Exception -> 0x02b0, TryCatch #20 {Exception -> 0x02b0, all -> 0x02ae, blocks: (B:58:0x020b, B:59:0x0210, B:61:0x0213, B:63:0x022b, B:65:0x022f, B:69:0x023a, B:79:0x027f, B:80:0x029a), top: B:129:0x020b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(org.json.JSONObject r48) {
        /*
            Method dump skipped, instructions count: 764
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.e.b.a(org.json.JSONObject):boolean");
    }

    public void a(Context context, JSONObject jSONObject) {
        if (g.d()) {
            g gVar = (g) f1446i.get(m673("\udab8噙ṥﾔ").intern());
            long a2 = a(jSONObject, gVar);
            if (a2 <= 0) {
                g.e();
            } else if (a(context, gVar)) {
                a(a2);
            } else {
                if (com.bytedance.embedapplog.util.h.f1489b) {
                    com.bytedance.embedapplog.util.h.a(m673("\udabb嘘ṵﾊ\udaab噛Ḽﾙ\udaa9噑Ṫ").intern(), null);
                }
                g.b();
            }
        }
    }

    public void a(Context context) {
        if (f1441d > 0) {
            g gVar = new g();
            int i2 = f1441d;
            e eVar = new e(m673("\udaaa噙Ṱￍ\udaaa噧ṫﾐ\udaa6噑Ṳﾐ\udaba").intern(), true, new i(m673("\udaac噚ṙﾒ\udaa7噖ṯﾋ\udaa7噊").intern(), m673("\udaac噚ṙﾙ\udaa9噑Ṫ").intern(), i2).f().toString());
            if (e.e() != null) {
                e.e().a(eVar);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(eVar.f());
            gVar.a(System.currentTimeMillis(), this.f1448b.a(), null, null, null, null, jSONArray, null);
            if (a(context, gVar)) {
                f1441d -= i2;
            }
        }
    }

    private void a(long j2) {
        if (j2 > 0) {
            com.bytedance.embedapplog.util.h.a(m673("\udaac嘘ṵﾊ\udaab噛Ḽﾒ\udaa9噀Ṓﾌ\udae8嘅").intern() + j2, null);
            this.f1449c.getWritableDatabase().execSQL(f1445h, new String[]{String.valueOf(j2)});
        }
    }

    private boolean a(Context context, g gVar) {
        return com.bytedance.embedapplog.d.a.a(new String[]{com.bytedance.embedapplog.d.b.b(context, this.f1448b.a())}, AppLog.toEncryptByte(gVar.f().toString()), this.f1447a) == 200;
    }

    private long a(JSONObject jSONObject, g gVar) {
        Throwable th;
        long j2;
        Exception e2;
        i iVar = (i) f1446i.get(i.o);
        JSONArray jSONArray = new JSONArray();
        SQLiteDatabase sQLiteDatabase = null;
        e eVar = new e(m673("\udaaa噙Ṱￍ\udaaa噧ṫﾐ\udaa6噑Ṳﾐ\udaba").intern(), true, null);
        StringBuilder sb = new StringBuilder();
        sb.append(m673("\uda93").intern());
        try {
            try {
                sQLiteDatabase = this.f1449c.getWritableDatabase();
                try {
                    try {
                        sQLiteDatabase.beginTransaction();
                        Cursor rawQuery = sQLiteDatabase.rawQuery(f1444g, new String[]{String.valueOf(g.a()), String.valueOf(200)});
                        j2 = 0;
                        while (rawQuery.moveToNext()) {
                            try {
                                iVar.a(rawQuery);
                                JSONObject f2 = iVar.f();
                                eVar.f1455i = f2.toString();
                                if (e.e() != null) {
                                    e.e().a(eVar);
                                }
                                if (iVar.f1434a > j2) {
                                    j2 = iVar.f1434a;
                                }
                                sb.append(f2.toString());
                                sb.append(m673("\udae4").intern());
                                jSONArray.put(eVar.f());
                            } catch (Exception e3) {
                                e2 = e3;
                                sQLiteDatabase = sQLiteDatabase;
                                com.bytedance.embedapplog.util.h.a(e2);
                                if (sQLiteDatabase != null) {
                                    try {
                                        sQLiteDatabase.endTransaction();
                                    } catch (Exception e4) {
                                        com.bytedance.embedapplog.util.h.a(e4);
                                    }
                                }
                                return j2;
                            }
                        }
                        sb.append(m673("\uda95").intern());
                        rawQuery.close();
                        if (com.bytedance.embedapplog.util.h.f1489b) {
                            com.bytedance.embedapplog.util.h.a(m673("\udab8嘘ṵﾊ\udaab噛Ḽ").intern() + sb.toString(), null);
                        }
                        gVar.a(System.currentTimeMillis(), jSONObject, null, null, null, null, jSONArray, null);
                        sQLiteDatabase.setTransactionSuccessful();
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Exception e5) {
                                com.bytedance.embedapplog.util.h.a(e5);
                            }
                        }
                        return j2;
                    } catch (Throwable th2) {
                        th = th2;
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Exception e6) {
                                com.bytedance.embedapplog.util.h.a(e6);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    e2 = e7;
                    j2 = 0;
                }
            } catch (Exception e8) {
                e2 = e8;
                j2 = 0;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private int a(com.bytedance.embedapplog.e.a[] aVarArr, int i2, SQLiteDatabase sQLiteDatabase, String str, JSONArray[] jSONArrayArr) {
        int i3 = 0;
        while (i3 < i2) {
            i3++;
            jSONArrayArr[i3] = null;
        }
        int i4 = 200;
        while (i4 > 0 && i3 < aVarArr.length) {
            jSONArrayArr[i3] = a(sQLiteDatabase, aVarArr[i3], str, i4);
            i4 -= jSONArrayArr[i3].length();
            if (i4 > 0) {
                i3++;
            }
        }
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
        if (r14 == null) goto L_0x0076;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
        com.bytedance.embedapplog.util.h.a(m673("\udab9噍ṣﾍ\udab1噽Ṱﾚ\udaa6噌Ḫ\uffdf").intern() + r12 + r0 + r1.length() + r0 + r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a2, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONArray a(android.database.sqlite.SQLiteDatabase r11, com.bytedance.embedapplog.e.a r12, java.lang.String r13, int r14) {
        /*
            r10 = this;
            java.lang.String r0 = "\udae4嘘"
            java.lang.String r0 = m673(r0)
            java.lang.String r0 = r0.intern()
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            r2 = 0
            r4 = 0
            java.lang.String r14 = r10.a(r12, r13, r14)     // Catch: all -> 0x006d
            android.database.Cursor r14 = r11.rawQuery(r14, r4)     // Catch: all -> 0x006d
            r5 = r2
        L_0x001b:
            boolean r7 = r14.moveToNext()     // Catch: all -> 0x006b
            if (r7 == 0) goto L_0x005a
            r12.a(r14)     // Catch: all -> 0x006b
            boolean r7 = com.bytedance.embedapplog.util.h.f1489b     // Catch: all -> 0x006b
            if (r7 == 0) goto L_0x004a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x006b
            r7.<init>()     // Catch: all -> 0x006b
            java.lang.String r8 = "\udab9噍ṣﾍ\udab1噽Ṱﾑ\udaad噌ṏﾑ\udaa6噝Ṵￓ\udae8"
            java.lang.String r8 = m673(r8)     // Catch: all -> 0x006b
            java.lang.String r8 = r8.intern()     // Catch: all -> 0x006b
            r7.append(r8)     // Catch: all -> 0x006b
            r7.append(r13)     // Catch: all -> 0x006b
            r7.append(r0)     // Catch: all -> 0x006b
            r7.append(r12)     // Catch: all -> 0x006b
            java.lang.String r7 = r7.toString()     // Catch: all -> 0x006b
            com.bytedance.embedapplog.util.h.a(r7, r4)     // Catch: all -> 0x006b
        L_0x004a:
            org.json.JSONObject r7 = r12.f()     // Catch: all -> 0x006b
            r1.put(r7)     // Catch: all -> 0x006b
            long r7 = r12.f1434a     // Catch: all -> 0x006b
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 <= 0) goto L_0x001b
            long r5 = r12.f1434a     // Catch: all -> 0x006b
            goto L_0x001b
        L_0x005a:
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 <= 0) goto L_0x0065
            java.lang.String r13 = r10.a(r12, r13, r5)     // Catch: all -> 0x006b
            r11.execSQL(r13)     // Catch: all -> 0x006b
        L_0x0065:
            if (r14 == 0) goto L_0x0076
        L_0x0067:
            r14.close()
            goto L_0x0076
        L_0x006b:
            r11 = move-exception
            goto L_0x0070
        L_0x006d:
            r11 = move-exception
            r5 = r2
            r14 = r4
        L_0x0070:
            com.bytedance.embedapplog.util.h.a(r11)     // Catch: all -> 0x00a3
            if (r14 == 0) goto L_0x0076
            goto L_0x0067
        L_0x0076:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r13 = "\udab9噍ṣﾍ\udab1噽Ṱﾚ\udaa6噌Ḫ\uffdf"
            java.lang.String r13 = m673(r13)
            java.lang.String r13 = r13.intern()
            r11.append(r13)
            r11.append(r12)
            r11.append(r0)
            int r12 = r1.length()
            r11.append(r12)
            r11.append(r0)
            r11.append(r5)
            java.lang.String r11 = r11.toString()
            com.bytedance.embedapplog.util.h.a(r11, r4)
            return r1
        L_0x00a3:
            r11 = move-exception
            if (r14 == 0) goto L_0x00a9
            r14.close()
        L_0x00a9:
            goto L_0x00ab
        L_0x00aa:
            throw r11
        L_0x00ab:
            goto L_0x00aa
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.e.b.a(android.database.sqlite.SQLiteDatabase, com.bytedance.embedapplog.e.a, java.lang.String, int):org.json.JSONArray");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
        if (r8 == null) goto L_0x0089;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008d, code lost:
        if (r3.length() <= 0) goto L_0x00b7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
        if (r6 <= 1000) goto L_0x0096;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
        r6 = 1000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0097, code lost:
        r13.f1470i = r6;
        r13.f1436c = r12.f1436c;
        r13.f1434a = r12.f1434a;
        r13.f1471j = (r12.f1434a + r6) / 1000;
        r13.f1435b = com.bytedance.embedapplog.b.k.a(r11.f1447a);
        r13.f1438e = r12.f1438e;
        r13.f1439f = r12.f1439f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b9, code lost:
        if (com.bytedance.embedapplog.util.h.f1489b == false) goto L_0x00e1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
        com.bytedance.embedapplog.util.h.a(m673("\udab9噍ṣﾍ\udab1器ṧﾘ\udaad嘔Ḧ").intern() + r13 + r0 + r3.length(), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e1, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private org.json.JSONArray a(com.bytedance.embedapplog.e.f r12, com.bytedance.embedapplog.e.j r13, com.bytedance.embedapplog.e.h r14, android.database.sqlite.SQLiteDatabase r15) {
        /*
            r11 = this;
            java.lang.String r0 = "\udae4嘘"
            java.lang.String r0 = m673(r0)
            java.lang.String r0 = r0.intern()
            r1 = 1
            java.lang.String[] r2 = new java.lang.String[r1]
            java.lang.String r3 = r12.f1436c
            r4 = 0
            r2[r4] = r3
            org.json.JSONArray r3 = new org.json.JSONArray
            r3.<init>()
            r5 = 0
            r6 = 0
            java.lang.String r8 = "\uda9b噽Ṋﾺ\uda8b噬Ḧￕ\udae8噾Ṕﾰ\uda85嘘Ṷﾞ\udaaf噝Ḧﾨ\uda80噽Ṕﾺ\udae8噋ṣﾌ\udabb噑ṩﾑ\uda97噑Ṣￂ\udaf7嘘Ṋﾶ\uda85噱Ṓ\uffdf\udafd嘈Ḷ"
            java.lang.String r8 = m673(r8)     // Catch: all -> 0x0081
            java.lang.String r8 = r8.intern()     // Catch: all -> 0x0081
            android.database.Cursor r8 = r15.rawQuery(r8, r2)     // Catch: all -> 0x0081
        L_0x0028:
            boolean r9 = r8.moveToNext()     // Catch: all -> 0x007f
            if (r9 == 0) goto L_0x006a
            r14.a(r8)     // Catch: all -> 0x007f
            boolean r4 = com.bytedance.embedapplog.util.h.f1489b     // Catch: all -> 0x007f
            if (r4 == 0) goto L_0x0057
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x007f
            r4.<init>()     // Catch: all -> 0x007f
            java.lang.String r9 = "\udab9噍ṣﾍ\udab1器ṧﾘ\udaad噱Ṩﾑ\udaad噊Ḫ\uffdf"
            java.lang.String r9 = m673(r9)     // Catch: all -> 0x007f
            java.lang.String r9 = r9.intern()     // Catch: all -> 0x007f
            r4.append(r9)     // Catch: all -> 0x007f
            r4.append(r2)     // Catch: all -> 0x007f
            r4.append(r0)     // Catch: all -> 0x007f
            r4.append(r14)     // Catch: all -> 0x007f
            java.lang.String r4 = r4.toString()     // Catch: all -> 0x007f
            com.bytedance.embedapplog.util.h.a(r4, r5)     // Catch: all -> 0x007f
        L_0x0057:
            boolean r4 = r14.i()     // Catch: all -> 0x007f
            if (r4 == 0) goto L_0x0065
            org.json.JSONObject r4 = r14.f()     // Catch: all -> 0x007f
            r3.put(r4)     // Catch: all -> 0x007f
            goto L_0x0068
        L_0x0065:
            long r9 = r14.f1464i     // Catch: all -> 0x007f
            long r6 = r6 + r9
        L_0x0068:
            r4 = 1
            goto L_0x0028
        L_0x006a:
            if (r4 == 0) goto L_0x0079
            java.lang.String r14 = "\uda8c噽Ṋﾺ\uda9c噽Ḧﾹ\uda9a噷ṋ\uffdf\udab8噙ṡﾚ\udae8噯Ṏﾺ\uda9a噽Ḧﾌ\udaad噋ṵﾖ\udaa7噖ṙﾖ\udaac嘅ḹ"
            java.lang.String r14 = m673(r14)     // Catch: all -> 0x007f
            java.lang.String r14 = r14.intern()     // Catch: all -> 0x007f
            r15.execSQL(r14, r2)     // Catch: all -> 0x007f
        L_0x0079:
            if (r8 == 0) goto L_0x0089
        L_0x007b:
            r8.close()
            goto L_0x0089
        L_0x007f:
            r14 = move-exception
            goto L_0x0083
        L_0x0081:
            r14 = move-exception
            r8 = r5
        L_0x0083:
            com.bytedance.embedapplog.util.h.a(r14)     // Catch: all -> 0x00e2
            if (r8 == 0) goto L_0x0089
            goto L_0x007b
        L_0x0089:
            int r14 = r3.length()
            if (r14 <= 0) goto L_0x00b7
            r14 = 1000(0x3e8, double:4.94E-321)
            int r1 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r1 <= 0) goto L_0x0096
            goto L_0x0097
        L_0x0096:
            r6 = r14
        L_0x0097:
            r13.f1470i = r6
            java.lang.String r1 = r12.f1436c
            r13.f1436c = r1
            long r1 = r12.f1434a
            r13.f1434a = r1
            long r1 = r12.f1434a
            long r1 = r1 + r6
            long r1 = r1 / r14
            r13.f1471j = r1
            com.bytedance.embedapplog.c.h r14 = r11.f1447a
            long r14 = com.bytedance.embedapplog.b.k.a(r14)
            r13.f1435b = r14
            java.lang.String r14 = r12.f1438e
            r13.f1438e = r14
            java.lang.String r12 = r12.f1439f
            r13.f1439f = r12
        L_0x00b7:
            boolean r12 = com.bytedance.embedapplog.util.h.f1489b
            if (r12 == 0) goto L_0x00e1
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r14 = "\udab9噍ṣﾍ\udab1器ṧﾘ\udaad嘔Ḧ"
            java.lang.String r14 = m673(r14)
            java.lang.String r14 = r14.intern()
            r12.append(r14)
            r12.append(r13)
            r12.append(r0)
            int r13 = r3.length()
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            com.bytedance.embedapplog.util.h.a(r12, r5)
        L_0x00e1:
            return r3
        L_0x00e2:
            r12 = move-exception
            if (r8 == 0) goto L_0x00e8
            r8.close()
        L_0x00e8:
            goto L_0x00ea
        L_0x00e9:
            throw r12
        L_0x00ea:
            goto L_0x00e9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.e.b.a(com.bytedance.embedapplog.e.f, com.bytedance.embedapplog.e.j, com.bytedance.embedapplog.e.h, android.database.sqlite.SQLiteDatabase):org.json.JSONArray");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        com.bytedance.embedapplog.util.h.a(m673("\udab9噍ṣﾍ\udab1器ṧﾜ\udaa3嘔Ḧ").intern() + r0.size() + m673("\udae4嘘").intern() + r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007e, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003f, code lost:
        if (r3 != null) goto L_0x004b;
     */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList<com.bytedance.embedapplog.e.g> a() {
        /*
            r5 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap<java.lang.String, com.bytedance.embedapplog.e.a> r1 = com.bytedance.embedapplog.e.b.f1446i
            java.lang.String r2 = "\udab8噙ṥﾔ"
            java.lang.String r2 = m673(r2)
            java.lang.String r2 = r2.intern()
            java.lang.Object r1 = r1.get(r2)
            com.bytedance.embedapplog.e.g r1 = (com.bytedance.embedapplog.e.g) r1
            r2 = 0
            com.bytedance.embedapplog.e.b$a r3 = r5.f1449c     // Catch: all -> 0x0044
            android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()     // Catch: all -> 0x0044
            java.lang.String r4 = "\uda9b噽Ṋﾺ\uda8b噬Ḧￕ\udae8噾Ṕﾰ\uda85嘘Ṷﾞ\udaab噓Ḧﾰ\uda9a噼ṃﾭ\udae8噺ṟ\uffdf\udaa4噗ṥﾞ\udaa4噧Ṳﾖ\udaa5噝ṙﾒ\udabb嘘Ṃﾺ\uda9b噻Ḫﾠ\udaae噍Ṫﾓ\udae8噼ṃﾬ\uda8b嘘Ṋﾶ\uda85噱Ṓ\uffdf\udafa"
            java.lang.String r4 = m673(r4)     // Catch: all -> 0x0044
            java.lang.String r4 = r4.intern()     // Catch: all -> 0x0044
            android.database.Cursor r3 = r3.rawQuery(r4, r2)     // Catch: all -> 0x0044
        L_0x002c:
            boolean r4 = r3.moveToNext()     // Catch: all -> 0x0042
            if (r4 == 0) goto L_0x003f
            com.bytedance.embedapplog.e.a r1 = r1.clone()     // Catch: all -> 0x0042
            com.bytedance.embedapplog.e.g r1 = (com.bytedance.embedapplog.e.g) r1     // Catch: all -> 0x0042
            r1.a(r3)     // Catch: all -> 0x0042
            r0.add(r1)     // Catch: all -> 0x0042
            goto L_0x002c
        L_0x003f:
            if (r3 == 0) goto L_0x004e
            goto L_0x004b
        L_0x0042:
            r1 = move-exception
            goto L_0x0046
        L_0x0044:
            r1 = move-exception
            r3 = r2
        L_0x0046:
            com.bytedance.embedapplog.util.h.a(r1)     // Catch: all -> 0x007f
            if (r3 == 0) goto L_0x004e
        L_0x004b:
            r3.close()
        L_0x004e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "\udab9噍ṣﾍ\udab1器ṧﾜ\udaa3嘔Ḧ"
            java.lang.String r3 = m673(r3)
            java.lang.String r3 = r3.intern()
            r1.append(r3)
            int r3 = r0.size()
            r1.append(r3)
            java.lang.String r3 = "\udae4嘘"
            java.lang.String r3 = m673(r3)
            java.lang.String r3 = r3.intern()
            r1.append(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            com.bytedance.embedapplog.util.h.a(r1, r2)
            return r0
        L_0x007f:
            r0 = move-exception
            if (r3 == 0) goto L_0x0085
            r3.close()
        L_0x0085:
            goto L_0x0087
        L_0x0086:
            throw r0
        L_0x0087:
            goto L_0x0086
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.e.b.a():java.util.ArrayList");
    }

    public void a(ArrayList<g> arrayList, ArrayList<g> arrayList2) {
        com.bytedance.embedapplog.util.h.a(m673("\udabb噝Ṳﾭ\udaad噋ṳﾓ\udabc嘔Ḧ").intern() + arrayList + m673("\udae4嘘").intern() + arrayList2, null);
        HashMap<String, Integer> hashMap = new HashMap<>();
        HashMap hashMap2 = new HashMap();
        HashMap<String, Integer> hashMap3 = new HashMap<>();
        HashMap<String, Integer> hashMap4 = new HashMap<>();
        HashMap<String, Integer> hashMap5 = new HashMap<>();
        if (arrayList != null && arrayList.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (arrayList.get(i2).f1462j == 0) {
                    a(arrayList.get(i2), hashMap, true);
                } else {
                    a(arrayList.get(i2), hashMap4, false);
                }
            }
        }
        Iterator<g> it = arrayList2.iterator();
        while (it.hasNext()) {
            g next = it.next();
            int i3 = next.f1462j;
            if (i3 == 0) {
                HashMap<String, Integer> hashMap6 = (HashMap) hashMap2.get(Integer.valueOf(next.f1463k));
                if (hashMap6 == null) {
                    hashMap6 = new HashMap<>();
                    hashMap2.put(Integer.valueOf(next.f1463k), hashMap6);
                }
                a(next, hashMap6, false);
            } else if (i3 + 1 > 5) {
                a(next, hashMap3, false);
                arrayList.add(next);
                it.remove();
            } else {
                a(next, hashMap5, false);
            }
        }
        try {
            SQLiteDatabase writableDatabase = this.f1449c.getWritableDatabase();
            writableDatabase.beginTransaction();
            Iterator<g> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                writableDatabase.execSQL(m673("\uda8c噽Ṋﾺ\uda9c噽Ḧﾹ\uda9a噷ṋ\uffdf\udab8噙ṥﾔ\udae8噯Ṏﾺ\uda9a噽Ḧﾓ\udaa7噛ṧﾓ\uda97噌ṯﾒ\udaad噧ṫﾌ\udaf5嘇").intern(), new String[]{String.valueOf(it2.next().f1434a)});
            }
            Iterator<g> it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                g next2 = it3.next();
                long j2 = next2.f1434a;
                int i4 = next2.f1462j + 1;
                next2.f1462j = i4;
                writableDatabase.execSQL(a(j2, i4));
            }
            for (Integer num : hashMap2.keySet()) {
                a((HashMap) hashMap2.get(num), writableDatabase, String.valueOf(num));
            }
            a(hashMap, writableDatabase, m673("\udabb噍ṥﾜ\udaad噋ṵ").intern());
            a(hashMap4, writableDatabase, m673("\udaba噝Ṳﾍ\udab1噧ṵﾊ\udaab噛ṣﾌ\udabb").intern());
            a(hashMap3, writableDatabase, m673("\udaf9嘋").intern());
            a(hashMap5, writableDatabase, m673("\udafa嘊").intern());
            writableDatabase.setTransactionSuccessful();
            if (writableDatabase != null) {
                writableDatabase.endTransaction();
            }
        } catch (Exception e2) {
            com.bytedance.embedapplog.util.h.a(e2);
        }
    }

    private void a(g gVar, HashMap<String, Integer> hashMap, boolean z) {
        int random;
        String intern = m673("\udaad噎ṣﾑ\udabc").intern();
        String intern2 = m673("\udaa4噗ṡﾠ\udaac噙Ṳﾞ").intern();
        String intern3 = m673("\udabc噝Ṵﾒ\udaa1噖ṧﾋ\udaad").intern();
        String intern4 = m673("\udaa4噙ṳﾑ\udaab噐").intern();
        try {
            JSONObject jSONObject = new JSONObject(gVar.i());
            JSONArray optJSONArray = jSONObject.optJSONArray(intern4);
            JSONArray optJSONArray2 = jSONObject.optJSONArray(intern3);
            if (optJSONArray != null || optJSONArray2 != null || !z || (random = ((int) (Math.random() * 100.0d)) + 1) <= AppLog.getSuccRate()) {
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    hashMap.put(intern4, Integer.valueOf(optJSONArray.length()));
                }
                if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                    hashMap.put(intern3, Integer.valueOf(optJSONArray2.length()));
                }
                JSONArray optJSONArray3 = jSONObject.optJSONArray(intern2);
                if (optJSONArray3 != null && optJSONArray3.length() > 0) {
                    hashMap.put(intern2, Integer.valueOf(optJSONArray3.length()));
                }
                JSONArray optJSONArray4 = jSONObject.optJSONArray(intern);
                if (optJSONArray4 != null && optJSONArray4.length() > 0) {
                    for (int i2 = 0; i2 < optJSONArray4.length(); i2++) {
                        JSONObject jSONObject2 = optJSONArray4.getJSONObject(i2);
                        String str = "" + jSONObject2.optString(m673("\udabc噙ṡ").intern()) + jSONObject2.optString(m673("\udaa4噙Ṥﾚ\udaa4").intern());
                        Integer num = hashMap.get(str);
                        hashMap.put(str, Integer.valueOf(num == null ? 1 : num.intValue() + 1));
                    }
                }
                JSONArray optJSONArray5 = jSONObject.optJSONArray(m673("\udaad噎ṣﾑ\udabc噧Ṱￌ").intern());
                if (optJSONArray5 != null && optJSONArray5.length() > 0) {
                    for (int i3 = 0; i3 < optJSONArray5.length(); i3++) {
                        String optString = optJSONArray5.getJSONObject(i3).optString(intern);
                        Integer num2 = hashMap.get(optString);
                        hashMap.put(optString, Integer.valueOf(num2 == null ? 1 : num2.intValue() + 1));
                    }
                }
            } else if (com.bytedance.embedapplog.util.h.f1489b) {
                com.bytedance.embedapplog.util.h.a(m673("\udaac噊ṩﾏ\udae8噝Ṱﾚ\udaa6噌Ḫﾌ\udabd噛ṥ\uffdf\udaba噙Ṳﾚ\udaf2").intern() + AppLog.getSuccRate() + m673("\udae4噊ṧﾑ\udaac噗ṫ\uffdf\udaa6噍ṫￅ").intern() + random, null);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void a(HashMap<String, Integer> hashMap, SQLiteDatabase sQLiteDatabase, String str) {
        if (!(hashMap == null || hashMap.size() == 0 || !g.c())) {
            ContentValues contentValues = null;
            for (String str2 : hashMap.keySet()) {
                Cursor rawQuery = sQLiteDatabase.rawQuery(f1442e, new String[]{str2, str});
                Integer num = hashMap.get(str2);
                if (com.bytedance.embedapplog.util.h.f1489b) {
                    com.bytedance.embedapplog.util.h.a(m673("\udaa1嘘ṵﾊ\udaab噛Ḽ").intern() + str2 + m673("\udae8噊Ḽ").intern() + str + m673("\udae8噛ṩﾊ\udaa6噌Ḽ").intern() + num + m673("\udae8噜ṧﾋ\udaad嘂").intern() + g.a(), null);
                }
                if (rawQuery.moveToNext()) {
                    sQLiteDatabase.execSQL(f1443f, new String[]{String.valueOf(rawQuery.getInt(8) + num.intValue()), str2, str});
                } else {
                    i iVar = new i(str2, str, num.intValue());
                    String d2 = iVar.d();
                    contentValues = iVar.b(contentValues);
                    sQLiteDatabase.insert(d2, null, contentValues);
                }
                rawQuery.close();
            }
        }
    }

    public void a(@NonNull ArrayList<com.bytedance.embedapplog.e.a> arrayList) {
        Throwable th;
        SQLiteDatabase sQLiteDatabase;
        com.bytedance.embedapplog.util.h.a(m673("\udabb噙Ṱﾚ\udae4嘘").intern() + arrayList.toString(), null);
        try {
            try {
                sQLiteDatabase = this.f1449c.getWritableDatabase();
                try {
                    sQLiteDatabase.beginTransaction();
                    Iterator<com.bytedance.embedapplog.e.a> it = arrayList.iterator();
                    ContentValues contentValues = null;
                    while (it.hasNext()) {
                        com.bytedance.embedapplog.e.a next = it.next();
                        String d2 = next.d();
                        contentValues = next.b(contentValues);
                        sQLiteDatabase.insert(d2, null, contentValues);
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        f1441d += arrayList.size();
                        com.bytedance.embedapplog.util.h.a(th);
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.endTransaction();
                        }
                        return;
                    } catch (Throwable th3) {
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Throwable th4) {
                                com.bytedance.embedapplog.util.h.a(th4);
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                sQLiteDatabase = null;
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th6) {
            com.bytedance.embedapplog.util.h.a(th6);
        }
    }
}
