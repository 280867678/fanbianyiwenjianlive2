package com.seven.movie.imgsearch.net;

import com.common.use.util.StringUtils;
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
import okhttp3.MultipartBody$Builder;
import okhttp3.MultipartBody.Part;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient.Builder;
import okhttp3.RequestBody;
import okhttp3.logging.HttpLoggingInterceptor;
import okhttp3.logging.HttpLoggingInterceptor.Level;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitHelper {
    private static RetrofitHelper instance;
    static HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor(new RetrofitHelper$1());
    private static OkHttpClient okHttpClient;
    private Api apiService;
    private ImgSearchDomain mImgSearchDomain;

    private RetrofitHelper() {
    }

    private void initRetrofit() {
        loggingInterceptor.setLevel(Level.BODY);
        okHttpClient = new Builder().connectTimeout(20, TimeUnit.SECONDS).readTimeout(20, TimeUnit.SECONDS).writeTimeout(20, TimeUnit.SECONDS).retryOnConnectionFailure(true).addInterceptor(new SearchImgIntercept()).addInterceptor(loggingInterceptor).build();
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
        return this.apiService.searchImage(new MultipartBody$Builder().addFormDataPart("client_name", null, RequestBody.create(MediaType.parse("text/plain"), "hlw")).addFormDataPart(MimeType.MIME_TYPE_PREFIX_IMAGE, file.getName(), RequestBody.create(MediaType.parse(getMediaType(file.getName())), file)).build());
    }

    private String getMediaType(String str) {
        String str2 = "image/jpeg";
        return (StringUtils.isEmpty(str) || str.toLowerCase().endsWith(".jpg") || str.toLowerCase().endsWith(".png") == null) ? str2 : "image/png";
    }

    public static void addTextPart(List<Part> list, String str, String str2, int i) {
        list.add(i, Part.createFormData(str, null, RequestBody.create(MediaType.parse("text/plain"), str2)));
    }

    public static MultipartBody$Builder addTextPart(MultipartBody$Builder multipartBody$Builder, String str, String str2) {
        multipartBody$Builder.addFormDataPart(str, null, RequestBody.create(MediaType.parse("text/plain"), str2));
        return multipartBody$Builder;
    }

    public static List<Part> files2Parts(String str, String[] strArr, MediaType mediaType) {
        List<Part> arrayList = new ArrayList(strArr.length);
        for (String file : strArr) {
            File file2 = new File(file);
            arrayList.add(Part.createFormData(str, file2.getName(), RequestBody.create(mediaType, file2)));
        }
        return arrayList;
    }

    public static MultipartBody filesToMultipartBody(String str, String[] strArr, MediaType mediaType) {
        MultipartBody$Builder multipartBody$Builder = new MultipartBody$Builder();
        for (String file : strArr) {
            File file2 = new File(file);
            multipartBody$Builder.addFormDataPart(str, file2.getName(), RequestBody.create(mediaType, file2));
        }
        multipartBody$Builder.setType(MultipartBody.FORM);
        return multipartBody$Builder.build();
    }
}
