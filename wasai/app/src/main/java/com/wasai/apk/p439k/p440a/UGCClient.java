package com.wasai.apk.p439k.p440a;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import cn.jpush.android.local.JPushConstants;
import com.tencent.connect.share.QzonePublish;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.open.SocialOperation;
import com.tencent.qcloud.core.http.HttpConstants;
import com.wasai.apk.p439k.p440a.ProgressRequestBody;
import java.io.File;
import java.net.InetAddress;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p054c.Callback;
import p054c.MediaType;
import p054c.MultipartBody;
import p054c.OkHttpClient;
import p054c.Request;
import p054c.RequestBody;

/* renamed from: com.wasai.apk.k.a.h */
/* loaded from: classes2.dex */
public class UGCClient {

    /* renamed from: a */
    public static String f23178a = "https://vod2.qcloud.com/v3/index.php?Action=";

    /* renamed from: b */
    private Context f23179b;

    /* renamed from: c */
    private String f23180c;

    /* renamed from: d */
    private OkHttpClient f23181d;

    /* renamed from: e */
    private Handler f23182e;

    /* renamed from: f */
    private String f23183f = "";

    public UGCClient(Context context, String str, int i) {
        this.f23179b = context;
        this.f23180c = str;
        long j = i;
        this.f23181d = new OkHttpClient().m20929y().m20916a(j, TimeUnit.SECONDS).m20910b(j, TimeUnit.SECONDS).m20908c(j, TimeUnit.SECONDS).m20917a();
        this.f23182e = new Handler(context.getMainLooper());
    }

    /* renamed from: a */
    public int m3703a(TVCUploadInfo eVar, String str, String str2, Callback fVar) {
        String str3 = f23178a + "ApplyUploadUGC";
        Log.d("TVC-UGCClient", "initUploadUGC->request url:" + str3);
        String str4 = "";
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SocialOperation.GAME_SIGNATURE, this.f23180c);
            jSONObject.put("videoName", eVar.m3723f());
            jSONObject.put("videoType", eVar.m3729a());
            if (eVar.m3724e()) {
                jSONObject.put("coverName", eVar.m3722g());
                jSONObject.put("coverType", eVar.m3726c());
            }
            jSONObject.put("clientReportId", str);
            jSONObject.put("clientVersion", "1.0.8.2");
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("vodSessionKey", str2);
            }
            str4 = jSONObject.toString();
            Log.d("TVC-UGCClient", str4);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        Request b = new Request.C0872a().m21181a(str3).m21186a(RequestBody.create(MediaType.m20969a(HttpConstants.ContentType.JSON), str4)).m21178b();
        final String g = b.m21196a().m21009g();
        new Thread(new Runnable() { // from class: com.wasai.apk.k.a.h.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InetAddress byName = InetAddress.getByName(g);
                    UGCClient.this.f23183f = byName.getHostAddress();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }).start();
        this.f23181d.m20954a(b).mo20905a(fVar);
        return 0;
    }

    /* renamed from: a */
    public int m3700a(String str, String str2, String str3, Callback fVar) {
        String str4 = JPushConstants.HTTPS_PRE + str + "/v3/index.php?Action=CommitUploadUGC";
        Log.d("TVC-UGCClient", "finishUploadUGC->request url:" + str4);
        String str5 = "";
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SocialOperation.GAME_SIGNATURE, this.f23180c);
            jSONObject.put("clientReportId", str2);
            jSONObject.put("clientVersion", "1.0.8.2");
            jSONObject.put("vodSessionKey", str3);
            str5 = jSONObject.toString();
            Log.d("TVC-UGCClient", str5);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        Request b = new Request.C0872a().m21181a(str4).m21186a(RequestBody.create(MediaType.m20969a(HttpConstants.ContentType.JSON), str5)).m21178b();
        final String g = b.m21196a().m21009g();
        new Thread(new Runnable() { // from class: com.wasai.apk.k.a.h.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InetAddress byName = InetAddress.getByName(g);
                    UGCClient.this.f23183f = byName.getHostAddress();
                } catch (Exception e2) {
                    UGCClient.this.f23183f = g;
                    e2.printStackTrace();
                }
            }
        }).start();
        this.f23181d.m20954a(b).mo20905a(fVar);
        return 0;
    }

    /* renamed from: a */
    public String m3705a() {
        return this.f23183f;
    }

    /* renamed from: a */
    public void m3701a(String str) {
        this.f23180c = str;
    }

    /* renamed from: a */
    public void m3704a(TVCUploadInfo eVar, String str, ProgressRequestBody.AbstractC6055b bVar, Callback fVar) {
        File file = new File(eVar.m3727b());
        MultipartBody.C0896a aVar = new MultipartBody.C0896a();
        aVar.m20962a(MultipartBody.f5101e);
        String str2 = "";
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(SocialOperation.GAME_SIGNATURE, this.f23180c);
            jSONObject.put("videoName", eVar.m3723f());
            jSONObject.put("videoType", eVar.m3729a());
            jSONObject.put(QzonePublish.PUBLISH_TO_QZONE_VIDEO_SIZE, eVar.m3721h());
            if (eVar.m3724e()) {
                jSONObject.put("coverName", eVar.m3722g());
                jSONObject.put("coverType", eVar.m3726c());
                jSONObject.put("coverSize", eVar.m3720i());
            }
            jSONObject.put("clientReportId", str);
            jSONObject.put("clientVersion", "1.0.8.2");
            str2 = jSONObject.toString();
            Log.d("TVC-UGCClient", str2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        aVar.m20959a("para", null, RequestBody.create(MediaType.m20969a(HttpConstants.ContentType.JSON), str2));
        aVar.m20959a("video_content", file.getName(), RequestBody.create(MediaType.m20969a(COSRequestHeaderKey.APPLICATION_OCTET_STREAM), file));
        if (eVar.m3724e()) {
            aVar.m20959a("cover_content", eVar.m3722g(), RequestBody.create(MediaType.m20969a(COSRequestHeaderKey.APPLICATION_OCTET_STREAM), new File(eVar.m3725d())));
        }
        MultipartBody a = aVar.m20964a();
        Request.C0872a aVar2 = new Request.C0872a();
        Request b = aVar2.m21181a(f23178a + "UploadFile").m21186a((RequestBody) new ProgressRequestBody(a, bVar)).m21178b();
        final String g = b.m21196a().m21009g();
        new Thread(new Runnable() { // from class: com.wasai.apk.k.a.h.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InetAddress byName = InetAddress.getByName(g);
                    UGCClient.this.f23183f = byName.getHostAddress();
                } catch (Exception e2) {
                    UGCClient.this.f23183f = g;
                    e2.printStackTrace();
                }
            }
        }).start();
        this.f23181d.m20954a(b).mo20905a(fVar);
    }
}
