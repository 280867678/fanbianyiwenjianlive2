package com.tencent.p387mm.opensdk.diffdev.p390a;

import android.os.AsyncTask;
import android.util.Log;
import com.blankj.utilcode.p116a.C3550e;
import com.tencent.p387mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p387mm.opensdk.diffdev.OAuthListener;
import org.json.JSONObject;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.f */
/* loaded from: classes5.dex */
final class AsyncTaskC13050f extends AsyncTask<Void, Void, C13051a> {

    /* renamed from: aj */
    private OAuthListener f45654aj;

    /* renamed from: am */
    private String f45655am;

    /* renamed from: as */
    private int f45656as;
    private String url;

    /* renamed from: com.tencent.mm.opensdk.diffdev.a.f$a */
    /* loaded from: classes5.dex */
    static class C13051a {

        /* renamed from: al */
        public OAuthErrCode f45657al;

        /* renamed from: at */
        public String f45658at;

        /* renamed from: au */
        public int f45659au;

        C13051a() {
        }

        /* renamed from: d */
        public static C13051a m27378d(byte[] bArr) {
            OAuthErrCode oAuthErrCode;
            String format;
            OAuthErrCode oAuthErrCode2;
            C13051a aVar = new C13051a();
            if (bArr == null || bArr.length == 0) {
                Log.e("MicroMsg.SDK.NoopingResult", "parse fail, buf is null");
                oAuthErrCode = OAuthErrCode.WechatAuth_Err_NetworkErr;
            } else {
                try {
                } catch (Exception e) {
                    format = String.format("parse fail, build String fail, ex = %s", e.getMessage());
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr, "utf-8"));
                    aVar.f45659au = jSONObject.getInt("wx_errcode");
                    Log.d("MicroMsg.SDK.NoopingResult", String.format("nooping uuidStatusCode = %d", Integer.valueOf(aVar.f45659au)));
                    int i = aVar.f45659au;
                    if (i == 408) {
                        oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_OK;
                    } else if (i != 500) {
                        switch (i) {
                            case 402:
                                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_Timeout;
                                break;
                            case 403:
                                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_Cancel;
                                break;
                            case 404:
                                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_OK;
                                break;
                            case 405:
                                aVar.f45657al = OAuthErrCode.WechatAuth_Err_OK;
                                aVar.f45658at = jSONObject.getString("wx_code");
                                break;
                            default:
                                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_NormalErr;
                                break;
                        }
                        return aVar;
                    } else {
                        oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_NormalErr;
                    }
                    aVar.f45657al = oAuthErrCode2;
                    return aVar;
                } catch (Exception e2) {
                    format = String.format("parse json fail, ex = %s", e2.getMessage());
                    Log.e("MicroMsg.SDK.NoopingResult", format);
                    oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
                    aVar.f45657al = oAuthErrCode;
                    return aVar;
                }
            }
            aVar.f45657al = oAuthErrCode;
            return aVar;
        }
    }

    public AsyncTaskC13050f(String str, OAuthListener oAuthListener) {
        this.f45655am = str;
        this.f45654aj = oAuthListener;
        this.url = String.format("https://long.open.weixin.qq.com/connect/l/qrconnect?f=json&uuid=%s", str);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ C13051a doInBackground(Void[] voidArr) {
        C13051a aVar;
        OAuthErrCode oAuthErrCode;
        String str;
        String str2 = this.f45655am;
        if (str2 == null || str2.length() == 0) {
            Log.e("MicroMsg.SDK.NoopingTask", "run fail, uuid is null");
            aVar = new C13051a();
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
        } else {
            while (!isCancelled()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.url);
                if (this.f45656as == 0) {
                    str = "";
                } else {
                    str = "&last=" + this.f45656as;
                }
                sb.append(str);
                String sb2 = sb.toString();
                long currentTimeMillis = System.currentTimeMillis();
                byte[] b = C13049e.m27379b(sb2, C3550e.f10643c);
                long currentTimeMillis2 = System.currentTimeMillis();
                C13051a d = C13051a.m27378d(b);
                Log.d("MicroMsg.SDK.NoopingTask", String.format("nooping, url = %s, errCode = %s, uuidStatusCode = %d, time consumed = %d(ms)", sb2, d.f45657al.toString(), Integer.valueOf(d.f45659au), Long.valueOf(currentTimeMillis2 - currentTimeMillis)));
                if (d.f45657al == OAuthErrCode.WechatAuth_Err_OK) {
                    this.f45656as = d.f45659au;
                    if (d.f45659au == EnumC13052g.UUID_SCANED.getCode()) {
                        this.f45654aj.onQrcodeScanned();
                    } else if (d.f45659au != EnumC13052g.UUID_KEEP_CONNECT.getCode() && d.f45659au == EnumC13052g.UUID_CONFIRM.getCode()) {
                        if (d.f45658at == null || d.f45658at.length() == 0) {
                            Log.e("MicroMsg.SDK.NoopingTask", "nooping fail, confirm with an empty code!!!");
                            d.f45657al = OAuthErrCode.WechatAuth_Err_NormalErr;
                        }
                        return d;
                    }
                } else {
                    Log.e("MicroMsg.SDK.NoopingTask", String.format("nooping fail, errCode = %s, uuidStatusCode = %d", d.f45657al.toString(), Integer.valueOf(d.f45659au)));
                    return d;
                }
            }
            Log.i("MicroMsg.SDK.NoopingTask", "IDiffDevOAuth.stopAuth / detach invoked");
            aVar = new C13051a();
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_Auth_Stopped;
        }
        aVar.f45657al = oAuthErrCode;
        return aVar;
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(C13051a aVar) {
        C13051a aVar2 = aVar;
        this.f45654aj.onAuthFinish(aVar2.f45657al, aVar2.f45658at);
    }
}
