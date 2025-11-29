package com.one.tomato.entity;

import android.text.TextUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.one.tomato.utils.n;
import com.tomatolive.library.utils.DateUtils;
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public class AgentOrderList {
    private List<DataBean> data;
    private String message;
    private String status;

    /* loaded from: classes.dex */
    public static class DataBean {
        private String EvaluationState;
        private String ReadStatus;
        private String agent_nickname;
        private String chat_url;
        private String comment;
        private String create_time;
        private String money;
        private String orderid;
        private String status;
        private String upload_url;
        private String userid;

        public String getAgent_nickname() {
            return this.agent_nickname;
        }

        public String getChat_url() {
            return this.chat_url;
        }

        public String getComment() {
            return this.comment;
        }

        public String getCreate_time() {
            return this.create_time;
        }

        public String getEvaluationState() {
            return this.EvaluationState;
        }

        public String getMoney() {
            return this.money;
        }

        public String getOrderid() {
            return this.orderid;
        }

        public String getParseCreate_time() {
            long j;
            if (!TextUtils.isEmpty(this.create_time)) {
                if (this.create_time.contains(InstructionFileId.DOT)) {
                    this.create_time = this.create_time.substring(0, this.create_time.indexOf(InstructionFileId.DOT));
                }
                j = Long.parseLong(this.create_time) * 1000;
            } else {
                j = System.currentTimeMillis();
            }
            return n.a(DateUtils.C_TIME_PATTON_DEFAULT, new Date(j));
        }

        public String getReadStatus() {
            return this.ReadStatus;
        }

        public String getStatus() {
            return this.status;
        }

        public String getUpload_url() {
            return this.upload_url;
        }

        public String getUserid() {
            return this.userid;
        }

        public void setAgent_nickname(String str) {
            this.agent_nickname = str;
        }

        public void setChat_url(String str) {
            this.chat_url = str;
        }

        public void setComment(String str) {
            this.comment = str;
        }

        public void setCreate_time(String str) {
            this.create_time = str;
        }

        public void setEvaluationState(String str) {
            this.EvaluationState = str;
        }

        public void setMoney(String str) {
            this.money = str;
        }

        public void setOrderid(String str) {
            this.orderid = str;
        }

        public void setReadStatus(String str) {
            this.ReadStatus = str;
        }

        public void setStatus(String str) {
            this.status = str;
        }

        public void setUpload_url(String str) {
            this.upload_url = str;
        }

        public void setUserid(String str) {
            this.userid = str;
        }
    }

    public List<DataBean> getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getStatus() {
        return this.status;
    }

    public void setData(List<DataBean> list) {
        this.data = list;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
