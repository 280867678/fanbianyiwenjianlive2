package com.tomatolive.library.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class OnLineUsersEntity implements Serializable {
    private List<UserEntity> list;
    private int popularity;

    public int getTotalCount() {
        return this.popularity;
    }

    public List<UserEntity> getUserEntityList() {
        return this.list;
    }

    public void setTotalCount(int i) {
        this.popularity = i;
    }

    public void setUserEntitieList(List<UserEntity> list) {
        this.list = list;
    }
}
