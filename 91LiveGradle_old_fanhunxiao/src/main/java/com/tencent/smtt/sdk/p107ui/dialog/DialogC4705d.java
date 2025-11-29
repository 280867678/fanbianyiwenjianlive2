package com.tencent.smtt.sdk.p107ui.dialog;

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
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.p107ui.dialog.widget.C4710a;
import com.tencent.smtt.sdk.p107ui.dialog.widget.C4711b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.d */
public class DialogC4705d extends Dialog {

    /* renamed from: a */
    static WeakReference<ValueCallback<String>> f2633a;

    /* renamed from: b */
    protected List<C4703b> f2634b;

    /* renamed from: c */
    protected final String f2635c = "extraMenu";

    /* renamed from: d */
    protected final String f2636d = "name";

    /* renamed from: e */
    protected final String f2637e = "resource_id";

    /* renamed from: f */
    protected final String f2638f = "value";

    /* renamed from: g */
    private ListView f2639g;

    /* renamed from: h */
    private Button f2640h;

    /* renamed from: i */
    private Button f2641i;

    /* renamed from: j */
    private final String f2642j = "TBSActivityPicker";

    /* renamed from: k */
    private String f2643k;

    /* renamed from: l */
    private View$OnClickListenerC4700a f2644l;

    /* renamed from: m */
    private String f2645m = "*/*";

    /* renamed from: n */
    private String f2646n;

    /* renamed from: o */
    private Intent f2647o;

    /* renamed from: p */
    private SharedPreferences f2648p;

    /* renamed from: q */
    private int f2649q;

    /* renamed from: r */
    private int f2650r;

    /* renamed from: s */
    private FrameLayout f2651s;

    /* renamed from: t */
    private LinearLayout f2652t;

