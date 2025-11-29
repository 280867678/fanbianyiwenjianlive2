package co.tinode.tindroid;

import android.graphics.Color;
import com.one.cucumber.constants.C8890b;

/* loaded from: classes2.dex */
public class JCUITemplateUtil {
    public static JCUITemplateUtil instance = null;
    public static final int noValue = -1;
    public TPL tpl = TPL.DEFAULT;
    public TPLCOLOR tplcolor = TPLCOLOR.ORANGE;

    /* loaded from: classes2.dex */
    public static class Blue {
        public static final int themeColor = Color.parseColor("#38B2E2");
        public static final int homeTitleBarMyorderTextColor = Color.parseColor(C8890b.f28920r);
        public static final int homeBannerBackgroundColor = Color.parseColor("#38B2E2");
        public static final int homeGoodsPriceTextColor = Color.parseColor("#38B2E2");
        public static final int homeGoodsTitleBackgroundColor = Color.parseColor("#F4FDFF");
        public static final int homeGoodsGridBorderColor = Color.parseColor("#3B91C3");
        public static final int homeHoriScrollBackgroundColor = Color.parseColor("#DCF5FF");
        public static final int themeSendMessageColor = Color.parseColor("#38B2E2");
    }

    /* loaded from: classes2.dex */
    public static class DarBlue {
        public static final int themeColor = Color.parseColor("#1F4981");
        public static final int homeTitleBarMyorderTextColor = Color.parseColor(C8890b.f28920r);
        public static final int homeBannerBackgroundColor = Color.parseColor("#1F4981");
        public static final int homeGoodsPriceTextColor = Color.parseColor("#1F4981");
        public static final int homeGoodsTitleBackgroundColor = Color.parseColor("#F4F7FF");
        public static final int homeGoodsGridBorderColor = Color.parseColor("#6E91E6");
        public static final int homeHoriScrollBackgroundColor = Color.parseColor("#ECF4FF");
        public static final int themeSendMessageColor = Color.parseColor("#1F4981");
    }

    /* loaded from: classes2.dex */
    public static class Orange {
        public static final int themeColor = Color.parseColor("#FFAC47");
        public static final int homeTitleBarMyorderTextColor = Color.parseColor(C8890b.f28920r);
        public static final int homeBannerBackgroundColor = Color.parseColor("#FFAC47");
        public static final int homeGoodsPriceTextColor = Color.parseColor("#FFAC47");
        public static final int homeGoodsTitleBackgroundColor = Color.parseColor("#FFFCF4");
        public static final int homeGoodsGridBorderColor = Color.parseColor("#F5A623");
        public static final int homeHoriScrollBackgroundColor = Color.parseColor("#FFF9E1");
        public static final int themeSendMessageColor = Color.parseColor("#FFAC48");
    }

    /* loaded from: classes2.dex */
    public static class Pink {
        public static final int themeColor = Color.parseColor("#E45C8A");
        public static final int homeTitleBarMyorderTextColor = Color.parseColor(C8890b.f28920r);
        public static final int homeBannerBackgroundColor = Color.parseColor("#E45C8A");
        public static final int homeGoodsPriceTextColor = Color.parseColor("#E45C8A");
        public static final int homeGoodsTitleBackgroundColor = Color.parseColor("#FFF4FE");
        public static final int homeGoodsGridBorderColor = Color.parseColor("#E87ED5");
        public static final int homeHoriScrollBackgroundColor = Color.parseColor("#FFF2F6");
        public static final int themeSendMessageColor = Color.parseColor("#E45C8A");
    }

