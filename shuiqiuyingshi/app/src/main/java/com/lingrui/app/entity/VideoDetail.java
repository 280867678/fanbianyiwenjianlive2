package com.lingrui.app.entity;

import java.util.List;

/* loaded from: classes6.dex */
public class VideoDetail {
    private AdvertInfoBean advert_info;
    private int comment_count;
    private int is_collect;
    private PermissionInfoBean permission_info;
    private VodInfoBean vod_info;

    public VodInfoBean getVod_info() {
        return this.vod_info;
    }

    public void setVod_info(VodInfoBean vodInfoBean) {
        this.vod_info = vodInfoBean;
    }

    public PermissionInfoBean getPermission_info() {
        return this.permission_info;
    }

    public void setPermission_info(PermissionInfoBean permissionInfoBean) {
        this.permission_info = permissionInfoBean;
    }

    public AdvertInfoBean getAdvert_info() {
        return this.advert_info;
    }

    public void setAdvert_info(AdvertInfoBean advertInfoBean) {
        this.advert_info = advertInfoBean;
    }

    public int getIs_collect() {
        return this.is_collect;
    }

    public void setIs_collect(int i) {
        this.is_collect = i;
    }

    public int getComment_count() {
        return this.comment_count;
    }

    public void setComment_count(int i) {
        this.comment_count = i;
    }

    /* loaded from: classes6.dex */
    public static class VodInfoBean {
        private int group_id;
        private int type_id;
        private int type_id_1;
        private String vod_actor;
        private String vod_area;
        private String vod_author;
        private String vod_behind;
        private String vod_blurb;
        private String vod_class;
        private String vod_color;
        private String vod_content;
        private int vod_copyright;
        private String vod_director;
        private int vod_douban_id;
        private String vod_douban_score;
        private int vod_down;
        private String vod_down_from;
        private String vod_down_note;
        private String vod_down_server;
        private String vod_down_url;
        private String vod_duration;
        private String vod_en;
        private int vod_hits;
        private int vod_hits_day;
        private int vod_hits_month;
        private int vod_hits_week;
        private int vod_id;
        private int vod_isend;
        private String vod_jumpurl;
        private String vod_lang;
        private String vod_letter;
        private int vod_level;
        private int vod_lock;
        private String vod_name;
        private String vod_pic;
        private Object vod_pic_screenshot;
        private String vod_pic_slide;
        private String vod_pic_thumb;
        private String vod_play_from;
        private String vod_play_note;
        private String vod_play_server;
        private String vod_play_url;
        private int vod_plot;
        private String vod_plot_detail;
        private String vod_plot_name;
        private int vod_points;
        private int vod_points_down;
        private int vod_points_play;
        private String vod_pubdate;
        private String vod_pwd;
        private String vod_pwd_down;
        private String vod_pwd_down_url;
        private String vod_pwd_play;
        private String vod_pwd_play_url;
        private String vod_pwd_url;
        private String vod_rel_art;
        private String vod_rel_vod;
        private String vod_remarks;
        private String vod_reurl;
        private String vod_score;
        private int vod_score_all;
        private int vod_score_num;
        private String vod_serial;
        private String vod_state;
        private int vod_status;
        private String vod_sub;
        private String vod_tag;
        private int vod_time;
        private String vod_time_add;
        private int vod_time_hits;
        private int vod_time_make;
        private int vod_total;
        private String vod_tpl;
        private String vod_tpl_down;
        private String vod_tpl_play;
        private int vod_trysee;
        private String vod_tv;
        private int vod_up;
        private List<VodUrlWithPlayerBean> vod_url_with_player;
        private String vod_version;
        private String vod_weekday;
        private String vod_writer;
        private String vod_year;

        public int getVod_id() {
            return this.vod_id;
        }

        public void setVod_id(int i) {
            this.vod_id = i;
        }

        public int getType_id() {
            return this.type_id;
        }

        public void setType_id(int i) {
            this.type_id = i;
        }

        public int getType_id_1() {
            return this.type_id_1;
        }

        public void setType_id_1(int i) {
            this.type_id_1 = i;
        }

        public int getGroup_id() {
            return this.group_id;
        }

        public void setGroup_id(int i) {
            this.group_id = i;
        }

        public String getVod_name() {
            return this.vod_name;
        }

        public void setVod_name(String str) {
            this.vod_name = str;
        }

        public String getVod_sub() {
            return this.vod_sub;
        }

        public void setVod_sub(String str) {
            this.vod_sub = str;
        }

