package com.tencent.p409mm.opensdk.diffdev.p411a;

import android.os.AsyncTask;
import com.tencent.p409mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p409mm.opensdk.diffdev.OAuthListener;
import com.tencent.p409mm.opensdk.utils.Log;
import org.json.JSONObject;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.f */
/* loaded from: classes.dex */
final class AsyncTaskC4171f extends AsyncTask<Void, Void, C4172a> {

    /* renamed from: l */
    private OAuthListener f18810l;

    /* renamed from: o */
    private String f18811o;

    /* renamed from: u */
    private int f18812u;
    private String url;

    /* renamed from: com.tencent.mm.opensdk.diffdev.a.f$a */
    /* loaded from: classes.dex */
    static class C4172a {

        /* renamed from: n */
        public OAuthErrCode f18813n;

        /* renamed from: v */
        public String f18814v;

        /* renamed from: w */
        public int f18815w;

        C4172a() {
        }

        /* renamed from: b */
        public static C4172a m5676b(byte[] bArr) {
            OAuthErrCode oAuthErrCode;
            String str;
            String str2;
            Object[] objArr;
            OAuthErrCode oAuthErrCode2;
            C4172a aVar = new C4172a();
            if (bArr == null || bArr.length == 0) {
                Log.m5669e("MicroMsg.SDK.NoopingResult", "parse fail, buf is null");
                oAuthErrCode = OAuthErrCode.WechatAuth_Err_NetworkErr;
            } else {
                try {
                } catch (Exception e) {
                    str = "MicroMsg.SDK.NoopingResult";
                    str2 = "parse fail, build String fail, ex = %s";
                    objArr = new Object[]{e.getMessage()};
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr, "utf-8"));
                    aVar.f18815w = jSONObject.getInt("wx_errcode");
                    Log.m5670d("MicroMsg.SDK.NoopingResult", String.format("nooping uuidStatusCode = %d", Integer.valueOf(aVar.f18815w)));
                    int i = aVar.f18815w;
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
                                aVar.f18813n = OAuthErrCode.WechatAuth_Err_OK;
                                aVar.f18814v = jSONObject.getString("wx_code");
                                break;
                            default:
                                oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_NormalErr;
                                break;
                        }
                        return aVar;
                    } else {
                        oAuthErrCode2 = OAuthErrCode.WechatAuth_Err_NormalErr;
                    }
                    aVar.f18813n = oAuthErrCode2;
                    return aVar;
                } catch (Exception e2) {
                    str = "MicroMsg.SDK.NoopingResult";
                    str2 = "parse json fail, ex = %s";
                    objArr = new Object[]{e2.getMessage()};
                    Log.m5669e(str, String.format(str2, objArr));
                    oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
                    aVar.f18813n = oAuthErrCode;
                    return aVar;
                }
            }
            aVar.f18813n = oAuthErrCode;
            return aVar;
        }
    }

    public AsyncTaskC4171f(String str, OAuthListener oAuthListener) {
        this.f18811o = str;
        this.f18810l = oAuthListener;
        this.url = String.format("https://long.open.weixin.qq.com/connect/l/qrconnect?f=json&uuid=%s", str);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ C4172a doInBackground(Void[] voidArr) {
        C4172a aVar;
        OAuthErrCode oAuthErrCode;
        String str;
        String str2 = this.f18811o;
        if (str2 == null || str2.length() == 0) {
            Log.m5669e("MicroMsg.SDK.NoopingTask", "run fail, uuid is null");
            aVar = new C4172a();
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
        } else {
            while (!isCancelled()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.url);
                if (this.f18812u == 0) {
                    str = "";
                } else {
                    str = "&last=" + this.f18812u;
                }
                sb.append(str);
                String sb2 = sb.toString();
                long currentTimeMillis = System.currentTimeMillis();
                byte[] a = C4170e.m5677a(sb2);
                long currentTimeMillis2 = System.currentTimeMillis();
                C4172a b = C4172a.m5676b(a);
                Log.m5670d("MicroMsg.SDK.NoopingTask", String.format("nooping, url = %s, errCode = %s, uuidStatusCode = %d, time consumed = %d(ms)", sb2, b.f18813n.toString(), Integer.valueOf(b.f18815w), Long.valueOf(currentTimeMillis2 - currentTimeMillis)));
                if (b.f18813n == OAuthErrCode.WechatAuth_Err_OK) {
                    this.f18812u = b.f18815w;
                    if (b.f18815w == EnumC4173g.UUID_SCANED.getCode()) {
                        this.f18810l.onQrcodeScanned();
                    } else if (b.f18815w != EnumC4173g.UUID_KEEP_CONNECT.getCode() && b.f18815w == EnumC4173g.UUID_CONFIRM.getCode()) {
                        if (b.f18814v == null || b.f18814v.length() == 0) {
                            Log.m5669e("MicroMsg.SDK.NoopingTask", "nooping fail, confirm with an empty code!!!");
                            b.f18813n = OAuthErrCode.WechatAuth_Err_NormalErr;
                        }
                        return b;
                    }
                } else {
                    Log.m5669e("MicroMsg.SDK.NoopingTask", String.format("nooping fail, errCode = %s, uuidStatusCode = %d", b.f18813n.toString(), Integer.valueOf(b.f18815w)));
                    return b;
                }
            }
            Log.m5668i("MicroMsg.SDK.NoopingTask", "IDiffDevOAuth.stopAuth / detach invoked");
            aVar = new C4172a();
            oAuthErrCode = OAuthErrCode.WechatAuth_Err_Auth_Stopped;
        }
        aVar.f18813n = oAuthErrCode;
        return aVar;
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(C4172a aVar) {
        C4172a aVar2 = aVar;
        this.f18810l.onAuthFinish(aVar2.f18813n, aVar2.f18814v);
    }
}
