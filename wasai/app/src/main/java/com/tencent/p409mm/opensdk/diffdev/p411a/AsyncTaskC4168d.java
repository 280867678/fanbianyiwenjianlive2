package com.tencent.p409mm.opensdk.diffdev.p411a;

import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import com.tencent.p409mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p409mm.opensdk.diffdev.OAuthListener;
import com.tencent.p409mm.opensdk.utils.Log;
import org.json.JSONObject;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.d */
/* loaded from: classes.dex */
public final class AsyncTaskC4168d extends AsyncTask<Void, Void, C4169a> {

    /* renamed from: h */
    private static final String f18797h = Environment.getExternalStorageDirectory().getAbsolutePath() + "/tencent/MicroMsg/oauth_qrcode.png";

    /* renamed from: i */
    private static String f18798i;
    private String appId;

    /* renamed from: j */
    private String f18799j;

    /* renamed from: k */
    private String f18800k;

    /* renamed from: l */
    private OAuthListener f18801l;

    /* renamed from: m */
    private AsyncTaskC4171f f18802m;
    private String scope;
    private String signature;

    /* renamed from: com.tencent.mm.opensdk.diffdev.a.d$a */
    /* loaded from: classes.dex */
    static class C4169a {

        /* renamed from: n */
        public OAuthErrCode f18803n;

        /* renamed from: o */
        public String f18804o;

        /* renamed from: p */
        public String f18805p;

        /* renamed from: q */
        public String f18806q;

        /* renamed from: r */
        public int f18807r;

        /* renamed from: s */
        public String f18808s;

        /* renamed from: t */
        public byte[] f18809t;

        private C4169a() {
        }

        /* renamed from: a */
        public static C4169a m5678a(byte[] bArr) {
            OAuthErrCode oAuthErrCode;
            String str;
            String str2;
            Object[] objArr;
            C4169a aVar = new C4169a();
            if (bArr == null || bArr.length == 0) {
                Log.m5669e("MicroMsg.SDK.GetQRCodeResult", "parse fail, buf is null");
                oAuthErrCode = OAuthErrCode.WechatAuth_Err_NetworkErr;
            } else {
                try {
                } catch (Exception e) {
                    str = "MicroMsg.SDK.GetQRCodeResult";
                    str2 = "parse fail, build String fail, ex = %s";
                    objArr = new Object[]{e.getMessage()};
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr, "utf-8"));
                    int i = jSONObject.getInt("errcode");
                    if (i != 0) {
                        Log.m5669e("MicroMsg.SDK.GetQRCodeResult", String.format("resp errcode = %d", Integer.valueOf(i)));
                        aVar.f18803n = OAuthErrCode.WechatAuth_Err_NormalErr;
                        aVar.f18807r = i;
                        aVar.f18808s = jSONObject.optString("errmsg");
                        return aVar;
                    }
                    String string = jSONObject.getJSONObject("qrcode").getString("qrcodebase64");
                    if (!(string == null || string.length() == 0)) {
                        byte[] decode = Base64.decode(string, 0);
                        if (!(decode == null || decode.length == 0)) {
                            aVar.f18803n = OAuthErrCode.WechatAuth_Err_OK;
                            aVar.f18809t = decode;
                            aVar.f18804o = jSONObject.getString("uuid");
                            aVar.f18805p = jSONObject.getString("appname");
                            Log.m5670d("MicroMsg.SDK.GetQRCodeResult", String.format("parse succ, save in memory, uuid = %s, appname = %s, imgBufLength = %d", aVar.f18804o, aVar.f18805p, Integer.valueOf(aVar.f18809t.length)));
                            return aVar;
                        }
                        Log.m5669e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBuf is null");
                        aVar.f18803n = OAuthErrCode.WechatAuth_Err_JsonDecodeErr;
                        return aVar;
                    }
                    Log.m5669e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBase64 is null");
                    aVar.f18803n = OAuthErrCode.WechatAuth_Err_JsonDecodeErr;
                    return aVar;
                } catch (Exception e2) {
                    str = "MicroMsg.SDK.GetQRCodeResult";
                    str2 = "parse json fail, ex = %s";
                    objArr = new Object[]{e2.getMessage()};
                    Log.m5669e(str, String.format(str2, objArr));
                    oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
                    aVar.f18803n = oAuthErrCode;
                    return aVar;
                }
            }
            aVar.f18803n = oAuthErrCode;
            return aVar;
        }
    }

    static {
        f18798i = null;
        f18798i = "https://open.weixin.qq.com/connect/sdk/qrconnect?appid=%s&noncestr=%s&timestamp=%s&scope=%s&signature=%s";
    }

    public AsyncTaskC4168d(String str, String str2, String str3, String str4, String str5, OAuthListener oAuthListener) {
        this.appId = str;
        this.scope = str2;
        this.f18799j = str3;
        this.f18800k = str4;
        this.signature = str5;
        this.f18801l = oAuthListener;
    }

    /* renamed from: a */
    public final boolean m5679a() {
        Log.m5668i("MicroMsg.SDK.GetQRCodeTask", "cancelTask");
        AsyncTaskC4171f fVar = this.f18802m;
        return fVar == null ? cancel(true) : fVar.cancel(true);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ C4169a doInBackground(Void[] voidArr) {
        Log.m5668i("MicroMsg.SDK.GetQRCodeTask", "external storage available = false");
        String format = String.format(f18798i, this.appId, this.f18799j, this.f18800k, this.scope, this.signature);
        long currentTimeMillis = System.currentTimeMillis();
        byte[] a = C4170e.m5677a(format);
        Log.m5670d("MicroMsg.SDK.GetQRCodeTask", String.format("doInBackground, url = %s, time consumed = %d(ms)", format, Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
        return C4169a.m5678a(a);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(C4169a aVar) {
        C4169a aVar2 = aVar;
        if (aVar2.f18803n == OAuthErrCode.WechatAuth_Err_OK) {
            Log.m5670d("MicroMsg.SDK.GetQRCodeTask", "onPostExecute, get qrcode success");
            this.f18801l.onAuthGotQrcode(aVar2.f18806q, aVar2.f18809t);
            this.f18802m = new AsyncTaskC4171f(aVar2.f18804o, this.f18801l);
            AsyncTaskC4171f fVar = this.f18802m;
            if (Build.VERSION.SDK_INT >= 11) {
                fVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            } else {
                fVar.execute(new Void[0]);
            }
        } else {
            Log.m5669e("MicroMsg.SDK.GetQRCodeTask", String.format("onPostExecute, get qrcode fail, OAuthErrCode = %s", aVar2.f18803n));
            this.f18801l.onAuthFinish(aVar2.f18803n, null);
        }
    }
}
