package tencent.p285id;

import com.qq.ssw6.R;
import tencent.p096cd.EnumCode;
import tencent.p096cd.EnumCodeMap;
import tencent.p316jd.C2683x;
import tencent.p316jd.SelfDashboardFragment;
import tencent.p441ne.NiDongDeDashboardFragment;
import tencent.p768y0.Fragment;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: tencent.id.u */
/* loaded from: classes.dex */
public abstract class NavTab extends Enum<NavTab> implements EnumCode {

    /* renamed from: a */
    public static final NavTab f10836a;

    /* renamed from: b */
    public static final NavTab f10837b;

    /* renamed from: c */
    public static final NavTab f10838c;

    /* renamed from: d */
    public static final EnumCodeMap<NavTab> f10839d = new EnumCodeMap<>(NavTab.class);

    /* renamed from: e */
    public static final /* synthetic */ NavTab[] f10840e;
    private final int icon;
    private final int text;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: NavTab.java */
    /* renamed from: tencent.id.u$a */
    /* loaded from: classes.dex */
    public final class C2410a extends NavTab {
        public C2410a(String str, int i, int i2, int i3) {
            super(str, i, i2, i3, null);
        }

        @Override // tencent.p285id.NavTab
        /* renamed from: f */
        public Fragment mo8117f() {
            return new NiDongDeDashboardFragment();
        }
    }

    static {
        C2410a aVar = new C2410a("NI_DONG_DE", 0, R.string.tab_title_ni_dong_de, R.drawable.tab_ni_dong_de_selector);
        f10836a = aVar;
        NavTab bVar = new NavTab("HEI_KE_JI", 1, R.string.tab_title_hei_ke_ji, R.drawable.tab_hei_ke_ji_selector) { // from class: tencent.id.u.b
            @Override // tencent.p285id.NavTab
            /* renamed from: f */
            public Fragment mo8117f() {
                return new C2683x();
            }
        };
        f10837b = bVar;
        NavTab cVar = new NavTab("GE_REN_ZHONG_XIN", 2, R.string.tab_title_ge_ren_zhong_xin, R.drawable.tab_mine_selector) { // from class: tencent.id.u.c
            @Override // tencent.p285id.NavTab
            /* renamed from: f */
            public Fragment mo8117f() {
                return new SelfDashboardFragment();
            }
        };
        f10838c = cVar;
        f10840e = new NavTab[]{aVar, bVar, cVar};
    }

    public NavTab(String str, int i, int i2, int i3, C2410a aVar) {
        this.text = i2;
        this.icon = i3;
    }

    public static NavTab valueOf(String str) {
        return (NavTab) Enum.valueOf(NavTab.class, str);
    }

    public static NavTab[] values() {
        return (NavTab[]) f10840e.clone();
    }

    @Override // tencent.p096cd.EnumCode
    /* renamed from: a */
    public int mo4490a() {
        return ordinal();
    }

    /* renamed from: b */
    public int m8119b() {
        return this.icon;
    }

    /* renamed from: f */
    public abstract Fragment mo8117f();

    /* renamed from: g */
    public int m8118g() {
        return this.text;
    }
}
