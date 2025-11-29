package com.seven.movie.commonservice.lvideo.bean;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.List;

/* loaded from: classes10.dex */
public class PhotoAlbumBean {
    private String invitationCode;
    private MapBean map;

    public MapBean getMap() {
        return this.map;
    }

    public void setMap(MapBean mapBean) {
        this.map = mapBean;
    }

    public String getInvitationCode() {
        return this.invitationCode;
    }

    public void setInvitationCode(String str) {
        this.invitationCode = str;
    }

    /* loaded from: classes10.dex */
    public static class MapBean {
        private TailBean head;
        private TailBean tail;

        public TailBean getHead() {
            return this.head;
        }

        public void setHead(TailBean tailBean) {
            this.head = tailBean;
        }

        public TailBean getTail() {
            return this.tail;
        }

        public void setTail(TailBean tailBean) {
            this.tail = tailBean;
        }

        /* loaded from: classes10.dex */
        public static class TailBean {
            private HorizontalVodBean horizontalVod;
            private VerticalVodBean verticalVod;

            public HorizontalVodBean getHorizontalVod() {
                return this.horizontalVod;
            }

            public void setHorizontalVod(HorizontalVodBean horizontalVodBean) {
                this.horizontalVod = horizontalVodBean;
            }

            public VerticalVodBean getVerticalVod() {
                return this.verticalVod;
            }

            public void setVerticalVod(VerticalVodBean verticalVodBean) {
                this.verticalVod = verticalVodBean;
            }

            /* loaded from: classes10.dex */
            public static class HorizontalVodBean {
                private List<Integer> pos;
                private String url;

                public String getUrl() {
                    return this.url;
                }

                public void setUrl(String str) {
                    this.url = str;
                }

                public List<Integer> getPos() {
                    return this.pos;
                }

                public void setPos(List<Integer> list) {
                    this.pos = list;
                }

                public String getHostUrl() {
                    return SessionManager.getDefault().getVideoHost(StringUtils.emptyString(this.url));
                }
            }

            /* loaded from: classes10.dex */
            public static class VerticalVodBean {
                private List<Integer> pos;
                private String url;

                public String getUrl() {
                    return this.url;
                }

                public void setUrl(String str) {
                    this.url = str;
                }

                public List<Integer> getPos() {
                    return this.pos;
                }

                public void setPos(List<Integer> list) {
                    this.pos = list;
                }

                public String getHostUrl() {
                    return SessionManager.getDefault().getVideoHost(StringUtils.emptyString(this.url));
                }
            }
        }
    }
}
