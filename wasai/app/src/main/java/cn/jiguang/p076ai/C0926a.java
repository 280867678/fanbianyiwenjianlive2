package cn.jiguang.p076ai;

import android.annotation.TargetApi;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.wasai.apk.socket.ConnectManager;

/* renamed from: cn.jiguang.ai.a */
/* loaded from: classes.dex */
public class C0926a {
    @TargetApi(11)
    /* renamed from: a */
    public static String m20833a(Context context, Uri uri) {
        Bundle bundle;
        try {
            String h = C1232d.m19086h("Oi3ZFT8+schQHSyFZbsdUg==");
            if (TextUtils.isEmpty(h)) {
                return "";
            }
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                bundle = acquireUnstableContentProviderClient.call(h, null, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                bundle = context.getContentResolver().call(uri, h, (String) null, (Bundle) null);
            }
            if (bundle.getInt(JThirdPlatFormInterface.KEY_CODE, -1) != 0) {
                return bundle.getString(ConnectManager.MESSAGE);
            }
            String string = bundle.getString("id");
            C0972a.m20678b("NubiaIdManager", "succeed:" + string);
            return string;
        } catch (Exception e) {
            C0972a.m20675e("NubiaIdManager", "get ids-o err:" + e.getMessage());
            return null;
        }
    }

    @TargetApi(11)
    /* renamed from: a */
    public static String m20832a(Context context, String str, Uri uri) {
        Bundle bundle;
        try {
            String h = C1232d.m19086h("cBEuCuv+AtdlTcgTe9OgSQ==");
            if (TextUtils.isEmpty(h)) {
                return "";
            }
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                bundle = acquireUnstableContentProviderClient.call(h, str, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                bundle = context.getContentResolver().call(uri, h, str, (Bundle) null);
            }
            if (bundle.getInt(JThirdPlatFormInterface.KEY_CODE, -1) != 0) {
                return bundle.getString(ConnectManager.MESSAGE);
            }
            String string = bundle.getString("id");
            C0972a.m20678b("NubiaIdManager", "succeed:" + string);
            return string;
        } catch (Throwable th) {
            C0972a.m20675e("NubiaIdManager", "get ids-aa err:" + th.getMessage());
            return null;
        }
    }

    @TargetApi(11)
    /* renamed from: b */
    public static String m20831b(Context context, String str, Uri uri) {
        Bundle bundle;
        try {
            String h = C1232d.m19086h("fIdCW1auJ/CZh7w78TbJVQ==");
            if (TextUtils.isEmpty(h)) {
                return "";
            }
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                bundle = acquireUnstableContentProviderClient.call(h, str, null);
                if (acquireUnstableContentProviderClient != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        acquireUnstableContentProviderClient.close();
                    } else {
                        acquireUnstableContentProviderClient.release();
                    }
                }
            } else {
                context.getContentResolver().call(uri, h, str, (Bundle) null);
                bundle = null;
            }
            if (bundle.getInt(JThirdPlatFormInterface.KEY_CODE, -1) != 0) {
                return bundle.getString(ConnectManager.MESSAGE);
            }
            String string = bundle.getString("id");
            C0972a.m20678b("NubiaIdManager", "succeed:" + string);
            return string;
        } catch (Throwable th) {
            C0972a.m20675e("NubiaIdManager", "get ids-va err:" + th.getMessage());
            return null;
        }
    }
}
