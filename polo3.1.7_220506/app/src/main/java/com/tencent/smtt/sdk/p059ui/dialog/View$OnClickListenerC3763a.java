package com.tencent.smtt.sdk.p059ui.dialog;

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
import com.tencent.smtt.sdk.p059ui.dialog.widget.RoundImageView;
import com.tencent.smtt.sdk.stat.MttLoader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.a */
/* loaded from: classes2.dex */
public class View$OnClickListenerC3763a extends ArrayAdapter<C3766b> implements View.OnClickListener, ListAdapter {

    /* renamed from: a */
    public ArrayList<C3766b> f11264a;

    /* renamed from: b */
    public C3766b f11265b = null;

    /* renamed from: c */
    public Intent f11266c;

    /* renamed from: d */
    public WeakReference<ListView> f11267d;

    /* renamed from: e */
    public WeakReference<DialogC3768d> f11268e;

    /* renamed from: f */
    public C3766b f11269f;

    /* renamed from: g */
    public C3766b f11270g;

    /* renamed from: h */
    public List<C3766b> f11271h;

    /* renamed from: i */
    public Handler f11272i;

    /* renamed from: j */
    public String[] f11273j;

    public View$OnClickListenerC3763a(Context context, Intent intent, C3766b bVar, List<C3766b> list, C3766b bVar2, DialogC3768d dVar, ListView listView) {
        super(context, 0);
        m11521a(dVar);
        m11525a(listView);
        this.f11270g = bVar;
        this.f11266c = intent;
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) || MttLoader.isBrowserInstalled(context)) {
            this.f11269f = null;
        } else {
            this.f11269f = this.f11270g;
        }
        this.f11271h = list;
        this.f11272i = new Handler() { // from class: com.tencent.smtt.sdk.ui.dialog.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    View$OnClickListenerC3763a.this.m11519b();
                }
            }
        };
        this.f11273j = new String[2];
        this.f11273j[0] = C3772e.m11482b("x5_tbs_activity_picker_recommend_to_trim");
        this.f11273j[1] = C3772e.m11482b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
        m11527a(context, bVar2);
    }

    /* renamed from: a */
    private View m11528a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, new ColorDrawable(Color.argb(41, 0, 0, 0)));
        stateListDrawable.addState(new int[]{-16842919}, new ColorDrawable(0));
        linearLayout.setBackgroundDrawable(stateListDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, C3767c.m11503a(getContext(), 144.0f)));
        RoundImageView roundImageView = new RoundImageView(context);
        roundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C3767c.m11503a(getContext(), 96.0f), C3767c.m11503a(getContext(), 96.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        layoutParams.setMargins(C3767c.m11503a(getContext(), 32.0f), C3767c.m11503a(getContext(), 24.0f), C3767c.m11503a(getContext(), 24.0f), C3767c.m11503a(getContext(), 24.0f));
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
        textView2.setText(C3772e.m11482b("x5_tbs_wechat_activity_picker_label_recommend"));
        textView2.setTextColor(Color.parseColor("#00CAFC"));
        textView2.setTextSize(1, 14.0f);
        textView2.setId(103);
        linearLayout2.addView(textView2);
        relativeLayout.addView(linearLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C3767c.m11503a(getContext(), 48.0f), C3767c.m11503a(getContext(), 48.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(0, 0, C3767c.m11503a(getContext(), 32.0f), 0);
        imageView.setLayoutParams(layoutParams3);
        imageView.setImageDrawable(C3772e.m11483a("x5_tbs_activity_picker_check"));
        imageView.setId(104);
        relativeLayout.addView(imageView);
        relativeLayout.setId(105);
        linearLayout.addView(relativeLayout);
        return linearLayout;
    }

    /* renamed from: a */
    private void m11522a(C3766b bVar, View view) {
        String[] strArr;
        if (!(view == null || bVar == null)) {
            TextView textView = (TextView) view.findViewById(102);
            TextView textView2 = (TextView) view.findViewById(103);
            ImageView imageView = (ImageView) view.findViewById(104);
            View findViewById = view.findViewById(105);
            View findViewById2 = view.findViewById(106);
            ((ImageView) view.findViewById(101)).setImageDrawable(bVar.m11517a());
            String replaceAll = bVar.m11511b().trim().replaceAll(" ", "");
            for (String str : this.f11273j) {
                if (str != null && str.length() > 0) {
                    replaceAll = replaceAll.replaceAll(str, "");
                }
            }
            textView.setText(replaceAll);
            if (bVar.m11510c() == null) {
                bVar.m11515a(m11523a(bVar));
            }
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.smtt.sdk.ui.dialog.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewParent parent = view2.getParent();
                    if (parent instanceof View) {
                        View view3 = (View) parent;
                        if (view3.getTag() == View$OnClickListenerC3763a.this.f11269f) {
                            View$OnClickListenerC3763a.this.onClick(view3);
                        }
                    }
                }
            });
            if (TbsConfig.APP_QB.equals(bVar.m11509d())) {
                textView2.setVisibility(0);
                textView2.setText(bVar.m11505h());
            } else {
                textView2.setVisibility(8);
            }
            findViewById.setClickable(false);
            findViewById.setEnabled(false);
            if (bVar == this.f11265b) {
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
    private void m11520a(boolean z) {
        DialogC3768d dVar;
        WeakReference<DialogC3768d> weakReference = this.f11268e;
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.m11493a(z);
        }
    }

    /* renamed from: a */
    public static boolean m11526a(Context context, String str) {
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
    private void m11518b(Context context, C3766b bVar) {
        this.f11265b = bVar;
        C3766b bVar2 = this.f11265b;
        if (bVar2 != null) {
            m11520a((bVar2.m11508e() || this.f11265b.m11507f()) ? true : m11526a(context, this.f11265b.m11509d()));
        }
    }

    /* renamed from: a */
    public ResolveInfo m11523a(C3766b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.m11509d())) {
            for (ResolveInfo resolveInfo : getContext().getPackageManager().queryIntentActivities(this.f11266c, 65536)) {
                if (bVar.m11509d().equals(resolveInfo.activityInfo.packageName)) {
                    return resolveInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public C3766b m11530a() {
        return this.f11265b;
    }

    /* renamed from: a */
    public C3766b getItem(int i) {
        if (i < 0 || i >= this.f11264a.size()) {
            return null;
        }
        return this.f11264a.get(i);
    }

    /* renamed from: a */
    public void m11527a(Context context, C3766b bVar) {
        C3766b bVar2;
        this.f11264a = new ArrayList<>();
        List<C3766b> list = this.f11271h;
        if (!(list == null || list.size() == 0)) {
            this.f11264a.addAll(this.f11271h);
        }
        boolean z = false;
        boolean z2 = false;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(this.f11266c, 65536)) {
            if (C3766b.m11516a(context, resolveInfo.activityInfo.packageName) != null || resolveInfo.loadIcon(context.getPackageManager()) != null) {
                C3766b bVar3 = new C3766b(context, resolveInfo);
                C3766b bVar4 = this.f11269f;
                if (bVar4 != null && bVar4.m11509d().equals(resolveInfo.activityInfo.packageName)) {
                    bVar3.m11512a(this.f11269f.m11507f());
                    bVar3.m11513a(this.f11269f.m11505h());
                    bVar3.m11514a(this.f11269f.m11517a());
                    this.f11264a.add(0, bVar3);
                    z = true;
                } else if (TbsConfig.APP_QB.equals(resolveInfo.activityInfo.packageName)) {
                    C3766b bVar5 = this.f11270g;
                    if (bVar5 != null) {
                        bVar3.m11512a(bVar5.m11507f());
                        bVar3.m11513a(this.f11270g.m11505h());
                        bVar3.m11514a(this.f11270g.m11517a());
                    }
                    this.f11264a.add(0, bVar3);
                } else {
                    this.f11264a.add(bVar3);
                }
                if (!z2 && bVar != null && bVar3.m11509d().equals(bVar.m11509d())) {
                    m11518b(context, bVar3);
                    z2 = true;
                }
            }
        }
        if (!z && (bVar2 = this.f11269f) != null) {
            this.f11264a.add(0, bVar2);
        }
        if (!z2 && this.f11264a.size() > 0) {
            m11518b(context, this.f11264a.get(0));
        }
    }

    /* renamed from: a */
    public void m11525a(ListView listView) {
        this.f11267d = new WeakReference<>(listView);
    }

    /* renamed from: a */
    public void m11521a(DialogC3768d dVar) {
        this.f11268e = new WeakReference<>(dVar);
    }

    /* renamed from: b */
    public void m11519b() {
        View findViewWithTag;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f11272i.obtainMessage(1).sendToTarget();
            return;
        }
        ListView listView = this.f11267d.get();
        if (listView != null && (findViewWithTag = listView.findViewWithTag(this.f11269f)) != null) {
            m11522a(this.f11269f, findViewWithTag);
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.f11264a.size();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        C3766b a = getItem(i);
        if (a == null) {
            return null;
        }
        if (view == null) {
            view = m11528a(getContext());
        }
        m11522a(a, view);
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C3766b bVar;
        Object tag = view.getTag();
        if (tag != null && (tag instanceof C3766b) && (bVar = (C3766b) tag) != this.f11265b) {
            ViewParent parent = view.getParent();
            View view2 = null;
            if (parent instanceof View) {
                view2 = (View) parent;
            }
            C3766b bVar2 = this.f11265b;
            m11518b(view.getContext(), bVar);
            m11522a(bVar2, view2.findViewWithTag(bVar2));
            m11522a(this.f11265b, view);
        }
    }
}
