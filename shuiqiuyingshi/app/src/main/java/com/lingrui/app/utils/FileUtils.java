package com.lingrui.app.utils;

import com.lingrui.app.net.HttpDownFileUtil;
import com.lingrui.app.net.interfaces.HttpCallBack;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* loaded from: classes6.dex */
public class FileUtils {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.lingrui.app.net.interfaces.HttpCallBack] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x00c4 -> B:23:0x00e9). Please submit an issue!!! */
    public static void writeFile2Disk(Response<ResponseBody> response, int i, String str, String str2, HttpCallBack httpCallBack) {
        Throwable th;
        FileOutputStream fileOutputStream;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(str, str2);
        long j = 0;
        FileOutputStream fileOutputStream2 = null;
        fileOutputStream2 = null;
        fileOutputStream2 = null;
        fileOutputStream2 = null;
        InputStream byteStream = response.body().byteStream();
        long contentLength = response.body().contentLength();
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
        } catch (IOException e) {
            e.printStackTrace();
            httpCallBack.fielOnFile(e, i);
        }
        if (HttpDownFileUtil.isRead) {
            try {
                FileOutputStream fileOutputStream3 = new FileOutputStream(file2);
                int i2 = 1024;
                try {
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            i2 = byteStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            fileOutputStream3.write(bArr, 0, i2);
                            long j2 = j + i2;
                            httpCallBack.onProgress(j2 / 1204, i, contentLength, file2.getAbsolutePath());
                            j = j2;
                        }
                        httpCallBack.fielSuccess(file2.getAbsolutePath(), i);
                        fileOutputStream2 = i2;
                    } catch (Exception e2) {
                        try {
                            e2.printStackTrace();
                            fileOutputStream2 = i2;
                        } catch (FileNotFoundException e3) {
                            e = e3;
                            fileOutputStream2 = fileOutputStream3;
                            e.printStackTrace();
                            httpCallBack.fielOnFile(e, i);
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    httpCallBack.fielOnFile(e4, i);
                                }
                            }
                            if (byteStream != null) {
                                byteStream.close();
                            }
                        } catch (Exception e5) {
                            e = e5;
                            fileOutputStream2 = fileOutputStream3;
                            e.printStackTrace();
                            httpCallBack.fielOnFile(e, i);
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                    httpCallBack.fielOnFile(e6, i);
                                }
                            }
                            if (byteStream != null) {
                                byteStream.close();
                            }
                        }
                    }
                    try {
                        fileOutputStream3.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                        httpCallBack.fielOnFile(e7, i);
                    }
                    if (byteStream != null) {
                        byteStream.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = fileOutputStream3;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                            httpCallBack.fielOnFile(e8, i);
                        }
                    }
                    if (byteStream != null) {
                        try {
                            byteStream.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                            httpCallBack.fielOnFile(e9, i);
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                e = e10;
            } catch (Exception e11) {
                e = e11;
            }
        }
    }
}
