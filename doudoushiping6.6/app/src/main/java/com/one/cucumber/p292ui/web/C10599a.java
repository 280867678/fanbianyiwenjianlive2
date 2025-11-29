package com.one.cucumber.p292ui.web;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.p292ui.login.LoginActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.umeng.socialize.net.dplus.C16398a;
import java.net.URLDecoder;
import org.json.JSONObject;

/* renamed from: com.one.cucumber.ui.web.a */
/* loaded from: classes4.dex */
public class C10599a {

    /* renamed from: a */
    public static final String f35995a = "jsBridge";

    /* renamed from: b */
    private static final String f35996b = "AndroidJsSdk";

    /* renamed from: c */
    private static final String f35997c = "1";

    /* renamed from: d */
    private static final String f35998d = "0";

    /* renamed from: e */
    private Context f35999e;

    /* renamed from: f */
    private AbstractC10600a f36000f;

    /* renamed from: com.one.cucumber.ui.web.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10600a {
        void onJsFinish();

        void onJsStartActivity(Intent intent);
    }

    public C10599a(@AbstractC0208af Context context, @AbstractC0208af AbstractC10600a aVar) {
        this.f35999e = context;
        this.f36000f = aVar;
        m36779c("Version: v1.0");
    }

    @JavascriptInterface
    public String callNative(String str, String str2) {
        m36779c("[callNative] method: " + str + "  data: " + str2);
        if (TextUtils.equals(str, "checkLogin")) {
            return m36784a();
        }
        if (TextUtils.equals(str, "isLogin")) {
            return m36782b();
        }
        if (TextUtils.equals(str, "getUserInfo")) {
            return m36780c();
        }
        if (TextUtils.equals(str, "openExternalUrl")) {
            return m36783a(str2);
        }
        if (TextUtils.equals(str, "openUrl")) {
            return m36781b(str2);
        }
        if (TextUtils.equals(str, "startVipRecharge")) {
            return m36778d();
        }
        return TextUtils.equals(str, "finish") ? m36777e() : "0";
    }

    /* renamed from: a */
    private String m36784a() {
        if (!TextUtils.isEmpty(C10633an.m36595a().m36569e())) {
            m36779c("[checkLogin] had login");
            return "1";
        }
        m36779c("[checkLogin] go to login");
        this.f36000f.onJsStartActivity(new Intent(this.f35999e, LoginActivity.class));
        return "0";
    }

    /* renamed from: b */
    private String m36782b() {
        if (!TextUtils.isEmpty(C10633an.m36595a().m36569e())) {
            m36779c("[isLogin] had login");
            return "1";
        }
        m36779c("[isLogin] not login");
        return "0";
    }

    /* renamed from: c */
    private String m36780c() {
        String str = "";
        try {
            UserInfoBean l = C10633an.m36595a().m36558l();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("nickname", C10633an.m36595a().m36578b(l));
            jSONObject.put(TopicDb.COLUMN_NAME_USERID, String.valueOf(l.getUserId()));
            if (TextUtils.isEmpty(l.getIcon())) {
                jSONObject.put("avatar", str);
            } else {
                jSONObject.put("avatar", C8915i.m41417a(1002) + l.getIcon());
            }
            jSONObject.put("inviteCode", l.getMyInviteCode());
            jSONObject.put("userCls", l.getUserCls());
            jSONObject.put("gender", l.getGender());
            jSONObject.put("appKey", "ddsp");
            jSONObject.put("token", l.getToken());
            str = jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        m36779c("[getUserInfo] " + str);
        return str;
    }

    /* renamed from: a */
    private String m36783a(String str) {
        m36779c("[openExternalUrl] url: " + str);
        try {
            String decode = URLDecoder.decode(str, "UTF-8");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(decode));
            intent.addFlags(C16398a.f51297ad);
            this.f35999e.startActivity(intent);
            m36779c("[openExternalUrl] SUCCESS: " + decode);
            return "1";
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }

    /* renamed from: b */
    private String m36781b(String str) {
        m36779c("[openUrl] url: " + str);
        try {
            WebActivity.start(this.f35999e, str);
            return "1";
        } catch (Exception e) {
            e.printStackTrace();
            return "0";
        }
    }

    /* renamed from: d */
    private String m36778d() {
        m36779c("[startVipRecharge]");
        this.f36000f.onJsStartActivity(new Intent(this.f35999e, VipRechargeActivity.class));
        return "1";
    }

    /* renamed from: e */
    private String m36777e() {
        m36779c("[finish]");
        this.f36000f.onJsFinish();
        return "1";
    }

    @SuppressLint({"LogNotTimber"})
    /* renamed from: c */
    private void m36779c(String str) {
        C10624ag.m36657b(f35996b, str);
    }
}
