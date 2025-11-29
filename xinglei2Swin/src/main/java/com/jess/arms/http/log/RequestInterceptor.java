package com.jess.arms.http.log;

import androidx.annotation.Nullable;
import com.jess.arms.http.GlobalHttpHandler;
import com.jess.arms.utils.CharacterHandler;
import com.jess.arms.utils.UrlEncoderUtils;
import com.jess.arms.utils.ZipHelper;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import org.eclipse.jetty.http.HttpHeaderValues;
import timber.log.Timber;

@Singleton
public class RequestInterceptor implements Interceptor {
    @Inject
    @Nullable
    GlobalHttpHandler mHandler;
    @Inject
    FormatPrinter mPrinter;
    @Inject
    RequestInterceptor$Level printLevel;

    public Response intercept(Chain chain) throws IOException {
        Object obj;
        long j;
        long nanoTime;
        ResponseBody body;
        String str;
        List encodedPathSegments;
        String headers;
        int code;
        boolean isSuccessful;
        String message;
        String httpUrl;
        GlobalHttpHandler globalHttpHandler;
        Chain chain2 = chain;
        Request request = chain.request();
        RequestInterceptor$Level requestInterceptor$Level = this.printLevel;
        boolean z = true;
        int i = 0;
        if (requestInterceptor$Level != RequestInterceptor$Level.ALL) {
            if (requestInterceptor$Level == RequestInterceptor$Level.NONE || requestInterceptor$Level != RequestInterceptor$Level.REQUEST) {
                obj = null;
                if (obj != null) {
                    if (request.body() == null && isParseable(request.body().contentType())) {
                        r1.mPrinter.printJsonRequest(request, parseParams(request));
                    } else {
                        r1.mPrinter.printFileRequest(request);
                    }
                }
                requestInterceptor$Level = r1.printLevel;
                if (requestInterceptor$Level != RequestInterceptor$Level.ALL) {
                    if (requestInterceptor$Level != RequestInterceptor$Level.NONE || requestInterceptor$Level != RequestInterceptor$Level.RESPONSE) {
                        z = false;
                    }
                }
                j = 0;
                nanoTime = z ? System.nanoTime() : 0;
                i = chain2.proceed(request);
                if (z) {
                    j = System.nanoTime();
                }
                body = i.body();
                str = null;
                if (body != null && isParseable(body.contentType())) {
                    str = printResult(request, i, z);
                }
                if (z) {
                    encodedPathSegments = request.url().encodedPathSegments();
                    headers = i.headers().toString();
                    code = i.code();
                    isSuccessful = i.isSuccessful();
                    message = i.message();
                    httpUrl = i.request().url().toString();
                    if (body == null && isParseable(body.contentType())) {
                        r1.mPrinter.printJsonResponse(TimeUnit.NANOSECONDS.toMillis(j - nanoTime), isSuccessful, code, headers, body.contentType(), str, encodedPathSegments, message, httpUrl);
                    } else {
                        r1.mPrinter.printFileResponse(TimeUnit.NANOSECONDS.toMillis(j - nanoTime), isSuccessful, code, headers, encodedPathSegments, message, httpUrl);
                    }
                }
                globalHttpHandler = r1.mHandler;
                if (globalHttpHandler == null) {
                    return globalHttpHandler.onHttpResultResponse(str, chain2, i);
                }
                return i;
            }
        }
        obj = 1;
        if (obj != null) {
            if (request.body() == null) {
            }
            r1.mPrinter.printFileRequest(request);
        }
        requestInterceptor$Level = r1.printLevel;
        if (requestInterceptor$Level != RequestInterceptor$Level.ALL) {
            if (requestInterceptor$Level != RequestInterceptor$Level.NONE) {
            }
            z = false;
        }
        j = 0;
        if (z) {
        }
        try {
            i = chain2.proceed(request);
            if (z) {
                j = System.nanoTime();
            }
            body = i.body();
            str = null;
            str = printResult(request, i, z);
            if (z) {
                encodedPathSegments = request.url().encodedPathSegments();
                headers = i.headers().toString();
                code = i.code();
                isSuccessful = i.isSuccessful();
                message = i.message();
                httpUrl = i.request().url().toString();
                if (body == null) {
                }
                r1.mPrinter.printFileResponse(TimeUnit.NANOSECONDS.toMillis(j - nanoTime), isSuccessful, code, headers, encodedPathSegments, message, httpUrl);
            }
            globalHttpHandler = r1.mHandler;
            if (globalHttpHandler == null) {
                return i;
            }
            return globalHttpHandler.onHttpResultResponse(str, chain2, i);
        } catch (Exception e) {
            Exception exception = e;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Http Error: ");
            stringBuilder.append(exception);
            Timber.w(stringBuilder.toString(), new Object[i]);
            throw exception;
        }
    }

