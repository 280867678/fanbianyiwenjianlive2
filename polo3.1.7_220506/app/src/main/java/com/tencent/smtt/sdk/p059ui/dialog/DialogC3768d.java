package com.tencent.smtt.sdk.p059ui.dialog;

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
import com.alibaba.fastjson.asm.Label;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.p059ui.dialog.widget.C3773a;
import com.tencent.smtt.sdk.p059ui.dialog.widget.C3774b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.d */
/* loaded from: classes2.dex */
public class DialogC3768d extends Dialog {

    /* renamed from: a */
    public static WeakReference<ValueCallback<String>> f11288a;

    /* renamed from: b */
    public List<C3766b> f11289b;

    /* renamed from: g */
    public ListView f11294g;

    /* renamed from: h */
    public Button f11295h;

    /* renamed from: i */
    public Button f11296i;

    /* renamed from: k */
    public String f11298k;

    /* renamed from: l */
    public View$OnClickListenerC3763a f11299l;

    /* renamed from: m */
    public String f11300m;

    /* renamed from: n */
    public String f11301n;

    /* renamed from: o */
    public Intent f11302o;

    /* renamed from: p */
    public SharedPreferences f11303p;

    /* renamed from: s */
    public FrameLayout f11306s;

    /* renamed from: t */
    public LinearLayout f11307t;

    /* renamed from: j */
    public final String f11297j = "TBSActivityPicker";

    /* renamed from: c */
    public final String f11290c = "extraMenu";

    /* renamed from: d */
    public final String f11291d = "name";

    /* renamed from: e */
    public final String f11292e = "resource_id";

    /* renamed from: f */
    public final String f11293f = LitePalParser.ATTR_VALUE;

    /* renamed from: q */
    public int f11304q = 0;

    /* renamed from: r */
    public int f11305r = 0;

