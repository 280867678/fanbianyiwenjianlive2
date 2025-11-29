package com.umeng.socialize.shareboard;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.PopupWindow;
import com.umeng.socialize.utils.ShareBoardlistener;

/* renamed from: com.umeng.socialize.shareboard.b */
/* loaded from: classes5.dex */
public class C16455b {

    /* renamed from: A */
    static final int f51552A = 20;

    /* renamed from: B */
    static final int f51553B = 10;

    /* renamed from: C */
    static final int f51554C = 2;

    /* renamed from: E */
    static final int f51555E = 20;

    /* renamed from: F */
    static final int f51556F = 20;

    /* renamed from: G */
    static final int f51557G = 3;

    /* renamed from: H */
    static final int f51558H = 5;

    /* renamed from: L */
    static final int f51559L = 50;

    /* renamed from: M */
    static final int f51560M = 15;

    /* renamed from: N */
    private static final int f51561N = 4;

    /* renamed from: O */
    private static final int f51562O = 3;

    /* renamed from: P */
    private static final int f51563P = 6;

    /* renamed from: Q */
    private static final int f51564Q = 5;

    /* renamed from: a */
    static int f51565a = 1;

    /* renamed from: b */
    public static int f51566b = 2;

    /* renamed from: c */
    public static int f51567c = 3;

    /* renamed from: d */
    public static int f51568d = 0;

    /* renamed from: e */
    public static int f51569e = 1;

    /* renamed from: f */
    public static int f51570f = 2;

    /* renamed from: x */
    static final int f51571x = 36;

    /* renamed from: y */
    static final int f51572y = 16;

    /* renamed from: z */
    static final int f51573z = 20;

    /* renamed from: D */
    int f51574D;

    /* renamed from: I */
    boolean f51575I;

    /* renamed from: J */
    int f51576J;

    /* renamed from: K */
    int f51577K;

    /* renamed from: R */
    private ShareBoardlistener f51578R;

    /* renamed from: S */
    private PopupWindow.OnDismissListener f51579S;

    /* renamed from: g */
    boolean f51580g;

    /* renamed from: h */
    String f51581h;

    /* renamed from: i */
    int f51582i;

    /* renamed from: j */
    boolean f51583j;

    /* renamed from: k */
    String f51584k;

    /* renamed from: l */
    int f51585l;

    /* renamed from: m */
    int f51586m;

    /* renamed from: n */
    int f51587n;

    /* renamed from: o */
    int f51588o;

    /* renamed from: p */
    int f51589p;

    /* renamed from: q */
    int f51590q;

    /* renamed from: r */
    int f51591r;

    /* renamed from: s */
    int f51592s;

    /* renamed from: t */
    int f51593t;

    /* renamed from: u */
    int f51594u;

    /* renamed from: v */
    int f51595v;

    /* renamed from: w */
    int f51596w;

    public C16455b() {
        m22753c();
    }

