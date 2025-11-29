package com.seven.movie.commonservice.operation.bean;

/* loaded from: classes10.dex */
public class CUPromote extends BaseCollectEvent {
    public static final int CUSTOMER_ID_JINCAN = 1;
    public static final int CUSTOMER_ID_PT = 3;
    public static final int CUSTOMER_ID_VX = 2;
    public static final int TYPE_CUSTOM = 4;
    public static final int TYPE_NAVIGATION = 1;
    public static final int TYPE_NOW_PROMOTE = 2;
    public static final int TYPE_PROMOTE_LINK = 5;
    public static final int TYPE_WITHDRAW = 3;
    private Integer customerId;
    private Integer sysId;
    private Integer type;

    @Override // com.seven.movie.commonservice.operation.bean.BaseCollectEvent
    protected int fetchCEventType() {
        return 10;
    }

    public CUPromote() {
    }

    public CUPromote(int i) {
        this.type = Integer.valueOf(i);
    }

    public CUPromote(int i, int i2) {
        this.type = Integer.valueOf(i);
        this.sysId = Integer.valueOf(i2);
    }

    public void recordCustom(int i) {
        this.type = 4;
        this.customerId = Integer.valueOf(i);
        record();
    }

    public int getType() {
        return this.type.intValue();
    }

    public void setType(int i) {
        this.type = Integer.valueOf(i);
    }

    public int getSysId() {
        return this.sysId.intValue();
    }

    public void setSysId(int i) {
        this.sysId = Integer.valueOf(i);
    }

    public int getCustomerId() {
        return this.customerId.intValue();
    }

    public void setCustomerId(int i) {
        this.customerId = Integer.valueOf(i);
    }
}
