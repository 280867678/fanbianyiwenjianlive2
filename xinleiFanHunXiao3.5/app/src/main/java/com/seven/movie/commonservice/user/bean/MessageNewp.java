package com.seven.movie.commonservice.user.bean;

import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.List;

/* loaded from: classes10.dex */
public class MessageNewp {
    public static final int LIKE_TO_COMMENT_ID = -10000;
    private List<InteractiveMessagesBean> interactiveMessages;
    private int lastTime;
    private List<MessagesBean> messages;

    public int getLastTime() {
        return this.lastTime;
    }

    public void setLastTime(int i) {
        this.lastTime = i;
    }

    public List<InteractiveMessagesBean> getInteractiveMessages() {
        return this.interactiveMessages;
    }

    public void setInteractiveMessages(List<InteractiveMessagesBean> list) {
        this.interactiveMessages = list;
    }

    public List<MessagesBean> getMessages() {
        return this.messages;
    }

    public void setMessages(List<MessagesBean> list) {
        this.messages = list;
    }

    /* loaded from: classes10.dex */
    public static class InteractiveMessagesBean {
        private FansAdtionsInfo additions;
        private String content;
        private int sendAvatarId;
        private String sendAvatarUrl;
        private long sendTime;
        private int sendUserId;
        private String sendUserName;
        private boolean showFans;
        private String title;
        private int videoId;
        private String videoPhotoPath;
        private int videoType;
        private Integer vipType;

        public int getUserType() {
            return SessionManager.getDefault().getVipType(this.vipType);
        }

        public FansAdtionsInfo getAdditions() {
            return this.additions;
        }

        public void setAdditions(FansAdtionsInfo fansAdtionsInfo) {
            this.additions = fansAdtionsInfo;
        }

        public String getContent() {
            return this.content;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public int getSendAvatarId() {
            return this.sendAvatarId;
        }

        public void setSendAvatarId(int i) {
            this.sendAvatarId = i;
        }

        public String getSendAvatarUrl() {
            return this.sendAvatarUrl;
        }

        public void setSendAvatarUrl(String str) {
            this.sendAvatarUrl = str;
        }

        public long getSendTime() {
            return this.sendTime;
        }

        public void setSendTime(long j) {
            this.sendTime = j;
        }

        public String getTime() {
            return TimeUtils.getHMSTime(this.sendTime * 1000);
        }

        public int getSendUserId() {
            return this.sendUserId;
        }

        public void setSendUserId(int i) {
            this.sendUserId = i;
        }

        public String getSendUserName() {
            return this.sendUserName;
        }

        public void setSendUserName(String str) {
            this.sendUserName = str;
        }

        public boolean isShowFans() {
            return this.showFans;
        }

        public void setShowFans(boolean z) {
            this.showFans = z;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public int getVideoId() {
            return this.videoId;
        }

        public void setVideoId(int i) {
            this.videoId = i;
        }

        public String getVideoPhotoPath() {
            return this.videoPhotoPath;
        }

        public void setVideoPhotoPath(String str) {
            this.videoPhotoPath = str;
        }

        public int getVideoType() {
            return this.videoType;
        }

        public void setVideoType(int i) {
            this.videoType = i;
        }
    }

    /* loaded from: classes10.dex */
    public static class MessagesBean {
        private FeedBackAdtionsInfo additions;
        private String content;
        private String noticeUrl;
        private long sendTime;
        private String title;

        public FeedBackAdtionsInfo getAdditions() {
            return this.additions;
        }

        public void setAdditions(FeedBackAdtionsInfo feedBackAdtionsInfo) {
            this.additions = feedBackAdtionsInfo;
        }

        public String getContent() {
            return this.content;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public String getNoticeUrl() {
            return this.noticeUrl;
        }

        public void setNoticeUrl(String str) {
            this.noticeUrl = str;
        }

        public long getSendTime() {
            return this.sendTime;
        }

        public String getTime() {
            return TimeUtils.getHMSTime(this.sendTime * 1000);
        }

        public void setSendTime(long j) {
            this.sendTime = j;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }
}
