package com.applandeo.materialcalendarview.p097c;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import com.applandeo.materialcalendarview.C3232R;
import com.applandeo.materialcalendarview.C3277q;
import com.applandeo.materialcalendarview.p096b.AbstractC3252h;
import com.applandeo.materialcalendarview.p096b.AbstractC3253i;
import com.applandeo.materialcalendarview.p096b.AbstractC3254j;
import com.applandeo.materialcalendarview.p096b.AbstractC3255k;
import com.p042a.p043a.C2375o;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* renamed from: com.applandeo.materialcalendarview.c.b */
/* loaded from: classes2.dex */
public class C3258b {

    /* renamed from: C */
    private Context f9737C;

    /* renamed from: a */
    private int f9738a;

    /* renamed from: b */
    private int f9739b;

    /* renamed from: c */
    private int f9740c;

    /* renamed from: d */
    private int f9741d;

    /* renamed from: e */
    private int f9742e;

    /* renamed from: f */
    private int f9743f;

    /* renamed from: g */
    private int f9744g;

    /* renamed from: h */
    private int f9745h;

    /* renamed from: i */
    private int f9746i;

    /* renamed from: j */
    private int f9747j;

    /* renamed from: k */
    private int f9748k;

    /* renamed from: l */
    private int f9749l;

    /* renamed from: m */
    private int f9750m;

    /* renamed from: n */
    private int f9751n;

    /* renamed from: o */
    private Drawable f9752o;

    /* renamed from: p */
    private Drawable f9753p;

    /* renamed from: s */
    private Calendar f9756s;

    /* renamed from: t */
    private Calendar f9757t;

    /* renamed from: u */
    private Calendar f9758u;

    /* renamed from: v */
    private AbstractC3253i f9759v;

    /* renamed from: w */
    private AbstractC3254j f9760w;

    /* renamed from: x */
    private AbstractC3255k f9761x;

    /* renamed from: y */
    private AbstractC3252h f9762y;

    /* renamed from: z */
    private AbstractC3252h f9763z;

    /* renamed from: q */
    private Calendar f9754q = C3260d.m61148a();

    /* renamed from: r */
    private Calendar f9755r = C3260d.m61148a();

    /* renamed from: A */
    private List<C3277q> f9735A = new ArrayList();

    /* renamed from: B */
    private List<Calendar> f9736B = new ArrayList();

    public C3258b(Context context) {
        this.f9737C = context;
    }

    /* renamed from: a */
    public int m61197a() {
        return this.f9738a;
    }

    /* renamed from: a */
    public void m61196a(int i) {
        this.f9738a = i;
    }

    /* renamed from: b */
    public Calendar m61192b() {
        return this.f9756s;
    }

    /* renamed from: a */
    public void m61194a(Calendar calendar) {
        this.f9756s = calendar;
    }

    /* renamed from: c */
    public AbstractC3254j m61187c() {
        return this.f9760w;
    }

    public void setOnSelectDateListener(AbstractC3254j jVar) {
        this.f9760w = jVar;
    }

    /* renamed from: d */
    public int m61184d() {
        int i = this.f9739b;
        return i <= 0 ? i : ContextCompat.getColor(this.f9737C, i);
    }

    /* renamed from: b */
    public void m61191b(int i) {
        this.f9739b = i;
    }

    /* renamed from: e */
    public int m61181e() {
        int i = this.f9740c;
        return i <= 0 ? i : ContextCompat.getColor(this.f9737C, i);
    }

    /* renamed from: c */
    public void m61186c(int i) {
        this.f9740c = i;
    }

    /* renamed from: f */
    public Drawable m61179f() {
        return this.f9752o;
    }

    /* renamed from: a */
    public void m61195a(Drawable drawable) {
        this.f9752o = drawable;
    }

    /* renamed from: g */
    public Drawable m61177g() {
        return this.f9753p;
    }

    /* renamed from: b */
    public void m61190b(Drawable drawable) {
        this.f9753p = drawable;
    }

    /* renamed from: h */
    public int m61175h() {
        int i = this.f9741d;
        return i == 0 ? ContextCompat.getColor(this.f9737C, C3232R.color.defaultColor) : i;
    }

    /* renamed from: d */
    public void m61183d(int i) {
        this.f9741d = i;
    }

