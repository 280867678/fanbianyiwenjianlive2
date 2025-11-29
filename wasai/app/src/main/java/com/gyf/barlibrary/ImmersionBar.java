package com.gyf.barlibrary;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.database.ContentObserver;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.graphics.ColorUtils;
import android.support.p025v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.openqq.protocol.imsdk.im_common;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

@TargetApi(19)
/* renamed from: com.gyf.barlibrary.e */
/* loaded from: classes.dex */
public class ImmersionBar {

    /* renamed from: a */
    private static Map<String, BarParams> f15120a = new HashMap();

    /* renamed from: b */
    private static Map<String, BarParams> f15121b = new HashMap();

    /* renamed from: c */
    private static Map<String, ArrayList<String>> f15122c = new HashMap();

    /* renamed from: d */
    private Activity f15123d;

    /* renamed from: e */
    private Window f15124e;

    /* renamed from: f */
    private ViewGroup f15125f;

    /* renamed from: g */
    private ViewGroup f15126g;

    /* renamed from: h */
    private Dialog f15127h;

    /* renamed from: i */
    private BarParams f15128i;

    /* renamed from: j */
    private BarConfig f15129j;

    /* renamed from: k */
    private String f15130k;

    /* renamed from: l */
    private String f15131l;

    /* renamed from: m */
    private String f15132m;

    private ImmersionBar(Activity activity) {
        this.f15123d = (Activity) new WeakReference(activity).get();
        this.f15124e = this.f15123d.getWindow();
        this.f15130k = activity.getClass().getName();
        this.f15132m = this.f15130k;
        m9673d();
    }

    /* renamed from: d */
    private void m9673d() {
        this.f15125f = (ViewGroup) this.f15124e.getDecorView();
        this.f15126g = (ViewGroup) this.f15125f.findViewById(16908290);
        this.f15129j = new BarConfig(this.f15123d);
        if (f15120a.get(this.f15132m) == null) {
            this.f15128i = new BarParams();
            if (!m9682a(this.f15131l)) {
                if (f15120a.get(this.f15130k) != null) {
                    if (Build.VERSION.SDK_INT == 19 || OSUtils.m9634f()) {
                        this.f15128i.f15108s = f15120a.get(this.f15130k).f15108s;
                        this.f15128i.f15109t = f15120a.get(this.f15130k).f15109t;
                    }
                    this.f15128i.f15087E = f15120a.get(this.f15130k).f15087E;
                } else {
                    throw new IllegalArgumentException("在Fragment里使用时，请先在加载Fragment的Activity里初始化！！！");
                }
            }
            f15120a.put(this.f15132m, this.f15128i);
            return;
        }
        this.f15128i = f15120a.get(this.f15132m);
    }

    /* renamed from: a */
    public static ImmersionBar m9685a(Activity activity) {
        if (activity != null) {
            return new ImmersionBar(activity);
        }
        throw new IllegalArgumentException("Activity不能为null");
    }

    /* renamed from: a */
    public ImmersionBar m9686a(int i) {
        return m9678b(ContextCompat.m24399c(this.f15123d, i));
    }

    /* renamed from: b */
    public ImmersionBar m9678b(int i) {
        BarParams cVar = this.f15128i;
        cVar.f15091b = i;
        cVar.f15107r = cVar.f15091b;
        return this;
    }

    /* renamed from: a */
    public ImmersionBar m9681a(boolean z) {
        return m9680a(z, 0.0f);
    }

    /* renamed from: a */
    public ImmersionBar m9680a(boolean z, float f) {
        BarParams cVar = this.f15128i;
        cVar.f15097h = z;
        if (!z) {
            cVar.f15111v = 0;
        }
        if (m9676c()) {
            this.f15128i.f15092c = 0.0f;
        } else {
            this.f15128i.f15092c = f;
        }
        return this;
    }

    /* renamed from: a */
    public void m9687a() {
        f15120a.put(this.f15132m, this.f15128i);
        m9670e();
        m9661m();
        m9662l();
        m9659o();
        m9664j();
    }

