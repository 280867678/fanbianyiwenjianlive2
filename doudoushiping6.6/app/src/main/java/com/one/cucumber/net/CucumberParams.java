package com.one.cucumber.net;

import com.amazonaws.services.p092s3.internal.Constants;
import com.one.cucumber.constants.C8911g;
import com.success.wtsecret.base.C11993a;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.xutils.C21620x;
import org.xutils.common.Callback;
import org.xutils.http.RequestParams;
import org.xutils.http.annotation.HttpRequest;

@HttpRequest(builder = CucumberParamsBuilder.class, host = "http://192.168.0.127:9000/", path = "xxx")
/* loaded from: classes4.dex */
public class CucumberParams extends RequestParams {
    private String server;
    private String url;

    public void cancel() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CucumberParams(java.lang.String r3, java.lang.String r4, boolean r5) {
        /*
            r2 = this;
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r0 = "/"
            r5.append(r0)
            boolean r1 = com.one.cucumber.constants.C8915i.f29131a
            if (r1 == 0) goto L13
            r0 = r4
            goto L26
        L13:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r1.toString()
            java.lang.String r0 = com.one.cucumber.utils.C10680c.m36282k(r0)
        L26:
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r2.<init>(r5)
            r2.server = r3
            r2.url = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.net.CucumberParams.<init>(java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CucumberParams(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r1 = "/"
            r0.append(r1)
            boolean r2 = com.one.cucumber.constants.C8915i.f29131a
            if (r2 == 0) goto L13
            r1 = r5
            goto L26
        L13:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r5)
            java.lang.String r1 = r2.toString()
            java.lang.String r1 = com.one.cucumber.utils.C10680c.m36282k(r1)
        L26:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            r3.server = r4
            r3.url = r5
            r4 = 8000(0x1f40, float:1.121E-41)
            r3.setConnectTimeout(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.net.CucumberParams.<init>(java.lang.String, java.lang.String):void");
    }

    public CucumberParams(String str) {
        super(str + "/");
        this.server = str;
        this.url = "";
        setConnectTimeout(8000);
    }

    public String getServer() {
        return this.server;
    }

    public String getUrl() {
        return this.url;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CucumberParams(java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r1 = "/"
            r0.append(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r5)
            java.lang.String r1 = r2.toString()
            java.lang.String r1 = com.one.cucumber.utils.C10680c.m36282k(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            r3.server = r4
            r3.url = r5
            int r6 = r6 * 1000
            r3.setConnectTimeout(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.net.CucumberParams.<init>(java.lang.String, java.lang.String, int):void");
    }

    public Callback.Cancelable post(CucumberCallback cucumberCallback) {
        addHeaderSign(this, "POST");
        return C21620x.http().post(this, cucumberCallback.oriUrl("请求接口：" + this.server + this.url + " 请求方法: POST"));
    }

    public Callback.Cancelable post(CucumberCallbackNoEny cucumberCallbackNoEny) {
        addHeaderSign(this, "POST");
        return C21620x.http().post(this, cucumberCallbackNoEny);
    }

    public Callback.Cancelable post(UploadCallbackNoEny uploadCallbackNoEny) {
        addHeaderSign(this, "POST");
        return C21620x.http().post(this, uploadCallbackNoEny);
    }

    public <T extends Serializable> String postSync(UploadCallbackNoEny<T> uploadCallbackNoEny) {
        addHeaderSign(this, "POST");
        try {
            return (String) C21620x.http().postSync(this, uploadCallbackNoEny);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public Callback.Cancelable get(CucumberCallback cucumberCallback) {
        addHeaderSign(this, "GET");
        return C21620x.http().get(this, cucumberCallback.oriUrl("请求接口：" + this.server + this.url + " 请求方法: GET"));
    }

    public Callback.Cancelable get(CucumberCallbackNoEny cucumberCallbackNoEny) {
        addHeaderSign(this, "GET");
        return C21620x.http().get(this, cucumberCallbackNoEny);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        if (r8.equals(com.one.cucumber.constants.C8911g.f29075k) != false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addHeaderSign(com.one.cucumber.net.CucumberParams r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.net.CucumberParams.addHeaderSign(com.one.cucumber.net.CucumberParams, java.lang.String):void");
    }

    public String getSignature(String str) {
        Mac mac;
        try {
            mac = Mac.getInstance(Constants.f8359l);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            mac = null;
        }
        try {
            mac.init(new SecretKeySpec(C8911g.f29013W.getBytes(StandardCharsets.UTF_8), mac.getAlgorithm()));
        } catch (InvalidKeyException e2) {
            e2.printStackTrace();
        }
        return C11993a.m31848b(mac.doFinal(str.getBytes(StandardCharsets.UTF_8)), 0);
    }
}
