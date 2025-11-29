package com.slzhibo.library.model;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;

public class IconEntity {
    public Drawable guardDrawable;
    public Drawable nobilityDrawable;
    public Drawable roleDrawable;
    public List<String> urls;
    public Drawable userGradeDrawable;
    public String value = "";
    public Drawable weekStarDrawable;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IconEntity{value='");
        stringBuilder.append(this.value);
        stringBuilder.append('\'');
        stringBuilder.append(", roleDrawable=");
        stringBuilder.append(this.roleDrawable);
        stringBuilder.append(", guardDrawable=");
        stringBuilder.append(this.guardDrawable);
        stringBuilder.append(", userGradeDrawable=");
        stringBuilder.append(this.userGradeDrawable);
        stringBuilder.append(", nobilityDrawable=");
        stringBuilder.append(this.nobilityDrawable);
        stringBuilder.append(", urls=");
        stringBuilder.append(this.urls);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public List<String> getMarkUrls() {
        List<String> list = this.urls;
        return list == null ? new ArrayList() : list;
    }
}
