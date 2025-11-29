package com.tencent.tauth;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.connect.common.AssistActivity;
import com.tencent.smtt.sdk.TbsConfig;
import com.umeng.p412qq.p413a.AbstractC16235d;
import com.umeng.p412qq.p413a.C16237f;
import com.umeng.p412qq.p413a.C16242k;
import com.umeng.p412qq.p413a.C16245m;
import com.umeng.socialize.utils.C16503b;

/* loaded from: classes5.dex */
public class AuthActivity extends Activity {
    public static final String ACTION_KEY = "action";
    public static final String ACTION_SHARE_PRIZE = "sharePrize";

    /* renamed from: a */
    private static int f46594a;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() == null) {
            finish();
            return;
        }
        Uri uri = null;
        try {
            uri = getIntent().getData();
        } catch (Exception unused) {
        }
        m26450a(uri);
    }

    /* renamed from: a */
    private void m26450a(Uri uri) {
        if (!(uri == null || uri.toString() == null)) {
            String str = "";
            if (!uri.toString().equals(str)) {
                String uri2 = uri.toString();
                Bundle a = C16237f.m23513a(uri2.substring(uri2.indexOf("#") + 1));
                if (a == null) {
                    finish();
                    return;
                }
                String string = a.getString("action");
                if (string == null) {
                    finish();
                    return;
                } else if (string.equals("shareToQQ") || string.equals("shareToQzone") || string.equals("sendToMyComputer") || string.equals("shareToTroopBar")) {
                    if (string.equals("shareToQzone") && C16503b.m22590b(TbsConfig.APP_QQ, this) != null && C16245m.m23470a(this, "5.2.0") < 0) {
                        f46594a++;
                        if (f46594a == 2) {
                            f46594a = 0;
                            finish();
                            return;
                        }
                    }
                    Intent intent = new Intent(this, AssistActivity.class);
                    intent.putExtras(a);
                    intent.setFlags(603979776);
                    startActivity(intent);
                    finish();
                    return;
                } else if (string.equals("addToQQFavorites")) {
                    Intent intent2 = getIntent();
                    intent2.putExtras(a);
                    intent2.putExtra("key_action", "action_share");
                    AbstractC16235d a2 = C16242k.m23481a().m23476a(string);
                    if (a2 != null) {
                        C16242k.m23481a().m23477a(intent2, a2);
                    }
                    finish();
                    return;
                } else if (string.equals(ACTION_SHARE_PRIZE)) {
                    Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
                    try {
                        str = C16237f.m23511b(a.getString("response")).getString("activityid");
                    } catch (Exception unused) {
                    }
                    if (!TextUtils.isEmpty(str)) {
                        launchIntentForPackage.putExtra(ACTION_SHARE_PRIZE, true);
                        Bundle bundle = new Bundle();
                        bundle.putString("activityid", str);
                        launchIntentForPackage.putExtras(bundle);
                    }
                    startActivity(launchIntentForPackage);
                    finish();
                    return;
                } else {
                    finish();
                    return;
                }
            }
        }
        finish();
    }
}
