package com.bytedance.sdk.openadsdk.i;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.bytedance.sdk.openadsdk.multipro.a.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.LinkedList;
import java.util.List;

/* compiled from: TrackRetryRepertoryImpl.java */
/* loaded from: classes.dex */
public class g implements f {

    /* renamed from: a  reason: collision with root package name */
    private Context f3361a;

    public g(Context context) {
        this.f3361a = context;
    }

    /* renamed from: ًًٌٍٍُُُِِِّْْْْٟٜٜٕٜٜٖٟٜٜٖ٘ٓٓٗٔٛٝٔٛٚٗٝٗ  reason: not valid java name and contains not printable characters */
    private static int m2289(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-186265306);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍٍٍََُِّّّْٟٜٖٖٟٖٗٝٛٓٔٛٔٞٗٚٝٝٝٞٗٛٛ٘  reason: not valid java name and contains not printable characters */
    private static String m2290(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56467));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33378));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20546));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.i.f
    public synchronized List<e> a() {
        LinkedList linkedList;
        linkedList = new LinkedList();
        Cursor a2 = a.a(this.f3361a, m2290("\udce7舐倣ﾜ\udcf8舗倰ﾓ").intern(), null, null, null, null, null, null);
        if (a2 != null) {
            while (a2.moveToNext()) {
                linkedList.add(new e(a2.getString(a2.getColumnIndex(m2290("\udcfa舆").intern())), a2.getString(a2.getColumnIndex(m2290("\udce6舐倮").intern())), a2.getInt(a2.getColumnIndex(m2290("\udce1與倲ﾓ\udcf2舁倧ﾗ\udcfc舎倦ﾚ\udce1").intern())) > 0, a2.getInt(a2.getColumnIndex(m2290("\udce1與倶ﾍ\udcea").intern()))));
            }
            if (a2 != null) {
                a2.close();
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.openadsdk.i.f
    public synchronized void b(e eVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(m2290("\udcfa舆").intern(), eVar.a());
        contentValues.put(m2290("\udce6舐倮").intern(), eVar.b());
        contentValues.put(m2290("\udce1與倲ﾓ\udcf2舁倧ﾗ\udcfc舎倦ﾚ\udce1").intern(), Integer.valueOf(eVar.c() ? 1 : 0));
        contentValues.put(m2290("\udce1與倶ﾍ\udcea").intern(), Integer.valueOf(eVar.d()));
        a.a(this.f3361a, m2290("\udce7舐倣ﾜ\udcf8舗倰ﾓ").intern(), contentValues, m2290("\udcfa舆偿\uffc0").intern(), new String[]{eVar.a()});
    }

    @Override // com.bytedance.sdk.openadsdk.i.f
    public synchronized void c(e eVar) {
        a.a(this.f3361a, m2290("\udce7舐倣ﾜ\udcf8舗倰ﾓ").intern(), m2290("\udcfa舆偿\uffc0").intern(), new String[]{eVar.a()});
    }

    public static String b() {
        return m2290("\udcd0舰倇ﾾ\udcc7舧偢ﾫ\udcd2舠倎ﾺ\udcb3舫倄\uffdf\udcdd舭倖\uffdf\udcd6舺個ﾬ\udcc7舱偢").intern() + m2290("\udce7舐倣ﾜ\udcf8舗倰ﾓ").intern() + m2290("\udcb3艊倝ﾖ\udcf7艂個ﾱ\udcc7舧倅ﾺ\udcc1艂倒ﾭ\udcda舯倃ﾭ\udcca艂倉ﾺ\udcca艂倃ﾪ\udcc7舭個ﾱ\udcd0舰倇ﾲ\udcd6般倖ￓ").intern() + m2290("\udcfa舆").intern() + m2290("\udcb3舶倇ﾧ\udcc7艂倗ﾱ\udcda舳倗ﾺ\udcbf").intern() + m2290("\udce6舐倮").intern() + m2290("\udcb3舶倇ﾧ\udcc7艂偮").intern() + m2290("\udce1與倲ﾓ\udcf2舁倧ﾗ\udcfc舎倦ﾚ\udce1").intern() + m2290("\udcb3舫倌ﾫ\udcd6舥倇ﾭ\udcb3舆倧ﾙ\udcf2舗倮ﾋ\udcb3艒偮\uffdf").intern() + m2290("\udce1與倶ﾍ\udcea").intern() + m2290("\udcb3舫倌ﾫ\udcd6舥倇ﾭ\udcb3舆倧ﾙ\udcf2舗倮ﾋ\udcb3艒").intern() + m2290("\udcba").intern();
    }

    @Override // com.bytedance.sdk.openadsdk.i.f
    public synchronized void a(e eVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(m2290("\udcfa舆").intern(), eVar.a());
        contentValues.put(m2290("\udce6舐倮").intern(), eVar.b());
        contentValues.put(m2290("\udce1與倲ﾓ\udcf2舁倧ﾗ\udcfc舎倦ﾚ\udce1").intern(), Integer.valueOf(eVar.c() ? 1 : 0));
        contentValues.put(m2290("\udce1與倶ﾍ\udcea").intern(), Integer.valueOf(eVar.d()));
        a.a(this.f3361a, m2290("\udce7舐倣ﾜ\udcf8舗倰ﾓ").intern(), contentValues);
    }
}
