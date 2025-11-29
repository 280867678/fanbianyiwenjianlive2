package com.one.cucumber.entity.rank;

import com.one.cucumber.entity.AddressBean;

/* loaded from: classes4.dex */
public class RankSmallBean extends RankBigBean {
    public RankSmallBean(int i, String str, String str2, String str3, String str4, int i2, String str5, int i3, int i4) {
        super(i, str, str2, str3, str4, i2, str5, i3, i4);
        setType(3);
    }

    public RankSmallBean(int i, String str, int i2, String str2, int i3, int i4, AddressBean addressBean) {
        super(i, str, i2, str2, i3, i4, addressBean);
        setType(3);
    }

    public RankBigBean copyToBig() {
        return new RankBigBean(getRankNumber(), getTitle(), getLeftTopText(), getLeftBottomText(), getRightBottomText(), getArrow(), getImg(), getMovId(), getVipFlag());
    }
}
