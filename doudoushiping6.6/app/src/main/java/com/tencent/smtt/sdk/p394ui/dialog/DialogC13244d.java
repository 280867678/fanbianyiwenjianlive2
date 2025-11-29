package com.tencent.smtt.sdk.p394ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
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
import cd.AbstractC23039;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.p394ui.dialog.widget.C13249a;
import com.tencent.smtt.sdk.p394ui.dialog.widget.C13250b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.d */
/* loaded from: classes3.dex */
public class DialogC13244d extends Dialog {

    /* renamed from: a */
    static WeakReference<ValueCallback<String>> f46340a;

    /* renamed from: b */
    protected List<C13242b> f46341b;

    /* renamed from: g */
    private ListView f46346g;

    /* renamed from: h */
    private Button f46347h;

    /* renamed from: i */
    private Button f46348i;

    /* renamed from: k */
    private String f46350k;

    /* renamed from: l */
    private View$OnClickListenerC13239a f46351l;

    /* renamed from: m */
    private String f46352m;

    /* renamed from: n */
    private String f46353n;

    /* renamed from: o */
    private Intent f46354o;

    /* renamed from: p */
    private SharedPreferences f46355p;

    /* renamed from: s */
    private FrameLayout f46358s;

    /* renamed from: t */
    private LinearLayout f46359t;

    /* renamed from: j */
    private final String f46349j = "TBSActivityPicker";

    /* renamed from: c */
    protected final String f46342c = "extraMenu";

    /* renamed from: d */
    protected final String f46343d = "name";

    /* renamed from: e */
    protected final String f46344e = "resource_id";

    /* renamed from: f */
    protected final String f46345f = "value";

    /* renamed from: q */
    private int f46356q = 0;

    /* renamed from: r */
    private int f46357r = 0;

