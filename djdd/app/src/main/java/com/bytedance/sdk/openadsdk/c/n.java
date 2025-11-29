package com.bytedance.sdk.openadsdk.c;

import a.b.a.w0;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.d;
import com.bytedance.sdk.openadsdk.f.b.c;
import com.bytedance.sdk.openadsdk.multipro.a.a;
import com.bytedance.sdk.openadsdk.utils.q;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: StatsEventRepertoryImpl.java */
/* loaded from: classes.dex */
public class n implements e<c.a> {

    /* renamed from: a  reason: collision with root package name */
    protected final d f1756a = d.a(f());

    /* renamed from: b  reason: collision with root package name */
    private final Context f1757b;

    public n(Context context) {
        this.f1757b = context;
    }

    private synchronized void b(int i2, long j2) {
        long currentTimeMillis = System.currentTimeMillis() - j2;
        Context f2 = f();
        String d2 = d();
        String intern = m1131("\u9fe1입\uf858ﾠ\u9ff2잉\uf85bﾚ龦쟜\uf809\uffdf鿇잮\uf872\uffdf\u9ff4입\uf842ﾍ\u9fff쟀\uf808\uffc0").intern();
        a.a(f2, d2, intern, new String[]{currentTimeMillis + "", i2 + ""});
    }

    public static String g() {
        return m1131("鿅잲\uf873ﾾ\u9fd2장\uf816ﾫ鿇잢\uf87aﾺ龦잩\uf870\uffdf鿈잯\uf862\uffdf鿃잸\uf87fﾬ\u9fd2잳\uf816").intern() + m1131("\u9fea잏\uf851ﾌ\u9ff2잁\uf842ﾌ").intern() + m1131("龦쟈\uf869ﾖ\u9fe2쟀\uf87fﾱ\u9fd2장\uf871ﾺ\u9fd4쟀\uf866ﾭ\u9fcf잭\uf877ﾭ\u9fdf쟀\uf87dﾺ\u9fdf쟀\uf877ﾪ\u9fd2잯\uf87fﾱ鿅잲\uf873ﾲ鿃잮\uf862ￓ").intern() + m1131("\u9fef임").intern() + m1131("龦잴\uf873ﾧ\u9fd2쟀\uf863ﾱ\u9fcf잱\uf863ﾺ龪").intern() + m1131("\u9ff0잁\uf85aﾊ\u9fe3").intern() + m1131("龦잴\uf873ﾧ\u9fd2쟀\uf81a").intern() + m1131("\u9fe1입\uf858ﾠ\u9ff2잉\uf85bﾚ").intern() + m1131("龦잴\uf873ﾧ\u9fd2쟀\uf81a\uffdf").intern() + m1131("\u9ff4입\uf842ﾍ\u9fff").intern() + m1131("龦잩\uf878ﾫ鿃잧\uf873ﾭ龦임\uf853ﾙ\u9fe7잕\uf85aﾋ龦쟐").intern() + m1131("龯").intern();
    }