    @Nullable
    private String printResult(Request request, Response response, boolean z) throws IOException {
        try {
            request = response.newBuilder().build().body();
            z = request.source();
            z.request(Long.MAX_VALUE);
            return parseContent(request, response.headers().get("Content-Encoding"), z.buffer().clone());
        } catch (Request request2) {
            request2.printStackTrace();
            response = new StringBuilder();
            response.append("{\"error\": \"");
            response.append(request2.getMessage());
            response.append("\"}");
            return response.toString();
        }
    }

    public static String parseResponseBody(Response response) {
        try {
            ResponseBody body = response.newBuilder().build().body();
            BufferedSource source = body.source();
            source.request(Long.MAX_VALUE);
            return parseContent(body, response.headers().get("Content-Encoding"), source.buffer().clone());
        } catch (Response response2) {
            response2.printStackTrace();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("{\"error\": \"");
            stringBuilder.append(response2.getMessage());
            stringBuilder.append("\"}");
            return stringBuilder.toString();
        }
    }

    private static String parseContent(ResponseBody responseBody, String str, Buffer buffer) {
        Charset forName = Charset.forName("UTF-8");
        responseBody = responseBody.contentType();
        if (responseBody != null) {
            forName = responseBody.charset(forName);
        }
        if (str != null && str.equalsIgnoreCase(HttpHeaderValues.GZIP) != null) {
            return ZipHelper.decompressForGzip(buffer.readByteArray(), convertCharset(forName));
        }
        if (str == null || str.equalsIgnoreCase("zlib") == null) {
            return buffer.readString(forName);
        }
        return ZipHelper.decompressToStringForZlib(buffer.readByteArray(), convertCharset(forName));
    }

    public static String parseParams(Request request) throws UnsupportedEncodingException {
        try {
            request = request.newBuilder().build().body();
            if (request == null) {
                return "";
            }
            Object buffer = new Buffer();
            request.writeTo(buffer);
            Charset forName = Charset.forName("UTF-8");
            request = request.contentType();
            if (request != null) {
                forName = request.charset(forName);
            }
            request = buffer.readString(forName);
            if (UrlEncoderUtils.hasUrlEncoded(request)) {
                request = URLDecoder.decode(request, convertCharset(forName));
            }
            return CharacterHandler.jsonFormat(request);
        } catch (Request request2) {
            request2.printStackTrace();
            return "error";
        }
    }

    public static String parseParamsToStr(Request request) throws UnsupportedEncodingException {
        try {
            request = request.newBuilder().build().body();
            if (request == null) {
                return "";
            }
            Object buffer = new Buffer();
            request.writeTo(buffer);
            Charset forName = Charset.forName("UTF-8");
            request = request.contentType();
            if (request != null) {
                forName = request.charset(forName);
            }
            request = buffer.readString(forName);
            if (UrlEncoderUtils.hasUrlEncoded(request)) {
                request = URLDecoder.decode(request, convertCharset(forName));
            }
            return CharacterHandler.jsonFormat(request);
        } catch (Request request2) {
            request2.printStackTrace();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("{\"error\": \"");
            stringBuilder.append(request2.getMessage());
            stringBuilder.append("\"}");
            return stringBuilder.toString();
        }
    }

    public static boolean isParseable(MediaType mediaType) {
        if (mediaType == null) {
            return false;
        }
        if (mediaType.type() == null) {
            return false;
        }
        if (isText(mediaType) || isPlain(mediaType) || isJson(mediaType) || isForm(mediaType) || isHtml(mediaType) || isXml(mediaType) != null) {
            return true;
        }
        return false;
    }

    public static boolean isText(MediaType mediaType) {
        if (mediaType != null) {
            if (mediaType.type() != null) {
                return mediaType.type().equals("text");
            }
        }
        return null;
    }

    public static boolean isPlain(MediaType mediaType) {
        if (mediaType != null) {
            if (mediaType.subtype() != null) {
                return mediaType.subtype().toLowerCase().contains("plain");
            }
        }
        return null;
    }

    public static boolean isJson(MediaType mediaType) {
        if (mediaType != null) {
            if (mediaType.subtype() != null) {
                return mediaType.subtype().toLowerCase().contains("json");
            }
        }
        return null;
    }

    public static boolean isXml(MediaType mediaType) {
        if (mediaType != null) {
            if (mediaType.subtype() != null) {
                return mediaType.subtype().toLowerCase().contains("xml");
            }
        }
        return null;
    }

    public static boolean isHtml(MediaType mediaType) {
        if (mediaType != null) {
            if (mediaType.subtype() != null) {
                return mediaType.subtype().toLowerCase().contains(PayResultp.HTML);
            }
        }
        return null;
    }

    public static boolean isForm(MediaType mediaType) {
        if (mediaType != null) {
            if (mediaType.subtype() != null) {
                return mediaType.subtype().toLowerCase().contains("x-www-form-urlencoded");
            }
        }
        return null;
    }

    public static String convertCharset(Charset charset) {
        charset = charset.toString();
        int indexOf = charset.indexOf("[");
        if (indexOf == -1) {
            return charset;
        }
        return charset.substring(indexOf + 1, charset.length() - 1);
    }
}
