package master.flame.danmaku.danmaku.model.android;

import android.graphics.Typeface;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import master.flame.danmaku.danmaku.model.AbstractC19870a;
import master.flame.danmaku.danmaku.model.AbstractC19892b;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.C19893c;
import master.flame.danmaku.danmaku.model.C19900j;
import master.flame.danmaku.danmaku.model.android.AbstractC19880b;
import master.flame.danmaku.p514a.C19803b;

/* loaded from: classes.dex */
public class DanmakuContext implements Cloneable {

    /* renamed from: A */
    private AbstractC19880b f60717A;

    /* renamed from: B */
    private boolean f60718B;

    /* renamed from: C */
    private boolean f60719C;

    /* renamed from: D */
    private AbstractC19903m.C19904a f60720D;

    /* renamed from: m */
    public AbstractC19870a f60733m;

    /* renamed from: w */
    private List<WeakReference<AbstractC19877a>> f60743w;

    /* renamed from: a */
    public Typeface f60721a = null;

    /* renamed from: b */
    public int f60722b = C19893c.f60849a;

    /* renamed from: c */
    public float f60723c = 1.0f;

    /* renamed from: d */
    public int f60724d = 0;

    /* renamed from: e */
    public boolean f60725e = true;

    /* renamed from: f */
    public boolean f60726f = true;

    /* renamed from: g */
    public boolean f60727g = true;

    /* renamed from: h */
    public boolean f60728h = true;

    /* renamed from: i */
    public boolean f60729i = true;

    /* renamed from: j */
    List<Integer> f60730j = new ArrayList();

    /* renamed from: k */
    public int f60731k = -1;

    /* renamed from: l */
    public float f60732l = 1.0f;

    /* renamed from: n */
    List<Integer> f60734n = new ArrayList();

    /* renamed from: o */
    List<Integer> f60735o = new ArrayList();

    /* renamed from: p */
    List<String> f60736p = new ArrayList();

    /* renamed from: x */
    private boolean f60744x = false;

    /* renamed from: y */
    private boolean f60745y = false;

    /* renamed from: z */
    private boolean f60746z = false;

    /* renamed from: q */
    public AbstractC19892b f60737q = new C19878a();

    /* renamed from: r */
    public C19900j f60738r = new C19900j();

    /* renamed from: s */
    public C19803b f60739s = new C19803b();

    /* renamed from: t */
    public C19883d f60740t = C19883d.m8981a();

    /* renamed from: u */
    public C19882c f60741u = C19882c.f60797g;

    /* renamed from: v */
    public byte f60742v = 0;

    /* renamed from: master.flame.danmaku.danmaku.model.android.DanmakuContext$a */
    /* loaded from: classes.dex */
    public interface AbstractC19877a {
        /* renamed from: a */
        boolean mo9022a(DanmakuContext danmakuContext, DanmakuConfigTag danmakuConfigTag, Object... objArr);
    }

    /* renamed from: a */
    public static DanmakuContext m9078a() {
        return new DanmakuContext();
    }

    /* loaded from: classes.dex */
    public enum DanmakuConfigTag {
        FT_DANMAKU_VISIBILITY,
        FB_DANMAKU_VISIBILITY,
        L2R_DANMAKU_VISIBILITY,
        R2L_DANMAKU_VISIBILIY,
        SPECIAL_DANMAKU_VISIBILITY,
        TYPEFACE,
        TRANSPARENCY,
        SCALE_TEXTSIZE,
        MAXIMUM_NUMS_IN_SCREEN,
        DANMAKU_STYLE,
        DANMAKU_BOLD,
        COLOR_VALUE_WHITE_LIST,
        USER_ID_BLACK_LIST,
        USER_HASH_BLACK_LIST,
        SCROLL_SPEED_FACTOR,
        BLOCK_GUEST_DANMAKU,
        DUPLICATE_MERGING_ENABLED,
        MAXIMUN_LINES,
        OVERLAPPING_ENABLE,
        ALIGN_BOTTOM,
        DANMAKU_MARGIN,
        DANMAKU_SYNC;

