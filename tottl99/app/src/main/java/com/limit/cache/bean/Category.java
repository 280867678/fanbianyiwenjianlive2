package com.limit.cache.bean;

import java.util.Objects;

/* loaded from: classes.dex */
public class Category implements Comparable<Category> {

    /* renamed from: id */
    private int f20677id;
    private String sort;
    private String title;
    private int type;

    @Override // java.lang.Comparable
    public int compareTo(Category category) {
        try {
            return Integer.parseInt(category.getSort()) - Integer.parseInt(getSort());
        } catch (Exception unused) {
            return 0;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Category category = (Category) obj;
        return this.f20677id == category.f20677id && Objects.equals(Integer.valueOf(this.type), Integer.valueOf(category.type)) && Objects.equals(this.title, category.title);
    }

    public int getId() {
        return this.f20677id;
    }

    public String getSort() {
        return this.sort;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f20677id), Integer.valueOf(this.type), this.title);
    }

    public void setId(int i) {
        this.f20677id = i;
    }

    public void setSort(String str) {
        this.sort = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "Category{id=" + this.f20677id + ", type='" + this.type + "', title='" + this.title + "', sort='" + this.sort + "'}";
    }
}
