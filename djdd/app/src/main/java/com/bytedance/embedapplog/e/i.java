package com.bytedance.embedapplog.e;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.util.g;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i extends a {
    static String o = "succEvent";

    /* renamed from: i  reason: collision with root package name */
    private String f1467i;

    /* renamed from: j  reason: collision with root package name */
    private int f1468j;

    /* renamed from: k  reason: collision with root package name */
    public int f1469k;
    private String l;
    private int m;
    private long n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i() {
    }

    /* renamed from: ًًٌٌٍٍَََُُُِِِِّْْْٜٟٜٕٖٟٖٜ٘ٚٗٗٚٛٓ٘ٓٚٞٗ  reason: not valid java name and contains not printable characters */
    private static String m689(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58691));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 26953));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19140));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍٍٍََََُُُِِّّْْْْٟٜٕٟٕٖٟٜٝٞٛٚٙٝٚٛٗٛٚٝ  reason: not valid java name and contains not printable characters */
    private static int m690(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2135305450);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public a a(@NonNull Cursor cursor) {
        this.f1434a = cursor.getLong(0);
        this.f1435b = cursor.getLong(1);
        this.f1436c = cursor.getString(2);
        this.f1437d = cursor.getString(3);
        this.f1467i = cursor.getString(4);
        this.f1468j = cursor.getInt(5);
        this.f1469k = cursor.getInt(6);
        this.l = cursor.getString(7);
        this.m = cursor.getInt(8);
        this.n = cursor.getLong(9);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected String[] a() {
        String intern = m689("\ue52a椧䪰ﾚ\ue524椬䪶").intern();
        String intern2 = m689("\ue535椨䪶ﾜ\ue52b椨䪶").intern();
        return new String[]{m689("\ue52f椦䪧ﾞ\ue52f椖䪰ﾖ\ue52e椬䪛ﾒ\ue530").intern(), intern, m689("\ue537椬䪥ﾠ\ue526椿䪡ﾑ\ue537椖䪭ﾑ\ue527椬䪼").intern(), intern, m689("\ue530椬䪷ﾌ\ue52a椦䪪ﾠ\ue52a椭").intern(), intern2, m689("\ue536椺䪡ﾍ\ue51c椼䪪ﾖ\ue532椼䪡ﾠ\ue52a椭").intern(), intern2, m689("\ue526椿䪡ﾑ\ue537椖䪪ﾞ\ue52e椬").intern(), intern2, m689("\ue52a椺䪛ﾒ\ue52c椧䪭ﾋ\ue52c椻").intern(), intern, m689("\ue521椨䪲ﾠ\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue531椨䪰ﾚ").intern(), intern, m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue530椽䪥ﾋ\ue536椺").intern(), intern2, m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue52d椼䪩").intern(), intern, m689("\ue527椨䪰ﾚ").intern(), intern};
    }

    @Override // com.bytedance.embedapplog.e.a
    protected JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m689("\ue526椿䪡ﾑ\ue537椖䪪ﾞ\ue52e椬").intern(), this.f1467i);
        jSONObject.put(m689("\ue52a椺䪛ﾒ\ue52c椧䪭ﾋ\ue52c椻").intern(), this.f1468j);
        jSONObject.put(m689("\ue521椨䪲ﾠ\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue531椨䪰ﾚ").intern(), this.f1469k);
        jSONObject.put(m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue530椽䪥ﾋ\ue536椺").intern(), this.l);
        jSONObject.put(m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue52d椼䪩").intern(), this.m);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public String d() {
        return o;
    }

    public i(String str, String str2, int i2) {
        this.f1468j = 1;
        this.f1469k = AppLog.getSuccRate();
        this.f1467i = str;
        this.l = str2;
        this.m = i2;
        this.n = g.a();
    }

    @Override // com.bytedance.embedapplog.e.a
    protected a b(@NonNull JSONObject jSONObject) {
        this.f1434a = jSONObject.optLong(m689("\ue52f椦䪧ﾞ\ue52f椖䪰ﾖ\ue52e椬䪛ﾒ\ue530").intern(), 0L);
        this.f1435b = jSONObject.optLong(m689("\ue537椬䪥ﾠ\ue526椿䪡ﾑ\ue537椖䪭ﾑ\ue527椬䪼").intern(), 0L);
        this.f1436c = jSONObject.optString(m689("\ue530椬䪷ﾌ\ue52a椦䪪ﾠ\ue52a椭").intern(), null);
        this.f1437d = jSONObject.optString(m689("\ue536椺䪡ﾍ\ue51c椼䪪ﾖ\ue532椼䪡ﾠ\ue52a椭").intern(), null);
        this.f1467i = jSONObject.optString(m689("\ue526椿䪡ﾑ\ue537椖䪪ﾞ\ue52e椬").intern(), null);
        this.f1468j = jSONObject.optInt(m689("\ue52a椺䪛ﾒ\ue52c椧䪭ﾋ\ue52c椻").intern(), 0);
        this.f1469k = jSONObject.optInt(m689("\ue521椨䪲ﾠ\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue531椨䪰ﾚ").intern(), 0);
        this.l = jSONObject.optString(m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue530椽䪥ﾋ\ue536椺").intern(), null);
        this.m = jSONObject.optInt(m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue52d椼䪩").intern(), 0);
        this.n = jSONObject.optLong(m689("\ue527椨䪰ﾚ").intern(), 0L);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put(m689("\ue52f椦䪧ﾞ\ue52f椖䪰ﾖ\ue52e椬䪛ﾒ\ue530").intern(), Long.valueOf(this.f1434a));
        contentValues.put(m689("\ue537椬䪥ﾠ\ue526椿䪡ﾑ\ue537椖䪭ﾑ\ue527椬䪼").intern(), Long.valueOf(this.f1435b));
        contentValues.put(m689("\ue530椬䪷ﾌ\ue52a椦䪪ﾠ\ue52a椭").intern(), this.f1436c);
        contentValues.put(m689("\ue536椺䪡ﾍ\ue51c椼䪪ﾖ\ue532椼䪡ﾠ\ue52a椭").intern(), this.f1437d);
        contentValues.put(m689("\ue526椿䪡ﾑ\ue537椖䪪ﾞ\ue52e椬").intern(), this.f1467i);
        contentValues.put(m689("\ue52a椺䪛ﾒ\ue52c椧䪭ﾋ\ue52c椻").intern(), Integer.valueOf(this.f1468j));
        contentValues.put(m689("\ue521椨䪲ﾠ\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue531椨䪰ﾚ").intern(), Integer.valueOf(this.f1469k));
        contentValues.put(m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue530椽䪥ﾋ\ue536椺").intern(), this.l);
        contentValues.put(m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue52d椼䪩").intern(), Integer.valueOf(this.m));
        contentValues.put(m689("\ue527椨䪰ﾚ").intern(), Long.valueOf(this.n));
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull JSONObject jSONObject) {
        jSONObject.put(m689("\ue52f椦䪧ﾞ\ue52f椖䪰ﾖ\ue52e椬䪛ﾒ\ue530").intern(), this.f1434a);
        jSONObject.put(m689("\ue537椬䪥ﾠ\ue526椿䪡ﾑ\ue537椖䪭ﾑ\ue527椬䪼").intern(), this.f1435b);
        jSONObject.put(m689("\ue530椬䪷ﾌ\ue52a椦䪪ﾠ\ue52a椭").intern(), this.f1436c);
        jSONObject.put(m689("\ue536椺䪡ﾍ\ue51c椼䪪ﾖ\ue532椼䪡ﾠ\ue52a椭").intern(), this.f1437d);
        jSONObject.put(m689("\ue526椿䪡ﾑ\ue537椖䪪ﾞ\ue52e椬").intern(), this.f1467i);
        jSONObject.put(m689("\ue52a椺䪛ﾒ\ue52c椧䪭ﾋ\ue52c椻").intern(), this.f1468j);
        jSONObject.put(m689("\ue521椨䪲ﾠ\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue531椨䪰ﾚ").intern(), this.f1469k);
        jSONObject.put(m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue530椽䪥ﾋ\ue536椺").intern(), this.l);
        jSONObject.put(m689("\ue52e椦䪪ﾖ\ue537椦䪶ﾠ\ue52d椼䪩").intern(), this.m);
        jSONObject.put(m689("\ue527椨䪰ﾚ").intern(), this.n);
    }
}
