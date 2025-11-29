package com.cxw.hv_mmsh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class AvNavEntity extends ArrayList<AvNavEntityItem> {

    /* loaded from: classes5.dex */
    public static final class AvNavEntityItem {
        public final int classifyId;
        public final String classifyTitle;
        public final String createdAt;

        /* renamed from: id */
        public final String f790id;
        public final int sortNum;
        public final int type;
        public final String updatedAt;
        public final int videoNum;

        public AvNavEntityItem(int i, String str, String str2, String str3, int i2, int i3, String str4, int i4) {
            C1907tw.OooO0o0(str, "classifyTitle");
            C1907tw.OooO0o0(str2, "createdAt");
            C1907tw.OooO0o0(str3, "id");
            C1907tw.OooO0o0(str4, "updatedAt");
            this.classifyId = i;
            this.classifyTitle = str;
            this.createdAt = str2;
            this.f790id = str3;
            this.sortNum = i2;
            this.type = i3;
            this.updatedAt = str4;
            this.videoNum = i4;
        }

        public final int component1() {
            return this.classifyId;
        }

        public final String component2() {
            return this.classifyTitle;
        }

        public final String component3() {
            return this.createdAt;
        }

        public final String component4() {
            return this.f790id;
        }

        public final int component5() {
            return this.sortNum;
        }

        public final int component6() {
            return this.type;
        }

        public final String component7() {
            return this.updatedAt;
        }

        public final int component8() {
            return this.videoNum;
        }

        public final AvNavEntityItem copy(int i, String str, String str2, String str3, int i2, int i3, String str4, int i4) {
            C1907tw.OooO0o0(str, "classifyTitle");
            C1907tw.OooO0o0(str2, "createdAt");
            C1907tw.OooO0o0(str3, "id");
            C1907tw.OooO0o0(str4, "updatedAt");
            return new AvNavEntityItem(i, str, str2, str3, i2, i3, str4, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AvNavEntityItem)) {
                return false;
            }
            AvNavEntityItem avNavEntityItem = (AvNavEntityItem) obj;
            return this.classifyId == avNavEntityItem.classifyId && C1907tw.OooO00o(this.classifyTitle, avNavEntityItem.classifyTitle) && C1907tw.OooO00o(this.createdAt, avNavEntityItem.createdAt) && C1907tw.OooO00o(this.f790id, avNavEntityItem.f790id) && this.sortNum == avNavEntityItem.sortNum && this.type == avNavEntityItem.type && C1907tw.OooO00o(this.updatedAt, avNavEntityItem.updatedAt) && this.videoNum == avNavEntityItem.videoNum;
        }

        public final int getClassifyId() {
            return this.classifyId;
        }

        public final String getClassifyTitle() {
            return this.classifyTitle;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final String getId() {
            return this.f790id;
        }

        public final int getSortNum() {
            return this.sortNum;
        }

        public final int getType() {
            return this.type;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final int getVideoNum() {
            return this.videoNum;
        }

        public int hashCode() {
            int i = this.classifyId * 31;
            String str = this.classifyTitle;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.createdAt;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f790id;
            int hashCode3 = (((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.sortNum) * 31) + this.type) * 31;
            String str4 = this.updatedAt;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return ((hashCode3 + i2) * 31) + this.videoNum;
        }

        public String toString() {
            return "AvNavEntityItem(classifyId=" + this.classifyId + ", classifyTitle=" + this.classifyTitle + ", createdAt=" + this.createdAt + ", id=" + this.f790id + ", sortNum=" + this.sortNum + ", type=" + this.type + ", updatedAt=" + this.updatedAt + ", videoNum=" + this.videoNum + ")";
        }
    }

    public /* bridge */ boolean contains(AvNavEntityItem avNavEntityItem) {
        return super.contains((Object) avNavEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(AvNavEntityItem avNavEntityItem) {
        return super.indexOf((Object) avNavEntityItem);
    }

    public /* bridge */ int lastIndexOf(AvNavEntityItem avNavEntityItem) {
        return super.lastIndexOf((Object) avNavEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ AvNavEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ AvNavEntityItem removeAt(int i) {
        return (AvNavEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof AvNavEntityItem) {
            return contains((AvNavEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof AvNavEntityItem) {
            return indexOf((AvNavEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof AvNavEntityItem) {
            return lastIndexOf((AvNavEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(AvNavEntityItem avNavEntityItem) {
        return super.remove((Object) avNavEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof AvNavEntityItem) {
            return remove((AvNavEntityItem) obj);
        }
        return false;
    }
}