        public boolean isVisibilityRelatedTag() {
            return equals(FT_DANMAKU_VISIBILITY) || equals(FB_DANMAKU_VISIBILITY) || equals(L2R_DANMAKU_VISIBILITY) || equals(R2L_DANMAKU_VISIBILIY) || equals(SPECIAL_DANMAKU_VISIBILITY) || equals(COLOR_VALUE_WHITE_LIST) || equals(USER_ID_BLACK_LIST);
        }
    }

    /* renamed from: b */
    public AbstractC19903m.C19904a m9059b() {
        return this.f60720D;
    }

    /* renamed from: a */
    public void m9064a(AbstractC19903m.C19904a aVar) {
        this.f60720D = aVar;
    }

    /* renamed from: c */
    public AbstractC19892b m9050c() {
        return this.f60737q;
    }

    /* renamed from: a */
    public DanmakuContext m9074a(Typeface typeface) {
        if (this.f60721a != typeface) {
            this.f60721a = typeface;
            this.f60737q.mo8927c();
            this.f60737q.mo8928b((AbstractC19892b) typeface);
            m9068a(DanmakuConfigTag.TYPEFACE, new Object[0]);
        }
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m9077a(float f) {
        int i = (int) (C19893c.f60849a * f);
        if (i != this.f60722b) {
            this.f60722b = i;
            this.f60737q.mo8933a(i);
            m9068a(DanmakuConfigTag.TRANSPARENCY, Float.valueOf(f));
        }
        return this;
    }

    /* renamed from: b */
    public DanmakuContext m9058b(float f) {
        if (this.f60723c != f) {
            this.f60723c = f;
            this.f60737q.mo8927c();
            this.f60737q.mo8934a(f);
            this.f60738r.m8888d();
            this.f60738r.m8889c();
            m9068a(DanmakuConfigTag.SCALE_TEXTSIZE, Float.valueOf(f));
        }
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m9076a(int i) {
        if (this.f60724d != i) {
            this.f60724d = i;
            this.f60737q.mo8851b(i);
            this.f60738r.m8887e();
            this.f60738r.m8889c();
            m9068a(DanmakuConfigTag.DANMAKU_MARGIN, Integer.valueOf(i));
        }
        return this;
    }

    /* renamed from: b */
    public DanmakuContext m9057b(int i) {
        this.f60737q.mo8847c(i);
        return this;
    }

    /* renamed from: d */
    public boolean m9043d() {
        return this.f60725e;
    }

    /* renamed from: a */
    public DanmakuContext m9063a(boolean z) {
        m9062a(z, 5);
        m9073a(C19803b.f60491k, (String) this.f60730j);
        this.f60738r.m8887e();
        if (this.f60725e != z) {
            this.f60725e = z;
            m9068a(DanmakuConfigTag.FT_DANMAKU_VISIBILITY, Boolean.valueOf(z));
        }
        return this;
    }

    /* renamed from: a */
    private <T> void m9073a(String str, T t) {
        m9072a(str, t, true);
    }

    /* renamed from: a */
    private <T> void m9072a(String str, T t, boolean z) {
        this.f60739s.m9300a(str, z).mo9271a(t);
    }

    /* renamed from: a */
    private void m9062a(boolean z, int i) {
        if (z) {
            this.f60730j.remove(Integer.valueOf(i));
        } else if (!this.f60730j.contains(Integer.valueOf(i))) {
            this.f60730j.add(Integer.valueOf(i));
        }
    }

    /* renamed from: e */
    public boolean m9040e() {
        return this.f60726f;
    }

    /* renamed from: b */
    public DanmakuContext m9053b(boolean z) {
        m9062a(z, 4);
        m9073a(C19803b.f60491k, (String) this.f60730j);
        this.f60738r.m8887e();
        if (this.f60726f != z) {
            this.f60726f = z;
            m9068a(DanmakuConfigTag.FB_DANMAKU_VISIBILITY, Boolean.valueOf(z));
        }
        return this;
    }

    /* renamed from: f */
    public boolean m9038f() {
        return this.f60727g;
    }

    /* renamed from: c */
    public DanmakuContext m9046c(boolean z) {
        m9062a(z, 6);
        m9073a(C19803b.f60491k, (String) this.f60730j);
        this.f60738r.m8887e();
        if (this.f60727g != z) {
            this.f60727g = z;
            m9068a(DanmakuConfigTag.L2R_DANMAKU_VISIBILITY, Boolean.valueOf(z));
        }
        return this;
    }

    /* renamed from: g */
    public boolean m9036g() {
        return this.f60728h;
    }

    /* renamed from: d */
    public DanmakuContext m9042d(boolean z) {
        m9062a(z, 1);
        m9073a(C19803b.f60491k, (String) this.f60730j);
        this.f60738r.m8887e();
        if (this.f60728h != z) {
            this.f60728h = z;
            m9068a(DanmakuConfigTag.R2L_DANMAKU_VISIBILIY, Boolean.valueOf(z));
        }
        return this;
    }

    /* renamed from: h */
    public boolean m9034h() {
        return this.f60729i;
    }

    /* renamed from: e */
    public DanmakuContext m9039e(boolean z) {
        m9062a(z, 7);
        m9073a(C19803b.f60491k, (String) this.f60730j);
        this.f60738r.m8887e();
        if (this.f60729i != z) {
            this.f60729i = z;
            m9068a(DanmakuConfigTag.SPECIAL_DANMAKU_VISIBILITY, Boolean.valueOf(z));
        }
        return this;
    }

    /* renamed from: c */
    public DanmakuContext m9048c(int i) {
        this.f60731k = i;
        if (i == 0) {
            this.f60739s.m9291c(C19803b.f60492l);
            this.f60739s.m9291c(C19803b.f60493m);
            m9068a(DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN, Integer.valueOf(i));
            return this;
        } else if (i == -1) {
            this.f60739s.m9291c(C19803b.f60492l);
            this.f60739s.m9296b(C19803b.f60493m);
            m9068a(DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN, Integer.valueOf(i));
            return this;
        } else {
            m9073a(C19803b.f60492l, (String) Integer.valueOf(i));
            this.f60738r.m8887e();
            m9068a(DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN, Integer.valueOf(i));
            return this;
        }
    }

    /* renamed from: a */
    public DanmakuContext m9075a(int i, float... fArr) {
        this.f60737q.mo8856a(i, fArr);
        m9068a(DanmakuConfigTag.DANMAKU_STYLE, Integer.valueOf(i), fArr);
        return this;
    }

    /* renamed from: f */
    public DanmakuContext m9037f(boolean z) {
        this.f60737q.mo8929a(z);
        m9068a(DanmakuConfigTag.DANMAKU_BOLD, Boolean.valueOf(z));
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m9061a(Integer... numArr) {
        this.f60734n.clear();
        if (numArr == null || numArr.length == 0) {
            this.f60739s.m9291c(C19803b.f60494n);
        } else {
            Collections.addAll(this.f60734n, numArr);
            m9073a(C19803b.f60494n, (String) this.f60734n);
        }
        this.f60738r.m8887e();
        m9068a(DanmakuConfigTag.COLOR_VALUE_WHITE_LIST, this.f60734n);
        return this;
    }

    /* renamed from: i */
    public List<Integer> m9032i() {
        return this.f60734n;
    }

    /* renamed from: a */
    public DanmakuContext m9060a(String... strArr) {
        this.f60736p.clear();
        if (strArr == null || strArr.length == 0) {
            this.f60739s.m9291c(C19803b.f60496p);
        } else {
            Collections.addAll(this.f60736p, strArr);
            m9073a(C19803b.f60496p, (String) this.f60736p);
        }
        this.f60738r.m8887e();
        m9068a(DanmakuConfigTag.USER_HASH_BLACK_LIST, this.f60736p);
        return this;
    }

    /* renamed from: b */
    public DanmakuContext m9051b(String... strArr) {
        if (!(strArr == null || strArr.length == 0)) {
            for (String str : strArr) {
                this.f60736p.remove(str);
            }
            m9073a(C19803b.f60496p, (String) this.f60736p);
            this.f60738r.m8887e();
            m9068a(DanmakuConfigTag.USER_HASH_BLACK_LIST, this.f60736p);
        }
        return this;
    }

    /* renamed from: c */
    public DanmakuContext m9044c(String... strArr) {
        if (!(strArr == null || strArr.length == 0)) {
            Collections.addAll(this.f60736p, strArr);
            m9073a(C19803b.f60496p, (String) this.f60736p);
            this.f60738r.m8887e();
            m9068a(DanmakuConfigTag.USER_HASH_BLACK_LIST, this.f60736p);
        }
        return this;
    }

    /* renamed from: j */
    public List<String> m9030j() {
        return this.f60736p;
    }

    /* renamed from: b */
    public DanmakuContext m9052b(Integer... numArr) {
        this.f60735o.clear();
        if (numArr == null || numArr.length == 0) {
            this.f60739s.m9291c(C19803b.f60495o);
        } else {
            Collections.addAll(this.f60735o, numArr);
            m9073a(C19803b.f60495o, (String) this.f60735o);
        }
        this.f60738r.m8887e();
        m9068a(DanmakuConfigTag.USER_ID_BLACK_LIST, this.f60735o);
        return this;
    }

    /* renamed from: c */
    public DanmakuContext m9045c(Integer... numArr) {
        if (!(numArr == null || numArr.length == 0)) {
            for (Integer num : numArr) {
                this.f60735o.remove(num);
            }
            m9073a(C19803b.f60495o, (String) this.f60735o);
            this.f60738r.m8887e();
            m9068a(DanmakuConfigTag.USER_ID_BLACK_LIST, this.f60735o);
        }
        return this;
    }

    /* renamed from: d */
    public DanmakuContext m9041d(Integer... numArr) {
        if (!(numArr == null || numArr.length == 0)) {
            Collections.addAll(this.f60735o, numArr);
            m9073a(C19803b.f60495o, (String) this.f60735o);
            this.f60738r.m8887e();
            m9068a(DanmakuConfigTag.USER_ID_BLACK_LIST, this.f60735o);
        }
        return this;
    }

    /* renamed from: k */
    public List<Integer> m9029k() {
        return this.f60735o;
    }

    /* renamed from: g */
    public DanmakuContext m9035g(boolean z) {
        if (this.f60744x != z) {
            this.f60744x = z;
            if (z) {
                m9073a(C19803b.f60497q, (String) Boolean.valueOf(z));
            } else {
                this.f60739s.m9291c(C19803b.f60497q);
            }
            this.f60738r.m8887e();
            m9068a(DanmakuConfigTag.BLOCK_GUEST_DANMAKU, Boolean.valueOf(z));
        }
        return this;
    }

    /* renamed from: c */
    public DanmakuContext m9049c(float f) {
        if (this.f60732l != f) {
            this.f60732l = f;
            this.f60740t.m8980a(f);
            this.f60738r.m8888d();
            this.f60738r.m8889c();
            m9068a(DanmakuConfigTag.SCROLL_SPEED_FACTOR, Float.valueOf(f));
        }
        return this;
    }

    /* renamed from: h */
    public DanmakuContext m9033h(boolean z) {
        if (this.f60745y != z) {
            this.f60745y = z;
            this.f60738r.m8887e();
            m9068a(DanmakuConfigTag.DUPLICATE_MERGING_ENABLED, Boolean.valueOf(z));
        }
        return this;
    }

    /* renamed from: l */
    public boolean m9028l() {
        return this.f60745y;
    }

    /* renamed from: i */
    public DanmakuContext m9031i(boolean z) {
        if (this.f60746z != z) {
            this.f60746z = z;
            m9068a(DanmakuConfigTag.ALIGN_BOTTOM, Boolean.valueOf(z));
            this.f60738r.m8889c();
        }
        return this;
    }

    /* renamed from: m */
    public boolean m9027m() {
        return this.f60746z;
    }

    /* renamed from: a */
    public DanmakuContext m9071a(Map<Integer, Integer> map) {
        this.f60718B = map != null;
        if (map == null) {
            this.f60739s.m9290c(C19803b.f60499s, false);
        } else {
            m9072a(C19803b.f60499s, map, false);
        }
        this.f60738r.m8887e();
        m9068a(DanmakuConfigTag.MAXIMUN_LINES, map);
        return this;
    }

    @Deprecated
    /* renamed from: b */
    public DanmakuContext m9056b(Map<Integer, Boolean> map) {
        return m9047c(map);
    }

    /* renamed from: c */
    public DanmakuContext m9047c(Map<Integer, Boolean> map) {
        this.f60719C = map != null;
        if (map == null) {
            this.f60739s.m9290c(C19803b.f60500t, false);
        } else {
            m9072a(C19803b.f60500t, map, false);
        }
        this.f60738r.m8887e();
        m9068a(DanmakuConfigTag.OVERLAPPING_ENABLE, map);
        return this;
    }

    /* renamed from: n */
    public boolean m9026n() {
        return this.f60718B;
    }

    /* renamed from: o */
    public boolean m9025o() {
        return this.f60719C;
    }

    /* renamed from: a */
    public DanmakuContext m9066a(AbstractC19880b bVar, AbstractC19880b.AbstractC19881a aVar) {
        this.f60717A = bVar;
        AbstractC19880b bVar2 = this.f60717A;
        if (bVar2 != null) {
            bVar2.setProxy(aVar);
            this.f60737q.mo8931a(this.f60717A);
        }
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m9069a(AbstractC19870a aVar) {
        this.f60733m = aVar;
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m9065a(C19882c cVar) {
        this.f60741u = cVar;
        return this;
    }

    /* renamed from: a */
    public void m9067a(AbstractC19877a aVar) {
        if (aVar == null || this.f60743w == null) {
            this.f60743w = Collections.synchronizedList(new ArrayList());
        }
        for (WeakReference<AbstractC19877a> weakReference : this.f60743w) {
            if (aVar.equals(weakReference.get())) {
                return;
            }
        }
        this.f60743w.add(new WeakReference<>(aVar));
    }

    /* renamed from: b */
    public void m9054b(AbstractC19877a aVar) {
        List<WeakReference<AbstractC19877a>> list;
        if (!(aVar == null || (list = this.f60743w) == null)) {
            for (WeakReference<AbstractC19877a> weakReference : list) {
                if (aVar.equals(weakReference.get())) {
                    this.f60743w.remove(aVar);
                    return;
                }
            }
        }
    }

    /* renamed from: p */
    public void m9024p() {
        List<WeakReference<AbstractC19877a>> list = this.f60743w;
        if (list != null) {
            list.clear();
            this.f60743w = null;
        }
    }

    /* renamed from: a */
    private void m9068a(DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        List<WeakReference<AbstractC19877a>> list = this.f60743w;
        if (list != null) {
            for (WeakReference<AbstractC19877a> weakReference : list) {
                AbstractC19877a aVar = weakReference.get();
                if (aVar != null) {
                    aVar.mo9022a(this, danmakuConfigTag, objArr);
                }
            }
        }
    }

    /* renamed from: a */
    public DanmakuContext m9070a(C19803b.AbstractC19804a aVar) {
        this.f60739s.m9299a(aVar);
        this.f60738r.m8887e();
        return this;
    }

    /* renamed from: b */
    public DanmakuContext m9055b(C19803b.AbstractC19804a aVar) {
        this.f60739s.m9294b(aVar);
        this.f60738r.m8887e();
        return this;
    }

    /* renamed from: q */
    public DanmakuContext m9023q() {
        this.f60737q = new C19878a();
        this.f60738r = new C19900j();
        this.f60739s.m9302a();
        this.f60740t = C19883d.m8981a();
        return this;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