    /* renamed from: b */
    public void m9679b() {
        m9663k();
        if (this.f15128i.f15087E != null) {
            this.f15128i.f15087E.m9653b(this.f15128i.f15115z);
            this.f15128i.f15087E = null;
        }
        if (this.f15125f != null) {
            this.f15125f = null;
        }
        if (this.f15126g != null) {
            this.f15126g = null;
        }
        if (this.f15129j != null) {
            this.f15129j = null;
        }
        if (this.f15124e != null) {
            this.f15124e = null;
        }
        if (this.f15127h != null) {
            this.f15127h = null;
        }
        if (this.f15123d != null) {
            this.f15123d = null;
        }
        if (!m9682a(this.f15132m)) {
            if (this.f15128i != null) {
                this.f15128i = null;
            }
            ArrayList<String> arrayList = f15122c.get(this.f15130k);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<String> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    f15121b.remove(it2.next());
                }
                f15122c.remove(this.f15130k);
            }
            f15120a.remove(this.f15132m);
        }
    }

    /* renamed from: e */
    private void m9670e() {
        if (Build.VERSION.SDK_INT >= 19) {
            int i = 256;
            if (Build.VERSION.SDK_INT < 21 || OSUtils.m9634f()) {
                m9668f();
                m9665i();
            } else {
                i = m9669e(m9675c(256));
                m9660n();
            }
            this.f15124e.getDecorView().setSystemUiVisibility(m9672d(i));
        }
        if (OSUtils.m9638b()) {
            m9684a(this.f15124e, this.f15128i.f15097h);
        }
        if (!OSUtils.m9631i()) {
            return;
        }
        if (this.f15128i.f15111v != 0) {
            FlymeOSStatusBarFontUtils.m9695a(this.f15123d, this.f15128i.f15111v);
        } else if (Build.VERSION.SDK_INT < 23) {
            FlymeOSStatusBarFontUtils.m9694a(this.f15123d, this.f15128i.f15097h);
        }
    }

    /* renamed from: c */
    private int m9675c(int i) {
        int i2 = i | 1024;
        if (this.f15128i.f15094e && this.f15128i.f15083A) {
            i2 |= 512;
        }
        this.f15124e.clearFlags(NTLMConstants.FLAG_UNIDENTIFIED_9);
        if (this.f15129j.m9701d()) {
            this.f15124e.clearFlags(134217728);
        }
        this.f15124e.addFlags(Integer.MIN_VALUE);
        if (this.f15128i.f15098i) {
            this.f15124e.setStatusBarColor(ColorUtils.m24233a(this.f15128i.f15090a, this.f15128i.f15099j, this.f15128i.f15092c));
        } else {
            this.f15124e.setStatusBarColor(ColorUtils.m24233a(this.f15128i.f15090a, 0, this.f15128i.f15092c));
        }
        if (this.f15128i.f15083A) {
            this.f15124e.setNavigationBarColor(ColorUtils.m24233a(this.f15128i.f15091b, this.f15128i.f15100k, this.f15128i.f15093d));
        }
        return i2;
    }

    /* renamed from: f */
    private void m9668f() {
        this.f15124e.addFlags(NTLMConstants.FLAG_UNIDENTIFIED_9);
        m9667g();
        if (this.f15129j.m9701d()) {
            if (!this.f15128i.f15083A || !this.f15128i.f15084B) {
                this.f15124e.clearFlags(134217728);
            } else {
                this.f15124e.addFlags(134217728);
            }
            m9666h();
        }
    }

    /* renamed from: g */
    private void m9667g() {
        if (this.f15128i.f15108s == null) {
            this.f15128i.f15108s = new View(this.f15123d);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f15129j.m9706b());
        layoutParams.gravity = 48;
        this.f15128i.f15108s.setLayoutParams(layoutParams);
        if (this.f15128i.f15098i) {
            this.f15128i.f15108s.setBackgroundColor(ColorUtils.m24233a(this.f15128i.f15090a, this.f15128i.f15099j, this.f15128i.f15092c));
        } else {
            this.f15128i.f15108s.setBackgroundColor(ColorUtils.m24233a(this.f15128i.f15090a, 0, this.f15128i.f15092c));
        }
        this.f15128i.f15108s.setVisibility(0);
        ViewGroup viewGroup = (ViewGroup) this.f15128i.f15108s.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f15128i.f15108s);
        }
        this.f15125f.addView(this.f15128i.f15108s);
    }

    /* renamed from: h */
    private void m9666h() {
        FrameLayout.LayoutParams layoutParams;
        if (this.f15128i.f15109t == null) {
            this.f15128i.f15109t = new View(this.f15123d);
        }
        if (this.f15129j.m9710a()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f15129j.m9700e());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f15129j.m9699f(), -1);
            layoutParams.gravity = 8388613;
        }
        this.f15128i.f15109t.setLayoutParams(layoutParams);
        if (!this.f15128i.f15083A || !this.f15128i.f15084B) {
            this.f15128i.f15109t.setBackgroundColor(0);
        } else if (this.f15128i.f15094e || this.f15128i.f15100k != 0) {
            this.f15128i.f15109t.setBackgroundColor(ColorUtils.m24233a(this.f15128i.f15091b, this.f15128i.f15100k, this.f15128i.f15093d));
        } else {
            this.f15128i.f15109t.setBackgroundColor(ColorUtils.m24233a(this.f15128i.f15091b, -16777216, this.f15128i.f15093d));
        }
        this.f15128i.f15109t.setVisibility(0);
        ViewGroup viewGroup = (ViewGroup) this.f15128i.f15109t.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f15128i.f15109t);
        }
        this.f15125f.addView(this.f15128i.f15109t);
    }

    /* renamed from: i */
    private void m9665i() {
        int childCount = this.f15126g.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.f15126g.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                if (childAt instanceof DrawerLayout) {
                    View childAt2 = ((DrawerLayout) childAt).getChildAt(0);
                    if (childAt2 != null) {
                        this.f15128i.f15086D = childAt2.getFitsSystemWindows();
                        if (this.f15128i.f15086D) {
                            this.f15126g.setPadding(0, 0, 0, 0);
                            return;
                        }
                    } else {
                        continue;
                    }
                } else {
                    this.f15128i.f15086D = childAt.getFitsSystemWindows();
                    if (this.f15128i.f15086D) {
                        this.f15126g.setPadding(0, 0, 0, 0);
                        return;
                    }
                }
            }
        }
        if (!this.f15129j.m9701d() || this.f15128i.f15095f || this.f15128i.f15094e) {
            if (this.f15128i.f15112w) {
                this.f15126g.setPadding(0, this.f15129j.m9706b() + this.f15129j.m9703c() + 10, 0, 0);
            } else if (this.f15128i.f15103n) {
                this.f15126g.setPadding(0, this.f15129j.m9706b(), 0, 0);
            } else {
                this.f15126g.setPadding(0, 0, 0, 0);
            }
        } else if (this.f15129j.m9710a()) {
            if (!this.f15128i.f15112w) {
                if (!this.f15128i.f15083A || !this.f15128i.f15084B) {
                    if (this.f15128i.f15103n) {
                        this.f15126g.setPadding(0, this.f15129j.m9706b(), 0, 0);
                    } else {
                        this.f15126g.setPadding(0, 0, 0, 0);
                    }
                } else if (this.f15128i.f15103n) {
                    this.f15126g.setPadding(0, this.f15129j.m9706b(), 0, this.f15129j.m9700e());
                } else {
                    this.f15126g.setPadding(0, 0, 0, this.f15129j.m9700e());
                }
            } else if (!this.f15128i.f15083A || !this.f15128i.f15084B) {
                this.f15126g.setPadding(0, this.f15129j.m9706b() + this.f15129j.m9703c() + 10, 0, 0);
            } else {
                this.f15126g.setPadding(0, this.f15129j.m9706b() + this.f15129j.m9703c() + 10, 0, this.f15129j.m9700e());
            }
        } else if (!this.f15128i.f15112w) {
            if (!this.f15128i.f15083A || !this.f15128i.f15084B) {
                if (this.f15128i.f15103n) {
                    this.f15126g.setPadding(0, this.f15129j.m9706b(), 0, 0);
                } else {
                    this.f15126g.setPadding(0, 0, 0, 0);
                }
            } else if (this.f15128i.f15103n) {
                this.f15126g.setPadding(0, this.f15129j.m9706b(), this.f15129j.m9699f(), 0);
            } else {
                this.f15126g.setPadding(0, 0, this.f15129j.m9699f(), 0);
            }
        } else if (!this.f15128i.f15083A || !this.f15128i.f15084B) {
            this.f15126g.setPadding(0, this.f15129j.m9706b() + this.f15129j.m9703c() + 10, 0, 0);
        } else {
            this.f15126g.setPadding(0, this.f15129j.m9706b() + this.f15129j.m9703c() + 10, this.f15129j.m9699f(), 0);
        }
    }

    /* renamed from: j */
    private void m9664j() {
        if ((OSUtils.m9634f() || OSUtils.m9633g()) && this.f15129j.m9701d() && this.f15128i.f15083A && this.f15128i.f15084B) {
            if (this.f15128i.f15089G == null && this.f15128i.f15109t != null) {
                this.f15128i.f15089G = new ContentObserver(new Handler()) { // from class: com.gyf.barlibrary.e.1
                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        if (Settings.System.getInt(ImmersionBar.this.f15123d.getContentResolver(), "navigationbar_is_min", 0) == 1) {
                            ImmersionBar.this.f15128i.f15109t.setVisibility(8);
                            ImmersionBar.this.f15126g.setPadding(0, ImmersionBar.this.f15126g.getPaddingTop(), 0, 0);
                            return;
                        }
                        ImmersionBar.this.f15128i.f15109t.setVisibility(0);
                        if (ImmersionBar.this.f15128i.f15086D) {
                            ImmersionBar.this.f15126g.setPadding(0, ImmersionBar.this.f15126g.getPaddingTop(), 0, 0);
                        } else if (ImmersionBar.this.f15129j.m9710a()) {
                            ImmersionBar.this.f15126g.setPadding(0, ImmersionBar.this.f15126g.getPaddingTop(), 0, ImmersionBar.this.f15129j.m9700e());
                        } else {
                            ImmersionBar.this.f15126g.setPadding(0, ImmersionBar.this.f15126g.getPaddingTop(), ImmersionBar.this.f15129j.m9699f(), 0);
                        }
                    }
                };
            }
            this.f15123d.getContentResolver().registerContentObserver(Settings.System.getUriFor("navigationbar_is_min"), true, this.f15128i.f15089G);
        }
    }

    /* renamed from: k */
    private void m9663k() {
        if ((OSUtils.m9634f() || OSUtils.m9633g()) && this.f15129j.m9701d() && this.f15128i.f15083A && this.f15128i.f15084B && this.f15128i.f15089G != null && this.f15128i.f15109t != null) {
            this.f15123d.getContentResolver().unregisterContentObserver(this.f15128i.f15089G);
        }
    }

    /* renamed from: d */
    private int m9672d(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            switch (this.f15128i.f15096g) {
                case FLAG_HIDE_BAR:
                    i |= 518;
                    break;
                case FLAG_HIDE_STATUS_BAR:
                    i |= 1028;
                    break;
                case FLAG_HIDE_NAVIGATION_BAR:
                    i |= im_common.GRP_HRTX;
                    break;
                case FLAG_SHOW_BAR:
                    i |= 0;
                    break;
            }
        }
        return i | 4096;
    }

    /* renamed from: e */
    private int m9669e(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.f15128i.f15097h) ? i : i | 8192;
    }

    /* renamed from: l */
    private void m9662l() {
        if (this.f15128i.f15101l.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.f15128i.f15101l.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.f15128i.f15090a);
                Integer valueOf2 = Integer.valueOf(this.f15128i.f15099j);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    valueOf = entry2.getKey();
                    valueOf2 = entry2.getValue();
                }
                if (key != null) {
                    if (Math.abs(this.f15128i.f15102m - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.m24233a(valueOf.intValue(), valueOf2.intValue(), this.f15128i.f15092c));
                    } else {
                        key.setBackgroundColor(ColorUtils.m24233a(valueOf.intValue(), valueOf2.intValue(), this.f15128i.f15102m));
                    }
                }
            }
        }
    }

    /* renamed from: m */
    private void m9661m() {
        if (Build.VERSION.SDK_INT >= 19 && this.f15128i.f15110u != null) {
            ViewGroup.LayoutParams layoutParams = this.f15128i.f15110u.getLayoutParams();
            layoutParams.height = this.f15129j.m9706b();
            this.f15128i.f15110u.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: n */
    private void m9660n() {
        if (Build.VERSION.SDK_INT >= 21 && !OSUtils.m9634f()) {
            int childCount = this.f15126g.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f15126g.getChildAt(i);
                if (childAt instanceof ViewGroup) {
                    this.f15128i.f15086D = childAt.getFitsSystemWindows();
                    if (this.f15128i.f15086D) {
                        this.f15126g.setPadding(0, 0, 0, 0);
                        return;
                    }
                }
            }
            if (this.f15128i.f15112w) {
                this.f15126g.setPadding(0, this.f15129j.m9706b() + this.f15129j.m9703c(), 0, 0);
            } else if (this.f15128i.f15103n) {
                this.f15126g.setPadding(0, this.f15129j.m9706b(), 0, 0);
            } else {
                this.f15126g.setPadding(0, 0, 0, 0);
            }
        }
    }

    /* renamed from: o */
    private void m9659o() {
        if (Build.VERSION.SDK_INT >= 19) {
            if (this.f15128i.f15087E == null) {
                this.f15128i.f15087E = KeyboardPatch.m9657a(this.f15123d, this.f15124e);
            }
            this.f15128i.f15087E.m9656a(this.f15128i);
            if (this.f15128i.f15114y) {
                this.f15128i.f15087E.m9658a(this.f15128i.f15115z);
            } else {
                this.f15128i.f15087E.m9653b(this.f15128i.f15115z);
            }
        }
    }

    /* renamed from: a */
    private void m9684a(Window window, boolean z) {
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

    /* renamed from: c */
    public static boolean m9676c() {
        return OSUtils.m9638b() || OSUtils.m9631i() || Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: a */
    private static boolean m9682a(String str) {
        return str == null || str.trim().length() == 0;
    }
}
