package com.niming.weipa.model;

import android.text.TextUtils;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class TabListModel implements Serializable {
    public static final int TAB_INDEX_TYPE_GAME = 3;
    public static final int TAB_INDEX_TYPE_H5 = 2;
    public static final int TAB_INDEX_TYPE_MODEL = 1;
    public static final int TAB_OTHER_TYPE_DIAMOND = 2;
    public static final int TAB_OTHER_TYPE_GAME = 2;
    public static final int TAB_OTHER_TYPE_H5 = 1;
    public static final int TAB_OTHER_TYPE_MODEL = 3;
    public static final int TAB_OTHER_TYPE_VIP = 1;
    private String background;
    private String backup_background;
    private String backup_highlight_font;
    private String backup_small_font;
    private String cover;
    private String cover_link;
    private String created_at;
    private String highlight_font;

    /* renamed from: id */
    private int f29329id;
    private String small_font;
    private int sort;
    private String title;
    private int type;
    private String updated_at;
    private String url;

    public String getBackup_highlight_font() {
        return this.backup_highlight_font;
    }

    public void setBackup_highlight_font(String str) {
        this.backup_highlight_font = str;
    }

    public String getBackup_small_font() {
        return this.backup_small_font;
    }

    public void setBackup_small_font(String str) {
        this.backup_small_font = str;
    }

    public String getBackup_background() {
        return this.backup_background;
    }

    public void setBackup_background(String str) {
        this.backup_background = str;
    }

    public int getId() {
        return this.f29329id;
    }

    public void setId(int i) {
        this.f29329id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getBackground() {
        return TextUtils.isEmpty(this.background) ? "#100E1E" : this.background;
    }

    public void setBackground(String str) {
        this.background = str;
    }

    public String getHighlight_font() {
        return TextUtils.isEmpty(this.highlight_font) ? "#FFFFFF" : this.highlight_font;
    }

    public void setHighlight_font(String str) {
        this.highlight_font = str;
    }

    public String getSmall_font() {
        return TextUtils.isEmpty(this.small_font) ? "#99FFFFFF" : this.small_font;
    }

    public void setSmall_font(String str) {
        this.small_font = str;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getCover_link() {
        return this.cover_link;
    }

    public void setCover_link(String str) {
        this.cover_link = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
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
}
