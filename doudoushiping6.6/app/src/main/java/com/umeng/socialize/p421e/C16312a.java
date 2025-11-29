package com.umeng.socialize.p421e;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.sina.weibo.sdk.api.WeiboMultiMessage;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.C16298a;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.IWeiboHandler;
import com.umeng.socialize.p418c.C16302a;
import com.umeng.socialize.p421e.p422a.C16314a;
import com.umeng.socialize.p421e.p423b.C16316b;
import com.umeng.socialize.p421e.p424c.AbstractC16317a;
import com.umeng.socialize.p421e.p424c.C16319c;
import com.umeng.socialize.p421e.p424c.C16320d;
import com.umeng.socialize.p421e.p424c.C16321e;
import com.umeng.socialize.p421e.p425d.C16323b;
import com.umeng.socialize.p421e.p426e.C16326a;
import com.umeng.socialize.p421e.p427f.DialogC16327a;

/* renamed from: com.umeng.socialize.e.a */
/* loaded from: classes5.dex */
public class C16312a {

    /* renamed from: a */
    private Context f50920a;

    /* renamed from: b */
    private String f50921b;

    /* renamed from: c */
    private String f50922c;

    public C16312a(Context context, String str, boolean z) {
        this.f50920a = context;
        this.f50921b = str;
    }

    /* renamed from: a */
    private Bundle m23262a(WeiboMultiMessage weiboMultiMessage) {
        if (weiboMultiMessage == null) {
            return new Bundle();
        }
        Bundle bundle = new Bundle();
        weiboMultiMessage.toBundle(bundle);
        return bundle;
    }

    /* renamed from: a */
    private void m23264a(Context context, String str, String str2, String str3, Bundle bundle) {
        Intent intent = new Intent(str);
        String packageName = context.getPackageName();
        intent.putExtra("_weibo_sdkVersion", "0031205000");
        intent.putExtra("_weibo_appPackage", packageName);
        intent.putExtra("_weibo_appKey", str2);
        intent.putExtra("_weibo_flag", 538116905);
        intent.putExtra("_weibo_sign", C16316b.m23250a(C16326a.m23191a(context, packageName)));
        if (!TextUtils.isEmpty(str3)) {
            intent.setPackage(str3);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.sendBroadcast(intent, "com.sina.weibo.permission.WEIBO_SDK_PERMISSION");
    }

    /* renamed from: a */
    private boolean m23266a(final Activity activity, String str, AbstractC16317a aVar, final UMShareListener uMShareListener) {
        try {
            String packageName = activity.getPackageName();
            C16323b bVar = new C16323b(activity);
            bVar.m23224e(str);
            bVar.m23222f(this.f50921b);
            bVar.m23226d(packageName);
            bVar.m23235a(aVar);
            bVar.m23241b("微博分享");
            new Bundle();
            Bundle a = bVar.m23245a();
            final C16323b bVar2 = new C16323b(activity);
            bVar2.m23244a(a);
            C16302a.m23290a(new Runnable() { // from class: com.umeng.socialize.e.a.1
                @Override // java.lang.Runnable
                public void run() {
                    new DialogC16327a(activity, SHARE_MEDIA.SINA, uMShareListener, bVar2).show();
                }
            });
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private boolean m23265a(Activity activity, String str, String str2, String str3, Bundle bundle) {
        if (activity != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            Intent intent = new Intent();
            intent.setPackage(str2);
            intent.setAction(str);
            String packageName = activity.getPackageName();
            intent.putExtra("_weibo_sdkVersion", "0031205000");
            intent.putExtra("_weibo_appPackage", packageName);
            intent.putExtra("_weibo_appKey", str3);
            intent.putExtra("_weibo_flag", 538116905);
            intent.putExtra("_weibo_sign", C16316b.m23250a(C16326a.m23191a(activity, packageName)));
            intent.putExtra("_weibo_transaction", String.valueOf(System.currentTimeMillis()));
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            try {
                activity.startActivityForResult(intent, C16298a.f50815q);
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m23261a(String str) {
        this.f50922c = str;
    }

    /* renamed from: a */
    public boolean m23268a() {
        m23264a(this.f50920a, "com.sina.weibo.sdk.Intent.ACTION_WEIBO_REGISTER", this.f50921b, (String) null, (Bundle) null);
        return true;
    }

    /* renamed from: a */
    public boolean m23267a(Activity activity, AbstractC16317a aVar, C16314a aVar2, String str, UMShareListener uMShareListener, boolean z) {
        if (aVar == null) {
            return false;
        }
        if (!z) {
            return m23266a(activity, str, aVar, uMShareListener);
        }
        C16321e eVar = (C16321e) aVar;
        C16319c cVar = new C16319c();
        cVar.f50935b = eVar.f50935b;
        cVar.f51194a = eVar.f51194a;
        cVar.f50939c = m23262a(eVar.f50940c);
        Bundle bundle = new Bundle();
        cVar.mo23080a(bundle);
        return m23265a(activity, "com.sina.weibo.sdk.action.ACTION_WEIBO_ACTIVITY", this.f50922c, this.f50921b, bundle);
    }

    /* renamed from: a */
    public boolean m23263a(Intent intent, IWeiboHandler.Response response) {
        String stringExtra = intent.getStringExtra("_weibo_appPackage");
        String stringExtra2 = intent.getStringExtra("_weibo_transaction");
        if (TextUtils.isEmpty(stringExtra) || !(response instanceof Activity)) {
            return false;
        }
        ((Activity) response).getCallingPackage();
        if (TextUtils.isEmpty(stringExtra2)) {
            return false;
        }
        response.mo23089a(new C16320d(intent.getExtras()));
        return true;
    }
}
