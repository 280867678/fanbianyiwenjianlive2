package com.bytedance.embedapplog.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f extends a {

    /* renamed from: i  reason: collision with root package name */
    public int f1458i;

    /* renamed from: j  reason: collision with root package name */
    public String f1459j;

    /* renamed from: k  reason: collision with root package name */
    boolean f1460k;
    volatile boolean l;

    /* renamed from: ًًٍََََُِِْْْٟٕٖٖٕٕٖٔٙٞٚٞٚٔٓٛٓٚٓٝٛٚٚٝ٘ٙٞ  reason: not valid java name and contains not printable characters */
    private static int m683(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1270955981);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍَُُّّّّّْْْٜٖٜٜٖٟٛٔ٘ٔٞ٘ٙٛٝٗٙٝ٘ٙٓٗٙ  reason: not valid java name and contains not printable characters */
    private static String m684(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22904));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24553));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64428));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public a a(@NonNull Cursor cursor) {
        this.f1434a = cursor.getLong(0);
        this.f1435b = cursor.getLong(1);
        this.f1436c = cursor.getString(2);
        this.f1459j = cursor.getString(3);
        this.f1458i = cursor.getInt(4);
        this.f1438e = cursor.getString(5);
        this.f1439f = cursor.getString(6);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected String[] a() {
        String intern = m684("夑徇ﯘﾚ够後ﯞ").intern();
        String intern2 = m684("夎很ﯞﾜ夐很ﯞ").intern();
        return new String[]{m684("夔徆\ufbcfﾞ夔徶ﯘﾖ夕後ﯳﾒ夋").intern(), intern, m684("夌後\ufbcdﾠ夝徟\ufbc9ﾑ夌徶\ufbc5ﾑ夜後ﯔ").intern(), intern, m684("夋後ﯟﾌ夑徆\ufbc2ﾠ夑徍").intern(), intern2, m684("夎後ﯞﾠ外很﯁ﾚ").intern(), intern2, m684("夎後ﯞﾠ夛徆\ufbc8ﾚ").intern(), intern, m684("夙律ﯳﾉ夝徛ﯟﾖ夗徇").intern(), intern2, m684("夙律ﯳﾌ夜徂ﯳﾉ夝徛ﯟﾖ夗徇").intern(), intern2};
    }

    @Override // com.bytedance.embedapplog.e.a
    protected JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m684("夔徆\ufbcfﾞ夔徶ﯘﾖ夕後ﯳﾒ夋").intern(), this.f1434a);
        jSONObject.put(m684("夌後\ufbcdﾠ夝徟\ufbc9ﾑ夌徶\ufbc5ﾑ夜後ﯔ").intern(), this.f1435b);
        jSONObject.put(m684("夋後ﯟﾌ夑徆\ufbc2ﾠ夑徍").intern(), this.f1436c);
        boolean z = this.f1460k;
        if (z) {
            jSONObject.put(m684("夑徚ﯳﾝ夙徊\ufbc7ﾘ夊徆ﯙﾑ夜").intern(), z);
        }
        jSONObject.put(m684("夜很ﯘﾚ夌往﯁ﾚ").intern(), this.f1440g);
        if (!TextUtils.isEmpty(this.f1438e)) {
            jSONObject.put(m684("夙律ﯳﾉ夝徛ﯟﾖ夗徇").intern(), this.f1438e);
        }
        if (!TextUtils.isEmpty(this.f1439f)) {
            jSONObject.put(m684("夙律ﯳﾌ夜徂ﯳﾉ夝徛ﯟﾖ夗徇").intern(), this.f1439f);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public String d() {
        return m684("夔很ﯙﾑ夛征").intern();
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put(m684("夔徆\ufbcfﾞ夔徶ﯘﾖ夕後ﯳﾒ夋").intern(), Long.valueOf(this.f1434a));
        contentValues.put(m684("夌後\ufbcdﾠ夝徟\ufbc9ﾑ夌徶\ufbc5ﾑ夜後ﯔ").intern(), Long.valueOf(this.f1435b));
        contentValues.put(m684("夋後ﯟﾌ夑徆\ufbc2ﾠ夑徍").intern(), this.f1436c);
        contentValues.put(m684("夎後ﯞﾠ外很﯁ﾚ").intern(), this.f1459j);
        contentValues.put(m684("夎後ﯞﾠ夛徆\ufbc8ﾚ").intern(), Integer.valueOf(this.f1458i));
        contentValues.put(m684("夙律ﯳﾉ夝徛ﯟﾖ夗徇").intern(), this.f1438e);
        contentValues.put(m684("夙律ﯳﾌ夜徂ﯳﾉ夝徛ﯟﾖ夗徇").intern(), this.f1439f);
    }

    @Override // com.bytedance.embedapplog.e.a
    protected a b(@NonNull JSONObject jSONObject) {
        this.f1434a = jSONObject.optLong(m684("夔徆\ufbcfﾞ夔徶ﯘﾖ夕後ﯳﾒ夋").intern(), 0L);
        this.f1435b = jSONObject.optLong(m684("夌後\ufbcdﾠ夝徟\ufbc9ﾑ夌徶\ufbc5ﾑ夜後ﯔ").intern(), 0L);
        this.f1436c = jSONObject.optString(m684("夋後ﯟﾌ夑徆\ufbc2ﾠ夑徍").intern(), null);
        this.f1438e = jSONObject.optString(m684("夙律ﯳﾉ夝徛ﯟﾖ夗徇").intern(), null);
        this.f1439f = jSONObject.optString(m684("夙律ﯳﾌ夜徂ﯳﾉ夝徛ﯟﾖ夗徇").intern(), null);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull JSONObject jSONObject) {
        jSONObject.put(m684("夔徆\ufbcfﾞ夔徶ﯘﾖ夕後ﯳﾒ夋").intern(), this.f1434a);
        jSONObject.put(m684("夌後\ufbcdﾠ夝徟\ufbc9ﾑ夌徶\ufbc5ﾑ夜後ﯔ").intern(), this.f1435b);
        jSONObject.put(m684("夋後ﯟﾌ夑徆\ufbc2ﾠ夑徍").intern(), this.f1436c);
        jSONObject.put(m684("夙律ﯳﾉ夝徛ﯟﾖ夗徇").intern(), this.f1438e);
        jSONObject.put(m684("夙律ﯳﾌ夜徂ﯳﾉ夝徛ﯟﾖ夗徇").intern(), this.f1439f);
    }
}
