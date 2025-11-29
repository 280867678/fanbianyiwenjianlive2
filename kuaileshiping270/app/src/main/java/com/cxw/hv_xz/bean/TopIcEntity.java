package com.cxw.hv_xz.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class TopIcEntity {
    public final List<Channel> channels;
    public final int lower;
    public final int total;
    public final int upper;

    /* loaded from: classes5.dex */
    public static final class Channel {
        public final String avatarPath;
        public final String createdAt;
        public final String description;

        /* renamed from: id */
        public final int f1031id;
        public final int order;
        public final String status;
        public final String thumbnailPath;
        public final String title;
        public final String updatedAt;

        public Channel(String str, String str2, String str3, int i, int i2, String str4, String str5, String str6, String str7) {
            C1907tw.OooO0o0(str, "avatarPath");
            C1907tw.OooO0o0(str2, "createdAt");
            C1907tw.OooO0o0(str3, "description");
            C1907tw.OooO0o0(str4, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str5, "thumbnailPath");
            C1907tw.OooO0o0(str6, "title");
            C1907tw.OooO0o0(str7, "updatedAt");
            this.avatarPath = str;
            this.createdAt = str2;
            this.description = str3;
            this.f1031id = i;
            this.order = i2;
            this.status = str4;
            this.thumbnailPath = str5;
            this.title = str6;
            this.updatedAt = str7;
        }

        public final String component1() {
            return this.avatarPath;
        }

        public final String component2() {
            return this.createdAt;
        }

        public final String component3() {
            return this.description;
        }

        public final int component4() {
            return this.f1031id;
        }

        public final int component5() {
            return this.order;
        }

        public final String component6() {
            return this.status;
        }

        public final String component7() {
            return this.thumbnailPath;
        }

        public final String component8() {
            return this.title;
        }

        public final String component9() {
            return this.updatedAt;
        }

        public final Channel copy(String str, String str2, String str3, int i, int i2, String str4, String str5, String str6, String str7) {
            C1907tw.OooO0o0(str, "avatarPath");
            C1907tw.OooO0o0(str2, "createdAt");
            C1907tw.OooO0o0(str3, "description");
            C1907tw.OooO0o0(str4, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str5, "thumbnailPath");
            C1907tw.OooO0o0(str6, "title");
            C1907tw.OooO0o0(str7, "updatedAt");
            return new Channel(str, str2, str3, i, i2, str4, str5, str6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Channel)) {
                return false;
            }
            Channel channel = (Channel) obj;
            return C1907tw.OooO00o(this.avatarPath, channel.avatarPath) && C1907tw.OooO00o(this.createdAt, channel.createdAt) && C1907tw.OooO00o(this.description, channel.description) && this.f1031id == channel.f1031id && this.order == channel.order && C1907tw.OooO00o(this.status, channel.status) && C1907tw.OooO00o(this.thumbnailPath, channel.thumbnailPath) && C1907tw.OooO00o(this.title, channel.title) && C1907tw.OooO00o(this.updatedAt, channel.updatedAt);
        }

        public final String getAvatarPath() {
            return this.avatarPath;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getId() {
            return this.f1031id;
        }

        public final int getOrder() {
            return this.order;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getThumbnailPath() {
            return this.thumbnailPath;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public int hashCode() {
            String str = this.avatarPath;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.createdAt;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.description;
            int hashCode3 = (((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f1031id) * 31) + this.order) * 31;
            String str4 = this.status;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.thumbnailPath;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.title;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.updatedAt;
            if (str7 != null) {
                i = str7.hashCode();
            }
            return hashCode6 + i;
        }

        public String toString() {
            return "Channel(avatarPath=" + this.avatarPath + ", createdAt=" + this.createdAt + ", description=" + this.description + ", id=" + this.f1031id + ", order=" + this.order + ", status=" + this.status + ", thumbnailPath=" + this.thumbnailPath + ", title=" + this.title + ", updatedAt=" + this.updatedAt + ")";
        }
    }

    public TopIcEntity(List<Channel> list, int i, int i2, int i3) {
        C1907tw.OooO0o0(list, "channels");
        this.channels = list;
        this.lower = i;
        this.total = i2;
        this.upper = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TopIcEntity copy$default(TopIcEntity topIcEntity, List list, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = topIcEntity.channels;
        }
        if ((i4 & 2) != 0) {
            i = topIcEntity.lower;
        }
        if ((i4 & 4) != 0) {
            i2 = topIcEntity.total;
        }
        if ((i4 & 8) != 0) {
            i3 = topIcEntity.upper;
        }
        return topIcEntity.copy(list, i, i2, i3);
    }

    public final List<Channel> component1() {
        return this.channels;
    }

    public final int component2() {
        return this.lower;
    }

    public final int component3() {
        return this.total;
    }

    public final int component4() {
        return this.upper;
    }

    public final TopIcEntity copy(List<Channel> list, int i, int i2, int i3) {
        C1907tw.OooO0o0(list, "channels");
        return new TopIcEntity(list, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopIcEntity)) {
            return false;
        }
        TopIcEntity topIcEntity = (TopIcEntity) obj;
        return C1907tw.OooO00o(this.channels, topIcEntity.channels) && this.lower == topIcEntity.lower && this.total == topIcEntity.total && this.upper == topIcEntity.upper;
    }

    public final List<Channel> getChannels() {
        return this.channels;
    }

    public final int getLower() {
        return this.lower;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getUpper() {
        return this.upper;
    }

    public int hashCode() {
        List<Channel> list = this.channels;
        return ((((((list != null ? list.hashCode() : 0) * 31) + this.lower) * 31) + this.total) * 31) + this.upper;
    }

    public String toString() {
        return "TopIcEntity(channels=" + this.channels + ", lower=" + this.lower + ", total=" + this.total + ", upper=" + this.upper + ")";
    }
}
