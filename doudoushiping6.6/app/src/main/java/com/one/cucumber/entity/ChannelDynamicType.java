package com.one.cucumber.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes4.dex */
public class ChannelDynamicType extends Type {
    private int code;
    private int count;
    private List<DataBean> data;
    private String enumCode;
    private String msg;
    private int pageCount;
    private int pageNo;
    private int pageSize;
    private boolean success;

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public String getEnumCode() {
        return this.enumCode;
    }

    public void setEnumCode(String str) {
        this.enumCode = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public void setPageCount(int i) {
        this.pageCount = i;
    }

    public int getPageNo() {
        return this.pageNo;
    }

    public void setPageNo(int i) {
        this.pageNo = i;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public List<DataBean> getData() {
        return this.data;
    }

    public void setData(List<DataBean> list) {
        this.data = list;
    }

    /* loaded from: classes4.dex */
    public static class DataBean {
        private AddressBean address;
        private AllCoversBean allCovers;
        private int clsId;
        private String cover;

        /* renamed from: id */
        private int f29490id;
        private String mins;
        private List<MovListBean> movList;
        private String movName;
        private String movScore;
        private MovSizeBean movSize;
        private String movSnOri;
        private String name;
        private int navId;
        private int playCnt;
        private int selectionType;
        private String thumbnail;

        public int getClsId() {
            return this.clsId;
        }

        public void setClsId(int i) {
            this.clsId = i;
        }

        public int getId() {
            return this.f29490id;
        }

        public void setId(int i) {
            this.f29490id = i;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getNavId() {
            return this.navId;
        }

        public void setNavId(int i) {
            this.navId = i;
        }

        public int getSelectionType() {
            return this.selectionType;
        }

        public void setSelectionType(int i) {
            this.selectionType = i;
        }

        public List<MovListBean> getMovList() {
            return this.movList;
        }

        public void setMovList(List<MovListBean> list) {
            this.movList = list;
        }

        /* loaded from: classes4.dex */
        public static class MovListBean {
            private AddressBean address;
            private AllCoversBean allCovers;
            private String cover;

            /* renamed from: id */
            private int f29491id;
            private String mins;
            private String movName;
            private String movScore;
            private MovSizeBean movSize;
            private String movSnOri;
            private int playCnt;
            private String thumbnail;

            public AddressBean getAddress() {
                return this.address;
            }

            public void setAddress(AddressBean addressBean) {
                this.address = addressBean;
            }

            public AllCoversBean getAllCovers() {
                return this.allCovers;
            }

            public void setAllCovers(AllCoversBean allCoversBean) {
                this.allCovers = allCoversBean;
            }

            public String getCover() {
                return this.cover;
            }

            public void setCover(String str) {
                this.cover = str;
            }

            public int getId() {
                return this.f29491id;
            }

            public void setId(int i) {
                this.f29491id = i;
            }

            public String getMins() {
                return this.mins;
            }

            public void setMins(String str) {
                this.mins = str;
            }

            public String getMovName() {
                return this.movName;
            }

            public void setMovName(String str) {
                this.movName = str;
            }

            public String getMovScore() {
                return this.movScore;
            }

            public void setMovScore(String str) {
                this.movScore = str;
            }

            public MovSizeBean getMovSize() {
                return this.movSize;
            }

            public void setMovSize(MovSizeBean movSizeBean) {
                this.movSize = movSizeBean;
            }

            public String getMovSnOri() {
                return this.movSnOri;
            }

            public void setMovSnOri(String str) {
                this.movSnOri = str;
            }

            public int getPlayCnt() {
                return this.playCnt;
            }

            public void setPlayCnt(int i) {
                this.playCnt = i;
            }

            public String getThumbnail() {
                return this.thumbnail;
            }

            public void setThumbnail(String str) {
                this.thumbnail = str;
            }

            /* loaded from: classes4.dex */
            public static class AllCoversBean {
                private String horizontal_large;
                private String horizontal_small;
                private String vertical_large;
                private String vertical_small;

                public String getVertical_small() {
                    return this.vertical_small;
                }

                public void setVertical_small(String str) {
                    this.vertical_small = str;
                }

                public String getHorizontal_large() {
                    return this.horizontal_large;
                }

                public void setHorizontal_large(String str) {
                    this.horizontal_large = str;
                }

                public String getHorizontal_small() {
                    return this.horizontal_small;
                }

                public void setHorizontal_small(String str) {
                    this.horizontal_small = str;
                }

                public String getVertical_large() {
                    return this.vertical_large;
                }

                public void setVertical_large(String str) {
                    this.vertical_large = str;
                }
            }

            /* loaded from: classes4.dex */
            public static class MovSizeBean {
                @SerializedName("360P")
                private String _$360P;

                public String get_$360P() {
                    return this._$360P;
                }

                public void set_$360P(String str) {
                    this._$360P = str;
                }
            }
        }

        public AddressBean getAddress() {
            return this.address;
        }

        public void setAddress(AddressBean addressBean) {
            this.address = addressBean;
        }

        public AllCoversBean getAllCovers() {
            return this.allCovers;
        }

        public void setAllCovers(AllCoversBean allCoversBean) {
            this.allCovers = allCoversBean;
        }

        public String getCover() {
            return this.cover;
        }

        public void setCover(String str) {
            this.cover = str;
        }

        public String getMins() {
            return this.mins;
        }

        public void setMins(String str) {
            this.mins = str;
        }

        public String getMovName() {
            return this.movName;
        }

        public void setMovName(String str) {
            this.movName = str;
        }

        public String getMovScore() {
            return this.movScore;
        }

        public void setMovScore(String str) {
            this.movScore = str;
        }

        public MovSizeBean getMovSize() {
            return this.movSize;
        }

        public void setMovSize(MovSizeBean movSizeBean) {
            this.movSize = movSizeBean;
        }

        public String getMovSnOri() {
            return this.movSnOri;
        }

        public void setMovSnOri(String str) {
            this.movSnOri = str;
        }

        public int getPlayCnt() {
            return this.playCnt;
        }

        public void setPlayCnt(int i) {
            this.playCnt = i;
        }

        public String getThumbnail() {
            return this.thumbnail;
        }

        public void setThumbnail(String str) {
            this.thumbnail = str;
        }

        /* loaded from: classes4.dex */
        public static class AllCoversBean {
            private String horizontal_large;
            private String horizontal_small;
            private String vertical_large;
            private String vertical_small;

            public String getHorizontal_large() {
                return this.horizontal_large;
            }

            public void setHorizontal_large(String str) {
                this.horizontal_large = str;
            }

            public String getVertical_small() {
                return this.vertical_small;
            }

            public void setVertical_small(String str) {
                this.vertical_small = str;
            }

            public String getHorizontal_small() {
                return this.horizontal_small;
            }

            public void setHorizontal_small(String str) {
                this.horizontal_small = str;
            }

            public String getVertical_large() {
                return this.vertical_large;
            }

            public void setVertical_large(String str) {
                this.vertical_large = str;
            }
        }

        /* loaded from: classes4.dex */
        public static class MovSizeBean {
            @SerializedName("360P")
            private String _$360P;

            public String get_$360P() {
                return this._$360P;
            }

            public void set_$360P(String str) {
                this._$360P = str;
            }
        }
    }
}
