package com.tencent.smtt.sdk.ui.dialog;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView.LayoutParams;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.sdk.ui.dialog.widget.RoundImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Typography;

public class a extends ArrayAdapter<b> implements OnClickListener, ListAdapter {
    private ArrayList<b> a;
    private b b = null;
    private Intent c;
    private WeakReference<ListView> d;
    private WeakReference<d> e;
    private b f;
    private b g;
    private List<b> h;
    private Handler i;
    private String[] j;

    public a(Context context, Intent intent, b bVar, List<b> list, b bVar2, d dVar, ListView listView) {
        super(context, 0);
        a(dVar);
        a(listView);
        this.g = bVar;
        this.c = intent;
        if (!"com.tencent.rtxlite".equalsIgnoreCase(context.getApplicationContext().getPackageName())) {
            if (!MttLoader.isBrowserInstalled(context)) {
                this.f = this.g;
                this.h = list;
                this.i = new Handler(this) {
                    final /* synthetic */ a a;

                    {
                        this.a = r1;
                    }

                    public void handleMessage(Message message) {
                        if (message.what == 1) {
                            this.a.b();
                        }
                    }
                };
                this.j = new String[2];
                this.j[0] = e.b("x5_tbs_activity_picker_recommend_to_trim");
                this.j[1] = e.b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
                a(context, bVar2);
            }
        }
        this.f = null;
        this.h = list;
        this.i = /* anonymous class already generated */;
        this.j = new String[2];
        this.j[0] = e.b("x5_tbs_activity_picker_recommend_to_trim");
        this.j[1] = e.b("x5_tbs_activity_picker_recommend_with_chinese_brace_to_trim");
        a(context, bVar2);
    }

