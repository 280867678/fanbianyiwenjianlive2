package com.gen.p060mh.webapp_extensions.manager;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.gen.p060mh.webapp_extensions.WebApplication;
import com.google.gson.Gson;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.manager.WACacheManager */
public class WACacheManager {
    static WACacheManager instance = new WACacheManager();
    List<String> cacheList = ((List) new Gson().fromJson(this.sharedPreferences.getString("cache_list", "[]"), List.class));
    private File cachePath = WebApplication.getInstance().getApplication().getCacheDir();
    SharedPreferences sharedPreferences = WebApplication.getInstance().getApplication().getSharedPreferences("cache_surface", 0);

    private WACacheManager() {
    }

    public static WACacheManager getInstance() {
        return instance;
    }

    public void save(String str, byte[] bArr) {
        new Thread(new Runnable(str, bArr) {
            /* class com.gen.p060mh.webapp_extensions.manager.$$Lambda$WACacheManager$LPtWxFvGnTi7LqMaG5tJwiNnvI */
            private final /* synthetic */ String f$1;
            private final /* synthetic */ byte[] f$2;

            {
                this.f$1 = r2;
                this.f$2 = r3;
            }

            public final void run() {
                WACacheManager.this.lambda$save$0$WACacheManager(this.f$1, this.f$2);
            }
        }).start();
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0076 A[SYNTHETIC, Splitter:B:35:0x0076] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x007e A[Catch:{ Exception -> 0x007a }] */
    public /* synthetic */ void lambda$save$0$WACacheManager(String str, byte[] bArr) {
        Throwable th;
        FileOutputStream fileOutputStream;
        Exception e;
        if (!this.cachePath.exists() || !this.cachePath.isDirectory()) {
            this.cachePath.mkdir();
        }
        BufferedOutputStream bufferedOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(new File(this.cachePath, str));
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                try {
                    bufferedOutputStream2.write(bArr);
                    try {
                        bufferedOutputStream2.close();
                        fileOutputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } catch (Exception e3) {
                    e = e3;
                    bufferedOutputStream = bufferedOutputStream2;
                    try {
                        e.printStackTrace();
                        if (bufferedOutputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        this.cacheList.add(str);
                        this.sharedPreferences.edit().putString("cache_list", new Gson().toJson(this.cacheList)).apply();
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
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
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                e.printStackTrace();
                if (bufferedOutputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                this.cacheList.add(str);
                this.sharedPreferences.edit().putString("cache_list", new Gson().toJson(this.cacheList)).apply();
            }
        } catch (Exception e6) {
            e = e6;
            fileOutputStream = null;
            e.printStackTrace();
            if (bufferedOutputStream != null) {
                bufferedOutputStream.close();
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            this.cacheList.add(str);
            this.sharedPreferences.edit().putString("cache_list", new Gson().toJson(this.cacheList)).apply();
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            if (bufferedOutputStream != null) {
            }
            if (fileOutputStream != null) {
            }
            throw th;
        }
        this.cacheList.add(str);
        this.sharedPreferences.edit().putString("cache_list", new Gson().toJson(this.cacheList)).apply();
    }

    public boolean hasHash(String str) {
        return this.cacheList.contains(str);
    }

    public Bitmap loadFromFile(String str) {
        File file = new File(this.cachePath, str);
        if (!file.exists() || file.isDirectory()) {
            return null;
        }
        return BitmapFactory.decodeFile(file.getPath());
    }
}
