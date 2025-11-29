package com.gyf.immersionbar;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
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
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

@TargetApi(19)
/* renamed from: com.gyf.immersionbar.h */
/* loaded from: classes4.dex */
public final class C7532h implements AbstractC7535i {

    /* renamed from: a */
    private Activity f25204a;

    /* renamed from: b */
    private Fragment f25205b;

    /* renamed from: c */
    private android.app.Fragment f25206c;

    /* renamed from: d */
    private Dialog f25207d;

    /* renamed from: e */
    private Window f25208e;

    /* renamed from: f */
    private ViewGroup f25209f;

    /* renamed from: g */
    private ViewGroup f25210g;

    /* renamed from: h */
    private C7518b f25211h;

    /* renamed from: i */
    private C7517a f25212i;

    /* renamed from: j */
    private int f25213j;

    /* renamed from: k */
    private int f25214k;

    /* renamed from: l */
    private boolean f25215l;

    /* renamed from: m */
    private boolean f25216m;

    /* renamed from: n */
    private boolean f25217n;

    /* renamed from: o */
    private ViewTreeObserver$OnGlobalLayoutListenerC7530f f25218o;

    /* renamed from: p */
    private Map<String, C7518b> f25219p;

    /* renamed from: q */
    private boolean f25220q;

    /* renamed from: r */
    private int f25221r;

    /* renamed from: s */
    private boolean f25222s;

    /* renamed from: t */
    private boolean f25223t;

    /* renamed from: u */
    private boolean f25224u;

    /* renamed from: v */
    private boolean f25225v;

    /* renamed from: w */
    private int f25226w;

    /* renamed from: x */
    private int f25227x;

    /* renamed from: y */
    private int f25228y;

    /* renamed from: z */
    private int f25229z;

    /* renamed from: a */
    public static C7532h m44793a(@AbstractC0208af Activity activity) {
        return m44803G().m44616a(activity);
    }

    /* renamed from: a */
    public static C7532h m44785a(@AbstractC0208af Fragment fragment) {
        return m44803G().m44611a(fragment);
    }

    /* renamed from: a */
    public static C7532h m44788a(@AbstractC0208af android.app.Fragment fragment) {
        return m44803G().m44614a(fragment);
    }

    /* renamed from: a */
    public static C7532h m44786a(@AbstractC0208af DialogFragment dialogFragment) {
        return m44803G().m44611a(dialogFragment);
    }

    /* renamed from: a */
    public static C7532h m44789a(@AbstractC0208af android.app.DialogFragment dialogFragment) {
        return m44803G().m44614a(dialogFragment);
    }

    /* renamed from: a */
    public static C7532h m44792a(@AbstractC0208af Activity activity, @AbstractC0208af Dialog dialog) {
        return m44803G().m44615a(activity, dialog);
    }

