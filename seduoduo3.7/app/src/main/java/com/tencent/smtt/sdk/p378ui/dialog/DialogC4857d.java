package com.tencent.smtt.sdk.p378ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.p378ui.dialog.widget.C4862a;
import com.tencent.smtt.sdk.p378ui.dialog.widget.C4863b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.d */
/* loaded from: classes2.dex */
public class DialogC4857d extends Dialog {

    /* renamed from: a */
    public static WeakReference<ValueCallback<String>> f33656a;

    /* renamed from: b */
    public List<C4855b> f33657b;

    /* renamed from: g */
    public ListView f33662g;

    /* renamed from: h */
    public Button f33663h;

    /* renamed from: i */
    public Button f33664i;

    /* renamed from: k */
    public String f33666k;

    /* renamed from: l */
    public View$OnClickListenerC4852a f33667l;

    /* renamed from: m */
    public String f33668m;

    /* renamed from: n */
    public String f33669n;

    /* renamed from: o */
    public Intent f33670o;

    /* renamed from: p */
    public SharedPreferences f33671p;

    /* renamed from: s */
    public FrameLayout f33674s;

    /* renamed from: t */
    public LinearLayout f33675t;

    /* renamed from: j */
    public final String f33665j = "TBSActivityPicker";

    /* renamed from: c */
    public final String f33658c = "extraMenu";

    /* renamed from: d */
    public final String f33659d = VUserManagerService.TAG_NAME;

    /* renamed from: e */
    public final String f33660e = "resource_id";

    /* renamed from: f */
    public final String f33661f = "value";

    /* renamed from: q */
    public int f33672q = 0;

    /* renamed from: r */
    public int f33673r = 0;

