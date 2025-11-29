package com.niming.weipa.ui.profile.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.android.exoplayer2.text.ttml.b;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class UserRelationshipModel implements Serializable {
    private List<ItemBean> item;
    @JSONField(name = b.p)
    private int p;
    @JSONField(name = "pt")
    private int pt;

    /* loaded from: classes2.dex */
    public static class ItemBean implements Serializable {
        private String cover_path;
        private int flag;
        private int id;
        private String nikename;
        private String uid;

        public String getCover_path() {
            return this.cover_path;
        }

        public int getFlag() {
            return this.flag;
        }

        public int getId() {
            return this.id;
        }

        public String getNikename() {
            return this.nikename;
        }

        public String getUid() {
            return this.uid;
        }

        public void setCover_path(String str) {
            this.cover_path = str;
        }

        public void setFlag(int i) {
            this.flag = i;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setNikename(String str) {
            this.nikename = str;
        }

        public void setUid(String str) {
            this.uid = str;
        }
    }

    public List<ItemBean> getItem() {
        return this.item;
    }

    public int getPage() {
        return this.p;
    }

    public int getPageTotal() {
        return this.pt;
    }

    public void setItem(List<ItemBean> list) {
        this.item = list;
    }

    public void setPage(int i) {
        this.p = i;
    }

    public void setPageTotal(int i) {
        this.pt = i;
    }
}
