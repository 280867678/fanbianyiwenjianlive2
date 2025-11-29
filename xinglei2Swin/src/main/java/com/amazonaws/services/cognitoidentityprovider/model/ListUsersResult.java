package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ListUsersResult implements Serializable {
    private String paginationToken;
    private List<UserType> users;

    public List<UserType> getUsers() {
        return this.users;
    }

    public void setUsers(Collection<UserType> collection) {
        if (collection == null) {
            this.users = null;
        } else {
            this.users = new ArrayList(collection);
        }
    }

    public ListUsersResult withUsers(UserType... userTypeArr) {
        if (getUsers() == null) {
            this.users = new ArrayList(userTypeArr.length);
        }
        for (Object add : userTypeArr) {
            this.users.add(add);
        }
        return this;
    }

    public ListUsersResult withUsers(Collection<UserType> collection) {
        setUsers(collection);
        return this;
    }

    public String getPaginationToken() {
        return this.paginationToken;
    }

    public void setPaginationToken(String str) {
        this.paginationToken = str;
    }

    public ListUsersResult withPaginationToken(String str) {
        this.paginationToken = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getUsers() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Users: ");
            stringBuilder2.append(getUsers());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPaginationToken() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PaginationToken: ");
            stringBuilder2.append(getPaginationToken());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getUsers() == null ? 0 : getUsers().hashCode()) + 31) * 31;
        if (getPaginationToken() != null) {
            i = getPaginationToken().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListUsersResult)) {
            return false;
        }
        ListUsersResult listUsersResult = (ListUsersResult) obj;
        if (((listUsersResult.getUsers() == null ? 1 : 0) ^ (getUsers() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listUsersResult.getUsers() != null && !listUsersResult.getUsers().equals(getUsers())) {
            return false;
        }
        if (((listUsersResult.getPaginationToken() == null ? 1 : 0) ^ (getPaginationToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        return listUsersResult.getPaginationToken() == null || listUsersResult.getPaginationToken().equals(getPaginationToken()) != null;
    }
}
