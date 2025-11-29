package com.cxw.hv_khsp.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class ChoiceEntity extends ArrayList<ChoiceEntityItem> {

    /* loaded from: classes4.dex */
    public static final class ChoiceEntityItem {
        public final String channelId;
        public final String channelType;
        public final String flag;

        /* renamed from: id */
        public final String f423id;
        public final String image;
        public final String name;
        public final List<C1003P> pList;

        /* renamed from: com.cxw.hv_khsp.bean.ChoiceEntity$ChoiceEntityItem$P */
        /* loaded from: classes4.dex */
        public static final class C1003P {
            public final String competitiveFlag;
            public final String cover;
            public final String createTime;

            /* renamed from: id */
            public final String f424id;
            public final String isFlag;
            public final String lableName;
            public final String like;
            public final String point;
            public final String times;
            public final String title;
            public final String totalPic;
            public final String type;
            public final String url;
            public final String visits;

            public C1003P(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
                C1907tw.OooO0o0(str, "competitiveFlag");
                C1907tw.OooO0o0(str2, "cover");
                C1907tw.OooO0o0(str3, "createTime");
                C1907tw.OooO0o0(str4, "id");
                C1907tw.OooO0o0(str5, "isFlag");
                C1907tw.OooO0o0(str6, "lableName");
                C1907tw.OooO0o0(str7, "like");
                C1907tw.OooO0o0(str8, "point");
                C1907tw.OooO0o0(str9, "times");
                C1907tw.OooO0o0(str10, "title");
                C1907tw.OooO0o0(str11, "totalPic");
                C1907tw.OooO0o0(str12, "type");
                C1907tw.OooO0o0(str13, "url");
                C1907tw.OooO0o0(str14, "visits");
                this.competitiveFlag = str;
                this.cover = str2;
                this.createTime = str3;
                this.f424id = str4;
                this.isFlag = str5;
                this.lableName = str6;
                this.like = str7;
                this.point = str8;
                this.times = str9;
                this.title = str10;
                this.totalPic = str11;
                this.type = str12;
                this.url = str13;
                this.visits = str14;
            }

            public final String component1() {
                return this.competitiveFlag;
            }

            public final String component10() {
                return this.title;
            }

            public final String component11() {
                return this.totalPic;
            }

            public final String component12() {
                return this.type;
            }

            public final String component13() {
                return this.url;
            }

            public final String component14() {
                return this.visits;
            }

            public final String component2() {
                return this.cover;
            }

            public final String component3() {
                return this.createTime;
            }

            public final String component4() {
                return this.f424id;
            }

            public final String component5() {
                return this.isFlag;
            }

            public final String component6() {
                return this.lableName;
            }

            public final String component7() {
                return this.like;
            }

            public final String component8() {
                return this.point;
            }

            public final String component9() {
                return this.times;
            }

            public final C1003P copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
                C1907tw.OooO0o0(str, "competitiveFlag");
                C1907tw.OooO0o0(str2, "cover");
                C1907tw.OooO0o0(str3, "createTime");
                C1907tw.OooO0o0(str4, "id");
                C1907tw.OooO0o0(str5, "isFlag");
                C1907tw.OooO0o0(str6, "lableName");
                C1907tw.OooO0o0(str7, "like");
                C1907tw.OooO0o0(str8, "point");
                C1907tw.OooO0o0(str9, "times");
                C1907tw.OooO0o0(str10, "title");
                C1907tw.OooO0o0(str11, "totalPic");
                C1907tw.OooO0o0(str12, "type");
                C1907tw.OooO0o0(str13, "url");
                C1907tw.OooO0o0(str14, "visits");
                return new C1003P(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1003P)) {
                    return false;
                }
                C1003P p = (C1003P) obj;
                return C1907tw.OooO00o(this.competitiveFlag, p.competitiveFlag) && C1907tw.OooO00o(this.cover, p.cover) && C1907tw.OooO00o(this.createTime, p.createTime) && C1907tw.OooO00o(this.f424id, p.f424id) && C1907tw.OooO00o(this.isFlag, p.isFlag) && C1907tw.OooO00o(this.lableName, p.lableName) && C1907tw.OooO00o(this.like, p.like) && C1907tw.OooO00o(this.point, p.point) && C1907tw.OooO00o(this.times, p.times) && C1907tw.OooO00o(this.title, p.title) && C1907tw.OooO00o(this.totalPic, p.totalPic) && C1907tw.OooO00o(this.type, p.type) && C1907tw.OooO00o(this.url, p.url) && C1907tw.OooO00o(this.visits, p.visits);
            }

            public final String getCompetitiveFlag() {
                return this.competitiveFlag;
            }

            public final String getCover() {
                return this.cover;
            }

            public final String getCreateTime() {
                return this.createTime;
            }

            public final String getId() {
                return this.f424id;
            }

            public final String getLableName() {
                return this.lableName;
            }

            public final String getLike() {
                return this.like;
            }

            public final String getPoint() {
                return this.point;
            }

            public final String getTimes() {
                return this.times;
            }

            public final String getTitle() {
                return this.title;
            }

            public final String getTotalPic() {
                return this.totalPic;
            }

            public final String getType() {
                return this.type;
            }

            public final String getUrl() {
                return this.url;
            }

            public final String getVisits() {
                return this.visits;
            }

            public int hashCode() {
                String str = this.competitiveFlag;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.cover;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.createTime;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.f424id;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                String str5 = this.isFlag;
                int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
                String str6 = this.lableName;
                int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
                String str7 = this.like;
                int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
                String str8 = this.point;
                int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
                String str9 = this.times;
                int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
                String str10 = this.title;
                int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
                String str11 = this.totalPic;
                int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
                String str12 = this.type;
                int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
                String str13 = this.url;
                int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
                String str14 = this.visits;
                if (str14 != null) {
                    i = str14.hashCode();
                }
                return hashCode13 + i;
            }

            public final String isFlag() {
                return this.isFlag;
            }

            public String toString() {
                return "P(competitiveFlag=" + this.competitiveFlag + ", cover=" + this.cover + ", createTime=" + this.createTime + ", id=" + this.f424id + ", isFlag=" + this.isFlag + ", lableName=" + this.lableName + ", like=" + this.like + ", point=" + this.point + ", times=" + this.times + ", title=" + this.title + ", totalPic=" + this.totalPic + ", type=" + this.type + ", url=" + this.url + ", visits=" + this.visits + ")";
            }
        }

        public ChoiceEntityItem(String str, String str2, String str3, String str4, String str5, String str6, List<C1003P> list) {
            C1907tw.OooO0o0(str, "channelId");
            C1907tw.OooO0o0(str2, "channelType");
            C1907tw.OooO0o0(str3, "flag");
            C1907tw.OooO0o0(str4, "id");
            C1907tw.OooO0o0(str5, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str6, "name");
            C1907tw.OooO0o0(list, "pList");
            this.channelId = str;
            this.channelType = str2;
            this.flag = str3;
            this.f423id = str4;
            this.image = str5;
            this.name = str6;
            this.pList = list;
        }

        public static /* synthetic */ ChoiceEntityItem copy$default(ChoiceEntityItem choiceEntityItem, String str, String str2, String str3, String str4, String str5, String str6, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = choiceEntityItem.channelId;
            }
            if ((i & 2) != 0) {
                str2 = choiceEntityItem.channelType;
            }
            String str7 = str2;
            if ((i & 4) != 0) {
                str3 = choiceEntityItem.flag;
            }
            String str8 = str3;
            if ((i & 8) != 0) {
                str4 = choiceEntityItem.f423id;
            }
            String str9 = str4;
            if ((i & 16) != 0) {
                str5 = choiceEntityItem.image;
            }
            String str10 = str5;
            if ((i & 32) != 0) {
                str6 = choiceEntityItem.name;
            }
            String str11 = str6;
            List<C1003P> list2 = list;
            if ((i & 64) != 0) {
                list2 = choiceEntityItem.pList;
            }
            return choiceEntityItem.copy(str, str7, str8, str9, str10, str11, list2);
        }

        public final String component1() {
            return this.channelId;
        }

        public final String component2() {
            return this.channelType;
        }

        public final String component3() {
            return this.flag;
        }

        public final String component4() {
            return this.f423id;
        }

        public final String component5() {
            return this.image;
        }

        public final String component6() {
            return this.name;
        }

        public final List<C1003P> component7() {
            return this.pList;
        }

        public final ChoiceEntityItem copy(String str, String str2, String str3, String str4, String str5, String str6, List<C1003P> list) {
            C1907tw.OooO0o0(str, "channelId");
            C1907tw.OooO0o0(str2, "channelType");
            C1907tw.OooO0o0(str3, "flag");
            C1907tw.OooO0o0(str4, "id");
            C1907tw.OooO0o0(str5, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str6, "name");
            C1907tw.OooO0o0(list, "pList");
            return new ChoiceEntityItem(str, str2, str3, str4, str5, str6, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChoiceEntityItem)) {
                return false;
            }
            ChoiceEntityItem choiceEntityItem = (ChoiceEntityItem) obj;
            return C1907tw.OooO00o(this.channelId, choiceEntityItem.channelId) && C1907tw.OooO00o(this.channelType, choiceEntityItem.channelType) && C1907tw.OooO00o(this.flag, choiceEntityItem.flag) && C1907tw.OooO00o(this.f423id, choiceEntityItem.f423id) && C1907tw.OooO00o(this.image, choiceEntityItem.image) && C1907tw.OooO00o(this.name, choiceEntityItem.name) && C1907tw.OooO00o(this.pList, choiceEntityItem.pList);
        }

        public final String getChannelId() {
            return this.channelId;
        }

        public final String getChannelType() {
            return this.channelType;
        }

        public final String getFlag() {
            return this.flag;
        }

        public final String getId() {
            return this.f423id;
        }

        public final String getImage() {
            return this.image;
        }

        public final String getName() {
            return this.name;
        }

        public final List<C1003P> getPList() {
            return this.pList;
        }

        public int hashCode() {
            String str = this.channelId;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.channelType;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.flag;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f423id;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.image;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.name;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            List<C1003P> list = this.pList;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode6 + i;
        }

        public String toString() {
            return "ChoiceEntityItem(channelId=" + this.channelId + ", channelType=" + this.channelType + ", flag=" + this.flag + ", id=" + this.f423id + ", image=" + this.image + ", name=" + this.name + ", pList=" + this.pList + ")";
        }
    }

    public /* bridge */ boolean contains(ChoiceEntityItem choiceEntityItem) {
        return super.contains((Object) choiceEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(ChoiceEntityItem choiceEntityItem) {
        return super.indexOf((Object) choiceEntityItem);
    }

    public /* bridge */ int lastIndexOf(ChoiceEntityItem choiceEntityItem) {
        return super.lastIndexOf((Object) choiceEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ ChoiceEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ ChoiceEntityItem removeAt(int i) {
        return (ChoiceEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ChoiceEntityItem) {
            return contains((ChoiceEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ChoiceEntityItem) {
            return indexOf((ChoiceEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ChoiceEntityItem) {
            return lastIndexOf((ChoiceEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(ChoiceEntityItem choiceEntityItem) {
        return super.remove((Object) choiceEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof ChoiceEntityItem) {
            return remove((ChoiceEntityItem) obj);
        }
        return false;
    }
}
