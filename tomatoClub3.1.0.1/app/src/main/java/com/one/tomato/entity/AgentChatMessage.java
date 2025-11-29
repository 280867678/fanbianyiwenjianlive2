package com.one.tomato.entity;

import android.text.TextUtils;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.one.tomato.utils.n;
import com.tomatolive.library.utils.DateUtils;
import java.util.ArrayList;
import java.util.Date;

/* loaded from: classes.dex */
public class AgentChatMessage {
    private String cmd;
    private ArrayList<MessageBean> message;
    private int status;

    /* loaded from: classes.dex */
    public static class MessageBean {
        private String cmd;
        private int index;
        private boolean isLocalPic;
        private MessageDetail msg;
        private String reader;
        private String session_id;
        private int status;
        private String time;
        private int type;
        private String uname;
        private int userid;

        /* loaded from: classes.dex */
        public static class MessageDetail {
            private String account;
            private String bankname;
            private Object content;
            private int height;
            private ArrayList<PayMoBanBean> list;
            private String mobilephone;
            private String money;
            private String nickname;
            private String qrcode;
            private String style;
            private String target;
            private String title;
            private String tplname;
            private String uname;
            private int width;

            public String getAccount() {
                return this.account;
            }

            public String getBankname() {
                return this.bankname;
            }

            public Object getContent() {
                return this.content;
            }

            public int getHeight() {
                return this.height;
            }

            public ArrayList<PayMoBanBean> getList() {
                return this.list;
            }

            public String getMobilephone() {
                return this.mobilephone;
            }

            public String getMoney() {
                return this.money;
            }

            public String getNickname() {
                return this.nickname;
            }

            public String getQrcode() {
                return this.qrcode;
            }

            public String getStyle() {
                return this.style;
            }

            public String getTarget() {
                return this.target;
            }

            public String getTitle() {
                return this.title;
            }

            public String getTplname() {
                return this.tplname;
            }

            public String getUname() {
                return this.uname;
            }

            public int getWidth() {
                return this.width;
            }

            public void setAccount(String str) {
                this.account = str;
            }

            public void setBankname(String str) {
                this.bankname = str;
            }

            public void setContent(Object obj) {
                this.content = obj;
            }

            public void setHeight(int i) {
                this.height = i;
            }

            public void setList(ArrayList<PayMoBanBean> arrayList) {
                this.list = arrayList;
            }

            public void setMobilephone(String str) {
                this.mobilephone = str;
            }

            public void setMoney(String str) {
                this.money = str;
            }

            public void setNickname(String str) {
                this.nickname = str;
            }

            public void setQrcode(String str) {
                this.qrcode = str;
            }

            public void setStyle(String str) {
                this.style = str;
            }

            public void setTarget(String str) {
                this.target = str;
            }

            public void setTitle(String str) {
                this.title = str;
            }

            public void setTplname(String str) {
                this.tplname = str;
            }

            public void setUname(String str) {
                this.uname = str;
            }

            public void setWidth(int i) {
                this.width = i;
            }
        }

        public String getCmd() {
            return this.cmd;
        }

        public int getIndex() {
            return this.index;
        }

        public MessageDetail getMsg() {
            return this.msg;
        }

        public String getParseTime() {
            long j;
            if (!TextUtils.isEmpty(this.time)) {
                if (this.time.contains(InstructionFileId.DOT)) {
                    this.time = this.time.substring(0, this.time.indexOf(InstructionFileId.DOT));
                }
                j = Long.parseLong(this.time) * 1000;
            } else {
                j = System.currentTimeMillis();
            }
            return n.a(DateUtils.C_TIME_PATTON_DEFAULT, new Date(j));
        }

        public String getReader() {
            return this.reader;
        }

        public String getSession_id() {
            return this.session_id;
        }

        public int getStatus() {
            return this.status;
        }

        public String getTime() {
            return this.time;
        }

        public long getTimeMillis() {
            if (TextUtils.isEmpty(this.time)) {
                return System.currentTimeMillis();
            }
            if (this.time.contains(InstructionFileId.DOT)) {
                this.time = this.time.substring(0, this.time.indexOf(InstructionFileId.DOT));
            }
            return Long.parseLong(this.time) * 1000;
        }

        public int getType() {
            return this.type;
        }

        public String getUname() {
            return this.uname;
        }

        public int getUserid() {
            return this.userid;
        }

        public boolean isLocalPic() {
            return this.isLocalPic;
        }

        public void setCmd(String str) {
            this.cmd = str;
        }

        public void setIndex(int i) {
            this.index = i;
        }

        public void setLocalPic(boolean z) {
            this.isLocalPic = z;
        }

        public void setMsg(MessageDetail messageDetail) {
            this.msg = messageDetail;
        }

        public void setReader(String str) {
            this.reader = str;
        }

        public void setSession_id(String str) {
            this.session_id = str;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setTime(String str) {
            this.time = str;
        }

        public void setType(int i) {
            this.type = i;
        }

        public void setUname(String str) {
            this.uname = str;
        }

        public void setUserid(int i) {
            this.userid = i;
        }
    }

    /* loaded from: classes.dex */
    public static class PayMoBanBean {
        private int id;
        private String tplname;
        private String type;

        public int getId() {
            return this.id;
        }

        public String getTplname() {
            return this.tplname;
        }

        public String getType() {
            return this.type;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setTplname(String str) {
            this.tplname = str;
        }

        public void setType(String str) {
            this.type = str;
        }
    }

    public String getCmd() {
        return this.cmd;
    }

    public ArrayList<MessageBean> getMessage() {
        return this.message;
    }

    public int getStatus() {
        return this.status;
    }

    public void setCmd(String str) {
        this.cmd = str;
    }

    public void setMessage(ArrayList<MessageBean> arrayList) {
        this.message = arrayList;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
