package com.gen.p060mh.webapp_extensions.utils;

import android.os.Handler;
import android.support.p002v4.media.session.PlaybackStateCompat;
import com.gen.p060mh.webapps.listener.IErrorInfo;
import com.gen.p060mh.webapps.modules.ErrorInfoImpl;
import com.gen.p060mh.webapps.modules.LoadErrorInfo;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.Request;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.gen.mh.webapp_extensions.utils.MultiDownload */
public class MultiDownload {
    int blockSize = 0;
    long completeSize;
    boolean completed = false;
    ArrayList<MultiRequest> downloads = new ArrayList<>();
    int errorCount = 0;
    Handler handler = new Handler();
    OnRequestListener onRequestListener;
    String path;
    ArrayList<MultiRequest> queued = new ArrayList<>();
    Runnable timer = new Runnable() {
        /* class com.gen.p060mh.webapp_extensions.utils.MultiDownload.RunnableC16233 */

        public void run() {
            MultiDownload multiDownload = MultiDownload.this;
            if (!multiDownload.completed) {
                if (multiDownload.update && multiDownload.onRequestListener != null) {
                    long j = multiDownload.completeSize;
                    synchronized (multiDownload) {
                        int size = MultiDownload.this.downloads.size();
                        for (int i = 0; i < size; i++) {
                            j += MultiDownload.this.downloads.get(i).getLoaded();
                        }
                    }
                    MultiDownload multiDownload2 = MultiDownload.this;
                    multiDownload2.onRequestListener.onProgress(j, multiDownload2.total);
                }
                MultiDownload multiDownload3 = MultiDownload.this;
                multiDownload3.handler.postDelayed(multiDownload3.timer, 200);
            }
        }
    };
    long total;
    boolean update = false;
    URL url;

    /* renamed from: com.gen.mh.webapp_extensions.utils.MultiDownload$OnRequestListener */
    public interface OnRequestListener {
        void onComplete(MultiDownload multiDownload);

        void onFail(IErrorInfo iErrorInfo);

        void onProgress(long j, long j2);
    }

