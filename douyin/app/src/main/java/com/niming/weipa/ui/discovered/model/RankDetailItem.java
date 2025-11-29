package com.niming.weipa.ui.discovered.model;

import androidx.annotation.Keep;
import com.niming.weipa.model.VideoInfo;
import java.util.List;

@Keep
/* loaded from: classes2.dex */
public class RankDetailItem {
    private int current_page;
    private List<DataBean> data;
    private String first_page_url;
    private int from;
    private int last_page;
    private String last_page_url;
    private String next_page_url;
    private String path;
    private int per_page;
    private Object prev_page_url;
    private int to;
    private int total;
    private String update;

    @Keep
    /* loaded from: classes2.dex */
    public static class DataBean {
        private int count;
        private String cover_oss_filename;
        private String cover_path;
        private int id;
        private int play_count;
        private String title;
        private String title_att;

        /* renamed from: top  reason: collision with root package name */
        private int f8466top;
        private int user_id;
        private VideoInfo video_model;

        public int getCount() {
            return this.count;
        }

        public String getCover_oss_filename() {
            return this.cover_oss_filename;
        }

        public String getCover_path() {
            return this.cover_path;
        }

        public int getId() {
            return this.id;
        }

        public int getPlay_count() {
            return this.play_count;
        }

        public String getTitle() {
            return this.title;
        }

        public String getTitle_att() {
            return this.title_att;
        }

        public int getTop() {
            return this.f8466top;
        }

        public int getUser_id() {
            return this.user_id;
        }

        public VideoInfo getVideo_model() {
            return this.video_model;
        }

        public void setCount(int i) {
            this.count = i;
        }

        public void setCover_oss_filename(String str) {
            this.cover_oss_filename = str;
        }

        public void setCover_path(String str) {
            this.cover_path = str;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setPlay_count(int i) {
            this.play_count = i;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public void setTitle_att(String str) {
            this.title_att = str;
        }

        public void setTop(int i) {
            this.f8466top = i;
        }

        public void setUser_id(int i) {
            this.user_id = i;
        }

        public void setVideo_model(VideoInfo videoInfo) {
            this.video_model = videoInfo;
        }
    }

    public int getCurrent_page() {
        return this.current_page;
    }

    public List<DataBean> getData() {
        return this.data;
    }

    public String getFirst_page_url() {
        return this.first_page_url;
    }

    public int getFrom() {
        return this.from;
    }

    public int getLast_page() {
        return this.last_page;
    }

    public String getLast_page_url() {
        return this.last_page_url;
    }

    public String getNext_page_url() {
        return this.next_page_url;
    }

    public String getPath() {
        return this.path;
    }

    public int getPer_page() {
        return this.per_page;
    }

    public Object getPrev_page_url() {
        return this.prev_page_url;
    }

    public int getTo() {
        return this.to;
    }

    public int getTotal() {
        return this.total;
    }

    public String getUpdate() {
        return this.update;
    }

    public void setCurrent_page(int i) {
        this.current_page = i;
    }

    public void setData(List<DataBean> list) {
        this.data = list;
    }

    public void setFirst_page_url(String str) {
        this.first_page_url = str;
    }

    public void setFrom(int i) {
        this.from = i;
    }

    public void setLast_page(int i) {
        this.last_page = i;
    }

    public void setLast_page_url(String str) {
        this.last_page_url = str;
    }

    public void setNext_page_url(String str) {
        this.next_page_url = str;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setPer_page(int i) {
        this.per_page = i;
    }

    public void setPrev_page_url(Object obj) {
        this.prev_page_url = obj;
    }

    public void setTo(int i) {
        this.to = i;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public void setUpdate(String str) {
        this.update = str;
    }
}
