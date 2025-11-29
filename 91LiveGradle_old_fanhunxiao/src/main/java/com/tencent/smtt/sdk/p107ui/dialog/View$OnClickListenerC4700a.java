package com.tencent.smtt.sdk.p107ui.dialog;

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
import com.tencent.smtt.sdk.p107ui.dialog.widget.RoundImageView;
import com.tencent.smtt.sdk.stat.MttLoader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.a */
public class View$OnClickListenerC4700a extends ArrayAdapter<C4703b> implements View.OnClickListener, ListAdapter {

    /* renamed from: a */
    private ArrayList<C4703b> f2609a;

    /* renamed from: b */
    private C4703b f2610b = null;

    /* renamed from: c */
    private Intent f2611c;

    /* renamed from: d */
    private WeakReference<ListView> f2612d;

    /* renamed from: e */
    private WeakReference<DialogC4705d> f2613e;

    /* renamed from: f */
    private C4703b f2614f;

    /* renamed from: g */
    private C4703b f2615g;

    /* renamed from: h */
    private List<C4703b> f2616h;

    /* renamed from: i */
    private Handler f2617i;

    /* renamed from: j */
    private String[] f2618j;

    public View$OnClickListenerC4700a(Context context, Intent intent, C4703b bVar, List<C4703b> list, C4703b bVar2, DialogC4705d dVar, ListView listView) {
        super(context, 0);
        mo52451a(dVar);
        mo52450a(listView);
        this.f2615g = bVar;
        this.f2611c = intent;
        if ("com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName()) || MttLoader.isBrowserInstalled(context)) {
            this.f2614f = null;
        } else {
            this.f2614f = this.f2615g;
        }
        this.f2616h = list;
        this.f2617i = new Handler() {
            /* class com.tencent.smtt.sdk.p107ui.dialog.View$OnClickListenerC4700a.HandlerC47011 */

            public void handleMessage(Message message) {
                if (message.what == 1) {
                    View$OnClickListenerC4700a.this.mo52452b();
                }
            }
        };
        this.f2618j = new String[2];
        this.f2618j[0] = C4709e.m2823b("x5_tbs_activity_picker_recommend_to_trim");
        this.f2618j[1] = C4709e.m2823b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
        mo52449a(context, bVar2);
    }

