package com.wasai.apk.p439k.p440a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.tencent.cos.xml.CosXmlService;
import com.tencent.cos.xml.CosXmlServiceConfig;
import com.tencent.cos.xml.common.Region;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.InitMultipartUploadRequest;
import com.tencent.cos.xml.model.object.InitMultipartUploadResult;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.cos.xml.transfer.UploadService;
import com.tencent.imsdk.BaseConstants;
import com.tencent.open.SocialConstants;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import com.wasai.apk.p439k.p440a.ProgressRequestBody;
import com.wasai.apk.p439k.p440a.UGCReport;
import com.wasai.apk.socket.ConnectManager;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p054c.Call;
import p054c.Callback;
import p054c.Response;

/* renamed from: com.wasai.apk.k.a.b */
/* loaded from: classes2.dex */
public class TVCClient {

    /* renamed from: A */
    private SharedPreferences f23107A;

    /* renamed from: B */
    private SharedPreferences.Editor f23108B;

    /* renamed from: E */
    private boolean f23111E;

    /* renamed from: F */
    private boolean f23112F;

    /* renamed from: a */
    private Context f23114a;

    /* renamed from: b */
    private Handler f23115b;

    /* renamed from: d */
    private TVCUploadInfo f23117d;

    /* renamed from: e */
    private UGCClient f23118e;

    /* renamed from: f */
    private TVCUploadListener f23119f;

    /* renamed from: g */
    private int f23120g;

    /* renamed from: h */
    private int f23121h;

    /* renamed from: j */
    private String f23123j;

    /* renamed from: n */
    private long f23127n;

    /* renamed from: p */
    private String f23129p;

    /* renamed from: q */
    private String f23130q;

    /* renamed from: r */
    private String f23131r;

    /* renamed from: s */
    private String f23132s;

    /* renamed from: x */
    private String f23137x;

    /* renamed from: y */
    private CosXmlService f23138y;

    /* renamed from: z */
    private UploadService f23139z;

    /* renamed from: c */
    private boolean f23116c = false;

    /* renamed from: i */
    private String f23122i = "";

    /* renamed from: k */
    private String f23124k = "";

    /* renamed from: l */
    private String f23125l = "";

    /* renamed from: m */
    private String f23126m = "";

    /* renamed from: o */
    private long f23128o = 0;

    /* renamed from: t */
    private String f23133t = "";

    /* renamed from: u */
    private String f23134u = null;

    /* renamed from: v */
    private long f23135v = 0;

    /* renamed from: w */
    private long f23136w = 0;

    /* renamed from: C */
    private String f23109C = null;

    /* renamed from: D */
    private long f23110D = 0;

    /* renamed from: G */
    private UGCReport.C6074a f23113G = new UGCReport.C6074a();

    public TVCClient(Context context, String str, String str2, boolean z, boolean z2, int i) {
        this.f23137x = "";
        this.f23111E = true;
        this.f23112F = false;
        this.f23114a = context.getApplicationContext();
        this.f23118e = new UGCClient(context, str2, i);
        this.f23115b = new Handler(context.getMainLooper());
        this.f23107A = context.getSharedPreferences("TVCSession", 0);
        this.f23108B = this.f23107A.edit();
        this.f23111E = z;
        this.f23112F = z2;
        this.f23137x = str;
        m3760b();
    }

