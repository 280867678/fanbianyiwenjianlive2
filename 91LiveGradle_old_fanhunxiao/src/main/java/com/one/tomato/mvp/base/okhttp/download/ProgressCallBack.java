package com.one.tomato.mvp.base.okhttp.download;

import android.util.Log;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.ResponseBody;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;

public abstract class ProgressCallBack<T> {
    private String destFileDir;
    private String destFileName;
    private Disposable mSubscription;

    public void onCompleted() {
    }

    public abstract void onError(Throwable th);

    public void onStart() {
    }

    public abstract void onSuccess(T t);

    public abstract void progress(long j, long j2);

    public ProgressCallBack(String str, String str2) {
        this.destFileDir = str;
        this.destFileName = str2;
        subscribeLoadProgress();
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0074 A[SYNTHETIC, Splitter:B:38:0x0074] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x007c A[Catch:{ IOException -> 0x0078 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0087 A[SYNTHETIC, Splitter:B:48:0x0087] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x008f A[Catch:{ IOException -> 0x008b }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00a3 A[SYNTHETIC, Splitter:B:61:0x00a3] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00ab A[Catch:{ IOException -> 0x00a7 }] */
    public void saveFile(ResponseBody responseBody) {
        Throwable th;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        IOException e;
        FileNotFoundException e2;
        IOException e3;
        byte[] bArr = new byte[2048];
        InputStream inputStream2 = null;
        r2 = null;
        FileOutputStream fileOutputStream2 = null;
        InputStream inputStream3 = null;
        try {
            inputStream = responseBody.byteStream();
            try {
                File file = new File(this.destFileDir);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, this.destFileName);
                fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    } catch (FileNotFoundException e4) {
                        e2 = e4;
                        inputStream2 = inputStream;
                        e2.printStackTrace();
                        if (inputStream2 != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        unsubscribe();
                    } catch (IOException e5) {
                        e3 = e5;
                        inputStream3 = inputStream;
                        try {
                            e3.printStackTrace();
                            if (inputStream3 != null) {
                            }
                            if (fileOutputStream != null) {
                            }
                            unsubscribe();
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream = inputStream3;
                            fileOutputStream2 = fileOutputStream;
                            if (inputStream != null) {
                            }
                            if (fileOutputStream2 != null) {
                            }
                            unsubscribe();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream2 = fileOutputStream;
                        if (inputStream != null) {
                        }
                        if (fileOutputStream2 != null) {
                        }
                        unsubscribe();
                        throw th;
                    }
                }
                fileOutputStream.flush();
                if (file2.length() != responseBody.contentLength()) {
                    onError(new Throwable("download file is not complete"));
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e6) {
                        e = e6;
                        Log.e("saveFile", e.getMessage());
                        unsubscribe();
                    }
                }
                fileOutputStream.close();
            } catch (FileNotFoundException e7) {
                e2 = e7;
                fileOutputStream = null;
                inputStream2 = inputStream;
                e2.printStackTrace();
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e8) {
                        e = e8;
                        Log.e("saveFile", e.getMessage());
                        unsubscribe();
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                unsubscribe();
            } catch (IOException e9) {
                e3 = e9;
                fileOutputStream = null;
                inputStream3 = inputStream;
                e3.printStackTrace();
                if (inputStream3 != null) {
                    try {
                        inputStream3.close();
                    } catch (IOException e10) {
                        e = e10;
                        Log.e("saveFile", e.getMessage());
                        unsubscribe();
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                unsubscribe();
            } catch (Throwable th4) {
                th = th4;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e11) {
                        Log.e("saveFile", e11.getMessage());
                        unsubscribe();
                        throw th;
                    }
                }
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                unsubscribe();
                throw th;
            }
        } catch (FileNotFoundException e12) {
            e2 = e12;
            fileOutputStream = null;
            e2.printStackTrace();
            if (inputStream2 != null) {
            }
            if (fileOutputStream != null) {
            }
            unsubscribe();
        } catch (IOException e13) {
            e3 = e13;
            fileOutputStream = null;
            e3.printStackTrace();
            if (inputStream3 != null) {
            }
            if (fileOutputStream != null) {
            }
            unsubscribe();
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            if (inputStream != null) {
            }
            if (fileOutputStream2 != null) {
            }
            unsubscribe();
            throw th;
        }
        unsubscribe();
    }

    public void subscribeLoadProgress() {
        this.mSubscription = RxBus.getDefault().toObservable(DownLoadStateBean.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<DownLoadStateBean>() {
            /* class com.one.tomato.mvp.base.okhttp.download.ProgressCallBack.C24031 */

            public void accept(DownLoadStateBean downLoadStateBean) throws Exception {
                ProgressCallBack.this.progress(downLoadStateBean.getBytesLoaded(), downLoadStateBean.getTotal());
            }
        });
        RxSubscriptions.add(this.mSubscription);
    }

    public void unsubscribe() {
        RxSubscriptions.remove(this.mSubscription);
    }
}
