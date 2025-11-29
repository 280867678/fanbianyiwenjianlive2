package com.seven.movie.imgsearch.net;

import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.imgsearch.mvp.model.api.Api;
import com.seven.movie.imgsearch.mvp.model.entity.ImgSearchDomain;
import com.seven.movie.imgsearch.mvp.model.entity.RepData;
import com.yalantis1.ucrop1.util.MimeType;
import io.reactivex.Observable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import timber.log.Timber;

/* loaded from: classes13.dex */
public class RetrofitHelper {
    private static RetrofitHelper instance;
    static HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.seven.movie.imgsearch.net.RetrofitHelper.1
        @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
        public void log(String str) {
            Timber.Tree tag = Timber.tag("IMG");
            tag.mo18i("msg:" + str, new Object[0]);
        }
    });
    private static OkHttpClient okHttpClient;
    private Api apiService;
    private ImgSearchDomain mImgSearchDomain;

    private RetrofitHelper() {
    }

    private void initRetrofit() {
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        okHttpClient = new OkHttpClient.Builder().connectTimeout(20L, TimeUnit.SECONDS).readTimeout(20L, TimeUnit.SECONDS).writeTimeout(20L, TimeUnit.SECONDS).retryOnConnectionFailure(true).addInterceptor(new SearchImgIntercept()).addInterceptor(loggingInterceptor).build();
        this.apiService = (Api) new Retrofit.Builder().baseUrl(this.mImgSearchDomain.getApiDomainUrl()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).client(okHttpClient).build().create(Api.class);
    }

    public static RetrofitHelper getInstance() {
        if (instance == null) {
            instance = new RetrofitHelper();
        }
        return instance;
    }

    public void initParam(ImgSearchDomain imgSearchDomain) {
        this.mImgSearchDomain = imgSearchDomain;
        initRetrofit();
    }

    public ImgSearchDomain getmImgSearchDomain() {
        return this.mImgSearchDomain;
    }

    public Observable<RepData> searchImage(String str) {
        File file = new File(str);
        return this.apiService.searchImage(new MultipartBody.Builder().addFormDataPart("client_name", null, RequestBody.create(MediaType.parse("text/plain"), RunEnv.RUN_ENV_HLW)).addFormDataPart(MimeType.MIME_TYPE_PREFIX_IMAGE, file.getName(), RequestBody.create(MediaType.parse(getMediaType(file.getName())), file)).build());
    }

    private String getMediaType(String str) {
        return (!StringUtils.isEmpty(str) && !str.toLowerCase().endsWith(".jpg") && str.toLowerCase().endsWith(".png")) ? "image/png" : "image/jpeg";
    }

    public static void addTextPart(List<MultipartBody.Part> list, String str, String str2, int i) {
        list.add(i, MultipartBody.Part.createFormData(str, null, RequestBody.create(MediaType.parse("text/plain"), str2)));
    }

    public static MultipartBody.Builder addTextPart(MultipartBody.Builder builder, String str, String str2) {
        builder.addFormDataPart(str, null, RequestBody.create(MediaType.parse("text/plain"), str2));
        return builder;
    }

    public static List<MultipartBody.Part> files2Parts(String str, String[] strArr, MediaType mediaType) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str2 : strArr) {
            File file = new File(str2);
            arrayList.add(MultipartBody.Part.createFormData(str, file.getName(), RequestBody.create(mediaType, file)));
        }
        return arrayList;
    }

    public static MultipartBody filesToMultipartBody(String str, String[] strArr, MediaType mediaType) {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        for (String str2 : strArr) {
            File file = new File(str2);
            builder.addFormDataPart(str, file.getName(), RequestBody.create(mediaType, file));
        }
        builder.setType(MultipartBody.FORM);
        return builder.build();
    }
}
