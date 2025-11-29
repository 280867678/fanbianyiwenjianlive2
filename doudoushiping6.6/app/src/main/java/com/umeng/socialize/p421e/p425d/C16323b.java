package com.umeng.socialize.p421e.p425d;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.sina.weibo.sdk.api.ImageObject;
import com.sina.weibo.sdk.api.MusicObject;
import com.sina.weibo.sdk.api.TextObject;
import com.sina.weibo.sdk.api.VideoObject;
import com.sina.weibo.sdk.api.VoiceObject;
import com.sina.weibo.sdk.api.WebpageObject;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.C16298a;
import com.umeng.socialize.p421e.p423b.C16315a;
import com.umeng.socialize.p421e.p423b.C16316b;
import com.umeng.socialize.p421e.p424c.AbstractC16317a;
import com.umeng.socialize.p421e.p426e.C16326a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.e.d.b */
/* loaded from: classes5.dex */
public class C16323b extends AbstractC16322a {

    /* renamed from: j */
    public static final String f50950j = "http://service.weibo.com/share/mobilesdk_uppic.php";

    /* renamed from: k */
    public static final String f50951k = "title";

    /* renamed from: l */
    public static final String f50952l = "version";

    /* renamed from: m */
    public static final String f50953m = "source";

    /* renamed from: n */
    public static final String f50954n = "aid";

    /* renamed from: o */
    public static final String f50955o = "packagename";

    /* renamed from: p */
    public static final String f50956p = "key_hash";

    /* renamed from: q */
    public static final String f50957q = "access_token";

    /* renamed from: r */
    public static final String f50958r = "picinfo";

    /* renamed from: s */
    public static final String f50959s = "img";

    /* renamed from: t */
    public static final String f50960t = "code";

    /* renamed from: u */
    public static final String f50961u = "data";

    /* renamed from: v */
    public static final int f50962v = 1;

    /* renamed from: w */
    private static final String f50963w = "http://service.weibo.com/share/mobilesdk.php";

    /* renamed from: A */
    private String f50964A;

    /* renamed from: B */
    private String f50965B;

    /* renamed from: C */
    private String f50966C;

    /* renamed from: D */
    private AbstractC16317a f50967D;

    /* renamed from: E */
    private String f50968E;

    /* renamed from: F */
    private byte[] f50969F;

    /* renamed from: x */
    private UMShareListener f50970x;

    /* renamed from: y */
    private String f50971y;

    /* renamed from: z */
    private String f50972z;

    /* renamed from: com.umeng.socialize.e.d.b$a */
    /* loaded from: classes5.dex */
    public static class C16324a {

        /* renamed from: a */
        private int f50973a = -2;

        /* renamed from: b */
        private String f50974b;

        private C16324a() {
        }

        /* renamed from: a */
        public static C16324a m23215a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            C16324a aVar = new C16324a();
            try {
                JSONObject jSONObject = new JSONObject(str);
                aVar.f50973a = jSONObject.optInt(C16323b.f50960t, -2);
                aVar.f50974b = jSONObject.optString("data", "");
            } catch (JSONException unused) {
            }
            return aVar;
        }

        /* renamed from: a */
        public int m23216a() {
            return this.f50973a;
        }

