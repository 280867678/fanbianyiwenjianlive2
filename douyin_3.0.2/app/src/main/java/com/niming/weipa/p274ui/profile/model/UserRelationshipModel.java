package com.niming.weipa.p274ui.profile.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.Serializable;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.model.UserRelationshipModel */
/* loaded from: classes2.dex */
public class UserRelationshipModel implements Serializable {
    private List<ItemBean> item;
    @JSONField(name = TtmlNode.f17438e)

    /* renamed from: p */
    private int f28290p;
    @JSONField(name = "pt")

    /* renamed from: pt */
    private int f28291pt;

    public int getPage() {
        return this.f28290p;
    }

    public void setPage(int i) {
        this.f28290p = i;
    }

    public int getPageTotal() {
        return this.f28291pt;
    }

    public void setPageTotal(int i) {
        this.f28291pt = i;
    }

    public List<ItemBean> getItem() {
        return this.item;
    }

    public void setItem(List<ItemBean> list) {
        this.item = list;
    }

    /* renamed from: com.niming.weipa.ui.profile.model.UserRelationshipModel$ItemBean */
    /* loaded from: classes2.dex */
    public static class ItemBean implements Serializable {
        private String cover_path;
        private int flag;

        /* renamed from: id */
        private int f28292id;
        private String nikename;
        private String uid;

        public int getId() {
            return this.f28292id;
        }

        public void setId(int i) {
            this.f28292id = i;
        }

        public String getNikename() {
            return this.nikename;
        }

        public void setNikename(String str) {
            this.nikename = str;
        }

        public String getCover_path() {
            return this.cover_path;
        }

        public void setCover_path(String str) {
            this.cover_path = str;
        }

        public String getUid() {
            return this.uid;
        }

        public void setUid(String str) {
            this.uid = str;
        }

        public int getFlag() {
            return this.flag;
        }

        public void setFlag(int i) {
            this.flag = i;
        }
    }
}
