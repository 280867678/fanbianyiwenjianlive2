package com.one.tomato.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TagList {
    private List<Tag> hotTagList;
    private List<Tag> randomTagList;
    private List<TagCategoryListBean> tagCategoryList;

    /* loaded from: classes.dex */
    public static class TagCategoryListBean implements Parcelable {
        public static final Parcelable.Creator<TagCategoryListBean> CREATOR = new Parcelable.Creator<TagCategoryListBean>() { // from class: com.one.tomato.entity.TagList.TagCategoryListBean.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TagCategoryListBean createFromParcel(Parcel parcel) {
                return new TagCategoryListBean(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TagCategoryListBean[] newArray(int i) {
                return new TagCategoryListBean[i];
            }
        };
        private String categoryName;
        private int id;
        private ArrayList<Tag> tagList;

        public TagCategoryListBean() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getCategoryName() {
            return this.categoryName;
        }

        public int getId() {
            return this.id;
        }

        public ArrayList<Tag> getTagList() {
            return this.tagList;
        }

        public void setCategoryName(String str) {
            this.categoryName = str;
        }

        public void setId(int i) {
            this.id = i;
        }

        public void setTagList(ArrayList<Tag> arrayList) {
            this.tagList = arrayList;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.categoryName);
            parcel.writeInt(this.id);
            parcel.writeTypedList(this.tagList);
        }

        protected TagCategoryListBean(Parcel parcel) {
            this.categoryName = parcel.readString();
            this.id = parcel.readInt();
            this.tagList = parcel.createTypedArrayList(Tag.CREATOR);
        }
    }

    public List<Tag> getHotTagList() {
        return this.hotTagList;
    }

    public List<Tag> getRandomTagList() {
        return this.randomTagList;
    }

    public List<TagCategoryListBean> getTagCategoryList() {
        return this.tagCategoryList;
    }

    public void setHotTagList(List<Tag> list) {
        this.hotTagList = list;
    }

    public void setRandomTagList(List<Tag> list) {
        this.randomTagList = list;
    }

    public void setTagCategoryList(List<TagCategoryListBean> list) {
        this.tagCategoryList = list;
    }
}
