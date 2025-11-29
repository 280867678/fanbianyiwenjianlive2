package com.tencent.connect.auth;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.PaintDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.p025v4.app.Fragment;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.CookieSyncManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.tencent.connect.common.BaseApi;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.UIListenerManager;
import com.tencent.connect.p408a.C3976a;
import com.tencent.imsdk.TIMImageElem;
import com.tencent.open.TDialog;
import com.tencent.open.p413a.C4195f;
import com.tencent.open.p414b.C4204d;
import com.tencent.open.utils.C4234e;
import com.tencent.open.utils.C4235f;
import com.tencent.open.utils.C4237g;
import com.tencent.open.utils.C4238h;
import com.tencent.open.utils.C4239i;
import com.tencent.open.utils.C4244k;
import com.tencent.open.utils.HttpUtils;
import com.tencent.open.web.security.JniInterface;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.UiError;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: classes.dex */
public class AuthAgent extends BaseApi {
    public static final String SECURE_LIB_ARM64_FILE_NAME = "libwbsafeedit_64";
    public static final String SECURE_LIB_ARM_FILE_NAME = "libwbsafeedit";
    public static String SECURE_LIB_FILE_NAME = "libwbsafeedit";
    public static String SECURE_LIB_NAME = null;
    public static final String SECURE_LIB_X86_64_FILE_NAME = "libwbsafeedit_x86_64";
    public static final String SECURE_LIB_X86_FILE_NAME = "libwbsafeedit_x86";

    /* renamed from: c */
    private IUiListener f18644c;

    /* renamed from: d */
    private String f18645d;

    /* renamed from: e */
    private WeakReference<Activity> f18646e;

    static {
        SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
        String str = Build.CPU_ABI;
        if (str == null || str.equals("")) {
            SECURE_LIB_FILE_NAME = SECURE_LIB_ARM_FILE_NAME;
            SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
            C4195f.m5591c("openSDK_LOG.AuthAgent", "is arm(default) architecture");
        } else if (str.equalsIgnoreCase("arm64-v8a")) {
            SECURE_LIB_FILE_NAME = SECURE_LIB_ARM64_FILE_NAME;
            SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
            C4195f.m5591c("openSDK_LOG.AuthAgent", "is arm64-v8a architecture");
        } else if (str.equalsIgnoreCase("x86")) {
            SECURE_LIB_FILE_NAME = SECURE_LIB_X86_FILE_NAME;
            SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
            C4195f.m5591c("openSDK_LOG.AuthAgent", "is x86 architecture");
        } else if (str.equalsIgnoreCase("x86_64")) {
            SECURE_LIB_FILE_NAME = SECURE_LIB_X86_64_FILE_NAME;
            SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
            C4195f.m5591c("openSDK_LOG.AuthAgent", "is x86_64 architecture");
        } else {
            SECURE_LIB_FILE_NAME = SECURE_LIB_ARM_FILE_NAME;
            SECURE_LIB_NAME = SECURE_LIB_FILE_NAME + ".so";
            C4195f.m5591c("openSDK_LOG.AuthAgent", "is arm(default) architecture");
        }
    }

