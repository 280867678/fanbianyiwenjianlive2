package com.lingrui.app.entity;

import java.util.List;

/* loaded from: classes6.dex */
public class IndexVideo {
    private boolean has_more;
    private int id;
    private int more_req_type;
    private String more_text;
    private String name;
    private int type_id;
    private List<VlistBean> vlist;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getType_id() {
        return this.type_id;
    }

    public void setType_id(int i) {
        this.type_id = i;
    }

    public int getMore_req_type() {
        return this.more_req_type;
    }

    public void setMore_req_type(int i) {
        this.more_req_type = i;
    }

    public String getMore_text() {
        return this.more_text;
    }

    public void setMore_text(String str) {
        this.more_text = str;
    }

    public boolean isHas_more() {
        return this.has_more;
    }

    public void setHas_more(boolean z) {
        this.has_more = z;
    }

    public List<VlistBean> getVlist() {
        return this.vlist;
    }

    public void setVlist(List<VlistBean> list) {
        this.vlist = list;
    }

    /* loaded from: classes6.dex */
    public static class VlistBean {
        private int type_id;
        private int vod_id;
        private String vod_name;
        private String vod_pic;
        private String vod_pic_slide;
        private String vod_remarks;
        private String vod_time_add;

        public int getVod_id() {
            return this.vod_id;
        }

        public void setVod_id(int i) {
            this.vod_id = i;
        }

        public String getVod_name() {
            return this.vod_name;
        }

        public void setVod_name(String str) {
            this.vod_name = str;
        }

        public String getVod_pic() {
            return this.vod_pic;
        }

        public void setVod_pic(String str) {
            this.vod_pic = str;
        }

        public int getType_id() {
            return this.type_id;
        }

        public void setType_id(int i) {
            this.type_id = i;
        }

        public String getVod_remarks() {
            return this.vod_remarks;
        }

        public void setVod_remarks(String str) {
            this.vod_remarks = str;
        }

        public String getVod_time_add() {
            return this.vod_time_add;
        }

        public void setVod_time_add(String str) {
            this.vod_time_add = str;
        }

        public String getVod_pic_slide() {
            return this.vod_pic_slide;
        }

        public void setVod_pic_slide(String str) {
            this.vod_pic_slide = str;
        }

        public String toString() {
            return "VlistBean{vod_id=" + this.vod_id + ", vod_name='" + this.vod_name + "', vod_pic='" + this.vod_pic + "', type_id=" + this.type_id + ", vod_remarks='" + this.vod_remarks + "', vod_time_add='" + this.vod_time_add + "', vod_pic_slide='" + this.vod_pic_slide + "'}";
        }
    }

    public String toString() {
        return "IndexVideo{id=" + this.id + ", name='" + this.name + "', type_id=" + this.type_id + ", more_req_type=" + this.more_req_type + ", more_text='" + this.more_text + "', has_more=" + this.has_more + ", vlist=" + this.vlist + '}';
    }
}
