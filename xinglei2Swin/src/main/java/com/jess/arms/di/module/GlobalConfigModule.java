package com.jess.arms.di.module;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.jess.arms.di.module.AppModule.GsonConfiguration;
import com.jess.arms.di.module.ClientModule.OkhttpConfiguration;
import com.jess.arms.di.module.ClientModule.RetrofitConfiguration;
import com.jess.arms.di.module.ClientModule.RxCacheConfiguration;
import com.jess.arms.http.BaseUrl;
import com.jess.arms.http.GlobalHttpHandler;
import com.jess.arms.http.imageloader.BaseImageLoaderStrategy;
import com.jess.arms.http.log.DefaultFormatPrinter;
import com.jess.arms.http.log.FormatPrinter;
import com.jess.arms.http.log.RequestInterceptor$Level;
import com.jess.arms.integration.cache.Cache$Factory;
import com.jess.arms.utils.DataHelper;
import com.jess.arms.utils.Preconditions;
import dagger.Module;
import dagger.Provides;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.inject.Singleton;
import me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.internal.Util;

@Module
public class GlobalConfigModule {
    private HttpUrl mApiUrl;
    private BaseUrl mBaseUrl;
    private Cache$Factory mCacheFactory;
    private File mCacheFile;
    private ResponseErrorListener mErrorListener;
    private ExecutorService mExecutorService;
    private FormatPrinter mFormatPrinter;
    private GsonConfiguration mGsonConfiguration;
    private GlobalHttpHandler mHandler;
    private List<Interceptor> mInterceptors;
    private BaseImageLoaderStrategy mLoaderStrategy;
    private OkhttpConfiguration mOkhttpConfiguration;
    private RequestInterceptor$Level mPrintHttpLogLevel;
    private RetrofitConfiguration mRetrofitConfiguration;
    private RxCacheConfiguration mRxCacheConfiguration;

    public static final class Builder {
        private HttpUrl apiUrl;
        private BaseUrl baseUrl;
        private Cache$Factory cacheFactory;
        private File cacheFile;
        private ExecutorService executorService;
        private FormatPrinter formatPrinter;
        private GsonConfiguration gsonConfiguration;
        private GlobalHttpHandler handler;
        private List<Interceptor> interceptors;
        private BaseImageLoaderStrategy loaderStrategy;
        private OkhttpConfiguration okhttpConfiguration;
        private RequestInterceptor$Level printHttpLogLevel;
        private ResponseErrorListener responseErrorListener;
        private RetrofitConfiguration retrofitConfiguration;
        private RxCacheConfiguration rxCacheConfiguration;

        private Builder() {
        }

        public Builder baseurl(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new NullPointerException("BaseUrl can not be empty");
            }
            this.apiUrl = HttpUrl.parse(str);
            return this;
        }

        public Builder baseurl(BaseUrl baseUrl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(BaseUrl.class.getCanonicalName());
            stringBuilder.append("can not be null.");
            this.baseUrl = (BaseUrl) Preconditions.checkNotNull(baseUrl, stringBuilder.toString());
            return this;
        }

        public Builder imageLoaderStrategy(BaseImageLoaderStrategy baseImageLoaderStrategy) {
            this.loaderStrategy = baseImageLoaderStrategy;
            return this;
        }

        public Builder globalHttpHandler(GlobalHttpHandler globalHttpHandler) {
            this.handler = globalHttpHandler;
            return this;
        }

        public Builder addInterceptor(Interceptor interceptor) {
            if (this.interceptors == null) {
                this.interceptors = new ArrayList();
            }
            this.interceptors.add(interceptor);
            return this;
        }

        public Builder responseErrorListener(ResponseErrorListener responseErrorListener) {
            this.responseErrorListener = responseErrorListener;
            return this;
        }

        public Builder cacheFile(File file) {
            this.cacheFile = file;
            return this;
        }

        public Builder retrofitConfiguration(RetrofitConfiguration retrofitConfiguration) {
            this.retrofitConfiguration = retrofitConfiguration;
            return this;
        }

        public Builder okhttpConfiguration(OkhttpConfiguration okhttpConfiguration) {
            this.okhttpConfiguration = okhttpConfiguration;
            return this;
        }

        public Builder rxCacheConfiguration(RxCacheConfiguration rxCacheConfiguration) {
            this.rxCacheConfiguration = rxCacheConfiguration;
            return this;
        }

        public Builder gsonConfiguration(GsonConfiguration gsonConfiguration) {
            this.gsonConfiguration = gsonConfiguration;
            return this;
        }

        public Builder printHttpLogLevel(RequestInterceptor$Level requestInterceptor$Level) {
            this.printHttpLogLevel = (RequestInterceptor$Level) Preconditions.checkNotNull(requestInterceptor$Level, "The printHttpLogLevel can not be null, use RequestInterceptor.Level.NONE instead.");
            return this;
        }

