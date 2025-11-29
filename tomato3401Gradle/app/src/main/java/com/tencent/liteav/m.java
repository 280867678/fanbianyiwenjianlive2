package com.tencent.liteav;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: TXCTimeShiftUtil.java */
/* loaded from: classes3.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private String f1279a = "";

    /* renamed from: b  reason: collision with root package name */
    private String f1280b = "";
    private String c = "";
    private String d = "";
    private long e = 0;
    private long f = 0;
    private long g = 0;

    /* compiled from: TXCTimeShiftUtil.java */
    /* loaded from: classes3.dex */
    public interface a {
        void onLiveTime(long j);
    }

    public m(Context context) {
    }

    public long a() {
        this.g = System.currentTimeMillis() - this.e;
        return this.g;
    }

    public String a(long j) {
        return String.format("http://%s/%s/%s/timeshift.m3u8?starttime=%s&appid=%s&txKbps=0", this.f1279a, this.c, this.f1280b, new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(this.e + (j * 1000))), this.d);
    }

    public int a(final String str, final String str2, final int i, final a aVar) {
        if (str == null || str.isEmpty()) {
            return -1;
        }
        this.d = TXCCommonUtil.getAppID();
        if (TextUtils.isEmpty(this.d)) {
            return -2;
        }
        AsyncTask.execute(new Runnable() { // from class: com.tencent.liteav.m.1
            @Override // java.lang.Runnable
            public void run() {
                m.this.f = 0L;
                m.this.e = 0L;
                m.this.g = 0L;
                String str3 = "";
                m.this.f1280b = str3;
                m.this.c = str3;
                int i2 = i;
                if (i2 > 0) {
                    m.this.c = String.valueOf(i2);
                }
                m.this.f1279a = str2;
                m.this.f1280b = TXCCommonUtil.getStreamIDByStreamUrl(str);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(String.format("http://%s/%s/%s/timeshift.m3u8?delay=0&appid=%s&txKbps=0", m.this.f1279a, m.this.c, m.this.f1280b, m.this.d)).openConnection();
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setReadTimeout(5000);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Charsert", "UTF-8");
                    httpURLConnection.setRequestProperty("Content-Type", "text/plain;");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        str3 = str3 + readLine;
                    }
                    TXCLog.e("TXCTimeShiftUtil", "prepareSeekTime: receive response, strResponse = " + str3);
                    String a2 = m.this.a(str3);
                    long parseLong = Long.parseLong(a2);
                    long currentTimeMillis = System.currentTimeMillis();
                    TXCLog.i("TXCTimeShiftUtil", "time:" + a2 + ",currentTime:" + currentTimeMillis + ",diff:" + (currentTimeMillis - parseLong));
                    m.this.e = parseLong * 1000;
                    m.this.g = currentTimeMillis - m.this.e;
                    if (aVar != null) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.m.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass1 r0 = AnonymousClass1.this;
                                aVar.onLiveTime(m.this.g);
                            }
                        });
                    }
                } catch (Exception e) {
                    m.this.e = 0L;
                    e.printStackTrace();
                }
            }
        });
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) {
        int indexOf;
        String substring;
        int indexOf2;
        if (!str.contains("#EXT-TX-TS-START-TIME") || (indexOf = str.indexOf("#EXT-TX-TS-START-TIME:") + 22) <= 0 || (indexOf2 = (substring = str.substring(indexOf)).indexOf("#")) <= 0) {
            return null;
        }
        return substring.substring(0, indexOf2).replaceAll("\r\n", "");
    }
}
