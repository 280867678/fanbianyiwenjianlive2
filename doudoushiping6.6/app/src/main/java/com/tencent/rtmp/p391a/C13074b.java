package com.tencent.rtmp.p391a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.rtmp.a.b */
/* loaded from: classes5.dex */
public class C13074b implements AbstractC13073a {

    /* renamed from: a */
    private final BitmapFactory.Options f45674a = new BitmapFactory.Options();

    /* renamed from: b */
    private HandlerThread f45675b;

    /* renamed from: c */
    private Handler f45676c;

    /* renamed from: d */
    private List<C13078c> f45677d;

    /* renamed from: e */
    private Map<String, BitmapRegionDecoder> f45678e;

    public C13074b() {
        this.f45677d = new ArrayList();
        this.f45677d = Collections.synchronizedList(this.f45677d);
        this.f45678e = new HashMap();
        this.f45678e = Collections.synchronizedMap(this.f45678e);
    }

    @Override // com.tencent.rtmp.p391a.AbstractC13073a
    public void setVTTUrlAndImageUrls(String str, List<String> list) {
        if (TextUtils.isEmpty(str)) {
            TXCLog.m29916e("TXImageSprite", "setVTTUrlAndImageUrls: vttUrl can't be null!");
            return;
        }
        m27367b();
        m27372a();
        this.f45676c.post(new RunnableC13076a(this, str));
        if (!(list == null || list.size() == 0)) {
            for (String str2 : list) {
                this.f45676c.post(new RunnableC13077b(this, str, str2));
            }
        }
    }

    @Override // com.tencent.rtmp.p391a.AbstractC13073a
    public Bitmap getThumbnail(float f) {
        C13078c a;
        if (this.f45677d.size() == 0 || (a = m27371a(0, this.f45677d.size() - 1, f)) == null) {
            return null;
        }
        BitmapRegionDecoder bitmapRegionDecoder = this.f45678e.get(a.f45688d);
        if (bitmapRegionDecoder == null) {
            return null;
        }
        Rect rect = new Rect();
        rect.left = a.f45689e;
        rect.top = a.f45690f;
        rect.right = a.f45689e + a.f45691g;
        rect.bottom = a.f45690f + a.f45692h;
        return bitmapRegionDecoder.decodeRegion(rect, this.f45674a);
    }

