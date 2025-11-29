package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class ColumnActorBean extends ArrayList<ColumnActorBeanItem> {

    /* loaded from: classes7.dex */
    public static final class ColumnActorBeanItem {
        public final String actor_bwh;
        public final String actor_cup;
        public final int actor_film;
        public final String actor_head;
        public final int actor_id;
        public final String actor_intro;
        public final String actor_name;

        public ColumnActorBeanItem(String str, String str2, int i, String str3, int i2, String str4, String str5) {
            C1907tw.OooO0o0(str, "actor_bwh");
            C1907tw.OooO0o0(str2, "actor_cup");
            C1907tw.OooO0o0(str3, "actor_head");
            C1907tw.OooO0o0(str4, "actor_intro");
            C1907tw.OooO0o0(str5, "actor_name");
            this.actor_bwh = str;
            this.actor_cup = str2;
            this.actor_film = i;
            this.actor_head = str3;
            this.actor_id = i2;
            this.actor_intro = str4;
            this.actor_name = str5;
        }

        public static /* synthetic */ ColumnActorBeanItem copy$default(ColumnActorBeanItem columnActorBeanItem, String str, String str2, int i, String str3, int i2, String str4, String str5, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = columnActorBeanItem.actor_bwh;
            }
            if ((i3 & 2) != 0) {
                str2 = columnActorBeanItem.actor_cup;
            }
            String str6 = str2;
            if ((i3 & 4) != 0) {
                i = columnActorBeanItem.actor_film;
            }
            int i4 = i;
            if ((i3 & 8) != 0) {
                str3 = columnActorBeanItem.actor_head;
            }
            String str7 = str3;
            if ((i3 & 16) != 0) {
                i2 = columnActorBeanItem.actor_id;
            }
            int i5 = i2;
            if ((i3 & 32) != 0) {
                str4 = columnActorBeanItem.actor_intro;
            }
            String str8 = str4;
            if ((i3 & 64) != 0) {
                str5 = columnActorBeanItem.actor_name;
            }
            return columnActorBeanItem.copy(str, str6, i4, str7, i5, str8, str5);
        }

        public final String component1() {
            return this.actor_bwh;
        }

        public final String component2() {
            return this.actor_cup;
        }

        public final int component3() {
            return this.actor_film;
        }

        public final String component4() {
            return this.actor_head;
        }

        public final int component5() {
            return this.actor_id;
        }

        public final String component6() {
            return this.actor_intro;
        }

        public final String component7() {
            return this.actor_name;
        }

        public final ColumnActorBeanItem copy(String str, String str2, int i, String str3, int i2, String str4, String str5) {
            C1907tw.OooO0o0(str, "actor_bwh");
            C1907tw.OooO0o0(str2, "actor_cup");
            C1907tw.OooO0o0(str3, "actor_head");
            C1907tw.OooO0o0(str4, "actor_intro");
            C1907tw.OooO0o0(str5, "actor_name");
            return new ColumnActorBeanItem(str, str2, i, str3, i2, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ColumnActorBeanItem)) {
                return false;
            }
            ColumnActorBeanItem columnActorBeanItem = (ColumnActorBeanItem) obj;
            return C1907tw.OooO00o(this.actor_bwh, columnActorBeanItem.actor_bwh) && C1907tw.OooO00o(this.actor_cup, columnActorBeanItem.actor_cup) && this.actor_film == columnActorBeanItem.actor_film && C1907tw.OooO00o(this.actor_head, columnActorBeanItem.actor_head) && this.actor_id == columnActorBeanItem.actor_id && C1907tw.OooO00o(this.actor_intro, columnActorBeanItem.actor_intro) && C1907tw.OooO00o(this.actor_name, columnActorBeanItem.actor_name);
        }

        public final String getActor_bwh() {
            return this.actor_bwh;
        }

        public final String getActor_cup() {
            return this.actor_cup;
        }

        public final int getActor_film() {
            return this.actor_film;
        }

        public final String getActor_head() {
            return this.actor_head;
        }

        public final int getActor_id() {
            return this.actor_id;
        }

        public final String getActor_intro() {
            return this.actor_intro;
        }

        public final String getActor_name() {
            return this.actor_name;
        }

        public int hashCode() {
            String str = this.actor_bwh;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.actor_cup;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.actor_film) * 31;
            String str3 = this.actor_head;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.actor_id) * 31;
            String str4 = this.actor_intro;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.actor_name;
            if (str5 != null) {
                i = str5.hashCode();
            }
            return hashCode4 + i;
        }

        public String toString() {
            return "ColumnActorBeanItem(actor_bwh=" + this.actor_bwh + ", actor_cup=" + this.actor_cup + ", actor_film=" + this.actor_film + ", actor_head=" + this.actor_head + ", actor_id=" + this.actor_id + ", actor_intro=" + this.actor_intro + ", actor_name=" + this.actor_name + ")";
        }
    }

    public /* bridge */ boolean contains(ColumnActorBeanItem columnActorBeanItem) {
        return super.contains((Object) columnActorBeanItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(ColumnActorBeanItem columnActorBeanItem) {
        return super.indexOf((Object) columnActorBeanItem);
    }

    public /* bridge */ int lastIndexOf(ColumnActorBeanItem columnActorBeanItem) {
        return super.lastIndexOf((Object) columnActorBeanItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ ColumnActorBeanItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ ColumnActorBeanItem removeAt(int i) {
        return (ColumnActorBeanItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ColumnActorBeanItem) {
            return contains((ColumnActorBeanItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ColumnActorBeanItem) {
            return indexOf((ColumnActorBeanItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ColumnActorBeanItem) {
            return lastIndexOf((ColumnActorBeanItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(ColumnActorBeanItem columnActorBeanItem) {
        return super.remove((Object) columnActorBeanItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof ColumnActorBeanItem) {
            return remove((ColumnActorBeanItem) obj);
        }
        return false;
    }
}
