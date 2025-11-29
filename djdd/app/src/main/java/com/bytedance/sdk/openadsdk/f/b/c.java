package com.bytedance.sdk.openadsdk.f.b;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.c.i;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.f.a.b;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* compiled from: LogUploaderImpl.java */
/* loaded from: classes.dex */
public class c implements com.bytedance.sdk.openadsdk.f.b.a {

    /* renamed from: b  reason: collision with root package name */
    private final List<a> f3067b = Collections.synchronizedList(new LinkedList());

    /* renamed from: c  reason: collision with root package name */
    private final ExecutorService f3068c = Executors.newSingleThreadExecutor();

    /* renamed from: a  reason: collision with root package name */
    private final b f3066a = b.a();

    public static com.bytedance.sdk.openadsdk.f.b.a c() {
        return e.c();
    }

    /* renamed from: ٌٌٍٍَُُِِِِّّّْْٕٟٟٖٕٖٙٚ٘ٔٗٝ٘ٛٚٓٝٔٙٞٓ٘ٛٛ  reason: not valid java name and contains not printable characters */
    private static int m2067(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-64135616);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍٍٍٍََِّّّّْٟٜٜٟٜٖٞٞٔٔٗٚ٘ٚٓٝٛ٘ٚٗٚٞٚٚٓٛٚ  reason: not valid java name and contains not printable characters */
    private static String m2068(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10304));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8034));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34576));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a() {
        this.f3068c.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.f.b.c.1
            /* renamed from: ٌٌٍََُِِِِّّّْٟٕٟٖٜٜٙٞٚٙٔٛٓٔٞٚٛٝٗ٘ٚٝٙ٘ٓٝ  reason: not valid java name and contains not printable characters */
            private static String m2069(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 19599));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 7298));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 9568));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٌٌٍٍَََِِِّّْٖٖٟٜٜٜٜٜٖٟٕٜ٘ٔ٘ٗٓٓٚ٘ٙٗ  reason: not valid java name and contains not printable characters */
            private static int m2070(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1727592679;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                List<a> d2 = c.this.f3066a.d();
                if (d2 != null) {
                    c.this.f3067b.addAll(d2);
                }
                c.this.f3066a.c();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void b() {
        ExecutorService executorService = this.f3068c;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(b bVar) {
        a(bVar, false);
    }

    @Override // com.bytedance.sdk.openadsdk.f.b.a
    public void a(b bVar, boolean z) {
        if (bVar != null && j.a()) {
            a aVar = new a(UUID.randomUUID().toString(), bVar.a());
            if (z) {
                n.e().a(aVar);
            } else {
                n.d().a(aVar);
            }
        }
    }

    /* compiled from: LogUploaderImpl.java */
    /* loaded from: classes.dex */
    public static class a implements i {

        /* renamed from: a  reason: collision with root package name */
        public final String f3070a;

        /* renamed from: b  reason: collision with root package name */
        public final JSONObject f3071b;

        public a(String str, JSONObject jSONObject) {
            this.f3070a = str;
            this.f3071b = jSONObject;
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString(m2071("ꗌ籍慪ﾞꗌ籫慭").intern(), null);
                JSONObject optJSONObject = jSONObject.optJSONObject(m2071("ꗅ籔慬ﾑꗔ").intern());
                if (!TextUtils.isEmpty(optString) && optJSONObject != null) {
                    return new a(optString, optJSONObject);
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        /* renamed from: ًًًٌٌٍٍََََُُُُِِّّٖٖٕٕٜٖٖٟٟٟٖٖٜٛٝٛٞٛٞٓٞ  reason: not valid java name and contains not printable characters */
        private static String m2071(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42400));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31778));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24841));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍٍٍَُُِِّّْٖٕٜٝ٘ٚٙٚٔ٘ٛٝٞٛٔٙٝٙٞٔٛٗٙٔٞٛ  reason: not valid java name and contains not printable characters */
        private static int m2072(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-254957907);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.c.i
        public String b() {
            return this.f3070a;
        }

        public String a() {
            if (TextUtils.isEmpty(this.f3070a) || this.f3071b == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m2071("ꗌ籍慪ﾞꗌ籫慭").intern(), this.f3070a);
                jSONObject.put(m2071("ꗅ籔慬ﾑꗔ").intern(), this.f3071b);
            } catch (Throwable unused) {
            }
            return jSONObject.toString();
        }
    }
}
