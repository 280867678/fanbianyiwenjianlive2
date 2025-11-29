package com.bytedance.embedapplog.e;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class a implements Cloneable {

    /* renamed from: h  reason: collision with root package name */
    private static final SimpleDateFormat f1433h = new SimpleDateFormat(m671("뚽\u0ac6腴ﾆ뛩\u0af2腀ￒ뚠\u0adb脭ﾷ뚌અ腠ﾒ뛾ૌ腾").intern(), Locale.US);

    /* renamed from: a  reason: collision with root package name */
    public long f1434a = System.currentTimeMillis();

    /* renamed from: b  reason: collision with root package name */
    public long f1435b;

    /* renamed from: c  reason: collision with root package name */
    public String f1436c;

    /* renamed from: d  reason: collision with root package name */
    public String f1437d;

    /* renamed from: e  reason: collision with root package name */
    public String f1438e;

    /* renamed from: f  reason: collision with root package name */
    public String f1439f;

    /* renamed from: g  reason: collision with root package name */
    String f1440g;

    public static String a(long j2) {
        return f1433h.format(new Date(j2));
    }

    /* renamed from: ًًًٌٌٌٍٍٍََُُُٜٖٕٟٜٕٜٖٕٜٕٔٔ٘ٙٛٚٙٝٓٚٝٚٛٝ٘  reason: not valid java name and contains not printable characters */
    private static String m671(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46788));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2751));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33037));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٍٍَََُُُِِّْْْْٜٕٜٕٖٖٖٕٞٗٔٚٚٝٛٛٙٔٞٛٞٚ  reason: not valid java name and contains not printable characters */
    private static int m672(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1246383221;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @NonNull
    public abstract a a(@NonNull Cursor cursor);

    protected abstract void a(@NonNull ContentValues contentValues);

    protected abstract void a(@NonNull JSONObject jSONObject);

    protected abstract String[] a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ContentValues b(@Nullable ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        a(contentValues);
        return contentValues;
    }

    protected abstract a b(@NonNull JSONObject jSONObject);

    protected abstract JSONObject b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String c() {
        String[] a2 = a();
        if (a2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder((int) b.FILTER_TYPE_DUPLICATE_MERGE);
        sb.append(m671("뚧્腨ﾞ뚰\u0ada脭ﾋ뚥\u0add腡ﾚ뛤\u0ad6腫\uffdf뚪ૐ腹\uffdf뚡ે腤ﾌ뚰ૌ脭").intern());
        sb.append(d());
        sb.append(m671("뛬").intern());
        for (int i2 = 0; i2 < a2.length; i2 += 2) {
            sb.append(a2[i2]);
            sb.append(m671("뛤").intern());
            sb.append(a2[i2 + 1]);
            sb.append(m671("뛨").intern());
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(m671("뛭").intern());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public abstract String d();

    @NonNull
    public final JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m671("뚯ૠ腮ﾓ뚷").intern(), d());
            a(jSONObject);
        } catch (JSONException e2) {
            h.a(e2);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public final JSONObject f() {
        try {
            this.f1440g = a(this.f1434a);
            return b();
        } catch (JSONException e2) {
            h.a(e2);
            return null;
        }
    }

    /* renamed from: g */
    public a clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e2) {
            h.a(e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String h() {
        return m671("뚷\u0ad6腩ￅ").intern() + this.f1436c;
    }

    @NonNull
    public String toString() {
        if (!h.f1489b) {
            return super.toString();
        }
        String d2 = d();
        boolean equalsIgnoreCase = getClass().getSimpleName().equalsIgnoreCase(d2);
        String intern = m671("뛨ટ").intern();
        if (!equalsIgnoreCase) {
            d2 = d2 + intern + getClass().getSimpleName();
        }
        String str = this.f1436c;
        str = m671("뛩").intern();
        if (str != null) {
            int indexOf = str.indexOf(str);
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
        }
        return m671("뚿").intern() + d2 + intern + h() + intern + str + intern + this.f1434a + m671("뚹").intern();
    }

    public static a a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return b.f1446i.get(jSONObject.optString(m671("뚯ૠ腮ﾓ뚷").intern(), "")).clone().b(jSONObject);
        } catch (Throwable th) {
            h.a(th);
            return null;
        }
    }
}
