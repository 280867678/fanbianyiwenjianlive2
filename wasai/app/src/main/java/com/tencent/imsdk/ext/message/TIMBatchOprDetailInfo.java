package com.tencent.imsdk.ext.message;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TIMBatchOprDetailInfo {
    private List<ErrInfo> errors = new ArrayList();
    private long failNum;
    private long succNum;

    TIMBatchOprDetailInfo(int i, int i2) {
        this.succNum = i;
        this.failNum = i2;
    }

    public long getSuccNum() {
        return this.succNum;
    }

    public long getFailNum() {
        return this.failNum;
    }

    public List<ErrInfo> getErrors() {
        return this.errors;
    }

    /* loaded from: classes.dex */
    public static class ErrInfo {
        private int errCode;
        private String errMsg;

        /* renamed from: id */
        private String f18789id;

        public ErrInfo(String str, int i, String str2) {
            this.f18789id = "";
            this.errMsg = "";
            this.f18789id = str;
            this.errCode = i;
            this.errMsg = str2;
        }

        public String getId() {
            return this.f18789id;
        }

        public int getErrCode() {
            return this.errCode;
        }

        public String getErrMsg() {
            return this.errMsg;
        }
    }
}