        public Builder formatPrinter(FormatPrinter formatPrinter) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(FormatPrinter.class.getCanonicalName());
            stringBuilder.append("can not be null.");
            this.formatPrinter = (FormatPrinter) Preconditions.checkNotNull(formatPrinter, stringBuilder.toString());
            return this;
        }

        public Builder cacheFactory(Cache$Factory cache$Factory) {
            this.cacheFactory = cache$Factory;
            return this;
        }

        public Builder executorService(ExecutorService executorService) {
            this.executorService = executorService;
            return this;
        }

        public GlobalConfigModule build() {
            return new GlobalConfigModule();
        }
    }

    private GlobalConfigModule(Builder builder) {
        this.mApiUrl = builder.apiUrl;
        this.mBaseUrl = builder.baseUrl;
        this.mLoaderStrategy = builder.loaderStrategy;
        this.mHandler = builder.handler;
        this.mInterceptors = builder.interceptors;
        this.mErrorListener = builder.responseErrorListener;
        this.mCacheFile = builder.cacheFile;
        this.mRetrofitConfiguration = builder.retrofitConfiguration;
        this.mOkhttpConfiguration = builder.okhttpConfiguration;
        this.mRxCacheConfiguration = builder.rxCacheConfiguration;
        this.mGsonConfiguration = builder.gsonConfiguration;
        this.mPrintHttpLogLevel = builder.printHttpLogLevel;
        this.mFormatPrinter = builder.formatPrinter;
        this.mCacheFactory = builder.cacheFactory;
        this.mExecutorService = builder.executorService;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Nullable
    @Singleton
    @Provides
    List<Interceptor> provideInterceptors() {
        return this.mInterceptors;
    }

    @Singleton
    @Provides
    HttpUrl provideBaseUrl() {
        HttpUrl url;
        BaseUrl baseUrl = this.mBaseUrl;
        if (baseUrl != null) {
            url = baseUrl.url();
            if (url != null) {
                return url;
            }
        }
        url = this.mApiUrl;
        if (url == null) {
            url = HttpUrl.parse("https://api.github.com/");
        }
        return url;
    }

    @Singleton
    @Nullable
    @Provides
    BaseImageLoaderStrategy provideImageLoaderStrategy() {
        return this.mLoaderStrategy;
    }

    @Singleton
    @Nullable
    @Provides
    GlobalHttpHandler provideGlobalHttpHandler() {
        return this.mHandler;
    }

    @Singleton
    @Provides
    File provideCacheFile(Application application) {
        File file = this.mCacheFile;
        return file == null ? DataHelper.getCacheFile(application) : file;
    }

    @Singleton
    @Provides
    ResponseErrorListener provideResponseErrorListener() {
        ResponseErrorListener responseErrorListener = this.mErrorListener;
        return responseErrorListener == null ? ResponseErrorListener.EMPTY : responseErrorListener;
    }

    @Singleton
    @Nullable
    @Provides
    RetrofitConfiguration provideRetrofitConfiguration() {
        return this.mRetrofitConfiguration;
    }

    @Singleton
    @Nullable
    @Provides
    OkhttpConfiguration provideOkhttpConfiguration() {
        return this.mOkhttpConfiguration;
    }

    @Singleton
    @Nullable
    @Provides
    RxCacheConfiguration provideRxCacheConfiguration() {
        return this.mRxCacheConfiguration;
    }

    @Singleton
    @Nullable
    @Provides
    GsonConfiguration provideGsonConfiguration() {
        return this.mGsonConfiguration;
    }

    @Singleton
    @Provides
    RequestInterceptor$Level providePrintHttpLogLevel() {
        RequestInterceptor$Level requestInterceptor$Level = this.mPrintHttpLogLevel;
        return requestInterceptor$Level == null ? RequestInterceptor$Level.ALL : requestInterceptor$Level;
    }

    @Singleton
    @Provides
    FormatPrinter provideFormatPrinter() {
        FormatPrinter formatPrinter = this.mFormatPrinter;
        return formatPrinter == null ? new DefaultFormatPrinter() : formatPrinter;
    }

    @Singleton
    @Provides
    Cache$Factory provideCacheFactory(Application application) {
        Cache$Factory cache$Factory = this.mCacheFactory;
        return cache$Factory == null ? new GlobalConfigModule$1(this, application) : cache$Factory;
    }

    @Singleton
    @Provides
    ExecutorService provideExecutorService() {
        ExecutorService executorService = this.mExecutorService;
        return executorService == null ? new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("Arms Executor", false)) : executorService;
    }
}
