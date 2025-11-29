package com.mixpanel.android.mpmetrics;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.URLUtil;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.mixpanel.android.mpmetrics.MixpanelNotificationData;
import com.mixpanel.android.util.C8435f;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MixpanelNotificationRouteActivity extends Activity {

    /* renamed from: a */
    protected final String f26828a = "MixpanelAPI.MixpanelNotificationRouteActivity";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null || intent.getExtras() == null) {
            C8435f.m42391b("MixpanelAPI.MixpanelNotificationRouteActivity", "Notification route activity given null intent or null extras.");
            return;
        }
        Bundle extras = intent.getExtras();
        m42940b(intent);
        Intent a = m42941a(intent);
        if (!extras.getBoolean("mp_is_sticky")) {
            C8389l lVar = new C8389l();
            Context applicationContext = getApplicationContext();
            getApplicationContext();
            lVar.m42603a(extras, (NotificationManager) applicationContext.getSystemService(TransferService.f7606c));
        }
        finish();
        startActivity(a);
    }

    /* renamed from: a */
    protected Intent m42941a(Intent intent) {
        MixpanelNotificationData.PushTapActionType pushTapActionType;
        CharSequence charSequence = intent.getExtras().getCharSequence("mp_tap_action_type");
        if (charSequence == null) {
            C8435f.m42391b("MixpanelAPI.MixpanelNotificationRouteActivity", "Notification action click logged with no action type");
            pushTapActionType = MixpanelNotificationData.PushTapActionType.HOMESCREEN;
        } else {
            pushTapActionType = MixpanelNotificationData.PushTapActionType.fromString(charSequence.toString());
        }
        CharSequence charSequence2 = intent.getExtras().getCharSequence("mp_tap_action_uri");
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        int i = C83341.f26829a[pushTapActionType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return i != 3 ? launchIntentForPackage : new Intent("android.intent.action.VIEW", Uri.parse(charSequence2.toString()));
            }
            if (URLUtil.isValidUrl(charSequence2.toString())) {
                return new Intent("android.intent.action.VIEW", Uri.parse(charSequence2.toString())).addCategory("android.intent.category.BROWSABLE");
            }
            C8435f.m42391b("MixpanelAPI.MixpanelNotificationRouteActivity", "Wanted to open url in browser but url is invalid: " + charSequence2.toString() + ". Starting default intent");
        }
        return launchIntentForPackage;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mixpanel.android.mpmetrics.MixpanelNotificationRouteActivity$1 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C83341 {

        /* renamed from: a */
        static final /* synthetic */ int[] f26829a = new int[MixpanelNotificationData.PushTapActionType.values().length];

        static {
            try {
                f26829a[MixpanelNotificationData.PushTapActionType.HOMESCREEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26829a[MixpanelNotificationData.PushTapActionType.URL_IN_BROWSER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26829a[MixpanelNotificationData.PushTapActionType.DEEP_LINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: b */
    protected void m42940b(Intent intent) {
        String str;
        String stringExtra = intent.getStringExtra("mp_tap_target");
        String stringExtra2 = intent.getStringExtra("mp_tap_action_type");
        String stringExtra3 = intent.getStringExtra("mp_tap_action_uri");
        Boolean valueOf = Boolean.valueOf(intent.getBooleanExtra("mp_is_sticky", false));
        String str2 = null;
        if (stringExtra == null || !stringExtra.equals("button")) {
            str = null;
        } else {
            str2 = intent.getStringExtra("mp_button_id");
            str = intent.getStringExtra("mp_button_label");
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("$tap_target", stringExtra);
            jSONObject.putOpt("$tap_action_type", stringExtra2);
            jSONObject.putOpt("$tap_action_uri", stringExtra3);
            jSONObject.putOpt("$is_sticky", valueOf);
            jSONObject.putOpt("$button_id", str2);
            jSONObject.putOpt("$button_label", str);
        } catch (JSONException e) {
            C8435f.m42384e("MixpanelAPI.MixpanelNotificationRouteActivity", "Error adding tracking JSON properties.", e);
        }
        C8369j.m42752a(getApplicationContext(), intent, "$push_notification_tap", jSONObject);
    }
}
