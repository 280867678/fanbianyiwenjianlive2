package cn.tillusory.tiui.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiFilterAdapter;

/* loaded from: classes.dex */
public enum TiBeautyFilter {
    NO_FILTER("", C1559R.string.filter_no, C1559R.C1560drawable.ic_ti_filter_nature_1, TiFilterAdapter.ITEM_COMMON, 0),
    SUYAN_FILTER("suyan", C1559R.string.filter_suyan, C1559R.C1560drawable.ic_ti_filter_nature_1, TiFilterAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_nature),
    FEIYING_FILTER("feiying", C1559R.string.filter_feiying, C1559R.C1560drawable.ic_ti_filter_nature_2, TiFilterAdapter.ITEM_COMMON, 0),
    QIANXING_FILTER("qianxing", C1559R.string.filter_qianxing, C1559R.C1560drawable.ic_ti_filter_nature_3, TiFilterAdapter.ITEM_COMMON, 0),
    QIANGWEI_FILTER("qiangwei", C1559R.string.filter_qiangwei, C1559R.C1560drawable.ic_ti_filter_nature_4, TiFilterAdapter.ITEM_COMMON, 0),
    QINGNING_FILTER("qingning", C1559R.string.filter_qingning, C1559R.C1560drawable.ic_ti_filter_nature_5, TiFilterAdapter.ITEM_COMMON, 0),
    ZHENZHU_FILTER("zhenzhu", C1559R.string.filter_zhenzhu, C1559R.C1560drawable.ic_ti_filter_nature_6, TiFilterAdapter.ITEM_COMMON, 0),
    NUANCHUN_FILTER("nuanchun", C1559R.string.filter_nuanchun, C1559R.C1560drawable.ic_ti_filter_nature_7, TiFilterAdapter.ITEM_COMMON, 0),
    QINGXI_FILTER("qingxi", C1559R.string.filter_qingxi, C1559R.C1560drawable.ic_ti_filter_clear_1, TiFilterAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_clear),
    NIUNAI_FILTER("niunai", C1559R.string.filter_niunai, C1559R.C1560drawable.ic_ti_filter_clear_2, TiFilterAdapter.ITEM_COMMON, 0),
    SHUIWU_FILTER("shuiwu", C1559R.string.filter_shuiwu, C1559R.C1560drawable.ic_ti_filter_clear_3, TiFilterAdapter.ITEM_COMMON, 0),
    YANXI_FILTER("yanxi", C1559R.string.filter_yanxi, C1559R.C1560drawable.ic_ti_filter_clear_4, TiFilterAdapter.ITEM_COMMON, 0),
    SHUIGUANG_FILTER("shuiguang", C1559R.string.filter_shuiguang, C1559R.C1560drawable.ic_ti_filter_clear_5, TiFilterAdapter.ITEM_COMMON, 0),
    NAIXING_FILTER("naixing", C1559R.string.filter_naixing, C1559R.C1560drawable.ic_ti_filter_clear_6, TiFilterAdapter.ITEM_COMMON, 0),
    SHAONV_FILTER("shaonv", C1559R.string.filter_shaonv, C1559R.C1560drawable.ic_ti_filter_vigour_1, TiFilterAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_vigour),
    BAITAO_FILTER("baitao", C1559R.string.filter_baitao, C1559R.C1560drawable.ic_ti_filter_vigour_2, TiFilterAdapter.ITEM_COMMON, 0),
    RIXI_FILTER("rixi", C1559R.string.filter_rixi, C1559R.C1560drawable.ic_ti_filter_vigour_3, TiFilterAdapter.ITEM_COMMON, 0),
    FENXIA_FILTER("fenxia", C1559R.string.filter_fenxia, C1559R.C1560drawable.ic_ti_filter_vigour_4, TiFilterAdapter.ITEM_COMMON, 0),
    TIANMEI_FILTER("tianmei", C1559R.string.filter_tianmei, C1559R.C1560drawable.ic_ti_filter_vigour_5, TiFilterAdapter.ITEM_COMMON, 0),
    NAIYOU_FILTER("naiyou", C1559R.string.filter_naiyou, C1559R.C1560drawable.ic_ti_filter_vigour_6, TiFilterAdapter.ITEM_COMMON, 0),
    RIZA_FILTER("riza", C1559R.string.filter_riza, C1559R.C1560drawable.ic_ti_filter_vigour_7, TiFilterAdapter.ITEM_COMMON, 0),
    NAIYOUMITAO_FILTER("naiyoumitao", C1559R.string.filter_naiyoumitao, C1559R.C1560drawable.ic_ti_filter_vigour_8, TiFilterAdapter.ITEM_COMMON, 0),
    JUZIQISHUI_FILTER("juziqishui", C1559R.string.filter_juziqishui, C1559R.C1560drawable.ic_ti_filter_vigour_9, TiFilterAdapter.ITEM_COMMON, 0),
    HUIDIAO_FILTER("huidiao", C1559R.string.filter_huidiao, C1559R.C1560drawable.ic_ti_filter_senior_1, TiFilterAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_senior),
    LENGDAN_FILTER("lengdan", C1559R.string.filter_lengdan, C1559R.C1560drawable.ic_ti_filter_senior_2, TiFilterAdapter.ITEM_COMMON, 0),
    HUAYAN_FILTER("huayan", C1559R.string.filter_huayan, C1559R.C1560drawable.ic_ti_filter_senior_3, TiFilterAdapter.ITEM_COMMON, 0),
    ZHIGAN_FILTER("zhigan", C1559R.string.filter_zhigan, C1559R.C1560drawable.ic_ti_filter_senior_4, TiFilterAdapter.ITEM_COMMON, 0),
    JIZHOU_FILTER("jizhou", C1559R.string.filter_jizhou, C1559R.C1560drawable.ic_ti_filter_senior_5, TiFilterAdapter.ITEM_COMMON, 0),
    YOUHUA1_FILTER("youhua1", C1559R.string.filter_youhua1, C1559R.C1560drawable.ic_ti_filter_atmosphere_1, TiFilterAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_atmosphere),
    YOUHUA2_FILTER("youhua2", C1559R.string.filter_youhua2, C1559R.C1560drawable.ic_ti_filter_atmosphere_2, TiFilterAdapter.ITEM_COMMON, 0),
    SENXI_FILTER("senxi", C1559R.string.filter_senxi, C1559R.C1560drawable.ic_ti_filter_atmosphere_3, TiFilterAdapter.ITEM_COMMON, 0),
    ZHONGXIAMENG_FILTER("zhongxiameng", C1559R.string.filter_zhongxiameng, C1559R.C1560drawable.ic_ti_filter_atmosphere_4, TiFilterAdapter.ITEM_COMMON, 0),
    MEIWEI_FILTER("meiwei", C1559R.string.filter_meiwei, C1559R.C1560drawable.ic_ti_filter_food_1, TiFilterAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_food),
    XINXIAN_FILTER("xinxian", C1559R.string.filter_xinxian, C1559R.C1560drawable.ic_ti_filter_food_2, TiFilterAdapter.ITEM_COMMON, 0),
    MITAOWULONG_FILTER("mitaowulong", C1559R.string.filter_mitaowulong, C1559R.C1560drawable.ic_ti_filter_food_3, TiFilterAdapter.ITEM_COMMON, 0),
    NUANSHI_FILTER("nuanshi", C1559R.string.filter_nuanshi, C1559R.C1560drawable.ic_ti_filter_food_4, TiFilterAdapter.ITEM_COMMON, 0),
    SHENYESHITANG_FILTER("shenyeshitang", C1559R.string.filter_shenyeshitang, C1559R.C1560drawable.ic_ti_filter_food_5, TiFilterAdapter.ITEM_COMMON, 0),
    XIARI_FILTER("xiari", C1559R.string.filter_xiari, C1559R.C1560drawable.ic_ti_filter_holiday_1, TiFilterAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_holiday),
    NUANYANG_FILTER("nuanyang", C1559R.string.filter_nuanyang, C1559R.C1560drawable.ic_ti_filter_holiday_2, TiFilterAdapter.ITEM_COMMON, 0),
    ZHAOHE_FILTER("zhaohe", C1559R.string.filter_zhaohe, C1559R.C1560drawable.ic_ti_filter_holiday_3, TiFilterAdapter.ITEM_COMMON, 0),
    BOSHIDUN_FILTER("boshidun", C1559R.string.filter_boshidun, C1559R.C1560drawable.ic_ti_filter_holiday_4, TiFilterAdapter.ITEM_COMMON, 0),
    PAILIDE_FILTER("pailide", C1559R.string.filter_pailide, C1559R.C1560drawable.ic_ti_filter_film_1, TiFilterAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_film),
    HUIYI_FILTER("huiyi", C1559R.string.filter_huiyi, C1559R.C1560drawable.ic_ti_filter_film_2, TiFilterAdapter.ITEM_COMMON, 0),
    FANCHASE_FILTER("fanchase", C1559R.string.filter_fanchase, C1559R.C1560drawable.ic_ti_filter_film_3, TiFilterAdapter.ITEM_COMMON, 0),
    FUGU_FILTER("fugu", C1559R.string.filter_fugu, C1559R.C1560drawable.ic_ti_filter_film_4, TiFilterAdapter.ITEM_COMMON, 0),
    HUAIJIU_FILTER("huaijiu", C1559R.string.filter_huaijiu, C1559R.C1560drawable.ic_ti_filter_film_5, TiFilterAdapter.ITEM_COMMON, 0),
    HEIBAI_FILTER("heibai", C1559R.string.filter_heibai, C1559R.C1560drawable.ic_ti_filter_film_6, TiFilterAdapter.ITEM_COMMON, 0);
    
    private String filterName;
    private int imageId;
    private int stringId;
    private int titleId;
    private int type;

    TiBeautyFilter(String str, int i, int i2, int i3, int i4) {
        this.filterName = str;
        this.stringId = i;
        this.imageId = i2;
        this.type = i3;
        this.titleId = i4;
    }

    public String getFilterName() {
        return this.filterName;
    }

    public String getString(Context context) {
        return context.getResources().getString(this.stringId);
    }

    public Drawable getImageDrawable(Context context) {
        return context.getResources().getDrawable(this.imageId);
    }

    public int getType() {
        return this.type;
    }

    public String getTitle(Context context) {
        return context.getResources().getString(this.titleId);
    }
}
