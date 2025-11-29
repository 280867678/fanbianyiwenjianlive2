package com.tencent.liteav.network;

import android.content.Context;
import android.os.Handler;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tencent.liteav.basic.f.b;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Iterator;
import java.util.Vector;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: TXRTMPAccUrlFetcher.java */
/* loaded from: classes3.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private String f1352a = "";

    /* renamed from: b  reason: collision with root package name */
    private String f1353b = "";
    private int c = 0;
    private String d = "";
    private Handler e;

    /* compiled from: TXRTMPAccUrlFetcher.java */
    /* loaded from: classes3.dex */
    public interface a {
        void a(int i, String str, Vector<e> vector);
    }

    public k(Context context) {
        if (context != null) {
            this.e = new Handler(context.getMainLooper());
        }
    }

    public String a() {
        return this.f1352a;
    }

    public String b() {
        return this.f1353b;
    }

    public int c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public int a(String str, int i, final a aVar) {
        this.f1352a = "";
        this.f1353b = "";
        this.c = 0;
        this.d = "";
        if (str == null || str.isEmpty()) {
            return -1;
        }
        final String streamIDByStreamUrl = TXCCommonUtil.getStreamIDByStreamUrl(str);
        if (streamIDByStreamUrl == null || streamIDByStreamUrl.isEmpty()) {
            return -2;
        }
        final String a2 = a("bizid", str);
        final String a3 = a("txSecret", str);
        final String a4 = a("txTime", str);
        if (!a(true, a2, a4, a3)) {
            return -3;
        }
        a(streamIDByStreamUrl, a2, a3, a4, i, new a() { // from class: com.tencent.liteav.network.k.1
            @Override // com.tencent.liteav.network.k.a
            public void a(int i2, String str2, Vector<e> vector) {
                k.this.f1352a = streamIDByStreamUrl;
                k.this.f1353b = a2;
                k.this.c = i2;
                k.this.d = str2;
                if (vector == null || vector.isEmpty()) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.a(i2, str2, null);
                        return;
                    }
                    return;
                }
                Vector<e> vector2 = new Vector<>();
                Iterator<e> it2 = vector.iterator();
                while (it2.hasNext()) {
                    e next = it2.next();
                    String str3 = next.f1340a;
                    if (str3.indexOf("?") != -1) {
                        str3 = str3.substring(0, str3.indexOf("?"));
                    }
                    vector2.add(new e(str3 + "?txSecret=" + a3 + "&txTime=" + a4 + "&bizid=" + a2, next.f1341b));
                }
                if (aVar != null) {
                    Iterator<e> it3 = vector2.iterator();
                    while (it3.hasNext()) {
                        e next2 = it3.next();
                        TXCLog.e("TXRTMPAccUrlFetcher", "accurl = " + next2.f1340a + " quic = " + next2.f1341b);
                    }
                    aVar.a(i2, str2, vector2);
                }
            }
        });
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(boolean z, String str, String str2, String str3) {
        return z ? str != null && !str.isEmpty() && str2 != null && !str2.isEmpty() && str3 != null && !str3.isEmpty() : (str == null || str2 == null || str3 == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long e() {
        return b.a().a("Network", "AccRetryCountWithoutSecret");
    }

    private void a(final String str, final String str2, final String str3, final String str4, final int i, final a aVar) {
        new Thread("getRTMPAccUrl") { // from class: com.tencent.liteav.network.k.2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0218 A[Catch: Exception -> 0x025b, TryCatch #1 {Exception -> 0x025b, blocks: (B:59:0x0203, B:61:0x0209, B:63:0x0218, B:65:0x021d, B:67:0x0223, B:69:0x0232, B:70:0x0236, B:72:0x023c, B:73:0x0246, B:75:0x024c), top: B:93:0x0203 }] */
            /* JADX WARN: Removed duplicated region for block: B:93:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r12v0 */
            /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
            /* JADX WARN: Type inference failed for: r12v3 */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                String str5;
                Exception e;
                JSONArray jSONArray;
                String str6 = "message";
                String str7 = str2;
                boolean z = false;
                int intValue = (str7 == null || str7.isEmpty()) ? 0 : Integer.valueOf(str2).intValue();
                int i2 = 5;
                ?? r12 = 1;
                if (!k.this.a(true, str2, str4, str3) && (i2 = (int) k.this.e()) <= 0) {
                    i2 = 1;
                }
                int i3 = i2;
                final String str8 = "";
                final int i4 = -1;
                while (i3 >= r12) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("bizid", intValue);
                        jSONObject.put("stream_id", str);
                        jSONObject.put("txSecret", str3);
                        jSONObject.put("txTime", str4);
                        int i5 = r12 == true ? 1 : 0;
                        int i6 = r12 == true ? 1 : 0;
                        jSONObject.put("type", i5);
                        String jSONObject2 = jSONObject.toString();
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL("https://livepull.myqcloud.com/getpulladdr").openConnection();
                        httpsURLConnection.setDoOutput(r12);
                        httpsURLConnection.setDoInput(r12);
                        httpsURLConnection.setUseCaches(z);
                        httpsURLConnection.setConnectTimeout(5000);
                        httpsURLConnection.setReadTimeout(5000);
                        httpsURLConnection.setRequestMethod("POST");
                        httpsURLConnection.setRequestProperty("Charsert", "UTF-8");
                        httpsURLConnection.setRequestProperty("Content-Type", "text/plain;");
                        httpsURLConnection.setRequestProperty("Content-Length", String.valueOf(jSONObject2.length()));
                        TXCLog.e("TXRTMPAccUrlFetcher", "getAccelerateStreamPlayUrl: sendHttpRequest[ " + jSONObject2 + "] retryIndex = " + i3);
                        new DataOutputStream(httpsURLConnection.getOutputStream()).write(jSONObject2.getBytes());
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                        String str9 = "";
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            str9 = str9 + readLine;
                        }
                        TXCLog.e("TXRTMPAccUrlFetcher", "getAccelerateStreamPlayUrl: receive response, strResponse = " + str9);
                        JSONObject jSONObject3 = (JSONObject) new JSONTokener(str9).nextValue();
                        if (jSONObject3.has("code")) {
                            i4 = jSONObject3.getInt("code");
                        }
                        if (i4 != 0) {
                            if (jSONObject3.has(str6)) {
                                str8 = jSONObject3.getString(str6);
                            }
                            TXCLog.e("TXRTMPAccUrlFetcher", "getAccelerateStreamPlayUrl: errorCode = " + i4 + " errorMessage = " + str8);
                        }
                        if (jSONObject3.has("pull_addr")) {
                            final Vector vector = new Vector();
                            final Vector vector2 = new Vector();
                            JSONArray jSONArray2 = jSONObject3.getJSONArray("pull_addr");
                            if (!(jSONArray2 == null || jSONArray2.length() == 0)) {
                                int i7 = 0;
                                while (i7 < jSONArray2.length()) {
                                    JSONObject jSONObject4 = (JSONObject) jSONArray2.get(i7);
                                    if (jSONObject4 != null) {
                                        String string = jSONObject4.getString("rtmp_url");
                                        jSONArray = jSONArray2;
                                        boolean z2 = jSONObject4.getInt("proto") == 1;
                                        StringBuilder sb = new StringBuilder();
                                        str5 = str6;
                                        try {
                                            sb.append("getAccelerateStreamPlayUrl: streamUrl = ");
                                            sb.append(string);
                                            sb.append(" Q channel = ");
                                            sb.append(z2);
                                            TXCLog.e("TXRTMPAccUrlFetcher", sb.toString());
                                            String streamIDByStreamUrl = TXCCommonUtil.getStreamIDByStreamUrl(string);
                                            if (streamIDByStreamUrl != null && streamIDByStreamUrl.equalsIgnoreCase(str)) {
                                                if (z2) {
                                                    vector.add(new e(string, z2));
                                                } else {
                                                    vector2.add(new e(string, z2));
                                                }
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            TXCLog.e("TXRTMPAccUrlFetcher", "getAccelerateStreamPlayUrl exception");
                                            e.printStackTrace();
                                            z = false;
                                            Thread.sleep(1000L, 0);
                                            i3--;
                                            str6 = str5;
                                            r12 = 1;
                                        }
                                    } else {
                                        jSONArray = jSONArray2;
                                        str5 = str6;
                                    }
                                    i7++;
                                    jSONArray2 = jSONArray;
                                    str6 = str5;
                                }
                                str5 = str6;
                                if (i != 1) {
                                    try {
                                        if (vector2.size() > 0) {
                                            k.this.e.post(new Runnable() { // from class: com.tencent.liteav.network.k.2.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    a aVar2 = aVar;
                                                    if (aVar2 != null) {
                                                        aVar2.a(0, "Success", vector2);
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        TXCLog.e("TXRTMPAccUrlFetcher", "getAccelerateStreamPlayUrl exception");
                                        e.printStackTrace();
                                        z = false;
                                        Thread.sleep(1000L, 0);
                                        i3--;
                                        str6 = str5;
                                        r12 = 1;
                                    }
                                } else if (i != 2) {
                                    Iterator it2 = vector2.iterator();
                                    while (it2.hasNext()) {
                                        vector.add((e) it2.next());
                                    }
                                    if (vector.size() > 0) {
                                        k.this.e.post(new Runnable() { // from class: com.tencent.liteav.network.k.2.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                a aVar2 = aVar;
                                                if (aVar2 != null) {
                                                    aVar2.a(0, "Success", vector);
                                                }
                                            }
                                        });
                                        return;
                                    }
                                } else if (vector.size() > 0) {
                                    k.this.e.post(new Runnable() { // from class: com.tencent.liteav.network.k.2.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            a aVar2 = aVar;
                                            if (aVar2 != null) {
                                                aVar2.a(0, "Success", vector);
                                            }
                                        }
                                    });
                                    return;
                                }
                            }
                            str5 = str6;
                            TXCLog.e("TXRTMPAccUrlFetcher", "getAccelerateStreamPlayUrl: no pull_addr");
                            if (i != 1) {
                            }
                        } else {
                            str5 = str6;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str5 = str6;
                    }
                    z = false;
                    try {
                        Thread.sleep(1000L, 0);
                    } catch (Exception e5) {
                        TXCLog.e("TXRTMPAccUrlFetcher", "getAccelerateStreamPlayUrl exception sleep");
                        e5.printStackTrace();
                    }
                    i3--;
                    str6 = str5;
                    r12 = 1;
                }
                k.this.e.post(new Runnable() { // from class: com.tencent.liteav.network.k.2.4
                    @Override // java.lang.Runnable
                    public void run() {
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.a(i4, str8, null);
                        }
                    }
                });
            }
        }.start();
    }

    private String a(String str, String str2) {
        String[] split;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return null;
        }
        String lowerCase = str.toLowerCase();
        for (String str3 : str2.split("[?&]")) {
            if (str3.indexOf(SimpleComparison.EQUAL_TO_OPERATION) != -1) {
                String[] split2 = str3.split("[=]");
                if (split2.length == 2) {
                    String str4 = split2[0];
                    String str5 = split2[1];
                    if (str4 != null && str4.toLowerCase().equalsIgnoreCase(lowerCase)) {
                        return str5;
                    }
                } else {
                    continue;
                }
            }
        }
        return "";
    }
}
