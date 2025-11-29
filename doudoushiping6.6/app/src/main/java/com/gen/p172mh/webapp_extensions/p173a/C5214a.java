package com.gen.p172mh.webapp_extensions.p173a;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.google.gson.Gson;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.a.a */
/* loaded from: classes3.dex */
public class C5214a {

    /* renamed from: a */
    static C5214a f15485a = new C5214a();

    /* renamed from: d */
    private File f15488d = WebApplication.getInstance().getApplication().getCacheDir();

    /* renamed from: b */
    SharedPreferences f15486b = WebApplication.getInstance().getApplication().getSharedPreferences("cache_surface", 0);

    /* renamed from: c */
    List<String> f15487c = (List) new Gson().fromJson(this.f15486b.getString("cache_list", "[]"), (Class<Object>) List.class);

    private C5214a() {
    }

    /* renamed from: a */
    public static C5214a m52322a() {
        return f15485a;
    }

    /* renamed from: a */
    public void m52318a(final String str, final byte[] bArr) {
        new Thread(new Runnable() { // from class: com.gen.mh.webapp_extensions.a.-$$Lambda$a$gDis6lVyVqQD1KxhM-Q_87upSGY
            @Override // java.lang.Runnable
            public final void run() {
                C5214a.this.m52316b(str, bArr);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m52316b(String str, byte[] bArr) {
        Exception e;
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        if (!this.f15488d.exists() || !this.f15488d.isDirectory()) {
            this.f15488d.mkdir();
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(new File(this.f15488d, str));
                    try {
                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    bufferedOutputStream.write(bArr);
                    bufferedOutputStream.close();
                    fileOutputStream.close();
                } catch (Exception e3) {
                    e = e3;
                    bufferedOutputStream2 = bufferedOutputStream;
                    e.printStackTrace();
                    if (bufferedOutputStream2 != null) {
                        bufferedOutputStream2.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    this.f15487c.add(str);
                    this.f15486b.edit().putString("cache_list", new Gson().toJson(this.f15487c)).apply();
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream2 = bufferedOutputStream;
                    if (bufferedOutputStream2 != null) {
                        try {
                            bufferedOutputStream2.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                            throw th;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        this.f15487c.add(str);
        this.f15486b.edit().putString("cache_list", new Gson().toJson(this.f15487c)).apply();
    }

    /* renamed from: a */
    public boolean m52319a(String str) {
        return this.f15487c.contains(str);
    }

    /* renamed from: b */
    public Bitmap m52317b(String str) {
        File file = new File(this.f15488d, str);
        if (!file.exists() || file.isDirectory()) {
            return null;
        }
        return BitmapFactory.decodeFile(file.getPath());
    }
}
