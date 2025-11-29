package com.tencent.smtt.sdk.p034ui.dialog;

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
import com.tencent.smtt.sdk.p034ui.dialog.widget.RoundImageView;
import com.tencent.smtt.sdk.stat.MttLoader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.a */
/* loaded from: classes4.dex */
public class View$OnClickListenerC2646a extends ArrayAdapter<C2649b> implements View.OnClickListener, ListAdapter {

    /* renamed from: a */
    public ArrayList<C2649b> f1830a;

    /* renamed from: b */
    public C2649b f1831b = null;

    /* renamed from: c */
    public Intent f1832c;

    /* renamed from: d */
    public WeakReference<ListView> f1833d;

    /* renamed from: e */
    public WeakReference<DialogC2651d> f1834e;

    /* renamed from: f */
    public C2649b f1835f;

    /* renamed from: g */
    public C2649b f1836g;

    /* renamed from: h */
    public List<C2649b> f1837h;

    /* renamed from: i */
    public Handler f1838i;

    /* renamed from: j */
    public String[] f1839j;

    public View$OnClickListenerC2646a(Context context, Intent intent, C2649b bVar, List<C2649b> list, C2649b bVar2, DialogC2651d dVar, ListView listView) {
        super(context, 0);
        m416a(dVar);
        m420a(listView);
        this.f1836g = bVar;
        this.f1832c = intent;
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) || MttLoader.isBrowserInstalled(context)) {
            this.f1835f = null;
        } else {
            this.f1835f = this.f1836g;
        }
        this.f1837h = list;
        this.f1838i = new Handler() { // from class: com.tencent.smtt.sdk.ui.dialog.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    View$OnClickListenerC2646a.this.m414b();
                }
            }
        };
        String[] strArr = new String[2];
        this.f1839j = strArr;
        strArr[0] = C2655e.m377b("x5_tbs_activity_picker_recommend_to_trim");
        this.f1839j[1] = C2655e.m377b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
        m422a(context, bVar2);
    }

    /* renamed from: a */
    private View m423a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, new ColorDrawable(Color.argb(41, 0, 0, 0)));
        stateListDrawable.addState(new int[]{-16842919}, new ColorDrawable(0));
        linearLayout.setBackgroundDrawable(stateListDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, C2650c.m398a(getContext(), 144.0f)));
        RoundImageView roundImageView = new RoundImageView(context);
        roundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C2650c.m398a(getContext(), 96.0f), C2650c.m398a(getContext(), 96.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        layoutParams.setMargins(C2650c.m398a(getContext(), 32.0f), C2650c.m398a(getContext(), 24.0f), C2650c.m398a(getContext(), 24.0f), C2650c.m398a(getContext(), 24.0f));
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
        textView2.setText(C2655e.m377b("x5_tbs_wechat_activity_picker_label_recommend"));
        textView2.setTextColor(Color.parseColor("#00CAFC"));
        textView2.setTextSize(1, 14.0f);
        textView2.setId(103);
        linearLayout2.addView(textView2);
        relativeLayout.addView(linearLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C2650c.m398a(getContext(), 48.0f), C2650c.m398a(getContext(), 48.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(0, 0, C2650c.m398a(getContext(), 32.0f), 0);
        imageView.setLayoutParams(layoutParams3);
        imageView.setImageDrawable(C2655e.m378a("x5_tbs_activity_picker_check"));
        imageView.setId(104);
        relativeLayout.addView(imageView);
        relativeLayout.setId(105);
        linearLayout.addView(relativeLayout);
        return linearLayout;
    }

    /* renamed from: a */
    private void m417a(C2649b bVar, View view) {
        String[] strArr;
        if (!(view == null || bVar == null)) {
            TextView textView = (TextView) view.findViewById(102);
            TextView textView2 = (TextView) view.findViewById(103);
            ImageView imageView = (ImageView) view.findViewById(104);
            View findViewById = view.findViewById(105);
            View findViewById2 = view.findViewById(106);
            ((ImageView) view.findViewById(101)).setImageDrawable(bVar.m412a());
            String replaceAll = bVar.m406b().trim().replaceAll(" ", "");
            for (String str : this.f1839j) {
                if (str != null && str.length() > 0) {
                    replaceAll = replaceAll.replaceAll(str, "");
                }
            }
            textView.setText(replaceAll);
            if (bVar.m405c() == null) {
                bVar.m410a(m418a(bVar));
            }
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewParent parent = view2.getParent();
                    if (parent instanceof View) {
                        View view3 = (View) parent;
                        if (view3.getTag() == View$OnClickListenerC2646a.this.f1835f) {
                            View$OnClickListenerC2646a.this.onClick(view3);
                        }
                    }
                }
            });
            if (TbsConfig.APP_QB.equals(bVar.m404d())) {
                textView2.setVisibility(0);
                textView2.setText(bVar.m400h());
            } else {
                textView2.setVisibility(8);
            }
            findViewById.setClickable(false);
            findViewById.setEnabled(false);
            if (bVar == this.f1831b) {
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
    private void m415a(boolean z) {
        DialogC2651d dVar;
        WeakReference<DialogC2651d> weakReference = this.f1834e;
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.m388a(z);
        }
    }

    /* renamed from: a */
    public static boolean m421a(Context context, String str) {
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
    private void m413b(Context context, C2649b bVar) {
        this.f1831b = bVar;
        if (bVar != null) {
            m415a((bVar.m403e() || this.f1831b.m402f()) ? true : m421a(context, this.f1831b.m404d()));
        }
    }

    /* renamed from: a */
    public ResolveInfo m418a(C2649b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.m404d())) {
            for (ResolveInfo resolveInfo : getContext().getPackageManager().queryIntentActivities(this.f1832c, 65536)) {
                if (bVar.m404d().equals(resolveInfo.activityInfo.packageName)) {
                    return resolveInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public C2649b m425a() {
        return this.f1831b;
    }

    /* renamed from: a */
    public C2649b getItem(int i) {
        if (i < 0 || i >= this.f1830a.size()) {
            return null;
        }
        return this.f1830a.get(i);
    }

    /* renamed from: a */
    public void m422a(Context context, C2649b bVar) {
        C2649b bVar2;
        this.f1830a = new ArrayList<>();
        List<C2649b> list = this.f1837h;
        if (!(list == null || list.size() == 0)) {
            this.f1830a.addAll(this.f1837h);
        }
        boolean z = false;
        boolean z2 = false;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(this.f1832c, 65536)) {
            if (C2649b.m411a(context, resolveInfo.activityInfo.packageName) != null || resolveInfo.loadIcon(context.getPackageManager()) != null) {
                C2649b bVar3 = new C2649b(context, resolveInfo);
                C2649b bVar4 = this.f1835f;
                if (bVar4 != null && bVar4.m404d().equals(resolveInfo.activityInfo.packageName)) {
                    bVar3.m407a(this.f1835f.m402f());
                    bVar3.m408a(this.f1835f.m400h());
                    bVar3.m409a(this.f1835f.m412a());
                    this.f1830a.add(0, bVar3);
                    z = true;
                } else if (TbsConfig.APP_QB.equals(resolveInfo.activityInfo.packageName)) {
                    C2649b bVar5 = this.f1836g;
                    if (bVar5 != null) {
                        bVar3.m407a(bVar5.m402f());
                        bVar3.m408a(this.f1836g.m400h());
                        bVar3.m409a(this.f1836g.m412a());
                    }
                    this.f1830a.add(0, bVar3);
                } else {
                    this.f1830a.add(bVar3);
                }
                if (!z2 && bVar != null && bVar3.m404d().equals(bVar.m404d())) {
                    m413b(context, bVar3);
                    z2 = true;
                }
            }
        }
        if (!z && (bVar2 = this.f1835f) != null) {
            this.f1830a.add(0, bVar2);
        }
        if (!z2 && this.f1830a.size() > 0) {
            m413b(context, this.f1830a.get(0));
        }
    }

    /* renamed from: a */
    public void m420a(ListView listView) {
        this.f1833d = new WeakReference<>(listView);
    }

    /* renamed from: a */
    public void m416a(DialogC2651d dVar) {
        this.f1834e = new WeakReference<>(dVar);
    }

    /* renamed from: b */
    public void m414b() {
        View findViewWithTag;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f1838i.obtainMessage(1).sendToTarget();
            return;
        }
        ListView listView = this.f1833d.get();
        if (listView != null && (findViewWithTag = listView.findViewWithTag(this.f1835f)) != null) {
            m417a(this.f1835f, findViewWithTag);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.f1830a.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C2649b a = getItem(i);
        if (a == null) {
            return null;
        }
        if (view == null) {
            view = m423a(getContext());
        }
        m417a(a, view);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C2649b bVar;
        Object tag = view.getTag();
        if (tag != null && (tag instanceof C2649b) && (bVar = (C2649b) tag) != this.f1831b) {
            ViewParent parent = view.getParent();
            View view2 = null;
            if (parent instanceof View) {
                view2 = (View) parent;
            }
            C2649b bVar2 = this.f1831b;
            m413b(view.getContext(), bVar);
            m417a(bVar2, view2.findViewWithTag(bVar2));
            m417a(this.f1831b, view);
        }
    }
}
