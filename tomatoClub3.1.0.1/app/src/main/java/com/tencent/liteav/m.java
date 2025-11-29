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
/* loaded from: classes2.dex */
public class m {
    private String a = "";
    private String b = "";
    private String c = "";
    private String d = "";
    private long e = 0;
    private long f = 0;
    private long g = 0;

    /* compiled from: TXCTimeShiftUtil.java */
    /* loaded from: classes2.dex */
    public interface a {
        void onLiveTime(long j);
    }

    /* compiled from: TXCTimeShiftUtil.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ a d;

        /* compiled from: TXCTimeShiftUtil.java */
        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                bVar.d.onLiveTime(m.this.g);
            }
        }

        b(int i, String str, String str2, a aVar) {
            this.a = i;
            this.b = str;
            this.c = str2;
            this.d = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.f = 0L;
            m.this.e = 0L;
            m.this.g = 0L;
            String str = "";
            m.this.b = str;
            m.this.c = str;
            int i = this.a;
            if (i > 0) {
                m.this.c = String.valueOf(i);
            }
            m.this.a = this.b;
            m.this.b = TXCCommonUtil.getStreamIDByStreamUrl(this.c);
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(String.format("http://%s/%s/%s/timeshift.m3u8?delay=0&appid=%s&txKbps=0", m.this.a, m.this.c, m.this.b, m.this.d)).openConnection();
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
                    str = str + readLine;
                }
                TXCLog.e("TXCTimeShiftUtil", "prepareSeekTime: receive response, strResponse = " + str);
                String a2 = m.this.a(str);
                long parseLong = Long.parseLong(a2);
                long currentTimeMillis = System.currentTimeMillis();
                TXCLog.i("TXCTimeShiftUtil", "time:" + a2 + ",currentTime:" + currentTimeMillis + ",diff:" + (currentTimeMillis - parseLong));
                m.this.e = parseLong * 1000;
                m.this.g = currentTimeMillis - m.this.e;
                if (this.d != null) {
                    new Handler(Looper.getMainLooper()).post(new a());
                }
            } catch (Exception e) {
                m.this.e = 0L;
                e.printStackTrace();
            }
        }
    }

    public m(Context context) {
    }

    public long a() {
        this.g = System.currentTimeMillis() - this.e;
        return this.g;
    }

    public String a(long j) {
        return String.format("http://%s/%s/%s/timeshift.m3u8?starttime=%s&appid=%s&txKbps=0", this.a, this.c, this.b, new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(this.e + (j * 1000))), this.d);
    }

    public int a(String str, String str2, int i, a aVar) {
        if (str == null || str.isEmpty()) {
            return -1;
        }
        this.d = TXCCommonUtil.getAppID();
        if (TextUtils.isEmpty(this.d)) {
            return -2;
        }
        AsyncTask.execute(new b(i, str2, str, aVar));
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