    @Override // com.tencent.rtmp.p391a.AbstractC13073a
    public void release() {
        m27367b();
        if (this.f45675b != null && this.f45676c != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                this.f45675b.quitSafely();
            } else {
                this.f45675b.quit();
            }
            this.f45676c = null;
            this.f45675b = null;
        }
    }

    /* renamed from: a */
    private C13078c m27371a(int i, int i2, float f) {
        int i3 = ((i2 - i) / 2) + i;
        if (this.f45677d.get(i3).f45685a <= f && this.f45677d.get(i3).f45686b > f) {
            return this.f45677d.get(i3);
        }
        if (i >= i2) {
            return this.f45677d.get(i);
        }
        if (f >= this.f45677d.get(i3).f45686b) {
            return m27371a(i3 + 1, i2, f);
        }
        if (f < this.f45677d.get(i3).f45685a) {
            return m27371a(i, i3 - 1, f);
        }
        return null;
    }

    /* renamed from: a */
    private void m27372a() {
        if (this.f45675b == null) {
            this.f45675b = new HandlerThread("SuperVodThumbnailsWorkThread");
            this.f45675b.start();
            this.f45676c = new Handler(this.f45675b.getLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m27367b() {
        if (this.f45676c != null) {
            TXCLog.m29915i("TXImageSprite", " remove all tasks!");
            this.f45676c.removeCallbacksAndMessages(null);
            this.f45676c.post(new Runnable() { // from class: com.tencent.rtmp.a.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C13074b.this.f45677d != null) {
                        C13074b.this.f45677d.clear();
                    }
                    if (C13074b.this.f45678e != null) {
                        for (BitmapRegionDecoder bitmapRegionDecoder : C13074b.this.f45678e.values()) {
                            if (bitmapRegionDecoder != null) {
                                bitmapRegionDecoder.recycle();
                            }
                        }
                        C13074b.this.f45678e.clear();
                    }
                }
            });
        }
    }

    /* renamed from: com.tencent.rtmp.a.b$a */
    /* loaded from: classes5.dex */
    private static class RunnableC13076a implements Runnable {

        /* renamed from: a */
        private WeakReference<C13074b> f45680a;

        /* renamed from: b */
        private String f45681b;

        public RunnableC13076a(C13074b bVar, String str) {
            this.f45680a = new WeakReference<>(bVar);
            this.f45681b = str;
        }

        /* renamed from: a */
        private float m27364a(String str) {
            String str2;
            String str3;
            String[] split = str.split(C16737c.f52579I);
            String str4 = null;
            if (split.length == 3) {
                str4 = split[0];
                str3 = split[1];
                str2 = split[2];
            } else if (split.length == 2) {
                str3 = split[0];
                str2 = split[1];
            } else if (split.length == 1) {
                str2 = split[0];
                str3 = null;
            } else {
                str2 = null;
                str3 = null;
            }
            float f = 0.0f;
            if (str4 != null) {
                f = 0.0f + (Float.valueOf(0.0f).floatValue() * 3600.0f);
            }
            if (str3 != null) {
                f += Float.valueOf(str3).floatValue() * 60.0f;
            }
            return str2 != null ? f + Float.valueOf(str2).floatValue() : f;
        }

        @Override // java.lang.Runnable
        public void run() {
            IOException e;
            InputStream a;
            BufferedReader bufferedReader;
            String readLine;
            String readLine2;
            int i;
            C13074b bVar = this.f45680a.get();
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    try {
                        a = bVar.m27368a(this.f45681b);
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        return;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
                if (a != null) {
                    bufferedReader = new BufferedReader(new InputStreamReader(a));
                    try {
                        readLine = bufferedReader.readLine();
                    } catch (IOException e4) {
                        e = e4;
                        bufferedReader2 = bufferedReader;
                        e.printStackTrace();
                        if (bufferedReader2 != null) {
                            bufferedReader2.close();
                            bufferedReader2 = bufferedReader2;
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        throw th;
                    }
                    if (!(readLine == null || readLine.length() == 0 || !readLine.contains("WEBVTT"))) {
                        do {
                            readLine2 = bufferedReader.readLine();
                            if (readLine2 != null && readLine2.contains("-->")) {
                                String[] split = readLine2.split(" --> ");
                                if (split.length != 2) {
                                    continue;
                                } else {
                                    String readLine3 = bufferedReader.readLine();
                                    C13078c cVar = new C13078c();
                                    cVar.f45685a = m27364a(split[0]);
                                    cVar.f45686b = m27364a(split[1]);
                                    cVar.f45687c = readLine3;
                                    int indexOf = readLine3.indexOf("#");
                                    if (indexOf != -1) {
                                        cVar.f45688d = readLine3.substring(0, indexOf);
                                    }
                                    int indexOf2 = readLine3.indexOf("=");
                                    if (indexOf2 != -1 && (i = indexOf2 + 1) < readLine3.length()) {
                                        String[] split2 = readLine3.substring(i, readLine3.length()).split(C16737c.f52602r);
                                        if (split2.length == 4) {
                                            cVar.f45689e = Integer.valueOf(split2[0]).intValue();
                                            cVar.f45690f = Integer.valueOf(split2[1]).intValue();
                                            cVar.f45691g = Integer.valueOf(split2[2]).intValue();
                                            cVar.f45692h = Integer.valueOf(split2[3]).intValue();
                                        }
                                    }
                                    if (!(bVar == null || bVar.f45677d == null)) {
                                        bVar.f45677d.add(cVar);
                                        continue;
                                    }
                                }
                            }
                        } while (readLine2 != null);
                        bufferedReader.close();
                        bufferedReader2 = readLine2;
                        return;
                    }
                    TXCLog.m29916e("TXImageSprite", "DownloadAndParseVTTFileTask : getVTT File Error!");
                    if (bVar != null) {
                        bVar.m27367b();
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public InputStream m27368a(String str) throws IOException {
        URLConnection openConnection = new URL(str).openConnection();
        openConnection.connect();
        openConnection.getInputStream();
        openConnection.setConnectTimeout(15000);
        openConnection.setReadTimeout(15000);
        return openConnection.getInputStream();
    }

    /* renamed from: com.tencent.rtmp.a.b$b */
    /* loaded from: classes5.dex */
    private static class RunnableC13077b implements Runnable {

        /* renamed from: a */
        private WeakReference<C13074b> f45682a;

        /* renamed from: b */
        private String f45683b;

        /* renamed from: c */
        private String f45684c;

        public RunnableC13077b(C13074b bVar, String str, String str2) {
            this.f45682a = new WeakReference<>(bVar);
            this.f45683b = str;
            this.f45684c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            C13074b bVar = this.f45682a.get();
            if (this.f45682a != null && bVar != null) {
                InputStream inputStream = null;
                try {
                    try {
                        try {
                            inputStream = bVar.m27368a(this.f45684c);
                            int lastIndexOf = this.f45684c.lastIndexOf("/");
                            if (lastIndexOf != -1 && (i = lastIndexOf + 1) < this.f45684c.length()) {
                                String substring = this.f45684c.substring(i, this.f45684c.length());
                                if (bVar.f45678e != null) {
                                    bVar.f45678e.put(substring, BitmapRegionDecoder.newInstance(inputStream, true));
                                }
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    }
                } catch (Throwable th) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        }
    }
}
