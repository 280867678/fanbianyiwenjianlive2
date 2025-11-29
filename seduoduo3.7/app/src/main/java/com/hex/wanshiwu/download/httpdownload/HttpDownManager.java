package com.hex.wanshiwu.download.httpdownload;

import android.util.Log;
import com.hex.wanshiwu.download.exception.HttpTimeException;
import com.hex.wanshiwu.download.exception.RetryWhenNetworkException;
import com.hex.wanshiwu.download.http.HttpService;
import com.hex.wanshiwu.download.httpdownload.downloadlistener.DownloadInterceptor;
import com.hex.wanshiwu.download.listener.HttpProgressOnNextListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* loaded from: classes2.dex */
public class HttpDownManager {

    /* renamed from: a */
    public static volatile HttpDownManager f28593a;

    /* renamed from: b */
    public Set<DownInfo> f28594b = new HashSet();

    /* renamed from: c */
    public HashMap<String, ProgressDownSubscriber> f28595c = new HashMap<>();

    /* renamed from: d */
    public HashMap<String, HttpProgressOnNextListener<DownInfo>> f28596d = new HashMap<>();

    /* renamed from: a */
    public static HttpDownManager m14920a() {
        if (f28593a == null) {
            synchronized (HttpDownManager.class) {
                if (f28593a == null) {
                    f28593a = new HttpDownManager();
                }
            }
        }
        return f28593a;
    }

    /* renamed from: a */
    public void m14918a(final DownInfo downInfo, HttpProgressOnNextListener<DownInfo> httpProgressOnNextListener) {
        HttpService httpService;
        if (downInfo.m14924h() == DownState.DOWN) {
            httpProgressOnNextListener.mo14884a(new Exception("正在下载中"));
            return;
        }
        ProgressDownSubscriber progressDownSubscriber = new ProgressDownSubscriber(downInfo, httpProgressOnNextListener);
        this.f28596d.put(downInfo.m14922j(), httpProgressOnNextListener);
        this.f28595c.put(downInfo.m14922j(), progressDownSubscriber);
        downInfo.m14939a(DownState.START);
        if (this.f28594b.contains(downInfo)) {
            httpService = downInfo.m14926g();
        } else {
            DownloadInterceptor downloadInterceptor = new DownloadInterceptor(progressDownSubscriber);
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.m3182b(downInfo.m14937b(), TimeUnit.SECONDS);
            builder.m3184a(downloadInterceptor);
            httpService = (HttpService) new Retrofit.Builder().m153a(builder.m3188a()).m151a(GsonConverterFactory.m110a()).m152a(RxJava2CallAdapterFactory.m112a()).m156a(downInfo.m14942a()).m157a().m167a(HttpService.class);
            downInfo.m14940a(httpService);
            this.f28594b.add(downInfo);
        }
        httpService.m14943a("bytes=" + downInfo.m14930e() + "-", downInfo.m14922j()).m5688b(Schedulers.m4529b()).m5684c(Schedulers.m4529b()).m5683c(new RetryWhenNetworkException()).m5687b(new Function<ResponseBody, DownInfo>() { // from class: com.hex.wanshiwu.download.httpdownload.HttpDownManager.1
            /* renamed from: a */
            public DownInfo apply(ResponseBody responseBody) {
                try {
                    HttpDownManager.this.m14916a(responseBody, new File(downInfo.m14928f()), downInfo);
                    return downInfo;
                } catch (IOException e) {
                    throw new HttpTimeException(e.getMessage());
                }
            }
        }).m5703a(AndroidSchedulers.m5648a()).mo4970a(progressDownSubscriber);
    }

    /* renamed from: a */
    public void m14919a(DownInfo downInfo) {
        if (downInfo != null) {
            downInfo.m14939a(DownState.STOP);
            if (this.f28595c.containsKey(downInfo.m14922j())) {
                this.f28595c.get(downInfo.m14922j()).m14914a();
                this.f28595c.remove(downInfo.m14922j());
            }
        }
    }

    /* renamed from: a */
    public final void m14916a(ResponseBody responseBody, File file, DownInfo downInfo) throws IOException {
        long j;
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            Log.e("TAG", "文件创建失败");
        }
        if (downInfo.m14934c() == 0) {
            j = responseBody.mo224e();
        } else {
            j = downInfo.m14934c();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
        FileChannel channel = randomAccessFile.getChannel();
        MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, downInfo.m14930e(), j - downInfo.m14930e());
        byte[] bArr = new byte[8192];
        while (true) {
            int read = responseBody.m3104a().read(bArr);
            if (read != -1) {
                map.put(bArr, 0, read);
            } else {
                responseBody.m3104a().close();
                channel.close();
                randomAccessFile.close();
                return;
            }
        }
    }
}
