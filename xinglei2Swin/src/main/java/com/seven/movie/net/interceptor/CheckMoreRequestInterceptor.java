package com.seven.movie.net.interceptor;

import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.http.log.RequestInterceptor;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.net.global.CryptoHelper;
import com.seven.movie.net.global.FilterContextHolder;
import com.seven.movie.net.global.entity.BodyReq;
import com.seven.movie.net.global.entity.HRequestHeader;
import com.seven.movie.net.mob.PhoneInfoManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Request$Builder;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

public class CheckMoreRequestInterceptor implements Interceptor {
    private Chain mChain;

    @NotNull
    public Response intercept(@NotNull Chain chain) throws IOException {
        this.mChain = chain;
        return controlResponse(chain.proceed(chain.request()));
    }

    private okhttp3.Response controlResponse(okhttp3.Response r6) {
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
        r5 = this;
        r0 = r5.decryptResponseBody(r6);	 Catch:{ Exception -> 0x002d }
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        return r6;
    L_0x0007:
        r1 = r0.getCode();
        r2 = com.common.use.util.StringUtils.isEmpty(r1);
        if (r2 == 0) goto L_0x0012;
    L_0x0011:
        return r6;
    L_0x0012:
        r2 = -1;
        r3 = r1.hashCode();
        r4 = 1479585; // 0x1693a1 float:2.07334E-39 double:7.31012E-318;
        if (r3 == r4) goto L_0x001d;
    L_0x001c:
        goto L_0x0026;
    L_0x001d:
        r3 = "0210";
        r1 = r1.equals(r3);
        if (r1 == 0) goto L_0x0026;
    L_0x0025:
        r2 = 0;
    L_0x0026:
        if (r2 == 0) goto L_0x0029;
    L_0x0028:
        return r6;
    L_0x0029:
        r6 = r5.requestReload(r0, r6);
    L_0x002d:
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.interceptor.CheckMoreRequestInterceptor.controlResponse(okhttp3.Response):okhttp3.Response");
    }

    private com.seven.movie.commonservice.api.BaseRep decryptResponseBody(okhttp3.Response r5) throws java.lang.Exception {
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
        r0 = com.jess.arms.http.log.RequestInterceptor.parseResponseBody(r5);	 Catch:{ Exception -> 0x005e }
        r1 = com.common.use.util.StringUtils.isEmpty(r0);	 Catch:{ Exception -> 0x005e }
        r2 = 0;	 Catch:{ Exception -> 0x005e }
        if (r1 == 0) goto L_0x000c;	 Catch:{ Exception -> 0x005e }
    L_0x000b:
        return r2;	 Catch:{ Exception -> 0x005e }
    L_0x000c:
        r1 = 0;	 Catch:{ Exception -> 0x005e }
        r3 = com.seven.movie.net.global.entity.HRequestHeader.REP_X_SERVER_ENCRPT;	 Catch:{ Exception -> 0x005e }
        r3 = r5.header(r3);	 Catch:{ Exception -> 0x005e }
        if (r3 == 0) goto L_0x0023;	 Catch:{ Exception -> 0x005e }
    L_0x0015:
        r1 = com.seven.movie.net.global.entity.HRequestHeader.REP_X_SERVER_ENCRPT;	 Catch:{ Exception -> 0x005e }
        r1 = r5.header(r1);	 Catch:{ Exception -> 0x005e }
        r1 = java.lang.Integer.valueOf(r1);	 Catch:{ Exception -> 0x005e }
        r1 = r1.intValue();	 Catch:{ Exception -> 0x005e }
    L_0x0023:
        r3 = 1;	 Catch:{ Exception -> 0x005e }
        if (r1 != r3) goto L_0x0055;	 Catch:{ Exception -> 0x005e }
    L_0x0026:
        r1 = com.seven.movie.net.global.entity.BodyEncrypt.class;	 Catch:{ Exception -> 0x005e }
        r0 = com.common.use.util.GsonUtils.fromJson(r0, r1);	 Catch:{ Exception -> 0x005e }
        r0 = (com.seven.movie.net.global.entity.BodyEncrypt) r0;	 Catch:{ Exception -> 0x005e }
        if (r0 != 0) goto L_0x0031;	 Catch:{ Exception -> 0x005e }
    L_0x0030:
        return r2;	 Catch:{ Exception -> 0x005e }
    L_0x0031:
        r0 = r0.getData();	 Catch:{ Exception -> 0x005e }
        r1 = com.common.use.util.StringUtils.isEmpty(r0);	 Catch:{ Exception -> 0x005e }
        if (r1 == 0) goto L_0x003c;	 Catch:{ Exception -> 0x005e }
    L_0x003b:
        return r2;	 Catch:{ Exception -> 0x005e }
    L_0x003c:
        r1 = new com.seven.movie.net.global.CryptoHelper;	 Catch:{ Exception -> 0x005e }
        r1.<init>();	 Catch:{ Exception -> 0x005e }
        r5 = r5.request();	 Catch:{ Exception -> 0x005e }
        r5 = r5.url();	 Catch:{ Exception -> 0x005e }
        r5 = r5.toString();	 Catch:{ Exception -> 0x005e }
        r5 = com.seven.movie.net.global.FilterContextHolder.getUrl(r5);	 Catch:{ Exception -> 0x005e }
        r0 = r1.decryptBody(r0, r5);	 Catch:{ Exception -> 0x005e }
    L_0x0055:
        r5 = com.seven.movie.commonservice.api.BaseRep.class;	 Catch:{ Exception -> 0x005e }
        r5 = com.common.use.util.GsonUtils.fromJson(r0, r5);	 Catch:{ Exception -> 0x005e }
        r5 = (com.seven.movie.commonservice.api.BaseRep) r5;	 Catch:{ Exception -> 0x005e }
        return r5;
    L_0x005e:
        r5 = new java.lang.Exception;
        r5.<init>();
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.net.interceptor.CheckMoreRequestInterceptor.decryptResponseBody(okhttp3.Response):com.seven.movie.commonservice.api.BaseRep");
    }

