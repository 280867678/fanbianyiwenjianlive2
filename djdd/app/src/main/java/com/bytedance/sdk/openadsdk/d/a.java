package com.bytedance.sdk.openadsdk.d;

import a.b.a.g0;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.downloadnew.core.b;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsAppAdDownloadManager.java */
/* loaded from: classes.dex */
public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private final k f2905a;

    /* renamed from: b  reason: collision with root package name */
    private final b f2906b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, b> f2907c = new HashMap();

    private a(b bVar, k kVar) {
        this.f2906b = bVar;
        this.f2905a = kVar;
    }

    /* renamed from: ًًًًٌَُُُِّّْْْٜٖٜٜٜٖٕٕٝٔٗ٘ٞٓٞٝٔٔٝٛٚٙٞٔٙ  reason: not valid java name and contains not printable characters */
    private static String m1917(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17905));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16162));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36715));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٍٍََُُُُُِِِّّٜٕٖٜٖٖٟٚٗٞٓٗ٘ٓٛٗٝ٘ٔٓ  reason: not valid java name and contains not printable characters */
    private static int m1918(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1616759358);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void b() {
        for (b bVar : this.f2907c.values()) {
            if (bVar != null) {
                bVar.c();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void c() {
        b();
        for (b bVar : this.f2907c.values()) {
            if (bVar != null) {
                bVar.d();
            }
        }
        this.f2907c.clear();
    }

    public static a a(b bVar, k kVar) {
        return new a(bVar, kVar);
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a() {
        for (b bVar : this.f2907c.values()) {
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void b(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject != null && this.f2906b != null && (optJSONObject = jSONObject.optJSONObject(m1917("䖕㽃輟ﾞ").intern())) != null) {
            b bVar = this.f2907c.get(a(optJSONObject, (String) null).H().b());
            if (bVar != null) {
                bVar.g();
            }
        }
    }

    private k a(JSONObject jSONObject, String str) {
        String str2 = null;
        if (jSONObject == null) {
            return null;
        }
        k kVar = new k();
        kVar.a(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            kVar.h(str);
        }
        if (this.f2905a == null) {
            return kVar;
        }
        if (kVar.H() != null) {
            str2 = kVar.H().b();
        }
        if (TextUtils.isEmpty(str2)) {
            return this.f2905a;
        }
        return (this.f2905a.H() == null || !str2.equals(this.f2905a.H().b())) ? kVar : this.f2905a;
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a(Context context, JSONObject jSONObject, String str, int i2, boolean z) {
        JSONObject optJSONObject;
        if (context != null && jSONObject != null && (optJSONObject = jSONObject.optJSONObject(m1917("䖕㽃輟ﾞ").intern())) != null) {
            a(context, a(optJSONObject, str), optJSONObject, i2, z);
        }
    }

    private void a(Context context, k kVar, JSONObject jSONObject, int i2, boolean z) {
        if (context != null && kVar != null && kVar.H() != null && jSONObject != null && this.f2906b != null && this.f2907c.get(kVar.H().b()) == null) {
            String a2 = af.a(i2);
            if (!TextUtils.isEmpty(a2)) {
                this.f2907c.put(kVar.H().b(), a(context, kVar, jSONObject, a2, z));
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a(Context context, JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (context != null && jSONObject != null && (optJSONObject = jSONObject.optJSONObject(m1917("䖕㽃輟ﾞ").intern())) != null) {
            a(context, a(optJSONObject, (String) null));
        }
    }

    private void a(Context context, k kVar) {
        if (context != null && kVar != null && kVar.H() != null) {
            b bVar = this.f2907c.get(kVar.H().b());
            if (bVar != null) {
                bVar.h();
            }
            if (context instanceof TTBaseVideoActivity) {
                ((TTBaseVideoActivity) context).E();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.d.c
    public void a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject(m1917("䖕㽃輟ﾞ").intern())) != null) {
            a(a(optJSONObject, (String) null), optJSONObject);
        }
    }

    private void a(k kVar, JSONObject jSONObject) {
        if (this.f2906b != null && kVar != null && kVar.H() != null) {
            String b2 = kVar.H().b();
            if (this.f2907c.containsKey(b2)) {
                this.f2907c.remove(b2);
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(m1917("䖜㽇輘ﾌ䖐㽅輎").intern(), m1917("䖂㽗輈ﾜ䖔㽑輘").intern());
                    jSONObject2.put(m1917("䖂㽖輊ﾋ䖄㽑").intern(), m1917("䖄㽌輘ﾊ䖓㽑輈ﾍ䖘㽀輎ﾛ").intern());
                    jSONObject2.put(m1917("䖐㽒輛ﾞ䖕").intern(), jSONObject);
                    this.f2906b.a(m1917("䖐㽒輛ﾠ䖐㽆輴ﾚ䖇㽇輅ﾋ").intern(), jSONObject2);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private b a(@g0 final Context context, @g0 final k kVar, @g0 final JSONObject jSONObject, @g0 String str, final boolean z) {
        b b2 = com.bytedance.sdk.openadsdk.downloadnew.a.b(context, kVar, str);
        b2.a(new TTAppDownloadListener() { // from class: com.bytedance.sdk.openadsdk.d.a.1
            private void a(String... strArr) {
                if (strArr != null && strArr.length % 2 == 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(m1920("穮뼅闍ﾌ穢뼇闛").intern(), m1920("穰뼕闝ﾜ穦뼓闍").intern());
                        jSONObject2.put(m1920("穢뼐闎ﾞ穧").intern(), jSONObject);
                        for (int i2 = 0; i2 < strArr.length; i2 += 2) {
                            jSONObject2.put(strArr[i2], strArr[i2 + 1]);
                        }
                        a.this.f2906b.a(m1920("穢뼐闎ﾠ穢뼄闡ﾚ穵뼅闐ﾋ").intern(), jSONObject2);
                    } catch (JSONException unused) {
                        s.b(m1920("穉뼓闿ﾏ穳뼡闚ﾻ穬뼗闐ﾓ穬뼁闚ﾲ穢뼎闟ﾘ穦뼒").intern(), m1920("穉뼳闱ﾱ穆뼘闝ﾚ穳뼔闗ﾐ穭").intern());
                    }
                }
            }

            /* renamed from: ًًٌٌٍٍٍَّّّْْْْٖٜٜٟٕٜٞٓٝٗٗٙٚٓٛٓٝٓ٘ٙٞٙ٘ٝ٘  reason: not valid java name and contains not printable characters */
            private static int m1919(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 246629889;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌَُِِّّّّْْْْٖٟٜٜٜٜٟٜٖٙٛٗٗٞٗٓٞٛٞٛٛٚٗٝٗ  reason: not valid java name and contains not printable characters */
            private static String m1920(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 31235));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 48992));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 38334));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadActive(long j2, long j3, String str2, String str3) {
                a(m1920("穰뼔闟ﾋ究뼓").intern(), m1920("穧뼏闉ﾑ穯뼏闟ﾛ穜뼁闝ﾋ穪뼖闛").intern(), m1920("穷뼏闊ﾞ穯뼿關ﾆ穷뼅闍").intern(), String.valueOf(j2), m1920("穠뼕闌ﾍ穦뼎闊ﾠ穡뼙闊ﾚ穰").intern(), String.valueOf(j3));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadFailed(long j2, long j3, String str2, String str3) {
                a(m1920("穰뼔闟ﾋ究뼓").intern(), m1920("穧뼏闉ﾑ穯뼏闟ﾛ穜뼆闟ﾖ穯뼅闚").intern(), m1920("穷뼏闊ﾞ穯뼿關ﾆ穷뼅闍").intern(), String.valueOf(j2), m1920("穠뼕闌ﾍ穦뼎闊ﾠ穡뼙闊ﾚ穰").intern(), String.valueOf(j3));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadFinished(long j2, String str2, String str3) {
                a(m1920("穰뼔闟ﾋ究뼓").intern(), m1920("穧뼏闉ﾑ穯뼏闟ﾛ穜뼆闗ﾑ穪뼓闖ﾚ穧").intern(), m1920("穷뼏闊ﾞ穯뼿關ﾆ穷뼅闍").intern(), String.valueOf(j2), m1920("穠뼕闌ﾍ穦뼎闊ﾠ穡뼙闊ﾚ穰").intern(), String.valueOf(j2));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onDownloadPaused(long j2, long j3, String str2, String str3) {
                a(m1920("穰뼔闟ﾋ究뼓").intern(), m1920("穧뼏闉ﾑ穯뼏闟ﾛ穜뼐闟ﾊ穰뼅闚").intern(), m1920("穷뼏闊ﾞ穯뼿關ﾆ穷뼅闍").intern(), String.valueOf(j2), m1920("穠뼕闌ﾍ穦뼎闊ﾠ穡뼙闊ﾚ穰").intern(), String.valueOf(j3));
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onIdle() {
                a(m1920("穰뼔闟ﾋ究뼓").intern(), m1920("穪뼄闒ﾚ").intern());
            }

            @Override // com.bytedance.sdk.openadsdk.TTAppDownloadListener
            public void onInstalled(String str2, String str3) {
                a(m1920("穰뼔闟ﾋ究뼓").intern(), m1920("穪뼎闍ﾋ穢뼌闒ﾚ穧").intern());
            }
        }, false);
        b2.a(new b.a() { // from class: com.bytedance.sdk.openadsdk.d.a.2
            /* renamed from: ًًٌٌٍٍَََََُُِّّّْْْٖٟٟٖٟٟٟٗٝٙ٘ٞٙٓٓٗٝٔٞ٘  reason: not valid java name and contains not printable characters */
            private static String m1921(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 24735));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55402));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 49688));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌَََُِّْْْٜٟٜٟٕٜٜٕٟٟٜٕٛٓٙٞٚٛٞٔٓٞٞ٘ٚٗ٘  reason: not valid java name and contains not printable characters */
            private static int m1922(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1500549862);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }
        });
        b2.a(3, new a.AbstractC0070a() { // from class: com.bytedance.sdk.openadsdk.d.a.3
            /* renamed from: ًًٌٌٌٌٍٍٍُُُِِِِّّْْْْٖٜٜٟ٘ٛٚٔٛٚٛٝ٘ٝٝٚٙٔ  reason: not valid java name and contains not printable characters */
            private static int m1923(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2126645308);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٌٍََُِِِّّْْٟٟٖٟٕٜٕٝٔٝٗٝٝٗٔٛٓٙٙٝٙٞٓٔ  reason: not valid java name and contains not printable characters */
            private static String m1924(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 6834));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 38374));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 54541));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a.AbstractC0070a
            public boolean a(int i2, k kVar2, String str2, String str3, Object obj) {
                if (i2 == 3 && kVar2 != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    boolean z2 = z;
                    String intern = m1924("\u1ad1閊핤ﾜ\u1ad9閹핾ﾋ\u1ad3閔핹ﾠ\u1ad6閃핹ﾞ\u1adb閊").intern();
                    Object intern2 = m1924("\u1ad1閊핤ﾜ\u1ad9閹핾ﾋ\u1ad3閔핹").intern();
                    if (!z2) {
                        char c2 = 65535;
                        switch (str3.hashCode()) {
                            case -1297985154:
                                if (str3.equals(m1924("\u1ad1閊핤ﾜ\u1ad9閹핮ﾐ\u1adc閒핤ﾑ\u1ac7閃").intern())) {
                                    c2 = 3;
                                    break;
                                }
                                break;
                            case -777040223:
                                if (str3.equals(m1924("\u1ad1閊핤ﾜ\u1ad9閹핢ﾏ\u1ad7閈").intern())) {
                                    c2 = 4;
                                    break;
                                }
                                break;
                            case 565370917:
                                if (str3.equals(intern)) {
                                    c2 = 0;
                                    break;
                                }
                                break;
                            case 1682049151:
                                if (str3.equals(m1924("\u1ad1閊핤ﾜ\u1ad9閹핽ﾞ\u1ac7閕함").intern())) {
                                    c2 = 2;
                                    break;
                                }
                                break;
                            case 1685366507:
                                if (str3.equals(intern2)) {
                                    c2 = 1;
                                    break;
                                }
                                break;
                        }
                        return (c2 == 0 || c2 == 1 || c2 == 2 || c2 == 3 || c2 == 4) ? false : true;
                    } else if (str3.equals(intern2)) {
                        d.a(context, kVar, str2, intern, (JSONObject) null);
                        return false;
                    }
                }
                return true;
            }
        });
        return b2;
    }
}
