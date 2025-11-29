package com.bytedance.embedapplog.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e extends a {

    /* renamed from: i  reason: collision with root package name */
    protected String f1455i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1456j;

    /* renamed from: k  reason: collision with root package name */
    private String f1457k;

    public e(String str, boolean z, String str2) {
        this.f1457k = str;
        this.f1456j = z;
        this.f1455i = str2;
    }

    /* renamed from: ًًًًٌٌٍٍٍٍٍٍَُِِّْْْٜٖٟٖٜٜٖٔ٘ٔٚ٘ٞٔٚٗٝٓٛٙ  reason: not valid java name and contains not printable characters */
    private static int m681(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-503683369);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍٍَََُُّْٕٕٜٟٜٟٟٕٕٜٞٔٗٞٙٝٓٗٙٚٛٛٔٓٗٞ  reason: not valid java name and contains not printable characters */
    private static String m682(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37490));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44574));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47576));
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
        boolean z = false;
        this.f1434a = cursor.getLong(0);
        this.f1435b = cursor.getLong(1);
        this.f1436c = cursor.getString(2);
        this.f1437d = cursor.getString(3);
        this.f1457k = cursor.getString(4);
        this.f1455i = cursor.getString(5);
        if (cursor.getInt(6) == 1) {
            z = true;
        }
        this.f1456j = z;
        this.f1438e = cursor.getString(7);
        this.f1439f = cursor.getString(8);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected String[] a() {
        String intern = m682("鈛깰리ﾚ鈕깻릪").intern();
        String intern2 = m682("鈄깿릪ﾜ鈚깿릪").intern();
        return new String[]{m682("鈞깱릻ﾞ鈞깁리ﾖ鈟깻릇ﾒ鈁").intern(), intern, m682("鈆깻릹ﾠ鈗깨립ﾑ鈆깁릱ﾑ鈖깻릠").intern(), intern, m682("鈁깻릫ﾌ鈛깱릶ﾠ鈛깺").intern(), intern2, m682("鈇깭립ﾍ鈭깫릶ﾖ鈃깫립ﾠ鈛깺").intern(), intern2, m682("鈗깨립ﾑ鈆").intern(), intern2, m682("鈂깿릪ﾞ鈟깭").intern(), intern2, m682("鈛깭릇ﾝ鈓깨").intern(), intern, m682("鈓깼릇ﾉ鈗깬릫ﾖ鈝깰").intern(), intern2, m682("鈓깼릇ﾌ鈖깵릇ﾉ鈗깬릫ﾖ鈝깰").intern(), intern2};
    }

    @Override // com.bytedance.embedapplog.e.a
    protected JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m682("鈞깱릻ﾞ鈞깁리ﾖ鈟깻릇ﾒ鈁").intern(), this.f1434a);
        jSONObject.put(m682("鈆깻릹ﾠ鈗깨립ﾑ鈆깁릱ﾑ鈖깻릠").intern(), this.f1435b);
        jSONObject.put(m682("鈁깻릫ﾌ鈛깱릶ﾠ鈛깺").intern(), this.f1436c);
        if (!TextUtils.isEmpty(this.f1437d)) {
            jSONObject.put(m682("鈇깭립ﾍ鈭깫릶ﾖ鈃깫립ﾠ鈛깺").intern(), this.f1437d);
        }
        jSONObject.put(m682("鈗깨립ﾑ鈆").intern(), this.f1457k);
        if (this.f1456j) {
            jSONObject.put(m682("鈛깭릇ﾝ鈓깨").intern(), 1);
        }
        if (!TextUtils.isEmpty(this.f1455i)) {
            jSONObject.put(m682("鈂깿릪ﾞ鈟깭").intern(), new JSONObject(this.f1455i));
        }
        jSONObject.put(m682("鈖깿리ﾚ鈆깷릵ﾚ").intern(), this.f1440g);
        if (!TextUtils.isEmpty(this.f1438e)) {
            jSONObject.put(m682("鈓깼릇ﾉ鈗깬릫ﾖ鈝깰").intern(), this.f1438e);
        }
        if (!TextUtils.isEmpty(this.f1439f)) {
            jSONObject.put(m682("鈓깼릇ﾌ鈖깵릇ﾉ鈗깬릫ﾖ鈝깰").intern(), this.f1439f);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public String d() {
        return m682("鈗깨립ﾑ鈆깨맫").intern();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.e.a
    public String h() {
        return this.f1457k;
    }

    protected void i() {
    }

    public String j() {
        return this.f1457k;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull ContentValues contentValues) {
        contentValues.put(m682("鈞깱릻ﾞ鈞깁리ﾖ鈟깻릇ﾒ鈁").intern(), Long.valueOf(this.f1434a));
        contentValues.put(m682("鈆깻릹ﾠ鈗깨립ﾑ鈆깁릱ﾑ鈖깻릠").intern(), Long.valueOf(this.f1435b));
        contentValues.put(m682("鈁깻릫ﾌ鈛깱릶ﾠ鈛깺").intern(), this.f1436c);
        contentValues.put(m682("鈇깭립ﾍ鈭깫릶ﾖ鈃깫립ﾠ鈛깺").intern(), this.f1437d);
        contentValues.put(m682("鈗깨립ﾑ鈆").intern(), this.f1457k);
        if (this.f1456j && this.f1455i == null) {
            try {
                i();
            } catch (JSONException e2) {
                h.a(e2);
            }
        }
        contentValues.put(m682("鈂깿릪ﾞ鈟깭").intern(), this.f1455i);
        contentValues.put(m682("鈛깭릇ﾝ鈓깨").intern(), Integer.valueOf(this.f1456j ? 1 : 0));
        contentValues.put(m682("鈓깼릇ﾉ鈗깬릫ﾖ鈝깰").intern(), this.f1438e);
        contentValues.put(m682("鈓깼릇ﾌ鈖깵릇ﾉ鈗깬릫ﾖ鈝깰").intern(), this.f1439f);
    }

    @Override // com.bytedance.embedapplog.e.a
    protected a b(@NonNull JSONObject jSONObject) {
        this.f1434a = jSONObject.optLong(m682("鈞깱릻ﾞ鈞깁리ﾖ鈟깻릇ﾒ鈁").intern(), 0L);
        this.f1435b = jSONObject.optLong(m682("鈆깻릹ﾠ鈗깨립ﾑ鈆깁릱ﾑ鈖깻릠").intern(), 0L);
        this.f1436c = jSONObject.optString(m682("鈁깻릫ﾌ鈛깱릶ﾠ鈛깺").intern(), null);
        this.f1437d = jSONObject.optString(m682("鈇깭립ﾍ鈭깫릶ﾖ鈃깫립ﾠ鈛깺").intern(), null);
        this.f1457k = jSONObject.optString(m682("鈗깨립ﾑ鈆").intern(), null);
        this.f1455i = jSONObject.optString(m682("鈂깿릪ﾞ鈟깭").intern(), null);
        this.f1456j = jSONObject.optBoolean(m682("鈛깭릇ﾝ鈓깨").intern(), false);
        this.f1438e = jSONObject.optString(m682("鈓깼릇ﾉ鈗깬릫ﾖ鈝깰").intern(), null);
        this.f1439f = jSONObject.optString(m682("鈓깼릇ﾌ鈖깵릇ﾉ鈗깬릫ﾖ鈝깰").intern(), null);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull JSONObject jSONObject) {
        jSONObject.put(m682("鈞깱릻ﾞ鈞깁리ﾖ鈟깻릇ﾒ鈁").intern(), this.f1434a);
        jSONObject.put(m682("鈆깻릹ﾠ鈗깨립ﾑ鈆깁릱ﾑ鈖깻릠").intern(), this.f1435b);
        jSONObject.put(m682("鈁깻릫ﾌ鈛깱릶ﾠ鈛깺").intern(), this.f1436c);
        jSONObject.put(m682("鈇깭립ﾍ鈭깫릶ﾖ鈃깫립ﾠ鈛깺").intern(), this.f1437d);
        jSONObject.put(m682("鈗깨립ﾑ鈆").intern(), this.f1457k);
        if (this.f1456j && this.f1455i == null) {
            i();
        }
        jSONObject.put(m682("鈂깿릪ﾞ鈟깭").intern(), this.f1455i);
        jSONObject.put(m682("鈛깭릇ﾝ鈓깨").intern(), this.f1456j);
        jSONObject.put(m682("鈓깼릇ﾉ鈗깬릫ﾖ鈝깰").intern(), this.f1438e);
        jSONObject.put(m682("鈓깼릇ﾌ鈖깵릇ﾉ鈗깬릫ﾖ鈝깰").intern(), this.f1439f);
    }
}
