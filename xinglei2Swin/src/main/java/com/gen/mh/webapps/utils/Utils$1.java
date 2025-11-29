package com.gen.mh.webapps.utils;

import com.gen.mh.webapps.utils.Request.RequestListener;
import com.gen.mh.webapps.utils.Request.Response;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

class Utils$1 implements RequestListener {
    final /* synthetic */ File val$cacheFile;
    final /* synthetic */ CountDownLatch val$countDownLatch;
    final /* synthetic */ boolean val$decode;
    final /* synthetic */ Map val$map;
    final /* synthetic */ String val$targetUrl;

    public void onProgress(long j, long j2) {
    }

    public boolean onReceiveResponse(Response response) {
        return true;
    }

    Utils$1(Map map, CountDownLatch countDownLatch, String str, File file, boolean z) {
        this.val$map = map;
        this.val$countDownLatch = countDownLatch;
        this.val$targetUrl = str;
        this.val$cacheFile = file;
        this.val$decode = z;
    }

    public void onFail(int i, String str) {
        this.val$map.put("data", new byte[0]);
        this.val$countDownLatch.countDown();
        i = new StringBuilder();
        i.append("load ");
        i.append(this.val$targetUrl);
        i.append(" fail");
        i.append(str);
        Logger.e(i.toString());
    }

    public void onComplete(int i, byte[] bArr) {
        i = this.val$cacheFile;
        if (i != 0) {
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(i);
                try {
                    fileOutputStream2.getChannel().write(ByteBuffer.wrap(bArr));
                    try {
                        fileOutputStream2.close();
                    } catch (int i2) {
                        i2.printStackTrace();
                    }
                } catch (Exception e) {
                    i2 = e;
                    fileOutputStream = fileOutputStream2;
                    try {
                        i2.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (this.val$decode != 0) {
                            Utils.decodeImage(bArr);
                        }
                        this.val$map.put("data", bArr);
                        this.val$countDownLatch.countDown();
                    } catch (Throwable th) {
                        i2 = th;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (byte[] bArr2) {
                                bArr2.printStackTrace();
                            }
                        }
                        throw i2;
                    }
                } catch (Throwable th2) {
                    i2 = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw i2;
                }
            } catch (Exception e2) {
                i2 = e2;
                i2.printStackTrace();
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                if (this.val$decode != 0) {
                    Utils.decodeImage(bArr2);
                }
                this.val$map.put("data", bArr2);
                this.val$countDownLatch.countDown();
            }
        }
        if (this.val$decode != 0) {
            Utils.decodeImage(bArr2);
        }
        this.val$map.put("data", bArr2);
        this.val$countDownLatch.countDown();
    }
}