        public String getVod_en() {
            return this.vod_en;
        }

        public void setVod_en(String str) {
            this.vod_en = str;
        }

        public int getVod_status() {
            return this.vod_status;
        }

        public void setVod_status(int i) {
            this.vod_status = i;
        }

        public String getVod_letter() {
            return this.vod_letter;
        }

        public void setVod_letter(String str) {
            this.vod_letter = str;
        }

        public String getVod_color() {
            return this.vod_color;
        }

        public void setVod_color(String str) {
            this.vod_color = str;
        }

        public String getVod_tag() {
            return this.vod_tag;
        }

        public void setVod_tag(String str) {
            this.vod_tag = str;
        }

        public String getVod_class() {
            return this.vod_class;
        }

        public void setVod_class(String str) {
            this.vod_class = str;
        }

        public String getVod_pic() {
            return this.vod_pic;
        }

        public void setVod_pic(String str) {
            this.vod_pic = str;
        }

        public String getVod_pic_thumb() {
            return this.vod_pic_thumb;
        }

        public void setVod_pic_thumb(String str) {
            this.vod_pic_thumb = str;
        }

        public String getVod_pic_slide() {
            return this.vod_pic_slide;
        }

        public void setVod_pic_slide(String str) {
            this.vod_pic_slide = str;
        }

        public Object getVod_pic_screenshot() {
            return this.vod_pic_screenshot;
        }

        public void setVod_pic_screenshot(Object obj) {
            this.vod_pic_screenshot = obj;
        }

        public String getVod_actor() {
            return this.vod_actor;
        }

        public void setVod_actor(String str) {
            this.vod_actor = str;
        }

        public String getVod_director() {
            return this.vod_director;
        }

        public void setVod_director(String str) {
            this.vod_director = str;
        }

        public String getVod_writer() {
            return this.vod_writer;
        }

        public void setVod_writer(String str) {
            this.vod_writer = str;
        }

        public String getVod_behind() {
            return this.vod_behind;
        }

        public void setVod_behind(String str) {
            this.vod_behind = str;
        }

        public String getVod_blurb() {
            return this.vod_blurb;
        }

        public void setVod_blurb(String str) {
            this.vod_blurb = str;
        }

        public String getVod_remarks() {
            return this.vod_remarks;
        }

        public void setVod_remarks(String str) {
            this.vod_remarks = str;
        }

        public String getVod_pubdate() {
            return this.vod_pubdate;
        }

        public void setVod_pubdate(String str) {
            this.vod_pubdate = str;
        }

        public int getVod_total() {
            return this.vod_total;
        }

        public void setVod_total(int i) {
            this.vod_total = i;
        }

        public String getVod_serial() {
            return this.vod_serial;
        }

        public void setVod_serial(String str) {
            this.vod_serial = str;
        }

        public String getVod_tv() {
            return this.vod_tv;
        }

        public void setVod_tv(String str) {
            this.vod_tv = str;
        }

        public String getVod_weekday() {
            return this.vod_weekday;
        }

        public void setVod_weekday(String str) {
            this.vod_weekday = str;
        }

        public String getVod_area() {
            return this.vod_area;
        }

        public void setVod_area(String str) {
            this.vod_area = str;
        }

        public String getVod_lang() {
            return this.vod_lang;
        }

        public void setVod_lang(String str) {
            this.vod_lang = str;
        }

        public String getVod_year() {
            return this.vod_year;
        }

        public void setVod_year(String str) {
            this.vod_year = str;
        }

        public String getVod_version() {
            return this.vod_version;
        }

        public void setVod_version(String str) {
            this.vod_version = str;
        }

        public String getVod_state() {
            return this.vod_state;
        }

        public void setVod_state(String str) {
            this.vod_state = str;
        }

        public String getVod_author() {
            return this.vod_author;
        }

        public void setVod_author(String str) {
            this.vod_author = str;
        }

        public String getVod_jumpurl() {
            return this.vod_jumpurl;
        }

        public void setVod_jumpurl(String str) {
            this.vod_jumpurl = str;
        }

        public String getVod_tpl() {
            return this.vod_tpl;
        }

        public void setVod_tpl(String str) {
            this.vod_tpl = str;
        }

        public String getVod_tpl_play() {
            return this.vod_tpl_play;
        }

        public void setVod_tpl_play(String str) {
            this.vod_tpl_play = str;
        }

        public String getVod_tpl_down() {
            return this.vod_tpl_down;
        }

