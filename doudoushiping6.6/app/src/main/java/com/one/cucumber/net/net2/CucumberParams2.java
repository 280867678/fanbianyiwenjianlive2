package com.one.cucumber.net.net2;

import com.amazonaws.services.p092s3.internal.Constants;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.net.CucumberParamsBuilder;
import com.success.wtsecret.base.C11993a;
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
public class CucumberParams2<T> extends RequestParams {
    private String server;
    private String url;

    public void cancel() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public CucumberParams2(java.lang.String r4, java.lang.String r5) {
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
            java.lang.String r0 = com.one.cucumber.utils.C10680c.m36272p(r0)
            r3.<init>(r0)
            r3.server = r4
            r3.url = r5
            r4 = 8000(0x1f40, float:1.121E-41)
            r3.setConnectTimeout(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.net.net2.CucumberParams2.<init>(java.lang.String, java.lang.String):void");
    }

    public String getServer() {
        return this.server;
    }

    public String getUrl() {
        return this.url;
    }

    public Callback.Cancelable post(CucumberCallback2<T> cucumberCallback2) {
        addHeaderSign(this, "POST");
        return C21620x.http().post(this, cucumberCallback2);
    }

    public Callback.Cancelable get(CucumberCallback2<T> cucumberCallback2) {
        addHeaderSign(this, "GET");
        return C21620x.http().get(this, cucumberCallback2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        if (r8.equals(com.one.cucumber.constants.C8911g.f29075k) != false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void addHeaderSign(com.one.cucumber.net.net2.CucumberParams2<T> r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.net.net2.CucumberParams2.addHeaderSign(com.one.cucumber.net.net2.CucumberParams2, java.lang.String):void");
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