    /* renamed from: ًًًٌٌٌٍٍََُُُّّْٖٖٟٖٕٖٕٕٖ٘ٚٔ٘ٙٔٙٚٝ٘ٛٙٔٝٝ  reason: not valid java name and contains not printable characters */
    private static String m1131(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40838));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51168));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63542));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌَُُِّْْْٖٕٜٟٜٕٕٗٙٛٝٞ٘ٝ٘ٛٓٛٞٞٙٔٛٙ٘ٙٗٙٓ  reason: not valid java name and contains not printable characters */
    private static int m1132(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 504743031;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public int c() {
        return this.f1756a.b(m1131("\u9ff5잔\uf857ﾋ\u9ff5잿\uf845ﾚ\u9ff4잖\uf853ﾍ\u9fe4잕\uf845ﾆ\u9fd9잒\uf853ﾋ\u9ff4잙\uf855ﾐ\u9ff3잎\uf842").intern(), 0);
    }

    public String d() {
        return m1131("\u9fea잏\uf851ﾌ\u9ff2잁\uf842ﾌ").intern();
    }

    public Context f() {
        Context context = this.f1757b;
        return context == null ? com.bytedance.sdk.openadsdk.core.n.a() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized List<c.a> a() {
        LinkedList linkedList;
        linkedList = new LinkedList();
        Cursor a2 = a.a(f(), d(), new String[]{m1131("\u9fef임").intern(), m1131("\u9ff0잁\uf85aﾊ\u9fe3").intern()}, null, null, null, null, null);
        if (a2 != null) {
            while (a2.moveToNext()) {
                try {
                    linkedList.add(new c.a(a2.getString(a2.getColumnIndex(m1131("\u9fef임").intern())), new JSONObject(a2.getString(a2.getColumnIndex(m1131("\u9ff0잁\uf85aﾊ\u9fe3").intern())))));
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
    private synchronized void b(List<c.a> list) {
        LinkedList linkedList = new LinkedList();
        for (c.a aVar : list) {
            linkedList.add(aVar.f3070a);
        }
        a.a(f(), m1131("\u9fd3잰\uf872ﾾ\u9fd2장\uf816").intern() + d() + m1131("龦잳\uf873ﾫ龦").intern() + m1131("\u9ff4입\uf842ﾍ\u9fff").intern() + m1131("龦쟝\uf816").intern() + m1131("\u9ff4입\uf842ﾍ\u9fff").intern() + m1131("龭쟑").intern() + m1131("龦잷\uf87eﾺ\u9fd4장\uf816").intern() + a(m1131("\u9fef임").intern(), linkedList, 1000, true));
    }

    public synchronized void a(c.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(m1131("\u9fef임").intern(), aVar.f3070a);
        contentValues.put(m1131("\u9ff0잁\uf85aﾊ\u9fe3").intern(), aVar.f3071b.toString());
        contentValues.put(m1131("\u9fe1입\uf858ﾠ\u9ff2잉\uf85bﾚ").intern(), Long.valueOf(System.currentTimeMillis()));
        contentValues.put(m1131("\u9ff4입\uf842ﾍ\u9fff").intern(), (Integer) 0);
        a.a(f(), d(), contentValues);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(List<c.a> list) {
        if (!q.a(list)) {
            LinkedList linkedList = new LinkedList();
            for (c.a aVar : list) {
                linkedList.add(aVar.f3070a);
            }
            a.a(f(), m1131("鿂장\uf87aﾺ\u9fd2장\uf816ﾹ\u9fd4잯\uf87b\uffdf").intern() + d() + m1131("龦잷\uf87eﾺ\u9fd4장\uf816").intern() + a(m1131("\u9fef임").intern(), linkedList, 1000, true));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public boolean b() {
        return this.f1756a.b(m1131("\u9ff5잔\uf857ﾋ\u9ff5잿\uf845ﾚ\u9ff4잖\uf853ﾍ\u9fe4잕\uf845ﾆ\u9fd9잆\uf85aﾞ\u9fe1").intern(), false);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(int i2, long j2) {
        b(i2, j2);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public synchronized void a(List<c.a> list, int i2, long j2) {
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
        this.f1756a.a(m1131("\u9ff5잔\uf857ﾋ\u9ff5잿\uf845ﾚ\u9ff4잖\uf853ﾍ\u9fe4잕\uf845ﾆ\u9fd9잆\uf85aﾞ\u9fe1").intern(), z);
    }

    @Override // com.bytedance.sdk.openadsdk.c.e
    public void a(int i2) {
        this.f1756a.a(m1131("\u9ff5잔\uf857ﾋ\u9ff5잿\uf845ﾚ\u9ff4잖\uf853ﾍ\u9fe4잕\uf845ﾆ\u9fd9잒\uf853ﾋ\u9ff4잙\uf855ﾐ\u9ff3잎\uf842").intern(), i2);
    }

    private static String a(String str, List<?> list, int i2, boolean z) {
        int i3;
        String intern = z ? m1131("龦잩\uf878\uffdf").intern() : m1131("龦잮\uf879ﾫ龦잩\uf878\uffdf").intern();
        String intern2 = z ? m1131("龦잯\uf864\uffdf").intern() : m1131("龦잡\uf878ﾻ龦").intern();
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
            String a2 = a(TextUtils.join(m1131("龡쟌\uf811").intern(), list.subList(i5, Math.min(i5 + min, size))), "");
            if (i4 != 0) {
                sb.append(intern2);
            }
            sb.append(str);
            sb.append(intern);
            sb.append(m1131("龮쟇").intern());
            sb.append(a2);
            sb.append(m1131("龡쟉").intern());
        }
        String sb2 = sb.toString();
        return a(sb2, str + intern + m1131("龮쟇\uf811ￖ").intern());
    }

    private static String a(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
