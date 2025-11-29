package com.seven.movie.cachemovie.m3u8download;

import com.amazonaws.services.p025s3.internal.crypto.JceEncryptionConstants;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes9.dex */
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
    */
    public boolean load(File file) {
        Throwable th;
        Exception e;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    this.lock.lock();
                    bufferedReader = new BufferedReader(new FileReader(file));
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                        } catch (Exception e2) {
                            e = e2;
                            bufferedReader = bufferedReader;
                            e.printStackTrace();
                            this.lock.unlock();
                            bufferedReader.close();
                            if (this.downloadData == null) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            this.lock.unlock();
                            try {
                                bufferedReader.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            throw th;
                        }
                    }
                    String decryptHex = decryptHex(sb.toString(), KEY);
                    if (decryptHex != null) {
                        this.downloadData = (DownloadData) new Gson().fromJson(decryptHex, new TypeToken<DownloadData>() { // from class: com.seven.movie.cachemovie.m3u8download.DownloadInfo.2
                        }.getType());
                    }
                    this.lock.unlock();
                    bufferedReader.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            } catch (Exception e5) {
                e = e5;
            }
            return this.downloadData == null;
        } catch (Throwable th3) {
            th = th3;
        }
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
