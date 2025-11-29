package com.seven.movie.commonservice.operation.bean;

import com.common.use.util.StringUtils;

public class SecondCollectEvent {
    public static final int CUSTOMER_FEEDBACK = 6;
    public static final int CUSTOMER_MY = 2;
    public static final int CUSTOMER_RECHANGE_RECORD = 4;
    public static final int CUSTOMER_RECHANGE_VIP = 3;
    public static final int CUSTOMER_SERVICE = 1;
    public static final int CUSTOMER_WITHDRAW_RECORD = 5;
    private static final String EVENT_GROUP_CUSTOMER_USA = "CUSTOMER_USA";
    private static final String EVENT_GROUP_IMG_SEARCH = "IMG_SEARCH";
    private static final String EVENT_TYPE_CUSTOMER_USA_ONE = "CUSTOMER_USA_ONE";
    private static final String EVENT_TYPE_CUSTOMER_USA_THREE = "CUSTOMER_USA_THREE";
    private static final String EVENT_TYPE_CUSTOMER_USA_TWO = "CUSTOMER_USA_TWO";
    private static final String EVENT_TYPE_IMG_SEARCH_ONE = "IMG_SEARCH_ONE";
    private static final String EVENT_TYPE_IMG_SEARCH_TWO = "IMG_SEARCH_TWO";
    public static final String RECORD_TYPE_IMG_SEARCH = "record_type_img_search";
    public static final String RECORD_TYPE_IMG_SEARCH_MOVIE = "record_type_img_search_movie";
    public static final String RECORD_TYPE_USA_BIG = "record_type_usa_big";
    public static final String RECORD_TYPE_USA_NORMAL = "record_type_usa_normal";
    public static final String RECORD_TYPE_USA_PT = "record_type_usa_pt";
    private String eventGroup;
    private String eventType;

    public SecondCollectEvent(String str) {
        record(str);
    }

    public String getEventGroup() {
        return this.eventGroup;
    }

    public void setEventGroup(String str) {
        this.eventGroup = str;
    }

    public String getEventType() {
        return this.eventType;
    }

    public void setEventType(String str) {
        this.eventType = str;
    }

    private void imgSearch() {
        this.eventGroup = EVENT_GROUP_IMG_SEARCH;
        this.eventType = EVENT_TYPE_IMG_SEARCH_ONE;
    }

    private void imgSearchMovie() {
        this.eventGroup = EVENT_GROUP_IMG_SEARCH;
        this.eventType = EVENT_TYPE_IMG_SEARCH_TWO;
    }

    private void customerUsaNormal() {
        this.eventGroup = EVENT_GROUP_CUSTOMER_USA;
        this.eventType = EVENT_TYPE_CUSTOMER_USA_ONE;
    }

    private void customerUsaBig() {
        this.eventGroup = EVENT_GROUP_CUSTOMER_USA;
        this.eventType = EVENT_TYPE_CUSTOMER_USA_TWO;
    }

    private void customerUsaPT() {
        this.eventGroup = EVENT_GROUP_CUSTOMER_USA;
        this.eventType = EVENT_TYPE_CUSTOMER_USA_THREE;
    }

    public void record(String str) {
        if (!StringUtils.isEmpty(str)) {
            int i = -1;
            int hashCode = str.hashCode();
            if (hashCode != -284358196) {
                if (hashCode == 127727579) {
                    if (str.equals(RECORD_TYPE_IMG_SEARCH)) {
                        i = 0;
                    }
                }
            } else if (str.equals(RECORD_TYPE_IMG_SEARCH_MOVIE)) {
                i = 1;
            }
            if (i == 0) {
                imgSearch();
            } else if (i == 1) {
                imgSearchMovie();
            }
            if (str.startsWith(RECORD_TYPE_USA_NORMAL)) {
                customerUsaNormal();
            } else if (str.startsWith(RECORD_TYPE_USA_BIG)) {
                customerUsaBig();
            } else if (str.startsWith(RECORD_TYPE_USA_PT) != null) {
                customerUsaPT();
            }
        }
    }
}