    /* loaded from: classes2.dex */
    public static class Red {
        public static final int themeColor = Color.parseColor("#E62100");
        public static final int homeTitleBarMyorderTextColor = Color.parseColor(C8890b.f28920r);
        public static final int homeBannerBackgroundColor = Color.parseColor("#E62100");
        public static final int homeGoodsPriceTextColor = Color.parseColor("#E62100");
        public static final int homeGoodsTitleBackgroundColor = Color.parseColor("#FFF3F1");
        public static final int homeGoodsGridBorderColor = Color.parseColor("#E62100");
        public static final int homeHoriScrollBackgroundColor = Color.parseColor("#FFEAE7");
        public static final int themeSendMessageColor = Color.parseColor("#E62100");
    }

    /* loaded from: classes2.dex */
    public enum TPL {
        DEFAULT,
        GRID,
        TAB,
        HORISCROLL
    }

    /* loaded from: classes2.dex */
    public enum TPLCOLOR {
        ORANGE,
        RED,
        PINK,
        BLUE,
        DARKBLUE
    }

    public static JCUITemplateUtil getInstance() {
        if (instance == null) {
            instance = new JCUITemplateUtil();
        }
        return instance;
    }

    public int getHomeBannerBackgroundColor() {
        TPLCOLOR tplcolor = this.tplcolor;
        if (tplcolor == TPLCOLOR.DARKBLUE) {
            return DarBlue.homeBannerBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.BLUE) {
            return Blue.homeBannerBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.PINK) {
            return Pink.homeBannerBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.RED) {
            return Red.homeBannerBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.ORANGE) {
            return Orange.homeBannerBackgroundColor;
        }
        return -1;
    }

    public int getHomeGoodsPriceTextColor() {
        TPLCOLOR tplcolor = this.tplcolor;
        if (tplcolor == TPLCOLOR.DARKBLUE) {
            return DarBlue.homeGoodsPriceTextColor;
        }
        if (tplcolor == TPLCOLOR.BLUE) {
            return Blue.homeGoodsPriceTextColor;
        }
        if (tplcolor == TPLCOLOR.PINK) {
            return Pink.homeGoodsPriceTextColor;
        }
        if (tplcolor == TPLCOLOR.RED) {
            return Red.homeGoodsPriceTextColor;
        }
        if (tplcolor == TPLCOLOR.ORANGE) {
            return Orange.homeGoodsPriceTextColor;
        }
        return -1;
    }

    public int getHomeGoodsTitleBackgroundColor() {
        TPLCOLOR tplcolor = this.tplcolor;
        if (tplcolor == TPLCOLOR.DARKBLUE) {
            return DarBlue.homeGoodsTitleBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.BLUE) {
            return Blue.homeGoodsTitleBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.PINK) {
            return Pink.homeGoodsTitleBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.RED) {
            return Red.homeGoodsTitleBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.ORANGE) {
            return Orange.homeGoodsTitleBackgroundColor;
        }
        return -1;
    }

    public int getHomeHoriScrollBackgroundColor() {
        TPLCOLOR tplcolor = this.tplcolor;
        if (tplcolor == TPLCOLOR.DARKBLUE) {
            return DarBlue.homeHoriScrollBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.BLUE) {
            return Blue.homeHoriScrollBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.PINK) {
            return Pink.homeHoriScrollBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.RED) {
            return Red.homeHoriScrollBackgroundColor;
        }
        if (tplcolor == TPLCOLOR.ORANGE) {
            return Orange.homeHoriScrollBackgroundColor;
        }
        return -1;
    }

    public int getHomeTitleBarMyorderTextColor() {
        if (this.tpl == TPL.DEFAULT) {
            return Color.parseColor("#333333");
        }
        TPLCOLOR tplcolor = this.tplcolor;
        return tplcolor == TPLCOLOR.DARKBLUE ? DarBlue.homeTitleBarMyorderTextColor : tplcolor == TPLCOLOR.BLUE ? Blue.homeTitleBarMyorderTextColor : tplcolor == TPLCOLOR.PINK ? Pink.homeTitleBarMyorderTextColor : tplcolor == TPLCOLOR.RED ? Red.homeTitleBarMyorderTextColor : tplcolor == TPLCOLOR.ORANGE ? Orange.homeTitleBarMyorderTextColor : Orange.homeTitleBarMyorderTextColor;
    }

