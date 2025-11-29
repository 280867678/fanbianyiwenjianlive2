package com.tencent.smtt.sdk.p034ui.dialog;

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
import com.google.android.exoplayer2.util.FlacStreamMetadata;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.p034ui.dialog.widget.C2656a;
import com.tencent.smtt.sdk.p034ui.dialog.widget.C2657b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.d */
/* loaded from: classes4.dex */
public class DialogC2651d extends Dialog {

    /* renamed from: a */
    public static WeakReference<ValueCallback<String>> f1854a;

    /* renamed from: b */
    public List<C2649b> f1855b;

    /* renamed from: g */
    public ListView f1860g;

    /* renamed from: h */
    public Button f1861h;

    /* renamed from: i */
    public Button f1862i;

    /* renamed from: k */
    public String f1864k;

    /* renamed from: l */
    public View$OnClickListenerC2646a f1865l;

    /* renamed from: m */
    public String f1866m;

    /* renamed from: n */
    public String f1867n;

    /* renamed from: o */
    public Intent f1868o;

    /* renamed from: p */
    public SharedPreferences f1869p;

    /* renamed from: s */
    public FrameLayout f1872s;

    /* renamed from: t */
    public LinearLayout f1873t;

    /* renamed from: j */
    public final String f1863j = "TBSActivityPicker";

    /* renamed from: c */
    public final String f1856c = "extraMenu";

    /* renamed from: d */
    public final String f1857d = "name";

    /* renamed from: e */
    public final String f1858e = "resource_id";

    /* renamed from: f */
    public final String f1859f = AppMeasurementSdk.ConditionalUserProperty.VALUE;

    /* renamed from: q */
    public int f1870q = 0;

    /* renamed from: r */
    public int f1871r = 0;