    public void setOnRequestListener(OnRequestListener onRequestListener2) {
        this.onRequestListener = onRequestListener2;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.utils.MultiDownload$MultiRequest */
    public class MultiRequest extends Request {
        private long loaded;
        private long requireLength;

        MultiRequest(MultiDownload multiDownload) {
        }

        public void setRequireLength(long j) {
            this.requireLength = j;
        }

        public long getRequireLength() {
            return this.requireLength;
        }

        public void setLoaded(long j) {
            this.loaded = j;
        }

        public long getLoaded() {
            return this.loaded;
        }
    }

    public MultiDownload(URL url2, String str) {
        this.url = url2;
        this.path = str;
    }

    public void start() {
        Request request = new Request();
        request.setUrl(this.url);
        request.setMethod("HEAD");
        request.setRequestHeaders("Range", "bytes=0-");
        request.setRequestListener(new Request.RequestListener() {
            /* class com.gen.p060mh.webapp_extensions.utils.MultiDownload.C16211 */

            @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
            public void onComplete(int i, byte[] bArr) {
            }

            @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
            public void onProgress(long j, long j2) {
            }

            @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
            public boolean onReceiveResponse(Request.Response response) {
                try {
                    long parseLong = Long.parseLong(response.headers.get("Content-Length").get(0));
                    if (parseLong > 0) {
                        MultiDownload.this.total = parseLong;
                        MultiDownload.this.blockSize = (int) (parseLong / PlaybackStateCompat.ACTION_SET_REPEAT_MODE);
                        if (parseLong % PlaybackStateCompat.ACTION_SET_REPEAT_MODE > 0) {
                            MultiDownload.this.blockSize++;
                        }
                        if (MultiDownload.this.blockSize != 0) {
                            MultiDownload.this.startDownload();
                        } else if (MultiDownload.this.onRequestListener != null) {
                            MultiDownload.this.onRequestListener.onFail(LoadErrorInfo.FILE_INFO_FAIL);
                        }
                    } else if (MultiDownload.this.onRequestListener != null) {
                        MultiDownload.this.onRequestListener.onFail(LoadErrorInfo.FILE_INFO_FAIL);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    OnRequestListener onRequestListener = MultiDownload.this.onRequestListener;
                    if (onRequestListener != null) {
                        onRequestListener.onFail(LoadErrorInfo.FILE_INFO_FAIL);
                    }
                }
                return false;
            }

            @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
            public void onFail(int i, String str) {
                OnRequestListener onRequestListener = MultiDownload.this.onRequestListener;
                if (onRequestListener != null && i != 101 && i != 102) {
                    onRequestListener.onFail(ErrorInfoImpl.newInstance(i, str));
                }
            }
        });
        request.start();
    }

    /* access modifiers changed from: package-private */
    public void startDownload() {
        File file = new File(this.path);
        if (!file.exists()) {
            file.mkdirs();
        } else if (!file.isDirectory()) {
            file.delete();
            file.mkdirs();
        }
        this.completeSize = 0;
        Logger.m1712i("downLoadZip", "zipUrl = " + this.url);
        for (int i = 0; i < this.blockSize; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.path);
            sb.append("/");
            long j = (long) i;
            sb.append(34816 + j);
            final String sb2 = sb.toString();
            File file2 = new File(sb2);
            if (file2.exists()) {
                this.completeSize += file2.length();
            } else {
                final MultiRequest multiRequest = new MultiRequest(this);
                multiRequest.setUrl(this.url);
                multiRequest.setMethod("GET");
                long j2 = j * PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                long min = Math.min(((long) (i + 1)) * PlaybackStateCompat.ACTION_SET_REPEAT_MODE, this.total) - 1;
                Logger.m1712i("downLoadZip", "file = " + file2.getAbsoluteFile() + "  block = " + i + "/" + this.blockSize + " start = " + j2 + "  end =" + min);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("bytes=");
                sb3.append(j2);
                sb3.append("-");
                sb3.append(min);
                multiRequest.setRequestHeaders("Range", sb3.toString());
                multiRequest.setRequireLength((min - j2) + 1);
                multiRequest.setRequestListener(new Request.RequestListener() {
                    /* class com.gen.p060mh.webapp_extensions.utils.MultiDownload.C16222 */

                    @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
                    public boolean onReceiveResponse(Request.Response response) {
                        return true;
                    }

                    @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
                    public void onFail(int i, String str) {
                        boolean z;
                        synchronized (MultiDownload.this) {
                            MultiDownload.this.downloads.remove(multiRequest);
                            z = true;
                            MultiDownload.this.errorCount++;
                            if (MultiDownload.this.errorCount <= 5) {
                                MultiRequest multiRequest = new MultiRequest(MultiDownload.this);
                                multiRequest.setUrl(multiRequest.getUrl());
                                multiRequest.setMethod(multiRequest.getMethod());
                                multiRequest.setRequestHeaders("Range", multiRequest.getRequestHeader("Range"));
                                multiRequest.setRequireLength(multiRequest.getRequireLength());
                                multiRequest.setRequestListener(multiRequest.getRequestListener());
                                MultiDownload.this.queued.add(multiRequest);
                                z = false;
                            } else {
                                MultiDownload.this.queued.clear();
                                Iterator<MultiRequest> it = MultiDownload.this.downloads.iterator();
                                while (it.hasNext()) {
                                    it.next().cancel();
                                }
                                MultiDownload.this.downloads.clear();
                            }
                        }
                        if (z) {
                            Logger.m1711i("request failed code:" + i + " msg:" + str);
                            MultiDownload.this.requestFailed();
                            return;
                        }
                        MultiDownload.this.checkQueue();
                    }

                    @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
                    public void onComplete(int i, byte[] bArr) {
                        if (((long) bArr.length) == multiRequest.getRequireLength()) {
                            synchronized (MultiDownload.this) {
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(sb2);
                                    fileOutputStream.write(bArr);
                                    fileOutputStream.close();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                MultiDownload.this.downloads.remove(multiRequest);
                                MultiDownload.this.completeSize += (long) bArr.length;
                            }
                            MultiDownload.this.checkQueue();
                            return;
                        }
                        onFail(500, "长度不对");
                    }

                    @Override // com.gen.p060mh.webapps.utils.Request.RequestListener
                    public void onProgress(long j, long j2) {
                        multiRequest.setLoaded(j);
                        MultiDownload.this.update = true;
                    }
                });
                this.queued.add(multiRequest);
            }
        }
        checkQueue();
        this.handler.postDelayed(this.timer, 200);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0046, code lost:
        if (r3.completed == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0048, code lost:
        r0 = r3.onRequestListener;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004a, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004c, code lost:
        r0.onComplete(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    public void checkQueue() {
        synchronized (this) {
            if (!this.completed) {
                if (this.queued.size() != 0) {
                    while (this.downloads.size() < 5 && this.queued.size() > 0) {
                        MultiRequest multiRequest = this.queued.get(0);
                        this.queued.remove(0);
                        this.downloads.add(multiRequest);
                        multiRequest.start();
                    }
                } else if (this.downloads.size() == 0) {
                    this.completed = true;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000f, code lost:
        r0.onFail(com.gen.p060mh.webapps.modules.LoadErrorInfo.DOWNLOAD_ZIP_FAIL);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000b, code lost:
        r0 = r2.onRequestListener;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x000d, code lost:
        if (r0 == null) goto L_?;
     */
    public void requestFailed() {
        synchronized (this) {
            if (!this.completed) {
                this.completed = true;
            }
        }
    }

    public byte[] loadData() {
        if (!this.completed) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i < this.blockSize; i++) {
            try {
                FileInputStream fileInputStream = new FileInputStream(this.path + "/" + (((long) i) + 34816));
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                fileInputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }

    public void cancel() {
        synchronized (this) {
            if (!this.completed) {
                this.completed = true;
                Iterator<MultiRequest> it = this.downloads.iterator();
                while (it.hasNext()) {
                    it.next().cancel();
                }
                this.downloads.clear();
                this.queued.clear();
            }
        }
    }
}
