package com.tencent.smtt.sdk.p378ui.dialog;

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
import com.tencent.smtt.sdk.p378ui.dialog.widget.RoundImageView;
import com.tencent.smtt.sdk.stat.MttLoader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.a */
/* loaded from: classes2.dex */
public class View$OnClickListenerC4852a extends ArrayAdapter<C4855b> implements View.OnClickListener, ListAdapter {

    /* renamed from: a */
    public ArrayList<C4855b> f33632a;

    /* renamed from: b */
    public C4855b f33633b = null;

    /* renamed from: c */
    public Intent f33634c;

    /* renamed from: d */
    public WeakReference<ListView> f33635d;

    /* renamed from: e */
    public WeakReference<DialogC4857d> f33636e;

    /* renamed from: f */
    public C4855b f33637f;

    /* renamed from: g */
    public C4855b f33638g;

    /* renamed from: h */
    public List<C4855b> f33639h;

    /* renamed from: i */
    public Handler f33640i;

    /* renamed from: j */
    public String[] f33641j;

    public View$OnClickListenerC4852a(Context context, Intent intent, C4855b bVar, List<C4855b> list, C4855b bVar2, DialogC4857d dVar, ListView listView) {
        super(context, 0);
        m7787a(dVar);
        m7791a(listView);
        this.f33638g = bVar;
        this.f33634c = intent;
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) || MttLoader.isBrowserInstalled(context)) {
            this.f33637f = null;
        } else {
            this.f33637f = this.f33638g;
        }
        this.f33639h = list;
        this.f33640i = new Handler() { // from class: com.tencent.smtt.sdk.ui.dialog.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    View$OnClickListenerC4852a.this.m7785b();
                }
            }
        };
        this.f33641j = new String[2];
        this.f33641j[0] = C4861e.m7748b("x5_tbs_activity_picker_recommend_to_trim");
        this.f33641j[1] = C4861e.m7748b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
        m7793a(context, bVar2);
    }

    /* renamed from: a */
    private View m7794a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, new ColorDrawable(Color.argb(41, 0, 0, 0)));
        stateListDrawable.addState(new int[]{-16842919}, new ColorDrawable(0));
        linearLayout.setBackgroundDrawable(stateListDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, C4856c.m7769a(getContext(), 144.0f)));
        RoundImageView roundImageView = new RoundImageView(context);
        roundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C4856c.m7769a(getContext(), 96.0f), C4856c.m7769a(getContext(), 96.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        layoutParams.setMargins(C4856c.m7769a(getContext(), 32.0f), C4856c.m7769a(getContext(), 24.0f), C4856c.m7769a(getContext(), 24.0f), C4856c.m7769a(getContext(), 24.0f));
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
        textView2.setText(C4861e.m7748b("x5_tbs_wechat_activity_picker_label_recommend"));
        textView2.setTextColor(Color.parseColor("#00CAFC"));
        textView2.setTextSize(1, 14.0f);
        textView2.setId(103);
        linearLayout2.addView(textView2);
        relativeLayout.addView(linearLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C4856c.m7769a(getContext(), 48.0f), C4856c.m7769a(getContext(), 48.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(0, 0, C4856c.m7769a(getContext(), 32.0f), 0);
        imageView.setLayoutParams(layoutParams3);
        imageView.setImageDrawable(C4861e.m7749a("x5_tbs_activity_picker_check"));
        imageView.setId(104);
        relativeLayout.addView(imageView);
        relativeLayout.setId(105);
        linearLayout.addView(relativeLayout);
        return linearLayout;
    }

    /* renamed from: a */
    private void m7788a(C4855b bVar, View view) {
        String[] strArr;
        if (!(view == null || bVar == null)) {
            TextView textView = (TextView) view.findViewById(102);
            TextView textView2 = (TextView) view.findViewById(103);
            ImageView imageView = (ImageView) view.findViewById(104);
            View findViewById = view.findViewById(105);
            View findViewById2 = view.findViewById(106);
            ((ImageView) view.findViewById(101)).setImageDrawable(bVar.m7783a());
            String replaceAll = bVar.m7777b().trim().replaceAll(" ", "");
            for (String str : this.f33641j) {
                if (str != null && str.length() > 0) {
                    replaceAll = replaceAll.replaceAll(str, "");
                }
            }
            textView.setText(replaceAll);
            if (bVar.m7776c() == null) {
                bVar.m7781a(m7789a(bVar));
            }
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewParent parent = view2.getParent();
                    if (parent instanceof View) {
                        View view3 = (View) parent;
                        if (view3.getTag() == View$OnClickListenerC4852a.this.f33637f) {
                            View$OnClickListenerC4852a.this.onClick(view3);
                        }
                    }
                }
            });
            if (TbsConfig.APP_QB.equals(bVar.m7775d())) {
                textView2.setVisibility(0);
                textView2.setText(bVar.m7771h());
            } else {
                textView2.setVisibility(8);
            }
            findViewById.setClickable(false);
            findViewById.setEnabled(false);
            if (bVar == this.f33633b) {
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
    private void m7786a(boolean z) {
        DialogC4857d dVar;
        WeakReference<DialogC4857d> weakReference = this.f33636e;
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.m7759a(z);
        }
    }

    /* renamed from: a */
    public static boolean m7792a(Context context, String str) {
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
    private void m7784b(Context context, C4855b bVar) {
        this.f33633b = bVar;
        C4855b bVar2 = this.f33633b;
        if (bVar2 != null) {
            m7786a((bVar2.m7774e() || this.f33633b.m7773f()) ? true : m7792a(context, this.f33633b.m7775d()));
        }
    }

    /* renamed from: a */
    public ResolveInfo m7789a(C4855b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.m7775d())) {
            for (ResolveInfo resolveInfo : getContext().getPackageManager().queryIntentActivities(this.f33634c, 65536)) {
                if (bVar.m7775d().equals(resolveInfo.activityInfo.packageName)) {
                    return resolveInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public C4855b m7796a() {
        return this.f33633b;
    }

    /* renamed from: a */
    public C4855b getItem(int i) {
        if (i < 0 || i >= this.f33632a.size()) {
            return null;
        }
        return this.f33632a.get(i);
    }

    /* renamed from: a */
    public void m7793a(Context context, C4855b bVar) {
        C4855b bVar2;
        this.f33632a = new ArrayList<>();
        List<C4855b> list = this.f33639h;
        if (!(list == null || list.size() == 0)) {
            this.f33632a.addAll(this.f33639h);
        }
        boolean z = false;
        boolean z2 = false;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(this.f33634c, 65536)) {
            if (C4855b.m7782a(context, resolveInfo.activityInfo.packageName) != null || resolveInfo.loadIcon(context.getPackageManager()) != null) {
                C4855b bVar3 = new C4855b(context, resolveInfo);
                C4855b bVar4 = this.f33637f;
                if (bVar4 != null && bVar4.m7775d().equals(resolveInfo.activityInfo.packageName)) {
                    bVar3.m7778a(this.f33637f.m7773f());
                    bVar3.m7779a(this.f33637f.m7771h());
                    bVar3.m7780a(this.f33637f.m7783a());
                    this.f33632a.add(0, bVar3);
                    z = true;
                } else if (TbsConfig.APP_QB.equals(resolveInfo.activityInfo.packageName)) {
                    C4855b bVar5 = this.f33638g;
                    if (bVar5 != null) {
                        bVar3.m7778a(bVar5.m7773f());
                        bVar3.m7779a(this.f33638g.m7771h());
                        bVar3.m7780a(this.f33638g.m7783a());
                    }
                    this.f33632a.add(0, bVar3);
                } else {
                    this.f33632a.add(bVar3);
                }
                if (!z2 && bVar != null && bVar3.m7775d().equals(bVar.m7775d())) {
                    m7784b(context, bVar3);
                    z2 = true;
                }
            }
        }
        if (!z && (bVar2 = this.f33637f) != null) {
            this.f33632a.add(0, bVar2);
        }
        if (!z2 && this.f33632a.size() > 0) {
            m7784b(context, this.f33632a.get(0));
        }
    }

    /* renamed from: a */
    public void m7791a(ListView listView) {
        this.f33635d = new WeakReference<>(listView);
    }

    /* renamed from: a */
    public void m7787a(DialogC4857d dVar) {
        this.f33636e = new WeakReference<>(dVar);
    }

    /* renamed from: b */
    public void m7785b() {
        View findViewWithTag;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f33640i.obtainMessage(1).sendToTarget();
            return;
        }
        ListView listView = this.f33635d.get();
        if (listView != null && (findViewWithTag = listView.findViewWithTag(this.f33637f)) != null) {
            m7788a(this.f33637f, findViewWithTag);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.f33632a.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C4855b a = getItem(i);
        if (a == null) {
            return null;
        }
        if (view == null) {
            view = m7794a(getContext());
        }
        m7788a(a, view);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C4855b bVar;
        Object tag = view.getTag();
        if (tag != null && (tag instanceof C4855b) && (bVar = (C4855b) tag) != this.f33633b) {
            ViewParent parent = view.getParent();
            View view2 = null;
            if (parent instanceof View) {
                view2 = (View) parent;
            }
            C4855b bVar2 = this.f33633b;
            m7784b(view.getContext(), bVar);
            m7788a(bVar2, view2.findViewWithTag(bVar2));
            m7788a(this.f33633b, view);
        }
    }
}
