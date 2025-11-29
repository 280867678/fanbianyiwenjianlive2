package com.one.tomato.entity;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes.dex */
public class CircleDetail implements Serializable {
    private static final long serialVersionUID = 3522793922709549814L;
    private int articleCount;
    private String backgroundImage;
    private String brief;
    private String categoryName;
    private int followCount;
    private int followFlag;
    private int groupNoticeId;
    private int id;
    private String logo = "";
    private String name;
    private String noticeContent;
    private String noticeTime;
    private String noticeTitle;
    private int official;
    private PostList topArticle;
    private List<MemberList> userList;

    public CircleDetail() {
    }

    public int getArticleCount() {
        return this.articleCount;
    }

    public String getBackgroundImage() {
        return this.backgroundImage;
    }

    public String getBrief() {
        return this.brief;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public int getFollowCount() {
        return this.followCount;
    }

    public int getFollowFlag() {
        return this.followFlag;
    }

    public int getGroupNoticeId() {
        return this.groupNoticeId;
    }

    public int getId() {
        return this.id;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public String getNoticeContent() {
        return this.noticeContent;
    }

    public String getNoticeTime() {
        return this.noticeTime;
    }

    public String getNoticeTitle() {
        return this.noticeTitle;
    }

    public int getOfficial() {
        return this.official;
    }

    public PostList getTopArticle() {
        return this.topArticle;
    }

    public List<MemberList> getUserList() {
        return this.userList;
    }

    public void setArticleCount(int i) {
        this.articleCount = i;
    }

    public void setBackgroundImage(String str) {
        this.backgroundImage = str;
    }

    public void setBrief(String str) {
        this.brief = str;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public void setFollowCount(int i) {
        this.followCount = i;
    }

    public void setFollowFlag(int i) {
        this.followFlag = i;
    }

    public void setGroupNoticeId(int i) {
        this.groupNoticeId = i;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNoticeContent(String str) {
        this.noticeContent = str;
    }

    public void setNoticeTime(String str) {
        this.noticeTime = str;
    }

    public void setNoticeTitle(String str) {
        this.noticeTitle = str;
    }

    public void setOfficial(int i) {
        this.official = i;
    }

    public void setTopArticle(PostList postList) {
        this.topArticle = postList;
    }

    public void setUserList(List<MemberList> list) {
        this.userList = list;
    }

    public CircleDetail(int i) {
        this.id = i;
    }
}
