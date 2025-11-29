package com.niming.weipa.model;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

@Keep
/* loaded from: classes2.dex */
public class VideoInfo implements Serializable {
    public static final int CHECK_STATUS_FAILED = -1;
    public static final int CHECK_STATUS_SUCCESS = 1;
    public static final int CHECK_STATUS_WAITING = 0;
    private int check;
    private int coins;
    @JSONField(name = "comment_count")
    private int comment_count;
    @JSONField(name = "cover_path")
    private String cover_path;

    /* renamed from: id */
    private String f27061id;
    private int is_coins;
    private List<MagicModel> keys;
    @JSONField(name = "play_count")
    private int play_count;
    @JSONField(name = "play_url_m3u8")
    private String play_url_m3u8;
    private String play_url_m3u8_short;
    @JSONField(name = "play_url_mp4")
    private String play_url_mp4;
    private int recommend;
    @JSONField(name = "recommend_count")
    private int recommend_count;
    private String title;
    private Topic topic;
    private VideoUserData user;
    @JSONField(name = "view_flag")
    private boolean view_flag;

    public int getCoins() {
        return this.coins;
    }

    public void setCoins(int i) {
        this.coins = i;
    }

    public boolean isIs_coins() {
        return this.is_coins == 1;
    }

    public void setIs_coins(int i) {
        this.is_coins = i;
    }

    public Topic getTopic() {
        return this.topic;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

    public VideoUserData getUser() {
        return this.user;
    }

    public void setUser(VideoUserData videoUserData) {
        this.user = videoUserData;
    }

    public String getId() {
        return this.f27061id;
    }

    public void setId(String str) {
        this.f27061id = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getCoverPath() {
        return this.cover_path;
    }

    public void setCoverPath(String str) {
        this.cover_path = str;
    }

    public int getPlayCount() {
        return this.play_count;
    }

    public void setPlayCount(int i) {
        this.play_count = i;
    }

    public String getPlayUrlMp4() {
        return this.play_url_mp4;
    }

    public void setPlayUrlMp4(String str) {
        this.play_url_mp4 = str;
    }

    public boolean isRecommend() {
        return this.recommend > 0;
    }

    public void setRecommend(boolean z) {
        this.recommend = z ? 1 : 0;
    }

    public String getPlay_url_m3u8_short() {
        return this.play_url_m3u8_short;
    }

    public void setPlay_url_m3u8_short(String str) {
        this.play_url_m3u8_short = str;
    }

    public int getRecommendCount() {
        return this.recommend_count;
    }

    public void setRecommendCount(int i) {
        this.recommend_count = i;
    }

    public int getCommentCount() {
        return this.comment_count;
    }

    public void setCommentCount(int i) {
        this.comment_count = i;
    }

    public boolean isViewFlag() {
        return this.view_flag;
    }

    public void setViewFlag(boolean z) {
        this.view_flag = z;
    }

    public List<MagicModel> getKeys() {
        return this.keys;
    }

    public String getPlayUrlM3u8() {
        return this.play_url_m3u8;
    }

    public void setPlayUrlM3u8(String str) {
        this.play_url_m3u8 = str;
    }

    public void setKeys(List<MagicModel> list) {
        this.keys = list;
    }

    public int getCheck() {
        return this.check;
    }

    public void setCheck(int i) {
        this.check = i;
    }

    @Keep
    /* loaded from: classes2.dex */
    public static class Topic implements Serializable {
        private int check;
        private String content;
        private String created_at;
        private Object deleted_at;

        /* renamed from: id */
        private int f27062id;
        private int is_top;
        private int like;
        private String resource;
        private TopicBean topic;
        private int topic_id;
        private int type;
        private String updated_at;
        private int user_id;
        private int video_id;

        public int getId() {
            return this.f27062id;
        }

        public void setId(int i) {
            this.f27062id = i;
        }

        public int getTopic_id() {
            return this.topic_id;
        }

        public void setTopic_id(int i) {
            this.topic_id = i;
        }

        public int getUser_id() {
            return this.user_id;
        }

        public void setUser_id(int i) {
            this.user_id = i;
        }

        public String getResource() {
            return this.resource;
        }

        public void setResource(String str) {
            this.resource = str;
        }

        public int getVideo_id() {
            return this.video_id;
        }

        public void setVideo_id(int i) {
            this.video_id = i;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i) {
            this.type = i;
        }

        public String getContent() {
            return this.content;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public int getLike() {
            return this.like;
        }

        public void setLike(int i) {
            this.like = i;
        }

        public int getIs_top() {
            return this.is_top;
        }

        public void setIs_top(int i) {
            this.is_top = i;
        }

        public int getCheck() {
            return this.check;
        }

        public void setCheck(int i) {
            this.check = i;
        }

        public String getCreated_at() {
            return this.created_at;
        }

        public void setCreated_at(String str) {
            this.created_at = str;
        }

        public String getUpdated_at() {
            return this.updated_at;
        }

        public void setUpdated_at(String str) {
            this.updated_at = str;
        }

        public Object getDeleted_at() {
            return this.deleted_at;
        }

        public void setDeleted_at(Object obj) {
            this.deleted_at = obj;
        }

        public TopicBean getTopic() {
            return this.topic;
        }

        public void setTopic(TopicBean topicBean) {
            this.topic = topicBean;
        }
    }
}
