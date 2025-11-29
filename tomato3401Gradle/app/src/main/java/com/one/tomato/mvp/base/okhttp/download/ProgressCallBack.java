package com.one.tomato.mvp.base.okhttp.download;

import android.util.Log;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.bus.RxSubscriptions;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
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

    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab A[Catch: IOException -> 0x00a7, TRY_LEAVE, TryCatch #8 {IOException -> 0x00a7, blocks: (B:56:0x00a3, B:60:0x00ab), top: B:70:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void saveFile(ResponseBody responseBody) {
        FileOutputStream fileOutputStream;
        Throwable th;
        InputStream inputStream;
        IOException e;
        FileNotFoundException e2;
        IOException e3;
        byte[] bArr = new byte[2048];
        InputStream inputStream2 = null;
        r2 = null;
        FileOutputStream fileOutputStream2 = null;
        inputStream2 = null;
        inputStream2 = null;
        try {
            try {
                inputStream = responseBody.byteStream();
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStream2;
            }
        } catch (FileNotFoundException e4) {
            e2 = e4;
            fileOutputStream = null;
        } catch (IOException e5) {
            e3 = e5;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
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
                } catch (FileNotFoundException e6) {
                    e2 = e6;
                    inputStream2 = inputStream;
                    e2.printStackTrace();
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e7) {
                            e = e7;
                            Log.e("saveFile", e.getMessage());
                            unsubscribe();
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    unsubscribe();
                } catch (IOException e8) {
                    e3 = e8;
                    inputStream2 = inputStream;
                    e3.printStackTrace();
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e9) {
                            e = e9;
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
                } catch (IOException e10) {
                    e = e10;
                    Log.e("saveFile", e.getMessage());
                    unsubscribe();
                }
            }
            fileOutputStream.close();
        } catch (FileNotFoundException e11) {
            e2 = e11;
            fileOutputStream = null;
        } catch (IOException e12) {
            e3 = e12;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e13) {
                    Log.e("saveFile", e13.getMessage());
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
        unsubscribe();
    }

    public void subscribeLoadProgress() {
        this.mSubscription = RxBus.getDefault().toObservable(DownLoadStateBean.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<DownLoadStateBean>() { // from class: com.one.tomato.mvp.base.okhttp.download.ProgressCallBack.1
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