        public void setVod_tpl_down(String str) {
            this.vod_tpl_down = str;
        }

        public int getVod_isend() {
            return this.vod_isend;
        }

        public void setVod_isend(int i) {
            this.vod_isend = i;
        }

        public int getVod_lock() {
            return this.vod_lock;
        }

        public void setVod_lock(int i) {
            this.vod_lock = i;
        }

        public int getVod_level() {
            return this.vod_level;
        }

        public void setVod_level(int i) {
            this.vod_level = i;
        }

        public int getVod_copyright() {
            return this.vod_copyright;
        }

        public void setVod_copyright(int i) {
            this.vod_copyright = i;
        }

        public int getVod_points() {
            return this.vod_points;
        }

        public void setVod_points(int i) {
            this.vod_points = i;
        }

        public int getVod_points_play() {
            return this.vod_points_play;
        }

        public void setVod_points_play(int i) {
            this.vod_points_play = i;
        }

        public int getVod_points_down() {
            return this.vod_points_down;
        }

        public void setVod_points_down(int i) {
            this.vod_points_down = i;
        }

        public int getVod_hits() {
            return this.vod_hits;
        }

        public void setVod_hits(int i) {
            this.vod_hits = i;
        }

        public int getVod_hits_day() {
            return this.vod_hits_day;
        }

        public void setVod_hits_day(int i) {
            this.vod_hits_day = i;
        }

        public int getVod_hits_week() {
            return this.vod_hits_week;
        }

        public void setVod_hits_week(int i) {
            this.vod_hits_week = i;
        }

        public int getVod_hits_month() {
            return this.vod_hits_month;
        }

        public void setVod_hits_month(int i) {
            this.vod_hits_month = i;
        }

        public String getVod_duration() {
            return this.vod_duration;
        }

        public void setVod_duration(String str) {
            this.vod_duration = str;
        }

        public int getVod_up() {
            return this.vod_up;
        }

        public void setVod_up(int i) {
            this.vod_up = i;
        }

        public int getVod_down() {
            return this.vod_down;
        }

        public void setVod_down(int i) {
            this.vod_down = i;
        }

        public String getVod_score() {
            return this.vod_score;
        }

        public void setVod_score(String str) {
            this.vod_score = str;
        }

        public int getVod_score_all() {
            return this.vod_score_all;
        }

        public void setVod_score_all(int i) {
            this.vod_score_all = i;
        }

        public int getVod_score_num() {
            return this.vod_score_num;
        }

        public void setVod_score_num(int i) {
            this.vod_score_num = i;
        }

        public int getVod_time() {
            return this.vod_time;
        }

        public void setVod_time(int i) {
            this.vod_time = i;
        }

        public String getVod_time_add() {
            return this.vod_time_add;
        }

        public void setVod_time_add(String str) {
            this.vod_time_add = str;
        }

        public int getVod_time_hits() {
            return this.vod_time_hits;
        }

        public void setVod_time_hits(int i) {
            this.vod_time_hits = i;
        }

        public int getVod_time_make() {
            return this.vod_time_make;
        }

        public void setVod_time_make(int i) {
            this.vod_time_make = i;
        }

        public int getVod_trysee() {
            return this.vod_trysee;
        }

        public void setVod_trysee(int i) {
            this.vod_trysee = i;
        }

        public int getVod_douban_id() {
            return this.vod_douban_id;
        }

        public void setVod_douban_id(int i) {
            this.vod_douban_id = i;
        }

        public String getVod_douban_score() {
            return this.vod_douban_score;
        }

        public void setVod_douban_score(String str) {
            this.vod_douban_score = str;
        }

        public String getVod_reurl() {
            return this.vod_reurl;
        }

        public void setVod_reurl(String str) {
            this.vod_reurl = str;
        }

        public String getVod_rel_vod() {
            return this.vod_rel_vod;
        }

        public void setVod_rel_vod(String str) {
            this.vod_rel_vod = str;
        }

        public String getVod_rel_art() {
            return this.vod_rel_art;
        }

        public void setVod_rel_art(String str) {
            this.vod_rel_art = str;
        }

        public String getVod_pwd() {
            return this.vod_pwd;
        }

        public void setVod_pwd(String str) {
            this.vod_pwd = str;
        }

        public String getVod_pwd_url() {
            return this.vod_pwd_url;
        }

        public void setVod_pwd_url(String str) {
            this.vod_pwd_url = str;
        }

        public String getVod_pwd_play() {
            return this.vod_pwd_play;
        }

