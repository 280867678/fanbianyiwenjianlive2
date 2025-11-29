package com.bytedance.embedapplog.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j extends a {

    /* renamed from: i  reason: collision with root package name */
    public long f1470i;

    /* renamed from: j  reason: collision with root package name */
    long f1471j;

    /* renamed from: ًًًًٌٌٍٍَََُِِّّّْٖٖٛ٘٘ٓٚٛٞٞٓٓٚٚٚٚٞٔٚٞٛٗ  reason: not valid java name and contains not printable characters */
    private static int m691(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1684001735);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍَُُِِِِّّّْٖٕٖٖٟٕٕٟٙٗٞٗٓٛٓٗٛٓٓٙٛٞٚٚ  reason: not valid java name and contains not printable characters */
    private static String m692(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7376));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49952));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13158));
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
        h.a(null);
        return this;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected String[] a() {
        return null;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(m692("\u1cbc썏㌅ﾞ\u1cbc썿㌒ﾖ\u1cbd썅㌹ﾒ\u1ca3").intern(), this.f1434a);
        jSONObject.put(m692("\u1ca4썅㌇ﾠ\u1cb5썖㌃ﾑ\u1ca4썿㌏ﾑ\u1cb4썅㌞").intern(), this.f1435b);
        jSONObject.put(m692("\u1ca3썅㌕ﾌ\u1cb9썏㌈ﾠ\u1cb9썄").intern(), this.f1436c);
        jSONObject.put(m692("\u1ca3썔㌉ﾏ\u1c8f썔㌏ﾒ\u1cb5썓㌒ﾞ\u1cbd썐").intern(), this.f1471j);
        jSONObject.put(m692("\u1cb4썕㌔ﾞ\u1ca4썉㌉ﾑ").intern(), this.f1470i / 1000);
        jSONObject.put(m692("\u1cb4썁㌒ﾚ\u1ca4썉㌋ﾚ").intern(), this.f1440g);
        if (!TextUtils.isEmpty(this.f1438e)) {
            jSONObject.put(m692("\u1cb1썂㌹ﾉ\u1cb5썒㌕ﾖ\u1cbf썎").intern(), this.f1438e);
        }
        if (!TextUtils.isEmpty(this.f1439f)) {
            jSONObject.put(m692("\u1cb1썂㌹ﾌ\u1cb4썋㌹ﾉ\u1cb5썒㌕ﾖ\u1cbf썎").intern(), this.f1439f);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.embedapplog.e.a
    @NonNull
    public String d() {
        return m692("\u1ca4썅㌔ﾒ\u1cb9썎㌇ﾋ\u1cb5").intern();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.e.a
    public String h() {
        return super.h() + m692("ᳰ썄㌓ﾍ\u1cb1썔㌏ﾐ\u1cbe쌚").intern() + this.f1470i;
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull ContentValues contentValues) {
        h.a(null);
    }

    @Override // com.bytedance.embedapplog.e.a
    protected void a(@NonNull JSONObject jSONObject) {
        h.a(null);
    }

    @Override // com.bytedance.embedapplog.e.a
    protected a b(@NonNull JSONObject jSONObject) {
        h.a(null);
        return this;
    }
}
