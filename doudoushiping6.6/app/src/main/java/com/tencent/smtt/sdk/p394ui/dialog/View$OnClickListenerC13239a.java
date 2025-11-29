package com.tencent.smtt.sdk.p394ui.dialog;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.p394ui.dialog.widget.RoundImageView;
import com.tencent.smtt.sdk.stat.MttLoader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.C19749ac;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.a */
/* loaded from: classes5.dex */
public class View$OnClickListenerC13239a extends ArrayAdapter<C13242b> implements View.OnClickListener, ListAdapter {

    /* renamed from: a */
    private ArrayList<C13242b> f46316a;

    /* renamed from: b */
    private C13242b f46317b = null;

    /* renamed from: c */
    private Intent f46318c;

    /* renamed from: d */
    private WeakReference<ListView> f46319d;

    /* renamed from: e */
    private WeakReference<DialogC13244d> f46320e;

    /* renamed from: f */
    private C13242b f46321f;

    /* renamed from: g */
    private C13242b f46322g;

    /* renamed from: h */
    private List<C13242b> f46323h;

    /* renamed from: i */
    private Handler f46324i;

    /* renamed from: j */
    private String[] f46325j;

    public View$OnClickListenerC13239a(Context context, Intent intent, C13242b bVar, List<C13242b> list, C13242b bVar2, DialogC13244d dVar, ListView listView) {
        super(context, 0);
        m26782a(dVar);
        m26786a(listView);
        this.f46322g = bVar;
        this.f46318c = intent;
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) || MttLoader.isBrowserInstalled(context)) {
            this.f46321f = null;
        } else {
            this.f46321f = this.f46322g;
        }
        this.f46323h = list;
        this.f46324i = new Handler() { // from class: com.tencent.smtt.sdk.ui.dialog.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    View$OnClickListenerC13239a.this.m26780b();
                }
            }
        };
        this.f46325j = new String[2];
        this.f46325j[0] = C13248e.m26743b("x5_tbs_activity_picker_recommend_to_trim");
        this.f46325j[1] = C13248e.m26743b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
        m26788a(context, bVar2);
    }

    /* renamed from: a */
    private View m26789a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, new ColorDrawable(Color.argb(41, 0, 0, 0)));
        stateListDrawable.addState(new int[]{-16842919}, new ColorDrawable(0));
        linearLayout.setBackgroundDrawable(stateListDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, C13243c.m26764a(getContext(), 144.0f)));
        RoundImageView roundImageView = new RoundImageView(context);
        roundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C13243c.m26764a(getContext(), 96.0f), C13243c.m26764a(getContext(), 96.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        layoutParams.setMargins(C13243c.m26764a(getContext(), 32.0f), C13243c.m26764a(getContext(), 24.0f), C13243c.m26764a(getContext(), 24.0f), C13243c.m26764a(getContext(), 24.0f));
        roundImageView.setLayoutParams(layoutParams);
        roundImageView.setId(101);
        relativeLayout.addView(roundImageView);
        LinearLayout linearLayout2 = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, 101);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setMaxLines(1);
        textView.setTextColor(Color.rgb(29, 29, 29));
        textView.setTextSize(1, 17.0f);
        textView.setId(102);
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(context);
        textView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView2.setText(C13248e.m26743b("x5_tbs_wechat_activity_picker_label_recommend"));
        textView2.setTextColor(Color.parseColor("#00CAFC"));
        textView2.setTextSize(1, 14.0f);
        textView2.setId(103);
        linearLayout2.addView(textView2);
        relativeLayout.addView(linearLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C13243c.m26764a(getContext(), 48.0f), C13243c.m26764a(getContext(), 48.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(0, 0, C13243c.m26764a(getContext(), 32.0f), 0);
        imageView.setLayoutParams(layoutParams3);
        imageView.setImageDrawable(C13248e.m26744a("x5_tbs_activity_picker_check"));
        imageView.setId(104);
        relativeLayout.addView(imageView);
        relativeLayout.setId(105);
        linearLayout.addView(relativeLayout);
        return linearLayout;
    }

    /* renamed from: a */
    private void m26783a(C13242b bVar, View view) {
        String[] strArr;
        if (!(view == null || bVar == null)) {
            TextView textView = (TextView) view.findViewById(102);
            TextView textView2 = (TextView) view.findViewById(103);
            ImageView imageView = (ImageView) view.findViewById(104);
            View findViewById = view.findViewById(105);
            View findViewById2 = view.findViewById(106);
            ((ImageView) view.findViewById(101)).setImageDrawable(bVar.m26778a());
            String replaceAll = bVar.m26772b().trim().replaceAll(C19749ac.f60356f + "", "");
            for (String str : this.f46325j) {
                if (str != null && str.length() > 0) {
                    replaceAll = replaceAll.replaceAll(str, "");
                }
            }
            textView.setText(replaceAll);
            if (bVar.m26771c() == null) {
                bVar.m26776a(m26784a(bVar));
            }
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewParent parent = view2.getParent();
                    if (parent instanceof View) {
                        View view3 = (View) parent;
                        if (view3.getTag() == View$OnClickListenerC13239a.this.f46321f) {
                            View$OnClickListenerC13239a.this.onClick(view3);
                        }
                    }
                }
            });
            if (TbsConfig.APP_QB.equals(bVar.m26770d())) {
                textView2.setVisibility(0);
                textView2.setText(bVar.m26766h());
            } else {
                textView2.setVisibility(8);
            }
            findViewById.setClickable(false);
            findViewById.setEnabled(false);
            if (bVar == this.f46317b) {
                imageView.setVisibility(0);
                if (findViewById2 != null) {
                    findViewById2.setVisibility(0);
                }
            } else {
                imageView.setVisibility(8);
                if (findViewById2 != null) {
                    findViewById2.setVisibility(8);
                }
            }
            view.setTag(bVar);
            view.setOnClickListener(this);
        }
    }

    /* renamed from: a */
    private void m26781a(boolean z) {
        DialogC13244d dVar;
        WeakReference<DialogC13244d> weakReference = this.f46320e;
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.m26754a(z);
        }
    }

    /* renamed from: a */
    public static boolean m26787a(Context context, String str) {
        if (str != null && !"".equals(str)) {
            try {
                context.getPackageManager().getApplicationInfo(str, 8192);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    private void m26779b(Context context, C13242b bVar) {
        this.f46317b = bVar;
        C13242b bVar2 = this.f46317b;
        if (bVar2 != null) {
            m26781a((bVar2.m26769e() || this.f46317b.m26768f()) ? true : m26787a(context, this.f46317b.m26770d()));
        }
    }

    /* renamed from: a */
    public ResolveInfo m26784a(C13242b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.m26770d())) {
            for (ResolveInfo resolveInfo : getContext().getPackageManager().queryIntentActivities(this.f46318c, 65536)) {
                if (bVar.m26770d().equals(resolveInfo.activityInfo.packageName)) {
                    return resolveInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public C13242b m26791a() {
        return this.f46317b;
    }

    /* renamed from: a */
    public C13242b getItem(int i) {
        if (i < 0 || i >= this.f46316a.size()) {
            return null;
        }
        return this.f46316a.get(i);
    }

    /* renamed from: a */
    void m26788a(Context context, C13242b bVar) {
        C13242b bVar2;
        this.f46316a = new ArrayList<>();
        List<C13242b> list = this.f46323h;
        if (!(list == null || list.size() == 0)) {
            this.f46316a.addAll(this.f46323h);
        }
        boolean z = false;
        boolean z2 = false;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(this.f46318c, 65536)) {
            if (C13242b.m26777a(context, resolveInfo.activityInfo.packageName) != null || resolveInfo.loadIcon(context.getPackageManager()) != null) {
                C13242b bVar3 = new C13242b(context, resolveInfo);
                C13242b bVar4 = this.f46321f;
                if (bVar4 != null && bVar4.m26770d().equals(resolveInfo.activityInfo.packageName)) {
                    bVar3.m26773a(this.f46321f.m26768f());
                    bVar3.m26774a(this.f46321f.m26766h());
                    bVar3.m26775a(this.f46321f.m26778a());
                    this.f46316a.add(0, bVar3);
                    z = true;
                } else if (TbsConfig.APP_QB.equals(resolveInfo.activityInfo.packageName)) {
                    C13242b bVar5 = this.f46322g;
                    if (bVar5 != null) {
                        bVar3.m26773a(bVar5.m26768f());
                        bVar3.m26774a(this.f46322g.m26766h());
                        bVar3.m26775a(this.f46322g.m26778a());
                    }
                    this.f46316a.add(0, bVar3);
                } else {
                    this.f46316a.add(bVar3);
                }
                if (!z2 && bVar != null && bVar3.m26770d().equals(bVar.m26770d())) {
                    m26779b(context, bVar3);
                    z2 = true;
                }
            }
        }
        if (!z && (bVar2 = this.f46321f) != null) {
            this.f46316a.add(0, bVar2);
        }
        if (!z2 && this.f46316a.size() > 0) {
            m26779b(context, this.f46316a.get(0));
        }
    }

    /* renamed from: a */
    void m26786a(ListView listView) {
        this.f46319d = new WeakReference<>(listView);
    }

    /* renamed from: a */
    void m26782a(DialogC13244d dVar) {
        this.f46320e = new WeakReference<>(dVar);
    }

    /* renamed from: b */
    public void m26780b() {
        View findViewWithTag;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f46324i.obtainMessage(1).sendToTarget();
            return;
        }
        ListView listView = this.f46319d.get();
        if (listView != null && (findViewWithTag = listView.findViewWithTag(this.f46321f)) != null) {
            m26783a(this.f46321f, findViewWithTag);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.f46316a.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C13242b a = getItem(i);
        if (a == null) {
            return null;
        }
        if (view == null) {
            view = m26789a(getContext());
        }
        m26783a(a, view);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C13242b bVar;
        Object tag = view.getTag();
        if (tag != null && (tag instanceof C13242b) && (bVar = (C13242b) tag) != this.f46317b) {
            ViewParent parent = view.getParent();
            View view2 = null;
            if (parent instanceof View) {
                view2 = (View) parent;
            }
            C13242b bVar2 = this.f46317b;
            m26779b(view.getContext(), bVar);
            m26783a(bVar2, view2.findViewWithTag(bVar2));
            m26783a(this.f46317b, view);
        }
    }
}
