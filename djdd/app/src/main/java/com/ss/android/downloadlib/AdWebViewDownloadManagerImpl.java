package com.ss.android.downloadlib;

import a.b.a.a0;
import a.b.a.g0;
import a.b.a.h0;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import com.ss.android.downloadlib.f.h;
import d.k.a.a.a.c.c;
import d.k.a.a.a.c.d;
import d.k.a.b.b.a.a;
import d.k.a.b.b.a.b;
import d.k.a.b.b.a.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AdWebViewDownloadManagerImpl implements d.k.a.a.a.c.a.a {

    /* renamed from: e  reason: collision with root package name */
    private static String f5565e = "AdWebViewDownloadManagerImpl";

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f5566a = b.r.a().getSharedPreferences(m4689("\ue9a5㏓劘ﾈ\ue9b3㏁励ﾖ\ue9b3㏔劘ﾞ\ue9b2㏼劣ﾐ\ue9a1㏍劫ﾐ\ue9b7㏇劘ﾖ\ue9b8㏅动").intern(), 0);

    /* renamed from: b  reason: collision with root package name */
    private a<Long, WebViewDownloadInfo> f5567b = a();

    /* renamed from: c  reason: collision with root package name */
    private j f5568c = j.a(b.r.a());

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, JSONObject> f5569d = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    @a0
    /* loaded from: classes.dex */
    public static class WebViewDownloadInfo {
        long mAdId;
        String mAppName;
        String mDownloadUrl;
        long mExtValue;
        String mMimeType;
        String mPackageName;
        String mUserAgent;

        WebViewDownloadInfo(long j2, long j3, String str, String str2, String str3, String str4, String str5) {
            this.mAdId = j2;
            this.mExtValue = j3;
            this.mAppName = str;
            this.mDownloadUrl = str2;
            this.mPackageName = str3;
            this.mMimeType = str4;
            this.mUserAgent = str5;
        }

        static d.k.a.a.a.c.b createDownloadController() {
            boolean z = true;
            a.b a2 = new a.b().a(0).b(0).a(true);
            if (b.r.h().optInt(m4690("鞔\u31e8凑ﾑ鞜\u31e8凇ﾛ鞯\u31ea凇ﾑ鞑㇠凃ﾠ鞕\u31e9凇ﾝ鞜㇢").intern()) != 1) {
                z = false;
            }
            return a2.b(z).c(false).d(false).a();
        }

        static c createDownloadEventConfigure() {
            b.C0287b bVar = new b.C0287b();
            String intern = m4690("鞜\u31e6凈ﾛ鞙\u31e9凁ﾠ鞘ㆲ凹ﾛ鞟ㇰ凈ﾓ鞟\u31e6凂ﾠ鞑㇣凹ﾝ鞅ㇳ凒ﾐ鞞").intern();
            return bVar.a(intern).b(intern).k(m4690("鞓\u31eb减ﾜ鞛㇘凕ﾋ鞑ㇵ凒ﾠ鞔㇢凒ﾞ鞙\u31eb").intern()).l(m4690("鞓\u31eb减ﾜ鞛㇘凖ﾞ鞅ㇴ凃ﾠ鞔㇢凒ﾞ鞙\u31eb").intern()).m(m4690("鞓\u31eb减ﾜ鞛㇘凅ﾐ鞞ㇳ减ﾑ鞅㇢凹ﾛ鞕ㇳ凇ﾖ鞜").intern()).n(m4690("鞓\u31eb减ﾜ鞛㇘减ﾑ鞃ㇳ凇ﾓ鞜㇘凂ﾚ鞄\u31e6减ﾓ").intern()).o(m4690("鞓\u31eb减ﾜ鞛㇘凉ﾏ鞕\u31e9凹ﾛ鞕ㇳ凇ﾖ鞜").intern()).q(m4690("鞃ㇳ凉ﾍ鞑㇠凃ﾠ鞔㇢凈ﾆ鞯㇣凃ﾋ鞑\u31ee凊").intern()).a(1).a(false).b(true).d(false).a();
        }

        static d createDownloadModel(String str, WebViewDownloadInfo webViewDownloadInfo) {
            HashMap hashMap;
            if (!TextUtils.isEmpty(webViewDownloadInfo.mUserAgent)) {
                hashMap = new HashMap();
                hashMap.put(m4690("鞥ㇴ凃ﾍ韝㇆凁ﾚ鞞ㇳ").intern(), webViewDownloadInfo.mUserAgent);
            } else {
                hashMap = null;
            }
            return new c.b().a(webViewDownloadInfo.mAdId).b(webViewDownloadInfo.mExtValue).a(str).d(webViewDownloadInfo.mDownloadUrl).b(webViewDownloadInfo.mPackageName).f(webViewDownloadInfo.mAppName).g(webViewDownloadInfo.mMimeType).a(hashMap).a();
        }

        static WebViewDownloadInfo fromJson(JSONObject jSONObject) {
            String intern = m4690("鞑㇣凯ﾛ").intern();
            if (jSONObject == null) {
                return null;
            }
            try {
                return new WebViewDownloadInfo(h.a(jSONObject, intern), h.a(jSONObject, intern), jSONObject.optString(m4690("鞑ㇷ凖ﾱ鞑\u31ea凃").intern()), jSONObject.optString(m4690("鞔\u31e8凑ﾑ鞜\u31e8凇ﾛ鞥ㇵ凊").intern()), jSONObject.optString(m4690("鞀\u31e6凅ﾔ鞑㇠凃ﾱ鞑\u31ea凃").intern()), jSONObject.optString(m4690("鞝\u31ee凋ﾚ鞤ㇾ凖ﾚ").intern()), jSONObject.optString(m4690("鞅ㇴ凃ﾍ鞱㇠凃ﾑ鞄").intern()));
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }

        static JSONObject toJson(WebViewDownloadInfo webViewDownloadInfo) {
            if (webViewDownloadInfo == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(m4690("鞑㇣凯ﾛ").intern(), webViewDownloadInfo.mAdId);
                jSONObject.put(m4690("鞕ㇿ凒ﾩ鞑\u31eb凓ﾚ").intern(), webViewDownloadInfo.mExtValue);
                jSONObject.put(m4690("鞑ㇷ凖ﾱ鞑\u31ea凃").intern(), webViewDownloadInfo.mAppName);
                jSONObject.put(m4690("鞔\u31e8凑ﾑ鞜\u31e8凇ﾛ鞥ㇵ凊").intern(), webViewDownloadInfo.mDownloadUrl);
                jSONObject.put(m4690("鞀\u31e6凅ﾔ鞑㇠凃ﾱ鞑\u31ea凃").intern(), webViewDownloadInfo.mPackageName);
                jSONObject.put(m4690("鞝\u31ee凋ﾚ鞤ㇾ凖ﾚ").intern(), webViewDownloadInfo.mMimeType);
                jSONObject.put(m4690("鞅ㇴ凃ﾍ鞱㇠凃ﾑ鞄").intern(), webViewDownloadInfo.mUserAgent);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return jSONObject;
        }

        /* renamed from: ًًًٌٌٍََُُُُُِِِّّّّٖٖٕ٘ٔٛٗٝٛٞٓٛٗٚ٘ٗ٘ٛٔٓ  reason: not valid java name and contains not printable characters */
        private static String m4690(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38896));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12679));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20902));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍَُُِّْْْٜٟٟٖٟٕٖٔٛ٘٘ٔٗٓٓٓٗٛٗٔٝٝٗٓٚٛ  reason: not valid java name and contains not printable characters */
        private static int m4691(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-575909310);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a<K, T> extends LinkedHashMap<K, T> {

        /* renamed from: a  reason: collision with root package name */
        final int f5570a;

        public a(int i2, int i3) {
            super(i3, 0.75f, true);
            this.f5570a = i2;
            if (i2 <= 0) {
                throw new IllegalArgumentException(m4692("啉ೞ❘ﾬ啍\u0cc5❅\uffdf唘ಂ\u2700ￏ").intern());
            }
        }

        /* renamed from: ًًٍَُِِّْْْٖٟٕٟٟٔٗٚٔٞ٘ٓٗٗٞٗٝٛٗ٘٘ٞٓٗٛٙٚٞٙ  reason: not valid java name and contains not printable characters */
        private static String m4692(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21796));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3263));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10016));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٌٌََََُُِِّّّّْْٜٟٟٟٟٖٖٛٛٗٔ٘ٝٛٗٗٔٛٞٛٚ  reason: not valid java name and contains not printable characters */
        private static int m4693(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 942882899;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, T> entry) {
            return size() > this.f5570a;
        }
    }

    private AdWebViewDownloadManagerImpl() {
        this.f5568c.a(this);
    }

    private void a(long j2, String str) {
        if (this.f5567b.containsKey(Long.valueOf(j2))) {
            WebViewDownloadInfo webViewDownloadInfo = this.f5567b.get(Long.valueOf(j2));
            if (webViewDownloadInfo != null) {
                webViewDownloadInfo.mPackageName = str;
            }
            this.f5567b.put(Long.valueOf(j2), webViewDownloadInfo);
            a(this.f5567b);
        }
    }

    /* renamed from: ًًًٌٌٍٍُُِِِّّٟٜٕٟٜٗٛٔٓٛٙٔٔٛ٘ٗ٘ٗٗٔٝ٘ٔ٘ٗٚ  reason: not valid java name and contains not printable characters */
    private static int m4688(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-367069352);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍِِّّْٕٕٕٕٟٕٟٕٖٖٔٛٙٝ٘ٚٚٞٓٛٞٞٛٗٛٔٚٞٓٓ  reason: not valid java name and contains not printable characters */
    private static String m4689(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59862));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13219));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21191));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.k.a.a.a.c.a.a
    public void a(@g0 com.ss.android.socialbase.downloader.f.c cVar) {
    }

    @Override // d.k.a.a.a.c.a.a
    public void a(@g0 com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar, String str) {
    }

    @Override // d.k.a.a.a.c.a.a
    public void a(com.ss.android.socialbase.downloader.f.c cVar, String str) {
    }

    @Override // d.k.a.a.a.c.a.a
    public void a(@g0 d dVar, @h0 d.k.a.a.a.c.b bVar, @h0 d.k.a.a.a.c.c cVar) {
    }

    @Override // d.k.a.a.a.c.a.a
    public void b(@g0 com.ss.android.socialbase.downloader.f.c cVar, String str) {
        long j2;
        String I0 = cVar.I0();
        if (!TextUtils.isEmpty(I0)) {
            try {
                j2 = h.a(new JSONObject(I0), m4689("\ue9b3㏛劳ﾍ\ue9b7").intern());
            } catch (JSONException e2) {
                e2.printStackTrace();
                j2 = 0;
            }
            if (this.f5567b.containsKey(Long.valueOf(j2))) {
                a(j2, str);
            }
        }
    }

    private a<Long, WebViewDownloadInfo> a() {
        a<Long, WebViewDownloadInfo> aVar = new a<>(8, 8);
        try {
            JSONObject jSONObject = new JSONObject(this.f5566a.getString(m4689("\ue9bd㏆劾ﾠ\ue9b2㏌劰ﾑ\ue9ba㏌劦ﾛ\ue989㏊助ﾙ\ue9b9㏼劫ﾖ\ue9a5㏗").intern(), ""));
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                WebViewDownloadInfo fromJson = WebViewDownloadInfo.fromJson(jSONObject.optJSONObject(next));
                if (fromJson != null) {
                    aVar.put(Long.valueOf(next), fromJson);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return aVar;
    }

    private void a(Map<Long, WebViewDownloadInfo> map) {
        if (map != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<Long, WebViewDownloadInfo> entry : map.entrySet()) {
                    jSONObject.put(String.valueOf(entry.getKey()), WebViewDownloadInfo.toJson(entry.getValue()));
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            this.f5566a.edit().putString(m4689("\ue9bd㏆劾ﾠ\ue9b2㏌劰ﾑ\ue9ba㏌劦ﾛ\ue989㏊助ﾙ\ue9b9㏼劫ﾖ\ue9a5㏗").intern(), jSONObject.toString()).apply();
        }
    }
}