    private Response requestReload(BaseRep baseRep, Response response) {
        try {
            baseRep = baseRep.getData();
            if (baseRep == null) {
                baseRep = response.request();
            } else {
                String str = (String) baseRep;
                Request request = response.request();
                String httpUrl = request.url().toString();
                BodyReq bodyReq = (BodyReq) GsonUtils.fromJson(RequestInterceptor.parseParamsToStr(request), BodyReq.class);
                String url = FilterContextHolder.getUrl(httpUrl);
                Object decryptBody = new CryptoHelper().decryptBody(bodyReq.getData(), url);
                if (StringUtils.isNotEmpty(decryptBody)) {
                    BasePageReq basePageReq = (BasePageReq) GsonUtils.fromJson(decryptBody, BasePageReq.class);
                    basePageReq.setAsyncId(str);
                    baseRep = this.mChain.request().newBuilder();
                    bodyRequest(httpUrl, GsonUtils.toJson(basePageReq, false), baseRep, request, url);
                    baseRep = baseRep.build();
                } else {
                    baseRep = response.request();
                }
            }
            Thread.sleep(1000);
            return controlResponse(this.mChain.proceed(baseRep));
        } catch (BaseRep baseRep2) {
            baseRep2.printStackTrace();
            return response;
        }
    }

    private void bodyRequest(String str, String str2, Request$Builder request$Builder, Request request, String str3) {
        CryptoHelper cryptoHelper = new CryptoHelper();
        str2 = cryptoHelper.cryptoBody(str2, str3);
        str3 = cryptoHelper.cryptoAESKey(str3);
        request$Builder.addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_IDENTITY, PhoneInfoManager.getInstance().mobIdentity(str)).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_TIMESTAMP, String.valueOf(SessionManager.getDefault().getDiffServerTime())).addHeader(HRequestHeader.REQ_HEADER_X_CLIENT_SIGN, cryptoHelper.signImplData(str, str2)).addHeader(HRequestHeader.REQ_HEADER_X_AUTH_TOKEN, SessionManager.getDefault().getSessionToken().getAccessToken());
        str = new BodyReq();
        str.setKey(str3);
        str.setData(str2);
        request$Builder.method(request.method(), RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), GsonUtils.toJson(str)));
    }
}