    public int getTheme() {
        TPLCOLOR tplcolor = this.tplcolor;
        return tplcolor == TPLCOLOR.DARKBLUE ? C1528R.style.ui_AppTheme_darkblue : tplcolor == TPLCOLOR.BLUE ? C1528R.style.ui_AppTheme_blue : tplcolor == TPLCOLOR.PINK ? C1528R.style.ui_AppTheme_pink : tplcolor == TPLCOLOR.RED ? C1528R.style.ui_AppTheme_red : tplcolor == TPLCOLOR.ORANGE ? C1528R.style.ui_AppTheme_orange : C1528R.style.ui_AppTheme;
    }

    public int getThemeButtonBg() {
        TPLCOLOR tplcolor = this.tplcolor;
        return tplcolor == TPLCOLOR.DARKBLUE ? C1528R.C1530drawable.ui_button_darkblue : tplcolor == TPLCOLOR.BLUE ? C1528R.C1530drawable.ui_button_blue_tpl : tplcolor == TPLCOLOR.PINK ? C1528R.C1530drawable.ui_button_pink : tplcolor == TPLCOLOR.RED ? C1528R.C1530drawable.ui_button_red : tplcolor == TPLCOLOR.ORANGE ? C1528R.C1530drawable.ui_button_yellow : C1528R.C1530drawable.ui_button_yellow;
    }

    public int getThemeColor() {
        TPLCOLOR tplcolor = this.tplcolor;
        return tplcolor == TPLCOLOR.DARKBLUE ? DarBlue.themeColor : tplcolor == TPLCOLOR.BLUE ? Blue.themeColor : tplcolor == TPLCOLOR.PINK ? Pink.themeColor : tplcolor == TPLCOLOR.RED ? Red.themeColor : tplcolor == TPLCOLOR.ORANGE ? Orange.themeColor : Orange.themeColor;
    }

    public int getThemeSendMessageColor() {
        TPLCOLOR tplcolor = this.tplcolor;
        return tplcolor == TPLCOLOR.DARKBLUE ? DarBlue.themeSendMessageColor : tplcolor == TPLCOLOR.BLUE ? Blue.themeSendMessageColor : tplcolor == TPLCOLOR.PINK ? Pink.themeSendMessageColor : tplcolor == TPLCOLOR.RED ? Red.themeSendMessageColor : tplcolor == TPLCOLOR.ORANGE ? Orange.themeSendMessageColor : Orange.themeSendMessageColor;
    }

    public TPL getTpl() {
        return this.tpl;
    }

    public TPLCOLOR getTplcolor() {
        return this.tplcolor;
    }

    public int gethomeGoodsGridBorderColor() {
        TPLCOLOR tplcolor = this.tplcolor;
        if (tplcolor == TPLCOLOR.DARKBLUE) {
            return DarBlue.homeGoodsGridBorderColor;
        }
        if (tplcolor == TPLCOLOR.BLUE) {
            return Blue.homeGoodsGridBorderColor;
        }
        if (tplcolor == TPLCOLOR.PINK) {
            return Pink.homeGoodsGridBorderColor;
        }
        if (tplcolor == TPLCOLOR.RED) {
            return Red.homeGoodsGridBorderColor;
        }
        if (tplcolor == TPLCOLOR.ORANGE) {
            return Orange.homeGoodsGridBorderColor;
        }
        return -1;
    }

    public void init(TPL tpl, TPLCOLOR tplcolor) {
        this.tpl = tpl;
        this.tplcolor = tplcolor;
    }

    public void setTpl(TPL tpl) {
        this.tpl = tpl;
    }

    public void setTplcolor(TPLCOLOR tplcolor) {
        this.tplcolor = tplcolor;
    }
}