    /* renamed from: b */
    private void m3760b() {
        SharedPreferences sharedPreferences = this.f23107A;
        if (sharedPreferences != null) {
            try {
                for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                    if (new JSONObject((String) entry.getValue()).optLong("expiredTime", 0L) < System.currentTimeMillis() / 1000) {
                        this.f23108B.remove(entry.getKey());
                        this.f23108B.commit();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private void m3761a(final String str, final String str2, final String str3) {
        this.f23115b.post(new Runnable() { // from class: com.wasai.apk.k.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                TVCClient.this.f23119f.mo3716a(str, str2, str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3776a(final int i, final String str) {
        this.f23115b.post(new Runnable() { // from class: com.wasai.apk.k.a.b.4
            @Override // java.lang.Runnable
            public void run() {
                TVCClient.this.f23119f.mo3718a(i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3775a(final long j, final long j2) {
        this.f23115b.post(new Runnable() { // from class: com.wasai.apk.k.a.b.5
            @Override // java.lang.Runnable
            public void run() {
                TVCClient.this.f23119f.mo3717a(j, j2);
            }
        });
    }

    /* renamed from: b */
    private boolean m3755b(String str) {
        try {
            return new File(str).exists();
        } catch (Exception e) {
            Log.e("getFileSize", "getFileSize: " + e);
            return false;
        }
    }

    /* renamed from: a */
    public int m3764a(TVCUploadInfo eVar, TVCUploadListener fVar) {
        if (this.f23116c) {
            return 1007;
        }
        this.f23116c = true;
        this.f23117d = eVar;
        this.f23119f = fVar;
        if (!m3755b(eVar.m3727b())) {
            this.f23119f.mo3718a(1001, "file could not find");
            m3778a(TVCConstants.f23159a, 1008, "file could not find", System.currentTimeMillis(), 0L, 0L, "", "");
            return -1;
        }
        String f = eVar.m3723f();
        Log.d("TVC-Client", "fileName = " + f);
        if (f != null && f.getBytes().length > 40) {
            this.f23119f.mo3718a(1015, "file name too long");
            m3778a(TVCConstants.f23159a, 1015, "file name too long", System.currentTimeMillis(), 0L, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
            return 1015;
        } else if (eVar.m3728a(f)) {
            this.f23119f.mo3718a(1015, "file name contains special character / : * ? \" < >");
            m3778a(TVCConstants.f23159a, 1015, "file name contains special character / : * ? \" < >", System.currentTimeMillis(), 0L, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
            return 1015;
        } else if (eVar.m3721h() < 5242880) {
            m3753c();
            return 0;
        } else {
            if (this.f23111E) {
                m3738g(eVar.m3727b());
            }
            m3763a(eVar, this.f23134u);
            return 0;
        }
    }

    /* renamed from: c */
    private void m3753c() {
        this.f23135v = System.currentTimeMillis();
        this.f23118e.m3704a(this.f23117d, this.f23137x, new ProgressRequestBody.AbstractC6055b() { // from class: com.wasai.apk.k.a.b.6
            @Override // com.wasai.apk.p439k.p440a.ProgressRequestBody.AbstractC6055b
            /* renamed from: a */
            public void mo3730a(long j, long j2) {
                Log.i("TVC-Client", "onProgress [ " + j + " / " + j2 + "]");
                TVCClient.this.m3775a(j, j2);
            }
        }, new Callback() { // from class: com.wasai.apk.k.a.b.7
            @Override // p054c.Callback
            /* renamed from: a */
            public void mo385a(Call eVar, IOException iOException) {
                TVCClient.this.m3776a(1018, iOException.toString());
                TVCClient.this.m3778a(TVCConstants.f23162d, 1018, iOException.toString(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
                Log.i("TVC-Client", "onFailure " + iOException.toString());
            }

            @Override // p054c.Callback
            /* renamed from: a */
            public void mo386a(Call eVar, Response acVar) throws IOException {
                if (!acVar.m21171c()) {
                    TVCClient bVar = TVCClient.this;
                    int i = TVCConstants.f23162d;
                    bVar.m3778a(i, 1018, "HTTP Code:" + acVar.m21172b(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
                    TVCClient bVar2 = TVCClient.this;
                    bVar2.m3776a(1018, "HTTP Code:" + acVar.m21172b());
                    return;
                }
                TVCClient.this.m3750c(acVar.m21167g().m21142f());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3750c(String str) {
        Log.i("TVC-Client", "parseVodRsp: " + str);
        if (TextUtils.isEmpty(str)) {
            Log.e("TVC-Client", "parseVodRsp->response is empty!");
            m3776a(1018, "vodupload response is empty");
            m3778a(TVCConstants.f23162d, 1018, "vodupload response is empty", this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE, -1);
            String str2 = "";
            try {
                str2 = new String(jSONObject.optString(ConnectManager.MESSAGE, "").getBytes("UTF-8"), "utf-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            if (optInt != 0) {
                m3776a(1018, optInt + "|" + str2);
                int i = TVCConstants.f23162d;
                m3778a(i, 1018, optInt + "|" + str2, this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            String str3 = "";
            if (this.f23117d.m3724e()) {
                str3 = jSONObject2.getJSONObject("cover").getString(SocialConstants.PARAM_URL);
            }
            String string = jSONObject2.getJSONObject(ImCustomMessage.Call_Type_Video).getString(SocialConstants.PARAM_URL);
            this.f23130q = jSONObject2.getString("fileId");
            m3761a(this.f23130q, string, str3);
            m3777a(TVCConstants.f23162d, 0, "", this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f(), this.f23130q);
            Log.d("TVC-Client", "playUrl:" + string);
            Log.d("TVC-Client", "coverUrl: " + str3);
            Log.d("TVC-Client", "videoFileId: " + this.f23130q);
        } catch (JSONException e2) {
            Log.e("TVC-Client", e2.toString());
            m3778a(TVCConstants.f23162d, 1018, e2.toString(), this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
            m3776a(1018, e2.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3763a(TVCUploadInfo eVar, String str) {
        this.f23135v = System.currentTimeMillis();
        this.f23136w = this.f23135v;
        this.f23118e.m3703a(eVar, this.f23137x, str, new Callback() { // from class: com.wasai.apk.k.a.b.8
            @Override // p054c.Callback
            /* renamed from: a */
            public void mo385a(Call eVar2, IOException iOException) {
                Log.e("TVC-Client", "initUploadUGC->onFailure: " + iOException.toString());
                TVCClient.this.m3776a(1001, iOException.toString());
                TVCClient.this.m3778a(TVCConstants.f23159a, 1001, iOException.toString(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
            }

            @Override // p054c.Callback
            /* renamed from: a */
            public void mo386a(Call eVar2, Response acVar) throws IOException {
                if (acVar.m21171c()) {
                    TVCClient.this.m3746d(acVar.m21167g().m21142f());
                    return;
                }
                TVCClient bVar = TVCClient.this;
                bVar.m3776a(1001, "HTTP Code:" + acVar.m21172b());
                TVCClient bVar2 = TVCClient.this;
                int i = TVCConstants.f23159a;
                bVar2.m3778a(i, 1001, "HTTP Code:" + acVar.m21172b(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
                TVCClient bVar3 = TVCClient.this;
                bVar3.m3754b(bVar3.f23117d.m3727b(), "", "");
                Log.e("TVC-Client", "initUploadUGC->http code: " + acVar.m21172b());
                throw new IOException("" + acVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m3746d(String str) {
        Log.i("TVC-Client", "parseInitRsp: " + str);
        if (TextUtils.isEmpty(str)) {
            Log.e("TVC-Client", "parseInitRsp->response is empty!");
            m3776a(1002, "init response is empty");
            m3778a(TVCConstants.f23159a, 1001, "init response is empty", this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
            m3754b(this.f23117d.m3727b(), "", "");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE, -1);
            Log.i("TVC-Client", "parseInitRsp: " + optInt);
            String str2 = "";
            try {
                str2 = new String(jSONObject.optString(ConnectManager.MESSAGE, "").getBytes("UTF-8"), "utf-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            if (optInt != 0) {
                m3776a(1002, optInt + "|" + str2);
                int i = TVCConstants.f23159a;
                m3778a(i, 1001, optInt + "|" + str2, this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
                this.f23134u = null;
                m3754b(this.f23117d.m3727b(), "", "");
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            this.f23129p = jSONObject2.getJSONObject(ImCustomMessage.Call_Type_Video).getString("storagePath");
            JSONObject jSONObject3 = jSONObject2.getJSONObject("tempCertificate");
            this.f23124k = jSONObject3.optString("secretId");
            this.f23125l = jSONObject3.optString("secretKey");
            this.f23126m = jSONObject3.optString(JThirdPlatFormInterface.KEY_TOKEN);
            this.f23127n = jSONObject3.optLong("expiredTime");
            long optLong = jSONObject2.optLong("timestamp", 0L);
            Log.d("TVC-Client", "isNeedCover:" + this.f23117d.m3724e());
            if (this.f23117d.m3724e()) {
                this.f23131r = jSONObject2.getJSONObject("cover").getString("storagePath");
            }
            this.f23120g = jSONObject2.getInt("storageAppId");
            this.f23123j = jSONObject2.getString("storageBucket");
            this.f23122i = jSONObject2.optString("storageRegionV5", Region.AP_Guangzhou_2.getRegion());
            this.f23132s = jSONObject2.getString("domain");
            this.f23134u = jSONObject2.getString("vodSessionKey");
            this.f23121h = jSONObject2.getInt("appId");
            Log.d("TVC-Client", "cosVideoPath=" + this.f23129p);
            Log.d("TVC-Client", "cosCoverPath=" + this.f23131r);
            Log.d("TVC-Client", "cosAppId=" + this.f23120g);
            Log.d("TVC-Client", "cosBucket=" + this.f23123j);
            Log.d("TVC-Client", "uploadRegion=" + this.f23122i);
            Log.d("TVC-Client", "domain=" + this.f23132s);
            Log.d("TVC-Client", "vodSessionKey=" + this.f23134u);
            m3742e(this.f23122i);
            CosXmlServiceConfig builder = new CosXmlServiceConfig.Builder().setAppidAndRegion(String.valueOf(this.f23120g), this.f23122i).setDebuggable(true).isHttps(this.f23112F).builder();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            if (optLong > 0) {
                long j = currentTimeMillis - optLong;
                if (j > 300 || optLong - currentTimeMillis > 300) {
                    this.f23128o = j;
                }
            }
            this.f23138y = new CosXmlService(this.f23114a, builder, new TVCDirectCredentialProvider(this.f23124k, this.f23125l, this.f23126m, currentTimeMillis - this.f23128o, this.f23127n));
            m3745e();
            m3778a(TVCConstants.f23159a, 0, "", this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
        } catch (JSONException e2) {
            Log.e("TVC-Client", e2.toString());
            m3778a(TVCConstants.f23159a, 1002, e2.toString(), this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
            m3776a(1002, e2.toString());
        }
    }

    /* renamed from: e */
    private void m3742e(String str) {
        this.f23133t = new PutObjectRequest(this.f23123j, this.f23131r, this.f23117d.m3725d()).getHost(String.valueOf(this.f23120g), str);
        new Thread(new Runnable() { // from class: com.wasai.apk.k.a.b.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InetAddress byName = InetAddress.getByName(TVCClient.this.f23133t);
                    TVCClient.this.f23133t = byName.getHostAddress();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    /* renamed from: d */
    private void m3749d() {
        this.f23135v = System.currentTimeMillis();
        PutObjectRequest putObjectRequest = new PutObjectRequest(this.f23123j, this.f23131r, this.f23117d.m3725d());
        putObjectRequest.setProgressListener(new CosXmlProgressListener() { // from class: com.wasai.apk.k.a.b.10
            @Override // com.tencent.qcloud.core.common.QCloudProgressListener
            public void onProgress(long j, long j2) {
                Log.d("TVC-Client", "uploadCosCover->progress: " + j + "/" + j2);
            }
        });
        putObjectRequest.setSign((this.f23135v / 1000) - this.f23128o, this.f23127n);
        this.f23138y.putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.k.a.b.11
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                TVCClient.this.m3778a(TVCConstants.f23160b, 0, "", TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3720i(), TVCClient.this.f23117d.m3726c(), TVCClient.this.f23117d.m3722g());
                TVCClient.this.m3759b(cosXmlResult);
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                StringBuilder sb = new StringBuilder();
                if (cosXmlClientException != null) {
                    sb.append(cosXmlClientException.getMessage());
                } else {
                    sb.append(cosXmlServiceException.toString());
                }
                TVCClient bVar = TVCClient.this;
                bVar.m3776a(1004, "cos upload error:" + sb.toString());
                TVCClient.this.m3778a(TVCConstants.f23160b, 1004, sb.toString(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3720i(), TVCClient.this.f23117d.m3726c(), TVCClient.this.f23117d.m3722g());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3774a(CosXmlResult cosXmlResult) {
        if (this.f23117d.m3724e()) {
            m3749d();
        } else {
            m3759b(cosXmlResult);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.wasai.apk.k.a.b$2] */
    /* renamed from: e */
    private void m3745e() {
        new Thread() { // from class: com.wasai.apk.k.a.b.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                TVCClient.this.f23135v = System.currentTimeMillis();
                Log.i("TVC-Client", "uploadCosVideo begin :  cosBucket " + TVCClient.this.f23123j + " cosVideoPath: " + TVCClient.this.f23129p + "  path " + TVCClient.this.f23117d.m3727b());
                try {
                    UploadService.ResumeData resumeData = new UploadService.ResumeData();
                    resumeData.bucket = TVCClient.this.f23123j;
                    resumeData.cosPath = TVCClient.this.f23129p;
                    resumeData.srcPath = TVCClient.this.f23117d.m3727b();
                    resumeData.sliceSize = BaseConstants.MEGA;
                    if (TVCClient.this.m3779a()) {
                        resumeData.uploadId = TVCClient.this.f23109C;
                    } else {
                        InitMultipartUploadRequest initMultipartUploadRequest = new InitMultipartUploadRequest(TVCClient.this.f23123j, TVCClient.this.f23129p);
                        initMultipartUploadRequest.setSign((TVCClient.this.f23135v / 1000) - TVCClient.this.f23128o, TVCClient.this.f23127n);
                        InitMultipartUploadResult initMultipartUpload = TVCClient.this.f23138y.initMultipartUpload(initMultipartUploadRequest);
                        TVCClient.this.f23109C = initMultipartUpload.initMultipartUpload.uploadId;
                        TVCClient.this.m3754b(TVCClient.this.f23117d.m3727b(), TVCClient.this.f23134u, TVCClient.this.f23109C);
                        resumeData.uploadId = TVCClient.this.f23109C;
                    }
                    TVCClient.this.f23139z = new UploadService(TVCClient.this.f23138y, resumeData);
                    TVCClient.this.f23139z.setProgressListener(new CosXmlProgressListener() { // from class: com.wasai.apk.k.a.b.2.1
                        @Override // com.tencent.qcloud.core.common.QCloudProgressListener
                        public void onProgress(long j, long j2) {
                            TVCClient.this.m3775a(j, j2);
                        }
                    });
                    TVCClient.this.f23139z.setSign((TVCClient.this.f23135v / 1000) - TVCClient.this.f23128o, TVCClient.this.f23127n);
                    CosXmlResult resume = TVCClient.this.f23139z.resume(resumeData);
                    TVCClient.this.m3754b(TVCClient.this.f23117d.m3727b(), "", "");
                    TVCClient.this.m3778a(TVCConstants.f23160b, 0, "", TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
                    Log.w("TVC-Client", resume.accessUrl);
                    Log.i("TVC-Client", "uploadCosVideo finish:  cosBucket " + TVCClient.this.f23123j + " cosVideoPath: " + TVCClient.this.f23129p + "  path: " + TVCClient.this.f23117d.m3727b() + "  size: " + TVCClient.this.f23117d.m3721h());
                    TVCClient.this.m3774a(resume);
                } catch (CosXmlClientException e) {
                    Log.w("TVC-Client", "CosXmlClientException =" + e.getMessage());
                    TVCClient bVar = TVCClient.this;
                    int i = TVCConstants.f23160b;
                    bVar.m3778a(i, 1003, "CosXmlClientException:" + e.getMessage(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
                    if (!TVCUtils.m3707f(TVCClient.this.f23114a)) {
                        TVCClient.this.m3776a(1003, "cos upload video error: network unreachable");
                    } else if (TVCClient.this.f23116c) {
                        TVCClient bVar2 = TVCClient.this;
                        bVar2.m3776a(1003, "cos upload video error:" + e.getMessage());
                        TVCClient bVar3 = TVCClient.this;
                        bVar3.m3754b(bVar3.f23117d.m3727b(), "", "");
                    }
                } catch (CosXmlServiceException e2) {
                    Log.w("TVC-Client", "CosXmlServiceException =" + e2.toString());
                    TVCClient bVar4 = TVCClient.this;
                    int i2 = TVCConstants.f23160b;
                    bVar4.m3778a(i2, 1003, "CosXmlServiceException:" + e2.getMessage(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
                    if (e2.getErrorCode().equalsIgnoreCase("RequestTimeTooSkewed")) {
                        TVCClient bVar5 = TVCClient.this;
                        bVar5.m3763a(bVar5.f23117d, TVCClient.this.f23134u);
                        return;
                    }
                    TVCClient bVar6 = TVCClient.this;
                    bVar6.m3776a(1003, "cos upload video error:" + e2.getMessage());
                    TVCClient bVar7 = TVCClient.this;
                    bVar7.m3754b(bVar7.f23117d.m3727b(), "", "");
                } catch (Exception e3) {
                    Log.w("TVC-Client", "Exception =" + e3.toString());
                    TVCClient bVar8 = TVCClient.this;
                    int i3 = TVCConstants.f23160b;
                    bVar8.m3778a(i3, 1003, "HTTP Code:" + e3.getMessage(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
                    TVCClient bVar9 = TVCClient.this;
                    bVar9.m3776a(1003, "cos upload video error:" + e3.getMessage());
                    TVCClient bVar10 = TVCClient.this;
                    bVar10.m3754b(bVar10.f23117d.m3727b(), "", "");
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3759b(CosXmlResult cosXmlResult) {
        String str = cosXmlResult.accessUrl;
        Log.i("TVC-Client", "startFinishUploadUGC: " + str);
        this.f23135v = System.currentTimeMillis();
        this.f23118e.m3700a(this.f23132s, this.f23137x, this.f23134u, new Callback() { // from class: com.wasai.apk.k.a.b.3
            @Override // p054c.Callback
            /* renamed from: a */
            public void mo385a(Call eVar, IOException iOException) {
                Log.i("TVC-Client", "FinishUploadUGC: fail" + iOException.toString());
                TVCClient.this.m3776a(1005, iOException.toString());
                TVCClient.this.m3778a(TVCConstants.f23161c, 1005, iOException.toString(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
            }

            @Override // p054c.Callback
            /* renamed from: a */
            public void mo386a(Call eVar, Response acVar) throws IOException {
                if (acVar.m21171c()) {
                    Log.i("TVC-Client", "FinishUploadUGC Suc onResponse body : " + acVar.m21167g().toString());
                    TVCClient.this.m3740f(acVar.m21167g().m21142f());
                    return;
                }
                TVCClient bVar = TVCClient.this;
                bVar.m3776a(1005, "HTTP Code:" + acVar.m21172b());
                Log.e("TVC-Client", "FinishUploadUGC->http code: " + acVar.m21172b());
                TVCClient bVar2 = TVCClient.this;
                int i = TVCConstants.f23161c;
                bVar2.m3778a(i, 1005, "HTTP Code:" + acVar.m21172b(), TVCClient.this.f23135v, System.currentTimeMillis() - TVCClient.this.f23135v, TVCClient.this.f23117d.m3721h(), TVCClient.this.f23117d.m3729a(), TVCClient.this.f23117d.m3723f());
                throw new IOException("" + acVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m3740f(String str) {
        Log.i("TVC-Client", "parseFinishRsp: " + str);
        if (TextUtils.isEmpty(str)) {
            Log.e("TVC-Client", "parseFinishRsp->response is empty!");
            m3776a(1006, "finish response is empty");
            m3778a(TVCConstants.f23161c, 1006, "finish response is empty", this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE, -1);
            String optString = jSONObject.optString(ConnectManager.MESSAGE, "");
            if (optInt != 0) {
                m3776a(1006, optInt + "|" + optString);
                int i = TVCConstants.f23161c;
                m3778a(i, 1006, optInt + "|" + optString, this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            String str2 = "";
            if (this.f23117d.m3724e()) {
                String string = jSONObject2.getJSONObject("cover").getString(SocialConstants.PARAM_URL);
                str2 = this.f23112F ? string.replace("http", HttpConstants.Scheme.HTTPS) : string;
            }
            String string2 = jSONObject2.getJSONObject(ImCustomMessage.Call_Type_Video).getString(SocialConstants.PARAM_URL);
            String replace = this.f23112F ? string2.replace("http", HttpConstants.Scheme.HTTPS) : string2;
            this.f23130q = jSONObject2.getString("fileId");
            m3761a(this.f23130q, replace, str2);
            m3777a(TVCConstants.f23161c, 0, "", this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f(), this.f23130q);
            Log.d("TVC-Client", "playUrl:" + replace);
            Log.d("TVC-Client", "coverUrl: " + str2);
            Log.d("TVC-Client", "videoFileId: " + this.f23130q);
        } catch (JSONException e) {
            m3776a(1006, e.toString());
            m3778a(TVCConstants.f23161c, 1006, e.toString(), this.f23135v, System.currentTimeMillis() - this.f23135v, this.f23117d.m3721h(), this.f23117d.m3729a(), this.f23117d.m3723f());
        }
    }

    /* renamed from: a */
    void m3778a(int i, int i2, String str, long j, long j2, long j3, String str2, String str3) {
        m3777a(i, i2, str, j, j2, j3, str2, str3, "");
    }

    /* renamed from: a */
    void m3777a(int i, int i2, String str, long j, long j2, long j3, String str2, String str3, String str4) {
        UGCReport.C6074a aVar = this.f23113G;
        aVar.f23200a = i;
        aVar.f23201b = i2;
        aVar.f23202c = str;
        aVar.f23203d = j;
        aVar.f23204e = j2;
        aVar.f23205f = j3;
        aVar.f23206g = str2;
        aVar.f23207h = str3;
        aVar.f23208i = str4;
        aVar.f23209j = this.f23121h;
        if (i == 20001) {
            aVar.f23210k = this.f23133t;
        } else {
            aVar.f23210k = this.f23118e.m3705a();
        }
        UGCReport.C6074a aVar2 = this.f23113G;
        aVar2.f23211l = this.f23137x;
        aVar2.f23212m = String.valueOf(this.f23117d.m3719j()) + ";" + String.valueOf(this.f23136w);
        this.f23113G.f23213n = this.f23134u;
        UGCReport.m3698a(this.f23114a).m3697a(this.f23113G);
    }

    /* renamed from: g */
    private void m3738g(String str) {
        SharedPreferences sharedPreferences;
        this.f23134u = null;
        this.f23109C = null;
        this.f23110D = 0L;
        if (!TextUtils.isEmpty(str) && this.f23111E && (sharedPreferences = this.f23107A) != null && sharedPreferences.contains(str)) {
            try {
                JSONObject jSONObject = new JSONObject(this.f23107A.getString(str, ""));
                if (jSONObject.optLong("expiredTime", 0L) > System.currentTimeMillis() / 1000) {
                    this.f23134u = jSONObject.optString("session", "");
                    this.f23109C = jSONObject.optString("uploadId", "");
                    this.f23110D = jSONObject.optLong("fileLastModTime", 0L);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3754b(String str, String str2, String str3) {
        if (str != null && !str.isEmpty() && this.f23107A != null) {
            try {
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("session", str2);
                    jSONObject.put("uploadId", str3);
                    jSONObject.put("expiredTime", (System.currentTimeMillis() / 1000) + 86400);
                    jSONObject.put("fileLastModTime", this.f23117d.m3719j());
                    this.f23108B.putString(str, jSONObject.toString());
                    this.f23108B.commit();
                }
                this.f23108B.remove(str);
                this.f23108B.commit();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public boolean m3779a() {
        TVCUploadInfo eVar;
        if (!this.f23111E || TextUtils.isEmpty(this.f23109C) || (eVar = this.f23117d) == null) {
            return false;
        }
        long j = this.f23110D;
        return j != 0 && j == eVar.m3719j();
    }

    /* renamed from: a */
    public void m3762a(String str) {
        UGCClient hVar = this.f23118e;
        if (hVar != null) {
            hVar.m3701a(str);
        }
    }
}