    public AuthAgent(QQToken qQToken) {
        super(qQToken);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* renamed from: com.tencent.connect.auth.AuthAgent$c */
    /* loaded from: classes.dex */
    public class C3985c implements IUiListener {

        /* renamed from: b */
        private final IUiListener f18671b;

        /* renamed from: c */
        private final boolean f18672c;

        /* renamed from: d */
        private final Context f18673d;

        public C3985c(Context context, IUiListener iUiListener, boolean z, boolean z2) {
            this.f18673d = context;
            this.f18671b = iUiListener;
            this.f18672c = z;
            C4195f.m5594b("openSDK_LOG.AuthAgent", "OpenUi, TokenListener()");
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            C4195f.m5594b("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onComplete");
            JSONObject jSONObject = (JSONObject) obj;
            try {
                String string = jSONObject.getString(Constants.PARAM_ACCESS_TOKEN);
                String string2 = jSONObject.getString(Constants.PARAM_EXPIRES_IN);
                String string3 = jSONObject.getString("openid");
                if (!(string == null || AuthAgent.this.f18733b == null || string3 == null)) {
                    AuthAgent.this.f18733b.setAccessToken(string, string2);
                    AuthAgent.this.f18733b.setOpenId(string3);
                    C3976a.m5802d(this.f18673d, AuthAgent.this.f18733b);
                }
                String string4 = jSONObject.getString(Constants.PARAM_PLATFORM_ID);
                if (string4 != null) {
                    try {
                        this.f18673d.getSharedPreferences(Constants.PREFERENCE_PF, 0).edit().putString(Constants.PARAM_PLATFORM_ID, string4).commit();
                    } catch (Exception e) {
                        e.printStackTrace();
                        C4195f.m5593b("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onComplete error", e);
                    }
                }
                if (this.f18672c) {
                    CookieSyncManager.getInstance().sync();
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
                C4195f.m5593b("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onComplete error", e2);
            }
            this.f18671b.onComplete(jSONObject);
            AuthAgent.this.releaseResource();
            C4195f.m5595b();
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            C4195f.m5594b("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onError");
            this.f18671b.onError(uiError);
            C4195f.m5595b();
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            C4195f.m5594b("openSDK_LOG.AuthAgent", "OpenUi, TokenListener() onCancel");
            this.f18671b.onCancel();
            C4195f.m5595b();
        }
    }

    public int doLogin(Activity activity, String str, IUiListener iUiListener) {
        return doLogin(activity, str, iUiListener, false, null);
    }

    public int doLogin(Activity activity, String str, IUiListener iUiListener, boolean z, Fragment fVar) {
        return doLogin(activity, str, iUiListener, z, fVar, false);
    }

    public int doLogin(Activity activity, String str, IUiListener iUiListener, boolean z, Fragment fVar, boolean z2) {
        this.f18645d = str;
        this.f18646e = new WeakReference<>(activity);
        this.f18644c = iUiListener;
        if (C4235f.m5498a(activity, this.f18733b.getAppId()).m5490b("C_LoginWeb") || !m5801a(activity, fVar, z)) {
            C4204d.m5562a().m5559a(this.f18733b.getOpenId(), this.f18733b.getAppId(), "2", "1", "5", "1", "0", "0");
            C4195f.m5589d("openSDK_LOG.AuthAgent", "doLogin startActivity fail show dialog.");
            this.f18644c = new C3980b(this.f18644c);
            return m5797a(z, this.f18644c, z2);
        }
        C4195f.m5591c("openSDK_LOG.AuthAgent", "OpenUi, showUi, return Constants.UI_ACTIVITY");
        C4204d.m5562a().m5559a(this.f18733b.getOpenId(), this.f18733b.getAppId(), "2", "1", "5", "0", "0", "0");
        return 1;
    }

    @Override // com.tencent.connect.common.BaseApi
    public void releaseResource() {
        this.f18644c = null;
    }

    /* renamed from: a */
    private int m5797a(boolean z, IUiListener iUiListener, boolean z2) {
        C4195f.m5591c("openSDK_LOG.AuthAgent", "OpenUi, showDialog -- start");
        CookieSyncManager.createInstance(C4234e.m5503a());
        Bundle a = m5724a();
        if (z) {
            a.putString("isadd", "1");
        }
        a.putString(Constants.PARAM_SCOPE, this.f18645d);
        a.putString(Constants.PARAM_CLIENT_ID, this.f18733b.getAppId());
        if (isOEM) {
            a.putString(Constants.PARAM_PLATFORM_ID, "desktop_m_qq-" + installChannel + "-android-" + registerChannel + "-" + businessId);
        } else {
            a.putString(Constants.PARAM_PLATFORM_ID, Constants.DEFAULT_PF);
        }
        String str = (System.currentTimeMillis() / 1000) + "";
        a.putString("sign", C4238h.m5475b(C4234e.m5503a(), str));
        a.putString("time", str);
        a.putString("display", "mobile");
        a.putString("response_type", JThirdPlatFormInterface.KEY_TOKEN);
        a.putString("redirect_uri", "auth://tauth.qq.com/");
        a.putString("cancel_display", "1");
        a.putString("switch", "1");
        a.putString("status_userip", C4244k.m5467a());
        if (z2) {
            a.putString("style", "qr");
        }
        final String str2 = C4237g.m5486a().m5485a(C4234e.m5503a(), "https://openmobile.qq.com/oauth2.0/m_authorize?") + HttpUtils.encodeUrl(a);
        final C3985c cVar = new C3985c(C4234e.m5503a(), iUiListener, true, false);
        C4195f.m5594b("openSDK_LOG.AuthAgent", "OpenUi, showDialog TDialog");
        C4239i.m5471a(new Runnable() { // from class: com.tencent.connect.auth.AuthAgent.1
            @Override // java.lang.Runnable
            public void run() {
                final Activity activity;
                C4238h.m5476a(AuthAgent.SECURE_LIB_FILE_NAME, AuthAgent.SECURE_LIB_NAME, 3);
                JniInterface.loadSo();
                if (AuthAgent.this.f18646e != null && (activity = (Activity) AuthAgent.this.f18646e.get()) != null) {
                    activity.runOnUiThread(new Runnable() { // from class: com.tencent.connect.auth.AuthAgent.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (JniInterface.isJniOk) {
                                DialogC3986a aVar = new DialogC3986a(activity, "action_login", str2, cVar, AuthAgent.this.f18733b);
                                if (!activity.isFinishing()) {
                                    aVar.show();
                                    return;
                                }
                                return;
                            }
                            C4195f.m5589d("openSDK_LOG.AuthAgent", "OpenUi, secure so load failed, goto download QQ.");
                            TDialog tDialog = new TDialog(activity, "", AuthAgent.this.m5717a(""), null, AuthAgent.this.f18733b);
                            if (!activity.isFinishing()) {
                                tDialog.show();
                            }
                        }
                    });
                }
            }
        });
        C4195f.m5591c("openSDK_LOG.AuthAgent", "OpenUi, showDialog -- end");
        return 2;
    }

