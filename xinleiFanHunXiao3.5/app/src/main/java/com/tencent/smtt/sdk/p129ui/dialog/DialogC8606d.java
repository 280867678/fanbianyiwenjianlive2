package com.tencent.smtt.sdk.p129ui.dialog;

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
import com.seven.movie.commonservice.api.ApiConstant;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.p129ui.dialog.widget.C8611a;
import com.tencent.smtt.sdk.p129ui.dialog.widget.C8612b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.d */
/* loaded from: classes9.dex */
public class DialogC8606d extends Dialog {

    /* renamed from: a */
    static WeakReference<ValueCallback<String>> f3883a;

    /* renamed from: b */
    protected List<C8604b> f3884b;

    /* renamed from: g */
    private ListView f3889g;

    /* renamed from: h */
    private Button f3890h;

    /* renamed from: i */
    private Button f3891i;

    /* renamed from: k */
    private String f3893k;

    /* renamed from: l */
    private View$OnClickListenerC8601a f3894l;

    /* renamed from: m */
    private String f3895m;

    /* renamed from: n */
    private String f3896n;

    /* renamed from: o */
    private Intent f3897o;

    /* renamed from: p */
    private SharedPreferences f3898p;

    /* renamed from: s */
    private FrameLayout f3901s;

    /* renamed from: t */
    private LinearLayout f3902t;

    /* renamed from: j */
    private final String f3892j = "TBSActivityPicker";

    /* renamed from: c */
    protected final String f3885c = "extraMenu";

    /* renamed from: d */
    protected final String f3886d = "name";

    /* renamed from: e */
    protected final String f3887e = "resource_id";

    /* renamed from: f */
    protected final String f3888f = "value";

    /* renamed from: q */
    private int f3899q = 0;

    /* renamed from: r */
    private int f3900r = 0;

