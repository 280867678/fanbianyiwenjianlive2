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
/* loaded from: classes9.dex */
public class View$OnClickListenerC8601a extends ArrayAdapter<C8604b> implements View.OnClickListener, ListAdapter {

    /* renamed from: a */
    private ArrayList<C8604b> f3859a;

    /* renamed from: b */
    private C8604b f3860b = null;

    /* renamed from: c */
    private Intent f3861c;

    /* renamed from: d */
    private WeakReference<ListView> f3862d;

    /* renamed from: e */
    private WeakReference<DialogC8606d> f3863e;

    /* renamed from: f */
    private C8604b f3864f;

    /* renamed from: g */
    private C8604b f3865g;

    /* renamed from: h */
    private List<C8604b> f3866h;

    /* renamed from: i */
    private Handler f3867i;

    /* renamed from: j */
    private String[] f3868j;

    public View$OnClickListenerC8601a(Context context, Intent intent, C8604b bVar, List<C8604b> list, C8604b bVar2, DialogC8606d dVar, ListView listView) {
        super(context, 0);
        m581a(dVar);
        m585a(listView);
        this.f3865g = bVar;
        this.f3861c = intent;
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) || MttLoader.isBrowserInstalled(context)) {
            this.f3864f = null;
        } else {
            this.f3864f = this.f3865g;
        }
        this.f3866h = list;
        this.f3867i = new Handler() { // from class: com.tencent.smtt.sdk.ui.dialog.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    View$OnClickListenerC8601a.this.m579b();
                }
            }
        };
        this.f3868j = new String[2];
        this.f3868j[0] = C8610e.m542b("x5_tbs_activity_picker_recommend_to_trim");
        this.f3868j[1] = C8610e.m542b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
        m587a(context, bVar2);
    }

    /* renamed from: a */
    private View m588a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, new ColorDrawable(Color.argb(41, 0, 0, 0)));
        stateListDrawable.addState(new int[]{-16842919}, new ColorDrawable(0));
        linearLayout.setBackgroundDrawable(stateListDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, C8605c.m563a(getContext(), 144.0f)));
        RoundImageView roundImageView = new RoundImageView(context);
        roundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C8605c.m563a(getContext(), 96.0f), C8605c.m563a(getContext(), 96.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        layoutParams.setMargins(C8605c.m563a(getContext(), 32.0f), C8605c.m563a(getContext(), 24.0f), C8605c.m563a(getContext(), 24.0f), C8605c.m563a(getContext(), 24.0f));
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
        textView2.setText(C8610e.m542b("x5_tbs_wechat_activity_picker_label_recommend"));
        textView2.setTextColor(Color.parseColor("#00CAFC"));
        textView2.setTextSize(1, 14.0f);
        textView2.setId(103);
        linearLayout2.addView(textView2);
        relativeLayout.addView(linearLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C8605c.m563a(getContext(), 48.0f), C8605c.m563a(getContext(), 48.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(0, 0, C8605c.m563a(getContext(), 32.0f), 0);
        imageView.setLayoutParams(layoutParams3);
        imageView.setImageDrawable(C8610e.m543a("x5_tbs_activity_picker_check"));
        imageView.setId(104);
        relativeLayout.addView(imageView);
        relativeLayout.setId(105);
        linearLayout.addView(relativeLayout);
        return linearLayout;
    }

    /* renamed from: a */
    private void m582a(C8604b bVar, View view) {
        String[] strArr;
        if (!(view == null || bVar == null)) {
            TextView textView = (TextView) view.findViewById(102);
            TextView textView2 = (TextView) view.findViewById(103);
            ImageView imageView = (ImageView) view.findViewById(104);
            View findViewById = view.findViewById(105);
            View findViewById2 = view.findViewById(106);
            ((ImageView) view.findViewById(101)).setImageDrawable(bVar.m577a());
            String replaceAll = bVar.m571b().trim().replaceAll(Typography.nbsp + "", "");
            for (String str : this.f3868j) {
                if (str != null && str.length() > 0) {
                    replaceAll = replaceAll.replaceAll(str, "");
                }
            }
            textView.setText(replaceAll);
            if (bVar.m570c() == null) {
                bVar.m575a(m583a(bVar));
            }
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewParent parent = view2.getParent();
                    if (parent instanceof View) {
                        View view3 = (View) parent;
                        if (view3.getTag() == View$OnClickListenerC8601a.this.f3864f) {
                            View$OnClickListenerC8601a.this.onClick(view3);
                        }
                    }
                }
            });
            if (TbsConfig.APP_QB.equals(bVar.m569d())) {
                textView2.setVisibility(0);
                textView2.setText(bVar.m565h());
            } else {
                textView2.setVisibility(8);
            }
            findViewById.setClickable(false);
            findViewById.setEnabled(false);
            if (bVar == this.f3860b) {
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
    private void m580a(boolean z) {
        DialogC8606d dVar;
        WeakReference<DialogC8606d> weakReference = this.f3863e;
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.m553a(z);
        }
    }

    /* renamed from: a */
    public static boolean m586a(Context context, String str) {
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
    private void m578b(Context context, C8604b bVar) {
        this.f3860b = bVar;
        C8604b bVar2 = this.f3860b;
        if (bVar2 != null) {
            m580a((bVar2.m568e() || this.f3860b.m567f()) ? true : m586a(context, this.f3860b.m569d()));
        }
    }

    /* renamed from: a */
    public ResolveInfo m583a(C8604b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.m569d())) {
            for (ResolveInfo resolveInfo : getContext().getPackageManager().queryIntentActivities(this.f3861c, 65536)) {
                if (bVar.m569d().equals(resolveInfo.activityInfo.packageName)) {
                    return resolveInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public C8604b m590a() {
        return this.f3860b;
    }

    /* renamed from: a */
    public C8604b getItem(int i) {
        if (i < 0 || i >= this.f3859a.size()) {
            return null;
        }
        return this.f3859a.get(i);
    }

    /* renamed from: a */
    void m587a(Context context, C8604b bVar) {
        C8604b bVar2;
        this.f3859a = new ArrayList<>();
        List<C8604b> list = this.f3866h;
        if (!(list == null || list.size() == 0)) {
            this.f3859a.addAll(this.f3866h);
        }
        boolean z = false;
        boolean z2 = false;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(this.f3861c, 65536)) {
            if (C8604b.m576a(context, resolveInfo.activityInfo.packageName) != null || resolveInfo.loadIcon(context.getPackageManager()) != null) {
                C8604b bVar3 = new C8604b(context, resolveInfo);
                C8604b bVar4 = this.f3864f;
                if (bVar4 != null && bVar4.m569d().equals(resolveInfo.activityInfo.packageName)) {
                    bVar3.m572a(this.f3864f.m567f());
                    bVar3.m573a(this.f3864f.m565h());
                    bVar3.m574a(this.f3864f.m577a());
                    this.f3859a.add(0, bVar3);
                    z = true;
                } else if (TbsConfig.APP_QB.equals(resolveInfo.activityInfo.packageName)) {
                    C8604b bVar5 = this.f3865g;
                    if (bVar5 != null) {
                        bVar3.m572a(bVar5.m567f());
                        bVar3.m573a(this.f3865g.m565h());
                        bVar3.m574a(this.f3865g.m577a());
                    }
                    this.f3859a.add(0, bVar3);
                } else {
                    this.f3859a.add(bVar3);
                }
                if (!z2 && bVar != null && bVar3.m569d().equals(bVar.m569d())) {
                    m578b(context, bVar3);
                    z2 = true;
                }
            }
        }
        if (!z && (bVar2 = this.f3864f) != null) {
            this.f3859a.add(0, bVar2);
        }
        if (!z2 && this.f3859a.size() > 0) {
            m578b(context, this.f3859a.get(0));
        }
    }

    /* renamed from: a */
    void m585a(ListView listView) {
        this.f3862d = new WeakReference<>(listView);
    }

    /* renamed from: a */
    void m581a(DialogC8606d dVar) {
        this.f3863e = new WeakReference<>(dVar);
    }

    /* renamed from: b */
    public void m579b() {
        View findViewWithTag;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f3867i.obtainMessage(1).sendToTarget();
            return;
        }
        ListView listView = this.f3862d.get();
        if (listView != null && (findViewWithTag = listView.findViewWithTag(this.f3864f)) != null) {
            m582a(this.f3864f, findViewWithTag);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.f3859a.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C8604b a = getItem(i);
        if (a == null) {
            return null;
        }
        if (view == null) {
            view = m588a(getContext());
        }
        m582a(a, view);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C8604b bVar;
        Object tag = view.getTag();
        if (tag != null && (tag instanceof C8604b) && (bVar = (C8604b) tag) != this.f3860b) {
            ViewParent parent = view.getParent();
            View view2 = null;
            if (parent instanceof View) {
                view2 = (View) parent;
            }
            C8604b bVar2 = this.f3860b;
            m578b(view.getContext(), bVar);
            m582a(bVar2, view2.findViewWithTag(bVar2));
            m582a(this.f3860b, view);
        }
    }
}
