package com.umeng.socialize.handler;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.one.cucumber.constants.C8899c;
import com.umeng.socialize.PlatformConfig;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.UMAuthListener;
import com.umeng.socialize.UMShareConfig;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.C16301d;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.utils.C16502a;
import com.umeng.socialize.utils.C16504c;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.fourthline.cling.support.messagebox.parser.MessageElement;

/* loaded from: classes5.dex */
public abstract class UMSSOHandler {

    /* renamed from: A */
    protected static final String f51109A = "iconurl";

    /* renamed from: B */
    protected static final String f51110B = "gender";

    /* renamed from: C */
    protected static final String f51111C = "region";
    @Deprecated

    /* renamed from: D */
    protected static final String f51112D = "screen_name";
    @Deprecated

    /* renamed from: E */
    protected static final String f51113E = "profile_image_url";

    /* renamed from: F */
    protected static final String f51114F = "city";

    /* renamed from: G */
    protected static final String f51115G = "province";

    /* renamed from: H */
    protected static final String f51116H = "country";

    /* renamed from: I */
    protected static final String f51117I = "access_secret";

    /* renamed from: J */
    protected static final String f51118J = "email";

    /* renamed from: K */
    protected static final String f51119K = "id";

    /* renamed from: L */
    protected static final String f51120L = "first_name";

    /* renamed from: M */
    protected static final String f51121M = "last_name";

    /* renamed from: N */
    protected static final String f51122N = "middle_name";

    /* renamed from: O */
    protected static final String f51123O = "json";

    /* renamed from: c */
    private static final UMShareConfig f51124c = new UMShareConfig();

    /* renamed from: p */
    protected static final String f51125p = "uid";

    /* renamed from: q */
    protected static final String f51126q = "usid";

    /* renamed from: r */
    protected static final String f51127r = "unionid";

    /* renamed from: s */
    protected static final String f51128s = "openid";

    /* renamed from: t */
    protected static final String f51129t = "accessToken";

    /* renamed from: u */
    protected static final String f51130u = "access_token";

    /* renamed from: v */
    protected static final String f51131v = "refreshToken";

    /* renamed from: w */
    protected static final String f51132w = "refresh_token";

    /* renamed from: x */
    protected static final String f51133x = "expiration";

    /* renamed from: y */
    protected static final String f51134y = "expires_in";

    /* renamed from: z */
    protected static final String f51135z = "name";

    /* renamed from: Q */
    protected WeakReference<Activity> f51137Q;

    /* renamed from: R */
    protected UMShareConfig f51138R;

    /* renamed from: a */
    private Context f51139a = null;

    /* renamed from: b */
    private PlatformConfig.Platform f51140b = null;

    /* renamed from: P */
    protected int f51136P = 32768;

    /* renamed from: a */
    public void mo23132a(int i, int i2, Intent intent) {
    }

    /* renamed from: a */
    public void mo22464a(Context context, PlatformConfig.Platform platform) {
        this.f51139a = C16502a.m22599a();
        this.f51140b = platform;
        if (context instanceof Activity) {
            this.f51137Q = new WeakReference<>((Activity) context);
        }
    }

    /* renamed from: a */
    public void mo22460a(UMAuthListener uMAuthListener) {
    }

    /* renamed from: a */
    public final void m23131a(UMShareConfig uMShareConfig) {
        this.f51138R = uMShareConfig;
    }

    /* renamed from: a */
    public boolean mo22465a() {
        C16504c.m22578b("该平台不支持查询是否授权");
        return true;
    }

    /* renamed from: a */
    public abstract boolean mo22461a(ShareContent shareContent, UMShareListener uMShareListener);

    /* renamed from: b */
    public UMShareListener m23129b(UMShareListener uMShareListener) {
        return uMShareListener != null ? uMShareListener : new UMShareListener() { // from class: com.umeng.socialize.handler.UMSSOHandler.1
            @Override // com.umeng.socialize.UMShareListener
            public void onCancel(SHARE_MEDIA share_media) {
                C16504c.m22575c("onCancel---> sharelistener = null");
            }

            @Override // com.umeng.socialize.UMShareListener
            public void onError(SHARE_MEDIA share_media, Throwable th) {
                C16504c.m22575c("onError---> sharelistener = null");
            }

            @Override // com.umeng.socialize.UMShareListener
            public void onResult(SHARE_MEDIA share_media) {
                C16504c.m22575c("onResult---> sharelistener = null");
            }

            @Override // com.umeng.socialize.UMShareListener
            public void onStart(SHARE_MEDIA share_media) {
            }
        };
    }

    /* renamed from: b */
    public String mo22446b(Object obj) {
        String str = C16301d.f50859b;
        String str2 = C16301d.f50858a;
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return (obj.equals(MessageElement.XPATH_PREFIX) || obj.equals("1") || obj.equals("男")) ? str : (obj.equals(C8899c.C8901b.f28961f) || obj.equals("0") || obj.equals("女")) ? str2 : obj.toString();
        }
        if (!(obj instanceof Integer)) {
            return obj.toString();
        }
        Integer num = (Integer) obj;
        return num.intValue() == 1 ? str : num.intValue() == 0 ? str2 : obj.toString();
    }

    /* renamed from: b */
    public void mo22448b(UMAuthListener uMAuthListener) {
    }

    /* renamed from: b */
    public boolean mo23130b() {
        return true;
    }

    /* renamed from: c */
    public void mo22443c(UMAuthListener uMAuthListener) {
        C16504c.m22566f("'getPlatformInfo', it works!");
    }

    /* renamed from: c */
    public boolean mo22444c() {
        C16504c.m22578b("该平台不支持查询安装");
        return true;
    }

    /* renamed from: d */
    public void mo22439d(UMAuthListener uMAuthListener) {
    }

    /* renamed from: d */
    public boolean mo22440d() {
        return false;
    }

    /* renamed from: e */
    public int mo23128e() {
        return 0;
    }

    /* renamed from: e */
    public UMAuthListener m23127e(UMAuthListener uMAuthListener) {
        return uMAuthListener != null ? uMAuthListener : new UMAuthListener() { // from class: com.umeng.socialize.handler.UMSSOHandler.2
            @Override // com.umeng.socialize.UMAuthListener
            public void onCancel(SHARE_MEDIA share_media, int i) {
                C16504c.m22575c("onCancel---> sharelistener = null");
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onComplete(SHARE_MEDIA share_media, int i, Map<String, String> map) {
                C16504c.m22575c("onComplete---> sharelistener = null");
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onError(SHARE_MEDIA share_media, int i, Throwable th) {
                C16504c.m22575c("onError---> sharelistener = null");
            }

            @Override // com.umeng.socialize.UMAuthListener
            public void onStart(SHARE_MEDIA share_media) {
            }
        };
    }

    /* renamed from: f */
    public void mo22434f() {
    }

    /* renamed from: h */
    public boolean mo23126h() {
        C16504c.m22578b("该平台不支持查询sdk支持");
        return true;
    }

    /* renamed from: k */
    public Context m23125k() {
        return this.f51139a;
    }

    /* renamed from: l */
    public PlatformConfig.Platform m23124l() {
        return this.f51140b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public final UMShareConfig m23123m() {
        UMShareConfig uMShareConfig = this.f51138R;
        return uMShareConfig == null ? f51124c : uMShareConfig;
    }

    /* renamed from: n */
    public void m23122n() {
    }

    /* renamed from: o */
    public String m23121o() {
        return "";
    }
}