    public DialogC8606d(Context context, String str, Intent intent, Bundle bundle, ValueCallback<String> valueCallback, String str2, String str3) {
        super(context, 16973835);
        List<C8604b> list;
        List<C8604b> list2;
        this.f3895m = "*/*";
        String str4 = null;
        this.f3898p = null;
        this.f3896n = str3;
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        TbsLog.m394i("TBSActivityPicker", "acts.size(): " + queryIntentActivities.size());
        Bundle bundle2 = bundle != null ? bundle.getBundle("extraMenu") : null;
        if (bundle2 != null) {
            this.f3884b = new ArrayList();
            for (String str5 : bundle2.keySet()) {
                Bundle bundle3 = bundle2.getBundle(str5);
                if (bundle3 != null) {
                    String string = bundle3.getString("name", str4);
                    int i = bundle3.getInt("resource_id", -1);
                    String string2 = bundle3.getString("value", str4);
                    if (!(string == null || i == -1 || string2 == null)) {
                        this.f3884b.add(new C8604b(getContext(), i, string, string2));
                    }
                }
                str4 = null;
            }
        } else {
            TbsLog.m394i("TBSActivityPicker", "no extra menu info in bundle");
        }
        if ((queryIntentActivities == null || queryIntentActivities.size() == 0) && (((list2 = this.f3884b) == null || list2.isEmpty()) && MttLoader.isBrowserInstalled(context))) {
            TbsLog.m394i("TBSActivityPicker", "no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && ((queryIntentActivities == null || queryIntentActivities.size() == 0) && ((list = this.f3884b) == null || list.isEmpty()))) {
            TbsLog.m394i("TBSActivityPicker", "package name equal to `com.tencent.rtxlite` but no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        this.f3893k = str;
        this.f3897o = intent;
        f3883a = new WeakReference<>(valueCallback);
        this.f3898p = context.getSharedPreferences(QbSdk.SHARE_PREFERENCES_NAME, 0);
        if (!TextUtils.isEmpty(str2)) {
            this.f3895m = str2;
        }
        TbsLog.m394i("TBSActivityPicker", "Intent:" + this.f3895m + " MineType:" + this.f3895m);
    }

    /* renamed from: a */
    private View m559a(Context context) {
        this.f3901s = new FrameLayout(context);
        this.f3902t = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Double.valueOf(C8605c.m564a(context) * 0.5f).intValue());
        layoutParams.gravity = 17;
        this.f3902t.setLayoutParams(layoutParams);
        this.f3902t.setOrientation(1);
        this.f3900r = C8605c.m563a(context, 72.0f);
        C8611a aVar = new C8611a(context, C8605c.m563a(context, 12.0f), C8605c.m561b(context, 35.0f), C8605c.m561b(context, 15.0f));
        aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f3900r));
        aVar.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC8606d.this.dismiss();
            }
        });
        this.f3902t.addView(aVar);
        this.f3889g = new ListView(context);
        this.f3889g.setOverScrollMode(2);
        this.f3889g.setVerticalScrollBarEnabled(false);
        this.f3889g.setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 16;
        this.f3889g.setLayoutParams(layoutParams2);
        this.f3889g.setDividerHeight(0);
        this.f3902t.addView(this.f3889g);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f3899q = C8605c.m563a(context, 150.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, this.f3899q);
        layoutParams3.weight = 0.0f;
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setContentDescription("x5_tbs_activity_picker_btn_container");
        this.f3890h = new C8612b(context, C8605c.m563a(context, 12.0f), Color.parseColor("#EBEDF5"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, C8605c.m563a(context, 90.0f));
        layoutParams4.weight = 1.0f;
        layoutParams4.topMargin = C8605c.m563a(context, 30.0f);
        layoutParams4.bottomMargin = C8605c.m563a(context, 30.0f);
        layoutParams4.leftMargin = C8605c.m563a(context, 32.0f);
        layoutParams4.rightMargin = C8605c.m563a(context, 8.0f);
        this.f3890h.setLayoutParams(layoutParams4);
        this.f3890h.setText(C8610e.m542b("x5_tbs_wechat_activity_picker_label_always"));
        this.f3890h.setTextColor(Color.rgb(29, 29, 29));
        this.f3890h.setTextSize(0, C8605c.m563a(context, 34.0f));
        linearLayout.addView(this.f3890h);
        this.f3891i = new C8612b(context, C8605c.m563a(context, 12.0f), Color.parseColor("#00CAFC"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C8605c.m563a(context, 90.0f));
        layoutParams5.weight = 1.0f;
        layoutParams5.topMargin = C8605c.m563a(context, 30.0f);
        layoutParams5.bottomMargin = C8605c.m563a(context, 30.0f);
        layoutParams5.leftMargin = C8605c.m563a(context, 8.0f);
        layoutParams5.rightMargin = C8605c.m563a(context, 32.0f);
        this.f3891i.setLayoutParams(layoutParams5);
        this.f3891i.setText(C8610e.m542b("x5_tbs_wechat_activity_picker_label_once"));
        this.f3891i.setTextColor(Color.rgb(255, 255, 255));
        this.f3891i.setTextSize(0, C8605c.m563a(context, 34.0f));
        linearLayout.addView(this.f3891i);
        this.f3902t.addView(linearLayout);
        this.f3901s.addView(this.f3902t);
        return this.f3901s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m558a(C8604b bVar) {
        if (!bVar.m567f()) {
            return;
        }
        if (!m549c() || f3883a.get() == null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11041"));
            intent.addFlags(268435456);
            getContext().startActivity(intent);
            return;
        }
        f3883a.get().onReceiveValue("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11047");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m550b(String str) {
        String str2;
        ValueCallback<String> valueCallback;
        ValueCallback<String> valueCallback2;
        StringBuilder sb;
        String d;
        ActivityInfo activityInfo;
        if (this.f3894l != null && m549c()) {
            C8604b a = this.f3894l.m590a();
            ResolveInfo a2 = this.f3894l.m583a(a);
            if (f3883a.get() != null) {
                if (a != null && a2 != null && (activityInfo = a2.activityInfo) != null && activityInfo.packageName != null) {
                    valueCallback = f3883a.get();
                    str2 = str + a2.activityInfo.packageName;
                } else if (a != null) {
                    if (a.m568e()) {
                        valueCallback2 = f3883a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m566g();
                    } else if (a.m567f()) {
                        valueCallback2 = f3883a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m569d();
                    } else {
                        return;
                    }
                    sb.append(d);
                    valueCallback2.onReceiveValue(sb.toString());
                    return;
                } else {
                    valueCallback = f3883a.get();
                    str2 = str + ApiConstant.SEARCH_RESULT.OTHER;
                }
                valueCallback.onReceiveValue(str2);
            }
        }
    }

    /* renamed from: c */
    private Drawable m547c(String str) {
        Context context = getContext();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(context.getFilesDir(), str);
        if (!FileUtil.m407c(file)) {
            return null;
        }
        try {
            TbsLog.m394i("TBSActivityPicker", "load icon from: " + file.getAbsolutePath());
            return new BitmapDrawable(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m549c() {
        return TbsConfig.APP_QQ.equals(getContext().getApplicationContext().getPackageName());
    }

    /* renamed from: d */
    private void m546d() {
        String str;
        Drawable drawable;
        View$OnClickListenerC8601a aVar = this.f3894l;
        String str2 = null;
        C8604b a = aVar != null ? aVar.m590a() : null;
        SharedPreferences sharedPreferences = this.f3898p;
        if (sharedPreferences != null) {
            drawable = m547c(sharedPreferences.getString("key_tbs_recommend_icon_url", null));
            str = this.f3898p.getString("key_tbs_recommend_label", null);
            String string = this.f3898p.getString("key_tbs_recommend_description", null);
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
            drawable = C8610e.m543a("application_icon");
        }
        if (str == null) {
            str = "QQ浏览器";
        }
        if (str2 == null) {
            str2 = C8610e.m542b("x5_tbs_wechat_activity_picker_label_recommend");
        }
        this.f3894l = new View$OnClickListenerC8601a(getContext(), this.f3897o, new C8604b(getContext(), drawable, str, TbsConfig.APP_QB, str2), this.f3884b, a, this, this.f3889g);
        this.f3889g.setAdapter((ListAdapter) this.f3894l);
        m544e();
    }

    /* renamed from: e */
    private void m544e() {
        ListAdapter adapter = this.f3889g.getAdapter();
        if (adapter != null) {
            int i = 0;
            for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                View view = adapter.getView(i2, null, this.f3889g);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                i += view.getMeasuredHeight();
            }
            ViewGroup.LayoutParams layoutParams = this.f3902t.getLayoutParams();
            float a = C8605c.m564a(getContext());
            layoutParams.height = Double.valueOf(Math.max(Math.min(this.f3900r + i + this.f3899q, 0.9f * a), a * 0.5f)).intValue();
            this.f3902t.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public String m560a() {
        if (this.f3898p == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getTBSPickedDefaultBrowser: ");
        SharedPreferences sharedPreferences = this.f3898p;
        sb.append(sharedPreferences.getString("key_tbs_picked_default_browser_" + this.f3895m, null));
        TbsLog.m394i("TBSActivityPicker", sb.toString());
        SharedPreferences sharedPreferences2 = this.f3898p;
        return sharedPreferences2.getString("key_tbs_picked_default_browser_" + this.f3895m, null);
    }

    /* renamed from: a */
    public void m554a(String str) {
        SharedPreferences.Editor editor;
        TbsLog.m394i("TBSActivityPicker", "setTBSPickedDefaultBrowser:" + str);
        if (this.f3898p != null) {
            if (TextUtils.isEmpty(str)) {
                TbsLog.m394i("TBSActivityPicker", "paramString empty, remove: key_tbs_picked_default_browser_" + this.f3895m);
                SharedPreferences.Editor edit = this.f3898p.edit();
                editor = edit.remove("key_tbs_picked_default_browser_" + this.f3895m);
            } else {
                TbsLog.m394i("TBSActivityPicker", "paramString not empty, set: key_tbs_picked_default_browser_" + this.f3895m + "=" + str);
                SharedPreferences.Editor edit2 = this.f3898p.edit();
                StringBuilder sb = new StringBuilder();
                sb.append("key_tbs_picked_default_browser_");
                sb.append(this.f3895m);
                editor = edit2.putString(sb.toString(), str);
            }
            editor.commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m553a(boolean z) {
        Button button = this.f3891i;
        if (button != null) {
            button.setEnabled(z);
        }
        Button button2 = this.f3890h;
        if (button2 != null) {
            button2.setEnabled(z);
        }
        m550b("userMenuClickEvent:");
    }

    /* renamed from: b */
    public void m552b() {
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
        setContentView(m559a(getContext()));
        m546d();
        this.f3890h.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8604b a = DialogC8606d.this.f3894l.m590a();
                ResolveInfo a2 = DialogC8606d.this.f3894l.m583a(a);
                DialogC8606d.this.m550b("userClickAlwaysEvent:");
                if (a != null) {
                    if (a.m568e()) {
                        String g = a.m566g();
                        if (DialogC8606d.f3883a.get() != null) {
                            DialogC8606d.f3883a.get().onReceiveValue("extraMenuEvent:" + g);
                        }
                        DialogC8606d dVar = DialogC8606d.this;
                        dVar.m554a("extraMenuEvent:" + g);
                    } else if (a2 == null) {
                        DialogC8606d.this.m558a(a);
                    } else {
                        Intent intent = DialogC8606d.this.f3897o;
                        Context context = DialogC8606d.this.getContext();
                        String str = a2.activityInfo.packageName;
                        intent.setPackage(str);
                        if (TbsConfig.APP_QB.equals(str)) {
                            intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                            intent.putExtra("PosID", "4");
                        }
                        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                            intent.addFlags(1);
                        }
                        if (!TextUtils.isEmpty(DialogC8606d.this.f3896n)) {
                            intent.putExtra("big_brother_source_key", DialogC8606d.this.f3896n);
                        }
                        try {
                            context.startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (DialogC8606d.f3883a.get() != null) {
                            DialogC8606d.f3883a.get().onReceiveValue("always");
                        }
                        DialogC8606d.this.m554a(str);
                    }
                    DialogC8606d.this.dismiss();
                }
            }
        });
        this.f3891i.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8604b a = DialogC8606d.this.f3894l.m590a();
                ResolveInfo a2 = DialogC8606d.this.f3894l.m583a(a);
                DialogC8606d.this.m550b("userClickOnceEvent:");
                DialogC8606d.this.m554a("");
                if (a != null) {
                    if (!a.m568e()) {
                        if (a2 == null) {
                            DialogC8606d.this.m558a(a);
                        } else {
                            Intent intent = DialogC8606d.this.f3897o;
                            Context context = DialogC8606d.this.getContext();
                            String str = a2.activityInfo.packageName;
                            intent.setPackage(str);
                            if (TbsConfig.APP_QB.equals(str)) {
                                intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                                intent.putExtra("PosID", "4");
                            }
                            if (context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                                intent.addFlags(1);
                            }
                            if (!TextUtils.isEmpty(DialogC8606d.this.f3896n)) {
                                intent.putExtra("big_brother_source_key", DialogC8606d.this.f3896n);
                            }
                            try {
                                context.startActivity(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            if (DialogC8606d.f3883a.get() != null) {
                                DialogC8606d.f3883a.get().onReceiveValue("once");
                            }
                        }
                    } else if (DialogC8606d.this.m549c() && DialogC8606d.f3883a.get() != null) {
                        DialogC8606d.f3883a.get().onReceiveValue("extraMenuEvent:" + a.m566g());
                    }
                    DialogC8606d.this.dismiss();
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        m552b();
    }
}
