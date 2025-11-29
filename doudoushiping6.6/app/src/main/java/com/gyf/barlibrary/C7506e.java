package com.gyf.barlibrary;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.database.ContentObserver;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0248v;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.ColorUtils;
import android.support.p019v4.view.GravityCompat;
import android.support.p019v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@TargetApi(19)
/* renamed from: com.gyf.barlibrary.e */
/* loaded from: classes3.dex */
public class C7506e {

    /* renamed from: a */
    private static Map<String, C7503b> f25058a = new HashMap();

    /* renamed from: b */
    private static Map<String, C7503b> f25059b = new HashMap();

    /* renamed from: c */
    private static Map<String, ArrayList<String>> f25060c = new HashMap();

    /* renamed from: n */
    private static final String f25061n = "navigationbar_is_min";

    /* renamed from: d */
    private Activity f25062d;

    /* renamed from: e */
    private Window f25063e;

    /* renamed from: f */
    private ViewGroup f25064f;

    /* renamed from: g */
    private ViewGroup f25065g;

    /* renamed from: h */
    private Dialog f25066h;

    /* renamed from: i */
    private C7503b f25067i;

    /* renamed from: j */
    private C7502a f25068j;

    /* renamed from: k */
    private String f25069k;

    /* renamed from: l */
    private String f25070l;

    /* renamed from: m */
    private String f25071m;

    private C7506e(Activity activity) {
        this.f25062d = (Activity) new WeakReference(activity).get();
        this.f25063e = this.f25062d.getWindow();
        this.f25069k = activity.getClass().getName();
        this.f25071m = this.f25069k;
        m44935j();
    }

    private C7506e(Fragment fragment) {
        this(fragment.getActivity(), fragment);
    }

    private C7506e(Activity activity, Fragment fragment) {
        if (activity != null) {
            WeakReference weakReference = new WeakReference(activity);
            WeakReference weakReference2 = new WeakReference(fragment);
            this.f25062d = (Activity) weakReference.get();
            this.f25063e = this.f25062d.getWindow();
            this.f25069k = this.f25062d.getClass().getName();
            this.f25070l = this.f25069k + "_AND_" + ((Fragment) weakReference2.get()).getClass().getName();
            this.f25071m = this.f25070l;
            m44935j();
            return;
        }
        throw new IllegalArgumentException("Activity不能为空!!!");
    }

    private C7506e(DialogFragment dialogFragment, Dialog dialog) {
        WeakReference weakReference = new WeakReference(dialogFragment);
        WeakReference weakReference2 = new WeakReference(dialog);
        this.f25062d = ((DialogFragment) weakReference.get()).getActivity();
        this.f25066h = (Dialog) weakReference2.get();
        this.f25063e = this.f25066h.getWindow();
        this.f25069k = this.f25062d.getClass().getName();
        this.f25071m = this.f25069k + "_AND_" + ((DialogFragment) weakReference.get()).getClass().getName();
        m44935j();
    }

    private C7506e(Activity activity, Dialog dialog, String str) {
        WeakReference weakReference = new WeakReference(activity);
        WeakReference weakReference2 = new WeakReference(dialog);
        this.f25062d = (Activity) weakReference.get();
        this.f25066h = (Dialog) weakReference2.get();
        this.f25063e = this.f25066h.getWindow();
        this.f25069k = this.f25062d.getClass().getName();
        this.f25071m = this.f25069k + "_AND_" + str;
        m44935j();
    }

    /* renamed from: j */
    private void m44935j() {
        this.f25064f = (ViewGroup) this.f25063e.getDecorView();
        this.f25065g = (ViewGroup) this.f25064f.findViewById(16908290);
        this.f25068j = new C7502a(this.f25062d);
        if (f25058a.get(this.f25071m) == null) {
            this.f25067i = new C7503b();
            if (!m44930k(this.f25070l)) {
                if (f25058a.get(this.f25069k) != null) {
                    if (Build.VERSION.SDK_INT == 19 || C7513g.m44877f()) {
                        this.f25067i.f25040s = f25058a.get(this.f25069k).f25040s;
                        this.f25067i.f25041t = f25058a.get(this.f25069k).f25041t;
                    }
                    this.f25067i.f25019I = f25058a.get(this.f25069k).f25019I;
                } else {
                    throw new IllegalArgumentException("在Fragment里使用时，请先在加载Fragment的Activity里初始化！！！");
                }
            }
            f25058a.put(this.f25071m, this.f25067i);
            return;
        }
        this.f25067i = f25058a.get(this.f25071m);
    }

    /* renamed from: a */
    public static C7506e m45029a(@AbstractC0208af Activity activity) {
        if (activity != null) {
            return new C7506e(activity);
        }
        throw new IllegalArgumentException("Activity不能为null");
    }

    /* renamed from: a */
    public static C7506e m45024a(@AbstractC0208af Fragment fragment) {
        if (fragment != null) {
            return new C7506e(fragment);
        }
        throw new IllegalArgumentException("Fragment不能为null");
    }

