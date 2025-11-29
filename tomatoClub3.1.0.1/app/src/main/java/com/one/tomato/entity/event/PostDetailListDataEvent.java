package com.one.tomato.entity.event;

import com.one.tomato.entity.PostList;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class PostDetailListDataEvent {
    private int category;
    private boolean isShow;
    private ArrayList<PostList> list;
    private int pageNo;
    private PostList postList;
    private int postion;

    public int getCategory() {
        return this.category;
    }

    public ArrayList<PostList> getList() {
        return this.list;
    }

    public int getPageNo() {
        return this.pageNo;
    }

    public PostList getPostList() {
        return this.postList;
    }

    public int getPostion() {
        return this.postion;
    }

    public boolean isShow() {
        return this.isShow;
    }

    public void setCategory(int i) {
        this.category = i;
    }

    public void setList(ArrayList<PostList> arrayList) {
        this.list = arrayList;
    }

    public void setPageNo(int i) {
        this.pageNo = i;
    }

    public void setPostList(PostList postList) {
        this.postList = postList;
    }

    public void setPostion(int i) {
        this.postion = i;
    }

    public void setShow(boolean z) {
        this.isShow = z;
    }
}