    /* renamed from: i */
    public int m61173i() {
        int i = this.f9742e;
        return i == 0 ? ContextCompat.getColor(this.f9737C, C3232R.color.defaultColor) : i;
    }

    /* renamed from: e */
    public void m61180e(int i) {
        this.f9742e = i;
    }

    /* renamed from: j */
    public int m61171j() {
        return this.f9743f;
    }

    /* renamed from: f */
    public void m61178f(int i) {
        this.f9743f = i;
    }

    /* renamed from: k */
    public Calendar m61169k() {
        return this.f9757t;
    }

    /* renamed from: b */
    public void m61189b(Calendar calendar) {
        this.f9757t = calendar;
    }

    /* renamed from: l */
    public Calendar m61167l() {
        return this.f9758u;
    }

    /* renamed from: c */
    public void m61185c(Calendar calendar) {
        this.f9758u = calendar;
    }

    /* renamed from: m */
    public AbstractC3255k m61165m() {
        return this.f9761x;
    }

    public void setOnSelectionAbilityListener(AbstractC3255k kVar) {
        this.f9761x = kVar;
    }

    /* renamed from: n */
    public int m61163n() {
        return this.f9744g;
    }

    /* renamed from: g */
    public void m61176g(int i) {
        this.f9744g = i;
    }

    /* renamed from: o */
    public AbstractC3252h m61161o() {
        return this.f9762y;
    }

    public void setOnPreviousPageChangeListener(AbstractC3252h hVar) {
        this.f9762y = hVar;
    }

    /* renamed from: p */
    public AbstractC3252h m61160p() {
        return this.f9763z;
    }

    public void setOnForwardPageChangeListener(AbstractC3252h hVar) {
        this.f9763z = hVar;
    }

    /* renamed from: q */
    public Calendar m61159q() {
        return this.f9754q;
    }

    /* renamed from: r */
    public Calendar m61158r() {
        return this.f9755r;
    }

    /* renamed from: s */
    public AbstractC3253i m61157s() {
        return this.f9759v;
    }

    public void setOnDayClickListener(AbstractC3253i iVar) {
        this.f9759v = iVar;
    }

    /* renamed from: t */
    public List<C3277q> m61156t() {
        return this.f9735A;
    }

    /* renamed from: a */
    public void m61193a(List<C3277q> list) {
        this.f9735A = list;
    }

    /* renamed from: u */
    public List<Calendar> m61155u() {
        return this.f9736B;
    }

    /* renamed from: b */
    public void m61188b(List<Calendar> list) {
        this.f9736B = C2375o.m67874a((Iterable) list).m67854b(C3259c.m61149a()).m67822j();
    }

    /* renamed from: v */
    public int m61154v() {
        int i = this.f9745h;
        return i == 0 ? ContextCompat.getColor(this.f9737C, C3232R.color.nextMonthDayColor) : i;
    }

    /* renamed from: h */
    public void m61174h(int i) {
        this.f9745h = i;
    }

    /* renamed from: w */
    public int m61153w() {
        return this.f9746i;
    }

    /* renamed from: i */
    public void m61172i(int i) {
        this.f9746i = i;
    }

    /* renamed from: x */
    public int m61152x() {
        return this.f9747j;
    }

    /* renamed from: j */
    public void m61170j(int i) {
        this.f9747j = i;
    }

    /* renamed from: y */
    public int m61151y() {
        return this.f9748k;
    }

    /* renamed from: k */
    public void m61168k(int i) {
        this.f9748k = i;
    }

    /* renamed from: z */
    public int m61150z() {
        int i = this.f9749l;
        return i == 0 ? ContextCompat.getColor(this.f9737C, C3232R.color.currentMonthDayColor) : i;
    }

    /* renamed from: l */
    public void m61166l(int i) {
        this.f9749l = i;
    }

    /* renamed from: A */
    public int m61199A() {
        int i = this.f9750m;
        return i == 0 ? ContextCompat.getColor(this.f9737C, 17170443) : i;
    }

    /* renamed from: m */
    public void m61164m(int i) {
        this.f9750m = i;
    }

    /* renamed from: B */
    public int m61198B() {
        int i = this.f9751n;
        return i == 0 ? ContextCompat.getColor(this.f9737C, C3232R.color.nextMonthDayColor) : i;
    }

    /* renamed from: n */
    public void m61162n(int i) {
        this.f9751n = i;
    }
}
