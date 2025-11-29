package com.seven.movie.pay.mvp.model.entity.rep;

import java.util.List;

/* loaded from: classes2.dex */
public class FindAuditRecordp {
    private List<AuditDataBean> auditData;
    private String balance;
    private String nonUseAmount;
    private String unUseAmount;
    private String useAmount;

    public String getUnUseAmount() {
        return this.unUseAmount;
    }

    public void setUnUseAmount(String str) {
        this.unUseAmount = str;
    }

    public String getBalance() {
        return this.balance;
    }

    public void setBalance(String str) {
        this.balance = str;
    }

    public String getNonUseAmount() {
        return this.nonUseAmount;
    }

    public void setNonUseAmount(String str) {
        this.nonUseAmount = str;
    }

    public String getUseAmount() {
        return this.useAmount;
    }

    public void setUseAmount(String str) {
        this.useAmount = str;
    }

    public List<AuditDataBean> getAuditData() {
        return this.auditData;
    }

    public void setAuditData(List<AuditDataBean> list) {
        this.auditData = list;
    }

    /* loaded from: classes2.dex */
    public static class AuditDataBean {
        private String auditAmount;
        private String auditState;
        private String creditAmount;
        private String useAuditAmount;

        public String getAuditAmount() {
            return this.auditAmount;
        }

        public void setAuditAmount(String str) {
            this.auditAmount = str;
        }

        public String getAuditState() {
            return this.auditState;
        }

        public void setAuditState(String str) {
            this.auditState = str;
        }

        public String getCreditAmount() {
            return this.creditAmount;
        }

        public void setCreditAmount(String str) {
            this.creditAmount = str;
        }

        public String getUseAuditAmount() {
            return this.useAuditAmount;
        }

        public void setUseAuditAmount(String str) {
            this.useAuditAmount = str;
        }
    }
}
