package com.niming.weipa.p274ui.discovered.model;

import androidx.annotation.Keep;
import com.niming.weipa.model.VideoInfo;
import java.util.List;

@Keep
/* renamed from: com.niming.weipa.ui.discovered.model.RankDetailItem */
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

    /* renamed from: to */
    private int f27166to;
    private int total;
    private String update;

    public int getCurrent_page() {
        return this.current_page;
    }

    public void setCurrent_page(int i) {
        this.current_page = i;
    }

    public String getFirst_page_url() {
        return this.first_page_url;
    }

    public void setFirst_page_url(String str) {
        this.first_page_url = str;
    }

    public int getFrom() {
        return this.from;
    }

    public void setFrom(int i) {
        this.from = i;
    }

    public int getLast_page() {
        return this.last_page;
    }

    public void setLast_page(int i) {
        this.last_page = i;
    }

    public String getLast_page_url() {
        return this.last_page_url;
    }

    public void setLast_page_url(String str) {
        this.last_page_url = str;
    }

    public String getNext_page_url() {
        return this.next_page_url;
    }

    public void setNext_page_url(String str) {
        this.next_page_url = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public int getPer_page() {
        return this.per_page;
    }

    public void setPer_page(int i) {
        this.per_page = i;
    }

    public Object getPrev_page_url() {
        return this.prev_page_url;
    }

    public void setPrev_page_url(Object obj) {
        this.prev_page_url = obj;
    }

    public int getTo() {
        return this.f27166to;
    }

    public void setTo(int i) {
        this.f27166to = i;
    }

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public String getUpdate() {
        return this.update;
    }

    public void setUpdate(String str) {
        this.update = str;
    }

    public List<DataBean> getData() {
        return this.data;
    }

    public void setData(List<DataBean> list) {
        this.data = list;
    }

    @Keep
    /* renamed from: com.niming.weipa.ui.discovered.model.RankDetailItem$DataBean */
    /* loaded from: classes2.dex */
    public static class DataBean {
        private int count;
        private String cover_oss_filename;
        private String cover_path;

        /* renamed from: id */
        private int f27167id;
        private int play_count;
        private String title;
        private String title_att;

        /* renamed from: top  reason: collision with root package name */
        private int f34671top;
        private int user_id;
        private VideoInfo video_model;

        public int getCount() {
            return this.count;
        }

        public void setCount(int i) {
            this.count = i;
        }

        public int getId() {
            return this.f27167id;
        }

        public void setId(int i) {
            this.f27167id = i;
        }

        public String getTitle() {
            return this.title;
        }

        public void setTitle(String str) {
            this.title = str;
        }

        public String getTitle_att() {
            return this.title_att;
        }

        public void setTitle_att(String str) {
            this.title_att = str;
        }

        public String getCover_path() {
            return this.cover_path;
        }

        public void setCover_path(String str) {
            this.cover_path = str;
        }

        public String getCover_oss_filename() {
            return this.cover_oss_filename;
        }

        public void setCover_oss_filename(String str) {
            this.cover_oss_filename = str;
        }

        public int getUser_id() {
            return this.user_id;
        }

        public void setUser_id(int i) {
            this.user_id = i;
        }

        public int getPlay_count() {
            return this.play_count;
        }

        public void setPlay_count(int i) {
            this.play_count = i;
        }

        public int getTop() {
            return this.f34671top;
        }

        public void setTop(int i) {
            this.f34671top = i;
        }

        public VideoInfo getVideo_model() {
            return this.video_model;
        }

        public void setVideo_model(VideoInfo videoInfo) {
            this.video_model = videoInfo;
        }
    }
}
