package com.tencent.smtt.sdk.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.sdk.ui.dialog.widget.a;
import com.tencent.smtt.sdk.ui.dialog.widget.b;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class d extends Dialog {
    static WeakReference<ValueCallback<String>> a;
    protected List<b> b;
    protected final String c;
    protected final String d;
    protected final String e;
    protected final String f;
    private ListView g;
    private Button h;
    private Button i;
    private final String j;
    private String k;
    private a l;
    private String m = "*/*";
    private String n;
    private Intent o;
    private SharedPreferences p;
    private int q;
    private int r;
    private FrameLayout s;
    private LinearLayout t;

    public d(Context context, String str, Intent intent, Bundle bundle, ValueCallback<String> valueCallback, String str2, String str3) {
        List list;
        Context context2 = context;
        Intent intent2 = intent;
        Bundle bundle2 = bundle;
        super(context2, 16973835);
        String str4 = "TBSActivityPicker";
        this.j = str4;
        String str5 = "extraMenu";
        this.c = str5;
        String str6 = "name";
        this.d = str6;
        String str7 = "resource_id";
        this.e = str7;
        String str8 = "value";
        this.f = str8;
        String str9 = null;
        this.p = null;
        this.q = 0;
        this.r = 0;
        this.n = str3;
        List queryIntentActivities = context.getPackageManager().queryIntentActivities(intent2, 65536);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("acts.size(): ");
        stringBuilder.append(queryIntentActivities.size());
        TbsLog.i(str4, stringBuilder.toString());
        bundle2 = bundle2 != null ? bundle2.getBundle(str5) : null;
        if (bundle2 != null) {
            r0.b = new ArrayList();
            for (String bundle3 : bundle2.keySet()) {
                String bundle32;
                Bundle bundle4 = bundle2.getBundle(bundle32);
                if (bundle4 != null) {
                    String string = bundle4.getString(str6, str9);
                    int i = bundle4.getInt(str7, -1);
                    bundle32 = bundle4.getString(str8, str9);
                    if (!(string == null || i == -1 || bundle32 == null)) {
                        r0.b.add(new b(getContext(), i, string, bundle32));
                    }
                }
                str9 = null;
            }
        } else {
            TbsLog.i(str4, "no extra menu info in bundle");
        }
        if (queryIntentActivities == null || queryIntentActivities.size() == 0) {
            list = r0.b;
            if ((list == null || list.isEmpty()) && MttLoader.isBrowserInstalled(context)) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("no action has been found with Intent:");
                stringBuilder2.append(intent.toString());
                TbsLog.i(str4, stringBuilder2.toString());
                QbSdk.isDefaultDialog = true;
            }
        }
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) && (queryIntentActivities == null || queryIntentActivities.size() == 0)) {
            list = r0.b;
            if (list == null || list.isEmpty()) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("package name equal to `com.tencent.rtxlite` but no action has been found with Intent:");
                stringBuilder2.append(intent.toString());
                TbsLog.i(str4, stringBuilder2.toString());
                QbSdk.isDefaultDialog = true;
            }
        }
        r0.k = str;
        r0.o = intent2;
        a = new WeakReference(valueCallback);
        r0.p = context2.getSharedPreferences(QbSdk.SHARE_PREFERENCES_NAME, 0);
        if (!TextUtils.isEmpty(str2)) {
            r0.m = str2;
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("Intent:");
        stringBuilder3.append(r0.m);
        stringBuilder3.append(" MineType:");
        stringBuilder3.append(r0.m);
        TbsLog.i(str4, stringBuilder3.toString());
    }

    private View a(Context context) {
        this.s = new FrameLayout(context);
        this.t = new LinearLayout(context);
        LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, Double.valueOf((double) (((float) c.a(context)) * 0.5f)).intValue());
        layoutParams.gravity = 17;
        this.t.setLayoutParams(layoutParams);
        this.t.setOrientation(1);
        this.r = c.a(context, 72.0f);
        View aVar = new a(context, (float) c.a(context, 12.0f), (float) c.b(context, 35.0f), (float) c.b(context, 15.0f));
        aVar.setLayoutParams(new LinearLayout.LayoutParams(-1, this.r));
        aVar.setOnClickListener(new OnClickListener(this) {
            final /* synthetic */ d a;

            {
                this.a = r1;
            }

            public void onClick(View view) {
                this.a.dismiss();
            }
        });
        this.t.addView(aVar);
        this.g = new ListView(context);
        this.g.setOverScrollMode(2);
        this.g.setVerticalScrollBarEnabled(false);
        this.g.setBackgroundColor(-1);
        layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        layoutParams.gravity = 16;
        this.g.setLayoutParams(layoutParams);
        this.g.setDividerHeight(0);
        this.t.addView(this.g);
        aVar = new LinearLayout(context);
        this.q = c.a(context, 150.0f);
        LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, this.q);
        layoutParams2.weight = 0.0f;
        aVar.setLayoutParams(layoutParams2);
        aVar.setOrientation(0);
        aVar.setBackgroundColor(-1);
        aVar.setContentDescription("x5_tbs_activity_picker_btn_container");
        this.h = new b(context, c.a(context, 12.0f), Color.parseColor("#EBEDF5"));
        layoutParams2 = new LinearLayout.LayoutParams(-1, c.a(context, 90.0f));
        layoutParams2.weight = 1.0f;
        layoutParams2.topMargin = c.a(context, 30.0f);
        layoutParams2.bottomMargin = c.a(context, 30.0f);
        layoutParams2.leftMargin = c.a(context, 32.0f);
        layoutParams2.rightMargin = c.a(context, 8.0f);
        this.h.setLayoutParams(layoutParams2);
        this.h.setText(e.b("x5_tbs_wechat_activity_picker_label_always"));
        this.h.setTextColor(Color.rgb(29, 29, 29));
        this.h.setTextSize(0, (float) c.a(context, 34.0f));
        aVar.addView(this.h);
        this.i = new b(context, c.a(context, 12.0f), Color.parseColor("#00CAFC"));
        LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, c.a(context, 90.0f));
        layoutParams3.weight = 1.0f;
        layoutParams3.topMargin = c.a(context, 30.0f);
        layoutParams3.bottomMargin = c.a(context, 30.0f);
        layoutParams3.leftMargin = c.a(context, 8.0f);
        layoutParams3.rightMargin = c.a(context, 32.0f);
        this.i.setLayoutParams(layoutParams3);
        this.i.setText(e.b("x5_tbs_wechat_activity_picker_label_once"));
        this.i.setTextColor(Color.rgb(255, 255, 255));
        this.i.setTextSize(0, (float) c.a(context, 34.0f));
        aVar.addView(this.i);
        this.t.addView(aVar);
        this.s.addView(this.t);
        return this.s;
    }

    private void a(b bVar) {
        if (!bVar.f()) {
            return;
        }
        if (!c() || a.get() == null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11041"));
            intent.addFlags(268435456);
            getContext().startActivity(intent);
            return;
        }
        ((ValueCallback) a.get()).onReceiveValue("https://mdc.html5.qq.com/d/directdown.jsp?channel_id=11047");
    }

    private void b(String str) {
        if (this.l == null) {
            return;
        }
        if (c()) {
            b a = this.l.a();
            ResolveInfo a2 = this.l.a(a);
            if (a.get() != null) {
                ValueCallback valueCallback;
                StringBuilder stringBuilder;
                Object stringBuilder2;
                if (!(a == null || a2 == null)) {
                    ActivityInfo activityInfo = a2.activityInfo;
                    if (!(activityInfo == null || activityInfo.packageName == null)) {
                        valueCallback = (ValueCallback) a.get();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(a2.activityInfo.packageName);
                        stringBuilder2 = stringBuilder.toString();
                        valueCallback.onReceiveValue(stringBuilder2);
                    }
                }
                if (a != null) {
                    ValueCallback valueCallback2;
                    if (a.e()) {
                        valueCallback2 = (ValueCallback) a.get();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        str = a.g();
                    } else if (a.f()) {
                        valueCallback2 = (ValueCallback) a.get();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        str = a.d();
                    } else {
                        return;
                    }
                    stringBuilder.append(str);
                    valueCallback2.onReceiveValue(stringBuilder.toString());
                    return;
                }
                valueCallback = (ValueCallback) a.get();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str);
                stringBuilder3.append(SEARCH_RESULT.OTHER);
                stringBuilder2 = stringBuilder3.toString();
                valueCallback.onReceiveValue(stringBuilder2);
            }
        }
    }

    private Drawable c(String str) {
        Context context = getContext();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(context.getFilesDir(), str);
        if (!FileUtil.c(file)) {
            return null;
        }
        Drawable bitmapDrawable;
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("load icon from: ");
            stringBuilder.append(file.getAbsolutePath());
            TbsLog.i("TBSActivityPicker", stringBuilder.toString());
            bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Exception e) {
            e.printStackTrace();
            bitmapDrawable = null;
        }
        return bitmapDrawable;
    }

    private boolean c() {
        return TbsConfig.APP_QQ.equals(getContext().getApplicationContext().getPackageName());
    }

    private void d() {
        Drawable c;
        CharSequence string;
        a aVar = this.l;
        String str = null;
        b a = aVar != null ? aVar.a() : null;
        SharedPreferences sharedPreferences = this.p;
        if (sharedPreferences != null) {
            c = c(sharedPreferences.getString("key_tbs_recommend_icon_url", null));
            string = this.p.getString("key_tbs_recommend_label", null);
            CharSequence string2 = this.p.getString("key_tbs_recommend_description", null);
            if (TextUtils.isEmpty(string)) {
                string = null;
            }
            if (!TextUtils.isEmpty(string2)) {
                str = string2;
            }
        } else {
            c = null;
            string = c;
        }
        if (c == null) {
            c = e.a("application_icon");
        }
        Drawable drawable = c;
        if (string == null) {
            string = "QQ浏览器";
        }
        CharSequence charSequence = string;
        if (str == null) {
            str = e.b("x5_tbs_wechat_activity_picker_label_recommend");
        }
        this.l = new a(getContext(), this.o, new b(getContext(), drawable, charSequence, TbsConfig.APP_QB, str), this.b, a, this, this.g);
        this.g.setAdapter(this.l);
        e();
    }

    private void e() {
        ListAdapter adapter = this.g.getAdapter();
        if (adapter != null) {
            int i = 0;
            for (int i2 = 0; i2 < adapter.getCount(); i2++) {
                View view = adapter.getView(i2, null, this.g);
                view.measure(MeasureSpec.makeMeasureSpec(0, 0), MeasureSpec.makeMeasureSpec(0, 0));
                i += view.getMeasuredHeight();
            }
            double d = (double) ((this.r + i) + this.q);
            LayoutParams layoutParams = this.t.getLayoutParams();
            float a = (float) c.a(getContext());
            layoutParams.height = Double.valueOf(Math.max(Math.min(d, (double) (0.9f * a)), (double) (a * 0.5f))).intValue();
            this.t.setLayoutParams(layoutParams);
        }
    }

    public String a() {
        if (this.p == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getTBSPickedDefaultBrowser: ");
        SharedPreferences sharedPreferences = this.p;
        StringBuilder stringBuilder2 = new StringBuilder();
        String str = "key_tbs_picked_default_browser_";
        stringBuilder2.append(str);
        stringBuilder2.append(this.m);
        stringBuilder.append(sharedPreferences.getString(stringBuilder2.toString(), null));
        TbsLog.i("TBSActivityPicker", stringBuilder.toString());
        SharedPreferences sharedPreferences2 = this.p;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(str);
        stringBuilder3.append(this.m);
        return sharedPreferences2.getString(stringBuilder3.toString(), null);
    }

    public void a(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setTBSPickedDefaultBrowser:");
        stringBuilder.append(str);
        String str2 = "TBSActivityPicker";
        TbsLog.i(str2, stringBuilder.toString());
        if (this.p != null) {
            Editor edit;
            String str3 = "key_tbs_picked_default_browser_";
            if (TextUtils.isEmpty(str)) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("paramString empty, remove: key_tbs_picked_default_browser_");
                stringBuilder2.append(this.m);
                TbsLog.i(str2, stringBuilder2.toString());
                edit = this.p.edit();
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(this.m);
                edit = edit.remove(stringBuilder.toString());
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("paramString not empty, set: key_tbs_picked_default_browser_");
                stringBuilder.append(this.m);
                stringBuilder.append("=");
                stringBuilder.append(str);
                TbsLog.i(str2, stringBuilder.toString());
                Editor edit2 = this.p.edit();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(str3);
                stringBuilder3.append(this.m);
                edit = edit2.putString(stringBuilder3.toString(), str);
            }
            edit.commit();
        }
    }

    void a(boolean z) {
        Button button = this.i;
        if (button != null) {
            button.setEnabled(z);
        }
        button = this.h;
        if (button != null) {
            button.setEnabled(z);
        }
        b("userMenuClickEvent:");
    }

    public void b() {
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
        setContentView(a(getContext()));
        d();
        this.h.setOnClickListener(new OnClickListener(this) {
            final /* synthetic */ d a;

            {
                this.a = r1;
            }

            public void onClick(View view) {
                b a = this.a.l.a();
                ResolveInfo a2 = this.a.l.a(a);
                this.a.b("userClickAlwaysEvent:");
                if (a != null) {
                    if (a.e()) {
                        StringBuilder stringBuilder;
                        String g = a.g();
                        String str = "extraMenuEvent:";
                        if (d.a.get() != null) {
                            ValueCallback valueCallback = (ValueCallback) d.a.get();
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str);
                            stringBuilder.append(g);
                            valueCallback.onReceiveValue(stringBuilder.toString());
                        }
                        d dVar = this.a;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(g);
                        dVar.a(stringBuilder.toString());
                    } else if (a2 == null) {
                        this.a.a(a);
                    } else {
                        Intent b = this.a.o;
                        Context context = this.a.getContext();
                        String str2 = a2.activityInfo.packageName;
                        b.setPackage(str2);
                        if (TbsConfig.APP_QB.equals(str2)) {
                            b.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                            b.putExtra("PosID", "4");
                        }
                        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && VERSION.SDK_INT >= 24) {
                            b.addFlags(1);
                        }
                        if (!TextUtils.isEmpty(this.a.n)) {
                            b.putExtra("big_brother_source_key", this.a.n);
                        }
                        try {
                            context.startActivity(b);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (d.a.get() != null) {
                            ((ValueCallback) d.a.get()).onReceiveValue("always");
                        }
                        this.a.a(str2);
                    }
                    this.a.dismiss();
                }
            }
        });
        this.i.setOnClickListener(new OnClickListener(this) {
            final /* synthetic */ d a;

            {
                this.a = r1;
            }

            public void onClick(View view) {
                b a = this.a.l.a();
                ResolveInfo a2 = this.a.l.a(a);
                this.a.b("userClickOnceEvent:");
                this.a.a("");
                if (a != null) {
                    if (a.e()) {
                        if (this.a.c() && d.a.get() != null) {
                            ValueCallback valueCallback = (ValueCallback) d.a.get();
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("extraMenuEvent:");
                            stringBuilder.append(a.g());
                            valueCallback.onReceiveValue(stringBuilder.toString());
                        }
                    } else if (a2 == null) {
                        this.a.a(a);
                    } else {
                        Intent b = this.a.o;
                        Context context = this.a.getContext();
                        String str = a2.activityInfo.packageName;
                        b.setPackage(str);
                        if (TbsConfig.APP_QB.equals(str)) {
                            b.putExtra("ChannelID", context.getApplicationContext().getPackageName());
                            b.putExtra("PosID", "4");
                        }
                        if (context.getApplicationInfo().targetSdkVersion >= 24 && VERSION.SDK_INT >= 24) {
                            b.addFlags(1);
                        }
                        if (!TextUtils.isEmpty(this.a.n)) {
                            b.putExtra("big_brother_source_key", this.a.n);
                        }
                        try {
                            context.startActivity(b);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (d.a.get() != null) {
                            ((ValueCallback) d.a.get()).onReceiveValue("once");
                        }
                    }
                    this.a.dismiss();
                }
            }
        });
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        b();
    }
}
