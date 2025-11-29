package com.hex.wanshiwu.v2.main;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.v2.core.utils.EnumCode;
import com.hex.wanshiwu.v2.core.utils.EnumCodeMap;
import com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment;
import com.hex.wanshiwu.v2.main.fragment.SelfDashboardFragment;
import com.hex.wanshiwu.v2.main.fragment.TuiJianFragment;
import com.hex.wanshiwu.v2.nidongde.dashboard.NiDongDeDashboardFragment;
import com.hex.wanshiwu.v2.repository.SPRepo;

/* renamed from: com.hex.wanshiwu.v2.main.NavTab */
/* loaded from: classes2.dex */
public enum NavTab implements EnumCode {
    NI_DONG_DE(R.string.tab_title_ni_dong_de, R.drawable.tab_ni_dong_de_selector) { // from class: com.hex.wanshiwu.v2.main.NavTab.1
        @Override // com.hex.wanshiwu.p345v2.main.NavTab
        @NonNull
        /* renamed from: e */
        public Fragment mo14477e() {
            return NiDongDeDashboardFragment.m13845Ta();
        }
    },
    HEI_KE_JI(R.string.tab_title_hei_ke_ji, R.drawable.tab_hei_ke_ji_selector) { // from class: com.hex.wanshiwu.v2.main.NavTab.2
        @Override // com.hex.wanshiwu.p345v2.main.NavTab
        @NonNull
        /* renamed from: e */
        public Fragment mo14477e() {
            return HeiKeJiDashboardFragment.m14451Ta();
        }
    },
    TUI_JIAN(R.string.tab_title_tui_jian, R.drawable.tab_tui_jian_selector) { // from class: com.hex.wanshiwu.v2.main.NavTab.3
        @Override // com.hex.wanshiwu.p345v2.main.NavTab
        @NonNull
        /* renamed from: e */
        public Fragment mo14477e() {
            return TuiJianFragment.m14384c(SPRepo.m9034S().m9051I());
        }
    },
    GE_REN_ZHONG_XIN(R.string.tab_title_ge_ren_zhong_xin, R.drawable.tab_mine_selector) { // from class: com.hex.wanshiwu.v2.main.NavTab.4
        @Override // com.hex.wanshiwu.p345v2.main.NavTab
        @NonNull
        /* renamed from: e */
        public Fragment mo14477e() {
            return SelfDashboardFragment.m14407Na();
        }
    };
    

    /* renamed from: e */
    public static final EnumCodeMap<NavTab> f29218e = new EnumCodeMap<>(NavTab.class);
    @StringRes

    /* renamed from: g */
    public final int f29220g;
    @DrawableRes

    /* renamed from: h */
    public final int f29221h;

    @NonNull
    /* renamed from: a */
    public static NavTab m14481a(int i) {
        return (NavTab) f29218e.m14513a(i);
    }

    /* renamed from: f */
    public static int m14479f() {
        return f29218e.m14514a();
    }

    @Override // com.hex.wanshiwu.p345v2.core.utils.EnumCode
    /* renamed from: c */
    public int mo10776c() {
        return ordinal();
    }

    @DrawableRes
    /* renamed from: d */
    public int m14480d() {
        return this.f29221h;
    }

    @NonNull
    /* renamed from: e */
    public abstract Fragment mo14477e();

    @StringRes
    /* renamed from: g */
    public int m14478g() {
        return this.f29220g;
    }

    NavTab(int i, int i2) {
        this.f29220g = i;
        this.f29221h = i2;
    }
}
