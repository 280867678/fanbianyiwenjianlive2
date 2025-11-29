package com.cxw.hv_khsp.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class PageEntity {
    public final int current;
    public final boolean hitCount;
    public final boolean optimizeCountSql;
    public final int pages;
    public final List<Record> records;
    public final boolean searchCount;
    public final int size;
    public final int total;

    /* loaded from: classes4.dex */
    public static final class Record {
        public final String channelId;
        public final String cover;
        public final String description;

        /* renamed from: id */
        public final String f431id;
        public String image;
        public final String isFlag;
        public final boolean lAY_CHECKED;
        public final String labelClassifyId;
        public String labelClassifyName;
        public String lableId;
        public String lableName;
        public final String moduleName;
        public final String productTotal;
        public final List<Productlist> productlist;
        public final String times;
        public final String title;
        public final String type;
        public final String url;

        /* loaded from: classes4.dex */
        public static final class Productlist {
            public final String channelId;
            public final String productCover;
            public final String productId;
            public final String type;

            public Productlist(String str, String str2, String str3, String str4) {
                C1907tw.OooO0o0(str, "channelId");
                C1907tw.OooO0o0(str2, "productCover");
                C1907tw.OooO0o0(str3, "productId");
                C1907tw.OooO0o0(str4, "type");
                this.channelId = str;
                this.productCover = str2;
                this.productId = str3;
                this.type = str4;
            }

            public static /* synthetic */ Productlist copy$default(Productlist productlist, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = productlist.channelId;
                }
                if ((i & 2) != 0) {
                    str2 = productlist.productCover;
                }
                if ((i & 4) != 0) {
                    str3 = productlist.productId;
                }
                if ((i & 8) != 0) {
                    str4 = productlist.type;
                }
                return productlist.copy(str, str2, str3, str4);
            }

            public final String component1() {
                return this.channelId;
            }

            public final String component2() {
                return this.productCover;
            }

            public final String component3() {
                return this.productId;
            }

            public final String component4() {
                return this.type;
            }

            public final Productlist copy(String str, String str2, String str3, String str4) {
                C1907tw.OooO0o0(str, "channelId");
                C1907tw.OooO0o0(str2, "productCover");
                C1907tw.OooO0o0(str3, "productId");
                C1907tw.OooO0o0(str4, "type");
                return new Productlist(str, str2, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Productlist)) {
                    return false;
                }
                Productlist productlist = (Productlist) obj;
                return C1907tw.OooO00o(this.channelId, productlist.channelId) && C1907tw.OooO00o(this.productCover, productlist.productCover) && C1907tw.OooO00o(this.productId, productlist.productId) && C1907tw.OooO00o(this.type, productlist.type);
            }

            public final String getChannelId() {
                return this.channelId;
            }

            public final String getProductCover() {
                return this.productCover;
            }

            public final String getProductId() {
                return this.productId;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                String str = this.channelId;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.productCover;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.productId;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.type;
                if (str4 != null) {
                    i = str4.hashCode();
                }
                return hashCode3 + i;
            }

            public String toString() {
                return "Productlist(channelId=" + this.channelId + ", productCover=" + this.productCover + ", productId=" + this.productId + ", type=" + this.type + ")";
            }
        }

        public Record(String str, String str2, String str3, String str4, String str5, List<Productlist> list, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, boolean z) {
            C1907tw.OooO0o0(str, "id");
            C1907tw.OooO0o0(str2, "url");
            C1907tw.OooO0o0(str3, "type");
            C1907tw.OooO0o0(str4, "title");
            C1907tw.OooO0o0(str5, "channelId");
            C1907tw.OooO0o0(list, "productlist");
            C1907tw.OooO0o0(str6, "times");
            C1907tw.OooO0o0(str7, "cover");
            C1907tw.OooO0o0(str8, "description");
            C1907tw.OooO0o0(str9, "moduleName");
            C1907tw.OooO0o0(str10, "lableId");
            C1907tw.OooO0o0(str11, "lableName");
            C1907tw.OooO0o0(str12, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str13, "productTotal");
            C1907tw.OooO0o0(str14, "labelClassifyName");
            C1907tw.OooO0o0(str15, "labelClassifyId");
            C1907tw.OooO0o0(str16, "isFlag");
            this.f431id = str;
            this.url = str2;
            this.type = str3;
            this.title = str4;
            this.channelId = str5;
            this.productlist = list;
            this.times = str6;
            this.cover = str7;
            this.description = str8;
            this.moduleName = str9;
            this.lableId = str10;
            this.lableName = str11;
            this.image = str12;
            this.productTotal = str13;
            this.labelClassifyName = str14;
            this.labelClassifyId = str15;
            this.isFlag = str16;
            this.lAY_CHECKED = z;
        }

        public final String component1() {
            return this.f431id;
        }

        public final String component10() {
            return this.moduleName;
        }

        public final String component11() {
            return this.lableId;
        }

        public final String component12() {
            return this.lableName;
        }

        public final String component13() {
            return this.image;
        }

        public final String component14() {
            return this.productTotal;
        }

        public final String component15() {
            return this.labelClassifyName;
        }

        public final String component16() {
            return this.labelClassifyId;
        }

        public final String component17() {
            return this.isFlag;
        }

        public final boolean component18() {
            return this.lAY_CHECKED;
        }

        public final String component2() {
            return this.url;
        }

        public final String component3() {
            return this.type;
        }

        public final String component4() {
            return this.title;
        }

        public final String component5() {
            return this.channelId;
        }

        public final List<Productlist> component6() {
            return this.productlist;
        }

        public final String component7() {
            return this.times;
        }

        public final String component8() {
            return this.cover;
        }

        public final String component9() {
            return this.description;
        }

        public final Record copy(String str, String str2, String str3, String str4, String str5, List<Productlist> list, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, boolean z) {
            C1907tw.OooO0o0(str, "id");
            C1907tw.OooO0o0(str2, "url");
            C1907tw.OooO0o0(str3, "type");
            C1907tw.OooO0o0(str4, "title");
            C1907tw.OooO0o0(str5, "channelId");
            C1907tw.OooO0o0(list, "productlist");
            C1907tw.OooO0o0(str6, "times");
            C1907tw.OooO0o0(str7, "cover");
            C1907tw.OooO0o0(str8, "description");
            C1907tw.OooO0o0(str9, "moduleName");
            C1907tw.OooO0o0(str10, "lableId");
            C1907tw.OooO0o0(str11, "lableName");
            C1907tw.OooO0o0(str12, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str13, "productTotal");
            C1907tw.OooO0o0(str14, "labelClassifyName");
            C1907tw.OooO0o0(str15, "labelClassifyId");
            C1907tw.OooO0o0(str16, "isFlag");
            return new Record(str, str2, str3, str4, str5, list, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Record)) {
                return false;
            }
            Record record = (Record) obj;
            return C1907tw.OooO00o(this.f431id, record.f431id) && C1907tw.OooO00o(this.url, record.url) && C1907tw.OooO00o(this.type, record.type) && C1907tw.OooO00o(this.title, record.title) && C1907tw.OooO00o(this.channelId, record.channelId) && C1907tw.OooO00o(this.productlist, record.productlist) && C1907tw.OooO00o(this.times, record.times) && C1907tw.OooO00o(this.cover, record.cover) && C1907tw.OooO00o(this.description, record.description) && C1907tw.OooO00o(this.moduleName, record.moduleName) && C1907tw.OooO00o(this.lableId, record.lableId) && C1907tw.OooO00o(this.lableName, record.lableName) && C1907tw.OooO00o(this.image, record.image) && C1907tw.OooO00o(this.productTotal, record.productTotal) && C1907tw.OooO00o(this.labelClassifyName, record.labelClassifyName) && C1907tw.OooO00o(this.labelClassifyId, record.labelClassifyId) && C1907tw.OooO00o(this.isFlag, record.isFlag) && this.lAY_CHECKED == record.lAY_CHECKED;
        }

        public final String getChannelId() {
            return this.channelId;
        }

        public final String getCover() {
            return this.cover;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getId() {
            return this.f431id;
        }

        public final String getImage() {
            return this.image;
        }

        public final boolean getLAY_CHECKED() {
            return this.lAY_CHECKED;
        }

        public final String getLabelClassifyId() {
            return this.labelClassifyId;
        }

        public final String getLabelClassifyName() {
            return this.labelClassifyName;
        }

        public final String getLableId() {
            return this.lableId;
        }

        public final String getLableName() {
            return this.lableName;
        }

        public final String getModuleName() {
            return this.moduleName;
        }

        public final String getProductTotal() {
            return this.productTotal;
        }

        public final List<Productlist> getProductlist() {
            return this.productlist;
        }

        public final String getTimes() {
            return this.times;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.f431id;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.url;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.type;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.title;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.channelId;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            List<Productlist> list = this.productlist;
            int hashCode6 = (hashCode5 + (list != null ? list.hashCode() : 0)) * 31;
            String str6 = this.times;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.cover;
            int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.description;
            int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.moduleName;
            int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.lableId;
            int hashCode11 = (hashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.lableName;
            int hashCode12 = (hashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.image;
            int hashCode13 = (hashCode12 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.productTotal;
            int hashCode14 = (hashCode13 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.labelClassifyName;
            int hashCode15 = (hashCode14 + (str14 != null ? str14.hashCode() : 0)) * 31;
            String str15 = this.labelClassifyId;
            int hashCode16 = (hashCode15 + (str15 != null ? str15.hashCode() : 0)) * 31;
            String str16 = this.isFlag;
            if (str16 != null) {
                i = str16.hashCode();
            }
            int i2 = (hashCode16 + i) * 31;
            boolean z = this.lAY_CHECKED;
            if (z) {
                z = true;
            }
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            return i2 + i3;
        }

        public final String isFlag() {
            return this.isFlag;
        }

        public final void setImage(String str) {
            C1907tw.OooO0o0(str, "<set-?>");
            this.image = str;
        }

        public final void setLabelClassifyName(String str) {
            C1907tw.OooO0o0(str, "<set-?>");
            this.labelClassifyName = str;
        }

        public final void setLableId(String str) {
            C1907tw.OooO0o0(str, "<set-?>");
            this.lableId = str;
        }

        public final void setLableName(String str) {
            C1907tw.OooO0o0(str, "<set-?>");
            this.lableName = str;
        }

        public String toString() {
            return "Record(id=" + this.f431id + ", url=" + this.url + ", type=" + this.type + ", title=" + this.title + ", channelId=" + this.channelId + ", productlist=" + this.productlist + ", times=" + this.times + ", cover=" + this.cover + ", description=" + this.description + ", moduleName=" + this.moduleName + ", lableId=" + this.lableId + ", lableName=" + this.lableName + ", image=" + this.image + ", productTotal=" + this.productTotal + ", labelClassifyName=" + this.labelClassifyName + ", labelClassifyId=" + this.labelClassifyId + ", isFlag=" + this.isFlag + ", lAY_CHECKED=" + this.lAY_CHECKED + ")";
        }
    }

    public PageEntity(int i, boolean z, boolean z2, int i2, List<Record> list, boolean z3, int i3, int i4) {
        C1907tw.OooO0o0(list, "records");
        this.current = i;
        this.hitCount = z;
        this.optimizeCountSql = z2;
        this.pages = i2;
        this.records = list;
        this.searchCount = z3;
        this.size = i3;
        this.total = i4;
    }

    public final int component1() {
        return this.current;
    }

    public final boolean component2() {
        return this.hitCount;
    }

    public final boolean component3() {
        return this.optimizeCountSql;
    }

    public final int component4() {
        return this.pages;
    }

    public final List<Record> component5() {
        return this.records;
    }

    public final boolean component6() {
        return this.searchCount;
    }

    public final int component7() {
        return this.size;
    }

    public final int component8() {
        return this.total;
    }

    public final PageEntity copy(int i, boolean z, boolean z2, int i2, List<Record> list, boolean z3, int i3, int i4) {
        C1907tw.OooO0o0(list, "records");
        return new PageEntity(i, z, z2, i2, list, z3, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageEntity)) {
            return false;
        }
        PageEntity pageEntity = (PageEntity) obj;
        return this.current == pageEntity.current && this.hitCount == pageEntity.hitCount && this.optimizeCountSql == pageEntity.optimizeCountSql && this.pages == pageEntity.pages && C1907tw.OooO00o(this.records, pageEntity.records) && this.searchCount == pageEntity.searchCount && this.size == pageEntity.size && this.total == pageEntity.total;
    }

    public final int getCurrent() {
        return this.current;
    }

    public final boolean getHitCount() {
        return this.hitCount;
    }

    public final boolean getOptimizeCountSql() {
        return this.optimizeCountSql;
    }

    public final int getPages() {
        return this.pages;
    }

    public final List<Record> getRecords() {
        return this.records;
    }

    public final boolean getSearchCount() {
        return this.searchCount;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int i = this.current * 31;
        boolean z = this.hitCount;
        int i2 = 1;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = (i + i3) * 31;
        boolean z2 = this.optimizeCountSql;
        if (z2) {
            z2 = true;
        }
        int i6 = z2 ? 1 : 0;
        int i7 = z2 ? 1 : 0;
        int i8 = (((i5 + i6) * 31) + this.pages) * 31;
        List<Record> list = this.records;
        int hashCode = (i8 + (list != null ? list.hashCode() : 0)) * 31;
        boolean z3 = this.searchCount;
        if (!z3) {
            i2 = z3 ? 1 : 0;
        }
        return ((((hashCode + i2) * 31) + this.size) * 31) + this.total;
    }

    public String toString() {
        return "PageEntity(current=" + this.current + ", hitCount=" + this.hitCount + ", optimizeCountSql=" + this.optimizeCountSql + ", pages=" + this.pages + ", records=" + this.records + ", searchCount=" + this.searchCount + ", size=" + this.size + ", total=" + this.total + ")";
    }
}
