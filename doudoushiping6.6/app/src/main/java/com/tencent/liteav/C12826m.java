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

/* renamed from: com.tencent.liteav.m */
/* loaded from: classes5.dex */
public class C12826m {

    /* renamed from: a */
    private String f44660a = "";

    /* renamed from: b */
    private String f44661b = "";

    /* renamed from: c */
    private String f44662c = "";

    /* renamed from: d */
    private String f44663d = "";

    /* renamed from: e */
    private long f44664e = 0;

    /* renamed from: f */
    private long f44665f = 0;

    /* renamed from: g */
    private long f44666g = 0;

    /* renamed from: com.tencent.liteav.m$a */
    /* loaded from: classes5.dex */
    public interface AbstractC12829a {
        void onLiveTime(long j);
    }

    public C12826m(Context context) {
    }

    /* renamed from: a */
    public long m28263a() {
        this.f44666g = System.currentTimeMillis() - this.f44664e;
        return this.f44666g;
    }

    /* renamed from: a */
    public String m28262a(long j) {
        return String.format("http://%s/%s/%s/timeshift.m3u8?starttime=%s&appid=%s&txKbps=0", this.f44660a, this.f44662c, this.f44661b, new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(this.f44664e + (j * 1000))), this.f44663d);
    }

    /* renamed from: a */
    public int m28257a(final String str, final String str2, final int i, final AbstractC12829a aVar) {
        if (str == null || str.isEmpty()) {
            return -1;
        }
        this.f44663d = TXCCommonUtil.getAppID();
        if (TextUtils.isEmpty(this.f44663d)) {
            return -2;
        }
        AsyncTask.execute(new Runnable() { // from class: com.tencent.liteav.m.1
            @Override // java.lang.Runnable
            public void run() {
                C12826m.this.f44665f = 0L;
                C12826m.this.f44664e = 0L;
                C12826m.this.f44666g = 0L;
                String str3 = "";
                C12826m.this.f44661b = str3;
                C12826m.this.f44662c = str3;
                int i2 = i;
                if (i2 > 0) {
                    C12826m.this.f44662c = String.valueOf(i2);
                }
                C12826m.this.f44660a = str2;
                C12826m.this.f44661b = TXCCommonUtil.getStreamIDByStreamUrl(str);
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(String.format("http://%s/%s/%s/timeshift.m3u8?delay=0&appid=%s&txKbps=0", C12826m.this.f44660a, C12826m.this.f44662c, C12826m.this.f44661b, C12826m.this.f44663d)).openConnection();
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
                    TXCLog.m29916e("TXCTimeShiftUtil", "prepareSeekTime: receive response, strResponse = " + str3);
                    String a = C12826m.this.m28258a(str3);
                    long parseLong = Long.parseLong(a);
                    long currentTimeMillis = System.currentTimeMillis();
                    TXCLog.m29915i("TXCTimeShiftUtil", "time:" + a + ",currentTime:" + currentTimeMillis + ",diff:" + (currentTimeMillis - parseLong));
                    C12826m.this.f44664e = parseLong * 1000;
                    C12826m.this.f44666g = currentTimeMillis - C12826m.this.f44664e;
                    if (aVar != null) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.liteav.m.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                aVar.onLiveTime(C12826m.this.f44666g);
                            }
                        });
                    }
                } catch (Exception e) {
                    C12826m.this.f44664e = 0L;
                    e.printStackTrace();
                }
            }
        });
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m28258a(String str) {
        int indexOf;
        String substring;
        int indexOf2;
        if (!str.contains("#EXT-TX-TS-START-TIME") || (indexOf = str.indexOf("#EXT-TX-TS-START-TIME:") + 22) <= 0 || (indexOf2 = (substring = str.substring(indexOf)).indexOf("#")) <= 0) {
            return null;
        }
        return substring.substring(0, indexOf2).replaceAll("\r\n", "");
    }
}