        /* renamed from: b */
        public String m23214b() {
            return this.f50974b;
        }
    }

    public C16323b(Context context) {
        super(context);
    }

    /* renamed from: a */
    private void m23237a(Activity activity, int i, String str) {
        Bundle extras = activity.getIntent().getExtras();
        if (extras != null) {
            Intent intent = new Intent("com.sina.weibo.sdk.action.ACTION_SDK_REQ_ACTIVITY");
            intent.setFlags(131072);
            intent.setPackage(extras.getString("_weibo_appPackage"));
            intent.putExtras(extras);
            intent.putExtra("_weibo_appPackage", activity.getPackageName());
            intent.putExtra("_weibo_resp_errcode", i);
            intent.putExtra("_weibo_resp_errstr", str);
            try {
                activity.startActivityForResult(intent, C16298a.f50815q);
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    /* renamed from: a */
    private void m23233a(String str, byte[] bArr) {
        FileInputStream fileInputStream;
        Throwable th;
        try {
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (file.exists() && file.canRead() && file.length() > 0) {
                    byte[] bArr2 = new byte[(int) file.length()];
                    try {
                        fileInputStream = new FileInputStream(file);
                    } catch (IOException unused) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                    }
                    try {
                        fileInputStream.read(bArr2);
                        this.f50969F = C16315a.m23251c(bArr2);
                        try {
                            fileInputStream.close();
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } catch (IOException unused3) {
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (bArr != null) {
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception unused4) {
                            }
                        }
                        throw th;
                    }
                }
            }
        } catch (SecurityException | Exception unused5) {
        }
        if (bArr != null && bArr.length > 0) {
            this.f50969F = C16315a.m23251c(bArr);
        }
    }

    /* renamed from: d */
    private void m23227d(Bundle bundle) {
        WeiboMultiMessage weiboMultiMessage = new WeiboMultiMessage();
        weiboMultiMessage.toObject(bundle);
        StringBuilder sb = new StringBuilder();
        if (weiboMultiMessage.textObject instanceof TextObject) {
            sb.append(weiboMultiMessage.textObject.text);
        }
        if (weiboMultiMessage.imageObject instanceof ImageObject) {
            ImageObject imageObject = weiboMultiMessage.imageObject;
            m23233a(imageObject.imagePath, imageObject.imageData);
        }
        if (weiboMultiMessage.mediaObject instanceof TextObject) {
            sb.append(((TextObject) weiboMultiMessage.mediaObject).text);
        }
        if (weiboMultiMessage.mediaObject instanceof ImageObject) {
            ImageObject imageObject2 = (ImageObject) weiboMultiMessage.mediaObject;
            m23233a(imageObject2.imagePath, imageObject2.imageData);
        }
        if (weiboMultiMessage.mediaObject instanceof WebpageObject) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(((WebpageObject) weiboMultiMessage.mediaObject).actionUrl);
        }
        if (weiboMultiMessage.mediaObject instanceof MusicObject) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(((MusicObject) weiboMultiMessage.mediaObject).actionUrl);
        }
        if (weiboMultiMessage.mediaObject instanceof VideoObject) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(((VideoObject) weiboMultiMessage.mediaObject).actionUrl);
        }
        if (weiboMultiMessage.mediaObject instanceof VoiceObject) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(((VoiceObject) weiboMultiMessage.mediaObject).actionUrl);
        }
        this.f50968E = sb.toString();
    }

    /* renamed from: a */
    public C16325c m23234a(C16325c cVar) {
        if (!m23228d()) {
            return cVar;
        }
        cVar.m23200b(f50959s, new String(this.f50969F));
        return cVar;
    }

    /* renamed from: a */
    public void m23239a(Activity activity) {
        m23237a(activity, 1, "send cancel!!!");
    }

    @Override // com.umeng.socialize.p421e.p425d.AbstractC16322a
    /* renamed from: a */
    public void mo23238a(Activity activity, int i) {
        if (i == 3) {
            m23239a(activity);
        }
    }

    /* renamed from: a */
    public void m23236a(Activity activity, String str) {
        m23237a(activity, 2, str);
    }

    /* renamed from: a */
    public void m23235a(AbstractC16317a aVar) {
        this.f50967D = aVar;
    }

    /* renamed from: b */
    public void m23232b(Activity activity) {
        m23237a(activity, 0, "send ok!!!");
    }

    @Override // com.umeng.socialize.p421e.p425d.AbstractC16322a
    /* renamed from: b */
    protected void mo23231b(Bundle bundle) {
        this.f50965B = bundle.getString("source");
        this.f50972z = bundle.getString(f50955o);
        this.f50966C = bundle.getString(f50956p);
        this.f50964A = bundle.getString("access_token");
        this.f50971y = bundle.getString("key_listener");
        m23227d(bundle);
        this.f50948h = m23229c("");
    }

    /* renamed from: c */
    public String m23229c(String str) {
        Uri.Builder buildUpon = Uri.parse(f50963w).buildUpon();
        buildUpon.appendQueryParameter("title", this.f50968E);
        buildUpon.appendQueryParameter("version", "0031205000");
        if (!TextUtils.isEmpty(this.f50965B)) {
            buildUpon.appendQueryParameter("source", this.f50965B);
        }
        if (!TextUtils.isEmpty(this.f50964A)) {
            buildUpon.appendQueryParameter("access_token", this.f50964A);
        }
        String b = C16326a.m23190b(this.f50947g, this.f50965B);
        if (!TextUtils.isEmpty(b)) {
            buildUpon.appendQueryParameter("aid", b);
        }
        if (!TextUtils.isEmpty(this.f50972z)) {
            buildUpon.appendQueryParameter(f50955o, this.f50972z);
        }
        if (!TextUtils.isEmpty(this.f50966C)) {
            buildUpon.appendQueryParameter(f50956p, this.f50966C);
        }
        if (!TextUtils.isEmpty(str)) {
            buildUpon.appendQueryParameter(f50958r, str);
        }
        return buildUpon.build().toString();
    }

    @Override // com.umeng.socialize.p421e.p425d.AbstractC16322a
    /* renamed from: c */
    public void mo23230c(Bundle bundle) {
        AbstractC16317a aVar = this.f50967D;
        if (aVar != null) {
            aVar.mo23080a(bundle);
        }
        if (!TextUtils.isEmpty(this.f50972z)) {
            this.f50966C = C16316b.m23250a(C16326a.m23191a(this.f50947g, this.f50972z));
        }
        bundle.putString("access_token", this.f50964A);
        bundle.putString("source", this.f50965B);
        bundle.putString(f50955o, this.f50972z);
        bundle.putString(f50956p, this.f50966C);
        bundle.putString("_weibo_appPackage", this.f50972z);
        bundle.putString("_weibo_appKey", this.f50965B);
        bundle.putInt("_weibo_flag", 538116905);
        bundle.putString("_weibo_sign", this.f50966C);
    }

    /* renamed from: d */
    public void m23226d(String str) {
        this.f50972z = str;
    }

    /* renamed from: d */
    public boolean m23228d() {
        byte[] bArr = this.f50969F;
        return bArr != null && bArr.length > 0;
    }

    /* renamed from: e */
    public String m23225e() {
        return this.f50972z;
    }

    /* renamed from: e */
    public void m23224e(String str) {
        this.f50964A = str;
    }

    /* renamed from: f */
    public String m23223f() {
        return this.f50964A;
    }

    /* renamed from: f */
    public void m23222f(String str) {
        this.f50965B = str;
    }

    /* renamed from: g */
    public String m23221g() {
        return this.f50965B;
    }

    /* renamed from: h */
    public String m23220h() {
        return this.f50966C;
    }

    /* renamed from: i */
    public String m23219i() {
        return this.f50968E;
    }

    /* renamed from: j */
    public byte[] m23218j() {
        return this.f50969F;
    }

    /* renamed from: k */
    public String m23217k() {
        return this.f50971y;
    }
}
