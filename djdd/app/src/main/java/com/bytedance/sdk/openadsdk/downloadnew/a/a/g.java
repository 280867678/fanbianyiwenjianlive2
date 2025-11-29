package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import a.b.a.h0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.d.a.g.e;
import d.k.a.d.a.g.f;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: LibUrlConnection4DZ.java */
/* loaded from: classes.dex */
public class g implements f {

    /* renamed from: a  reason: collision with root package name */
    protected final WeakReference<Context> f2985a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LibUrlConnection4DZ.java */
    /* loaded from: classes.dex */
    public static class a {
        public static void a() {
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.g.a.1
                /* renamed from: ًًًٌٌٍٍََُِِّّّٖٕٕٖٜٕٜٜٖ٘ٙٝٔٞٔٝٔٛٙٗٝٔٛٔٞ  reason: not valid java name and contains not printable characters */
                private static int m1999(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 263648176;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًٍَُُِّّْْْْٖٖٟٕٖٟٕٕٜٞٔٝٝٝٛٝ٘ٔٗٚٝٚٞٔٞ٘ٙٛ  reason: not valid java name and contains not printable characters */
                private static String m2000(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 4099));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 23948));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 39891));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // javax.net.ssl.HostnameVerifier
                @SuppressLint({"BadHostnameVerifier"})
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
            HttpsURLConnection.setDefaultSSLSocketFactory(new h());
        }

        /* renamed from: ٌٌٍَََُُُِِّْْٟٖٖٝٔٛٚٓٔٞٗٛٛٔٔٔٝٔٛ٘ٓٛٓ٘ٚٗ  reason: not valid java name and contains not printable characters */
        private static int m1997(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 465092197;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍَُُِْْْْْٜٖٕٜٖٕٟٜٜٝٓٛٗٚٔٞٝٛ٘ٝٗٞٛٛٔٓٚٞ  reason: not valid java name and contains not printable characters */
        private static String m1998(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18323));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13342));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1956));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public g(Context context) {
        this.f2985a = new WeakReference<>(context);
    }

    /* renamed from: ًًٌٌٌٍٍٍَََِّْٕٟٖٟٟٔٚ٘٘ٝ٘ٞٛٓٓٞٚٓٗٛٝٓٔٛٗٗ  reason: not valid java name and contains not printable characters */
    private static int m1993(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1077596767);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌَُُّْْٜٖٟٕٖٟٖٗٔٞٗٝٞٓٙٗ٘ٛٝٗٞٔٙٔٓٝٔٞٓٓٞٞٞ  reason: not valid java name and contains not printable characters */
    private static String m1994(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 55088));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58716));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41248));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.k.a.d.a.g.f
    public e a(int i2, String str, List<com.ss.android.socialbase.downloader.f.e> list) throws IOException {
        final int responseCode;
        final HttpURLConnection a2 = a(str, list);
        if (a2 == null || (responseCode = a2.getResponseCode()) < 200 || responseCode >= 300) {
            return null;
        }
        final Map<String, String> a3 = a(a2);
        InputStream inputStream = a2.getInputStream();
        String contentEncoding = a2.getContentEncoding();
        final GZIPInputStream gZIPInputStream = (TextUtils.isEmpty(contentEncoding) || !contentEncoding.contains(m1994("흗\ue526ꅉﾏ").intern())) ? inputStream : new GZIPInputStream(inputStream);
        return new e() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.g.1
            /* renamed from: ًًًٌٌٍٍٍٍَُُِِِّْٜٖٕٟٖٕٜٕٕٗٙ٘٘ٓٝٙٗٝٗ٘ٓٓٚ  reason: not valid java name and contains not printable characters */
            private static int m1995(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ (-488471458);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًًَُِِِّّّّٜٜٖٖٕٜٖٖٛ٘ٔٝٙٓٛٓ٘ٔٙٛ٘ٞ٘ٚٛ٘  reason: not valid java name and contains not printable characters */
            private static String m1996(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 28551));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 21372));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 23796));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.k.a.d.a.g.e
            public InputStream a() {
                return gZIPInputStream;
            }

            @Override // d.k.a.d.a.g.c
            public int b() {
                return responseCode;
            }

            @Override // d.k.a.d.a.g.c
            public void c() {
            }

            @Override // d.k.a.d.a.g.e
            public void d() {
                try {
                    a2.disconnect();
                } catch (Exception unused) {
                }
            }

            @Override // d.k.a.d.a.g.c
            public String a(String str2) {
                return (String) a3.get(str2);
            }
        };
    }

    @h0
    private HttpURLConnection a(String str, List<com.ss.android.socialbase.downloader.f.e> list) {
        HttpURLConnection httpURLConnection;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith(m1994("흘\ue528ꅔﾏ흃").intern())) {
                a.a();
            }
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setInstanceFollowRedirects(false);
                httpURLConnection2.setRequestProperty(m1994("흑\ue53fꅃﾚ흀\ue528").intern(), m1994("휚\ue573ꄊ").intern());
                httpURLConnection2.setRequestProperty(m1994("흓\ue533ꅎﾑ흕\ue53fꅔﾖ흟\ue532").intern(), m1994("흻\ue539ꅅﾏ휝\ue51dꅌﾖ흆\ue539").intern());
                if (list != null && !list.isEmpty()) {
                    for (com.ss.android.socialbase.downloader.f.e eVar : list) {
                        httpURLConnection2.setRequestProperty(eVar.a(), eVar.b());
                    }
                }
                httpURLConnection2.connect();
                int responseCode = httpURLConnection2.getResponseCode();
                return ((responseCode < 200 || responseCode >= 300) && responseCode >= 300 && responseCode < 400) ? a(httpURLConnection2.getHeaderField(m1994("흼\ue533ꅃﾞ흄\ue535ꅏﾑ").intern()), list) : httpURLConnection2;
            } catch (Exception unused) {
                return httpURLConnection;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    private Map<String, String> a(HttpURLConnection httpURLConnection) {
        HashMap hashMap = new HashMap();
        int size = httpURLConnection.getHeaderFields().size();
        for (int i2 = 0; i2 < size; i2++) {
            hashMap.put(httpURLConnection.getHeaderFieldKey(i2), httpURLConnection.getHeaderField(i2));
        }
        return hashMap;
    }
}
