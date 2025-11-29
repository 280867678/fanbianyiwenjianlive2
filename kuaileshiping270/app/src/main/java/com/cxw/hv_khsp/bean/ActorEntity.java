package com.cxw.hv_khsp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class ActorEntity extends ArrayList<ActorEntityItem> {

    /* loaded from: classes4.dex */
    public static final class ActorEntityItem {
        public final String actorFigure;
        public final ActorFigureMap actorFigureMap;
        public final String actorId;
        public final String actorName;
        public final String actorUrl;
        public final String contentNum;
        public final String createTime;
        public final String createUser;
        public final String deleted;
        public final String initials;
        public final String introduction;
        public final String sortNum;
        public final String updateTime;
        public final String updateUser;
        public final String visits;

        /* loaded from: classes4.dex */
        public static final class ActorFigureMap {
            public final List<Area> area;
            public final List<Cup> cup;
            public final List<Figure> figure;

            /* loaded from: classes4.dex */
            public static final class Area {

                /* renamed from: id */
                public final int f420id;
                public final String name;

                public Area(int i, String str) {
                    C1907tw.OooO0o0(str, "name");
                    this.f420id = i;
                    this.name = str;
                }

                public static /* synthetic */ Area copy$default(Area area, int i, String str, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = area.f420id;
                    }
                    if ((i2 & 2) != 0) {
                        str = area.name;
                    }
                    return area.copy(i, str);
                }

                public final int component1() {
                    return this.f420id;
                }

                public final String component2() {
                    return this.name;
                }

                public final Area copy(int i, String str) {
                    C1907tw.OooO0o0(str, "name");
                    return new Area(i, str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Area)) {
                        return false;
                    }
                    Area area = (Area) obj;
                    return this.f420id == area.f420id && C1907tw.OooO00o(this.name, area.name);
                }

                public final int getId() {
                    return this.f420id;
                }

                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    int i = this.f420id * 31;
                    String str = this.name;
                    return i + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "Area(id=" + this.f420id + ", name=" + this.name + ")";
                }
            }

            /* loaded from: classes4.dex */
            public static final class Cup {

                /* renamed from: id */
                public final int f421id;
                public final String name;

                public Cup(int i, String str) {
                    C1907tw.OooO0o0(str, "name");
                    this.f421id = i;
                    this.name = str;
                }

                public static /* synthetic */ Cup copy$default(Cup cup, int i, String str, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = cup.f421id;
                    }
                    if ((i2 & 2) != 0) {
                        str = cup.name;
                    }
                    return cup.copy(i, str);
                }

                public final int component1() {
                    return this.f421id;
                }

                public final String component2() {
                    return this.name;
                }

                public final Cup copy(int i, String str) {
                    C1907tw.OooO0o0(str, "name");
                    return new Cup(i, str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Cup)) {
                        return false;
                    }
                    Cup cup = (Cup) obj;
                    return this.f421id == cup.f421id && C1907tw.OooO00o(this.name, cup.name);
                }

                public final int getId() {
                    return this.f421id;
                }

                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    int i = this.f421id * 31;
                    String str = this.name;
                    return i + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "Cup(id=" + this.f421id + ", name=" + this.name + ")";
                }
            }

            /* loaded from: classes4.dex */
            public static final class Figure {

                /* renamed from: id */
                public final int f422id;
                public final String name;

                public Figure(int i, String str) {
                    C1907tw.OooO0o0(str, "name");
                    this.f422id = i;
                    this.name = str;
                }

                public static /* synthetic */ Figure copy$default(Figure figure, int i, String str, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = figure.f422id;
                    }
                    if ((i2 & 2) != 0) {
                        str = figure.name;
                    }
                    return figure.copy(i, str);
                }

                public final int component1() {
                    return this.f422id;
                }

                public final String component2() {
                    return this.name;
                }

                public final Figure copy(int i, String str) {
                    C1907tw.OooO0o0(str, "name");
                    return new Figure(i, str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Figure)) {
                        return false;
                    }
                    Figure figure = (Figure) obj;
                    return this.f422id == figure.f422id && C1907tw.OooO00o(this.name, figure.name);
                }

                public final int getId() {
                    return this.f422id;
                }

                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    int i = this.f422id * 31;
                    String str = this.name;
                    return i + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "Figure(id=" + this.f422id + ", name=" + this.name + ")";
                }
            }

            public ActorFigureMap(List<Area> list, List<Cup> list2, List<Figure> list3) {
                C1907tw.OooO0o0(list, "area");
                C1907tw.OooO0o0(list2, "cup");
                C1907tw.OooO0o0(list3, "figure");
                this.area = list;
                this.cup = list2;
                this.figure = list3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ActorFigureMap copy$default(ActorFigureMap actorFigureMap, List list, List list2, List list3, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = actorFigureMap.area;
                }
                if ((i & 2) != 0) {
                    list2 = actorFigureMap.cup;
                }
                if ((i & 4) != 0) {
                    list3 = actorFigureMap.figure;
                }
                return actorFigureMap.copy(list, list2, list3);
            }

            public final List<Area> component1() {
                return this.area;
            }

            public final List<Cup> component2() {
                return this.cup;
            }

            public final List<Figure> component3() {
                return this.figure;
            }

            public final ActorFigureMap copy(List<Area> list, List<Cup> list2, List<Figure> list3) {
                C1907tw.OooO0o0(list, "area");
                C1907tw.OooO0o0(list2, "cup");
                C1907tw.OooO0o0(list3, "figure");
                return new ActorFigureMap(list, list2, list3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ActorFigureMap)) {
                    return false;
                }
                ActorFigureMap actorFigureMap = (ActorFigureMap) obj;
                return C1907tw.OooO00o(this.area, actorFigureMap.area) && C1907tw.OooO00o(this.cup, actorFigureMap.cup) && C1907tw.OooO00o(this.figure, actorFigureMap.figure);
            }

            public final List<Area> getArea() {
                return this.area;
            }

            public final List<Cup> getCup() {
                return this.cup;
            }

            public final List<Figure> getFigure() {
                return this.figure;
            }

            public int hashCode() {
                List<Area> list = this.area;
                int i = 0;
                int hashCode = (list != null ? list.hashCode() : 0) * 31;
                List<Cup> list2 = this.cup;
                int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
                List<Figure> list3 = this.figure;
                if (list3 != null) {
                    i = list3.hashCode();
                }
                return hashCode2 + i;
            }

            public String toString() {
                return "ActorFigureMap(area=" + this.area + ", cup=" + this.cup + ", figure=" + this.figure + ")";
            }
        }

        public ActorEntityItem(String str, ActorFigureMap actorFigureMap, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
            C1907tw.OooO0o0(str, "actorFigure");
            C1907tw.OooO0o0(actorFigureMap, "actorFigureMap");
            C1907tw.OooO0o0(str2, "actorId");
            C1907tw.OooO0o0(str3, "actorName");
            C1907tw.OooO0o0(str4, "actorUrl");
            C1907tw.OooO0o0(str5, "contentNum");
            C1907tw.OooO0o0(str6, "createTime");
            C1907tw.OooO0o0(str7, "createUser");
            C1907tw.OooO0o0(str8, "deleted");
            C1907tw.OooO0o0(str9, "initials");
            C1907tw.OooO0o0(str10, "introduction");
            C1907tw.OooO0o0(str11, "sortNum");
            C1907tw.OooO0o0(str12, "updateTime");
            C1907tw.OooO0o0(str13, "updateUser");
            C1907tw.OooO0o0(str14, "visits");
            this.actorFigure = str;
            this.actorFigureMap = actorFigureMap;
            this.actorId = str2;
            this.actorName = str3;
            this.actorUrl = str4;
            this.contentNum = str5;
            this.createTime = str6;
            this.createUser = str7;
            this.deleted = str8;
            this.initials = str9;
            this.introduction = str10;
            this.sortNum = str11;
            this.updateTime = str12;
            this.updateUser = str13;
            this.visits = str14;
        }

        public final String component1() {
            return this.actorFigure;
        }

        public final String component10() {
            return this.initials;
        }

        public final String component11() {
            return this.introduction;
        }

        public final String component12() {
            return this.sortNum;
        }

        public final String component13() {
            return this.updateTime;
        }

        public final String component14() {
            return this.updateUser;
        }

        public final String component15() {
            return this.visits;
        }

        public final ActorFigureMap component2() {
            return this.actorFigureMap;
        }

        public final String component3() {
            return this.actorId;
        }

        public final String component4() {
            return this.actorName;
        }

        public final String component5() {
            return this.actorUrl;
        }

        public final String component6() {
            return this.contentNum;
        }

        public final String component7() {
            return this.createTime;
        }

        public final String component8() {
            return this.createUser;
        }

        public final String component9() {
            return this.deleted;
        }

        public final ActorEntityItem copy(String str, ActorFigureMap actorFigureMap, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
            C1907tw.OooO0o0(str, "actorFigure");
            C1907tw.OooO0o0(actorFigureMap, "actorFigureMap");
            C1907tw.OooO0o0(str2, "actorId");
            C1907tw.OooO0o0(str3, "actorName");
            C1907tw.OooO0o0(str4, "actorUrl");
            C1907tw.OooO0o0(str5, "contentNum");
            C1907tw.OooO0o0(str6, "createTime");
            C1907tw.OooO0o0(str7, "createUser");
            C1907tw.OooO0o0(str8, "deleted");
            C1907tw.OooO0o0(str9, "initials");
            C1907tw.OooO0o0(str10, "introduction");
            C1907tw.OooO0o0(str11, "sortNum");
            C1907tw.OooO0o0(str12, "updateTime");
            C1907tw.OooO0o0(str13, "updateUser");
            C1907tw.OooO0o0(str14, "visits");
            return new ActorEntityItem(str, actorFigureMap, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActorEntityItem)) {
                return false;
            }
            ActorEntityItem actorEntityItem = (ActorEntityItem) obj;
            return C1907tw.OooO00o(this.actorFigure, actorEntityItem.actorFigure) && C1907tw.OooO00o(this.actorFigureMap, actorEntityItem.actorFigureMap) && C1907tw.OooO00o(this.actorId, actorEntityItem.actorId) && C1907tw.OooO00o(this.actorName, actorEntityItem.actorName) && C1907tw.OooO00o(this.actorUrl, actorEntityItem.actorUrl) && C1907tw.OooO00o(this.contentNum, actorEntityItem.contentNum) && C1907tw.OooO00o(this.createTime, actorEntityItem.createTime) && C1907tw.OooO00o(this.createUser, actorEntityItem.createUser) && C1907tw.OooO00o(this.deleted, actorEntityItem.deleted) && C1907tw.OooO00o(this.initials, actorEntityItem.initials) && C1907tw.OooO00o(this.introduction, actorEntityItem.introduction) && C1907tw.OooO00o(this.sortNum, actorEntityItem.sortNum) && C1907tw.OooO00o(this.updateTime, actorEntityItem.updateTime) && C1907tw.OooO00o(this.updateUser, actorEntityItem.updateUser) && C1907tw.OooO00o(this.visits, actorEntityItem.visits);
        }

        public final String getActorFigure() {
            return this.actorFigure;
        }

        public final ActorFigureMap getActorFigureMap() {
            return this.actorFigureMap;
        }

        public final String getActorId() {
            return this.actorId;
        }

        public final String getActorName() {
            return this.actorName;
        }

        public final String getActorUrl() {
            return this.actorUrl;
        }

        public final String getContentNum() {
            return this.contentNum;
        }

        public final String getCreateTime() {
            return this.createTime;
        }

        public final String getCreateUser() {
            return this.createUser;
        }

        public final String getDeleted() {
            return this.deleted;
        }

        public final String getInitials() {
            return this.initials;
        }

        public final String getIntroduction() {
            return this.introduction;
        }

        public final String getSortNum() {
            return this.sortNum;
        }

        public final String getUpdateTime() {
            return this.updateTime;
        }

        public final String getUpdateUser() {
            return this.updateUser;
        }

        public final String getVisits() {
            return this.visits;
        }

        public int hashCode() {
            String str = this.actorFigure;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            ActorFigureMap actorFigureMap = this.actorFigureMap;
            int hashCode2 = (hashCode + (actorFigureMap != null ? actorFigureMap.hashCode() : 0)) * 31;
            String str2 = this.actorId;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.actorName;
            int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.actorUrl;
            int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.contentNum;
            int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.createTime;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.createUser;
            int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.deleted;
            int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.initials;
            int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.introduction;
            int hashCode11 = (hashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.sortNum;
            int hashCode12 = (hashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.updateTime;
            int hashCode13 = (hashCode12 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.updateUser;
            int hashCode14 = (hashCode13 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.visits;
            if (str14 != null) {
                i = str14.hashCode();
            }
            return hashCode14 + i;
        }

        public String toString() {
            return "ActorEntityItem(actorFigure=" + this.actorFigure + ", actorFigureMap=" + this.actorFigureMap + ", actorId=" + this.actorId + ", actorName=" + this.actorName + ", actorUrl=" + this.actorUrl + ", contentNum=" + this.contentNum + ", createTime=" + this.createTime + ", createUser=" + this.createUser + ", deleted=" + this.deleted + ", initials=" + this.initials + ", introduction=" + this.introduction + ", sortNum=" + this.sortNum + ", updateTime=" + this.updateTime + ", updateUser=" + this.updateUser + ", visits=" + this.visits + ")";
        }
    }

    public /* bridge */ boolean contains(ActorEntityItem actorEntityItem) {
        return super.contains((Object) actorEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(ActorEntityItem actorEntityItem) {
        return super.indexOf((Object) actorEntityItem);
    }

    public /* bridge */ int lastIndexOf(ActorEntityItem actorEntityItem) {
        return super.lastIndexOf((Object) actorEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ ActorEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ ActorEntityItem removeAt(int i) {
        return (ActorEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ActorEntityItem) {
            return contains((ActorEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ActorEntityItem) {
            return indexOf((ActorEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ActorEntityItem) {
            return lastIndexOf((ActorEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(ActorEntityItem actorEntityItem) {
        return super.remove((Object) actorEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof ActorEntityItem) {
            return remove((ActorEntityItem) obj);
        }
        return false;
    }
}
