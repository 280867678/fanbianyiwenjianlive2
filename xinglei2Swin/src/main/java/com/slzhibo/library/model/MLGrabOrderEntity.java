package com.slzhibo.library.model;

import java.util.List;

public class MLGrabOrderEntity {
    public OrderQuotaEntity quota;
    public List<MLAnchorEntity> userList;

    public static class OrderQuotaEntity {
        public String dailyQuota;
        public String expendQuota;

        public OrderQuotaEntity() {
            String str = "0";
            this.dailyQuota = str;
            this.expendQuota = str;
        }
    }

    public boolean isEmptyUserList() {
        List list = this.userList;
        if (list != null) {
            if (!list.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public String getDailyQuota() {
        OrderQuotaEntity orderQuotaEntity = this.quota;
        if (orderQuotaEntity == null) {
            return "0";
        }
        return orderQuotaEntity.dailyQuota;
    }

    public String getExpendQuota() {
        if (this.quota != null) {
            if (!isEmptyUserList()) {
                return this.quota.expendQuota;
            }
        }
        return "0";
    }
}