    public DialogC13244d(Context context, String str, Intent intent, Bundle bundle, ValueCallback<String> valueCallback, String str2, String str3) {
        super(context, 16973835);
        List<C13242b> list;
        List<C13242b> list2;
        this.f46352m = AbstractC23039.f69749;
        String str4 = null;
        this.f46355p = null;
        this.f46353n = str3;
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        TbsLog.m26595i("TBSActivityPicker", "acts.size(): " + queryIntentActivities.size());
        Bundle bundle2 = bundle != null ? bundle.getBundle("extraMenu") : null;
        if (bundle2 != null) {
            this.f46341b = new ArrayList();
            for (String str5 : bundle2.keySet()) {
                Bundle bundle3 = bundle2.getBundle(str5);
                if (bundle3 != null) {
                    String string = bundle3.getString("name", str4);
                    int i = bundle3.getInt("resource_id", -1);
                    String string2 = bundle3.getString("value", str4);
                    if (!(string == null || i == -1 || string2 == null)) {
                        this.f46341b.add(new C13242b(getContext(), i, string, string2));
                    }
                }
                str4 = null;
            }
        } else {
            TbsLog.m26595i("TBSActivityPicker", "no extra menu info in bundle");
        }
        if ((queryIntentActivities == null || queryIntentActivities.size() == 0) && (((list2 = this.f46341b) == null || list2.isEmpty()) && MttLoader.isBrowserInstalled(context))) {
            TbsLog.m26595i("TBSActivityPicker", "no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && ((queryIntentActivities == null || queryIntentActivities.size() == 0) && ((list = this.f46341b) == null || list.isEmpty()))) {
            TbsLog.m26595i("TBSActivityPicker", "package name equal to `com.tencent.rtxlite` but no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        this.f46350k = str;
        this.f46354o = intent;
        f46340a = new WeakReference<>(valueCallback);
        this.f46355p = context.getSharedPreferences(QbSdk.SHARE_PREFERENCES_NAME, 0);
        if (!TextUtils.isEmpty(str2)) {
            this.f46352m = str2;
        }
        TbsLog.m26595i("TBSActivityPicker", "Intent:" + this.f46352m + " MineType:" + this.f46352m);
    }

    /* renamed from: a */
    private View m26760a(Context context) {
        this.f46358s = new FrameLayout(context);
        this.f46359t = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Double.valueOf(C13243c.m26765a(context) * 0.5f).intValue());
        layoutParams.gravity = 17;
        this.f46359t.setLayoutParams(layoutParams);
        this.f46359t.setOrientation(1);
        this.f46357r = C13243c.m26764a(context, 72.0f);
        C13249a aVar = new C13249a(context, C13243c.m26764a(context, 12.0f), C13243c.m26762b(context, 35.0f), C13243c.m26762b(context, 15.0f));
        aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f46357r));
        aVar.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC13244d.this.dismiss();
            }
        });
        this.f46359t.addView(aVar);
        this.f46346g = new ListView(context);
        this.f46346g.setOverScrollMode(2);
        this.f46346g.setVerticalScrollBarEnabled(false);
        this.f46346g.setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 16;
        this.f46346g.setLayoutParams(layoutParams2);
        this.f46346g.setDividerHeight(0);
        this.f46359t.addView(this.f46346g);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f46356q = C13243c.m26764a(context, 150.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, this.f46356q);
        layoutParams3.weight = 0.0f;
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setContentDescription("x5_tbs_activity_picker_btn_container");
        this.f46347h = new C13250b(context, C13243c.m26764a(context, 12.0f), Color.parseColor("#EBEDF5"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, C13243c.m26764a(context, 90.0f));
        layoutParams4.weight = 1.0f;
        layoutParams4.topMargin = C13243c.m26764a(context, 30.0f);
        layoutParams4.bottomMargin = C13243c.m26764a(context, 30.0f);
        layoutParams4.leftMargin = C13243c.m26764a(context, 32.0f);
        layoutParams4.rightMargin = C13243c.m26764a(context, 8.0f);
        this.f46347h.setLayoutParams(layoutParams4);
        this.f46347h.setText(C13248e.m26743b("x5_tbs_wechat_activity_picker_label_always"));
        this.f46347h.setTextColor(Color.rgb(29, 29, 29));
        this.f46347h.setTextSize(0, C13243c.m26764a(context, 34.0f));
        linearLayout.addView(this.f46347h);
        this.f46348i = new C13250b(context, C13243c.m26764a(context, 12.0f), Color.parseColor("#00CAFC"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C13243c.m26764a(context, 90.0f));
        layoutParams5.weight = 1.0f;
        layoutParams5.topMargin = C13243c.m26764a(context, 30.0f);
        layoutParams5.bottomMargin = C13243c.m26764a(context, 30.0f);
        layoutParams5.leftMargin = C13243c.m26764a(context, 8.0f);
        layoutParams5.rightMargin = C13243c.m26764a(context, 32.0f);
        this.f46348i.setLayoutParams(layoutParams5);
        this.f46348i.setText(C13248e.m26743b("x5_tbs_wechat_activity_picker_label_once"));
        this.f46348i.setTextColor(Color.rgb(255, 255, 255));
        this.f46348i.setTextSize(0, C13243c.m26764a(context, 34.0f));
        linearLayout.addView(this.f46348i);
        this.f46359t.addView(linearLayout);
        this.f46358s.addView(this.f46359t);
        return this.f46358s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26759a(C13242b bVar) {
        if (!bVar.m26768f()) {
            return;
        }
        if (!m26750c() || f46340a.get() == null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11041"));
            intent.addFlags(C16398a.f51297ad);
            getContext().startActivity(intent);
            return;
        }
        f46340a.get().onReceiveValue("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11047");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m26751b(String str) {
        String str2;
        ValueCallback<String> valueCallback;
        ValueCallback<String> valueCallback2;
        StringBuilder sb;
        String d;
        if (this.f46351l != null && m26750c()) {
            C13242b a = this.f46351l.m26791a();
            ResolveInfo a2 = this.f46351l.m26784a(a);
            if (f46340a.get() != null) {
                if (a != null && a2 != null && a2.activityInfo != null && a2.activityInfo.packageName != null) {
                    valueCallback = f46340a.get();
                    str2 = str + a2.activityInfo.packageName;
                } else if (a != null) {
                    if (a.m26769e()) {
                        valueCallback2 = f46340a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m26767g();
                    } else if (a.m26768f()) {
                        valueCallback2 = f46340a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m26770d();
                    } else {
                        return;
                    }
                    sb.append(d);
                    valueCallback2.onReceiveValue(sb.toString());
                    return;
                } else {
                    valueCallback = f46340a.get();
                    str2 = str + "other";
                }
                valueCallback.onReceiveValue(str2);
            }
        }
    }

    /* renamed from: c */
    private Drawable m26748c(String str) {
        Context context = getContext();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(context.getFilesDir(), str);
        if (!FileUtil.m26608c(file)) {
            return null;
        }
        try {
            TbsLog.m26595i("TBSActivityPicker", "load icon from: " + file.getAbsolutePath());
            return new BitmapDrawable(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m26750c() {
        return TbsConfig.APP_QQ.equals(getContext().getApplicationContext().getPackageName());
    }

    /* renamed from: d */
    private void m26747d() {
        String str;
        Drawable drawable;
        View$OnClickListenerC13239a aVar = this.f46351l;
        String str2 = null;
        C13242b a = aVar != null ? aVar.m26791a() : null;
        SharedPreferences sharedPreferences = this.f46355p;
        if (sharedPreferences != null) {
            drawable = m26748c(sharedPreferences.getString("key_tbs_recommend_icon_url", null));
            str = this.f46355p.getString("key_tbs_recommend_label", null);
            String string = this.f46355p.getString("key_tbs_recommend_description", null);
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
            drawable = C13248e.m26744a("application_icon");
        }
        Drawable drawable2 = drawable;
        if (str == null) {
            str = "QQ浏览器";
        }
        String str3 = str;
        if (str2 == null) {
            str2 = C13248e.m26743b("x5_tbs_wechat_activity_picker_label_recommend");
        }
        this.f46351l = new View$OnClickListenerC13239a(getContext(), this.f46354o, new C13242b(getContext(), drawable2, str3, TbsConfig.APP_QB, str2), this.f46341b, a, this, this.f46346g);
        this.f46346g.setAdapter((ListAdapter) this.f46351l);
        m26745e();
    }

    /* renamed from: e */
    private void m26745e() {
        ListAdapter adapter = this.f46346g.getAdapter();
        if (adapter != null) {
            int i = 0;
            for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                View view = adapter.getView(i2, null, this.f46346g);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                i += view.getMeasuredHeight();
            }
            ViewGroup.LayoutParams layoutParams = this.f46359t.getLayoutParams();
            float a = C13243c.m26765a(getContext());
            layoutParams.height = Double.valueOf(Math.max(Math.min(this.f46357r + i + this.f46356q, 0.9f * a), a * 0.5f)).intValue();
            this.f46359t.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public String m26761a() {
        if (this.f46355p == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getTBSPickedDefaultBrowser: ");
        SharedPreferences sharedPreferences = this.f46355p;
        sb.append(sharedPreferences.getString("key_tbs_picked_default_browser_" + this.f46352m, null));
        TbsLog.m26595i("TBSActivityPicker", sb.toString());
        SharedPreferences sharedPreferences2 = this.f46355p;
        return sharedPreferences2.getString("key_tbs_picked_default_browser_" + this.f46352m, null);
    }

    /* renamed from: a */
    public void m26755a(String str) {
        SharedPreferences.Editor editor;
        TbsLog.m26595i("TBSActivityPicker", "setTBSPickedDefaultBrowser:" + str);
        if (this.f46355p != null) {
            if (TextUtils.isEmpty(str)) {
                TbsLog.m26595i("TBSActivityPicker", "paramString empty, remove: key_tbs_picked_default_browser_" + this.f46352m);
                SharedPreferences.Editor edit = this.f46355p.edit();
                editor = edit.remove("key_tbs_picked_default_browser_" + this.f46352m);
            } else {
                TbsLog.m26595i("TBSActivityPicker", "paramString not empty, set: key_tbs_picked_default_browser_" + this.f46352m + "=" + str);
                SharedPreferences.Editor edit2 = this.f46355p.edit();
                StringBuilder sb = new StringBuilder();
                sb.append("key_tbs_picked_default_browser_");
                sb.append(this.f46352m);
                editor = edit2.putString(sb.toString(), str);
            }
            editor.commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m26754a(boolean z) {
        Button button = this.f46348i;
        if (button != null) {
            button.setEnabled(z);
        }
        Button button2 = this.f46347h;
        if (button2 != null) {
            button2.setEnabled(z);
        }
        m26751b("userMenuClickEvent:");
    }

    /* renamed from: b */
    public void m26753b() {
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
        setContentView(m26760a(getContext()));
        m26747d();
        this.f46347h.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C13242b a = DialogC13244d.this.f46351l.m26791a();
                ResolveInfo a2 = DialogC13244d.this.f46351l.m26784a(a);
                DialogC13244d.this.m26751b("userClickAlwaysEvent:");
                if (a != null) {
                    if (a.m26769e()) {
                        String g = a.m26767g();
                        if (DialogC13244d.f46340a.get() != null) {
                            DialogC13244d.f46340a.get().onReceiveValue("extraMenuEvent:" + g);
                        }
                        DialogC13244d dVar = DialogC13244d.this;
                        dVar.m26755a("extraMenuEvent:" + g);
                    } else if (a2 == null) {
                        DialogC13244d.this.m26759a(a);
                    } else {
                        Intent intent = DialogC13244d.this.f46354o;
                        Context context = DialogC13244d.this.getContext();
                        String str = a2.activityInfo.packageName;
                        intent.setPackage(str);
                        if (TbsConfig.APP_QB.equals(str)) {
                            intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                            intent.putExtra("PosID", "4");
                        }
                        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                            intent.addFlags(1);
                        }
                        if (!TextUtils.isEmpty(DialogC13244d.this.f46353n)) {
                            intent.putExtra("big_brother_source_key", DialogC13244d.this.f46353n);
                        }
                        try {
                            context.startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (DialogC13244d.f46340a.get() != null) {
                            DialogC13244d.f46340a.get().onReceiveValue("always");
                        }
                        DialogC13244d.this.m26755a(str);
                    }
                    DialogC13244d.this.dismiss();
                }
            }
        });
        this.f46348i.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C13242b a = DialogC13244d.this.f46351l.m26791a();
                ResolveInfo a2 = DialogC13244d.this.f46351l.m26784a(a);
                DialogC13244d.this.m26751b("userClickOnceEvent:");
                DialogC13244d.this.m26755a("");
                if (a != null) {
                    if (!a.m26769e()) {
                        if (a2 == null) {
                            DialogC13244d.this.m26759a(a);
                        } else {
                            Intent intent = DialogC13244d.this.f46354o;
                            Context context = DialogC13244d.this.getContext();
                            String str = a2.activityInfo.packageName;
                            intent.setPackage(str);
                            if (TbsConfig.APP_QB.equals(str)) {
                                intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                                intent.putExtra("PosID", "4");
                            }
                            if (context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                                intent.addFlags(1);
                            }
                            if (!TextUtils.isEmpty(DialogC13244d.this.f46353n)) {
                                intent.putExtra("big_brother_source_key", DialogC13244d.this.f46353n);
                            }
                            try {
                                context.startActivity(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            if (DialogC13244d.f46340a.get() != null) {
                                DialogC13244d.f46340a.get().onReceiveValue("once");
                            }
                        }
                    } else if (DialogC13244d.this.m26750c() && DialogC13244d.f46340a.get() != null) {
                        DialogC13244d.f46340a.get().onReceiveValue("extraMenuEvent:" + a.m26767g());
                    }
                    DialogC13244d.this.dismiss();
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        m26753b();
    }
}