    public DialogC4857d(Context context, String str, Intent intent, Bundle bundle, ValueCallback<String> valueCallback, String str2, String str3) {
        super(context, 16973835);
        List<C4855b> list;
        List<C4855b> list2;
        this.f33668m = "*/*";
        String str4 = null;
        this.f33671p = null;
        this.f33669n = str3;
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        TbsLog.m7612i("TBSActivityPicker", "acts.size(): " + queryIntentActivities.size());
        Bundle bundle2 = bundle != null ? bundle.getBundle("extraMenu") : null;
        if (bundle2 != null) {
            this.f33657b = new ArrayList();
            for (String str5 : bundle2.keySet()) {
                Bundle bundle3 = bundle2.getBundle(str5);
                if (bundle3 != null) {
                    String string = bundle3.getString(VUserManagerService.TAG_NAME, str4);
                    int i = bundle3.getInt("resource_id", -1);
                    String string2 = bundle3.getString("value", str4);
                    if (!(string == null || i == -1 || string2 == null)) {
                        this.f33657b.add(new C4855b(getContext(), i, string, string2));
                    }
                }
                str4 = null;
            }
        } else {
            TbsLog.m7612i("TBSActivityPicker", "no extra menu info in bundle");
        }
        if ((queryIntentActivities == null || queryIntentActivities.size() == 0) && (((list2 = this.f33657b) == null || list2.isEmpty()) && MttLoader.isBrowserInstalled(context))) {
            TbsLog.m7612i("TBSActivityPicker", "no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && ((queryIntentActivities == null || queryIntentActivities.size() == 0) && ((list = this.f33657b) == null || list.isEmpty()))) {
            TbsLog.m7612i("TBSActivityPicker", "package name equal to `com.tencent.rtxlite` but no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        this.f33666k = str;
        this.f33670o = intent;
        f33656a = new WeakReference<>(valueCallback);
        this.f33671p = context.getSharedPreferences(QbSdk.SHARE_PREFERENCES_NAME, 0);
        if (!TextUtils.isEmpty(str2)) {
            this.f33668m = str2;
        }
        TbsLog.m7612i("TBSActivityPicker", "Intent:" + this.f33668m + " MineType:" + this.f33668m);
    }

    /* renamed from: a */
    private View m7765a(Context context) {
        this.f33674s = new FrameLayout(context);
        this.f33675t = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Double.valueOf(C4856c.m7770a(context) * 0.5f).intValue());
        layoutParams.gravity = 17;
        this.f33675t.setLayoutParams(layoutParams);
        this.f33675t.setOrientation(1);
        this.f33673r = C4856c.m7769a(context, 72.0f);
        C4862a aVar = new C4862a(context, C4856c.m7769a(context, 12.0f), C4856c.m7767b(context, 35.0f), C4856c.m7767b(context, 15.0f));
        aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f33673r));
        aVar.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC4857d.this.dismiss();
            }
        });
        this.f33675t.addView(aVar);
        this.f33662g = new ListView(context);
        this.f33662g.setOverScrollMode(2);
        this.f33662g.setVerticalScrollBarEnabled(false);
        this.f33662g.setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 16;
        this.f33662g.setLayoutParams(layoutParams2);
        this.f33662g.setDividerHeight(0);
        this.f33675t.addView(this.f33662g);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f33672q = C4856c.m7769a(context, 150.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, this.f33672q);
        layoutParams3.weight = 0.0f;
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setContentDescription("x5_tbs_activity_picker_btn_container");
        this.f33663h = new C4863b(context, C4856c.m7769a(context, 12.0f), Color.parseColor("#EBEDF5"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, C4856c.m7769a(context, 90.0f));
        layoutParams4.weight = 1.0f;
        layoutParams4.topMargin = C4856c.m7769a(context, 30.0f);
        layoutParams4.bottomMargin = C4856c.m7769a(context, 30.0f);
        layoutParams4.leftMargin = C4856c.m7769a(context, 32.0f);
        layoutParams4.rightMargin = C4856c.m7769a(context, 8.0f);
        this.f33663h.setLayoutParams(layoutParams4);
        this.f33663h.setText(C4861e.m7748b("x5_tbs_wechat_activity_picker_label_always"));
        this.f33663h.setTextColor(Color.rgb(29, 29, 29));
        this.f33663h.setTextSize(0, C4856c.m7769a(context, 34.0f));
        linearLayout.addView(this.f33663h);
        this.f33664i = new C4863b(context, C4856c.m7769a(context, 12.0f), Color.parseColor("#00CAFC"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C4856c.m7769a(context, 90.0f));
        layoutParams5.weight = 1.0f;
        layoutParams5.topMargin = C4856c.m7769a(context, 30.0f);
        layoutParams5.bottomMargin = C4856c.m7769a(context, 30.0f);
        layoutParams5.leftMargin = C4856c.m7769a(context, 8.0f);
        layoutParams5.rightMargin = C4856c.m7769a(context, 32.0f);
        this.f33664i.setLayoutParams(layoutParams5);
        this.f33664i.setText(C4861e.m7748b("x5_tbs_wechat_activity_picker_label_once"));
        this.f33664i.setTextColor(Color.rgb(255, 255, 255));
        this.f33664i.setTextSize(0, C4856c.m7769a(context, 34.0f));
        linearLayout.addView(this.f33664i);
        this.f33675t.addView(linearLayout);
        this.f33674s.addView(this.f33675t);
        return this.f33674s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7764a(C4855b bVar) {
        if (!bVar.m7773f()) {
            return;
        }
        if (!m7755c() || f33656a.get() == null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11041"));
            intent.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
            getContext().startActivity(intent);
            return;
        }
        f33656a.get().onReceiveValue("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11047");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7756b(String str) {
        String str2;
        ValueCallback<String> valueCallback;
        ValueCallback<String> valueCallback2;
        StringBuilder sb;
        String d;
        ActivityInfo activityInfo;
        if (this.f33667l != null && m7755c()) {
            C4855b a = this.f33667l.m7796a();
            ResolveInfo a2 = this.f33667l.m7789a(a);
            if (f33656a.get() != null) {
                if (a != null && a2 != null && (activityInfo = a2.activityInfo) != null && activityInfo.packageName != null) {
                    valueCallback = f33656a.get();
                    str2 = str + a2.activityInfo.packageName;
                } else if (a != null) {
                    if (a.m7774e()) {
                        valueCallback2 = f33656a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m7772g();
                    } else if (a.m7773f()) {
                        valueCallback2 = f33656a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m7775d();
                    } else {
                        return;
                    }
                    sb.append(d);
                    valueCallback2.onReceiveValue(sb.toString());
                    return;
                } else {
                    valueCallback = f33656a.get();
                    str2 = str + "other";
                }
                valueCallback.onReceiveValue(str2);
            }
        }
    }

    /* renamed from: c */
    private Drawable m7753c(String str) {
        Context context = getContext();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(context.getFilesDir(), str);
        if (!FileUtil.m7625c(file)) {
            return null;
        }
        try {
            TbsLog.m7612i("TBSActivityPicker", "load icon from: " + file.getAbsolutePath());
            return new BitmapDrawable(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m7755c() {
        return TbsConfig.APP_QQ.equals(getContext().getApplicationContext().getPackageName());
    }

    /* renamed from: d */
    private void m7752d() {
        String str;
        Drawable drawable;
        View$OnClickListenerC4852a aVar = this.f33667l;
        String str2 = null;
        C4855b a = aVar != null ? aVar.m7796a() : null;
        SharedPreferences sharedPreferences = this.f33671p;
        if (sharedPreferences != null) {
            drawable = m7753c(sharedPreferences.getString("key_tbs_recommend_icon_url", null));
            str = this.f33671p.getString("key_tbs_recommend_label", null);
            String string = this.f33671p.getString("key_tbs_recommend_description", null);
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            if (!TextUtils.isEmpty(string)) {
                str2 = string;
            }
        } else {
            drawable = null;
            str = null;
        }
        if (drawable == null) {
            drawable = C4861e.m7749a("application_icon");
        }
        Drawable drawable2 = drawable;
        if (str == null) {
            str = "QQ浏览器";
        }
        String str3 = str;
        if (str2 == null) {
            str2 = C4861e.m7748b("x5_tbs_wechat_activity_picker_label_recommend");
        }
        this.f33667l = new View$OnClickListenerC4852a(getContext(), this.f33670o, new C4855b(getContext(), drawable2, str3, TbsConfig.APP_QB, str2), this.f33657b, a, this, this.f33662g);
        this.f33662g.setAdapter((ListAdapter) this.f33667l);
        m7750e();
    }

    /* renamed from: e */
    private void m7750e() {
        ListAdapter adapter = this.f33662g.getAdapter();
        if (adapter != null) {
            int i = 0;
            for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                View view = adapter.getView(i2, null, this.f33662g);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                i += view.getMeasuredHeight();
            }
            ViewGroup.LayoutParams layoutParams = this.f33675t.getLayoutParams();
            float a = C4856c.m7770a(getContext());
            layoutParams.height = Double.valueOf(Math.max(Math.min(this.f33673r + i + this.f33672q, 0.9f * a), a * 0.5f)).intValue();
            this.f33675t.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public String m7766a() {
        if (this.f33671p == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getTBSPickedDefaultBrowser: ");
        SharedPreferences sharedPreferences = this.f33671p;
        sb.append(sharedPreferences.getString("key_tbs_picked_default_browser_" + this.f33668m, null));
        TbsLog.m7612i("TBSActivityPicker", sb.toString());
        SharedPreferences sharedPreferences2 = this.f33671p;
        return sharedPreferences2.getString("key_tbs_picked_default_browser_" + this.f33668m, null);
    }

    /* renamed from: a */
    public void m7760a(String str) {
        SharedPreferences.Editor editor;
        TbsLog.m7612i("TBSActivityPicker", "setTBSPickedDefaultBrowser:" + str);
        if (this.f33671p != null) {
            if (TextUtils.isEmpty(str)) {
                TbsLog.m7612i("TBSActivityPicker", "paramString empty, remove: key_tbs_picked_default_browser_" + this.f33668m);
                SharedPreferences.Editor edit = this.f33671p.edit();
                editor = edit.remove("key_tbs_picked_default_browser_" + this.f33668m);
            } else {
                TbsLog.m7612i("TBSActivityPicker", "paramString not empty, set: key_tbs_picked_default_browser_" + this.f33668m + "=" + str);
                SharedPreferences.Editor edit2 = this.f33671p.edit();
                StringBuilder sb = new StringBuilder();
                sb.append("key_tbs_picked_default_browser_");
                sb.append(this.f33668m);
                editor = edit2.putString(sb.toString(), str);
            }
            editor.commit();
        }
    }

    /* renamed from: a */
    public void m7759a(boolean z) {
        Button button = this.f33664i;
        if (button != null) {
            button.setEnabled(z);
        }
        Button button2 = this.f33663h;
        if (button2 != null) {
            button2.setEnabled(z);
        }
        m7756b("userMenuClickEvent:");
    }

    /* renamed from: b */
    public void m7758b() {
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.horizontalMargin = 0.0f;
            attributes.dimAmount = 0.5f;
            window.setAttributes(attributes);
        }
        setContentView(m7765a(getContext()));
        m7752d();
        this.f33663h.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C4855b a = DialogC4857d.this.f33667l.m7796a();
                ResolveInfo a2 = DialogC4857d.this.f33667l.m7789a(a);
                DialogC4857d.this.m7756b("userClickAlwaysEvent:");
                if (a != null) {
                    if (a.m7774e()) {
                        String g = a.m7772g();
                        if (DialogC4857d.f33656a.get() != null) {
                            DialogC4857d.f33656a.get().onReceiveValue("extraMenuEvent:" + g);
                        }
                        DialogC4857d dVar = DialogC4857d.this;
                        dVar.m7760a("extraMenuEvent:" + g);
                    } else if (a2 == null) {
                        DialogC4857d.this.m7764a(a);
                    } else {
                        Intent intent = DialogC4857d.this.f33670o;
                        Context context = DialogC4857d.this.getContext();
                        String str = a2.activityInfo.packageName;
                        intent.setPackage(str);
                        if (TbsConfig.APP_QB.equals(str)) {
                            intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                            intent.putExtra("PosID", "4");
                        }
                        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                            intent.addFlags(1);
                        }
                        if (!TextUtils.isEmpty(DialogC4857d.this.f33669n)) {
                            intent.putExtra("big_brother_source_key", DialogC4857d.this.f33669n);
                        }
                        try {
                            context.startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (DialogC4857d.f33656a.get() != null) {
                            DialogC4857d.f33656a.get().onReceiveValue("always");
                        }
                        DialogC4857d.this.m7760a(str);
                    }
                    DialogC4857d.this.dismiss();
                }
            }
        });
        this.f33664i.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C4855b a = DialogC4857d.this.f33667l.m7796a();
                ResolveInfo a2 = DialogC4857d.this.f33667l.m7789a(a);
                DialogC4857d.this.m7756b("userClickOnceEvent:");
                DialogC4857d.this.m7760a("");
                if (a != null) {
                    if (!a.m7774e()) {
                        if (a2 == null) {
                            DialogC4857d.this.m7764a(a);
                        } else {
                            Intent intent = DialogC4857d.this.f33670o;
                            Context context = DialogC4857d.this.getContext();
                            String str = a2.activityInfo.packageName;
                            intent.setPackage(str);
                            if (TbsConfig.APP_QB.equals(str)) {
                                intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                                intent.putExtra("PosID", "4");
                            }
                            if (context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                                intent.addFlags(1);
                            }
                            if (!TextUtils.isEmpty(DialogC4857d.this.f33669n)) {
                                intent.putExtra("big_brother_source_key", DialogC4857d.this.f33669n);
                            }
                            try {
                                context.startActivity(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            if (DialogC4857d.f33656a.get() != null) {
                                DialogC4857d.f33656a.get().onReceiveValue("once");
                            }
                        }
                    } else if (DialogC4857d.this.m7755c() && DialogC4857d.f33656a.get() != null) {
                        DialogC4857d.f33656a.get().onReceiveValue("extraMenuEvent:" + a.m7772g());
                    }
                    DialogC4857d.this.dismiss();
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        m7758b();
    }
}