        public void setVod_pwd_play(String str) {
            this.vod_pwd_play = str;
        }

        public String getVod_pwd_play_url() {
            return this.vod_pwd_play_url;
        }

        public void setVod_pwd_play_url(String str) {
            this.vod_pwd_play_url = str;
        }

        public String getVod_pwd_down() {
            return this.vod_pwd_down;
        }

        public void setVod_pwd_down(String str) {
            this.vod_pwd_down = str;
        }

        public String getVod_pwd_down_url() {
            return this.vod_pwd_down_url;
        }

        public void setVod_pwd_down_url(String str) {
            this.vod_pwd_down_url = str;
        }

        public String getVod_content() {
            return this.vod_content;
        }

        public void setVod_content(String str) {
            this.vod_content = str;
        }

        public String getVod_play_from() {
            return this.vod_play_from;
        }

        public void setVod_play_from(String str) {
            this.vod_play_from = str;
        }

        public String getVod_play_server() {
            return this.vod_play_server;
        }

        public void setVod_play_server(String str) {
            this.vod_play_server = str;
        }

        public String getVod_play_note() {
            return this.vod_play_note;
        }

        public void setVod_play_note(String str) {
            this.vod_play_note = str;
        }

        public String getVod_play_url() {
            return this.vod_play_url;
        }

        public void setVod_play_url(String str) {
            this.vod_play_url = str;
        }

        public String getVod_down_from() {
            return this.vod_down_from;
        }

        public void setVod_down_from(String str) {
            this.vod_down_from = str;
        }

        public String getVod_down_server() {
            return this.vod_down_server;
        }

        public void setVod_down_server(String str) {
            this.vod_down_server = str;
        }

        public String getVod_down_note() {
            return this.vod_down_note;
        }

        public void setVod_down_note(String str) {
            this.vod_down_note = str;
        }

        public String getVod_down_url() {
            return this.vod_down_url;
        }

        public void setVod_down_url(String str) {
            this.vod_down_url = str;
        }

        public int getVod_plot() {
            return this.vod_plot;
        }

        public void setVod_plot(int i) {
            this.vod_plot = i;
        }

        public String getVod_plot_name() {
            return this.vod_plot_name;
        }

        public void setVod_plot_name(String str) {
            this.vod_plot_name = str;
        }

        public String getVod_plot_detail() {
            return this.vod_plot_detail;
        }

        public void setVod_plot_detail(String str) {
            this.vod_plot_detail = str;
        }

        public List<VodUrlWithPlayerBean> getVod_url_with_player() {
            return this.vod_url_with_player;
        }

        public void setVod_url_with_player(List<VodUrlWithPlayerBean> list) {
            this.vod_url_with_player = list;
        }

        /* loaded from: classes6.dex */
        public static class VodUrlWithPlayerBean {
            private String code;
            private String duration;
            private String headers;
            private String link_features;
            private String name;
            private String parse_after_config_enable;
            private String parse_after_config_features;
            private String parse_after_config_user_agent;
            private List<String> parse_api;
            private String player_icon;
            private String subtitle_field;
            private String un_link_features;
            private String url;
            private List<String> urlList;
            private int urlSize;
            private String user_agent;

            public String getName() {
                return this.name;
            }

            public void setName(String str) {
                this.name = str;
            }

            public String getCode() {
                return this.code;
            }

            public void setCode(String str) {
                this.code = str;
            }

            public String getUrl() {
                return this.url;
            }

            public void setUrl(String str) {
                this.url = str;
            }

            public List<String> getUrlList() {
                return this.urlList;
            }

            public void setUrlList(List<String> list) {
                this.urlList = list;
            }

            public int getUrlSize() {
                return this.urlSize;
            }

            public void setUrlSize(int i) {
                this.urlSize = i;
            }

            public List<String> getParse_api() {
                return this.parse_api;
            }

            public void setParse_api(List<String> list) {
                this.parse_api = list;
            }

            public String getSubtitle_field() {
                return this.subtitle_field;
            }

            public void setSubtitle_field(String str) {
                this.subtitle_field = str;
            }

            public String getUser_agent() {
                return this.user_agent;
            }

            public void setUser_agent(String str) {
                this.user_agent = str;
            }

            public String getHeaders() {
                return this.headers;
            }

            public void setHeaders(String str) {
                this.headers = str;
            }

            public String getLink_features() {
                return this.link_features;
            }

            public void setLink_features(String str) {
                this.link_features = str;
            }

            public String getUn_link_features() {
                return this.un_link_features;
            }

