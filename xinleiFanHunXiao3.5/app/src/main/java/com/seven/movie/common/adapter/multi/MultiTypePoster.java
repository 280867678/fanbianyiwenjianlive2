package com.seven.movie.common.adapter.multi;

import com.seven.movie.common.model.PosterHeader;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import java.util.List;

/* loaded from: classes10.dex */
public class MultiTypePoster {
    public static final int EXTRA_POSTER_TYPE_AVATAR = 1;
    public static final int EXTRA_POSTER_TYPE_AVATAR_INVALID = -1;
    public static final int EXTRA_POSTER_TYPE_HEADER_CIRCLE = 2;
    public static final int EXTRA_POSTER_TYPE_HEADER_NORMAL = 1;
    public static final int EXTRA_POSTER_TYPE_NORMAL = 1000;
    public static final int EXTRA_POSTER_TYPE_POSTER_MOVIE = 10;
    public static final int EXTRA_POSTER_TYPE_POSTER_MOVIE_AD_FLOW = 13;
    public static final int EXTRA_POSTER_TYPE_POSTER_MOVIE_AD_GROUP = 12;
    public static final int EXTRA_POSTER_TYPE_POSTER_MOVIE_AD_TOP = 11;
    public static final int MULTI_TYPE_POSTER_AVATAR = 4;
    public static final int MULTI_TYPE_POSTER_BANNER = 1;
    public static final int MULTI_TYPE_POSTER_HEADER = 2;
    public static final int MULTI_TYPE_POSTER_LINE = 5;
    public static final int MULTI_TYPE_POSTER_MOVIE = 3;
    public static final int MULTI_TYPE_POSTER_NONE = 0;
    public static final int PREVIOUS_TYPE_FIRST = 10000;
    public static final int PREVIOUS_TYPE_LAST = 10001;
    private Object data;
    private int extraType = 10;
    private int groupCount;
    private boolean isLastLine;
    private int posterType;
    private int previousType;

    public int getGroupCount() {
        return this.groupCount;
    }

    public void setGroupCount(int i) {
        this.groupCount = i;
    }

    public int getPosterType() {
        return this.posterType;
    }

    public void setPosterType(int i) {
        this.posterType = i;
    }

    public Object getData() {
        return this.data;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public List<PBootADs> getPosterBanner() {
        Object obj = this.data;
        if (obj != null && (obj instanceof List)) {
            return (List) obj;
        }
        return null;
    }

    public PosterInfo getPosterMovie() {
        Object obj = this.data;
        if (obj != null && (obj instanceof PosterInfo)) {
            return (PosterInfo) obj;
        }
        return null;
    }

    public PosterHeader getPosterHeader() {
        Object obj = this.data;
        if (obj != null && (obj instanceof PosterHeader)) {
            return (PosterHeader) obj;
        }
        return null;
    }

    public PBootADs getPosterAD() {
        Object obj = this.data;
        if (obj != null && (obj instanceof PBootADs)) {
            return (PBootADs) obj;
        }
        return null;
    }

    public int getLineDp() {
        Object obj = this.data;
        if (obj == null) {
            return 0;
        }
        try {
            return ((Integer) obj).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int getExtraType() {
        return this.extraType;
    }

    public void setExtraType(int i) {
        this.extraType = i;
    }

    public boolean isLastLine() {
        return this.isLastLine;
    }

    public void setLastLine(boolean z) {
        this.isLastLine = z;
    }

    public int getPreviousType() {
        return this.previousType;
    }

    public void setPreviousType(int i) {
        this.previousType = i;
    }

    public String toString() {
        return "MultiTypePoster{posterType=" + this.posterType + ", groupCount=" + this.groupCount + ", isLastLine=" + this.isLastLine + ", extraType=" + this.extraType + ", previousType=" + this.previousType + ", data=" + this.data + '}';
    }
}
