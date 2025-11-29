package com.one.tomato.entity;

import java.util.ArrayList;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

/* loaded from: classes.dex */
public class InteractiveBean {
    private ArrayList<MessageNoticeListBean> messageNoticeList;

    @Table(name = "MessageNoticeListBean")
    /* loaded from: classes.dex */
    public static class MessageNoticeListBean {
        @Column(name = "articleId")
        private int articleId;
        @Column(name = "commentId")
        private int commentId;
        @Column(name = "createTime")
        private String createTime;
        @Column(name = "createTimeStr")
        private String createTimeStr;
        @Column(autoGen = false, isId = true, name = "ID")
        private int id;
        @Column(name = "landlordMemberId")
        private int landlordMemberId;
        @Column(name = "memberAvatar")
        private String memberAvatar;
        @Column(name = "memberId")
        private int memberId;
        @Column(name = "memberName")
        private String memberName;
        @Column(name = "memeberId")
        private int memeberId;
        @Column(name = "myReplyContent")
        private String myReplyContent;
        @Column(name = "replyContent")
        private String replyContent;
        @Column(name = "replyId")
        private int replyId;
        @Column(name = "terminal")
        private int terminal;
        @Column(name = "type")
        private String type;
        @Column(name = "userNmae")
        private String userNmae;

        public int getArticleId() {
            return this.articleId;
        }

        public int getCommentId() {
            return this.commentId;
        }

        public String getCreateTime() {
            return this.createTime;
        }

        public String getCreateTimeStr() {
            return this.createTimeStr;
        }

        public int getId() {
            return this.id;
        }

        public int getLandlordMemberId() {
            return this.landlordMemberId;
        }

        public String getMemberAvatar() {
            return this.memberAvatar;
        }

        public int getMemberId() {
            return this.memberId;
        }

        public String getMemberName() {
            return this.memberName;
        }

        public int getMemeberId() {
            return this.memeberId;
        }

        public String getMyReplyContent() {
            return this.myReplyContent;
        }

        public String getReplyContent() {
            return this.replyContent;
        }

        public int getReplyId() {
            return this.replyId;
        }

        public int getTerminal() {
            return this.terminal;
        }

        public String getType() {
            return this.type;
        }

        public String getUserNmae() {
            return this.userNmae;
        }

        public void setArticleId(int i) {
            this.articleId = i;
        }

        public void setCommentId(int i) {
            this.commentId = i;
        }

        public void setCreateTime(String str) {
            this.createTime = str;
        }

        public void setCreateTimeStr(String str) {
            this.createTimeStr = str;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setLandlordMemberId(int i) {
            this.landlordMemberId = i;
        }

        public void setMemberAvatar(String str) {
            this.memberAvatar = str;
        }

        public void setMemberId(int i) {
            this.memberId = i;
        }

        public void setMemberName(String str) {
            this.memberName = str;
        }

        public void setMemeberId(int i) {
            this.memeberId = i;
        }

        public void setMyReplyContent(String str) {
            this.myReplyContent = str;
        }

        public void setReplyContent(String str) {
            this.replyContent = str;
        }

        public void setReplyId(int i) {
            this.replyId = i;
        }

        public void setTerminal(int i) {
            this.terminal = i;
        }

        public void setType(String str) {
            this.type = str;
        }

        public void setUserNmae(String str) {
            this.userNmae = str;
        }

        public String toString() {
            return "MessageNoticeListBean{id=" + this.id + ", articleId=" + this.articleId + ", replyId=" + this.replyId + ", replyContent='" + this.replyContent + "', memberId=" + this.memberId + ", memberName='" + this.memberName + "', memberAvatar='" + this.memberAvatar + "', type='" + this.type + "', commentId=" + this.commentId + ", terminal=" + this.terminal + ", myReplyContent='" + this.myReplyContent + "', landlordMemberId=" + this.landlordMemberId + ", memeberId=" + this.memeberId + ", createTimeStr='" + this.createTimeStr + "', createTime='" + this.createTime + "', userNmae='" + this.userNmae + "'}";
        }
    }

    public ArrayList<MessageNoticeListBean> getMessageNoticeList() {
        return this.messageNoticeList;
    }

    public void setMessageNoticeList(ArrayList<MessageNoticeListBean> arrayList) {
        this.messageNoticeList = arrayList;
    }
}