    /* renamed from: a */
    private boolean m5801a(Activity activity, Fragment fVar, boolean z) {
        C4195f.m5591c("openSDK_LOG.AuthAgent", "startActionActivity() -- start");
        Intent b = mo5651b("com.tencent.open.agent.AgentActivity");
        if (b != null) {
            Bundle a = m5724a();
            if (z) {
                a.putString("isadd", "1");
            }
            a.putString(Constants.PARAM_SCOPE, this.f18645d);
            a.putString(Constants.PARAM_CLIENT_ID, this.f18733b.getAppId());
            if (isOEM) {
                a.putString(Constants.PARAM_PLATFORM_ID, "desktop_m_qq-" + installChannel + "-android-" + registerChannel + "-" + businessId);
            } else {
                a.putString(Constants.PARAM_PLATFORM_ID, Constants.DEFAULT_PF);
            }
            a.putString("need_pay", "1");
            a.putString(Constants.KEY_APP_NAME, C4238h.m5483a(C4234e.m5503a()));
            b.putExtra(Constants.KEY_ACTION, "action_login");
            b.putExtra(Constants.KEY_PARAMS, a);
            b.putExtra("appid", this.f18733b.getAppId());
            if (m5719a(b)) {
                this.f18644c = new C3980b(this.f18644c);
                UIListenerManager.getInstance().setListenerWithRequestcode(Constants.REQUEST_LOGIN, this.f18644c);
                if (fVar != null) {
                    C4195f.m5594b("openSDK_LOG.AuthAgent", "startAssitActivity fragment");
                    m5718a(fVar, b, Constants.REQUEST_LOGIN);
                } else {
                    C4195f.m5594b("openSDK_LOG.AuthAgent", "startAssitActivity activity");
                    m5721a(activity, b, Constants.REQUEST_LOGIN);
                }
                C4195f.m5591c("openSDK_LOG.AuthAgent", "startActionActivity() -- end, found activity for loginIntent");
                C4204d.m5562a().m5561a(0, "LOGIN_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), "", Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "");
                return true;
            }
        }
        C4204d.m5562a().m5561a(1, "LOGIN_CHECK_SDK", Constants.DEFAULT_UIN, this.f18733b.getAppId(), "", Long.valueOf(SystemClock.elapsedRealtime()), 0, 1, "startActionActivity fail");
        C4195f.m5591c("openSDK_LOG.AuthAgent", "startActionActivity() -- end, no target activity for loginIntent");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m5798a(IUiListener iUiListener) {
        C4195f.m5591c("openSDK_LOG.AuthAgent", "reportDAU() -- start");
        String accessToken = this.f18733b.getAccessToken();
        String openId = this.f18733b.getOpenId();
        String appId = this.f18733b.getAppId();
        String str = "";
        if (!TextUtils.isEmpty(accessToken) && !TextUtils.isEmpty(openId) && !TextUtils.isEmpty(appId)) {
            str = C4244k.m5439f("tencent&sdk&qazxc***14969%%" + accessToken + appId + openId + "qzone3.4");
        }
        if (TextUtils.isEmpty(str)) {
            C4195f.m5588e("openSDK_LOG.AuthAgent", "reportDAU -- encrytoken is null");
            return;
        }
        Bundle a = m5724a();
        a.putString("encrytoken", str);
        HttpUtils.requestAsync(this.f18733b, C4234e.m5503a(), "https://openmobile.qq.com/user/user_login_statis", a, "POST", null);
        C4195f.m5591c("openSDK_LOG.AuthAgent", "reportDAU() -- end");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m5795b(IUiListener iUiListener) {
        Bundle a = m5724a();
        a.putString("reqType", "checkLogin");
        HttpUtils.requestAsync(this.f18733b, C4234e.m5503a(), "https://openmobile.qq.com/v3/user/get_info", a, "GET", new BaseApi.TempRequestListener(new C3979a(iUiListener)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* renamed from: com.tencent.connect.auth.AuthAgent$a */
    /* loaded from: classes.dex */
    public class C3979a implements IUiListener {

        /* renamed from: a */
        IUiListener f18652a;

        public C3979a(IUiListener iUiListener) {
            this.f18652a = iUiListener;
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            if (obj == null) {
                C4195f.m5588e("openSDK_LOG.AuthAgent", "CheckLoginListener response data is null");
                return;
            }
            JSONObject jSONObject = (JSONObject) obj;
            try {
                int i = jSONObject.getInt("ret");
                String string = i == 0 ? "success" : jSONObject.getString("msg");
                if (this.f18652a != null) {
                    this.f18652a.onComplete(new JSONObject().put("ret", i).put("msg", string));
                }
            } catch (JSONException e) {
                e.printStackTrace();
                C4195f.m5588e("openSDK_LOG.AuthAgent", "CheckLoginListener response data format error");
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            IUiListener iUiListener = this.f18652a;
            if (iUiListener != null) {
                iUiListener.onError(uiError);
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            IUiListener iUiListener = this.f18652a;
            if (iUiListener != null) {
                iUiListener.onCancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProGuard */
    /* renamed from: com.tencent.connect.auth.AuthAgent$b */
    /* loaded from: classes.dex */
    public class C3980b implements IUiListener {

        /* renamed from: a */
        IUiListener f18654a;

        /* renamed from: c */
        private final String f18656c = "sendinstall";

        /* renamed from: d */
        private final String f18657d = "installwording";

        /* renamed from: e */
        private final String f18658e = "http://appsupport.qq.com/cgi-bin/qzapps/mapp_addapp.cgi";

        public C3980b(IUiListener iUiListener) {
            this.f18654a = iUiListener;
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            JSONObject jSONObject;
            if (obj != null && (jSONObject = (JSONObject) obj) != null) {
                String str = "";
                boolean z = false;
                try {
                    if (jSONObject.getInt("sendinstall") == 1) {
                        z = true;
                    }
                    str = jSONObject.getString("installwording");
                } catch (JSONException unused) {
                    C4195f.m5589d("openSDK_LOG.AuthAgent", "FeedConfirmListener onComplete There is no value for sendinstall.");
                }
                String decode = URLDecoder.decode(str);
                C4195f.m5597a("openSDK_LOG.AuthAgent", " WORDING = " + decode + "xx");
                if (z && !TextUtils.isEmpty(decode)) {
                    m5782a(decode, this.f18654a, obj);
                } else if (this.f18654a != null) {
                    if (AuthAgent.this.f18733b != null) {
                        AuthAgent.this.f18733b.saveSession(jSONObject);
                    }
                    this.f18654a.onComplete(obj);
                }
            }
        }

        /* compiled from: ProGuard */
        /* renamed from: com.tencent.connect.auth.AuthAgent$b$a */
        /* loaded from: classes.dex */
        private abstract class AbstractView$OnClickListenerC3984a implements View.OnClickListener {

            /* renamed from: d */
            Dialog f18668d;

            AbstractView$OnClickListenerC3984a(Dialog dialog) {
                this.f18668d = dialog;
            }
        }

        /* renamed from: a */
        private void m5782a(String str, final IUiListener iUiListener, final Object obj) {
            Activity activity;
            PackageInfo packageInfo;
            if (AuthAgent.this.f18646e != null && (activity = (Activity) AuthAgent.this.f18646e.get()) != null) {
                Dialog dialog = new Dialog(activity);
                dialog.requestWindowFeature(1);
                PackageManager packageManager = activity.getPackageManager();
                Drawable drawable = null;
                try {
                    packageInfo = packageManager.getPackageInfo(activity.getPackageName(), 0);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    packageInfo = null;
                }
                if (packageInfo != null) {
                    drawable = packageInfo.applicationInfo.loadIcon(packageManager);
                }
                View.OnClickListener onClickListener = new AbstractView$OnClickListenerC3984a(dialog) { // from class: com.tencent.connect.auth.AuthAgent.b.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C3980b.this.m5785a();
                        if (this.f18668d != null && this.f18668d.isShowing()) {
                            this.f18668d.dismiss();
                        }
                        IUiListener iUiListener2 = iUiListener;
                        if (iUiListener2 != null) {
                            iUiListener2.onComplete(obj);
                        }
                    }
                };
                View.OnClickListener onClickListener2 = new AbstractView$OnClickListenerC3984a(dialog) { // from class: com.tencent.connect.auth.AuthAgent.b.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (this.f18668d != null && this.f18668d.isShowing()) {
                            this.f18668d.dismiss();
                        }
                        IUiListener iUiListener2 = iUiListener;
                        if (iUiListener2 != null) {
                            iUiListener2.onComplete(obj);
                        }
                    }
                };
                ColorDrawable colorDrawable = new ColorDrawable();
                colorDrawable.setAlpha(0);
                dialog.getWindow().setBackgroundDrawable(colorDrawable);
                dialog.setContentView(m5784a(activity, drawable, str, onClickListener, onClickListener2));
                dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.tencent.connect.auth.AuthAgent.b.3
                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        IUiListener iUiListener2 = iUiListener;
                        if (iUiListener2 != null) {
                            iUiListener2.onComplete(obj);
                        }
                    }
                });
                if (activity != null && !activity.isFinishing()) {
                    dialog.show();
                }
            }
        }

        /* renamed from: a */
        private Drawable m5783a(String str, Context context) {
            Bitmap bitmap;
            try {
                InputStream open = context.getApplicationContext().getAssets().open(str);
                if (open == null) {
                    return null;
                }
                if (str.endsWith(".9.png")) {
                    try {
                        bitmap = BitmapFactory.decodeStream(open);
                    } catch (OutOfMemoryError e) {
                        e.printStackTrace();
                        bitmap = null;
                    }
                    if (bitmap == null) {
                        return null;
                    }
                    byte[] ninePatchChunk = bitmap.getNinePatchChunk();
                    NinePatch.isNinePatchChunk(ninePatchChunk);
                    return new NinePatchDrawable(bitmap, ninePatchChunk, new Rect(), null);
                }
                Drawable createFromStream = Drawable.createFromStream(open, str);
                open.close();
                return createFromStream;
            } catch (IOException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        private View m5784a(Context context, Drawable drawable, String str, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            float f = displayMetrics.density;
            RelativeLayout relativeLayout = new RelativeLayout(context);
            ImageView imageView = new ImageView(context);
            imageView.setImageDrawable(drawable);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setId(1);
            int i = (int) (60.0f * f);
            int i2 = (int) (f * 14.0f);
            int i3 = (int) (18.0f * f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
            layoutParams.addRule(9);
            layoutParams.setMargins(0, i3, (int) (6.0f * f), i3);
            relativeLayout.addView(imageView, layoutParams);
            TextView textView = new TextView(context);
            textView.setText(str);
            textView.setTextSize(14.0f);
            textView.setGravity(3);
            textView.setIncludeFontPadding(false);
            textView.setPadding(0, 0, 0, 0);
            textView.setLines(2);
            textView.setId(5);
            textView.setMinWidth((int) (185.0f * f));
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(1, 1);
            layoutParams2.addRule(6, 1);
            float f2 = 5.0f * f;
            layoutParams2.setMargins(0, 0, (int) f2, 0);
            relativeLayout.addView(textView, layoutParams2);
            View view = new View(context);
            view.setBackgroundColor(Color.rgb(214, 214, 214));
            view.setId(3);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, 2);
            layoutParams3.addRule(3, 1);
            layoutParams3.addRule(5, 1);
            layoutParams3.addRule(7, 5);
            int i4 = (int) (12.0f * f);
            layoutParams3.setMargins(0, 0, 0, i4);
            relativeLayout.addView(view, layoutParams3);
            LinearLayout linearLayout = new LinearLayout(context);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams4.addRule(5, 1);
            layoutParams4.addRule(7, 5);
            layoutParams4.addRule(3, 3);
            Button button = new Button(context);
            button.setText("跳过");
            button.setBackgroundDrawable(m5783a("buttonNegt.png", context));
            button.setTextColor(Color.rgb(36, 97, (int) MessageInfo.MSG_TYPE_CUSTOM_CALL));
            button.setTextSize(20.0f);
            button.setOnClickListener(onClickListener2);
            button.setId(4);
            int i5 = (int) (45.0f * f);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, i5);
            layoutParams5.rightMargin = i2;
            int i6 = (int) (4.0f * f);
            layoutParams5.leftMargin = i6;
            layoutParams5.weight = 1.0f;
            linearLayout.addView(button, layoutParams5);
            Button button2 = new Button(context);
            button2.setText("确定");
            button2.setTextSize(20.0f);
            button2.setTextColor(Color.rgb((int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN));
            button2.setBackgroundDrawable(m5783a("buttonPost.png", context));
            button2.setOnClickListener(onClickListener);
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, i5);
            layoutParams6.weight = 1.0f;
            layoutParams6.rightMargin = i6;
            linearLayout.addView(button2, layoutParams6);
            relativeLayout.addView(linearLayout, layoutParams4);
            ViewGroup.LayoutParams layoutParams7 = new FrameLayout.LayoutParams((int) (279.0f * f), (int) (f * 163.0f));
            relativeLayout.setPadding(i2, 0, i4, i4);
            relativeLayout.setLayoutParams(layoutParams7);
            relativeLayout.setBackgroundColor(Color.rgb(247, 251, 247));
            PaintDrawable paintDrawable = new PaintDrawable(Color.rgb(247, 251, 247));
            paintDrawable.setCornerRadius(f2);
            relativeLayout.setBackgroundDrawable(paintDrawable);
            return relativeLayout;
        }

        /* renamed from: a */
        protected void m5785a() {
            Activity activity;
            Bundle b = AuthAgent.this.m5716b();
            if (AuthAgent.this.f18646e != null && (activity = (Activity) AuthAgent.this.f18646e.get()) != null) {
                HttpUtils.requestAsync(AuthAgent.this.f18733b, activity, "http://appsupport.qq.com/cgi-bin/qzapps/mapp_addapp.cgi", b, "POST", null);
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            IUiListener iUiListener = this.f18654a;
            if (iUiListener != null) {
                iUiListener.onError(uiError);
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            IUiListener iUiListener = this.f18654a;
            if (iUiListener != null) {
                iUiListener.onCancel();
            }
        }
    }
}
