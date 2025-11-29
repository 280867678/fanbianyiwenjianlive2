package com.one.tomato.entity.p079db;

import java.util.Objects;
import org.litepal.crud.LitePalSupport;

/* renamed from: com.one.tomato.entity.db.PostHotSearch */
public class PostHotSearch extends LitePalSupport {
    private String createTime;
    private String hotWord;

    /* renamed from: id */
    private int f1765id;

    public int getId() {
        return this.f1765id;
    }

    public void setId(int i) {
        this.f1765id = i;
    }

    public String getHotWord() {
        return this.hotWord;
    }

    public void setHotWord(String str) {
        this.hotWord = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PostHotSearch.class != obj.getClass()) {
            return false;
        }
        return this.hotWord.equals(((PostHotSearch) obj).hotWord);
    }

    public int hashCode() {
        return Objects.hash(this.hotWord);
    }
}