            public void setUn_link_features(String str) {
                this.un_link_features = str;
            }

            public String getParse_after_config_enable() {
                return this.parse_after_config_enable;
            }

            public void setParse_after_config_enable(String str) {
                this.parse_after_config_enable = str;
            }

            public String getParse_after_config_features() {
                return this.parse_after_config_features;
            }

            public void setParse_after_config_features(String str) {
                this.parse_after_config_features = str;
            }

            public String getParse_after_config_user_agent() {
                return this.parse_after_config_user_agent;
            }

            public void setParse_after_config_user_agent(String str) {
                this.parse_after_config_user_agent = str;
            }

            public String getPlayer_icon() {
                return this.player_icon;
            }

            public void setPlayer_icon(String str) {
                this.player_icon = str;
            }

            public String getDuration() {
                return this.duration;
            }

            public void setDuration(String str) {
                this.duration = str;
            }
        }
    }

    /* loaded from: classes6.dex */
    public static class PermissionInfoBean {
        private int download_need_permission;
        private int download_permission;
        private int load_advert;
        private int play_need_permission;
        private int play_permission;
        private String trysee;
        private int trysee_permission;

        public int getPlay_permission() {
            return this.play_permission;
        }

        public void setPlay_permission(int i) {
            this.play_permission = i;
        }

        public int getDownload_permission() {
            return this.download_permission;
        }

        public void setDownload_permission(int i) {
            this.download_permission = i;
        }

        public int getTrysee_permission() {
            return this.trysee_permission;
        }

        public void setTrysee_permission(int i) {
            this.trysee_permission = i;
        }

        public int getPlay_need_permission() {
            return this.play_need_permission;
        }

        public void setPlay_need_permission(int i) {
            this.play_need_permission = i;
        }

        public int getDownload_need_permission() {
            return this.download_need_permission;
        }

        public void setDownload_need_permission(int i) {
            this.download_need_permission = i;
        }

        public String getTrysee() {
            return this.trysee;
        }

        public void setTrysee(String str) {
            this.trysee = str;
        }

        public int getLoad_advert() {
            return this.load_advert;
        }

        public void setLoad_advert(int i) {
            this.load_advert = i;
        }
    }

    /* loaded from: classes6.dex */
    public static class AdvertInfoBean {
        private List<?> init_advert_list;
        private List<PauseAdvertListBean> pause_advert_list;

        public List<?> getInit_advert_list() {
            return this.init_advert_list;
        }

        public void setInit_advert_list(List<?> list) {
            this.init_advert_list = list;
        }

        public List<PauseAdvertListBean> getPause_advert_list() {
            return this.pause_advert_list;
        }

        public void setPause_advert_list(List<PauseAdvertListBean> list) {
            this.pause_advert_list = list;
        }

        /* loaded from: classes6.dex */
        public static class PauseAdvertListBean {
            private String content;
            private long end_time;
            private String headers;
            private int id;
            private String name;
            private int position;
            private String req_content;
            private int req_type;
            private int skip_time;
            private int start_time;
            private int status;
            private int time;

            public int getId() {
                return this.id;
            }

            public void setId(int i) {
                this.id = i;
            }

            public String getName() {
                return this.name;
            }

            public void setName(String str) {
                this.name = str;
            }

            public int getPosition() {
                return this.position;
            }

            public void setPosition(int i) {
                this.position = i;
            }

            public int getStatus() {
                return this.status;
            }

            public void setStatus(int i) {
                this.status = i;
            }

            public int getStart_time() {
                return this.start_time;
            }

            public void setStart_time(int i) {
                this.start_time = i;
            }

            public long getEnd_time() {
                return this.end_time;
            }

            public void setEnd_time(long j) {
                this.end_time = j;
            }

            public String getContent() {
                return this.content;
            }

            public void setContent(String str) {
                this.content = str;
            }

            public int getReq_type() {
                return this.req_type;
            }

            public void setReq_type(int i) {
                this.req_type = i;
            }

            public String getReq_content() {
                return this.req_content;
            }

            public void setReq_content(String str) {
                this.req_content = str;
            }

            public String getHeaders() {
                return this.headers;
            }

            public void setHeaders(String str) {
                this.headers = str;
            }

            public int getTime() {
                return this.time;
            }

            public void setTime(int i) {
                this.time = i;
            }

            public int getSkip_time() {
                return this.skip_time;
            }

            public void setSkip_time(int i) {
                this.skip_time = i;
            }
        }
    }
}
