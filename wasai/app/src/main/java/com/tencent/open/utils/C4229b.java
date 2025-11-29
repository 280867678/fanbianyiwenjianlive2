package com.tencent.open.utils;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import com.tencent.open.p413a.C4195f;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.utils.b */
/* loaded from: classes.dex */
public class C4229b {

    /* renamed from: c */
    private static String f18984c;

    /* renamed from: a */
    private String f18985a;

    /* renamed from: b */
    private AbstractC4232c f18986b;

    /* renamed from: d */
    private long f18987d;

    /* renamed from: e */
    private Handler f18988e;

    /* renamed from: f */
    private Runnable f18989f = new Runnable() { // from class: com.tencent.open.utils.b.2
        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            C4195f.m5597a("AsynLoadImg", "saveFileRunnable:");
            String str = "share_qq_" + C4244k.m5439f(C4229b.this.f18985a) + ".jpg";
            String str2 = C4229b.f18984c + str;
            File file = new File(str2);
            Message obtainMessage = C4229b.this.f18988e.obtainMessage();
            if (file.exists()) {
                obtainMessage.arg1 = 0;
                obtainMessage.obj = str2;
                C4195f.m5597a("AsynLoadImg", "file exists: time:" + (System.currentTimeMillis() - C4229b.this.f18987d));
            } else {
                Bitmap a = C4229b.m5512a(C4229b.this.f18985a);
                if (a != null) {
                    z = C4229b.this.m5514a(a, str);
                } else {
                    C4195f.m5597a("AsynLoadImg", "saveFileRunnable:get bmp fail---");
                    z = false;
                }
                if (z) {
                    obtainMessage.arg1 = 0;
                    obtainMessage.obj = str2;
                } else {
                    obtainMessage.arg1 = 1;
                }
                C4195f.m5597a("AsynLoadImg", "file not exists: download time:" + (System.currentTimeMillis() - C4229b.this.f18987d));
            }
            C4229b.this.f18988e.sendMessage(obtainMessage);
        }
    };

    public C4229b(Activity activity) {
        this.f18988e = new Handler(activity.getMainLooper()) { // from class: com.tencent.open.utils.b.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                C4195f.m5597a("AsynLoadImg", "handleMessage:" + message.arg1);
                if (message.arg1 == 0) {
                    C4229b.this.f18986b.mo5507a(message.arg1, (String) message.obj);
                } else {
                    C4229b.this.f18986b.mo5507a(message.arg1, (String) null);
                }
            }
        };
    }

    /* renamed from: a */
    public void m5511a(String str, AbstractC4232c cVar) {
        C4195f.m5597a("AsynLoadImg", "--save---");
        if (str == null || str.equals("")) {
            cVar.mo5507a(1, (String) null);
        } else if (!C4244k.m5454b()) {
            cVar.mo5507a(2, (String) null);
        } else {
            f18984c = Environment.getExternalStorageDirectory() + "/tmp/";
            this.f18987d = System.currentTimeMillis();
            this.f18985a = str;
            this.f18986b = cVar;
            new Thread(this.f18989f).start();
        }
    }

    /* renamed from: a */
    public boolean m5514a(Bitmap bitmap, String str) {
        Throwable th;
        IOException e;
        BufferedOutputStream bufferedOutputStream;
        String str2 = f18984c;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdir();
                }
                C4195f.m5597a("AsynLoadImg", "saveFile:" + str);
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str2 + str)));
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
            bufferedOutputStream.flush();
            try {
                bufferedOutputStream.close();
                return true;
            } catch (IOException e3) {
                e3.printStackTrace();
                return true;
            }
        } catch (IOException e4) {
            e = e4;
            bufferedOutputStream2 = bufferedOutputStream;
            e.printStackTrace();
            C4195f.m5593b("AsynLoadImg", "saveFile bmp fail---", e);
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static Bitmap m5512a(String str) {
        C4195f.m5597a("AsynLoadImg", "getbitmap:" + str);
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
            inputStream.close();
            C4195f.m5597a("AsynLoadImg", "image download finished." + str);
            return decodeStream;
        } catch (IOException e) {
            e.printStackTrace();
            C4195f.m5597a("AsynLoadImg", "getbitmap bmp fail---");
            return null;
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
            C4195f.m5597a("AsynLoadImg", "getbitmap bmp fail---");
            return null;
        }
    }
}
