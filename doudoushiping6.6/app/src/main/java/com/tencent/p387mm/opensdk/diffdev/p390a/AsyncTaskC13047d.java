package com.tencent.p387mm.opensdk.diffdev.p390a;

import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import android.util.Log;
import com.p117c.p118a.p119a.C3858bk;
import com.tencent.p387mm.opensdk.diffdev.OAuthErrCode;
import com.tencent.p387mm.opensdk.diffdev.OAuthListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONObject;

/* renamed from: com.tencent.mm.opensdk.diffdev.a.d */
/* loaded from: classes5.dex */
public final class AsyncTaskC13047d extends AsyncTask<Void, Void, C13048a> {

    /* renamed from: ae */
    private static final boolean f45640ae;

    /* renamed from: af */
    private static final String f45641af;

    /* renamed from: ag */
    private static String f45642ag;

    /* renamed from: ah */
    private String f45643ah;

    /* renamed from: ai */
    private String f45644ai;

    /* renamed from: aj */
    private OAuthListener f45645aj;

    /* renamed from: ak */
    private AsyncTaskC13050f f45646ak;
    private String appId;
    private String scope;
    private String signature;

    /* renamed from: com.tencent.mm.opensdk.diffdev.a.d$a */
    /* loaded from: classes5.dex */
    static class C13048a {

        /* renamed from: al */
        public OAuthErrCode f45647al;

        /* renamed from: am */
        public String f45648am;

        /* renamed from: an */
        public String f45649an;

        /* renamed from: ao */
        public String f45650ao;

        /* renamed from: ap */
        public int f45651ap;

        /* renamed from: aq */
        public String f45652aq;

        /* renamed from: ar */
        public byte[] f45653ar;

        private C13048a() {
        }