    /* renamed from: c */
    private void m22753c() {
        int parseColor = Color.parseColor("#575A5C");
        m22749d(Color.parseColor("#E9EFF2"));
        m22746e(f51567c);
        m22760a("选择要分享到的平台");
        m22764a(parseColor);
        m22756b(f51570f, 5);
        m22751c(Color.parseColor("#ffffff"), Color.parseColor("#22000000"));
        m22742i(Color.parseColor("#22000000"));
        m22743h(parseColor);
        m22755b("取消分享");
        m22757b(parseColor);
        m22763a(Color.parseColor("#ffffff"), Color.parseColor("#22000000"));
        m22748d(Color.parseColor("#C2C9CC"), Color.parseColor("#0086DC"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22761a(ShareBoardlistener shareBoardlistener) {
        this.f51578R = shareBoardlistener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ShareBoardlistener m22765a() {
        return this.f51578R;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m22759a(boolean z) {
        if (z) {
            int i = this.f51588o;
            if (i == f51567c) {
                this.f51574D = 6;
            } else if (i == f51566b) {
                this.f51574D = 5;
            }
        } else {
            int i2 = this.f51588o;
            if (i2 == f51567c) {
                this.f51574D = 4;
            } else if (i2 == f51566b) {
                this.f51574D = 3;
            }
        }
    }

    /* renamed from: b */
    public C16455b m22754b(boolean z) {
        this.f51580g = z;
        return this;
    }

    /* renamed from: a */
    public C16455b m22760a(String str) {
        if (TextUtils.isEmpty(str)) {
            m22754b(false);
        } else {
            m22754b(true);
            this.f51581h = str;
        }
        return this;
    }

    /* renamed from: a */
    public C16455b m22764a(int i) {
        this.f51582i = i;
        return this;
    }

    /* renamed from: c */
    public C16455b m22750c(boolean z) {
        this.f51583j = z;
        return this;
    }

    /* renamed from: b */
    public C16455b m22755b(String str) {
        if (TextUtils.isEmpty(str)) {
            m22750c(false);
        } else {
            m22750c(true);
            this.f51584k = str;
        }
        return this;
    }

    /* renamed from: b */
    public C16455b m22757b(int i) {
        this.f51585l = i;
        return this;
    }

    /* renamed from: c */
    public C16455b m22752c(int i) {
        m22763a(i, 0);
        return this;
    }

    /* renamed from: a */
    public C16455b m22763a(int i, int i2) {
        this.f51586m = i;
        this.f51587n = i2;
        return this;
    }

    /* renamed from: d */
    public C16455b m22749d(int i) {
        this.f51589p = i;
        return this;
    }

    /* renamed from: e */
    public C16455b m22746e(int i) {
        int i2 = f51567c;
        if (!(i == i2 || i == f51566b || i == f51565a)) {
            i = i2;
        }
        this.f51588o = i;
        return this;
    }

    /* renamed from: f */
    public C16455b m22745f(int i) {
        m22756b(i, 0);
        return this;
    }

    /* renamed from: b */
    public C16455b m22756b(int i, int i2) {
        if (!(i == f51569e || i == f51570f)) {
            i = f51568d;
        }
        this.f51590q = i;
        this.f51591r = i2;
        return this;
    }

    /* renamed from: g */
    public C16455b m22744g(int i) {
        m22751c(i, 0);
        return this;
    }

    /* renamed from: c */
    public C16455b m22751c(int i, int i2) {
        this.f51592s = i;
        this.f51593t = i2;
        return this;
    }

    /* renamed from: h */
    public C16455b m22743h(int i) {
        this.f51594u = i;
        return this;
    }

    /* renamed from: i */
    public C16455b m22742i(int i) {
        this.f51595v = i;
        return this;
    }

    /* renamed from: j */
    public C16455b m22741j(int i) {
        m22748d(i, 0);
        return this;
    }

    /* renamed from: d */
    public C16455b m22748d(int i, int i2) {
        if (i != 0) {
            this.f51576J = i;
        }
        if (i2 != 0) {
            this.f51577K = i2;
        }
        m22747d(true);
        return this;
    }

    /* renamed from: d */
    public C16455b m22747d(boolean z) {
        this.f51575I = z;
        return this;
    }

    /* renamed from: a */
    public C16455b m22762a(PopupWindow.OnDismissListener onDismissListener) {
        this.f51579S = onDismissListener;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public PopupWindow.OnDismissListener m22758b() {
        return this.f51579S;
    }

    /* renamed from: k */
    public C16455b m22740k(int i) {
        this.f51596w = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public int m22739l(int i) {
        int i2 = this.f51574D;
        int i3 = 2;
        if (i <= i2) {
            i3 = 1;
        } else {
            int i4 = i2 * 2;
        }
        return (i3 * 75) + ((i3 - 1) * 20) + 20;
    }
}