    private View a(Context context) {
        View linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        Drawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, new ColorDrawable(Color.argb(41, 0, 0, 0)));
        stateListDrawable.addState(new int[]{-16842919}, new ColorDrawable(0));
        linearLayout.setBackgroundDrawable(stateListDrawable);
        View relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, c.a(getContext(), 144.0f)));
        View roundImageView = new RoundImageView(context);
        roundImageView.setScaleType(ScaleType.FIT_CENTER);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(c.a(getContext(), 96.0f), c.a(getContext(), 96.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(15);
        layoutParams.setMargins(c.a(getContext(), 32.0f), c.a(getContext(), 24.0f), c.a(getContext(), 24.0f), c.a(getContext(), 24.0f));
        roundImageView.setLayoutParams(layoutParams);
        roundImageView.setId(101);
        relativeLayout.addView(roundImageView);
        roundImageView = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(1, 101);
        roundImageView.setLayoutParams(layoutParams2);
        roundImageView.setOrientation(1);
        View textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setMaxLines(1);
        textView.setTextColor(Color.rgb(29, 29, 29));
        textView.setTextSize(1, 17.0f);
        textView.setId(102);
        roundImageView.addView(textView);
        textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(e.b("x5_tbs_wechat_activity_picker_label_recommend"));
        textView.setTextColor(Color.parseColor("#00CAFC"));
        textView.setTextSize(1, 14.0f);
        textView.setId(103);
        roundImageView.addView(textView);
        relativeLayout.addView(roundImageView);
        View imageView = new ImageView(context);
        ViewGroup.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(c.a(getContext(), 48.0f), c.a(getContext(), 48.0f));
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        layoutParams3.setMargins(0, 0, c.a(getContext(), 32.0f), 0);
        imageView.setLayoutParams(layoutParams3);
        imageView.setImageDrawable(e.a("x5_tbs_activity_picker_check"));
        imageView.setId(104);
        relativeLayout.addView(imageView);
        relativeLayout.setId(105);
        linearLayout.addView(relativeLayout);
        return linearLayout;
    }

    private void a(b bVar, View view) {
        if (view == null) {
            return;
        }
        if (bVar != null) {
            ImageView imageView = (ImageView) view.findViewById(101);
            TextView textView = (TextView) view.findViewById(102);
            TextView textView2 = (TextView) view.findViewById(103);
            ImageView imageView2 = (ImageView) view.findViewById(104);
            View findViewById = view.findViewById(105);
            View findViewById2 = view.findViewById(106);
            imageView.setImageDrawable(bVar.a());
            String trim = bVar.b().trim();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Typography.nbsp);
            String str = "";
            stringBuilder.append(str);
            trim = trim.replaceAll(stringBuilder.toString(), str);
            CharSequence charSequence = trim;
            for (String str2 : this.j) {
                if (str2 != null && str2.length() > 0) {
                    charSequence = charSequence.replaceAll(str2, str);
                }
            }
            textView.setText(charSequence);
            if (bVar.c() == null) {
                bVar.a(a(bVar));
            }
            findViewById.setOnClickListener(new OnClickListener(this) {
                final /* synthetic */ a a;

                {
                    this.a = r1;
                }

                public void onClick(View view) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                        if (view.getTag() == this.a.f) {
                            this.a.onClick(view);
                        }
                    }
                }
            });
            if (TbsConfig.APP_QB.equals(bVar.d())) {
                textView2.setVisibility(0);
                textView2.setText(bVar.h());
            } else {
                textView2.setVisibility(8);
            }
            findViewById.setClickable(false);
            findViewById.setEnabled(false);
            if (bVar == this.b) {
                imageView2.setVisibility(0);
                if (findViewById2 != null) {
                    findViewById2.setVisibility(0);
                }
            } else {
                imageView2.setVisibility(8);
                if (findViewById2 != null) {
                    findViewById2.setVisibility(8);
                }
            }
            view.setTag(bVar);
            view.setOnClickListener(this);
        }
    }

    private void a(boolean z) {
        WeakReference weakReference = this.e;
        if (weakReference != null) {
            d dVar = (d) weakReference.get();
            if (dVar != null) {
                dVar.a(z);
            }
        }
    }

    public static boolean a(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r3 == 0) goto L_0x0017;
    L_0x0003:
        r1 = "";
        r1 = r1.equals(r3);
        if (r1 == 0) goto L_0x000c;
    L_0x000b:
        goto L_0x0017;
    L_0x000c:
        r2 = r2.getPackageManager();	 Catch:{ NameNotFoundException -> 0x0017 }
        r1 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;	 Catch:{ NameNotFoundException -> 0x0017 }
        r2.getApplicationInfo(r3, r1);	 Catch:{ NameNotFoundException -> 0x0017 }
        r2 = 1;
        return r2;
    L_0x0017:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.ui.dialog.a.a(android.content.Context, java.lang.String):boolean");
    }

    private void b(Context context, b bVar) {
        this.b = bVar;
        bVar = this.b;
        if (bVar != null) {
            boolean a;
            if (!bVar.e()) {
                if (!this.b.f()) {
                    a = a(context, this.b.d());
                    a(a);
                }
            }
            a = true;
            a(a);
        }
    }

    public ResolveInfo a(b bVar) {
        if (bVar != null) {
            if (!TextUtils.isEmpty(bVar.d())) {
                for (ResolveInfo resolveInfo : getContext().getPackageManager().queryIntentActivities(this.c, 65536)) {
                    if (bVar.d().equals(resolveInfo.activityInfo.packageName)) {
                        return resolveInfo;
                    }
                }
            }
        }
        return null;
    }

    public b a() {
        return this.b;
    }

    public b a(int i) {
        if (i >= 0) {
            if (i < this.a.size()) {
                return (b) this.a.get(i);
            }
        }
        return null;
    }

    void a(Context context, b bVar) {
        this.a = new ArrayList();
        List list = this.h;
        if (!(list == null || list.size() == 0)) {
            this.a.addAll(this.h);
        }
        Object obj = null;
        Object obj2 = null;
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivities(this.c, 65536)) {
            if (b.a(context, resolveInfo.activityInfo.packageName) != null || resolveInfo.loadIcon(context.getPackageManager()) != null) {
                b bVar2 = new b(context, resolveInfo);
                b bVar3 = this.f;
                if (bVar3 == null || !bVar3.d().equals(resolveInfo.activityInfo.packageName)) {
                    if (TbsConfig.APP_QB.equals(resolveInfo.activityInfo.packageName)) {
                        b bVar4 = this.g;
                        if (bVar4 != null) {
                            bVar2.a(bVar4.f());
                            bVar2.a(this.g.h());
                            bVar2.a(this.g.a());
                        }
                        this.a.add(0, bVar2);
                    } else {
                        this.a.add(bVar2);
                    }
                } else {
                    bVar2.a(this.f.f());
                    bVar2.a(this.f.h());
                    bVar2.a(this.f.a());
                    this.a.add(0, bVar2);
                    obj = 1;
                }
                if (obj2 == null && bVar != null && bVar2.d().equals(bVar.d())) {
                    b(context, bVar2);
                    obj2 = 1;
                }
            }
        }
        if (obj == null) {
            bVar = this.f;
            if (bVar != null) {
                this.a.add(0, bVar);
            }
        }
        if (obj2 == null && this.a.size() > 0) {
            b(context, (b) this.a.get(0));
        }
    }

    void a(ListView listView) {
        this.d = new WeakReference(listView);
    }

    void a(d dVar) {
        this.e = new WeakReference(dVar);
    }

    public void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.i.obtainMessage(1).sendToTarget();
            return;
        }
        ListView listView = (ListView) this.d.get();
        if (listView != null) {
            View findViewWithTag = listView.findViewWithTag(this.f);
            if (findViewWithTag != null) {
                a(this.f, findViewWithTag);
            }
        }
    }

    public int getCount() {
        return this.a.size();
    }

    public /* synthetic */ Object getItem(int i) {
        return a(i);
    }

    public View getView(int i, View view, ViewGroup viewGroup) {
        b a = a(i);
        if (a == null) {
            return null;
        }
        if (view == null) {
            view = a(getContext());
        }
        a(a, view);
        return view;
    }

    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag != null && (tag instanceof b)) {
            b bVar = (b) tag;
            if (bVar != this.b) {
                ViewParent parent = view.getParent();
                View view2 = null;
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
                b bVar2 = this.b;
                b(view.getContext(), bVar);
                a(bVar2, view2.findViewWithTag(bVar2));
                a(this.b, view);
            }
        }
    }
}