    public DialogC2651d(Context context, String str, Intent intent, Bundle bundle, ValueCallback<String> valueCallback, String str2, String str3) {
        super(context, 16973835);
        List<C2649b> list;
        List<C2649b> list2;
        this.f1866m = "*/*";
        String str4 = null;
        this.f1869p = null;
        this.f1867n = str3;
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        TbsLog.m215i("TBSActivityPicker", "acts.size(): " + queryIntentActivities.size());
        Bundle bundle2 = bundle != null ? bundle.getBundle("extraMenu") : null;
        if (bundle2 != null) {
            this.f1855b = new ArrayList();
            for (String str5 : bundle2.keySet()) {
                Bundle bundle3 = bundle2.getBundle(str5);
                if (bundle3 != null) {
                    String string = bundle3.getString("name", str4);
                    int i = bundle3.getInt("resource_id", -1);
                    String string2 = bundle3.getString(AppMeasurementSdk.ConditionalUserProperty.VALUE, str4);
                    if (!(string == null || i == -1 || string2 == null)) {
                        this.f1855b.add(new C2649b(getContext(), i, string, string2));
                    }
                }
                str4 = null;
            }
        } else {
            TbsLog.m215i("TBSActivityPicker", "no extra menu info in bundle");
        }
        if ((queryIntentActivities == null || queryIntentActivities.size() == 0) && (((list2 = this.f1855b) == null || list2.isEmpty()) && MttLoader.isBrowserInstalled(context))) {
            TbsLog.m215i("TBSActivityPicker", "no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && ((queryIntentActivities == null || queryIntentActivities.size() == 0) && ((list = this.f1855b) == null || list.isEmpty()))) {
            TbsLog.m215i("TBSActivityPicker", "package name equal to `com.tencent.rtxlite` but no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        this.f1864k = str;
        this.f1868o = intent;
        f1854a = new WeakReference<>(valueCallback);
        this.f1869p = context.getSharedPreferences(QbSdk.SHARE_PREFERENCES_NAME, 0);
        if (!TextUtils.isEmpty(str2)) {
            this.f1866m = str2;
        }
        TbsLog.m215i("TBSActivityPicker", "Intent:" + this.f1866m + " MineType:" + this.f1866m);
    }

    /* renamed from: a */
    private View m394a(Context context) {
        this.f1872s = new FrameLayout(context);
        this.f1873t = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Double.valueOf(C2650c.m399a(context) * 0.5f).intValue());
        layoutParams.gravity = 17;
        this.f1873t.setLayoutParams(layoutParams);
        this.f1873t.setOrientation(1);
        this.f1871r = C2650c.m398a(context, 72.0f);
        C2656a aVar = new C2656a(context, C2650c.m398a(context, 12.0f), C2650c.m396b(context, 35.0f), C2650c.m396b(context, 15.0f));
        aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f1871r));
        aVar.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC2651d.this.dismiss();
            }
        });
        this.f1873t.addView(aVar);
        ListView listView = new ListView(context);
        this.f1860g = listView;
        listView.setOverScrollMode(2);
        this.f1860g.setVerticalScrollBarEnabled(false);
        this.f1860g.setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 16;
        this.f1860g.setLayoutParams(layoutParams2);
        this.f1860g.setDividerHeight(0);
        this.f1873t.addView(this.f1860g);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f1870q = C2650c.m398a(context, 150.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, this.f1870q);
        layoutParams3.weight = 0.0f;
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setContentDescription("x5_tbs_activity_picker_btn_container");
        this.f1861h = new C2657b(context, C2650c.m398a(context, 12.0f), Color.parseColor("#EBEDF5"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, C2650c.m398a(context, 90.0f));
        layoutParams4.weight = 1.0f;
        layoutParams4.topMargin = C2650c.m398a(context, 30.0f);
        layoutParams4.bottomMargin = C2650c.m398a(context, 30.0f);
        layoutParams4.leftMargin = C2650c.m398a(context, 32.0f);
        layoutParams4.rightMargin = C2650c.m398a(context, 8.0f);
        this.f1861h.setLayoutParams(layoutParams4);
        this.f1861h.setText(C2655e.m377b("x5_tbs_wechat_activity_picker_label_always"));
        this.f1861h.setTextColor(Color.rgb(29, 29, 29));
        this.f1861h.setTextSize(0, C2650c.m398a(context, 34.0f));
        linearLayout.addView(this.f1861h);
        this.f1862i = new C2657b(context, C2650c.m398a(context, 12.0f), Color.parseColor("#00CAFC"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C2650c.m398a(context, 90.0f));
        layoutParams5.weight = 1.0f;
        layoutParams5.topMargin = C2650c.m398a(context, 30.0f);
        layoutParams5.bottomMargin = C2650c.m398a(context, 30.0f);
        layoutParams5.leftMargin = C2650c.m398a(context, 8.0f);
        layoutParams5.rightMargin = C2650c.m398a(context, 32.0f);
        this.f1862i.setLayoutParams(layoutParams5);
        this.f1862i.setText(C2655e.m377b("x5_tbs_wechat_activity_picker_label_once"));
        this.f1862i.setTextColor(Color.rgb(255, 255, 255));
        this.f1862i.setTextSize(0, C2650c.m398a(context, 34.0f));
        linearLayout.addView(this.f1862i);
        this.f1873t.addView(linearLayout);
        this.f1872s.addView(this.f1873t);
        return this.f1872s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m393a(C2649b bVar) {
        if (!bVar.m402f()) {
            return;
        }
        if (!m384c() || f1854a.get() == null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11041"));
            intent.addFlags(268435456);
            getContext().startActivity(intent);
            return;
        }
        f1854a.get().onReceiveValue("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11047");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m385b(String str) {
        String str2;
        ValueCallback<String> valueCallback;
        ValueCallback<String> valueCallback2;
        StringBuilder sb;
        String d;
        ActivityInfo activityInfo;
        if (this.f1865l != null && m384c()) {
            C2649b a = this.f1865l.m425a();
            ResolveInfo a2 = this.f1865l.m418a(a);
            if (f1854a.get() != null) {
                if (a != null && a2 != null && (activityInfo = a2.activityInfo) != null && activityInfo.packageName != null) {
                    valueCallback = f1854a.get();
                    str2 = str + a2.activityInfo.packageName;
                } else if (a != null) {
                    if (a.m403e()) {
                        valueCallback2 = f1854a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m401g();
                    } else if (a.m402f()) {
                        valueCallback2 = f1854a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m404d();
                    } else {
                        return;
                    }
                    sb.append(d);
                    valueCallback2.onReceiveValue(sb.toString());
                    return;
                } else {
                    valueCallback = f1854a.get();
                    str2 = str + "other";
                }
                valueCallback.onReceiveValue(str2);
            }
        }
    }

    /* renamed from: c */
    private Drawable m382c(String str) {
        Context context = getContext();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(context.getFilesDir(), str);
        if (!FileUtil.m230c(file)) {
            return null;
        }
        try {
            TbsLog.m215i("TBSActivityPicker", "load icon from: " + file.getAbsolutePath());
            return new BitmapDrawable(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m384c() {
        String[] strArr = {TbsConfig.APP_QQ, "com.tencent.tim"};
        String packageName = getContext().getApplicationContext().getPackageName();
        for (int i = 0; i < 2; i++) {
            if (strArr[i].equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private void m381d() {
        String str;
        String str2;
        View$OnClickListenerC2646a aVar = this.f1865l;
        Drawable drawable = null;
        C2649b a = aVar != null ? aVar.m425a() : null;
        SharedPreferences sharedPreferences = this.f1869p;
        if (sharedPreferences != null) {
            drawable = m382c(sharedPreferences.getString("key_tbs_recommend_icon_url", null));
            str2 = this.f1869p.getString("key_tbs_recommend_label", null);
            str = this.f1869p.getString("key_tbs_recommend_description", null);
            if (TextUtils.isEmpty(str2)) {
                str2 = null;
            }
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
        } else {
            str2 = null;
            str = null;
        }
        if (drawable == null) {
            drawable = C2655e.m378a("application_icon");
        }
        Drawable drawable2 = drawable;
        if (str2 == null) {
            str2 = "QQ浏览器";
        }
        String str3 = str2;
        if (str == null) {
            str = C2655e.m377b("x5_tbs_wechat_activity_picker_label_recommend");
        }
        View$OnClickListenerC2646a aVar2 = new View$OnClickListenerC2646a(getContext(), this.f1868o, new C2649b(getContext(), drawable2, str3, TbsConfig.APP_QB, str), this.f1855b, a, this, this.f1860g);
        this.f1865l = aVar2;
        this.f1860g.setAdapter((ListAdapter) aVar2);
        m379e();
    }

    /* renamed from: e */
    private void m379e() {
        ListAdapter adapter = this.f1860g.getAdapter();
        if (adapter != null) {
            int i = 0;
            for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                View view = adapter.getView(i2, null, this.f1860g);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                i += view.getMeasuredHeight();
            }
            ViewGroup.LayoutParams layoutParams = this.f1873t.getLayoutParams();
            float a = C2650c.m399a(getContext());
            layoutParams.height = Double.valueOf(Math.max(Math.min(this.f1871r + i + this.f1870q, 0.9f * a), a * 0.5f)).intValue();
            this.f1873t.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public String m395a() {
        if (this.f1869p == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getTBSPickedDefaultBrowser: ");
        SharedPreferences sharedPreferences = this.f1869p;
        sb.append(sharedPreferences.getString("key_tbs_picked_default_browser_" + this.f1866m, null));
        TbsLog.m215i("TBSActivityPicker", sb.toString());
        SharedPreferences sharedPreferences2 = this.f1869p;
        return sharedPreferences2.getString("key_tbs_picked_default_browser_" + this.f1866m, null);
    }

    /* renamed from: a */
    public void m389a(String str) {
        SharedPreferences.Editor editor;
        TbsLog.m215i("TBSActivityPicker", "setTBSPickedDefaultBrowser:" + str);
        if (this.f1869p != null) {
            if (TextUtils.isEmpty(str)) {
                TbsLog.m215i("TBSActivityPicker", "paramString empty, remove: key_tbs_picked_default_browser_" + this.f1866m);
                SharedPreferences.Editor edit = this.f1869p.edit();
                editor = edit.remove("key_tbs_picked_default_browser_" + this.f1866m);
            } else {
                TbsLog.m215i("TBSActivityPicker", "paramString not empty, set: key_tbs_picked_default_browser_" + this.f1866m + FlacStreamMetadata.SEPARATOR + str);
                SharedPreferences.Editor edit2 = this.f1869p.edit();
                StringBuilder sb = new StringBuilder();
                sb.append("key_tbs_picked_default_browser_");
                sb.append(this.f1866m);
                editor = edit2.putString(sb.toString(), str);
            }
            editor.commit();
        }
    }

    /* renamed from: a */
    public void m388a(boolean z) {
        Button button = this.f1862i;
        if (button != null) {
            button.setEnabled(z);
        }
        Button button2 = this.f1861h;
        if (button2 != null) {
            button2.setEnabled(z);
        }
        m385b("userMenuClickEvent:");
    }

    /* renamed from: b */
    public void m387b() {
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
        setContentView(m394a(getContext()));
        m381d();
        this.f1861h.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C2649b a = DialogC2651d.this.f1865l.m425a();
                ResolveInfo a2 = DialogC2651d.this.f1865l.m418a(a);
                DialogC2651d.this.m385b("userClickAlwaysEvent:");
                if (a != null) {
                    if (a.m403e()) {
                        String g = a.m401g();
                        if (DialogC2651d.f1854a.get() != null) {
                            DialogC2651d.f1854a.get().onReceiveValue("extraMenuEvent:" + g);
                        }
                        DialogC2651d dVar = DialogC2651d.this;
                        dVar.m389a("extraMenuEvent:" + g);
                    } else if (a2 == null) {
                        DialogC2651d.this.m393a(a);
                    } else {
                        Intent intent = DialogC2651d.this.f1868o;
                        Context context = DialogC2651d.this.getContext();
                        String str = a2.activityInfo.packageName;
                        intent.setPackage(str);
                        if (TbsConfig.APP_QB.equals(str)) {
                            intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                            intent.putExtra("PosID", "4");
                        }
                        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                            intent.addFlags(1);
                        }
                        if (!TextUtils.isEmpty(DialogC2651d.this.f1867n)) {
                            intent.putExtra("big_brother_source_key", DialogC2651d.this.f1867n);
                        }
                        try {
                            context.startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (DialogC2651d.f1854a.get() != null) {
                            DialogC2651d.f1854a.get().onReceiveValue("always");
                        }
                        DialogC2651d.this.m389a(str);
                    }
                    DialogC2651d.this.dismiss();
                }
            }
        });
        this.f1862i.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C2649b a = DialogC2651d.this.f1865l.m425a();
                ResolveInfo a2 = DialogC2651d.this.f1865l.m418a(a);
                DialogC2651d.this.m385b("userClickOnceEvent:");
                DialogC2651d.this.m389a("");
                if (a != null) {
                    if (!a.m403e()) {
                        if (a2 == null) {
                            DialogC2651d.this.m393a(a);
                        } else {
                            Intent intent = DialogC2651d.this.f1868o;
                            Context context = DialogC2651d.this.getContext();
                            String str = a2.activityInfo.packageName;
                            intent.setPackage(str);
                            if (TbsConfig.APP_QB.equals(str)) {
                                intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                                intent.putExtra("PosID", "4");
                            }
                            if (context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                                intent.addFlags(1);
                            }
                            if (!TextUtils.isEmpty(DialogC2651d.this.f1867n)) {
                                intent.putExtra("big_brother_source_key", DialogC2651d.this.f1867n);
                            }
                            try {
                                context.startActivity(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            if (DialogC2651d.f1854a.get() != null) {
                                DialogC2651d.f1854a.get().onReceiveValue("once");
                            }
                        }
                    } else if (DialogC2651d.this.m384c() && DialogC2651d.f1854a.get() != null) {
                        DialogC2651d.f1854a.get().onReceiveValue("extraMenuEvent:" + a.m401g());
                    }
                    DialogC2651d.this.dismiss();
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        m387b();
    }
}
