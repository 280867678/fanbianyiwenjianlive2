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
import com.tencent.smtt.sdk.p129ui.dialog.widget.C8605a;
import com.tencent.smtt.sdk.p129ui.dialog.widget.C8606b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.d */
/* loaded from: classes12.dex */
public class DialogC8600d extends Dialog {

    /* renamed from: a */
    static WeakReference<ValueCallback<String>> f3885a;

    /* renamed from: b */
    protected List<C8598b> f3886b;

    /* renamed from: g */
    private ListView f3891g;

    /* renamed from: h */
    private Button f3892h;

    /* renamed from: i */
    private Button f3893i;

    /* renamed from: k */
    private String f3895k;

    /* renamed from: l */
    private View$OnClickListenerC8595a f3896l;

    /* renamed from: m */
    private String f3897m;

    /* renamed from: n */
    private String f3898n;

    /* renamed from: o */
    private Intent f3899o;

    /* renamed from: p */
    private SharedPreferences f3900p;

    /* renamed from: s */
    private FrameLayout f3903s;

    /* renamed from: t */
    private LinearLayout f3904t;

    /* renamed from: j */
    private final String f3894j = "TBSActivityPicker";

    /* renamed from: c */
    protected final String f3887c = "extraMenu";

    /* renamed from: d */
    protected final String f3888d = "name";

    /* renamed from: e */
    protected final String f3889e = "resource_id";

    /* renamed from: f */
    protected final String f3890f = "value";

    /* renamed from: q */
    private int f3901q = 0;

    /* renamed from: r */
    private int f3902r = 0;

