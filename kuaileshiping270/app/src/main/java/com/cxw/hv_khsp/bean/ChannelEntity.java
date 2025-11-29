package com.cxw.hv_khsp.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class ChannelEntity extends ArrayList<ChannelEntityItem> {

    /* loaded from: classes4.dex */
    public static final class ChannelEntityItem {
        public final String channelGroupId;
        public final String channelGroupName;
        public final String channelId;
        public final String channelName;
        public final String channelType;
        public final String haveNewResource;
        public final String haveNewResourceDate;
        public final String image;
        public final String sort;

        public ChannelEntityItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            C1907tw.OooO0o0(str, "channelGroupId");
            C1907tw.OooO0o0(str2, "channelGroupName");
            C1907tw.OooO0o0(str3, "channelId");
            C1907tw.OooO0o0(str4, "channelName");
            C1907tw.OooO0o0(str5, "channelType");
            C1907tw.OooO0o0(str6, "haveNewResource");
            C1907tw.OooO0o0(str7, "haveNewResourceDate");
            C1907tw.OooO0o0(str8, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str9, "sort");
            this.channelGroupId = str;
            this.channelGroupName = str2;
            this.channelId = str3;
            this.channelName = str4;
            this.channelType = str5;
            this.haveNewResource = str6;
            this.haveNewResourceDate = str7;
            this.image = str8;
            this.sort = str9;
        }

        public final String component1() {
            return this.channelGroupId;
        }

        public final String component2() {
            return this.channelGroupName;
        }

        public final String component3() {
            return this.channelId;
        }

        public final String component4() {
            return this.channelName;
        }

        public final String component5() {
            return this.channelType;
        }

        public final String component6() {
            return this.haveNewResource;
        }

        public final String component7() {
            return this.haveNewResourceDate;
        }

        public final String component8() {
            return this.image;
        }

        public final String component9() {
            return this.sort;
        }

        public final ChannelEntityItem copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            C1907tw.OooO0o0(str, "channelGroupId");
            C1907tw.OooO0o0(str2, "channelGroupName");
            C1907tw.OooO0o0(str3, "channelId");
            C1907tw.OooO0o0(str4, "channelName");
            C1907tw.OooO0o0(str5, "channelType");
            C1907tw.OooO0o0(str6, "haveNewResource");
            C1907tw.OooO0o0(str7, "haveNewResourceDate");
            C1907tw.OooO0o0(str8, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str9, "sort");
            return new ChannelEntityItem(str, str2, str3, str4, str5, str6, str7, str8, str9);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChannelEntityItem)) {
                return false;
            }
            ChannelEntityItem channelEntityItem = (ChannelEntityItem) obj;
            return C1907tw.OooO00o(this.channelGroupId, channelEntityItem.channelGroupId) && C1907tw.OooO00o(this.channelGroupName, channelEntityItem.channelGroupName) && C1907tw.OooO00o(this.channelId, channelEntityItem.channelId) && C1907tw.OooO00o(this.channelName, channelEntityItem.channelName) && C1907tw.OooO00o(this.channelType, channelEntityItem.channelType) && C1907tw.OooO00o(this.haveNewResource, channelEntityItem.haveNewResource) && C1907tw.OooO00o(this.haveNewResourceDate, channelEntityItem.haveNewResourceDate) && C1907tw.OooO00o(this.image, channelEntityItem.image) && C1907tw.OooO00o(this.sort, channelEntityItem.sort);
        }

        public final String getChannelGroupId() {
            return this.channelGroupId;
        }

        public final String getChannelGroupName() {
            return this.channelGroupName;
        }

        public final String getChannelId() {
            return this.channelId;
        }

        public final String getChannelName() {
            return this.channelName;
        }

        public final String getChannelType() {
            return this.channelType;
        }

        public final String getHaveNewResource() {
            return this.haveNewResource;
        }

        public final String getHaveNewResourceDate() {
            return this.haveNewResourceDate;
        }

        public final String getImage() {
            return this.image;
        }

        public final String getSort() {
            return this.sort;
        }

        public int hashCode() {
            String str = this.channelGroupId;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.channelGroupName;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.channelId;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.channelName;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.channelType;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.haveNewResource;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.haveNewResourceDate;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.image;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.sort;
            if (str9 != null) {
                i = str9.hashCode();
            }
            return hashCode8 + i;
        }

        public String toString() {
            return "ChannelEntityItem(channelGroupId=" + this.channelGroupId + ", channelGroupName=" + this.channelGroupName + ", channelId=" + this.channelId + ", channelName=" + this.channelName + ", channelType=" + this.channelType + ", haveNewResource=" + this.haveNewResource + ", haveNewResourceDate=" + this.haveNewResourceDate + ", image=" + this.image + ", sort=" + this.sort + ")";
        }
    }

    public /* bridge */ boolean contains(ChannelEntityItem channelEntityItem) {
        return super.contains((Object) channelEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(ChannelEntityItem channelEntityItem) {
        return super.indexOf((Object) channelEntityItem);
    }

    public /* bridge */ int lastIndexOf(ChannelEntityItem channelEntityItem) {
        return super.lastIndexOf((Object) channelEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ ChannelEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ ChannelEntityItem removeAt(int i) {
        return (ChannelEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ChannelEntityItem) {
            return contains((ChannelEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ChannelEntityItem) {
            return indexOf((ChannelEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ChannelEntityItem) {
            return lastIndexOf((ChannelEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(ChannelEntityItem channelEntityItem) {
        return super.remove((Object) channelEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof ChannelEntityItem) {
            return remove((ChannelEntityItem) obj);
        }
        return false;
    }
}