    public DialogC4705d(Context context, String str, Intent intent, Bundle bundle, ValueCallback<String> valueCallback, String str2, String str3) {
        super(context, 16973835);
        List<C4703b> list;
        List<C4703b> list2;
        String str4 = null;
        this.f2648p = null;
        this.f2649q = 0;
        this.f2650r = 0;
        this.f2646n = str3;
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        TbsLog.m2975i("TBSActivityPicker", "acts.size(): " + queryIntentActivities.size());
        Bundle bundle2 = bundle != null ? bundle.getBundle("extraMenu") : null;
        if (bundle2 != null) {
            this.f2634b = new ArrayList();
            for (String str5 : bundle2.keySet()) {
                Bundle bundle3 = bundle2.getBundle(str5);
                if (bundle3 != null) {
                    String string = bundle3.getString("name", str4);
                    int i = bundle3.getInt("resource_id", -1);
                    String string2 = bundle3.getString("value", str4);
                    if (!(string == null || i == -1 || string2 == null)) {
                        this.f2634b.add(new C4703b(getContext(), i, string, string2));
                    }
                }
                str4 = null;
            }
        } else {
            TbsLog.m2975i("TBSActivityPicker", "no extra menu info in bundle");
        }
        if ((queryIntentActivities == null || queryIntentActivities.size() == 0) && (((list2 = this.f2634b) == null || list2.isEmpty()) && MttLoader.isBrowserInstalled(context))) {
            TbsLog.m2975i("TBSActivityPicker", "no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && ((queryIntentActivities == null || queryIntentActivities.size() == 0) && ((list = this.f2634b) == null || list.isEmpty()))) {
            TbsLog.m2975i("TBSActivityPicker", "package name equal to `com.tencent.rtxlite` but no action has been found with Intent:" + intent.toString());
            QbSdk.isDefaultDialog = true;
        }
        this.f2643k = str;
        this.f2647o = intent;
        f2633a = new WeakReference<>(valueCallback);
        this.f2648p = context.getSharedPreferences(QbSdk.SHARE_PREFERENCES_NAME, 0);
        if (!TextUtils.isEmpty(str2)) {
            this.f2645m = str2;
        }
        TbsLog.m2975i("TBSActivityPicker", "Intent:" + this.f2645m + " MineType:" + this.f2645m);
    }

    /* renamed from: a */
    private View m2805a(Context context) {
        this.f2651s = new FrameLayout(context);
        this.f2652t = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Double.valueOf((double) (((float) C4704c.m2801a(context)) * 0.5f)).intValue());
        layoutParams.gravity = 17;
        this.f2652t.setLayoutParams(layoutParams);
        this.f2652t.setOrientation(1);
        this.f2650r = C4704c.m2802a(context, 72.0f);
        C4710a aVar = new C4710a(context, (float) C4704c.m2802a(context, 12.0f), (float) C4704c.m2803b(context, 35.0f), (float) C4704c.m2803b(context, 15.0f));
        aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f2650r));
        aVar.setOnClickListener(new View.OnClickListener() {
            /* class com.tencent.smtt.sdk.p107ui.dialog.DialogC4705d.View$OnClickListenerC47083 */

            public void onClick(View view) {
                DialogC4705d.this.dismiss();
            }
        });
        this.f2652t.addView(aVar);
        this.f2639g = new ListView(context);
        this.f2639g.setOverScrollMode(2);
        this.f2639g.setVerticalScrollBarEnabled(false);
        this.f2639g.setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 16;
        this.f2639g.setLayoutParams(layoutParams2);
        this.f2639g.setDividerHeight(0);
        this.f2652t.addView(this.f2639g);
        LinearLayout linearLayout = new LinearLayout(context);
        this.f2649q = C4704c.m2802a(context, 150.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, this.f2649q);
        layoutParams3.weight = 0.0f;
        linearLayout.setLayoutParams(layoutParams3);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(-1);
        linearLayout.setContentDescription("x5_tbs_activity_picker_btn_container");
        this.f2640h = new C4711b(context, C4704c.m2802a(context, 12.0f), Color.parseColor("#EBEDF5"));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, C4704c.m2802a(context, 90.0f));
        layoutParams4.weight = 1.0f;
        layoutParams4.topMargin = C4704c.m2802a(context, 30.0f);
        layoutParams4.bottomMargin = C4704c.m2802a(context, 30.0f);
        layoutParams4.leftMargin = C4704c.m2802a(context, 32.0f);
        layoutParams4.rightMargin = C4704c.m2802a(context, 8.0f);
        this.f2640h.setLayoutParams(layoutParams4);
        this.f2640h.setText(C4709e.m2823b("x5_tbs_wechat_activity_picker_label_always"));
        this.f2640h.setTextColor(Color.rgb(29, 29, 29));
        this.f2640h.setTextSize(0, (float) C4704c.m2802a(context, 34.0f));
        linearLayout.addView(this.f2640h);
        this.f2641i = new C4711b(context, C4704c.m2802a(context, 12.0f), Color.parseColor("#00CAFC"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, C4704c.m2802a(context, 90.0f));
        layoutParams5.weight = 1.0f;
        layoutParams5.topMargin = C4704c.m2802a(context, 30.0f);
        layoutParams5.bottomMargin = C4704c.m2802a(context, 30.0f);
        layoutParams5.leftMargin = C4704c.m2802a(context, 8.0f);
        layoutParams5.rightMargin = C4704c.m2802a(context, 32.0f);
        this.f2641i.setLayoutParams(layoutParams5);
        this.f2641i.setText(C4709e.m2823b("x5_tbs_wechat_activity_picker_label_once"));
        this.f2641i.setTextColor(Color.rgb(255, 255, 255));
        this.f2641i.setTextSize(0, (float) C4704c.m2802a(context, 34.0f));
        linearLayout.addView(this.f2641i);
        this.f2652t.addView(linearLayout);
        this.f2651s.addView(this.f2652t);
        return this.f2651s;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: a */
    private void m2807a(C4703b bVar) {
        if (!bVar.mo52468f()) {
            return;
        }
        if (!m2814c() || f2633a.get() == null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11041"));
            intent.addFlags(268435456);
            getContext().startActivity(intent);
            return;
        }
        f2633a.get().onReceiveValue("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11047");
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: b */
    private void m2811b(String str) {
        String str2;
        ValueCallback<String> valueCallback;
        ValueCallback<String> valueCallback2;
        StringBuilder sb;
        String d;
        ActivityInfo activityInfo;
        if (this.f2644l != null && m2814c()) {
            C4703b a = this.f2644l.mo52447a();
            ResolveInfo a2 = this.f2644l.mo52446a(a);
            if (f2633a.get() != null) {
                if (a != null && a2 != null && (activityInfo = a2.activityInfo) != null && activityInfo.packageName != null) {
                    valueCallback = f2633a.get();
                    str2 = str + a2.activityInfo.packageName;
                } else if (a != null) {
                    if (a.mo52467e()) {
                        valueCallback2 = f2633a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.mo52469g();
                    } else if (a.mo52468f()) {
                        valueCallback2 = f2633a.get();
                        sb = new StringBuilder();
                        sb.append(str);
                        d = a.mo52466d();
                    } else {
                        return;
                    }
                    sb.append(d);
                    valueCallback2.onReceiveValue(sb.toString());
                    return;
                } else {
                    valueCallback = f2633a.get();
                    str2 = str + "other";
                }
                valueCallback.onReceiveValue(str2);
            }
        }
    }

    /* renamed from: c */
    private Drawable m2812c(String str) {
        Context context = getContext();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(context.getFilesDir(), str);
        if (!FileUtil.m2960c(file)) {
            return null;
        }
        try {
            TbsLog.m2975i("TBSActivityPicker", "load icon from: " + file.getAbsolutePath());
            return new BitmapDrawable(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: c */
    private boolean m2814c() {
        return TbsConfig.APP_QQ.equals(getContext().getApplicationContext().getPackageName());
    }

    /* renamed from: d */
    private void m2815d() {
        String str;
        Drawable drawable;
        View$OnClickListenerC4700a aVar = this.f2644l;
        String str2 = null;
        C4703b a = aVar != null ? aVar.mo52447a() : null;
        SharedPreferences sharedPreferences = this.f2648p;
        if (sharedPreferences != null) {
            drawable = m2812c(sharedPreferences.getString("key_tbs_recommend_icon_url", null));
            str = this.f2648p.getString("key_tbs_recommend_label", null);
            String string = this.f2648p.getString("key_tbs_recommend_description", null);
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
            drawable = C4709e.m2822a("application_icon");
        }
        if (str == null) {
            str = "QQ浏览器";
        }
        if (str2 == null) {
            str2 = C4709e.m2823b("x5_tbs_wechat_activity_picker_label_recommend");
        }
        this.f2644l = new View$OnClickListenerC4700a(getContext(), this.f2647o, new C4703b(getContext(), drawable, str, TbsConfig.APP_QB, str2), this.f2634b, a, this, this.f2639g);
        this.f2639g.setAdapter((ListAdapter) this.f2644l);
        m2817e();
    }

    /* renamed from: e */
    private void m2817e() {
        ListAdapter adapter = this.f2639g.getAdapter();
        if (adapter != null) {
            int i = 0;
            for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                View view = adapter.getView(i2, null, this.f2639g);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                i += view.getMeasuredHeight();
            }
            ViewGroup.LayoutParams layoutParams = this.f2652t.getLayoutParams();
            float a = (float) C4704c.m2801a(getContext());
            layoutParams.height = Double.valueOf(Math.max(Math.min((double) (this.f2650r + i + this.f2649q), (double) (0.9f * a)), (double) (a * 0.5f))).intValue();
            this.f2652t.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public String mo52471a() {
        if (this.f2648p == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getTBSPickedDefaultBrowser: ");
        SharedPreferences sharedPreferences = this.f2648p;
        sb.append(sharedPreferences.getString("key_tbs_picked_default_browser_" + this.f2645m, null));
        TbsLog.m2975i("TBSActivityPicker", sb.toString());
        SharedPreferences sharedPreferences2 = this.f2648p;
        return sharedPreferences2.getString("key_tbs_picked_default_browser_" + this.f2645m, null);
    }

    /* renamed from: a */
    public void mo52472a(String str) {
        SharedPreferences.Editor editor;
        TbsLog.m2975i("TBSActivityPicker", "setTBSPickedDefaultBrowser:" + str);
        if (this.f2648p != null) {
            if (TextUtils.isEmpty(str)) {
                TbsLog.m2975i("TBSActivityPicker", "paramString empty, remove: key_tbs_picked_default_browser_" + this.f2645m);
                SharedPreferences.Editor edit = this.f2648p.edit();
                editor = edit.remove("key_tbs_picked_default_browser_" + this.f2645m);
            } else {
                TbsLog.m2975i("TBSActivityPicker", "paramString not empty, set: key_tbs_picked_default_browser_" + this.f2645m + SimpleComparison.EQUAL_TO_OPERATION + str);
                SharedPreferences.Editor edit2 = this.f2648p.edit();
                StringBuilder sb = new StringBuilder();
                sb.append("key_tbs_picked_default_browser_");
                sb.append(this.f2645m);
                editor = edit2.putString(sb.toString(), str);
            }
            editor.commit();
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52473a(boolean z) {
        Button button = this.f2641i;
        if (button != null) {
            button.setEnabled(z);
        }
        Button button2 = this.f2640h;
        if (button2 != null) {
            button2.setEnabled(z);
        }
        m2811b("userMenuClickEvent:");
    }

    /* renamed from: b */
    public void mo52474b() {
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
        setContentView(m2805a(getContext()));
        m2815d();
        this.f2640h.setOnClickListener(new View.OnClickListener() {
            /* class com.tencent.smtt.sdk.p107ui.dialog.DialogC4705d.View$OnClickListenerC47061 */

            public void onClick(View view) {
                C4703b a = DialogC4705d.this.f2644l.mo52447a();
                ResolveInfo a2 = DialogC4705d.this.f2644l.mo52446a(a);
                DialogC4705d.this.m2811b((DialogC4705d) "userClickAlwaysEvent:");
                if (a != null) {
                    if (a.mo52467e()) {
                        String g = a.mo52469g();
                        if (DialogC4705d.f2633a.get() != null) {
                            DialogC4705d.f2633a.get().onReceiveValue("extraMenuEvent:" + g);
                        }
                        DialogC4705d dVar = DialogC4705d.this;
                        dVar.mo52472a("extraMenuEvent:" + g);
                    } else if (a2 == null) {
                        DialogC4705d.this.m2807a((DialogC4705d) a);
                    } else {
                        Intent intent = DialogC4705d.this.f2647o;
                        Context context = DialogC4705d.this.getContext();
                        String str = a2.activityInfo.packageName;
                        intent.setPackage(str);
                        if (TbsConfig.APP_QB.equals(str)) {
                            intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                            intent.putExtra("PosID", "4");
                        }
                        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                            intent.addFlags(1);
                        }
                        if (!TextUtils.isEmpty(DialogC4705d.this.f2646n)) {
                            intent.putExtra("big_brother_source_key", DialogC4705d.this.f2646n);
                        }
                        try {
                            context.startActivity(intent);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (DialogC4705d.f2633a.get() != null) {
                            DialogC4705d.f2633a.get().onReceiveValue("always");
                        }
                        DialogC4705d.this.mo52472a(str);
                    }
                    DialogC4705d.this.dismiss();
                }
            }
        });
        this.f2641i.setOnClickListener(new View.OnClickListener() {
            /* class com.tencent.smtt.sdk.p107ui.dialog.DialogC4705d.View$OnClickListenerC47072 */

            public void onClick(View view) {
                C4703b a = DialogC4705d.this.f2644l.mo52447a();
                ResolveInfo a2 = DialogC4705d.this.f2644l.mo52446a(a);
                DialogC4705d.this.m2811b((DialogC4705d) "userClickOnceEvent:");
                DialogC4705d.this.mo52472a("");
                if (a != null) {
                    if (!a.mo52467e()) {
                        if (a2 == null) {
                            DialogC4705d.this.m2807a((DialogC4705d) a);
                        } else {
                            Intent intent = DialogC4705d.this.f2647o;
                            Context context = DialogC4705d.this.getContext();
                            String str = a2.activityInfo.packageName;
                            intent.setPackage(str);
                            if (TbsConfig.APP_QB.equals(str)) {
                                intent.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                                intent.putExtra("PosID", "4");
                            }
                            if (context.getApplicationInfo().targetSdkVersion >= 24 && Build.VERSION.SDK_INT >= 24) {
                                intent.addFlags(1);
                            }
                            if (!TextUtils.isEmpty(DialogC4705d.this.f2646n)) {
                                intent.putExtra("big_brother_source_key", DialogC4705d.this.f2646n);
                            }
                            try {
                                context.startActivity(intent);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            if (DialogC4705d.f2633a.get() != null) {
                                DialogC4705d.f2633a.get().onReceiveValue("once");
                            }
                        }
                    } else if (DialogC4705d.this.m2814c() && DialogC4705d.f2633a.get() != null) {
                        DialogC4705d.f2633a.get().onReceiveValue("extraMenuEvent:" + a.mo52469g());
                    }
                    DialogC4705d.this.dismiss();
                }
            }
        });
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        mo52474b();
    }
}
