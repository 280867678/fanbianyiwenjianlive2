package com.bytedance.embedapplog.c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class p extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1407e;

    /* renamed from: f  reason: collision with root package name */
    private final h f1408f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(Context context, h hVar) {
        super(false, false);
        this.f1407e = context;
        this.f1408f = hVar;
    }

    /* renamed from: ٍٍََََُُُِِّْٖٟٟٖٖٖٕٕٛ٘ٛٚٓٔ٘ٗٓٔٚٙٔٚٗٛٔٔٝ  reason: not valid java name and contains not printable characters */
    private static int m651(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1329875908);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍَُُِِّّّّّٖٟٖٕٖٖٟٖٖٜٕٞٗ٘ٛٔ٘ٛٝٗٙٔٗٔٓ  reason: not valid java name and contains not printable characters */
    private static String m652(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28115));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7917));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2851));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        int i2;
        String packageName = this.f1407e.getPackageName();
        boolean isEmpty = TextUtils.isEmpty(this.f1408f.t());
        String intern = m652("涣Ẍୀﾔ液Ẋ\u0b46").intern();
        if (isEmpty) {
            jSONObject.put(intern, packageName);
        } else {
            if (h.f1489b) {
                h.a(m652("涻Ẍ\u0b50\uffdf涩Ẅ\u0b49ﾖ涶ọ\u0b53ﾔ涴").intern(), null);
            }
            jSONObject.put(intern, this.f1408f.t());
            jSONObject.put(m652("涡Ẉୂﾓ涌ẝୂﾜ涸Ẍୄﾚ涌ẃୂﾒ涶").intern(), packageName);
        }
        try {
            PackageInfo packageInfo = this.f1407e.getPackageManager().getPackageInfo(packageName, 0);
            int i3 = packageInfo.versionCode;
            boolean isEmpty2 = TextUtils.isEmpty(this.f1408f.k());
            String intern2 = m652("液ẝ\u0b53ﾠ涥Ẉ\u0b51ﾌ涺Ẃ୍").intern();
            if (!isEmpty2) {
                jSONObject.put(intern2, this.f1408f.k());
            } else {
                jSONObject.put(intern2, packageInfo.versionName);
            }
            boolean isEmpty3 = TextUtils.isEmpty(this.f1408f.p());
            String intern3 = m652("液ẝ\u0b53ﾠ涥Ẉ\u0b51ﾌ涺Ẃ୍ﾠ涾Ẅ୍ﾐ涡").intern();
            if (!isEmpty3) {
                jSONObject.put(intern3, this.f1408f.p());
            } else {
                jSONObject.put(intern3, "");
            }
            int h2 = this.f1408f.h();
            String intern4 = m652("涥Ẉ\u0b51ﾌ涺Ẃ୍ﾠ涰Ẃେﾚ").intern();
            if (h2 != 0) {
                jSONObject.put(intern4, this.f1408f.h());
            } else {
                jSONObject.put(intern4, i3);
            }
            int i4 = this.f1408f.i();
            String intern5 = m652("润ẝେﾞ涧Ẉ\u0b7cﾉ涶ẟ\u0b50ﾖ涼ẃ\u0b7cﾜ涼ẉ\u0b46").intern();
            if (i4 != 0) {
                jSONObject.put(intern5, this.f1408f.i());
            } else {
                jSONObject.put(intern5, i3);
            }
            int j2 = this.f1408f.j();
            String intern6 = m652("涾Ẍ୍ﾖ涵Ẉ\u0b50ﾋ涌ẛ\u0b46ﾍ涠Ẅୌﾑ涌Ẏୌﾛ涶").intern();
            if (j2 != 0) {
                jSONObject.put(intern6, this.f1408f.j());
            } else {
                jSONObject.put(intern6, i3);
            }
            if (!TextUtils.isEmpty(this.f1408f.g())) {
                jSONObject.put(m652("液ẝ\u0b53ﾠ涽Ẍ\u0b4eﾚ").intern(), this.f1408f.g());
            }
            if (!TextUtils.isEmpty(this.f1408f.l())) {
                jSONObject.put(m652("涧ẚ\u0b46ﾞ涸Ẉେﾠ涰ẅୂﾑ涽Ẉ\u0b4f").intern(), this.f1408f.l());
            }
            if (packageInfo.applicationInfo == null || (i2 = packageInfo.applicationInfo.labelRes) <= 0) {
                return true;
            }
            jSONObject.put(m652("涷Ẅ\u0b50ﾏ涿Ẍ\u0b5aﾠ涽Ẍ\u0b4eﾚ").intern(), this.f1407e.getString(i2));
            return true;
        } catch (PackageManager.NameNotFoundException e2) {
            h.a(e2);
            return false;
        }
    }
}
