package cn.tillusory.tiui.model;

import android.content.Context;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public enum TiMakeupText {
    NO_MAKEUP(C1559R.string.none),
    QINGSE(C1559R.string.qingse),
    RIZA(C1559R.string.riza),
    TIANCHENG(C1559R.string.tiancheng),
    YOUYA(C1559R.string.youya),
    WEIXUN(C1559R.string.weixun),
    XINDONG(C1559R.string.xindong),
    BIAOZHUN(C1559R.string.biaozhunmei),
    JIAN(C1559R.string.jianmei),
    LIUYE(C1559R.string.liuyemei),
    PINGZHI(C1559R.string.pingzhimei),
    LIUXING(C1559R.string.liuxingmei),
    OUSHI(C1559R.string.oushimei),
    ZIRAN(C1559R.string.ziran),
    ROUHE(C1559R.string.rouhe),
    NONGMI(C1559R.string.nongmi),
    MEIHUO(C1559R.string.meihuo),
    BABI(C1559R.string.babi),
    WUMEI(C1559R.string.wumei),
    DADI(C1559R.string.dadi),
    NVTUAN(C1559R.string.nvtuan),
    XIARI(C1559R.string.xiari),
    TAOHUA(C1559R.string.taohua),
    YANXUN(C1559R.string.yanxun),
    YUANQI(C1559R.string.yuanqi),
    SUYAN(C1559R.string.suyan),
    ROUHUA(C1559R.string.rouhua),
    SHENSUI(C1559R.string.shensui),
    MEIHEI(C1559R.string.meihei),
    GEXING(C1559R.string.gexing),
    WUGU(C1559R.string.wugu),
    QINGQIAO(C1559R.string.qingqiao),
    PINGGUOHONG(C1559R.string.pingguohong),
    FANQIEHONG(C1559R.string.fanqiehong),
    NV_TUAN(C1559R.string.nvtuan),
    ZHANLANSE(C1559R.string.zhanlan),
    rouguimicha(C1559R.string.rouguimicha),
    zhenggongse(C1559R.string.zhenghongse);
    
    private int stringId;

    TiMakeupText(int i) {
        this.stringId = i;
    }

    public String getString(Context context) {
        return context.getResources().getString(this.stringId);
    }
}
