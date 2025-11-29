package com.bytedance.sdk.openadsdk.core.i;

import a.b.a.g0;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.g.e;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.multipro.d.a;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.e.q;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: TTDnsSettings.java */
/* loaded from: classes.dex */
public class k implements e {

    /* renamed from: a  reason: collision with root package name */
    private String f2270a;

    /* renamed from: b  reason: collision with root package name */
    private c f2271b;

    private void c() {
        if (!TextUtils.isEmpty(this.f2270a)) {
            try {
                this.f2271b = c.a(new JSONObject(this.f2270a));
            } catch (Exception unused) {
            }
        }
    }

    private void d() {
        boolean b2 = b.b();
        String intern = m1429("쭟蒊蛟ﾖ쭕蒂蛃").intern();
        if (!b2) {
            ab e2 = e();
            if (!TextUtils.isEmpty(this.f2270a)) {
                e2.a(intern, this.f2270a);
            }
        } else if (!TextUtils.isEmpty(this.f2270a)) {
            a.a(m1429("쭏蒐蛳ﾛ쭕蒗蛳ﾌ쭞蒐蛘ﾖ쭕蒃蛟").intern(), intern, this.f2270a);
        }
    }

    private ab e() {
        return ab.a(m1429("쭏蒐蛳ﾛ쭕蒗蛳ﾌ쭞蒐蛘ﾖ쭕蒃蛟").intern(), n.a());
    }

    /* renamed from: ٌٌٍٍَََُُِِِّّْْْْٖٕٟٕٜٜٝٛٓٛٛٗ٘ٝٞ٘ٔ٘ٙ٘ٛٝ  reason: not valid java name and contains not printable characters */
    private static String m1429(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52027));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34020));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34476));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍٍَُُُِّّّْٖٖٜٟٟٟٕٖٖٞ٘ٚٛٚٞٙٓٙٗ٘ٝٙٙ  reason: not valid java name and contains not printable characters */
    private static int m1430(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1775216237);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void b() {
        e.a(n.a()).a(new q() { // from class: com.bytedance.sdk.openadsdk.core.i.k.1
            /* renamed from: ًًًًٌٌٌٍٍُِّْْْٖٜٖٟٕٜٗ٘ٚٚٔ٘ٗ٘ٙٝٝٓٚ٘٘٘٘ٗٝ  reason: not valid java name and contains not printable characters */
            private static int m1431(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1731439697);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٍٍٍََََِّْٖٜٕٜٜٜٕٕٕٟٚٔٛٞٛٚٞٓٙٚٓٓٚٚٛٓٛٞٙ  reason: not valid java name and contains not printable characters */
            private static String m1432(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 37336));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 29248));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49353));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.c.b.a.e.q
            public String a(String str) {
                return k.this.a(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.i.e
    public void a() {
        boolean b2 = b.b();
        String intern = m1429("쭟蒊蛟ﾖ쭕蒂蛃").intern();
        if (b2) {
            this.f2270a = a.b(m1429("쭏蒐蛳ﾛ쭕蒗蛳ﾌ쭞蒐蛘ﾖ쭕蒃蛟").intern(), intern, "");
            c();
            return;
        }
        this.f2270a = e().b(intern, "");
        c();
    }

    @Override // com.bytedance.sdk.openadsdk.core.i.e
    public void a(@g0 JSONObject jSONObject) {
        this.f2271b = c.a(jSONObject);
        c cVar = this.f2271b;
        if (cVar != null) {
            this.f2270a = cVar.c().toString();
        }
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        HashMap<String, d> hashMap;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        long currentTimeMillis = System.currentTimeMillis();
        d dVar = null;
        c cVar = this.f2271b;
        if (!(cVar == null || (hashMap = cVar.f2240b) == null)) {
            dVar = hashMap.get(str);
        }
        if (dVar == null) {
            if (str.equals(m1429("쭒蒗蚂ﾌ쭕蒗蛟ﾛ쭐蓊蛏ﾐ쭖").intern())) {
                h.a(this).a();
            }
            return str;
        } else if (dVar.d()) {
            h.a(this).a();
            return str;
        } else {
            String e2 = dVar.e();
            if (TextUtils.isEmpty(e2)) {
                h.a(this).a();
            } else {
                a(dVar, System.currentTimeMillis() - currentTimeMillis);
            }
            return e2;
        }
    }

    private void a(d dVar, long j2) {
        if (dVar != null && !dVar.g() && !TextUtils.isEmpty(dVar.a())) {
            dVar.a(true);
            com.bytedance.sdk.openadsdk.f.a.a aVar = new com.bytedance.sdk.openadsdk.f.a.a();
            aVar.a(m1429("쭟蒊蛟ﾠ쭉蒁蛟ﾐ쭗蒑蛘ﾖ쭔蒊蛳ﾋ쭒蒉蛉").intern());
            aVar.a(m1429("쭟蒊蛟ﾠ쭓蒋蛟ﾋ").intern(), dVar.a());
            aVar.a(m1429("쭟蒊蛟ﾠ쭟蒑蛞ﾞ쭏蒍蛃ﾑ").intern(), Long.valueOf(j2));
            com.bytedance.sdk.openadsdk.f.a.a().a(aVar);
        }
    }
}