    public DialogC8600d(Context context, String str, Intent intent, Bundle bundle, ValueCallback<String> valueCallback, String str2, String str3) {
        super(context, 16973835);
        List<C8598b> list;
        List<C8598b> list2;
        this.f3897m = "*/*";
        String str4 = null;
        this.f3900p = null;
        this.f3898n = str3;
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        TbsLog.m521i("TBSActivityPicker", "acts.size(): " + queryIntentActivities.size());
        Bundle bundle2 = bundle != null ? bundle.getBundle("extraMenu") : null;
        if (bundle2 != null) {
            this.f3886b = new ArrayList();
            for (String str5 : bundle2.keySet()) {
                Bundle bundle3 = bundle2.getBundle(str5);
                if (bundle3 != null) {
                    String string = bundle3.getString("name", str4);
                    int i = bundle3.getInt("resource_id", -1);
                    String string2 = bundle3.getString("value", str4);
                    if (!(string == null || i == -1 || string2 == null)) {
                        this.f3886b.add(new C8598b(getContext(), i, string, string2));
                    }
                }
                str4 = null;
            }
        } else {
            TbsLog.m521i("TBSActivityPicker", "no extra menu info in bundle");
        }
        if ((queryIntentActivities == null || queryIntentActivities.size() == 0) && (((list2 = this.f3886b) == null || list2.isEmpty()) && MttLoader.isBrowserInstalled(context))) {
            TbsLog.m521i("TBSActivityPicker", "no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && ((queryIntentActivities == null || queryIntentActivities.size() == 0) && ((list = this.f3886b) == null || list.isEmpty()))) {
            TbsLog.m521i("TBSActivityPicker", "package name equal to `com.tencent.rtxlite` but no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        this.f3895k = str;
        this.f3899o = intent;
        f3885a = new WeakReference<>(valueCallback);
        this.f3900p = context.getSharedPreferences(QbSdk.SHARE_PREFERENCES_NAME, 0);
        if (!TextUtils.isEmpty(str2)) {
            this.f3897m = str2;
        }
        TbsLog.m521i("TBSActivityPicker", "Intent:" + this.f3897m + " MineType:" + this.f3897m);
    }

    /* renamed from: a */
    private View m686a(Context context) {
        this.f3903s = new FrameLayout(context);
        this.f3904t = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Double.valueOf(C8599c.m691a(context) * 0.5f).intValue());
        layoutParams.gravity = 17;
        this.f3904t.setLayoutParams(layoutParams);
        this.f3904t.setOrientation(1);
        this.f3902r = C8599c.m690a(context, 72.0f);
        C8605a aVar = new C8605a(context, C8599c.m690a(context, 12.0f), C8599c.m688b(context, 35.0f), C8599c.m688b(context, 15.0f));
        aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f3902r));
        aVar.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC8600d.this.dismiss();
            }
        });
        this.f3904t.addView(aVar);
        this.f3891g = new ListView(context);
        this.f3891g.setOverScrollMode(2);
        this.f3891g.setVerticalScrollBarEnabled(false);
        this.f3891g.setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 16;
        this.f3891g.setLayoutParams(layoutParams2);
        this.f3891g.setDividerHeight(0);
        this.f3904t.addView(this.f3891g);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f3901q = C8599c.m690a(context, 150.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, this.f3901q);
        layoutParams3.weight = 0.0f;
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setContentDescription("x5_tbs_activity_picker_btn_container");
        this.f3892h = new C8606b(context, C8599c.m690a(context, 12.0f), Color.parseColor("#EBEDF5"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, C8599c.m690a(context, 90.0f));
        layoutParams4.weight = 1.0f;
        layoutParams4.topMargin = C8599c.m690a(context, 30.0f);
        layoutParams4.bottomMargin = C8599c.m690a(context, 30.0f);
        layoutParams4.leftMargin = C8599c.m690a(context, 32.0f);
        layoutParams4.rightMargin = C8599c.m690a(context, 8.0f);
        this.f3892h.setLayoutParams(layoutParams4);
        this.f3892h.setText(C8604e.m669b("x5_tbs_wechat_activity_picker_label_always"));
        this.f3892h.setTextColor(Color.rgb(29, 29, 29));
        this.f3892h.setTextSize(0, C8599c.m690a(context, 34.0f));
        linearLayout.addView(this.f3892h);
        this.f3893i = new C8606b(context, C8599c.m690a(context, 12.0f), Color.parseColor("#00CAFC"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C8599c.m690a(context, 90.0f));
        layoutParams5.weight = 1.0f;
        layoutParams5.topMargin = C8599c.m690a(context, 30.0f);
        layoutParams5.bottomMargin = C8599c.m690a(context, 30.0f);
        layoutParams5.leftMargin = C8599c.m690a(context, 8.0f);
        layoutParams5.rightMargin = C8599c.m690a(context, 32.0f);
        this.f3893i.setLayoutParams(layoutParams5);
        this.f3893i.setText(C8604e.m669b("x5_tbs_wechat_activity_picker_label_once"));
        this.f3893i.setTextColor(Color.rgb(255, 255, 255));
        this.f3893i.setTextSize(0, C8599c.m690a(context, 34.0f));
        linearLayout.addView(this.f3893i);
        this.f3904t.addView(linearLayout);
        this.f3903s.addView(this.f3904t);
        return this.f3903s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m685a(C8598b bVar) {
        if (!bVar.m694f()) {
            return;
        }
        if (!m676c() || f3885a.get() == null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11041"));
            intent.addFlags(268435456);
            getContext().startActivity(intent);
            return;
        }
        f3885a.get().onReceiveValue("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11047");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m677b(String str) {
        String str2;
        ValueCallback<String> valueCallback;
        ValueCallback<String> valueCallback2;
        StringBuilder sb;
        String d;
        ActivityInfo activityInfo;
        if (this.f3896l != null && m676c()) {
            C8598b a = this.f3896l.m717a();
            ResolveInfo a2 = this.f3896l.m710a(a);
            if (f3885a.get() != null) {
                if (a != null && a2 != null && (activityInfo = a2.activityInfo) != null && activityInfo.packageName != null) {
                    valueCallback = f3885a.get();
                    str2 = str + a2.activityInfo.packageName;
                } else if (a != null) {
                    if (a.m695e()) {
                        valueCallback2 = f3885a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m693g();
                    } else if (a.m694f()) {
                        valueCallback2 = f3885a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m696d();
                    } else {
                        return;
                    }
                    sb.append(d);
                    valueCallback2.onReceiveValue(sb.toString());
                    return;
                } else {
                    valueCallback = f3885a.get();
                    str2 = str + ApiConstant.SEARCH_RESULT.OTHER;
                }
                valueCallback.onReceiveValue(str2);
            }
        }
    }

    /* renamed from: c */
    private Drawable m674c(String str) {
        Context context = getContext();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(context.getFilesDir(), str);
        if (!FileUtil.m534c(file)) {
            return null;
        }
        try {
            TbsLog.m521i("TBSActivityPicker", "load icon from: " + file.getAbsolutePath());
            return new BitmapDrawable(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m676c() {
        return TbsConfig.APP_QQ.equals(getContext().getApplicationContext().getPackageName());
    }

    /* renamed from: d */
    private void m673d() {
        String str;
        Drawable drawable;
        View$OnClickListenerC8595a aVar = this.f3896l;
        String str2 = null;
        C8598b a = aVar != null ? aVar.m717a() : null;
        SharedPreferences sharedPreferences = this.f3900p;
        if (sharedPreferences != null) {
            drawable = m674c(sharedPreferences.getString("key_tbs_recommend_icon_url", null));
            str = this.f3900p.getString("key_tbs_recommend_label", null);
            String string = this.f3900p.getString("key_tbs_recommend_description", null);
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
            drawable = C8604e.m670a("application_icon");
        }
        Drawable drawable2 = drawable;
        if (str == null) {
            str = "QQ浏览器";
        }
        String str3 = str;
        if (str2 == null) {
            str2 = C8604e.m669b("x5_tbs_wechat_activity_picker_label_recommend");
        }
        this.f3896l = new View$OnClickListenerC8595a(getContext(), this.f3899o, new C8598b(getContext(), drawable2, str3, TbsConfig.APP_QB, str2), this.f3886b, a, this, this.f3891g);
        this.f3891g.setAdapter((ListAdapter) this.f3896l);
        m671e();
    }

    /* renamed from: e */
    private void m671e() {
        ListAdapter adapter = this.f3891g.getAdapter();
        if (adapter != null) {
            int i = 0;
            for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                View view = adapter.getView(i2, null, this.f3891g);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                i += view.getMeasuredHeight();
            }
            ViewGroup.LayoutParams layoutParams = this.f3904t.getLayoutParams();
            float a = C8599c.m691a(getContext());
            layoutParams.height = Double.valueOf(Math.max(Math.min(this.f3902r + i + this.f3901q, 0.9f * a), a * 0.5f)).intValue();
            this.f3904t.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public String m687a() {
        if (this.f3900p == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getTBSPickedDefaultBrowser: ");
        SharedPreferences sharedPreferences = this.f3900p;
        sb.append(sharedPreferences.getString("key_tbs_picked_default_browser_" + this.f3897m, null));
        TbsLog.m521i("TBSActivityPicker", sb.toString());
        SharedPreferences sharedPreferences2 = this.f3900p;
        return sharedPreferences2.getString("key_tbs_picked_default_browser_" + this.f3897m, null);
    }

    /* renamed from: a */
    public void m681a(String str) {
        SharedPreferences.Editor editor;
        TbsLog.m521i("TBSActivityPicker", "setTBSPickedDefaultBrowser:" + str);
        if (this.f3900p != null) {
            if (TextUtils.isEmpty(str)) {
                TbsLog.m521i("TBSActivityPicker", "paramString empty, remove: key_tbs_picked_default_browser_" + this.f3897m);
                SharedPreferences.Editor edit = this.f3900p.edit();
                editor = edit.remove("key_tbs_picked_default_browser_" + this.f3897m);
            } else {
                TbsLog.m521i("TBSActivityPicker", "paramString not empty, set: key_tbs_picked_default_browser_" + this.f3897m + "=" + str);
                SharedPreferences.Editor edit2 = this.f3900p.edit();
                StringBuilder sb = new StringBuilder();
                sb.append("key_tbs_picked_default_browser_");
                sb.append(this.f3897m);
                editor = edit2.putString(sb.toString(), str);
            }
            editor.commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m680a(boolean z) {
        Button button = this.f3893i;
        if (button != null) {
            button.setEnabled(z);
        }
        Button button2 = this.f3892h;
        if (button2 != null) {
            button2.setEnabled(z);
        }
        m677b("userMenuClickEvent:");
    }

    /* renamed from: b */
    public void m679b() {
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
        setContentView(m686a(getContext()));
        m673d();
        this.f3892h.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8598b a = DialogC8600d.this.f3896l.m717a();
                ResolveInfo a2 = DialogC8600d.this.f3896l.m710a(a);
                DialogC8600d.this.m677b("userClickAlwaysEvent:");
                if (a != null) {
                    if (a.m695e()) {
                        String g = a.m693g();
                        if (DialogC8600d.f3885a.get() != null) {
                            DialogC8600d.f3885a.get().onReceiveValue("extraMenuEvent:" + g);
                        }
                        DialogC8600d dVar = DialogC8600d.this;
                        dVar.m681a("extraMenuEvent:" + g);
                    } else if (a2 == null) {
                        DialogC8600d.this.m685a(a);
                    } else {
                        Intent intent = DialogC8600d.this.f3899o;
                        Context context = DialogC8600d.this.getContext();
                        String str = a2.activityInfo.packageName;
                        intent.setPackage(str);
                        if (TbsConfig.APP_QB.equals(str)) {
                            intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                            intent.putExtra("PosID", "4");
                        }
                        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                            intent.addFlags(1);
                        }
                        if (!TextUtils.isEmpty(DialogC8600d.this.f3898n)) {
                            intent.putExtra("big_brother_source_key", DialogC8600d.this.f3898n);
                        }
                        try {
                            context.startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (DialogC8600d.f3885a.get() != null) {
                            DialogC8600d.f3885a.get().onReceiveValue("always");
                        }
                        DialogC8600d.this.m681a(str);
                    }
                    DialogC8600d.this.dismiss();
                }
            }
        });
        this.f3893i.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C8598b a = DialogC8600d.this.f3896l.m717a();
                ResolveInfo a2 = DialogC8600d.this.f3896l.m710a(a);
                DialogC8600d.this.m677b("userClickOnceEvent:");
                DialogC8600d.this.m681a("");
                if (a != null) {
                    if (!a.m695e()) {
                        if (a2 == null) {
                            DialogC8600d.this.m685a(a);
                        } else {
                            Intent intent = DialogC8600d.this.f3899o;
                            Context context = DialogC8600d.this.getContext();
                            String str = a2.activityInfo.packageName;
                            intent.setPackage(str);
                            if (TbsConfig.APP_QB.equals(str)) {
                                intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                                intent.putExtra("PosID", "4");
                            }
                            if (context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                                intent.addFlags(1);
                            }
                            if (!TextUtils.isEmpty(DialogC8600d.this.f3898n)) {
                                intent.putExtra("big_brother_source_key", DialogC8600d.this.f3898n);
                            }
                            try {
                                context.startActivity(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            if (DialogC8600d.f3885a.get() != null) {
                                DialogC8600d.f3885a.get().onReceiveValue("once");
                            }
                        }
                    } else if (DialogC8600d.this.m676c() && DialogC8600d.f3885a.get() != null) {
                        DialogC8600d.f3885a.get().onReceiveValue("extraMenuEvent:" + a.m693g());
                    }
                    DialogC8600d.this.dismiss();
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        m679b();
    }
}
