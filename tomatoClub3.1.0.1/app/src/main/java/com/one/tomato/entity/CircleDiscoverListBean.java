package com.one.tomato.entity;

import com.one.tomato.entity.db.AdPage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes.dex */
public class CircleDiscoverListBean implements Serializable {
    private static final long serialVersionUID = -3940367040132976001L;
    public int articleCount;
    public ArrayList<PostList> articleList;
    public ArrayList<AdPage> bannerImages;
    public String brief;
    public int categoryId;
    public String categoryName;
    public int followCount;
    public int followFlag;
    public int groupId;
    public String groupImage;
    public String groupName;
    public boolean isAdBanner;
    public int official;
    public int textFlag;
    public ArrayList<MemberList> userList;

    public CircleDiscoverListBean() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && CircleDiscoverListBean.class == obj.getClass() && this.groupId == ((CircleDiscoverListBean) obj).groupId;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.groupId));
    }

    public CircleDiscoverListBean(int i) {
        this.groupId = i;
    }
}
