package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class SearchEntity extends ArrayList<SearchEntityItem> {

    /* loaded from: classes5.dex */
    public static final class SearchEntityItem {
        public final int date_number;
        public final String img_url;
        public final int library_id;
        public final String love_number;
        public final String movie_time;
        public final int play_time_num_self;
        public final List<String> tag;
        public final String title;

        public SearchEntityItem(int i, String str, int i2, String str2, String str3, int i3, List<String> list, String str4) {
            C1907tw.OooO0o0(str, "img_url");
            C1907tw.OooO0o0(str2, "love_number");
            C1907tw.OooO0o0(str3, "movie_time");
            C1907tw.OooO0o0(list, "tag");
            C1907tw.OooO0o0(str4, "title");
            this.date_number = i;
            this.img_url = str;
            this.library_id = i2;
            this.love_number = str2;
            this.movie_time = str3;
            this.play_time_num_self = i3;
            this.tag = list;
            this.title = str4;
        }

        public final int component1() {
            return this.date_number;
        }

        public final String component2() {
            return this.img_url;
        }

        public final int component3() {
            return this.library_id;
        }

        public final String component4() {
            return this.love_number;
        }

        public final String component5() {
            return this.movie_time;
        }

        public final int component6() {
            return this.play_time_num_self;
        }

        public final List<String> component7() {
            return this.tag;
        }

        public final String component8() {
            return this.title;
        }

        public final SearchEntityItem copy(int i, String str, int i2, String str2, String str3, int i3, List<String> list, String str4) {
            C1907tw.OooO0o0(str, "img_url");
            C1907tw.OooO0o0(str2, "love_number");
            C1907tw.OooO0o0(str3, "movie_time");
            C1907tw.OooO0o0(list, "tag");
            C1907tw.OooO0o0(str4, "title");
            return new SearchEntityItem(i, str, i2, str2, str3, i3, list, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SearchEntityItem)) {
                return false;
            }
            SearchEntityItem searchEntityItem = (SearchEntityItem) obj;
            return this.date_number == searchEntityItem.date_number && C1907tw.OooO00o(this.img_url, searchEntityItem.img_url) && this.library_id == searchEntityItem.library_id && C1907tw.OooO00o(this.love_number, searchEntityItem.love_number) && C1907tw.OooO00o(this.movie_time, searchEntityItem.movie_time) && this.play_time_num_self == searchEntityItem.play_time_num_self && C1907tw.OooO00o(this.tag, searchEntityItem.tag) && C1907tw.OooO00o(this.title, searchEntityItem.title);
        }

        public final int getDate_number() {
            return this.date_number;
        }

        public final String getImg_url() {
            return this.img_url;
        }

        public final int getLibrary_id() {
            return this.library_id;
        }

        public final String getLove_number() {
            return this.love_number;
        }

        public final String getMovie_time() {
            return this.movie_time;
        }

        public final int getPlay_time_num_self() {
            return this.play_time_num_self;
        }

        public final List<String> getTag() {
            return this.tag;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            int i = this.date_number * 31;
            String str = this.img_url;
            int i2 = 0;
            int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.library_id) * 31;
            String str2 = this.love_number;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.movie_time;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.play_time_num_self) * 31;
            List<String> list = this.tag;
            int hashCode4 = (hashCode3 + (list != null ? list.hashCode() : 0)) * 31;
            String str4 = this.title;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return hashCode4 + i2;
        }

        public String toString() {
            return "SearchEntityItem(date_number=" + this.date_number + ", img_url=" + this.img_url + ", library_id=" + this.library_id + ", love_number=" + this.love_number + ", movie_time=" + this.movie_time + ", play_time_num_self=" + this.play_time_num_self + ", tag=" + this.tag + ", title=" + this.title + ")";
        }
    }

    public /* bridge */ boolean contains(SearchEntityItem searchEntityItem) {
        return super.contains((Object) searchEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(SearchEntityItem searchEntityItem) {
        return super.indexOf((Object) searchEntityItem);
    }

    public /* bridge */ int lastIndexOf(SearchEntityItem searchEntityItem) {
        return super.lastIndexOf((Object) searchEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ SearchEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ SearchEntityItem removeAt(int i) {
        return (SearchEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return contains((SearchEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return indexOf((SearchEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return lastIndexOf((SearchEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(SearchEntityItem searchEntityItem) {
        return super.remove((Object) searchEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return remove((SearchEntityItem) obj);
        }
        return false;
    }
}
