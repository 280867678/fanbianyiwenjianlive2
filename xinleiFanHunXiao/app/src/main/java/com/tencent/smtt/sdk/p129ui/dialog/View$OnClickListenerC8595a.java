package com.tencent.smtt.sdk.p129ui.dialog;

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
import com.tencent.smtt.sdk.p129ui.dialog.widget.RoundImageView;
import com.tencent.smtt.sdk.stat.MttLoader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Typography;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.a */
/* loaded from: classes12.dex */
public class View$OnClickListenerC8595a extends ArrayAdapter<C8598b> implements View.OnClickListener, ListAdapter {

    /* renamed from: a */
    private ArrayList<C8598b> f3861a;

    /* renamed from: b */
    private C8598b f3862b = null;

    /* renamed from: c */
    private Intent f3863c;

    /* renamed from: d */
    private WeakReference<ListView> f3864d;

    /* renamed from: e */
    private WeakReference<DialogC8600d> f3865e;

    /* renamed from: f */
    private C8598b f3866f;

    /* renamed from: g */
    private C8598b f3867g;

    /* renamed from: h */
    private List<C8598b> f3868h;

    /* renamed from: i */
    private Handler f3869i;

    /* renamed from: j */
    private String[] f3870j;

    public View$OnClickListenerC8595a(Context context, Intent intent, C8598b bVar, List<C8598b> list, C8598b bVar2, DialogC8600d dVar, ListView listView) {
        super(context, 0);
        m708a(dVar);
        m712a(listView);
        this.f3867g = bVar;
        this.f3863c = intent;
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) || MttLoader.isBrowserInstalled(context)) {
            this.f3866f = null;
        } else {
            this.f3866f = this.f3867g;
        }
        this.f3868h = list;
        this.f3869i = new Handler() { // from class: com.tencent.smtt.sdk.ui.dialog.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    View$OnClickListenerC8595a.this.m706b();
                }
            }
        };
        this.f3870j = new String[2];
        this.f3870j[0] = C8604e.m669b("x5_tbs_activity_picker_recommend_to_trim");
        this.f3870j[1] = C8604e.m669b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
        m714a(context, bVar2);
    }

    /* renamed from: a */
    private View m715a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, new ColorDrawable(Color.argb(41, 0, 0, 0)));
        stateListDrawable.addState(new int[]{-16842919}, new ColorDrawable(0));
        linearLayout.setBackgroundDrawable(stateListDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, C8599c.m690a(getContext(), 144.0f)));
        RoundImageView roundImageView = new RoundImageView(context);
        roundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C8599c.m690a(getContext(), 96.0f), C8599c.m690a(getContext(), 96.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        layoutParams.setMargins(C8599c.m690a(getContext(), 32.0f), C8599c.m690a(getContext(), 24.0f), C8599c.m690a(getContext(), 24.0f), C8599c.m690a(getContext(), 24.0f));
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
        textView2.setText(C8604e.m669b("x5_tbs_wechat_activity_picker_label_recommend"));
        textView2.setTextColor(Color.parseColor("#00CAFC"));
        textView2.setTextSize(1, 14.0f);
        textView2.setId(103);
        linearLayout2.addView(textView2);
        relativeLayout.addView(linearLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C8599c.m690a(getContext(), 48.0f), C8599c.m690a(getContext(), 48.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(0, 0, C8599c.m690a(getContext(), 32.0f), 0);
        imageView.setLayoutParams(layoutParams3);
        imageView.setImageDrawable(C8604e.m670a("x5_tbs_activity_picker_check"));
        imageView.setId(104);
        relativeLayout.addView(imageView);
        relativeLayout.setId(105);
        linearLayout.addView(relativeLayout);
        return linearLayout;
    }

    /* renamed from: a */
    private void m709a(C8598b bVar, View view) {
        String[] strArr;
        if (!(view == null || bVar == null)) {
            TextView textView = (TextView) view.findViewById(102);
            TextView textView2 = (TextView) view.findViewById(103);
            ImageView imageView = (ImageView) view.findViewById(104);
            View findViewById = view.findViewById(105);
            View findViewById2 = view.findViewById(106);
            ((ImageView) view.findViewById(101)).setImageDrawable(bVar.m704a());
            String replaceAll = bVar.m698b().trim().replaceAll(Typography.nbsp + "", "");
            for (String str : this.f3870j) {
                if (str != null && str.length() > 0) {
                    replaceAll = replaceAll.replaceAll(str, "");
                }
            }
            textView.setText(replaceAll);
            if (bVar.m697c() == null) {
                bVar.m702a(m710a(bVar));
            }
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewParent parent = view2.getParent();
                    if (parent instanceof View) {
                        View view3 = (View) parent;
                        if (view3.getTag() == View$OnClickListenerC8595a.this.f3866f) {
                            View$OnClickListenerC8595a.this.onClick(view3);
                        }
                    }
                }
            });
            if (TbsConfig.APP_QB.equals(bVar.m696d())) {
                textView2.setVisibility(0);
                textView2.setText(bVar.m692h());
            } else {
                textView2.setVisibility(8);
            }
            findViewById.setClickable(false);
            findViewById.setEnabled(false);
            if (bVar == this.f3862b) {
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
    private void m707a(boolean z) {
        DialogC8600d dVar;
        WeakReference<DialogC8600d> weakReference = this.f3865e;
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.m680a(z);
        }
    }

    /* renamed from: a */
    public static boolean m713a(Context context, String str) {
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
    private void m705b(Context context, C8598b bVar) {
        this.f3862b = bVar;
        C8598b bVar2 = this.f3862b;
        if (bVar2 != null) {
            m707a((bVar2.m695e() || this.f3862b.m694f()) ? true : m713a(context, this.f3862b.m696d()));
        }
    }

    /* renamed from: a */
    public ResolveInfo m710a(C8598b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.m696d())) {
            for (ResolveInfo resolveInfo : getContext().getPackageManager().queryIntentActivities(this.f3863c, 65536)) {
                if (bVar.m696d().equals(resolveInfo.activityInfo.packageName)) {
                    return resolveInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public C8598b m717a() {
        return this.f3862b;
    }

    /* renamed from: a */
    public C8598b getItem(int i) {
        if (i < 0 || i >= this.f3861a.size()) {
            return null;
        }
        return this.f3861a.get(i);
    }

    /* renamed from: a */
    void m714a(Context context, C8598b bVar) {
        C8598b bVar2;
        this.f3861a = new ArrayList<>();
        List<C8598b> list = this.f3868h;
        if (!(list == null || list.size() == 0)) {
            this.f3861a.addAll(this.f3868h);
        }
        boolean z = false;
        boolean z2 = false;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(this.f3863c, 65536)) {
            if (C8598b.m703a(context, resolveInfo.activityInfo.packageName) != null || resolveInfo.loadIcon(context.getPackageManager()) != null) {
                C8598b bVar3 = new C8598b(context, resolveInfo);
                C8598b bVar4 = this.f3866f;
                if (bVar4 != null && bVar4.m696d().equals(resolveInfo.activityInfo.packageName)) {
                    bVar3.m699a(this.f3866f.m694f());
                    bVar3.m700a(this.f3866f.m692h());
                    bVar3.m701a(this.f3866f.m704a());
                    this.f3861a.add(0, bVar3);
                    z = true;
                } else if (TbsConfig.APP_QB.equals(resolveInfo.activityInfo.packageName)) {
                    C8598b bVar5 = this.f3867g;
                    if (bVar5 != null) {
                        bVar3.m699a(bVar5.m694f());
                        bVar3.m700a(this.f3867g.m692h());
                        bVar3.m701a(this.f3867g.m704a());
                    }
                    this.f3861a.add(0, bVar3);
                } else {
                    this.f3861a.add(bVar3);
                }
                if (!z2 && bVar != null && bVar3.m696d().equals(bVar.m696d())) {
                    m705b(context, bVar3);
                    z2 = true;
                }
            }
        }
        if (!z && (bVar2 = this.f3866f) != null) {
            this.f3861a.add(0, bVar2);
        }
        if (!z2 && this.f3861a.size() > 0) {
            m705b(context, this.f3861a.get(0));
        }
    }

    /* renamed from: a */
    void m712a(ListView listView) {
        this.f3864d = new WeakReference<>(listView);
    }

    /* renamed from: a */
    void m708a(DialogC8600d dVar) {
        this.f3865e = new WeakReference<>(dVar);
    }

    /* renamed from: b */
    public void m706b() {
        View findViewWithTag;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f3869i.obtainMessage(1).sendToTarget();
            return;
        }
        ListView listView = this.f3864d.get();
        if (listView != null && (findViewWithTag = listView.findViewWithTag(this.f3866f)) != null) {
            m709a(this.f3866f, findViewWithTag);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.f3861a.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C8598b a = getItem(i);
        if (a == null) {
            return null;
        }
        if (view == null) {
            view = m715a(getContext());
        }
        m709a(a, view);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C8598b bVar;
        Object tag = view.getTag();
        if (tag != null && (tag instanceof C8598b) && (bVar = (C8598b) tag) != this.f3862b) {
            ViewParent parent = view.getParent();
            View view2 = null;
            if (parent instanceof View) {
                view2 = (View) parent;
            }
            C8598b bVar2 = this.f3862b;
            m705b(view.getContext(), bVar);
            m709a(bVar2, view2.findViewWithTag(bVar2));
            m709a(this.f3862b, view);
        }
    }
}
