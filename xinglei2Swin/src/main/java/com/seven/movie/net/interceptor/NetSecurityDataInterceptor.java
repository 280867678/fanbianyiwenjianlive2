package com.seven.movie.net.interceptor;

import com.common.use.util.GsonUtils;
import com.jess.arms.http.log.RequestInterceptor;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.net.global.CryptoHelper;
import com.seven.movie.net.global.entity.BodyReq;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.Response$Builder;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

public class NetSecurityDataInterceptor implements Interceptor {
    @NotNull
    public Response intercept(@NotNull Chain chain) throws IOException {
        Request request = chain.request();
        String parseParamsToStr = RequestInterceptor.parseParamsToStr(request);
        String path = request.url().uri().getPath();
        Request$Builder newBuilder = request.newBuilder();
        CryptoHelper cryptoHelper = new CryptoHelper(SessionManager.getDefault().getDiffServerTime());
        String key = cryptoHelper.getKey();
        parseParamsToStr = cryptoHelper.cryptoBody(parseParamsToStr, key);
        String cryptoAESKey = cryptoHelper.cryptoAESKey(key);
        cryptoHelper.signImplData(path, parseParamsToStr);
        BodyReq bodyReq = new BodyReq();
        bodyReq.setKey(cryptoAESKey);
        bodyReq.setData(parseParamsToStr);
        newBuilder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(bodyReq)));
        chain = chain.proceed(newBuilder.build());
        return convertData(chain, decryptResponseBody(chain, key));
    }

    private Response convertData(Response response, @NotNull String str) {
        return new Response$Builder().code(response.code()).request(response.request()).protocol(response.protocol()).message(response.message()).body(ResponseBody.create(MediaType.parse("application/json;charset=UTF-8"), str)).build();
    }

    private java.lang.String decryptResponseBody(okhttp3.Response r5, java.lang.String r6) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = com.jess.arms.http.log.RequestInterceptor.parseResponseBody(r5);	 Catch:{ Exception -> 0x0046 }
        r1 = com.common.use.util.StringUtils.isEmpty(r0);	 Catch:{ Exception -> 0x0046 }
        r2 = 0;	 Catch:{ Exception -> 0x0046 }
        if (r1 == 0) goto L_0x000c;	 Catch:{ Exception -> 0x0046 }
    L_0x000b:
        return r2;	 Catch:{ Exception -> 0x0046 }
    L_0x000c:
        r1 = 0;	 Catch:{ Exception -> 0x0046 }
        r3 = com.seven.movie.net.global.entity.HRequestHeader.REP_X_SERVER_ENCRPT;	 Catch:{ Exception -> 0x0046 }
        r3 = r5.header(r3);	 Catch:{ Exception -> 0x0046 }
        if (r3 == 0) goto L_0x0023;	 Catch:{ Exception -> 0x0046 }
    L_0x0015:
        r1 = com.seven.movie.net.global.entity.HRequestHeader.REP_X_SERVER_ENCRPT;	 Catch:{ Exception -> 0x0046 }
        r5 = r5.header(r1);	 Catch:{ Exception -> 0x0046 }
        r5 = java.lang.Integer.valueOf(r5);	 Catch:{ Exception -> 0x0046 }
        r1 = r5.intValue();	 Catch:{ Exception -> 0x0046 }
    L_0x0023:
        r5 = 1;	 Catch:{ Exception -> 0x0046 }
        if (r1 != r5) goto L_0x0045;	 Catch:{ Exception -> 0x0046 }
    L_0x0026:
        r5 = com.seven.movie.net.global.entity.BodyEncrypt.class;	 Catch:{ Exception -> 0x0046 }
        r5 = com.common.use.util.GsonUtils.fromJson(r0, r5);	 Catch:{ Exception -> 0x0046 }
        r5 = (com.seven.movie.net.global.entity.BodyEncrypt) r5;	 Catch:{ Exception -> 0x0046 }
        if (r5 != 0) goto L_0x0031;	 Catch:{ Exception -> 0x0046 }
    L_0x0030:
        return r2;	 Catch:{ Exception -> 0x0046 }
    L_0x0031:
        r5 = r5.getData();	 Catch:{ Exception -> 0x0046 }
        r0 = com.common.use.util.StringUtils.isEmpty(r5);	 Catch:{ Exception -> 0x0046 }
        if (r0 == 0) goto L_0x003c;	 Catch:{ Exception -> 0x0046 }
    L_0x003b:
        return r2;	 Catch:{ Exception -> 0x0046 }
    L_0x003c:
        r0 = new com.seven.movie.net.global.CryptoHelper;	 Catch:{ Exception -> 0x0046 }
        r0.<init>();	 Catch:{ Exception -> 0x0046 }
        r0 = r0.decryptBody(r5, r6);	 Catch:{ Exception -> 0x0046 }
    L_0x0045:
        return r0;
    L_0x0046:
        r5 = new java.io.IOException;
        r5.<init>();
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.interceptor.NetSecurityDataInterceptor.decryptResponseBody(okhttp3.Response, java.lang.String):java.lang.String");
    }
}
