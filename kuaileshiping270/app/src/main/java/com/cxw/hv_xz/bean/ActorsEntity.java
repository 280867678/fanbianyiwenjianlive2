package com.cxw.hv_xz.bean;

import androidx.appcompat.widget.ActivityChooserModel;
import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ActorsEntity {
    public final List<Actor> actors;
    public final int lower;
    public final int total;
    public final int upper;

    /* loaded from: classes5.dex */
    public static final class Actor {
        public final String avatarPath;
        public final String bust;
        public final String createdAt;
        public final String cup;
        public final String description;
        public final String height;
        public final String hips;

        /* renamed from: id */
        public final int f1029id;
        public final String name;
        public final int portfolio;
        public final int rate;
        public final String status;
        public final String updatedAt;
        public final String waist;
        public final String weight;

        public Actor(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, int i2, int i3, String str9, String str10, String str11, String str12) {
            C1907tw.OooO0o0(str, "avatarPath");
            C1907tw.OooO0o0(str2, "bust");
            C1907tw.OooO0o0(str3, "createdAt");
            C1907tw.OooO0o0(str4, "cup");
            C1907tw.OooO0o0(str5, "description");
            C1907tw.OooO0o0(str6, "height");
            C1907tw.OooO0o0(str7, "hips");
            C1907tw.OooO0o0(str8, "name");
            C1907tw.OooO0o0(str9, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str10, "updatedAt");
            C1907tw.OooO0o0(str11, "waist");
            C1907tw.OooO0o0(str12, ActivityChooserModel.ATTRIBUTE_WEIGHT);
            this.avatarPath = str;
            this.bust = str2;
            this.createdAt = str3;
            this.cup = str4;
            this.description = str5;
            this.height = str6;
            this.hips = str7;
            this.f1029id = i;
            this.name = str8;
            this.portfolio = i2;
            this.rate = i3;
            this.status = str9;
            this.updatedAt = str10;
            this.waist = str11;
            this.weight = str12;
        }

        public final String component1() {
            return this.avatarPath;
        }

        public final int component10() {
            return this.portfolio;
        }

        public final int component11() {
            return this.rate;
        }

        public final String component12() {
            return this.status;
        }

        public final String component13() {
            return this.updatedAt;
        }

        public final String component14() {
            return this.waist;
        }

        public final String component15() {
            return this.weight;
        }

        public final String component2() {
            return this.bust;
        }

        public final String component3() {
            return this.createdAt;
        }

        public final String component4() {
            return this.cup;
        }

        public final String component5() {
            return this.description;
        }

        public final String component6() {
            return this.height;
        }

        public final String component7() {
            return this.hips;
        }

        public final int component8() {
            return this.f1029id;
        }

        public final String component9() {
            return this.name;
        }

        public final Actor copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, int i2, int i3, String str9, String str10, String str11, String str12) {
            C1907tw.OooO0o0(str, "avatarPath");
            C1907tw.OooO0o0(str2, "bust");
            C1907tw.OooO0o0(str3, "createdAt");
            C1907tw.OooO0o0(str4, "cup");
            C1907tw.OooO0o0(str5, "description");
            C1907tw.OooO0o0(str6, "height");
            C1907tw.OooO0o0(str7, "hips");
            C1907tw.OooO0o0(str8, "name");
            C1907tw.OooO0o0(str9, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str10, "updatedAt");
            C1907tw.OooO0o0(str11, "waist");
            C1907tw.OooO0o0(str12, ActivityChooserModel.ATTRIBUTE_WEIGHT);
            return new Actor(str, str2, str3, str4, str5, str6, str7, i, str8, i2, i3, str9, str10, str11, str12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Actor)) {
                return false;
            }
            Actor actor = (Actor) obj;
            return C1907tw.OooO00o(this.avatarPath, actor.avatarPath) && C1907tw.OooO00o(this.bust, actor.bust) && C1907tw.OooO00o(this.createdAt, actor.createdAt) && C1907tw.OooO00o(this.cup, actor.cup) && C1907tw.OooO00o(this.description, actor.description) && C1907tw.OooO00o(this.height, actor.height) && C1907tw.OooO00o(this.hips, actor.hips) && this.f1029id == actor.f1029id && C1907tw.OooO00o(this.name, actor.name) && this.portfolio == actor.portfolio && this.rate == actor.rate && C1907tw.OooO00o(this.status, actor.status) && C1907tw.OooO00o(this.updatedAt, actor.updatedAt) && C1907tw.OooO00o(this.waist, actor.waist) && C1907tw.OooO00o(this.weight, actor.weight);
        }

        public final String getAvatarPath() {
            return this.avatarPath;
        }

        public final String getBust() {
            return this.bust;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final String getCup() {
            return this.cup;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getHeight() {
            return this.height;
        }

        public final String getHips() {
            return this.hips;
        }

        public final int getId() {
            return this.f1029id;
        }

        public final String getName() {
            return this.name;
        }

        public final int getPortfolio() {
            return this.portfolio;
        }

        public final int getRate() {
            return this.rate;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final String getWaist() {
            return this.waist;
        }

        public final String getWeight() {
            return this.weight;
        }

        public int hashCode() {
            String str = this.avatarPath;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.bust;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.createdAt;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.cup;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.description;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.height;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.hips;
            int hashCode7 = (((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.f1029id) * 31;
            String str8 = this.name;
            int hashCode8 = (((((hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.portfolio) * 31) + this.rate) * 31;
            String str9 = this.status;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.updatedAt;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.waist;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.weight;
            if (str12 != null) {
                i = str12.hashCode();
            }
            return hashCode11 + i;
        }

        public String toString() {
            return "Actor(avatarPath=" + this.avatarPath + ", bust=" + this.bust + ", createdAt=" + this.createdAt + ", cup=" + this.cup + ", description=" + this.description + ", height=" + this.height + ", hips=" + this.hips + ", id=" + this.f1029id + ", name=" + this.name + ", portfolio=" + this.portfolio + ", rate=" + this.rate + ", status=" + this.status + ", updatedAt=" + this.updatedAt + ", waist=" + this.waist + ", weight=" + this.weight + ")";
        }
    }

    public ActorsEntity(List<Actor> list, int i, int i2, int i3) {
        C1907tw.OooO0o0(list, "actors");
        this.actors = list;
        this.lower = i;
        this.total = i2;
        this.upper = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActorsEntity copy$default(ActorsEntity actorsEntity, List list, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = actorsEntity.actors;
        }
        if ((i4 & 2) != 0) {
            i = actorsEntity.lower;
        }
        if ((i4 & 4) != 0) {
            i2 = actorsEntity.total;
        }
        if ((i4 & 8) != 0) {
            i3 = actorsEntity.upper;
        }
        return actorsEntity.copy(list, i, i2, i3);
    }

    public final List<Actor> component1() {
        return this.actors;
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

    public final ActorsEntity copy(List<Actor> list, int i, int i2, int i3) {
        C1907tw.OooO0o0(list, "actors");
        return new ActorsEntity(list, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActorsEntity)) {
            return false;
        }
        ActorsEntity actorsEntity = (ActorsEntity) obj;
        return C1907tw.OooO00o(this.actors, actorsEntity.actors) && this.lower == actorsEntity.lower && this.total == actorsEntity.total && this.upper == actorsEntity.upper;
    }

    public final List<Actor> getActors() {
        return this.actors;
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
        List<Actor> list = this.actors;
        return ((((((list != null ? list.hashCode() : 0) * 31) + this.lower) * 31) + this.total) * 31) + this.upper;
    }

    public String toString() {
        return "ActorsEntity(actors=" + this.actors + ", lower=" + this.lower + ", total=" + this.total + ", upper=" + this.upper + ")";
    }
}
