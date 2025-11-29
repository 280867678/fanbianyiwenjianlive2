package com.seven.movie.cachemovie.m3u8download;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import com.google.gson.Gson;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Writer;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class DownloadInfo {
    private static final String KEY = "DtXZcHh9XJ5SfPAe";
    private static String hexStr = "0123456789abcdef";
    private boolean bSaving;
    private DownloadData downloadData;
    private Lock lock = new ReentrantLock();
    private File saveFile;
    private Timer timer;

    public DownloadInfo(DownloadData downloadData) {
        this.downloadData = downloadData;
    }

    public DownloadData getDownloadData() {
        return this.downloadData;
    }

    public String getUrl() {
        DownloadData downloadData = this.downloadData;
        return downloadData != null ? downloadData.getVideoUrl() : null;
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
            save(0);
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
        if (file.exists()) {
            Timer timer = this.timer;
            if (timer != null) {
                timer.cancel();
            }
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (int i = 0; i < listFiles.length; i++) {
                        if (listFiles[i].isDirectory()) {
                            _delete(listFiles[i]);
                        } else {
                            listFiles[i].delete();
                        }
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
                this.timer.schedule(new TimerTask() {
                    public void run() {
                        DownloadInfo.this._save();
                    }
                }, 3000);
            } catch (boolean z2) {
                z2.printStackTrace();
            }
        }
        return false;
    }

    public boolean load(File file) {
        StringBuilder stringBuilder = new StringBuilder();
        BufferedReader bufferedReader = null;
        BufferedReader bufferedReader2;
        try {
            this.lock.lock();
            bufferedReader2 = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    file = bufferedReader2.readLine();
                    if (file == null) {
                        break;
                    }
                    stringBuilder.append(file);
                } catch (Exception e) {
                    file = e;
                    bufferedReader = bufferedReader2;
                } catch (Throwable th) {
                    file = th;
                }
            }
            file = decryptHex(stringBuilder.toString(), KEY);
            if (file != null) {
                this.downloadData = (DownloadData) new Gson().fromJson(file, new DownloadInfo$2(this).getType());
            }
            this.lock.unlock();
            try {
                bufferedReader2.close();
            } catch (File file2) {
                file2.printStackTrace();
            }
        } catch (Exception e2) {
            file2 = e2;
            try {
                file2.printStackTrace();
                this.lock.unlock();
                bufferedReader.close();
                return this.downloadData == null ? null : true;
            } catch (Throwable th2) {
                file2 = th2;
                bufferedReader2 = bufferedReader;
                this.lock.unlock();
                try {
                    bufferedReader2.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                throw file2;
            }
        }
        if (this.downloadData == null) {
        }
    }

    private boolean _save() {
        Exception e;
        Throwable th;
        this.bSaving = false;
        Writer fileWriter;
        try {
            this.lock.lock();
            fileWriter = new FileWriter(this.saveFile);
            try {
                String encryptToHex = encryptToHex(getJsonData(), KEY);
                if (encryptToHex != null) {
                    fileWriter.write(encryptToHex);
                    fileWriter.flush();
                }
                this.lock.unlock();
                try {
                    fileWriter.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Exception e3) {
                e2 = e3;
                try {
                    e2.printStackTrace();
                    this.lock.unlock();
                    fileWriter.close();
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    this.lock.unlock();
                    try {
                        fileWriter.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    throw th;
                }
            }
        } catch (Exception e42) {
            Exception exception = e42;
            fileWriter = null;
            e2 = exception;
            e2.printStackTrace();
            this.lock.unlock();
            fileWriter.close();
            return true;
        } catch (Throwable th3) {
            Throwable th4 = th3;
            fileWriter = null;
            th = th4;
            this.lock.unlock();
            fileWriter.close();
            throw th;
        }
        return true;
    }

    public static String decryptHex(String str) {
        try {
            return aesDecryptByBytes(hexStringToBytes(str), KEY);
        } catch (String str2) {
            System.out.println(str2.toString());
            return null;
        }
    }

    public static String decryptHex(String str, String str2) {
        try {
            return aesDecryptByBytes(hexStringToBytes(str), str2);
        } catch (String str3) {
            System.out.println(str3.toString());
            return null;
        }
    }

    public static String encryptToHex(String str, String str2) {
        try {
            return bytesToHexString(aesEncryptToBytes(str, str2));
        } catch (String str3) {
            System.out.println(str3.toString());
            return null;
        }
    }

    private static byte[] aesEncryptToBytes(String str, String str2) throws Exception {
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
        str2 = str2.getBytes();
        instance.init(1, new SecretKeySpec(str2, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM), new IvParameterSpec(str2));
        return instance.doFinal(str.getBytes());
    }

    private static String aesDecryptByBytes(byte[] bArr, String str) throws Exception {
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
        str = str.getBytes();
        instance.init(2, new SecretKeySpec(str, JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM), new IvParameterSpec(str));
        return new String(instance.doFinal(bArr));
    }

    public static String bytesToHexString(byte[] bArr) {
        String str = "";
        for (int i = 0; i < bArr.length; i++) {
            String valueOf = String.valueOf(hexStr.charAt((bArr[i] & 240) >> 4));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(valueOf);
            stringBuilder.append(String.valueOf(hexStr.charAt(bArr[i] & 15)));
            valueOf = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(valueOf);
            str = stringBuilder.toString();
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