    /* renamed from: a */
    private View m2775a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, new ColorDrawable(Color.argb(41, 0, 0, 0)));
        stateListDrawable.addState(new int[]{-16842919}, new ColorDrawable(0));
        linearLayout.setBackgroundDrawable(stateListDrawable);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, C4704c.m2802a(getContext(), 144.0f)));
        RoundImageView roundImageView = new RoundImageView(context);
        roundImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C4704c.m2802a(getContext(), 96.0f), C4704c.m2802a(getContext(), 96.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        layoutParams.setMargins(C4704c.m2802a(getContext(), 32.0f), C4704c.m2802a(getContext(), 24.0f), C4704c.m2802a(getContext(), 24.0f), C4704c.m2802a(getContext(), 24.0f));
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
        textView2.setText(C4709e.m2823b("x5_tbs_wechat_activity_picker_label_recommend"));
        textView2.setTextColor(Color.parseColor("#00CAFC"));
        textView2.setTextSize(1, 14.0f);
        textView2.setId(103);
        linearLayout2.addView(textView2);
        relativeLayout.addView(linearLayout2);
        ImageView imageView = new ImageView(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(C4704c.m2802a(getContext(), 48.0f), C4704c.m2802a(getContext(), 48.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(0, 0, C4704c.m2802a(getContext(), 32.0f), 0);
        imageView.setLayoutParams(layoutParams3);
        imageView.setImageDrawable(C4709e.m2822a("x5_tbs_activity_picker_check"));
        imageView.setId(104);
        relativeLayout.addView(imageView);
        relativeLayout.setId(105);
        linearLayout.addView(relativeLayout);
        return linearLayout;
    }

    /* renamed from: a */
    private void m2777a(C4703b bVar, View view) {
        if (!(view == null || bVar == null)) {
            TextView textView = (TextView) view.findViewById(102);
            TextView textView2 = (TextView) view.findViewById(103);
            ImageView imageView = (ImageView) view.findViewById(104);
            View findViewById = view.findViewById(105);
            View findViewById2 = view.findViewById(106);
            ((ImageView) view.findViewById(101)).setImageDrawable(bVar.mo52459a());
            String replaceAll = bVar.mo52464b().trim().replaceAll((char) 160 + "", "");
            String[] strArr = this.f2618j;
            String str = replaceAll;
            for (String str2 : strArr) {
                if (str2 != null && str2.length() > 0) {
                    str = str.replaceAll(str2, "");
                }
            }
            textView.setText(str);
            if (bVar.mo52465c() == null) {
                bVar.mo52460a(mo52446a(bVar));
            }
            findViewById.setOnClickListener(new View.OnClickListener() {
                /* class com.tencent.smtt.sdk.p107ui.dialog.View$OnClickListenerC4700a.View$OnClickListenerC47022 */

                public void onClick(View view) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getTag() == View$OnClickListenerC4700a.this.f2614f) {
                            View$OnClickListenerC4700a.this.onClick(view2);
                        }
                    }
                }
            });
            if (TbsConfig.APP_QB.equals(bVar.mo52466d())) {
                textView2.setVisibility(0);
                textView2.setText(bVar.mo52470h());
            } else {
                textView2.setVisibility(8);
            }
            findViewById.setClickable(false);
            findViewById.setEnabled(false);
            if (bVar == this.f2610b) {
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
    private void m2778a(boolean z) {
        DialogC4705d dVar;
        WeakReference<DialogC4705d> weakReference = this.f2613e;
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.mo52473a(z);
        }
    }

    /* renamed from: a */
    public static boolean m2779a(Context context, String str) {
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
    private void m2780b(Context context, C4703b bVar) {
        this.f2610b = bVar;
        C4703b bVar2 = this.f2610b;
        if (bVar2 != null) {
            m2778a((bVar2.mo52467e() || this.f2610b.mo52468f()) ? true : m2779a(context, this.f2610b.mo52466d()));
        }
    }

    /* renamed from: a */
    public ResolveInfo mo52446a(C4703b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.mo52466d())) {
            for (ResolveInfo resolveInfo : getContext().getPackageManager().queryIntentActivities(this.f2611c, 65536)) {
                if (bVar.mo52466d().equals(resolveInfo.activityInfo.packageName)) {
                    return resolveInfo;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public C4703b mo52447a() {
        return this.f2610b;
    }

    /* renamed from: a */
    public C4703b getItem(int i) {
        if (i < 0 || i >= this.f2609a.size()) {
            return null;
        }
        return this.f2609a.get(i);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52449a(Context context, C4703b bVar) {
        C4703b bVar2;
        this.f2609a = new ArrayList<>();
        List<C4703b> list = this.f2616h;
        if (!(list == null || list.size() == 0)) {
            this.f2609a.addAll(this.f2616h);
        }
        boolean z = false;
        boolean z2 = false;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(this.f2611c, 65536)) {
            if (C4703b.m2788a(context, resolveInfo.activityInfo.packageName) != null || resolveInfo.loadIcon(context.getPackageManager()) != null) {
                C4703b bVar3 = new C4703b(context, resolveInfo);
                C4703b bVar4 = this.f2614f;
                if (bVar4 != null && bVar4.mo52466d().equals(resolveInfo.activityInfo.packageName)) {
                    bVar3.mo52463a(this.f2614f.mo52468f());
                    bVar3.mo52462a(this.f2614f.mo52470h());
                    bVar3.mo52461a(this.f2614f.mo52459a());
                    this.f2609a.add(0, bVar3);
                    z = true;
                } else if (TbsConfig.APP_QB.equals(resolveInfo.activityInfo.packageName)) {
                    C4703b bVar5 = this.f2615g;
                    if (bVar5 != null) {
                        bVar3.mo52463a(bVar5.mo52468f());
                        bVar3.mo52462a(this.f2615g.mo52470h());
                        bVar3.mo52461a(this.f2615g.mo52459a());
                    }
                    this.f2609a.add(0, bVar3);
                } else {
                    this.f2609a.add(bVar3);
                }
                if (!z2 && bVar != null && bVar3.mo52466d().equals(bVar.mo52466d())) {
                    m2780b(context, bVar3);
                    z2 = true;
                }
            }
        }
        if (!z && (bVar2 = this.f2614f) != null) {
            this.f2609a.add(0, bVar2);
        }
        if (!z2 && this.f2609a.size() > 0) {
            m2780b(context, this.f2609a.get(0));
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52450a(ListView listView) {
        this.f2612d = new WeakReference<>(listView);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52451a(DialogC4705d dVar) {
        this.f2613e = new WeakReference<>(dVar);
    }

    /* renamed from: b */
    public void mo52452b() {
        View findViewWithTag;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.f2617i.obtainMessage(1).sendToTarget();
            return;
        }
        ListView listView = this.f2612d.get();
        if (listView != null && (findViewWithTag = listView.findViewWithTag(this.f2614f)) != null) {
            m2777a(this.f2614f, findViewWithTag);
        }
    }

    public int getCount() {
        return this.f2609a.size();
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        C4703b a = getItem(i);
        if (a == null) {
            return null;
        }
        if (view == null) {
            view = m2775a(getContext());
        }
        m2777a(a, view);
        return view;
    }

    public void onClick(View view) {
        C4703b bVar;
        Object tag = view.getTag();
        if (tag != null && (tag instanceof C4703b) && (bVar = (C4703b) tag) != this.f2610b) {
            ViewParent parent = view.getParent();
            View view2 = null;
            if (parent instanceof View) {
                view2 = (View) parent;
            }
            C4703b bVar2 = this.f2610b;
            m2780b(view.getContext(), bVar);
            m2777a(bVar2, view2.findViewWithTag(bVar2));
            m2777a(this.f2610b, view);
        }
    }
}
