package com.rnfs;

import android.os.AsyncTask;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class Uploader extends AsyncTask<UploadParams, int[], UploadResult> {
    private AtomicBoolean mAbort = new AtomicBoolean(false);
    private UploadParams mParams;
    private UploadResult res;

    /* access modifiers changed from: protected */
    public UploadResult doInBackground(UploadParams... uploadParamsArr) {
        this.mParams = uploadParamsArr[0];
        this.res = new UploadResult();
        new Thread(new Runnable() {
            /* class com.rnfs.Uploader.AnonymousClass1 */

            public void run() {
                try {
                    Uploader.this.upload(Uploader.this.mParams, Uploader.this.res);
                    Uploader.this.mParams.onUploadComplete.onUploadComplete(Uploader.this.res);
                } catch (Exception e) {
                    Uploader.this.res.exception = e;
                    Uploader.this.mParams.onUploadComplete.onUploadComplete(Uploader.this.res);
                }
            }
        }).start();
        return this.res;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x033c  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0341  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0346  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x034b  */
    private void upload(UploadParams uploadParams, UploadResult uploadResult) throws Exception {
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream;
        BufferedReader bufferedReader;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        String str;
        String[] strArr;
        long j;
        String str2;
        String str3;
        String string;
        String string2;
        String mimeType;
        String str4;
        Uploader uploader = this;
        String str5 = TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME;
        String str6 = "name";
        String str7 = "\r\n" + "--" + "*****" + "--" + "\r\n";
        try {
            httpURLConnection = (HttpURLConnection) uploadParams.src.openConnection();
            try {
                httpURLConnection.setDoOutput(true);
                ReadableMapKeySetIterator keySetIterator = uploadParams.headers.keySetIterator();
                httpURLConnection.setRequestMethod(uploadParams.method);
                httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + "*****");
                while (keySetIterator.hasNextKey()) {
                    String nextKey = keySetIterator.nextKey();
                    httpURLConnection.setRequestProperty(nextKey, uploadParams.headers.getString(nextKey));
                }
                String str8 = "";
                str = str8;
                for (ReadableMapKeySetIterator keySetIterator2 = uploadParams.fields.keySetIterator(); keySetIterator2.hasNextKey(); keySetIterator2 = keySetIterator2) {
                    String nextKey2 = keySetIterator2.nextKey();
                    str = str + "--" + "*****" + "\r\n" + "Content-Disposition: form-data; name=\"" + nextKey2 + "\"" + "\r\n" + "\r\n" + uploadParams.fields.getString(nextKey2) + "\r\n";
                }
                strArr = new String[uploadParams.files.toArray().length];
                Iterator<ReadableMap> it2 = uploadParams.files.iterator();
                j = 0;
                int i = 0;
                String str9 = str8 + str;
                while (true) {
                    try {
                        str2 = "filepath";
                        if (!it2.hasNext()) {
                            break;
                        }
                        try {
                            ReadableMap next = it2.next();
                            try {
                                string = next.getString(str6);
                                string2 = next.getString(str5);
                                str3 = str9;
                                try {
                                    mimeType = next.getString("filetype");
                                } catch (NoSuchKeyException unused) {
                                    string = next.getString(str6);
                                    string2 = next.getString(str5);
                                    mimeType = uploader.getMimeType(next.getString(str2));
                                    String str10 = "--" + "*****" + "\r\n" + "Content-Disposition: form-data; name=\"" + string + "\"; filename=\"" + string2 + "\"" + "\r\n" + "Content-Type: " + mimeType + "\r\n";
                                    long length = new File(next.getString(str2)).length();
                                    j += length;
                                    if (uploadParams.files.toArray().length - 1 == i) {
                                    }
                                    String str11 = "Content-length: " + length + "\r\n";
                                    strArr[i] = str10 + str11 + "\r\n";
                                    str9 = str3 + str10 + str11 + "\r\n";
                                    i++;
                                    uploader = this;
                                    str7 = str4;
                                    str5 = str5;
                                    str8 = str8;
                                    it2 = it2;
                                    str6 = str6;
                                }
                            } catch (NoSuchKeyException unused2) {
                                str3 = str9;
                                string = next.getString(str6);
                                string2 = next.getString(str5);
                                mimeType = uploader.getMimeType(next.getString(str2));
                                String str102 = "--" + "*****" + "\r\n" + "Content-Disposition: form-data; name=\"" + string + "\"; filename=\"" + string2 + "\"" + "\r\n" + "Content-Type: " + mimeType + "\r\n";
                                long length2 = new File(next.getString(str2)).length();
                                j += length2;
                                if (uploadParams.files.toArray().length - 1 == i) {
                                }
                                String str112 = "Content-length: " + length2 + "\r\n";
                                strArr[i] = str102 + str112 + "\r\n";
                                str9 = str3 + str102 + str112 + "\r\n";
                                i++;
                                uploader = this;
                                str7 = str4;
                                str5 = str5;
                                str8 = str8;
                                it2 = it2;
                                str6 = str6;
                            }
                            String str1022 = "--" + "*****" + "\r\n" + "Content-Disposition: form-data; name=\"" + string + "\"; filename=\"" + string2 + "\"" + "\r\n" + "Content-Type: " + mimeType + "\r\n";
                            long length22 = new File(next.getString(str2)).length();
                            j += length22;
                            if (uploadParams.files.toArray().length - 1 == i) {
                                str4 = str7;
                                j += (long) str7.length();
                            } else {
                                str4 = str7;
                            }
                            String str1122 = "Content-length: " + length22 + "\r\n";
                            strArr[i] = str1022 + str1122 + "\r\n";
                            str9 = str3 + str1022 + str1122 + "\r\n";
                            i++;
                            uploader = this;
                            str7 = str4;
                            str5 = str5;
                            str8 = str8;
                            it2 = it2;
                            str6 = str6;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedInputStream = null;
                            bufferedReader = null;
                            dataOutputStream = null;
                            httpURLConnection = httpURLConnection;
                            if (httpURLConnection != null) {
                            }
                            if (dataOutputStream != null) {
                            }
                            if (bufferedInputStream != null) {
                            }
                            if (bufferedReader != null) {
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        httpURLConnection = httpURLConnection;
                        bufferedInputStream = null;
                        bufferedReader = null;
                        dataOutputStream = null;
                        if (httpURLConnection != null) {
                        }
                        if (dataOutputStream != null) {
                        }
                        if (bufferedInputStream != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        throw th;
                    }
                }
                uploader.mParams.onUploadBegin.onUploadBegin();
                long length3 = ((long) str9.length()) + j + ((long) (uploadParams.files.toArray().length * 2));
                StringBuilder sb = new StringBuilder();
                sb.append(str8);
                int i2 = (int) length3;
                sb.append(i2);
                httpURLConnection = httpURLConnection;
                httpURLConnection.setRequestProperty("Content-length", sb.toString());
                httpURLConnection.setFixedLengthStreamingMode(i2);
                httpURLConnection.connect();
                dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = null;
                bufferedReader = null;
                dataOutputStream = null;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                }
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                throw th;
            }
            try {
                dataOutputStream.writeBytes(str);
                Runtime runtime = Runtime.getRuntime();
                Iterator<ReadableMap> it3 = uploadParams.files.iterator();
                int i3 = 0;
                int i4 = 0;
                while (it3.hasNext()) {
                    dataOutputStream.writeBytes(strArr[i3]);
                    File file = new File(it3.next().getString(str2));
                    int length4 = (int) file.length();
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                    int ceil = (int) Math.ceil((double) (((float) length4) / 100.0f));
                    if (((float) ceil) > ((float) runtime.freeMemory()) / 10.0f) {
                        ceil = (int) Math.ceil((double) (((float) runtime.freeMemory()) / 10.0f));
                    }
                    byte[] bArr = new byte[ceil];
                    i4 = i4;
                    while (true) {
                        int read = bufferedInputStream2.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        dataOutputStream.write(bArr, 0, read);
                        i4 += read;
                        uploader.mParams.onUploadProgress.onUploadProgress(((int) j) - str7.length(), i4);
                    }
                    dataOutputStream.writeBytes("\r\n");
                    i3++;
                    bufferedInputStream2.close();
                    str2 = str2;
                }
                dataOutputStream.writeBytes(str7);
                dataOutputStream.flush();
                dataOutputStream.close();
                bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
                bufferedReader = null;
                if (httpURLConnection != null) {
                }
                if (dataOutputStream != null) {
                }
                if (bufferedInputStream != null) {
                }
                if (bufferedReader != null) {
                }
                throw th;
            }
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream));
                try {
                    WritableMap createMap = Arguments.createMap();
                    for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
                        createMap.putString(entry.getKey(), entry.getValue().get(0));
                    }
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb2.append(readLine);
                        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                    }
                    String sb3 = sb2.toString();
                    int responseCode = httpURLConnection.getResponseCode();
                    uploader.res.headers = createMap;
                    uploader.res.body = sb3;
                    uploader.res.statusCode = responseCode;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    dataOutputStream.close();
                    bufferedInputStream.close();
                    bufferedReader.close();
                } catch (Throwable th6) {
                    th = th6;
                    if (httpURLConnection != null) {
                    }
                    if (dataOutputStream != null) {
                    }
                    if (bufferedInputStream != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
                if (httpURLConnection != null) {
                }
                if (dataOutputStream != null) {
                }
                if (bufferedInputStream != null) {
                }
                if (bufferedReader != null) {
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            bufferedInputStream = null;
            bufferedReader = null;
            dataOutputStream = null;
            httpURLConnection = null;
            if (httpURLConnection != null) {
            }
            if (dataOutputStream != null) {
            }
            if (bufferedInputStream != null) {
            }
            if (bufferedReader != null) {
            }
            throw th;
        }
    }

    /* access modifiers changed from: protected */
    public String getMimeType(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        String mimeTypeFromExtension = fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl.toLowerCase()) : null;
        return mimeTypeFromExtension == null ? "*/*" : mimeTypeFromExtension;
    }

    /* access modifiers changed from: protected */
    public void stop() {
        this.mAbort.set(true);
    }
}