    /* renamed from: a */
    public static C7506e m45027a(@AbstractC0208af Activity activity, @AbstractC0208af Fragment fragment) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity不能为null");
        } else if (fragment != null) {
            return new C7506e(activity, fragment);
        } else {
            throw new IllegalArgumentException("Fragment不能为null");
        }
    }

    /* renamed from: a */
    public static C7506e m45025a(@AbstractC0208af DialogFragment dialogFragment, @AbstractC0208af Dialog dialog) {
        if (dialogFragment == null) {
            throw new IllegalArgumentException("DialogFragment不能为null");
        } else if (dialog != null) {
            return new C7506e(dialogFragment, dialog);
        } else {
            throw new IllegalArgumentException("Dialog不能为null");
        }
    }

    /* renamed from: a */
    public static C7506e m45028a(@AbstractC0208af Activity activity, @AbstractC0208af Dialog dialog, @AbstractC0208af String str) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity不能为null");
        } else if (dialog == null) {
            throw new IllegalArgumentException("Dialog不能为null");
        } else if (!m44930k(str)) {
            return new C7506e(activity, dialog, str);
        } else {
            throw new IllegalArgumentException("tag不能为null或空");
        }
    }

    /* renamed from: a */
    public C7506e m45037a() {
        this.f25067i.f25022a = 0;
        return this;
    }

    /* renamed from: b */
    public C7506e m45005b() {
        C7503b bVar = this.f25067i;
        bVar.f25023b = 0;
        bVar.f25039r = bVar.f25023b;
        this.f25067i.f25026e = true;
        return this;
    }

    /* renamed from: c */
    public C7506e m44988c() {
        C7503b bVar = this.f25067i;
        bVar.f25022a = 0;
        bVar.f25023b = 0;
        bVar.f25039r = bVar.f25023b;
        this.f25067i.f25026e = true;
        return this;
    }

    /* renamed from: a */
    public C7506e m45035a(@AbstractC0239m int i) {
        return m45003b(ContextCompat.getColor(this.f25062d, i));
    }

    /* renamed from: a */
    public C7506e m45034a(@AbstractC0239m int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m45002b(ContextCompat.getColor(this.f25062d, i), f);
    }

    /* renamed from: a */
    public C7506e m45033a(@AbstractC0239m int i, @AbstractC0239m int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m45001b(ContextCompat.getColor(this.f25062d, i), ContextCompat.getColor(this.f25062d, i2), f);
    }

    /* renamed from: a */
    public C7506e m45012a(String str) {
        return m45003b(Color.parseColor(str));
    }

    /* renamed from: a */
    public C7506e m45011a(String str, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m45002b(Color.parseColor(str), f);
    }

    /* renamed from: a */
    public C7506e m45010a(String str, String str2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m45001b(Color.parseColor(str), Color.parseColor(str2), f);
    }

    /* renamed from: b */
    public C7506e m45003b(@AbstractC0237k int i) {
        this.f25067i.f25022a = i;
        return this;
    }

    /* renamed from: b */
    public C7506e m45002b(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7503b bVar = this.f25067i;
        bVar.f25022a = i;
        bVar.f25024c = f;
        return this;
    }

    /* renamed from: b */
    public C7506e m45001b(@AbstractC0237k int i, @AbstractC0237k int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7503b bVar = this.f25067i;
        bVar.f25022a = i;
        bVar.f25031j = i2;
        bVar.f25024c = f;
        return this;
    }

    /* renamed from: c */
    public C7506e m44986c(@AbstractC0239m int i) {
        return m44972d(ContextCompat.getColor(this.f25062d, i));
    }

    /* renamed from: c */
    public C7506e m44985c(@AbstractC0239m int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44971d(ContextCompat.getColor(this.f25062d, i), f);
    }

    /* renamed from: c */
    public C7506e m44984c(@AbstractC0239m int i, @AbstractC0239m int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44970d(ContextCompat.getColor(this.f25062d, i), ContextCompat.getColor(this.f25062d, i2), f);
    }

    /* renamed from: b */
    public C7506e m44993b(String str) {
        return m44972d(Color.parseColor(str));
    }

    /* renamed from: b */
    public C7506e m44992b(String str, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44971d(Color.parseColor(str), f);
    }

    /* renamed from: b */
    public C7506e m44991b(String str, String str2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44970d(Color.parseColor(str), Color.parseColor(str2), f);
    }

    /* renamed from: d */
    public C7506e m44972d(@AbstractC0237k int i) {
        C7503b bVar = this.f25067i;
        bVar.f25023b = i;
        bVar.f25039r = bVar.f25023b;
        return this;
    }

    /* renamed from: d */
    public C7506e m44971d(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7503b bVar = this.f25067i;
        bVar.f25023b = i;
        bVar.f25025d = f;
        bVar.f25039r = bVar.f25023b;
        return this;
    }

    /* renamed from: d */
    public C7506e m44970d(@AbstractC0237k int i, @AbstractC0237k int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7503b bVar = this.f25067i;
        bVar.f25023b = i;
        bVar.f25032k = i2;
        bVar.f25025d = f;
        bVar.f25039r = bVar.f25023b;
        return this;
    }

    /* renamed from: e */
    public C7506e m44963e(@AbstractC0239m int i) {
        return m44955f(ContextCompat.getColor(this.f25062d, i));
    }

    /* renamed from: e */
    public C7506e m44962e(@AbstractC0239m int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44954f(ContextCompat.getColor(this.f25062d, i), i);
    }

    /* renamed from: e */
    public C7506e m44961e(@AbstractC0239m int i, @AbstractC0239m int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44953f(ContextCompat.getColor(this.f25062d, i), ContextCompat.getColor(this.f25062d, i2), f);
    }

    /* renamed from: c */
    public C7506e m44978c(String str) {
        return m44955f(Color.parseColor(str));
    }

    /* renamed from: c */
    public C7506e m44977c(String str, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44954f(Color.parseColor(str), f);
    }

    /* renamed from: c */
    public C7506e m44976c(String str, String str2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44953f(Color.parseColor(str), Color.parseColor(str2), f);
    }

    /* renamed from: f */
    public C7506e m44955f(@AbstractC0237k int i) {
        C7503b bVar = this.f25067i;
        bVar.f25022a = i;
        bVar.f25023b = i;
        bVar.f25039r = bVar.f25023b;
        return this;
    }

    /* renamed from: f */
    public C7506e m44954f(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7503b bVar = this.f25067i;
        bVar.f25022a = i;
        bVar.f25023b = i;
        bVar.f25039r = bVar.f25023b;
        C7503b bVar2 = this.f25067i;
        bVar2.f25024c = f;
        bVar2.f25025d = f;
        return this;
    }

    /* renamed from: f */
    public C7506e m44953f(@AbstractC0237k int i, @AbstractC0237k int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7503b bVar = this.f25067i;
        bVar.f25022a = i;
        bVar.f25023b = i;
        bVar.f25039r = bVar.f25023b;
        C7503b bVar2 = this.f25067i;
        bVar2.f25031j = i2;
        bVar2.f25032k = i2;
        bVar2.f25024c = f;
        bVar2.f25025d = f;
        return this;
    }

    /* renamed from: g */
    public C7506e m44948g(@AbstractC0239m int i) {
        return m44943h(ContextCompat.getColor(this.f25062d, i));
    }

    /* renamed from: d */
    public C7506e m44966d(String str) {
        return m44943h(Color.parseColor(str));
    }

    /* renamed from: h */
    public C7506e m44943h(@AbstractC0237k int i) {
        this.f25067i.f25031j = i;
        return this;
    }

    /* renamed from: i */
    public C7506e m44938i(@AbstractC0239m int i) {
        return m44934j(ContextCompat.getColor(this.f25062d, i));
    }

    /* renamed from: e */
    public C7506e m44958e(String str) {
        return m44934j(Color.parseColor(str));
    }

    /* renamed from: j */
    public C7506e m44934j(@AbstractC0237k int i) {
        this.f25067i.f25032k = i;
        return this;
    }

    /* renamed from: k */
    public C7506e m44931k(@AbstractC0239m int i) {
        return m44928l(ContextCompat.getColor(this.f25062d, i));
    }

    /* renamed from: f */
    public C7506e m44951f(String str) {
        return m44928l(Color.parseColor(str));
    }

    /* renamed from: l */
    public C7506e m44928l(@AbstractC0237k int i) {
        C7503b bVar = this.f25067i;
        bVar.f25031j = i;
        bVar.f25032k = i;
        return this;
    }

    /* renamed from: a */
    public C7506e m45023a(View view) {
        return m44996b(view, this.f25067i.f25031j);
    }

    /* renamed from: a */
    public C7506e m45022a(View view, @AbstractC0239m int i) {
        return m44996b(view, ContextCompat.getColor(this.f25062d, i));
    }

    /* renamed from: a */
    public C7506e m45021a(View view, @AbstractC0239m int i, @AbstractC0239m int i2) {
        return m44995b(view, ContextCompat.getColor(this.f25062d, i), ContextCompat.getColor(this.f25062d, i2));
    }

    /* renamed from: a */
    public C7506e m45020a(View view, String str) {
        return m44996b(view, Color.parseColor(str));
    }

    /* renamed from: a */
    public C7506e m45019a(View view, String str, String str2) {
        return m44995b(view, Color.parseColor(str), Color.parseColor(str2));
    }

    /* renamed from: b */
    public C7506e m44996b(View view, @AbstractC0237k int i) {
        if (view != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(Integer.valueOf(this.f25067i.f25022a), Integer.valueOf(i));
            this.f25067i.f25033l.put(view, hashMap);
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    /* renamed from: b */
    public C7506e m44995b(View view, @AbstractC0237k int i, @AbstractC0237k int i2) {
        if (view != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(Integer.valueOf(i), Integer.valueOf(i2));
            this.f25067i.f25033l.put(view, hashMap);
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    /* renamed from: a */
    public C7506e m45036a(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f25067i.f25034m = f;
        return this;
    }

    /* renamed from: b */
    public C7506e m44997b(View view) {
        if (view != null) {
            if (this.f25067i.f25033l.get(view).size() != 0) {
                this.f25067i.f25033l.remove(view);
            }
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    /* renamed from: d */
    public C7506e m44974d() {
        if (this.f25067i.f25033l.size() != 0) {
            this.f25067i.f25033l.clear();
        }
        return this;
    }

    /* renamed from: a */
    public C7506e m45009a(boolean z) {
        this.f25067i.f25026e = z;
        return this;
    }

    /* renamed from: b */
    public C7506e m45004b(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f25067i.f25024c = f;
        return this;
    }

    /* renamed from: c */
    public C7506e m44987c(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f25067i.f25025d = f;
        return this;
    }

    /* renamed from: d */
    public C7506e m44973d(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7503b bVar = this.f25067i;
        bVar.f25024c = f;
        bVar.f25025d = f;
        return this;
    }

    /* renamed from: b */
    public C7506e m44990b(boolean z) {
        return m45008a(z, 0.0f);
    }

    /* renamed from: a */
    public C7506e m45008a(boolean z, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7503b bVar = this.f25067i;
        bVar.f25029h = z;
        if (!z) {
            bVar.f25043v = 0;
        }
        if (m44944h()) {
            this.f25067i.f25024c = 0.0f;
        } else {
            this.f25067i.f25024c = f;
        }
        return this;
    }

    /* renamed from: m */
    public C7506e m44926m(@AbstractC0239m int i) {
        this.f25067i.f25043v = ContextCompat.getColor(this.f25062d, i);
        return this;
    }

    /* renamed from: g */
    public C7506e m44946g(String str) {
        this.f25067i.f25043v = Color.parseColor(str);
        return this;
    }

    /* renamed from: n */
    public C7506e m44924n(@AbstractC0237k int i) {
        this.f25067i.f25043v = i;
        return this;
    }

    /* renamed from: a */
    public C7506e m45015a(BarHide barHide) {
        this.f25067i.f25028g = barHide;
        if (Build.VERSION.SDK_INT == 19 || C7513g.m44877f()) {
            if (this.f25067i.f25028g == BarHide.FLAG_HIDE_NAVIGATION_BAR || this.f25067i.f25028g == BarHide.FLAG_HIDE_BAR) {
                C7503b bVar = this.f25067i;
                bVar.f25023b = 0;
                bVar.f25027f = true;
            } else {
                C7503b bVar2 = this.f25067i;
                bVar2.f25023b = bVar2.f25039r;
                this.f25067i.f25027f = false;
            }
        }
        return this;
    }

    /* renamed from: c */
    public C7506e m44975c(boolean z) {
        this.f25067i.f25035n = z;
        return this;
    }

    /* renamed from: a */
    public C7506e m45007a(boolean z, @AbstractC0239m int i) {
        return m45006a(z, i, 17170444, 0.0f);
    }

    /* renamed from: a */
    public C7506e m45006a(boolean z, @AbstractC0239m int i, @AbstractC0239m int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7503b bVar = this.f25067i;
        bVar.f25035n = z;
        bVar.f25036o = ContextCompat.getColor(this.f25062d, i);
        this.f25067i.f25037p = ContextCompat.getColor(this.f25062d, i2);
        C7503b bVar2 = this.f25067i;
        bVar2.f25038q = f;
        bVar2.f25036o = ContextCompat.getColor(this.f25062d, i);
        this.f25065g.setBackgroundColor(ColorUtils.blendARGB(this.f25067i.f25036o, this.f25067i.f25037p, this.f25067i.f25038q));
        return this;
    }

    /* renamed from: c */
    public C7506e m44980c(View view) {
        if (view != null) {
            this.f25067i.f25042u = view;
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    /* renamed from: o */
    public C7506e m44922o(@AbstractC0248v int i) {
        View findViewById = this.f25062d.findViewById(i);
        if (findViewById != null) {
            return m44980c(findViewById);
        }
        throw new IllegalArgumentException("未找到viewId");
    }

    /* renamed from: a */
    public C7506e m45032a(@AbstractC0248v int i, View view) {
        View findViewById = view.findViewById(i);
        if (findViewById != null) {
            return m44980c(findViewById);
        }
        throw new IllegalArgumentException("未找到viewId");
    }

    /* renamed from: d */
    public C7506e m44965d(boolean z) {
        this.f25067i.f25044w = z;
        return this;
    }

    /* renamed from: d */
    public C7506e m44968d(View view) {
        if (view != null) {
            return m45018a(view, true);
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    /* renamed from: a */
    public C7506e m45018a(View view, boolean z) {
        if (view != null) {
            C7503b bVar = this.f25067i;
            bVar.f25045x = view;
            bVar.f25030i = z;
            m44913t();
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    /* renamed from: p */
    public C7506e m44920p(@AbstractC0248v int i) {
        View findViewById = this.f25062d.findViewById(i);
        if (findViewById != null) {
            return m45018a(findViewById, true);
        }
        throw new IllegalArgumentException("参数错误");
    }

    /* renamed from: a */
    public C7506e m45030a(@AbstractC0248v int i, boolean z) {
        View findViewById = this.f25062d.findViewById(i);
        if (findViewById != null) {
            return m45018a(findViewById, z);
        }
        throw new IllegalArgumentException("参数错误");
    }

    /* renamed from: b */
    public C7506e m45000b(@AbstractC0248v int i, View view) {
        View findViewById = view.findViewById(i);
        if (findViewById != null) {
            return m45018a(findViewById, true);
        }
        throw new IllegalArgumentException("参数错误");
    }

    /* renamed from: a */
    public C7506e m45031a(@AbstractC0248v int i, View view, boolean z) {
        View findViewById = view.findViewById(i);
        if (findViewById != null) {
            return m45018a(findViewById, z);
        }
        throw new IllegalArgumentException("参数错误");
    }

    /* renamed from: q */
    public C7506e m44918q(@AbstractC0248v int i) {
        return m44959e(this.f25062d.findViewById(i));
    }

    /* renamed from: c */
    public C7506e m44983c(@AbstractC0248v int i, View view) {
        return m44959e(view.findViewById(i));
    }

    /* renamed from: e */
    public C7506e m44959e(View view) {
        if (view != null) {
            C7503b bVar = this.f25067i;
            bVar.f25011A = view;
            if (!bVar.f25012B) {
                m44911u();
            }
            return this;
        }
        throw new IllegalArgumentException("参数错误");
    }

    /* renamed from: e */
    public C7506e m44957e(boolean z) {
        this.f25067i.f25030i = z;
        return this;
    }

    /* renamed from: e */
    public C7506e m44964e() {
        C7503b bVar = this.f25067i;
        this.f25067i = new C7503b();
        if (Build.VERSION.SDK_INT == 19 || C7513g.m44877f()) {
            this.f25067i.f25040s = bVar.f25040s;
            this.f25067i.f25041t = bVar.f25041t;
        }
        this.f25067i.f25019I = bVar.f25019I;
        f25058a.put(this.f25071m, this.f25067i);
        return this;
    }

    /* renamed from: h */
    public C7506e m44941h(String str) {
        String str2 = this.f25069k + "_TAG_" + str;
        if (!m44930k(str2)) {
            f25059b.put(str2, this.f25067i.clone());
            ArrayList<String> arrayList = f25060c.get(this.f25069k);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                arrayList.add(str2);
            } else if (!arrayList.contains(str2)) {
                arrayList.add(str2);
            }
            f25060c.put(this.f25069k, arrayList);
        }
        return this;
    }

    /* renamed from: i */
    public C7506e m44937i(String str) {
        if (!m44930k(str)) {
            Map<String, C7503b> map = f25059b;
            C7503b bVar = map.get(this.f25069k + "_TAG_" + str);
            if (bVar != null) {
                this.f25067i = bVar.clone();
            }
        }
        return this;
    }

    /* renamed from: f */
    public C7506e m44950f(boolean z) {
        return m44989b(z, 18);
    }

    /* renamed from: b */
    public C7506e m44989b(boolean z, int i) {
        C7503b bVar = this.f25067i;
        bVar.f25013C = z;
        bVar.f25014D = i;
        return this;
    }

    /* renamed from: r */
    public C7506e m44916r(int i) {
        this.f25067i.f25014D = i;
        return this;
    }

    /* renamed from: a */
    public C7506e m45013a(AbstractC7514h hVar) {
        if (this.f25067i.f25020J == null) {
            this.f25067i.f25020J = hVar;
        }
        return this;
    }

    /* renamed from: g */
    public C7506e m44945g(boolean z) {
        this.f25067i.f25015E = z;
        return this;
    }

    /* renamed from: h */
    public C7506e m44940h(boolean z) {
        this.f25067i.f25016F = z;
        return this;
    }

    @Deprecated
    /* renamed from: i */
    public C7506e m44936i(boolean z) {
        this.f25067i.f25017G = z;
        return this;
    }

    /* renamed from: f */
    public void m44956f() {
        f25058a.put(this.f25071m, this.f25067i);
        m44932k();
        m44915s();
        m44917r();
        m44908w();
        m44921p();
    }

    /* renamed from: g */
    public void m44949g() {
        m44919q();
        if (this.f25067i.f25019I != null) {
            this.f25067i.f25019I.m44896b(this.f25067i.f25014D);
            this.f25067i.f25019I = null;
        }
        if (this.f25064f != null) {
            this.f25064f = null;
        }
        if (this.f25065g != null) {
            this.f25065g = null;
        }
        if (this.f25068j != null) {
            this.f25068j = null;
        }
        if (this.f25063e != null) {
            this.f25063e = null;
        }
        if (this.f25066h != null) {
            this.f25066h = null;
        }
        if (this.f25062d != null) {
            this.f25062d = null;
        }
        if (!m44930k(this.f25071m)) {
            if (this.f25067i != null) {
                this.f25067i = null;
            }
            ArrayList<String> arrayList = f25060c.get(this.f25069k);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<String> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    f25059b.remove(it2.next());
                }
                f25060c.remove(this.f25069k);
            }
            f25058a.remove(this.f25071m);
        }
    }

    /* renamed from: k */
    private void m44932k() {
        if (Build.VERSION.SDK_INT >= 19) {
            int i = 256;
            if (Build.VERSION.SDK_INT < 21 || C7513g.m44877f()) {
                m44929l();
                m44923o();
            } else {
                i = m44910u(m44914s(256));
                m44909v();
            }
            this.f25063e.getDecorView().setSystemUiVisibility(m44912t(i));
        }
        if (C7513g.m44881b()) {
            m45016a(this.f25063e, this.f25067i.f25029h);
        }
        if (!C7513g.m44874i()) {
            return;
        }
        if (this.f25067i.f25043v != 0) {
            C7505d.m45045a(this.f25062d, this.f25067i.f25043v);
        } else if (Build.VERSION.SDK_INT < 23) {
            C7505d.m45044a(this.f25062d, this.f25067i.f25029h);
        }
    }

    @AbstractC0213ak(m72228b = 21)
    /* renamed from: s */
    private int m44914s(int i) {
        int i2 = i | 1024;
        if (this.f25067i.f25026e && this.f25067i.f25015E) {
            i2 |= 512;
        }
        this.f25063e.clearFlags(67108864);
        if (this.f25068j.m45051d()) {
            this.f25063e.clearFlags(134217728);
        }
        this.f25063e.addFlags(Integer.MIN_VALUE);
        if (this.f25067i.f25030i) {
            this.f25063e.setStatusBarColor(ColorUtils.blendARGB(this.f25067i.f25022a, this.f25067i.f25031j, this.f25067i.f25024c));
        } else {
            this.f25063e.setStatusBarColor(ColorUtils.blendARGB(this.f25067i.f25022a, 0, this.f25067i.f25024c));
        }
        if (this.f25067i.f25015E) {
            this.f25063e.setNavigationBarColor(ColorUtils.blendARGB(this.f25067i.f25023b, this.f25067i.f25032k, this.f25067i.f25025d));
        }
        return i2;
    }

    /* renamed from: l */
    private void m44929l() {
        this.f25063e.addFlags(67108864);
        m44927m();
        if (this.f25068j.m45051d()) {
            if (!this.f25067i.f25015E || !this.f25067i.f25016F) {
                this.f25063e.clearFlags(134217728);
            } else {
                this.f25063e.addFlags(134217728);
            }
            m44925n();
        }
    }

    /* renamed from: m */
    private void m44927m() {
        if (this.f25067i.f25040s == null) {
            this.f25067i.f25040s = new View(this.f25062d);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f25068j.m45056b());
        layoutParams.gravity = 48;
        this.f25067i.f25040s.setLayoutParams(layoutParams);
        if (this.f25067i.f25030i) {
            this.f25067i.f25040s.setBackgroundColor(ColorUtils.blendARGB(this.f25067i.f25022a, this.f25067i.f25031j, this.f25067i.f25024c));
        } else {
            this.f25067i.f25040s.setBackgroundColor(ColorUtils.blendARGB(this.f25067i.f25022a, 0, this.f25067i.f25024c));
        }
        this.f25067i.f25040s.setVisibility(0);
        ViewGroup viewGroup = (ViewGroup) this.f25067i.f25040s.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f25067i.f25040s);
        }
        this.f25064f.addView(this.f25067i.f25040s);
    }

    /* renamed from: n */
    private void m44925n() {
        FrameLayout.LayoutParams layoutParams;
        if (this.f25067i.f25041t == null) {
            this.f25067i.f25041t = new View(this.f25062d);
        }
        if (this.f25068j.m45060a()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f25068j.m45050e());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f25068j.m45049f(), -1);
            layoutParams.gravity = GravityCompat.END;
        }
        this.f25067i.f25041t.setLayoutParams(layoutParams);
        if (!this.f25067i.f25015E || !this.f25067i.f25016F) {
            this.f25067i.f25041t.setBackgroundColor(0);
        } else if (this.f25067i.f25026e || this.f25067i.f25032k != 0) {
            this.f25067i.f25041t.setBackgroundColor(ColorUtils.blendARGB(this.f25067i.f25023b, this.f25067i.f25032k, this.f25067i.f25025d));
        } else {
            this.f25067i.f25041t.setBackgroundColor(ColorUtils.blendARGB(this.f25067i.f25023b, -16777216, this.f25067i.f25025d));
        }
        this.f25067i.f25041t.setVisibility(0);
        ViewGroup viewGroup = (ViewGroup) this.f25067i.f25041t.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f25067i.f25041t);
        }
        this.f25064f.addView(this.f25067i.f25041t);
    }

    /* renamed from: o */
    private void m44923o() {
        int childCount = this.f25065g.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.f25065g.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                if (childAt instanceof DrawerLayout) {
                    View childAt2 = ((DrawerLayout) childAt).getChildAt(0);
                    if (childAt2 != null) {
                        this.f25067i.f25018H = childAt2.getFitsSystemWindows();
                        if (this.f25067i.f25018H) {
                            this.f25065g.setPadding(0, 0, 0, 0);
                            return;
                        }
                    } else {
                        continue;
                    }
                } else {
                    this.f25067i.f25018H = childAt.getFitsSystemWindows();
                    if (this.f25067i.f25018H) {
                        this.f25065g.setPadding(0, 0, 0, 0);
                        return;
                    }
                }
            }
        }
        if (!this.f25068j.m45051d() || this.f25067i.f25027f || this.f25067i.f25026e) {
            if (this.f25067i.f25044w) {
                this.f25065g.setPadding(0, this.f25068j.m45056b() + this.f25068j.m45053c() + 10, 0, 0);
            } else if (this.f25067i.f25035n) {
                this.f25065g.setPadding(0, this.f25068j.m45056b(), 0, 0);
            } else {
                this.f25065g.setPadding(0, 0, 0, 0);
            }
        } else if (this.f25068j.m45060a()) {
            if (!this.f25067i.f25044w) {
                if (!this.f25067i.f25015E || !this.f25067i.f25016F) {
                    if (this.f25067i.f25035n) {
                        this.f25065g.setPadding(0, this.f25068j.m45056b(), 0, 0);
                    } else {
                        this.f25065g.setPadding(0, 0, 0, 0);
                    }
                } else if (this.f25067i.f25035n) {
                    this.f25065g.setPadding(0, this.f25068j.m45056b(), 0, this.f25068j.m45050e());
                } else {
                    this.f25065g.setPadding(0, 0, 0, this.f25068j.m45050e());
                }
            } else if (!this.f25067i.f25015E || !this.f25067i.f25016F) {
                this.f25065g.setPadding(0, this.f25068j.m45056b() + this.f25068j.m45053c() + 10, 0, 0);
            } else {
                this.f25065g.setPadding(0, this.f25068j.m45056b() + this.f25068j.m45053c() + 10, 0, this.f25068j.m45050e());
            }
        } else if (!this.f25067i.f25044w) {
            if (!this.f25067i.f25015E || !this.f25067i.f25016F) {
                if (this.f25067i.f25035n) {
                    this.f25065g.setPadding(0, this.f25068j.m45056b(), 0, 0);
                } else {
                    this.f25065g.setPadding(0, 0, 0, 0);
                }
            } else if (this.f25067i.f25035n) {
                this.f25065g.setPadding(0, this.f25068j.m45056b(), this.f25068j.m45049f(), 0);
            } else {
                this.f25065g.setPadding(0, 0, this.f25068j.m45049f(), 0);
            }
        } else if (!this.f25067i.f25015E || !this.f25067i.f25016F) {
            this.f25065g.setPadding(0, this.f25068j.m45056b() + this.f25068j.m45053c() + 10, 0, 0);
        } else {
            this.f25065g.setPadding(0, this.f25068j.m45056b() + this.f25068j.m45053c() + 10, this.f25068j.m45049f(), 0);
        }
    }

    /* renamed from: p */
    private void m44921p() {
        if ((C7513g.m44877f() || C7513g.m44876g()) && this.f25068j.m45051d() && this.f25067i.f25015E && this.f25067i.f25016F) {
            if (this.f25067i.f25021K == null && this.f25067i.f25041t != null) {
                this.f25067i.f25021K = new ContentObserver(new Handler()) { // from class: com.gyf.barlibrary.e.1
                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        if (Settings.System.getInt(C7506e.this.f25062d.getContentResolver(), C7506e.f25061n, 0) == 1) {
                            C7506e.this.f25067i.f25041t.setVisibility(8);
                            C7506e.this.f25065g.setPadding(0, C7506e.this.f25065g.getPaddingTop(), 0, 0);
                            return;
                        }
                        C7506e.this.f25067i.f25041t.setVisibility(0);
                        if (C7506e.this.f25067i.f25018H) {
                            C7506e.this.f25065g.setPadding(0, C7506e.this.f25065g.getPaddingTop(), 0, 0);
                        } else if (C7506e.this.f25068j.m45060a()) {
                            C7506e.this.f25065g.setPadding(0, C7506e.this.f25065g.getPaddingTop(), 0, C7506e.this.f25068j.m45050e());
                        } else {
                            C7506e.this.f25065g.setPadding(0, C7506e.this.f25065g.getPaddingTop(), C7506e.this.f25068j.m45049f(), 0);
                        }
                    }
                };
            }
            this.f25062d.getContentResolver().registerContentObserver(Settings.System.getUriFor(f25061n), true, this.f25067i.f25021K);
        }
    }

    /* renamed from: q */
    private void m44919q() {
        if ((C7513g.m44877f() || C7513g.m44876g()) && this.f25068j.m45051d() && this.f25067i.f25015E && this.f25067i.f25016F && this.f25067i.f25021K != null && this.f25067i.f25041t != null) {
            this.f25062d.getContentResolver().unregisterContentObserver(this.f25067i.f25021K);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gyf.barlibrary.e$4 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C75104 {

        /* renamed from: a */
        static final /* synthetic */ int[] f25078a = new int[BarHide.values().length];

        static {
            try {
                f25078a[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25078a[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25078a[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25078a[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: t */
    private int m44912t(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i2 = C75104.f25078a[this.f25067i.f25028g.ordinal()];
            if (i2 == 1) {
                i |= 518;
            } else if (i2 == 2) {
                i |= 1028;
            } else if (i2 == 3) {
                i |= 514;
            } else if (i2 == 4) {
                i |= 0;
            }
        }
        return i | 4096;
    }

    /* renamed from: u */
    private int m44910u(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.f25067i.f25029h) ? i : i | 8192;
    }

    /* renamed from: r */
    private void m44917r() {
        if (this.f25067i.f25033l.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.f25067i.f25033l.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.f25067i.f25022a);
                Integer valueOf2 = Integer.valueOf(this.f25067i.f25031j);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    valueOf = entry2.getKey();
                    valueOf2 = entry2.getValue();
                }
                if (key != null) {
                    if (Math.abs(this.f25067i.f25034m - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.f25067i.f25024c));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.f25067i.f25034m));
                    }
                }
            }
        }
    }

    /* renamed from: s */
    private void m44915s() {
        if (Build.VERSION.SDK_INT >= 19 && this.f25067i.f25042u != null) {
            ViewGroup.LayoutParams layoutParams = this.f25067i.f25042u.getLayoutParams();
            layoutParams.height = this.f25068j.m45056b();
            this.f25067i.f25042u.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: t */
    private void m44913t() {
        if (Build.VERSION.SDK_INT >= 19 && this.f25067i.f25045x != null) {
            final ViewGroup.LayoutParams layoutParams = this.f25067i.f25045x.getLayoutParams();
            if (layoutParams.height == -2 || layoutParams.height == -1) {
                this.f25067i.f25045x.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.gyf.barlibrary.e.2
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        C7506e.this.f25067i.f25045x.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        if (C7506e.this.f25067i.f25046y == 0) {
                            C7506e.this.f25067i.f25046y = C7506e.this.f25067i.f25045x.getHeight() + C7506e.this.f25068j.m45056b();
                        }
                        if (C7506e.this.f25067i.f25047z == 0) {
                            C7506e.this.f25067i.f25047z = C7506e.this.f25067i.f25045x.getPaddingTop() + C7506e.this.f25068j.m45056b();
                        }
                        layoutParams.height = C7506e.this.f25067i.f25046y;
                        C7506e.this.f25067i.f25045x.setPadding(C7506e.this.f25067i.f25045x.getPaddingLeft(), C7506e.this.f25067i.f25047z, C7506e.this.f25067i.f25045x.getPaddingRight(), C7506e.this.f25067i.f25045x.getPaddingBottom());
                        C7506e.this.f25067i.f25045x.setLayoutParams(layoutParams);
                    }
                });
                return;
            }
            if (this.f25067i.f25046y == 0) {
                this.f25067i.f25046y = layoutParams.height + this.f25068j.m45056b();
            }
            if (this.f25067i.f25047z == 0) {
                C7503b bVar = this.f25067i;
                bVar.f25047z = bVar.f25045x.getPaddingTop() + this.f25068j.m45056b();
            }
            layoutParams.height = this.f25067i.f25046y;
            this.f25067i.f25045x.setPadding(this.f25067i.f25045x.getPaddingLeft(), this.f25067i.f25047z, this.f25067i.f25045x.getPaddingRight(), this.f25067i.f25045x.getPaddingBottom());
            this.f25067i.f25045x.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: u */
    private void m44911u() {
        if (Build.VERSION.SDK_INT >= 19) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f25067i.f25011A.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + this.f25068j.m45056b(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            this.f25067i.f25012B = true;
        }
    }

    /* renamed from: v */
    private void m44909v() {
        if (Build.VERSION.SDK_INT >= 21 && !C7513g.m44877f()) {
            int childCount = this.f25065g.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f25065g.getChildAt(i);
                if (childAt instanceof ViewGroup) {
                    this.f25067i.f25018H = childAt.getFitsSystemWindows();
                    if (this.f25067i.f25018H) {
                        this.f25065g.setPadding(0, 0, 0, 0);
                        return;
                    }
                }
            }
            if (this.f25067i.f25044w) {
                this.f25065g.setPadding(0, this.f25068j.m45056b() + this.f25068j.m45053c(), 0, 0);
            } else if (this.f25067i.f25035n) {
                this.f25065g.setPadding(0, this.f25068j.m45056b(), 0, 0);
            } else {
                this.f25065g.setPadding(0, 0, 0, 0);
            }
        }
    }

    /* renamed from: w */
    private void m44908w() {
        if (Build.VERSION.SDK_INT >= 19) {
            if (this.f25067i.f25019I == null) {
                this.f25067i.f25019I = C7511f.m44901a(this.f25062d, this.f25063e);
            }
            this.f25067i.f25019I.m44900a(this.f25067i);
            if (this.f25067i.f25013C) {
                this.f25067i.f25019I.m44906a(this.f25067i.f25014D);
            } else {
                this.f25067i.f25019I.m44896b(this.f25067i.f25014D);
            }
        }
    }

    /* renamed from: a */
    private void m45016a(Window window, boolean z) {
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m45026a(final Activity activity, final View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams.height == -2) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.gyf.barlibrary.e.3
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public void onGlobalLayout() {
                        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        layoutParams.height = view.getHeight() + C7506e.m44947g(activity);
                        View view2 = view;
                        view2.setPadding(view2.getPaddingLeft(), view.getPaddingTop() + C7506e.m44947g(activity), view.getPaddingRight(), view.getPaddingBottom());
                    }
                });
                return;
            }
            layoutParams.height += m44947g(activity);
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + m44947g(activity), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    /* renamed from: b */
    public static void m44998b(Activity activity, View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = m44947g(activity);
            view.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: c */
    public static void m44981c(Activity activity, @AbstractC0208af View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + m44947g(activity), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    /* renamed from: b */
    public static void m44999b(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                childAt.setFitsSystemWindows(true);
                ((ViewGroup) childAt).setClipToPadding(true);
            }
        }
    }

    @TargetApi(14)
    /* renamed from: c */
    public static boolean m44982c(Activity activity) {
        return new C7502a(activity).m45051d();
    }

    @TargetApi(14)
    /* renamed from: d */
    public static int m44969d(Activity activity) {
        return new C7502a(activity).m45050e();
    }

    @TargetApi(14)
    /* renamed from: e */
    public static int m44960e(Activity activity) {
        return new C7502a(activity).m45049f();
    }

    @TargetApi(14)
    /* renamed from: f */
    public static boolean m44952f(Activity activity) {
        return new C7502a(activity).m45060a();
    }

    @TargetApi(14)
    /* renamed from: g */
    public static int m44947g(Activity activity) {
        return new C7502a(activity).m45056b();
    }

    @TargetApi(14)
    /* renamed from: h */
    public static int m44942h(Activity activity) {
        return new C7502a(activity).m45053c();
    }

    /* renamed from: h */
    public static boolean m44944h() {
        return C7513g.m44881b() || C7513g.m44874i() || Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: a */
    public static void m45017a(Window window) {
        window.setFlags(1024, 1024);
    }

    /* renamed from: i */
    public C7503b m44939i() {
        return this.f25067i;
    }

    /* renamed from: j */
    public C7503b m44933j(String str) {
        if (m44930k(str)) {
            return null;
        }
        Map<String, C7503b> map = f25059b;
        return map.get(this.f25069k + "_TAG_" + str);
    }

    /* renamed from: k */
    private static boolean m44930k(String str) {
        return str == null || str.trim().length() == 0;
    }
}
