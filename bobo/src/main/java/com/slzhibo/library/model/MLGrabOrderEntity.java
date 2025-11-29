package com.slzhibo.library.model;

import java.util.List;

public class MLGrabOrderEntity {
    public OrderQuotaEntity quota;
    public List<MLAnchorEntity> userList;

    public static class OrderQuotaEntity {
        public String dailyQuota = "0";
        public String expendQuota = "0";
    }

    public boolean isEmptyUserList() {
        List<MLAnchorEntity> list = this.userList;
        return list == null || list.isEmpty();
    }

    public String getDailyQuota() {
        OrderQuotaEntity orderQuotaEntity = this.quota;
        if (orderQuotaEntity == null) {
            return "0";
        }
        return orderQuotaEntity.dailyQuota;
    }

    public String getExpendQuota() {
        return (this.quota == null || isEmptyUserList()) ? "0" : this.quota.expendQuota;
    }
}
