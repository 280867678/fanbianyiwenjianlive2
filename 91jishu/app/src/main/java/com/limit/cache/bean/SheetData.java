package com.limit.cache.bean;

import com.stx.xhb.xbanner.p366h.AbstractC6326a;
import java.util.List;

/* loaded from: classes.dex */
public class SheetData {
    private SheetBody body;
    private List<SheetHeader> header_data;

    /* loaded from: classes.dex */
    public class SheetBody {
        private String current_page;
        private List<SheetList> data;
        private String last_page;
        private String per_page;
        private String total;

        /* loaded from: classes.dex */
        public class SheetList {
            private String cover;

            /* renamed from: id */
            private String f22856id;
            private int read_num;
            private String title;

            public SheetList() {
            }

            public String getCover() {
                return this.cover;
            }

            public String getId() {
                return this.f22856id;
            }

            public int getRead_num() {
                return this.read_num;
            }

            public String getTitle() {
                return this.title;
            }

            public void setCover(String str) {
                this.cover = str;
            }

            public void setId(String str) {
                this.f22856id = str;
            }

            public void setRead_num(int i) {
                this.read_num = i;
            }

            public void setTitle(String str) {
                this.title = str;
            }
        }

        public SheetBody() {
        }

        public String getCurrent_page() {
            return this.current_page;
        }

        public List<SheetList> getData() {
            return this.data;
        }

        public String getLast_page() {
            return this.last_page;
        }

        public String getPer_page() {
            return this.per_page;
        }

        public String getTotal() {
            return this.total;
        }

        public void setCurrent_page(String str) {
            this.current_page = str;
        }

        public void setData(List<SheetList> list) {
            this.data = list;
        }

        public void setLast_page(String str) {
            this.last_page = str;
        }

        public void setPer_page(String str) {
            this.per_page = str;
        }

        public void setTotal(String str) {
            this.total = str;
        }
    }

    /* loaded from: classes.dex */
    public class SheetHeader extends AbstractC6326a {
        private String cover;

        /* renamed from: id */
        private String f22857id;
        private int read_num;
        private String title;

        public SheetHeader() {
        }

        public String getCover() {
            return this.cover;
        }

        public String getId() {
            return this.f22857id;
        }

        public int getRead_num() {
            return this.read_num;
        }

        public String getTitle() {
            return this.title;
        }

        public Object getXBannerUrl() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public void setId(String str) {
            this.f22857id = str;
        }

        public void setRead_num(int i) {
            this.read_num = i;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public SheetBody getBody() {
        return this.body;
    }

    public List<SheetHeader> getHeader_data() {
        return this.header_data;
    }

    public void setBody(SheetBody sheetBody) {
        this.body = sheetBody;
    }

    public void setHeader_data(List<SheetHeader> list) {
        this.header_data = list;
    }
}