    /* renamed from: b */
    public static void m44758b(@AbstractC0208af Activity activity, @AbstractC0208af Dialog dialog) {
        m44803G().m44607b(activity, dialog);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7532h(Activity activity) {
        this.f25213j = 0;
        this.f25214k = 0;
        this.f25215l = false;
        this.f25216m = false;
        this.f25217n = false;
        this.f25218o = null;
        this.f25219p = new HashMap();
        this.f25220q = false;
        this.f25221r = 0;
        this.f25222s = false;
        this.f25223t = false;
        this.f25224u = false;
        this.f25225v = false;
        this.f25226w = 0;
        this.f25227x = 0;
        this.f25228y = 0;
        this.f25229z = 0;
        this.f25215l = true;
        this.f25204a = activity;
        m44735c(this.f25204a.getWindow());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7532h(Fragment fragment) {
        this.f25213j = 0;
        this.f25214k = 0;
        this.f25215l = false;
        this.f25216m = false;
        this.f25217n = false;
        this.f25218o = null;
        this.f25219p = new HashMap();
        this.f25220q = false;
        this.f25221r = 0;
        this.f25222s = false;
        this.f25223t = false;
        this.f25224u = false;
        this.f25225v = false;
        this.f25226w = 0;
        this.f25227x = 0;
        this.f25228y = 0;
        this.f25229z = 0;
        this.f25216m = true;
        this.f25204a = fragment.getActivity();
        this.f25205b = fragment;
        m44666q();
        m44735c(this.f25204a.getWindow());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7532h(android.app.Fragment fragment) {
        this.f25213j = 0;
        this.f25214k = 0;
        this.f25215l = false;
        this.f25216m = false;
        this.f25217n = false;
        this.f25218o = null;
        this.f25219p = new HashMap();
        this.f25220q = false;
        this.f25221r = 0;
        this.f25222s = false;
        this.f25223t = false;
        this.f25224u = false;
        this.f25225v = false;
        this.f25226w = 0;
        this.f25227x = 0;
        this.f25228y = 0;
        this.f25229z = 0;
        this.f25216m = true;
        this.f25204a = fragment.getActivity();
        this.f25206c = fragment;
        m44666q();
        m44735c(this.f25204a.getWindow());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7532h(DialogFragment dialogFragment) {
        this.f25213j = 0;
        this.f25214k = 0;
        this.f25215l = false;
        this.f25216m = false;
        this.f25217n = false;
        this.f25218o = null;
        this.f25219p = new HashMap();
        this.f25220q = false;
        this.f25221r = 0;
        this.f25222s = false;
        this.f25223t = false;
        this.f25224u = false;
        this.f25225v = false;
        this.f25226w = 0;
        this.f25227x = 0;
        this.f25228y = 0;
        this.f25229z = 0;
        this.f25217n = true;
        this.f25204a = dialogFragment.getActivity();
        this.f25205b = dialogFragment;
        this.f25207d = dialogFragment.getDialog();
        m44666q();
        m44735c(this.f25207d.getWindow());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7532h(android.app.DialogFragment dialogFragment) {
        this.f25213j = 0;
        this.f25214k = 0;
        this.f25215l = false;
        this.f25216m = false;
        this.f25217n = false;
        this.f25218o = null;
        this.f25219p = new HashMap();
        this.f25220q = false;
        this.f25221r = 0;
        this.f25222s = false;
        this.f25223t = false;
        this.f25224u = false;
        this.f25225v = false;
        this.f25226w = 0;
        this.f25227x = 0;
        this.f25228y = 0;
        this.f25229z = 0;
        this.f25217n = true;
        this.f25204a = dialogFragment.getActivity();
        this.f25206c = dialogFragment;
        this.f25207d = dialogFragment.getDialog();
        m44666q();
        m44735c(this.f25207d.getWindow());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7532h(Activity activity, Dialog dialog) {
        this.f25213j = 0;
        this.f25214k = 0;
        this.f25215l = false;
        this.f25216m = false;
        this.f25217n = false;
        this.f25218o = null;
        this.f25219p = new HashMap();
        this.f25220q = false;
        this.f25221r = 0;
        this.f25222s = false;
        this.f25223t = false;
        this.f25224u = false;
        this.f25225v = false;
        this.f25226w = 0;
        this.f25227x = 0;
        this.f25228y = 0;
        this.f25229z = 0;
        this.f25217n = true;
        this.f25204a = activity;
        this.f25207d = dialog;
        m44666q();
        m44735c(this.f25207d.getWindow());
    }

    /* renamed from: q */
    private void m44666q() {
        if (!m44793a(this.f25204a).m44690i()) {
            m44793a(this.f25204a).m44709f();
        }
    }

    /* renamed from: c */
    private void m44735c(Window window) {
        this.f25208e = window;
        this.f25211h = new C7518b();
        this.f25209f = (ViewGroup) this.f25208e.getDecorView();
        this.f25210g = (ViewGroup) this.f25209f.findViewById(16908290);
    }

    /* renamed from: a */
    public C7532h m44802a() {
        this.f25211h.f25118a = 0;
        return this;
    }

    /* renamed from: b */
    public C7532h m44765b() {
        C7518b bVar = this.f25211h;
        bVar.f25119b = 0;
        bVar.f25123f = true;
        return this;
    }

    /* renamed from: c */
    public C7532h m44743c() {
        C7518b bVar = this.f25211h;
        bVar.f25118a = 0;
        bVar.f25119b = 0;
        bVar.f25123f = true;
        return this;
    }

    /* renamed from: a */
    public C7532h m44800a(@AbstractC0239m int i) {
        return m44763b(ContextCompat.getColor(this.f25204a, i));
    }

    /* renamed from: a */
    public C7532h m44799a(@AbstractC0239m int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44762b(ContextCompat.getColor(this.f25204a, i), f);
    }

    /* renamed from: a */
    public C7532h m44798a(@AbstractC0239m int i, @AbstractC0239m int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44761b(ContextCompat.getColor(this.f25204a, i), ContextCompat.getColor(this.f25204a, i2), f);
    }

    /* renamed from: a */
    public C7532h m44772a(String str) {
        return m44763b(Color.parseColor(str));
    }

    /* renamed from: a */
    public C7532h m44771a(String str, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44762b(Color.parseColor(str), f);
    }

    /* renamed from: a */
    public C7532h m44770a(String str, String str2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44761b(Color.parseColor(str), Color.parseColor(str2), f);
    }

    /* renamed from: b */
    public C7532h m44763b(@AbstractC0237k int i) {
        this.f25211h.f25118a = i;
        return this;
    }

    /* renamed from: b */
    public C7532h m44762b(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25118a = i;
        bVar.f25121d = f;
        return this;
    }

    /* renamed from: b */
    public C7532h m44761b(@AbstractC0237k int i, @AbstractC0237k int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25118a = i;
        bVar.f25133p = i2;
        bVar.f25121d = f;
        return this;
    }

    /* renamed from: c */
    public C7532h m44741c(@AbstractC0239m int i) {
        return m44726d(ContextCompat.getColor(this.f25204a, i));
    }

    /* renamed from: c */
    public C7532h m44740c(@AbstractC0239m int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44725d(ContextCompat.getColor(this.f25204a, i), f);
    }

    /* renamed from: c */
    public C7532h m44739c(@AbstractC0239m int i, @AbstractC0239m int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44724d(ContextCompat.getColor(this.f25204a, i), ContextCompat.getColor(this.f25204a, i2), f);
    }

    /* renamed from: b */
    public C7532h m44750b(String str) {
        return m44726d(Color.parseColor(str));
    }

    /* renamed from: b */
    public C7532h m44749b(String str, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44725d(Color.parseColor(str), f);
    }

    /* renamed from: b */
    public C7532h m44748b(String str, String str2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44724d(Color.parseColor(str), Color.parseColor(str2), f);
    }

    /* renamed from: d */
    public C7532h m44726d(@AbstractC0237k int i) {
        this.f25211h.f25119b = i;
        return this;
    }

    /* renamed from: d */
    public C7532h m44725d(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25119b = i;
        bVar.f25122e = f;
        return this;
    }

    /* renamed from: d */
    public C7532h m44724d(@AbstractC0237k int i, @AbstractC0237k int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25119b = i;
        bVar.f25134q = i2;
        bVar.f25122e = f;
        return this;
    }

    /* renamed from: e */
    public C7532h m44717e(@AbstractC0239m int i) {
        return m44708f(ContextCompat.getColor(this.f25204a, i));
    }

    /* renamed from: e */
    public C7532h m44716e(@AbstractC0239m int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44707f(ContextCompat.getColor(this.f25204a, i), i);
    }

    /* renamed from: e */
    public C7532h m44715e(@AbstractC0239m int i, @AbstractC0239m int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44706f(ContextCompat.getColor(this.f25204a, i), ContextCompat.getColor(this.f25204a, i2), f);
    }

    /* renamed from: c */
    public C7532h m44734c(String str) {
        return m44708f(Color.parseColor(str));
    }

    /* renamed from: c */
    public C7532h m44733c(String str, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44707f(Color.parseColor(str), f);
    }

    /* renamed from: c */
    public C7532h m44732c(String str, String str2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44706f(Color.parseColor(str), Color.parseColor(str2), f);
    }

    /* renamed from: f */
    public C7532h m44708f(@AbstractC0237k int i) {
        C7518b bVar = this.f25211h;
        bVar.f25118a = i;
        bVar.f25119b = i;
        return this;
    }

    /* renamed from: f */
    public C7532h m44707f(@AbstractC0237k int i, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25118a = i;
        bVar.f25119b = i;
        bVar.f25121d = f;
        bVar.f25122e = f;
        return this;
    }

    /* renamed from: f */
    public C7532h m44706f(@AbstractC0237k int i, @AbstractC0237k int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25118a = i;
        bVar.f25119b = i;
        bVar.f25133p = i2;
        bVar.f25134q = i2;
        bVar.f25121d = f;
        bVar.f25122e = f;
        return this;
    }

    /* renamed from: g */
    public C7532h m44700g(@AbstractC0239m int i) {
        return m44694h(ContextCompat.getColor(this.f25204a, i));
    }

    /* renamed from: d */
    public C7532h m44721d(String str) {
        return m44694h(Color.parseColor(str));
    }

    /* renamed from: h */
    public C7532h m44694h(@AbstractC0237k int i) {
        this.f25211h.f25133p = i;
        return this;
    }

    /* renamed from: i */
    public C7532h m44689i(@AbstractC0239m int i) {
        return m44684j(ContextCompat.getColor(this.f25204a, i));
    }

    /* renamed from: e */
    public C7532h m44712e(String str) {
        return m44684j(Color.parseColor(str));
    }

    /* renamed from: j */
    public C7532h m44684j(@AbstractC0237k int i) {
        this.f25211h.f25134q = i;
        return this;
    }

    /* renamed from: k */
    public C7532h m44680k(@AbstractC0239m int i) {
        return m44677l(ContextCompat.getColor(this.f25204a, i));
    }

    /* renamed from: f */
    public C7532h m44703f(String str) {
        return m44677l(Color.parseColor(str));
    }

    /* renamed from: l */
    public C7532h m44677l(@AbstractC0237k int i) {
        C7518b bVar = this.f25211h;
        bVar.f25133p = i;
        bVar.f25134q = i;
        return this;
    }

    /* renamed from: a */
    public C7532h m44783a(View view) {
        return m44753b(view, this.f25211h.f25133p);
    }

    /* renamed from: a */
    public C7532h m44782a(View view, @AbstractC0239m int i) {
        return m44753b(view, ContextCompat.getColor(this.f25204a, i));
    }

    /* renamed from: a */
    public C7532h m44781a(View view, @AbstractC0239m int i, @AbstractC0239m int i2) {
        return m44752b(view, ContextCompat.getColor(this.f25204a, i), ContextCompat.getColor(this.f25204a, i2));
    }

    /* renamed from: a */
    public C7532h m44780a(View view, String str) {
        return m44753b(view, Color.parseColor(str));
    }

    /* renamed from: a */
    public C7532h m44779a(View view, String str, String str2) {
        return m44752b(view, Color.parseColor(str), Color.parseColor(str2));
    }

    /* renamed from: b */
    public C7532h m44753b(View view, @AbstractC0237k int i) {
        if (view != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(Integer.valueOf(this.f25211h.f25118a), Integer.valueOf(i));
            this.f25211h.f25135r.put(view, hashMap);
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    /* renamed from: b */
    public C7532h m44752b(View view, @AbstractC0237k int i, @AbstractC0237k int i2) {
        if (view != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(Integer.valueOf(i), Integer.valueOf(i2));
            this.f25211h.f25135r.put(view, hashMap);
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    /* renamed from: a */
    public C7532h m44801a(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f25211h.f25136s = f;
        return this;
    }

    /* renamed from: b */
    public C7532h m44754b(View view) {
        if (view != null) {
            Map<Integer, Integer> map = this.f25211h.f25135r.get(view);
            if (!(map == null || map.size() == 0)) {
                this.f25211h.f25135r.remove(view);
            }
            return this;
        }
        throw new IllegalArgumentException("View参数不能为空");
    }

    /* renamed from: d */
    public C7532h m44728d() {
        if (this.f25211h.f25135r.size() != 0) {
            this.f25211h.f25135r.clear();
        }
        return this;
    }

    /* renamed from: a */
    public C7532h m44769a(boolean z) {
        this.f25211h.f25123f = z;
        return this;
    }

    /* renamed from: b */
    public C7532h m44764b(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f25211h.f25121d = f;
        return this;
    }

    /* renamed from: c */
    public C7532h m44742c(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f25211h.f25122e = f;
        return this;
    }

    /* renamed from: d */
    public C7532h m44727d(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25121d = f;
        bVar.f25122e = f;
        return this;
    }

    /* renamed from: b */
    public C7532h m44747b(boolean z) {
        return m44768a(z, 0.0f);
    }

    /* renamed from: a */
    public C7532h m44768a(boolean z, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25128k = z;
        bVar.f25130m = f;
        bVar.f25129l = z;
        bVar.f25131n = f;
        return this;
    }

    /* renamed from: c */
    public C7532h m44731c(boolean z) {
        return m44746b(z, 0.0f);
    }

    /* renamed from: b */
    public C7532h m44746b(boolean z, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25128k = z;
        bVar.f25130m = f;
        return this;
    }

    /* renamed from: d */
    public C7532h m44720d(boolean z) {
        return m44730c(z, 0.0f);
    }

    /* renamed from: c */
    public C7532h m44730c(boolean z, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25129l = z;
        bVar.f25131n = f;
        return this;
    }

    /* renamed from: e */
    public C7532h m44711e(boolean z) {
        return m44719d(z, 0.0f);
    }

    /* renamed from: d */
    public C7532h m44719d(boolean z, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f25211h.f25126i = z;
        if (!z || m44670o()) {
            C7518b bVar = this.f25211h;
            bVar.f25143z = 0;
            bVar.f25121d = 0.0f;
        } else {
            this.f25211h.f25121d = f;
        }
        return this;
    }

    /* renamed from: f */
    public C7532h m44702f(boolean z) {
        return m44710e(z, 0.0f);
    }

    /* renamed from: e */
    public C7532h m44710e(boolean z, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        this.f25211h.f25127j = z;
        if (!z || m44668p()) {
            this.f25211h.f25122e = 0.0f;
        } else {
            this.f25211h.f25122e = f;
        }
        return this;
    }

    /* renamed from: m */
    public C7532h m44674m(@AbstractC0239m int i) {
        this.f25211h.f25143z = ContextCompat.getColor(this.f25204a, i);
        return this;
    }

    /* renamed from: g */
    public C7532h m44697g(String str) {
        this.f25211h.f25143z = Color.parseColor(str);
        return this;
    }

    /* renamed from: n */
    public C7532h m44671n(@AbstractC0237k int i) {
        this.f25211h.f25143z = i;
        return this;
    }

    /* renamed from: a */
    public C7532h m44775a(BarHide barHide) {
        this.f25211h.f25125h = barHide;
        if (Build.VERSION.SDK_INT == 19 || C7541m.m44625h()) {
            if (this.f25211h.f25125h == BarHide.FLAG_HIDE_NAVIGATION_BAR || this.f25211h.f25125h == BarHide.FLAG_HIDE_BAR) {
                this.f25211h.f25124g = true;
            } else {
                this.f25211h.f25124g = false;
            }
        }
        return this;
    }

    /* renamed from: g */
    public C7532h m44696g(boolean z) {
        C7518b bVar = this.f25211h;
        bVar.f25140w = z;
        if (!bVar.f25140w) {
            this.f25221r = 0;
        } else if (this.f25221r == 0) {
            this.f25221r = 4;
        }
        return this;
    }

    /* renamed from: a */
    public C7532h m44767a(boolean z, @AbstractC0239m int i) {
        return m44745b(z, ContextCompat.getColor(this.f25204a, i));
    }

    /* renamed from: a */
    public C7532h m44766a(boolean z, @AbstractC0239m int i, @AbstractC0239m int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return m44744b(z, ContextCompat.getColor(this.f25204a, i), ContextCompat.getColor(this.f25204a, i2), f);
    }

    /* renamed from: b */
    public C7532h m44745b(boolean z, @AbstractC0237k int i) {
        return m44744b(z, i, -16777216, 0.0f);
    }

    /* renamed from: b */
    public C7532h m44744b(boolean z, @AbstractC0237k int i, @AbstractC0237k int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        C7518b bVar = this.f25211h;
        bVar.f25140w = z;
        bVar.f25137t = i;
        bVar.f25138u = i2;
        bVar.f25139v = f;
        if (!bVar.f25140w) {
            this.f25221r = 0;
        } else if (this.f25221r == 0) {
            this.f25221r = 4;
        }
        this.f25210g.setBackgroundColor(ColorUtils.blendARGB(this.f25211h.f25137t, this.f25211h.f25138u, this.f25211h.f25139v));
        return this;
    }

    /* renamed from: c */
    public C7532h m44736c(View view) {
        if (view == null) {
            return this;
        }
        this.f25211h.f25142y = view;
        if (this.f25221r == 0) {
            this.f25221r = 3;
        }
        return this;
    }

    /* renamed from: o */
    public C7532h m44669o(@AbstractC0248v int i) {
        return m44736c(this.f25204a.findViewById(i));
    }

    /* renamed from: a */
    public C7532h m44796a(@AbstractC0248v int i, View view) {
        return m44736c(view.findViewById(i));
    }

    /* renamed from: h */
    public C7532h m44691h(boolean z) {
        this.f25211h.f25110A = z;
        return this;
    }

    /* renamed from: d */
    public C7532h m44722d(View view) {
        return view == null ? this : m44778a(view, true);
    }

    /* renamed from: a */
    public C7532h m44778a(View view, boolean z) {
        if (view == null) {
            return this;
        }
        if (this.f25221r == 0) {
            this.f25221r = 1;
        }
        C7518b bVar = this.f25211h;
        bVar.f25141x = view;
        bVar.f25132o = z;
        return this;
    }

    /* renamed from: p */
    public C7532h m44667p(@AbstractC0248v int i) {
        return m44794a(i, true);
    }

    /* renamed from: a */
    public C7532h m44794a(@AbstractC0248v int i, boolean z) {
        Fragment fragment = this.f25205b;
        if (fragment != null && fragment.getView() != null) {
            return m44778a(this.f25205b.getView().findViewById(i), z);
        }
        android.app.Fragment fragment2 = this.f25206c;
        if (fragment2 == null || fragment2.getView() == null) {
            return m44778a(this.f25204a.findViewById(i), z);
        }
        return m44778a(this.f25206c.getView().findViewById(i), z);
    }

    /* renamed from: b */
    public C7532h m44760b(@AbstractC0248v int i, View view) {
        return m44778a(view.findViewById(i), true);
    }

    /* renamed from: a */
    public C7532h m44795a(@AbstractC0248v int i, View view, boolean z) {
        return m44778a(view.findViewById(i), z);
    }

    /* renamed from: q */
    public C7532h m44665q(@AbstractC0248v int i) {
        Fragment fragment = this.f25205b;
        if (fragment != null && fragment.getView() != null) {
            return m44713e(this.f25205b.getView().findViewById(i));
        }
        android.app.Fragment fragment2 = this.f25206c;
        if (fragment2 == null || fragment2.getView() == null) {
            return m44713e(this.f25204a.findViewById(i));
        }
        return m44713e(this.f25206c.getView().findViewById(i));
    }

    /* renamed from: c */
    public C7532h m44738c(@AbstractC0248v int i, View view) {
        return m44713e(view.findViewById(i));
    }

    /* renamed from: e */
    public C7532h m44713e(View view) {
        if (view == null) {
            return this;
        }
        if (this.f25221r == 0) {
            this.f25221r = 2;
        }
        this.f25211h.f25141x = view;
        return this;
    }

    /* renamed from: i */
    public C7532h m44686i(boolean z) {
        this.f25211h.f25132o = z;
        return this;
    }

    /* renamed from: e */
    public C7532h m44718e() {
        this.f25211h = new C7518b();
        this.f25221r = 0;
        return this;
    }

    /* renamed from: h */
    public C7532h m44692h(String str) {
        if (!m44683j(str)) {
            this.f25219p.put(str, this.f25211h.clone());
            return this;
        }
        throw new IllegalArgumentException("tag不能为空");
    }

    /* renamed from: i */
    public C7532h m44687i(String str) {
        if (!m44683j(str)) {
            C7518b bVar = this.f25219p.get(str);
            if (bVar != null) {
                this.f25211h = bVar.clone();
            }
            return this;
        }
        throw new IllegalArgumentException("tag不能为空");
    }

    /* renamed from: j */
    public C7532h m44682j(boolean z) {
        return m44729c(z, this.f25211h.f25112C);
    }

    /* renamed from: c */
    public C7532h m44729c(boolean z, int i) {
        C7518b bVar = this.f25211h;
        bVar.f25111B = z;
        bVar.f25112C = i;
        this.f25225v = z;
        return this;
    }

    /* renamed from: r */
    public C7532h m44663r(int i) {
        this.f25211h.f25112C = i;
        return this;
    }

    /* renamed from: a */
    public C7532h m44774a(@AbstractC0209ag AbstractC7542n nVar) {
        if (this.f25211h.f25116G == null) {
            this.f25211h.f25116G = nVar;
        }
        return this;
    }

    /* renamed from: a */
    public C7532h m44773a(AbstractC7543o oVar) {
        if (oVar != null) {
            if (this.f25211h.f25117H == null) {
                this.f25211h.f25117H = oVar;
                C7537k.m44646a().addOnNavigationBarListener(this.f25211h.f25117H);
            }
        } else if (this.f25211h.f25117H != null) {
            C7537k.m44646a().removeOnNavigationBarListener(this.f25211h.f25117H);
            this.f25211h.f25117H = null;
        }
        return this;
    }

    /* renamed from: k */
    public C7532h m44679k(boolean z) {
        this.f25211h.f25113D = z;
        return this;
    }

    /* renamed from: l */
    public C7532h m44676l(boolean z) {
        this.f25211h.f25114E = z;
        return this;
    }

    /* renamed from: m */
    public C7532h m44673m(boolean z) {
        if (C7541m.m44625h()) {
            C7518b bVar = this.f25211h;
            bVar.f25115F = z;
            bVar.f25114E = z;
        }
        return this;
    }

    /* renamed from: f */
    public void m44709f() {
        m44664r();
        m44662s();
        m44807C();
        m44804F();
        m44806D();
        this.f25224u = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m44701g() {
        C7532h a;
        m44805E();
        if (this.f25217n && (a = m44793a(this.f25204a)) != null) {
            a.f25211h.f25111B = a.f25225v;
        }
        this.f25224u = false;
    }

    /* renamed from: r */
    private void m44664r() {
        C7532h a;
        C7532h a2;
        m44653x();
        if (Build.VERSION.SDK_INT >= 19) {
            this.f25212i = new C7517a(this.f25204a);
            if (this.f25216m && (a2 = m44793a(this.f25204a)) != null) {
                a2.f25211h = this.f25211h;
            }
            if (this.f25217n && (a = m44793a(this.f25204a)) != null && a.f25225v) {
                a.f25211h.f25111B = false;
            }
        }
    }

    /* renamed from: s */
    private void m44662s() {
        if (Build.VERSION.SDK_INT >= 19) {
            int i = 256;
            if (Build.VERSION.SDK_INT < 21 || C7541m.m44625h()) {
                m44658u();
            } else {
                m44660t();
                i = m44655v(m44657u(m44661s(256)));
            }
            int t = m44659t(i);
            m44652y();
            this.f25209f.setSystemUiVisibility(t);
        }
        if (C7541m.m44631b()) {
            m44776a(this.f25208e, "EXTRA_FLAG_STATUS_BAR_DARK_MODE", this.f25211h.f25126i);
            if (this.f25211h.f25113D) {
                m44776a(this.f25208e, "EXTRA_FLAG_NAVIGATION_BAR_DARK_MODE", this.f25211h.f25127j);
            }
        }
        if (C7541m.m44623j()) {
            if (this.f25211h.f25143z != 0) {
                C7531g.m44817a(this.f25204a, this.f25211h.f25143z);
            } else {
                C7531g.m44816a(this.f25204a, this.f25211h.f25126i);
            }
        }
        if (this.f25211h.f25117H != null) {
            C7537k.m44646a().m44645a(this.f25204a.getApplication());
        }
    }

    /* renamed from: t */
    private void m44660t() {
        if (Build.VERSION.SDK_INT >= 28 && !this.f25223t) {
            WindowManager.LayoutParams attributes = this.f25208e.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            this.f25208e.setAttributes(attributes);
            this.f25223t = true;
        }
    }

    @AbstractC0213ak(m72228b = 21)
    /* renamed from: s */
    private int m44661s(int i) {
        if (!this.f25222s) {
            this.f25211h.f25120c = this.f25208e.getNavigationBarColor();
            this.f25222s = true;
        }
        int i2 = i | 1024;
        if (this.f25211h.f25123f && this.f25211h.f25113D) {
            i2 |= 512;
        }
        this.f25208e.clearFlags(67108864);
        if (this.f25212i.m44856d()) {
            this.f25208e.clearFlags(134217728);
        }
        this.f25208e.addFlags(Integer.MIN_VALUE);
        if (this.f25211h.f25132o) {
            this.f25208e.setStatusBarColor(ColorUtils.blendARGB(this.f25211h.f25118a, this.f25211h.f25133p, this.f25211h.f25121d));
        } else {
            this.f25208e.setStatusBarColor(ColorUtils.blendARGB(this.f25211h.f25118a, 0, this.f25211h.f25121d));
        }
        if (this.f25211h.f25113D) {
            this.f25208e.setNavigationBarColor(ColorUtils.blendARGB(this.f25211h.f25119b, this.f25211h.f25134q, this.f25211h.f25122e));
        } else {
            this.f25208e.setNavigationBarColor(this.f25211h.f25120c);
        }
        return i2;
    }

    /* renamed from: u */
    private void m44658u() {
        this.f25208e.addFlags(67108864);
        m44656v();
        if (this.f25212i.m44856d() || C7541m.m44625h()) {
            if (!this.f25211h.f25113D || !this.f25211h.f25114E) {
                this.f25208e.clearFlags(134217728);
            } else {
                this.f25208e.addFlags(134217728);
            }
            if (this.f25213j == 0) {
                this.f25213j = this.f25212i.m44855e();
            }
            if (this.f25214k == 0) {
                this.f25214k = this.f25212i.m44854f();
            }
            m44654w();
        }
    }

    /* renamed from: v */
    private void m44656v() {
        View findViewById = this.f25209f.findViewById(C7526d.f25166a);
        if (findViewById == null) {
            findViewById = new View(this.f25204a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f25212i.m44861b());
            layoutParams.gravity = 48;
            findViewById.setLayoutParams(layoutParams);
            findViewById.setVisibility(0);
            findViewById.setId(C7526d.f25166a);
            this.f25209f.addView(findViewById);
        }
        if (this.f25211h.f25132o) {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(this.f25211h.f25118a, this.f25211h.f25133p, this.f25211h.f25121d));
        } else {
            findViewById.setBackgroundColor(ColorUtils.blendARGB(this.f25211h.f25118a, 0, this.f25211h.f25121d));
        }
    }

    /* renamed from: w */
    private void m44654w() {
        FrameLayout.LayoutParams layoutParams;
        View findViewById = this.f25209f.findViewById(C7526d.f25167b);
        if (findViewById == null) {
            findViewById = new View(this.f25204a);
            findViewById.setId(C7526d.f25167b);
            this.f25209f.addView(findViewById);
        }
        if (this.f25212i.m44865a()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f25212i.m44855e());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f25212i.m44854f(), -1);
            layoutParams.gravity = GravityCompat.END;
        }
        findViewById.setLayoutParams(layoutParams);
        findViewById.setBackgroundColor(ColorUtils.blendARGB(this.f25211h.f25119b, this.f25211h.f25134q, this.f25211h.f25122e));
        if (!this.f25211h.f25113D || !this.f25211h.f25114E || this.f25211h.f25124g) {
            findViewById.setVisibility(8);
        } else {
            findViewById.setVisibility(0);
        }
    }

    /* renamed from: x */
    private void m44653x() {
        boolean z = true;
        if (this.f25211h.f25128k && this.f25211h.f25118a != 0) {
            m44719d(this.f25211h.f25118a > -4539718, this.f25211h.f25130m);
        }
        if (this.f25211h.f25129l && this.f25211h.f25119b != 0) {
            if (this.f25211h.f25119b <= -4539718) {
                z = false;
            }
            m44710e(z, this.f25211h.f25131n);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gyf.immersionbar.h$2 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C75342 {

        /* renamed from: a */
        static final /* synthetic */ int[] f25233a = new int[BarHide.values().length];

        static {
            try {
                f25233a[BarHide.FLAG_HIDE_BAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25233a[BarHide.FLAG_HIDE_STATUS_BAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25233a[BarHide.FLAG_HIDE_NAVIGATION_BAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25233a[BarHide.FLAG_SHOW_BAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: t */
    private int m44659t(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            int i2 = C75342.f25233a[this.f25211h.f25125h.ordinal()];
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

    /* renamed from: y */
    private void m44652y() {
        if (Build.VERSION.SDK_INT < 21 || C7541m.m44625h()) {
            m44809A();
            if (!this.f25216m && C7541m.m44625h()) {
                m44808B();
                return;
            }
            return;
        }
        m44651z();
    }

    /* renamed from: z */
    private void m44651z() {
        if (!m44704f(this.f25209f.findViewById(16908290))) {
            int b = (!this.f25211h.f25140w || this.f25221r != 4) ? 0 : this.f25212i.m44861b();
            if (this.f25211h.f25110A) {
                b = this.f25212i.m44861b() + this.f25212i.m44858c();
            }
            m44797a(0, b, 0, 0);
        } else if (this.f25211h.f25110A) {
            m44797a(0, this.f25212i.m44858c(), 0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m44809A() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.f25209f
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r0 = r0.findViewById(r1)
            boolean r0 = m44704f(r0)
            r1 = 0
            if (r0 == 0) goto L20
            com.gyf.immersionbar.b r0 = r5.f25211h
            boolean r0 = r0.f25110A
            if (r0 == 0) goto L1f
            com.gyf.immersionbar.a r0 = r5.f25212i
            int r0 = r0.m44858c()
            r5.m44797a(r1, r0, r1, r1)
        L1f:
            return
        L20:
            com.gyf.immersionbar.b r0 = r5.f25211h
            boolean r0 = r0.f25140w
            if (r0 == 0) goto L32
            int r0 = r5.f25221r
            r2 = 4
            if (r0 != r2) goto L32
            com.gyf.immersionbar.a r0 = r5.f25212i
            int r0 = r0.m44861b()
            goto L33
        L32:
            r0 = 0
        L33:
            com.gyf.immersionbar.b r2 = r5.f25211h
            boolean r2 = r2.f25110A
            if (r2 == 0) goto L46
            com.gyf.immersionbar.a r0 = r5.f25212i
            int r0 = r0.m44861b()
            com.gyf.immersionbar.a r2 = r5.f25212i
            int r2 = r2.m44858c()
            int r0 = r0 + r2
        L46:
            com.gyf.immersionbar.a r2 = r5.f25212i
            boolean r2 = r2.m44856d()
            if (r2 == 0) goto L9a
            com.gyf.immersionbar.b r2 = r5.f25211h
            boolean r2 = r2.f25113D
            if (r2 == 0) goto L9a
            com.gyf.immersionbar.b r2 = r5.f25211h
            boolean r2 = r2.f25114E
            if (r2 == 0) goto L9a
            com.gyf.immersionbar.b r2 = r5.f25211h
            boolean r2 = r2.f25123f
            if (r2 != 0) goto L78
            com.gyf.immersionbar.a r2 = r5.f25212i
            boolean r2 = r2.m44865a()
            if (r2 == 0) goto L71
            com.gyf.immersionbar.a r2 = r5.f25212i
            int r2 = r2.m44855e()
            r3 = r2
            r2 = 0
            goto L7a
        L71:
            com.gyf.immersionbar.a r2 = r5.f25212i
            int r2 = r2.m44854f()
            goto L79
        L78:
            r2 = 0
        L79:
            r3 = 0
        L7a:
            com.gyf.immersionbar.b r4 = r5.f25211h
            boolean r4 = r4.f25124g
            if (r4 == 0) goto L8b
            com.gyf.immersionbar.a r4 = r5.f25212i
            boolean r4 = r4.m44865a()
            if (r4 == 0) goto L89
            goto L9b
        L89:
            r2 = 0
            goto L9c
        L8b:
            com.gyf.immersionbar.a r4 = r5.f25212i
            boolean r4 = r4.m44865a()
            if (r4 != 0) goto L9c
            com.gyf.immersionbar.a r2 = r5.f25212i
            int r2 = r2.m44854f()
            goto L9c
        L9a:
            r2 = 0
        L9b:
            r3 = 0
        L9c:
            r5.m44797a(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gyf.immersionbar.C7532h.m44809A():void");
    }

    /* renamed from: B */
    private void m44808B() {
        View findViewById = this.f25209f.findViewById(C7526d.f25167b);
        if (!this.f25211h.f25113D || !this.f25211h.f25114E) {
            C7527e.m44827a().m44824b(this);
            findViewById.setVisibility(8);
        } else if (findViewById != null) {
            C7527e.m44827a().m44825a(this);
            C7527e.m44827a().m44826a(this.f25204a.getApplication());
        }
    }

    @Override // com.gyf.immersionbar.AbstractC7543o
    /* renamed from: n */
    public void mo44618n(boolean z) {
        View findViewById = this.f25209f.findViewById(C7526d.f25167b);
        if (findViewById != null) {
            this.f25212i = new C7517a(this.f25204a);
            int paddingBottom = this.f25210g.getPaddingBottom();
            int paddingRight = this.f25210g.getPaddingRight();
            if (!z) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                if (!m44704f(this.f25209f.findViewById(16908290))) {
                    if (this.f25213j == 0) {
                        this.f25213j = this.f25212i.m44855e();
                    }
                    if (this.f25214k == 0) {
                        this.f25214k = this.f25212i.m44854f();
                    }
                    if (!this.f25211h.f25124g) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById.getLayoutParams();
                        if (this.f25212i.m44865a()) {
                            layoutParams.gravity = 80;
                            layoutParams.height = this.f25213j;
                            paddingBottom = !this.f25211h.f25123f ? this.f25213j : 0;
                            paddingRight = 0;
                        } else {
                            layoutParams.gravity = GravityCompat.END;
                            layoutParams.width = this.f25214k;
                            paddingRight = !this.f25211h.f25123f ? this.f25214k : 0;
                            paddingBottom = 0;
                        }
                        findViewById.setLayoutParams(layoutParams);
                    }
                    m44797a(0, this.f25210g.getPaddingTop(), paddingRight, paddingBottom);
                }
            }
            paddingBottom = 0;
            paddingRight = 0;
            m44797a(0, this.f25210g.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    /* renamed from: u */
    private int m44657u(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.f25211h.f25126i) ? i : i | 8192;
    }

    /* renamed from: v */
    private int m44655v(int i) {
        return (Build.VERSION.SDK_INT < 26 || !this.f25211h.f25127j) ? i : i | 16;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: a */
    private void m44776a(Window window, String str, boolean z) {
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls2.getField(str).getInt(cls2);
                Method method = cls.getMethod("setExtraFlags", Integer.TYPE, Integer.TYPE);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: C */
    private void m44807C() {
        if (Build.VERSION.SDK_INT >= 19 && !this.f25220q) {
            int i = this.f25221r;
            if (i == 1) {
                m44790a(this.f25204a, this.f25211h.f25141x);
                this.f25220q = true;
            } else if (i == 2) {
                m44757b(this.f25204a, this.f25211h.f25141x);
                this.f25220q = true;
            } else if (i == 3) {
                m44791a(this.f25204a, this.f25211h.f25142y);
                this.f25220q = true;
            }
        }
    }

    /* renamed from: D */
    private void m44806D() {
        if (this.f25211h.f25135r.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.f25211h.f25135r.entrySet()) {
                View key = entry.getKey();
                Integer valueOf = Integer.valueOf(this.f25211h.f25118a);
                Integer valueOf2 = Integer.valueOf(this.f25211h.f25133p);
                for (Map.Entry<Integer, Integer> entry2 : entry.getValue().entrySet()) {
                    valueOf = entry2.getKey();
                    valueOf2 = entry2.getValue();
                }
                if (key != null) {
                    if (Math.abs(this.f25211h.f25136s - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.f25211h.f25121d));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(valueOf.intValue(), valueOf2.intValue(), this.f25211h.f25136s));
                    }
                }
            }
        }
    }

    /* renamed from: E */
    private void m44805E() {
        if (this.f25204a != null) {
            ViewTreeObserver$OnGlobalLayoutListenerC7530f fVar = this.f25218o;
            if (fVar != null) {
                fVar.m44820b();
                this.f25218o = null;
            }
            C7527e.m44827a().m44824b(this);
            C7537k.m44646a().removeOnNavigationBarListener(this.f25211h.f25117H);
        }
    }

    /* renamed from: F */
    private void m44804F() {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        if (this.f25216m) {
            C7532h a = m44793a(this.f25204a);
            if (a == null) {
                return;
            }
            if (a.f25211h.f25111B) {
                if (a.f25218o == null) {
                    a.f25218o = new ViewTreeObserver$OnGlobalLayoutListenerC7530f(a, a.f25204a, a.f25208e);
                }
                a.f25218o.m44821a(a.f25211h.f25112C);
                return;
            }
            ViewTreeObserver$OnGlobalLayoutListenerC7530f fVar = a.f25218o;
            if (fVar != null) {
                fVar.m44822a();
            }
        } else if (this.f25211h.f25111B) {
            if (this.f25218o == null) {
                this.f25218o = new ViewTreeObserver$OnGlobalLayoutListenerC7530f(this, this.f25204a, this.f25208e);
            }
            this.f25218o.m44821a(this.f25211h.f25112C);
        } else {
            ViewTreeObserver$OnGlobalLayoutListenerC7530f fVar2 = this.f25218o;
            if (fVar2 != null) {
                fVar2.m44822a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m44695h() {
        return this.f25216m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public boolean m44690i() {
        return this.f25224u;
    }

    /* renamed from: j */
    public C7518b m44685j() {
        return this.f25211h;
    }

    /* renamed from: a */
    private void m44797a(int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = this.f25210g;
        if (viewGroup != null) {
            viewGroup.setPadding(i, i2, i3, i4);
        }
        this.f25226w = i;
        this.f25227x = i2;
        this.f25228y = i3;
        this.f25229z = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m44681k() {
        return this.f25226w;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public int m44678l() {
        return this.f25227x;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public int m44675m() {
        return this.f25228y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public int m44672n() {
        return this.f25229z;
    }

    /* renamed from: o */
    public static boolean m44670o() {
        return C7541m.m44631b() || C7541m.m44623j() || Build.VERSION.SDK_INT >= 23;
    }

    /* renamed from: p */
    public static boolean m44668p() {
        return C7541m.m44631b() || Build.VERSION.SDK_INT >= 26;
    }

    /* renamed from: a */
    public static void m44790a(final Activity activity, View... viewArr) {
        for (final View view : viewArr) {
            if (activity != null && view != null) {
                if (Build.VERSION.SDK_INT >= 19) {
                    final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-1, -2);
                    }
                    if (layoutParams.height == -2 || layoutParams.height == -1) {
                        view.post(new Runnable() { // from class: com.gyf.immersionbar.h.1
                            @Override // java.lang.Runnable
                            public void run() {
                                layoutParams.height = view.getHeight() + C7532h.m44699g(activity);
                                View view2 = view;
                                view2.setPadding(view2.getPaddingLeft(), view.getPaddingTop() + C7532h.m44699g(activity), view.getPaddingRight(), view.getPaddingBottom());
                                view.setLayoutParams(layoutParams);
                            }
                        });
                    } else {
                        layoutParams.height += m44699g(activity);
                        view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + m44699g(activity), view.getPaddingRight(), view.getPaddingBottom());
                        view.setLayoutParams(layoutParams);
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m44784a(Fragment fragment, View... viewArr) {
        m44790a(fragment.getActivity(), viewArr);
    }

    /* renamed from: a */
    public static void m44787a(android.app.Fragment fragment, View... viewArr) {
        m44790a(fragment.getActivity(), viewArr);
    }

    /* renamed from: b */
    public static void m44757b(Activity activity, View... viewArr) {
        for (View view : viewArr) {
            if (activity != null && view != null) {
                if (Build.VERSION.SDK_INT >= 19) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + m44699g(activity), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    view.setLayoutParams(marginLayoutParams);
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m44755b(Fragment fragment, View... viewArr) {
        m44757b(fragment.getActivity(), viewArr);
    }

    /* renamed from: b */
    public static void m44756b(android.app.Fragment fragment, View... viewArr) {
        m44757b(fragment.getActivity(), viewArr);
    }

    /* renamed from: a */
    public static void m44791a(Activity activity, View view) {
        if (activity != null && view != null && Build.VERSION.SDK_INT >= 19) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, 0);
            }
            layoutParams.height = m44699g(activity);
            view.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: b */
    public static void m44759b(Activity activity) {
        if (activity != null) {
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof ViewGroup) && !(childAt instanceof DrawerLayout)) {
                    childAt.setFitsSystemWindows(true);
                    ((ViewGroup) childAt).setClipToPadding(true);
                }
            }
        }
    }

    /* renamed from: f */
    public static boolean m44704f(View view) {
        if (view == null) {
            return false;
        }
        if (view.getFitsSystemWindows()) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (((childAt instanceof DrawerLayout) && m44704f(childAt)) || childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    @TargetApi(14)
    /* renamed from: c */
    public static boolean m44737c(@AbstractC0208af Activity activity) {
        return new C7517a(activity).m44856d();
    }

    @TargetApi(14)
    /* renamed from: d */
    public static int m44723d(@AbstractC0208af Activity activity) {
        return new C7517a(activity).m44855e();
    }

    @TargetApi(14)
    /* renamed from: e */
    public static int m44714e(@AbstractC0208af Activity activity) {
        return new C7517a(activity).m44854f();
    }

    @TargetApi(14)
    /* renamed from: f */
    public static boolean m44705f(@AbstractC0208af Activity activity) {
        return new C7517a(activity).m44865a();
    }

    @TargetApi(14)
    /* renamed from: g */
    public static int m44699g(@AbstractC0208af Activity activity) {
        return new C7517a(activity).m44861b();
    }

    @TargetApi(14)
    /* renamed from: h */
    public static int m44693h(@AbstractC0208af Activity activity) {
        return new C7517a(activity).m44858c();
    }

    /* renamed from: i */
    public static boolean m44688i(@AbstractC0208af Activity activity) {
        return new C7517a(activity).m44853g();
    }

    /* renamed from: g */
    public static boolean m44698g(@AbstractC0208af View view) {
        return C7540l.m44641a(view);
    }

    /* renamed from: a */
    public static void m44777a(@AbstractC0208af Window window) {
        window.setFlags(1024, 1024);
    }

    /* renamed from: b */
    public static void m44751b(@AbstractC0208af Window window) {
        window.clearFlags(1024);
    }

    /* renamed from: G */
    private static C7544p m44803G() {
        return C7544p.m44617a();
    }

    /* renamed from: j */
    private static boolean m44683j(String str) {
        return str == null || str.trim().length() == 0;
    }
}
