package com.bytedance.sdk.openadsdk.c;

import a.b.a.w0;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.d;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.a.a;
import com.bytedance.sdk.openadsdk.utils.q;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdEventRepertoryImpl.java */
/* loaded from: classes.dex */
public class f implements e<a> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1705a;

    /* renamed from: b  reason: collision with root package name */
    private final d f1706b = d.a(d());

    public f(Context context) {
        this.f1705a = context;
    }

    private synchronized void b(int i2, long j2) {
        long currentTimeMillis = System.currentTimeMillis() - j2;
        Context d2 = d();
        String intern = m1101("ㇺ斻\uf038ﾉㇾ斱\uf029").intern();
        String intern2 = m1101("ㇼ斺\uf033ﾠ\u31ef斶\uf030ﾚ\u31bb旣\uf062\uffdf㇚斑\uf019\uffdf\u31e9斺\uf029ﾍ㇢旿\uf063\uffc0").intern();
        a.a(d2, intern, intern2, new String[]{currentTimeMillis + "", i2 + ""});
    }

    public static String e() {
        return m1101("㇘斍\uf018ﾾ㇏斚\uf07dﾫ㇚斝\uf011ﾺ\u31bb斖\uf01b\uffdf㇕斐\uf009\uffdf㇞文\uf014ﾬ㇏斌\uf07d").intern() + m1101("ㇺ斻\uf038ﾉㇾ斱\uf029").intern() + m1101("\u31bb旷\uf002ﾖㇿ旿\uf014ﾱ㇏斚\uf01aﾺ㇉旿\uf00dﾭ㇒斒\uf01cﾭ㇂旿\uf016ﾺ㇂旿\uf01cﾪ㇏斐\uf014ﾱ㇘斍\uf018ﾲ㇞斑\uf009ￓ").intern() + m1101("ㇲ斻").intern() + m1101("\u31bb斋\uf018ﾧ㇏旿\uf008ﾱ㇒斎\uf008ﾺㆷ").intern() + m1101("\u31ed斾\uf031ﾊㇾ").intern() + m1101("\u31bb斋\uf018ﾧ㇏旿\uf071").intern() + m1101("ㇼ斺\uf033ﾠ\u31ef斶\uf030ﾚ").intern() + m1101("\u31bb斋\uf018ﾧ㇏旿\uf071\uffdf").intern() + m1101("\u31e9斺\uf029ﾍ㇢").intern() + m1101("\u31bb斖\uf013ﾫ㇞斘\uf018ﾭ\u31bb斻\uf038ﾙㇺ斪\uf031ﾋ\u31bb旯").intern() + m1101("ㆲ").intern();
    }

    /* renamed from: ًًًٌٌٍَُِِّّّّّْٜٟٖٕ٘ٚٞٛٗ٘ٚٔٗٔ٘ٗٙٛٚٝٗٓٔٝ  reason: not valid java name and contains not printable characters */
    private static String m1101(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12699));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26079));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61533));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍَُُِِّّّْٟٖٟٕٟٖٕٜٚٔٞٚٝٛٚٙٓٓٝٞٗٙٚٝٞ  reason: not valid java name and contains not printable characters */
    private static int m1102(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-376047790);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public int c() {
        return this.f1706b.b(m1101("\u31e8斺\uf02fﾉㇾ断\uf03fﾊ\u31e8斦\uf002ﾍㇾ斫\uf02fﾆㇸ新\uf028ﾑ\u31ef").intern(), 0);
    }

    public Context d() {
        Context context = this.f1705a;
        return context == null ? n.a() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized List<a> a() {
        LinkedList linkedList;
        linkedList = new LinkedList();
        Cursor a2 = a.a(d(), m1101("ㇺ斻\uf038ﾉㇾ斱\uf029").intern(), new String[]{m1101("ㇲ斻").intern(), m1101("\u31ed斾\uf031ﾊㇾ").intern()}, null, null, null, null, null);
        if (a2 != null) {
            while (a2.moveToNext()) {
                try {
                    linkedList.add(new a(a2.getString(a2.getColumnIndex(m1101("ㇲ斻").intern())), new JSONObject(a2.getString(a2.getColumnIndex(m1101("\u31ed斾\uf031ﾊㇾ").intern())))));
                } catch (JSONException unused) {
                }
            }
            if (a2 != null) {
                a2.close();
            }
        }
        return linkedList;
    }

    @w0
    private synchronized void b(List<a> list) {
        LinkedList linkedList = new LinkedList();
        for (a aVar : list) {
            linkedList.add(aVar.f1697a);
        }
        a.a(d(), m1101("㇎斏\uf019ﾾ㇏斚\uf07d").intern() + m1101("ㇺ斻\uf038ﾉㇾ斱\uf029").intern() + m1101("\u31bb斌\uf018ﾫ\u31bb").intern() + m1101("\u31e9斺\uf029ﾍ㇢").intern() + m1101("\u31bb既\uf07d").intern() + m1101("\u31e9斺\uf029ﾍ㇢").intern() + m1101("ㆰ旮").intern() + m1101("\u31bb斈\uf015ﾺ㇉斚\uf07d").intern() + a(m1101("ㇲ斻").intern(), linkedList, 1000, true));
    }

    public synchronized void a(a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(m1101("ㇲ斻").intern(), aVar.f1697a);
        contentValues.put(m1101("\u31ed斾\uf031ﾊㇾ").intern(), aVar.f1698b.toString());
        contentValues.put(m1101("ㇼ斺\uf033ﾠ\u31ef斶\uf030ﾚ").intern(), Long.valueOf(System.currentTimeMillis()));
        contentValues.put(m1101("\u31e9斺\uf029ﾍ㇢").intern(), (Integer) 0);
        a.a(d(), m1101("ㇺ斻\uf038ﾉㇾ斱\uf029").intern(), contentValues);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(List<a> list) {
        if (!q.a(list)) {
            LinkedList linkedList = new LinkedList();
            for (a aVar : list) {
                linkedList.add(aVar.f1697a);
            }
            a.a(d(), m1101("㇟斚\uf011ﾺ㇏斚\uf07dﾹ㇉斐\uf010\uffdfㇺ斻\uf038ﾉㇾ斱\uf029\uffdf㇌斗\uf018ﾭ㇞旿").intern() + a(m1101("ㇲ斻").intern(), linkedList, 1000, true));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public boolean b() {
        return this.f1706b.b(m1101("\u31e8斺\uf02fﾉㇾ断\uf03fﾊ\u31e8斦\uf002ﾙㇷ斾\uf03a").intern(), false);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(int i2, long j2) {
        b(i2, j2);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(List<a> list, int i2, long j2) {
        if (!q.a(list)) {
            try {
                b(list);
                b(i2, j2);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public void a(boolean z) {
        this.f1706b.a(m1101("\u31e8斺\uf02fﾉㇾ断\uf03fﾊ\u31e8斦\uf002ﾙㇷ斾\uf03a").intern(), z);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public void a(int i2) {
        this.f1706b.a(m1101("\u31e8斺\uf02fﾉㇾ断\uf03fﾊ\u31e8斦\uf002ﾍㇾ斫\uf02fﾆㇸ新\uf028ﾑ\u31ef").intern(), i2);
    }

    private static String a(String str, List<?> list, int i2, boolean z) {
        int i3;
        String intern = z ? m1101("\u31bb斖\uf013\uffdf").intern() : m1101("\u31bb斑\uf012ﾫ\u31bb斖\uf013\uffdf").intern();
        String intern2 = z ? m1101("\u31bb斐\uf00f\uffdf").intern() : m1101("\u31bb斞\uf013ﾻ\u31bb").intern();
        int min = Math.min(i2, 1000);
        int size = list.size();
        if (size % min == 0) {
            i3 = size / min;
        } else {
            i3 = (size / min) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * min;
            String a2 = a(TextUtils.join(m1101("\u31bc旳\uf07a").intern(), list.subList(i5, Math.min(i5 + min, size))), "");
            if (i4 != 0) {
                sb.append(intern2);
            }
            sb.append(str);
            sb.append(intern);
            sb.append(m1101("ㆳ旸").intern());
            sb.append(a2);
            sb.append(m1101("\u31bc时").intern());
        }
        String sb2 = sb.toString();
        return a(sb2, str + intern + m1101("ㆳ旸\uf07aￖ").intern());
    }

    private static String a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