        /* renamed from: a */
        private static boolean m27381a(String str, byte[] bArr) {
            Throwable th;
            Exception e;
            FileOutputStream fileOutputStream;
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(str);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    Log.e("MicroMsg.SDK.GetQRCodeResult", "fout.close() exception:" + e3.getMessage());
                }
                Log.d("MicroMsg.SDK.GetQRCodeResult", "writeToFile ok!");
                return true;
            } catch (Exception e4) {
                e = e4;
                fileOutputStream2 = fileOutputStream;
                Log.w("MicroMsg.SDK.GetQRCodeResult", "write to file error, exception:" + e.getMessage());
                if (fileOutputStream2 == null) {
                    return false;
                }
                try {
                    fileOutputStream2.close();
                    return false;
                } catch (IOException e5) {
                    Log.e("MicroMsg.SDK.GetQRCodeResult", "fout.close() exception:" + e5.getMessage());
                    return false;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e6) {
                        Log.e("MicroMsg.SDK.GetQRCodeResult", "fout.close() exception:" + e6.getMessage());
                    }
                }
                throw th;
            }
        }

        /* renamed from: c */
        public static C13048a m27380c(byte[] bArr) {
            OAuthErrCode oAuthErrCode;
            String format;
            C13048a aVar = new C13048a();
            if (bArr == null || bArr.length == 0) {
                Log.e("MicroMsg.SDK.GetQRCodeResult", "parse fail, buf is null");
                oAuthErrCode = OAuthErrCode.WechatAuth_Err_NetworkErr;
            } else {
                try {
                } catch (Exception e) {
                    format = String.format("parse fail, build String fail, ex = %s", e.getMessage());
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr, "utf-8"));
                    int i = jSONObject.getInt("errcode");
                    if (i != 0) {
                        Log.e("MicroMsg.SDK.GetQRCodeResult", String.format("resp errcode = %d", Integer.valueOf(i)));
                        aVar.f45647al = OAuthErrCode.WechatAuth_Err_NormalErr;
                        aVar.f45651ap = i;
                        aVar.f45652aq = jSONObject.optString("errmsg");
                        return aVar;
                    }
                    String string = jSONObject.getJSONObject("qrcode").getString("qrcodebase64");
                    if (!(string == null || string.length() == 0)) {
                        byte[] decode = Base64.decode(string, 0);
                        if (!(decode == null || decode.length == 0)) {
                            if (AsyncTaskC13047d.f45640ae) {
                                File file = new File(AsyncTaskC13047d.f45641af);
                                file.mkdirs();
                                if (file.exists()) {
                                    file.delete();
                                }
                                if (!m27381a(AsyncTaskC13047d.f45641af, decode)) {
                                    Log.e("MicroMsg.SDK.GetQRCodeResult", String.format("writeToFile fail, qrcodeBuf length = %d", Integer.valueOf(decode.length)));
                                    aVar.f45647al = OAuthErrCode.WechatAuth_Err_NormalErr;
                                    return aVar;
                                }
                                aVar.f45647al = OAuthErrCode.WechatAuth_Err_OK;
                                aVar.f45650ao = AsyncTaskC13047d.f45641af;
                                aVar.f45648am = jSONObject.getString(C3858bk.f11338b);
                                aVar.f45649an = jSONObject.getString("appname");
                                Log.d("MicroMsg.SDK.GetQRCodeResult", String.format("parse succ, save in external storage, uuid = %s, appname = %s, imgPath = %s", aVar.f45648am, aVar.f45649an, aVar.f45650ao));
                                return aVar;
                            }
                            aVar.f45647al = OAuthErrCode.WechatAuth_Err_OK;
                            aVar.f45653ar = decode;
                            aVar.f45648am = jSONObject.getString(C3858bk.f11338b);
                            aVar.f45649an = jSONObject.getString("appname");
                            Log.d("MicroMsg.SDK.GetQRCodeResult", String.format("parse succ, save in memory, uuid = %s, appname = %s, imgBufLength = %d", aVar.f45648am, aVar.f45649an, Integer.valueOf(aVar.f45653ar.length)));
                            return aVar;
                        }
                        Log.e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBuf is null");
                        aVar.f45647al = OAuthErrCode.WechatAuth_Err_JsonDecodeErr;
                        return aVar;
                    }
                    Log.e("MicroMsg.SDK.GetQRCodeResult", "parse fail, qrcodeBase64 is null");
                    aVar.f45647al = OAuthErrCode.WechatAuth_Err_JsonDecodeErr;
                    return aVar;
                } catch (Exception e2) {
                    format = String.format("parse json fail, ex = %s", e2.getMessage());
                    Log.e("MicroMsg.SDK.GetQRCodeResult", format);
                    oAuthErrCode = OAuthErrCode.WechatAuth_Err_NormalErr;
                    aVar.f45647al = oAuthErrCode;
                    return aVar;
                }
            }
            aVar.f45647al = oAuthErrCode;
            return aVar;
        }
    }

    static {
        f45640ae = Environment.getExternalStorageState().equals("mounted") && new File(Environment.getExternalStorageDirectory().getAbsolutePath()).canWrite();
        f45641af = Environment.getExternalStorageDirectory().getAbsolutePath() + "/tencent/MicroMsg/oauth_qrcode.png";
        f45642ag = null;
        f45642ag = "http://open.weixin.qq.com/connect/sdk/qrconnect?appid=%s&noncestr=%s&timestamp=%s&scope=%s&signature=%s";
    }

    public AsyncTaskC13047d(String str, String str2, String str3, String str4, String str5, OAuthListener oAuthListener) {
        this.appId = str;
        this.scope = str2;
        this.f45643ah = str3;
        this.f45644ai = str4;
        this.signature = str5;
        this.f45645aj = oAuthListener;
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ C13048a doInBackground(Void[] voidArr) {
        Log.i("MicroMsg.SDK.GetQRCodeTask", "external storage available = " + f45640ae);
        String format = String.format(f45642ag, this.appId, this.f45643ah, this.f45644ai, this.scope, this.signature);
        long currentTimeMillis = System.currentTimeMillis();
        byte[] b = C13049e.m27379b(format, -1);
        Log.d("MicroMsg.SDK.GetQRCodeTask", String.format("doInBackground, url = %s, time consumed = %d(ms)", format, Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
        return C13048a.m27380c(b);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(C13048a aVar) {
        C13048a aVar2 = aVar;
        if (aVar2.f45647al == OAuthErrCode.WechatAuth_Err_OK) {
            Log.d("MicroMsg.SDK.GetQRCodeTask", "onPostExecute, get qrcode success");
            this.f45645aj.onAuthGotQrcode(aVar2.f45650ao, aVar2.f45653ar);
            this.f45646ak = new AsyncTaskC13050f(aVar2.f45648am, this.f45645aj);
            AsyncTaskC13050f fVar = this.f45646ak;
            if (Build.VERSION.SDK_INT >= 11) {
                fVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            } else {
                fVar.execute(new Void[0]);
            }
        } else {
            Log.e("MicroMsg.SDK.GetQRCodeTask", String.format("onPostExecute, get qrcode fail, OAuthErrCode = %s", aVar2.f45647al));
            this.f45645aj.onAuthFinish(aVar2.f45647al, null);
        }
    }

    /* renamed from: q */
    public final boolean m27384q() {
        Log.i("MicroMsg.SDK.GetQRCodeTask", "cancelTask");
        AsyncTaskC13050f fVar = this.f45646ak;
        return fVar == null ? cancel(true) : fVar.cancel(true);
    }
}
