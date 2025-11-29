package com.seven.movie.cachemovie.m3u8download;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import com.google.gson.Gson;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import java.io.File;
import java.io.FileWriter;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public class DownloadInfo {
    private static final String KEY = "DtXZcHh9XJ5SfPAe";
    private static String hexStr = "0123456789abcdef";
    private boolean bSaving;
    private DownloadData downloadData;
    private Lock lock = new ReentrantLock();
    private File saveFile;
    private Timer timer;

    public DownloadInfo() {
    }

    public DownloadInfo(DownloadData downloadData) {
        this.downloadData = downloadData;
    }

    public DownloadData getDownloadData() {
        return this.downloadData;
    }

    public String getUrl() {
        DownloadData downloadData = this.downloadData;
        if (downloadData != null) {
            return downloadData.getVideoUrl();
        }
        return null;
    }

    public void setLocalUrl(String str, String str2) {
        this.saveFile = new File(str);
        DownloadData downloadData = this.downloadData;
        if (downloadData != null) {
            downloadData.setInfoPath(str);
            this.downloadData.setLocalPath(str2);
            save(true);
        }
    }

    public void setDownloadedSize(long j) {
        DownloadData downloadData = this.downloadData;
        if (downloadData != null) {
            downloadData.setDownloadSize(j);
            save(false);
        }
    }

    public void setFinishDown() {
        DownloadData downloadData = this.downloadData;
        if (downloadData != null) {
            downloadData.setFinish(true);
            save(true);
        }
    }

    public String getJsonData() {
        if (this.downloadData == null) {
            return null;
        }
        return new Gson().toJson(this.downloadData);
    }

    public void setInfo() {
        DownloadData downloadData = this.downloadData;
        if (downloadData != null) {
            if (this.saveFile == null) {
                this.saveFile = new File(downloadData.getInfoPath());
            }
            save(true);
        }
    }

    public void _delete(File file) {
        File[] listFiles;
        if (file.exists()) {
            Timer timer = this.timer;
            if (timer != null) {
                timer.cancel();
            }
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (int i = 0; i < listFiles.length; i++) {
                    if (listFiles[i].isDirectory()) {
                        _delete(listFiles[i]);
                    } else {
                        listFiles[i].delete();
                    }
                }
            }
            file.delete();
        }
    }

    public boolean save(boolean z) {
        if (this.downloadData == null) {
            return false;
        }
        if (z) {
            _save();
        } else if (!this.bSaving) {
            this.bSaving = true;
            try {
                this.timer = new Timer();
                this.timer.schedule(new TimerTask() { // from class: com.seven.movie.cachemovie.m3u8download.DownloadInfo.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        DownloadInfo.this._save();
                    }
                }, 3000L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean load(java.io.File r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            java.util.concurrent.locks.Lock r2 = r4.lock     // Catch: all -> 0x004f, Exception -> 0x0052
            r2.lock()     // Catch: all -> 0x004f, Exception -> 0x0052
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: all -> 0x004f, Exception -> 0x0052
            java.io.FileReader r3 = new java.io.FileReader     // Catch: all -> 0x004f, Exception -> 0x0052
            r3.<init>(r5)     // Catch: all -> 0x004f, Exception -> 0x0052
            r2.<init>(r3)     // Catch: all -> 0x004f, Exception -> 0x0052
        L_0x0015:
            java.lang.String r5 = r2.readLine()     // Catch: all -> 0x004a, Exception -> 0x004c
            if (r5 == 0) goto L_0x001f
            r0.append(r5)     // Catch: all -> 0x004a, Exception -> 0x004c
            goto L_0x0015
        L_0x001f:
            java.lang.String r5 = r0.toString()     // Catch: all -> 0x004a, Exception -> 0x004c
            java.lang.String r0 = "DtXZcHh9XJ5SfPAe"
            java.lang.String r5 = decryptHex(r5, r0)     // Catch: all -> 0x004a, Exception -> 0x004c
            if (r5 == 0) goto L_0x0041
            com.google.gson.Gson r0 = new com.google.gson.Gson     // Catch: all -> 0x004a, Exception -> 0x004c
            r0.<init>()     // Catch: all -> 0x004a, Exception -> 0x004c
            com.seven.movie.cachemovie.m3u8download.DownloadInfo$2 r1 = new com.seven.movie.cachemovie.m3u8download.DownloadInfo$2     // Catch: all -> 0x004a, Exception -> 0x004c
            r1.<init>()     // Catch: all -> 0x004a, Exception -> 0x004c
            java.lang.reflect.Type r1 = r1.getType()     // Catch: all -> 0x004a, Exception -> 0x004c
            java.lang.Object r5 = r0.fromJson(r5, r1)     // Catch: all -> 0x004a, Exception -> 0x004c
            com.seven.movie.commonservice.cache.bean.DownloadData r5 = (com.seven.movie.commonservice.cache.bean.DownloadData) r5     // Catch: all -> 0x004a, Exception -> 0x004c
            r4.downloadData = r5     // Catch: all -> 0x004a, Exception -> 0x004c
        L_0x0041:
            java.util.concurrent.locks.Lock r5 = r4.lock
            r5.unlock()
            r2.close()     // Catch: Exception -> 0x005f
            goto L_0x0063
        L_0x004a:
            r5 = move-exception
            goto L_0x006b
        L_0x004c:
            r5 = move-exception
            r1 = r2
            goto L_0x0053
        L_0x004f:
            r5 = move-exception
            r2 = r1
            goto L_0x006b
        L_0x0052:
            r5 = move-exception
        L_0x0053:
            r5.printStackTrace()     // Catch: all -> 0x004f
            java.util.concurrent.locks.Lock r5 = r4.lock
            r5.unlock()
            r1.close()     // Catch: Exception -> 0x005f
            goto L_0x0063
        L_0x005f:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0063:
            com.seven.movie.commonservice.cache.bean.DownloadData r5 = r4.downloadData
            if (r5 == 0) goto L_0x0069
            r5 = 1
            return r5
        L_0x0069:
            r5 = 0
            return r5
        L_0x006b:
            java.util.concurrent.locks.Lock r0 = r4.lock
            r0.unlock()
            r2.close()     // Catch: Exception -> 0x0074
            goto L_0x0078
        L_0x0074:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0078:
            goto L_0x007a
        L_0x0079:
            throw r5
        L_0x007a:
            goto L_0x0079
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.cachemovie.m3u8download.DownloadInfo.load(java.io.File):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean _save() {
        FileWriter fileWriter;
        Throwable th;
        Exception e;
        this.bSaving = false;
        try {
            try {
                this.lock.lock();
                fileWriter = new FileWriter(this.saveFile);
                try {
                    try {
                        String encryptToHex = encryptToHex(getJsonData(), KEY);
                        if (encryptToHex != null) {
                            fileWriter.write(encryptToHex);
                            fileWriter.flush();
                        }
                        this.lock.unlock();
                        fileWriter.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        this.lock.unlock();
                        fileWriter.close();
                        return true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.lock.unlock();
                    try {
                        fileWriter.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
                return true;
            }
        } catch (Exception e5) {
            e = e5;
            fileWriter = null;
        } catch (Throwable th3) {
            th = th3;
            fileWriter = null;
            this.lock.unlock();
            fileWriter.close();
            throw th;
        }
        return true;
    }

    public static String decryptHex(String str) {
        try {
            return aesDecryptByBytes(hexStringToBytes(str), KEY);
        } catch (Exception e) {
            System.out.println(e.toString());
            return null;
        }
    }

    public static String decryptHex(String str, String str2) {
        try {
            return aesDecryptByBytes(hexStringToBytes(str), str2);
        } catch (Exception e) {
            System.out.println(e.toString());
            return null;
        }
    }

    public static String encryptToHex(String str, String str2) {
        try {
            return bytesToHexString(aesEncryptToBytes(str, str2));
        } catch (Exception e) {
            System.out.println(e.toString());
            return null;
        }
    }

    private static byte[] aesEncryptToBytes(String str, String str2) throws Exception {
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
        byte[] bytes = str2.getBytes();
        instance.init(1, new SecretKeySpec(bytes, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM), new IvParameterSpec(bytes));
        return instance.doFinal(str.getBytes());
    }

    private static String aesDecryptByBytes(byte[] bArr, String str) throws Exception {
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
        byte[] bytes = str.getBytes();
        instance.init(2, new SecretKeySpec(bytes, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM), new IvParameterSpec(bytes));
        return new String(instance.doFinal(bArr));
    }

    public static String bytesToHexString(byte[] bArr) {
        String str = "";
        for (int i = 0; i < bArr.length; i++) {
            str = str + (String.valueOf(hexStr.charAt((bArr[i] & 240) >> 4)) + String.valueOf(hexStr.charAt(bArr[i] & 15)));
        }
        return str;
    }

    public static byte[] hexStringToBytes(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (((byte) (hexStr.indexOf(str.charAt(i2)) << 4)) | ((byte) hexStr.indexOf(str.charAt(i2 + 1))));
        }
        return bArr;
    }
}