    public DialogC3768d(Context context, String str, Intent intent, Bundle bundle, ValueCallback<String> valueCallback, String str2, String str3) {
        super(context, 16973835);
        List<C3766b> list;
        List<C3766b> list2;
        this.f11300m = "*/*";
        String str4 = null;
        this.f11303p = null;
        this.f11301n = str3;
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        TbsLog.m11334i("TBSActivityPicker", "acts.size(): " + queryIntentActivities.size());
        Bundle bundle2 = bundle != null ? bundle.getBundle("extraMenu") : null;
        if (bundle2 != null) {
            this.f11289b = new ArrayList();
            for (String str5 : bundle2.keySet()) {
                Bundle bundle3 = bundle2.getBundle(str5);
                if (bundle3 != null) {
                    String string = bundle3.getString("name", str4);
                    int i = bundle3.getInt("resource_id", -1);
                    String string2 = bundle3.getString(LitePalParser.ATTR_VALUE, str4);
                    if (!(string == null || i == -1 || string2 == null)) {
                        this.f11289b.add(new C3766b(getContext(), i, string, string2));
                    }
                }
                str4 = null;
            }
        } else {
            TbsLog.m11334i("TBSActivityPicker", "no extra menu info in bundle");
        }
        if ((queryIntentActivities == null || queryIntentActivities.size() == 0) && (((list2 = this.f11289b) == null || list2.isEmpty()) && MttLoader.isBrowserInstalled(context))) {
            TbsLog.m11334i("TBSActivityPicker", "no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && ((queryIntentActivities == null || queryIntentActivities.size() == 0) && ((list = this.f11289b) == null || list.isEmpty()))) {
            TbsLog.m11334i("TBSActivityPicker", "package name equal to `com.tencent.rtxlite` but no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        this.f11298k = str;
        this.f11302o = intent;
        f11288a = new WeakReference<>(valueCallback);
        this.f11303p = context.getSharedPreferences(QbSdk.SHARE_PREFERENCES_NAME, 0);
        if (!TextUtils.isEmpty(str2)) {
            this.f11300m = str2;
        }
        TbsLog.m11334i("TBSActivityPicker", "Intent:" + this.f11300m + " MineType:" + this.f11300m);
    }

    /* renamed from: a */
    private View m11499a(Context context) {
        this.f11306s = new FrameLayout(context);
        this.f11307t = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Double.valueOf(C3767c.m11504a(context) * 0.5f).intValue());
        layoutParams.gravity = 17;
        this.f11307t.setLayoutParams(layoutParams);
        this.f11307t.setOrientation(1);
        this.f11305r = C3767c.m11503a(context, 72.0f);
        C3773a aVar = new C3773a(context, C3767c.m11503a(context, 12.0f), C3767c.m11501b(context, 35.0f), C3767c.m11501b(context, 15.0f));
        aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f11305r));
        aVar.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC3768d.this.dismiss();
            }
        });
        this.f11307t.addView(aVar);
        this.f11294g = new ListView(context);
        this.f11294g.setOverScrollMode(2);
        this.f11294g.setVerticalScrollBarEnabled(false);
        this.f11294g.setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 16;
        this.f11294g.setLayoutParams(layoutParams2);
        this.f11294g.setDividerHeight(0);
        this.f11307t.addView(this.f11294g);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f11304q = C3767c.m11503a(context, 150.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, this.f11304q);
        layoutParams3.weight = 0.0f;
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setContentDescription("x5_tbs_activity_picker_btn_container");
        this.f11295h = new C3774b(context, C3767c.m11503a(context, 12.0f), Color.parseColor("#EBEDF5"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, C3767c.m11503a(context, 90.0f));
        layoutParams4.weight = 1.0f;
        layoutParams4.topMargin = C3767c.m11503a(context, 30.0f);
        layoutParams4.bottomMargin = C3767c.m11503a(context, 30.0f);
        layoutParams4.leftMargin = C3767c.m11503a(context, 32.0f);
        layoutParams4.rightMargin = C3767c.m11503a(context, 8.0f);
        this.f11295h.setLayoutParams(layoutParams4);
        this.f11295h.setText(C3772e.m11482b("x5_tbs_wechat_activity_picker_label_always"));
        this.f11295h.setTextColor(Color.rgb(29, 29, 29));
        this.f11295h.setTextSize(0, C3767c.m11503a(context, 34.0f));
        linearLayout.addView(this.f11295h);
        this.f11296i = new C3774b(context, C3767c.m11503a(context, 12.0f), Color.parseColor("#00CAFC"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C3767c.m11503a(context, 90.0f));
        layoutParams5.weight = 1.0f;
        layoutParams5.topMargin = C3767c.m11503a(context, 30.0f);
        layoutParams5.bottomMargin = C3767c.m11503a(context, 30.0f);
        layoutParams5.leftMargin = C3767c.m11503a(context, 8.0f);
        layoutParams5.rightMargin = C3767c.m11503a(context, 32.0f);
        this.f11296i.setLayoutParams(layoutParams5);
        this.f11296i.setText(C3772e.m11482b("x5_tbs_wechat_activity_picker_label_once"));
        this.f11296i.setTextColor(Color.rgb(255, 255, 255));
        this.f11296i.setTextSize(0, C3767c.m11503a(context, 34.0f));
        linearLayout.addView(this.f11296i);
        this.f11307t.addView(linearLayout);
        this.f11306s.addView(this.f11307t);
        return this.f11306s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11498a(C3766b bVar) {
        if (!bVar.m11507f()) {
            return;
        }
        if (!m11489c() || f11288a.get() == null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11041"));
            intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
            getContext().startActivity(intent);
            return;
        }
        f11288a.get().onReceiveValue("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11047");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11490b(String str) {
        String str2;
        ValueCallback<String> valueCallback;
        ValueCallback<String> valueCallback2;
        StringBuilder sb;
        String d;
        ActivityInfo activityInfo;
        if (this.f11299l != null && m11489c()) {
            C3766b a = this.f11299l.m11530a();
            ResolveInfo a2 = this.f11299l.m11523a(a);
            if (f11288a.get() != null) {
                if (a != null && a2 != null && (activityInfo = a2.activityInfo) != null && activityInfo.packageName != null) {
                    valueCallback = f11288a.get();
                    str2 = str + a2.activityInfo.packageName;
                } else if (a != null) {
                    if (a.m11508e()) {
                        valueCallback2 = f11288a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m11506g();
                    } else if (a.m11507f()) {
                        valueCallback2 = f11288a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.m11509d();
                    } else {
                        return;
                    }
                    sb.append(d);
                    valueCallback2.onReceiveValue(sb.toString());
                    return;
                } else {
                    valueCallback = f11288a.get();
                    str2 = str + "other";
                }
                valueCallback.onReceiveValue(str2);
            }
        }
    }

    /* renamed from: c */
    private Drawable m11487c(String str) {
        Context context = getContext();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(context.getFilesDir(), str);
        if (!FileUtil.m11347c(file)) {
            return null;
        }
        try {
            TbsLog.m11334i("TBSActivityPicker", "load icon from: " + file.getAbsolutePath());
            return new BitmapDrawable(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m11489c() {
        return TbsConfig.APP_QQ.equals(getContext().getApplicationContext().getPackageName());
    }

    /* renamed from: d */
    private void m11486d() {
        String str;
        Drawable drawable;
        View$OnClickListenerC3763a aVar = this.f11299l;
        String str2 = null;
        C3766b a = aVar != null ? aVar.m11530a() : null;
        SharedPreferences sharedPreferences = this.f11303p;
        if (sharedPreferences != null) {
            drawable = m11487c(sharedPreferences.getString("key_tbs_recommend_icon_url", null));
            str = this.f11303p.getString("key_tbs_recommend_label", null);
            String string = this.f11303p.getString("key_tbs_recommend_description", null);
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
            drawable = C3772e.m11483a("application_icon");
        }
        if (str == null) {
            str = "QQ浏览器";
        }
        if (str2 == null) {
            str2 = C3772e.m11482b("x5_tbs_wechat_activity_picker_label_recommend");
        }
        this.f11299l = new View$OnClickListenerC3763a(getContext(), this.f11302o, new C3766b(getContext(), drawable, str, TbsConfig.APP_QB, str2), this.f11289b, a, this, this.f11294g);
        this.f11294g.setAdapter((ListAdapter) this.f11299l);
        m11484e();
    }

    /* renamed from: e */
    private void m11484e() {
        ListAdapter adapter = this.f11294g.getAdapter();
        if (adapter != null) {
            int i = 0;
            for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                View view = adapter.getView(i2, null, this.f11294g);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                i += view.getMeasuredHeight();
            }
            ViewGroup.LayoutParams layoutParams = this.f11307t.getLayoutParams();
            float a = C3767c.m11504a(getContext());
            layoutParams.height = Double.valueOf(Math.max(Math.min(this.f11305r + i + this.f11304q, 0.9f * a), a * 0.5f)).intValue();
            this.f11307t.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public String m11500a() {
        if (this.f11303p == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getTBSPickedDefaultBrowser: ");
        SharedPreferences sharedPreferences = this.f11303p;
        sb.append(sharedPreferences.getString("key_tbs_picked_default_browser_" + this.f11300m, null));
        TbsLog.m11334i("TBSActivityPicker", sb.toString());
        SharedPreferences sharedPreferences2 = this.f11303p;
        return sharedPreferences2.getString("key_tbs_picked_default_browser_" + this.f11300m, null);
    }

    /* renamed from: a */
    public void m11494a(String str) {
        SharedPreferences.Editor editor;
        TbsLog.m11334i("TBSActivityPicker", "setTBSPickedDefaultBrowser:" + str);
        if (this.f11303p != null) {
            if (TextUtils.isEmpty(str)) {
                TbsLog.m11334i("TBSActivityPicker", "paramString empty, remove: key_tbs_picked_default_browser_" + this.f11300m);
                SharedPreferences.Editor edit = this.f11303p.edit();
                editor = edit.remove("key_tbs_picked_default_browser_" + this.f11300m);
            } else {
                TbsLog.m11334i("TBSActivityPicker", "paramString not empty, set: key_tbs_picked_default_browser_" + this.f11300m + "=" + str);
                SharedPreferences.Editor edit2 = this.f11303p.edit();
                StringBuilder sb = new StringBuilder();
                sb.append("key_tbs_picked_default_browser_");
                sb.append(this.f11300m);
                editor = edit2.putString(sb.toString(), str);
            }
            editor.commit();
        }
    }

    /* renamed from: a */
    public void m11493a(boolean z) {
        Button button = this.f11296i;
        if (button != null) {
            button.setEnabled(z);
        }
        Button button2 = this.f11295h;
        if (button2 != null) {
            button2.setEnabled(z);
        }
        m11490b("userMenuClickEvent:");
    }

    /* renamed from: b */
    public void m11492b() {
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
        setContentView(m11499a(getContext()));
        m11486d();
        this.f11295h.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C3766b a = DialogC3768d.this.f11299l.m11530a();
                ResolveInfo a2 = DialogC3768d.this.f11299l.m11523a(a);
                DialogC3768d.this.m11490b("userClickAlwaysEvent:");
                if (a != null) {
                    if (a.m11508e()) {
                        String g = a.m11506g();
                        if (DialogC3768d.f11288a.get() != null) {
                            DialogC3768d.f11288a.get().onReceiveValue("extraMenuEvent:" + g);
                        }
                        DialogC3768d dVar = DialogC3768d.this;
                        dVar.m11494a("extraMenuEvent:" + g);
                    } else if (a2 == null) {
                        DialogC3768d.this.m11498a(a);
                    } else {
                        Intent intent = DialogC3768d.this.f11302o;
                        Context context = DialogC3768d.this.getContext();
                        String str = a2.activityInfo.packageName;
                        intent.setPackage(str);
                        if (TbsConfig.APP_QB.equals(str)) {
                            intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                            intent.putExtra("PosID", "4");
                        }
                        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                            intent.addFlags(1);
                        }
                        if (!TextUtils.isEmpty(DialogC3768d.this.f11301n)) {
                            intent.putExtra("big_brother_source_key", DialogC3768d.this.f11301n);
                        }
                        try {
                            context.startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (DialogC3768d.f11288a.get() != null) {
                            DialogC3768d.f11288a.get().onReceiveValue("always");
                        }
                        DialogC3768d.this.m11494a(str);
                    }
                    DialogC3768d.this.dismiss();
                }
            }
        });
        this.f11296i.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.d.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C3766b a = DialogC3768d.this.f11299l.m11530a();
                ResolveInfo a2 = DialogC3768d.this.f11299l.m11523a(a);
                DialogC3768d.this.m11490b("userClickOnceEvent:");
                DialogC3768d.this.m11494a("");
                if (a != null) {
                    if (!a.m11508e()) {
                        if (a2 == null) {
                            DialogC3768d.this.m11498a(a);
                        } else {
                            Intent intent = DialogC3768d.this.f11302o;
                            Context context = DialogC3768d.this.getContext();
                            String str = a2.activityInfo.packageName;
                            intent.setPackage(str);
                            if (TbsConfig.APP_QB.equals(str)) {
                                intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                                intent.putExtra("PosID", "4");
                            }
                            if (context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                                intent.addFlags(1);
                            }
                            if (!TextUtils.isEmpty(DialogC3768d.this.f11301n)) {
                                intent.putExtra("big_brother_source_key", DialogC3768d.this.f11301n);
                            }
                            try {
                                context.startActivity(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            if (DialogC3768d.f11288a.get() != null) {
                                DialogC3768d.f11288a.get().onReceiveValue("once");
                            }
                        }
                    } else if (DialogC3768d.this.m11489c() && DialogC3768d.f11288a.get() != null) {
                        DialogC3768d.f11288a.get().onReceiveValue("extraMenuEvent:" + a.m11506g());
                    }
                    DialogC3768d.this.dismiss();
                }
            }
        });
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        m11492b();
    }
}
