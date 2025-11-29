package com.seven.movie.p060ad.app.service;

import android.util.Log;
import com.common.use.util.ArrayUtils;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: com.seven.movie.ad.app.service.NoticeLoader */
/* loaded from: classes8.dex */
public class NoticeLoader {
    private static final String KEY_NOTICE_DATA = "key_notice_data";
    private static final String KEY_NOTICE_READ_TIME_FUNC_PAGE = "key_notice_read_time_func_page";
    private static final String KEY_NOTICE_READ_TIME_POP = "key_notice_read_time_pop";
    private static final String KEY_NOTICE_READ_TIME_REGISTER = "key_notice_read_time_register";
    private static final String KEY_NOTICE_READ_TIME_TOP = "key_notice_read_time_top";
    private static final String KEY_NOTICE_READ_TIME_TOURIST = "key_notice_read_time_tourist";
    private static final String KEY_NOTICE_READ_TIME_WATCH_FINISH = "key_notice_read_time_watch_finish";
    private static NoticeLoader instance;
    private FuncPagePop mFuncPagePop;
    private List<SessionNotice> mSessionNotices = new ArrayList();
    private List<SessionNotice> topNotices = new ArrayList();
    private List<SessionNotice> popNotices = new ArrayList();
    private List<SessionNotice> touristNotices = new ArrayList();
    private List<SessionNotice> registerSuccessNotices = new ArrayList();
    private List<SessionNotice> watchCountFinishNotices = new ArrayList();
    private List<SessionNotice> communityNotices = new ArrayList();

    public static NoticeLoader getInstance() {
        if (instance == null) {
            instance = new NoticeLoader();
        }
        return instance;
    }

    public void putNotice(List<SessionNotice> list) {
        clearNotice();
        if (ArrayUtils.isEmpty(list)) {
            SessionManager.getDefault().putCommonCache(KEY_NOTICE_DATA, "");
            return;
        }
        this.mSessionNotices.addAll(list);
        SessionManager.getDefault().putCommonCache(KEY_NOTICE_DATA, GsonUtils.toJson(list));
    }

    public void clearNotice() {
        this.mSessionNotices.clear();
        this.topNotices.clear();
        this.popNotices.clear();
        this.touristNotices.clear();
        this.registerSuccessNotices.clear();
        this.watchCountFinishNotices.clear();
        this.communityNotices.clear();
        this.mFuncPagePop = null;
    }

    private List<SessionNotice> getNotice() {
        if (ArrayUtils.isNotEmpty(this.mSessionNotices)) {
            return this.mSessionNotices;
        }
        String commonCache = SessionManager.getDefault().getCommonCache(KEY_NOTICE_DATA);
        if (StringUtils.isEmpty(commonCache)) {
            return this.mSessionNotices;
        }
        try {
            List<SessionNotice> list = (List) GsonUtils.fromJson(commonCache, new TypeToken<List<SessionNotice>>() { // from class: com.seven.movie.ad.app.service.NoticeLoader.1
            }.getType());
            if (ArrayUtils.isNotEmpty(list)) {
                return list;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.mSessionNotices;
    }

    public void parseNoticeData() {
        List<SessionNotice> notice = getInstance().getNotice();
        if (!ArrayUtils.isEmpty(notice)) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < notice.size(); i++) {
                SessionNotice sessionNotice = notice.get(i);
                sessionNotice.setIndex(i);
                if (sessionNotice.getTabType() == 3) {
                    if (!(sessionNotice.getShowPosition() == null || sessionNotice.getShowPosition().intValue() == 0)) {
                        arrayList.add(sessionNotice);
                    }
                } else if (sessionNotice.getTabType() == 4) {
                    this.communityNotices.add(sessionNotice);
                } else {
                    int noticeType = sessionNotice.getNoticeType();
                    if (noticeType == 1) {
                        this.topNotices.add(sessionNotice);
                    } else if (noticeType == 2) {
                        this.popNotices.add(sessionNotice);
                    } else if (noticeType == 3) {
                        parsePopMode(sessionNotice);
                    }
                }
            }
            this.mFuncPagePop = new FuncPagePop(arrayList);
            Log.i("TT", "popNotices:" + this.popNotices.size());
        }
    }

    private void parsePopMode(SessionNotice sessionNotice) {
        if (sessionNotice != null) {
            int ejectionMode = sessionNotice.getEjectionMode();
            if (ejectionMode == 1) {
                this.popNotices.add(sessionNotice);
            } else if (ejectionMode == 2) {
                this.popNotices.add(sessionNotice);
            } else if (ejectionMode == 3) {
                this.touristNotices.add(sessionNotice);
            } else if (ejectionMode == 4) {
                this.registerSuccessNotices.add(sessionNotice);
            } else if (ejectionMode == 5) {
                this.watchCountFinishNotices.add(sessionNotice);
            }
        }
    }

    public List<SessionNotice> fetchTop() {
        return filterIsNotToday(KEY_NOTICE_READ_TIME_TOP, this.topNotices);
    }

    public List<SessionNotice> fetchPop() {
        return filterIsNotToday(KEY_NOTICE_READ_TIME_POP, this.popNotices);
    }

    public List<SessionNotice> fetchTouristNotice() {
        long commonLongCache = SessionManager.getDefault().getCommonLongCache(KEY_NOTICE_READ_TIME_TOURIST);
        SessionManager.getDefault().putCommonCache(KEY_NOTICE_READ_TIME_TOURIST, System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.touristNotices);
        return (commonLongCache != 0 && TimeUtils.isToday(commonLongCache)) ? new ArrayList() : arrayList;
    }

    public List<SessionNotice> fetchRegisterSuccess() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.registerSuccessNotices);
        return arrayList;
    }

    public List<SessionNotice> fetchWatchCountFinish() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.watchCountFinishNotices);
        return arrayList;
    }

    public List<SessionNotice> fetchFuncPageById(int i) {
        if (this.mFuncPagePop == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mFuncPagePop.fetchNoticeById(i, false));
        return filterIsNotToday("key_notice_read_time_func_page_" + i, arrayList);
    }

    public List<SessionNotice> fetchAllPop() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getInstance().fetchPop());
        if (!SessionManager.getDefault().isLogin()) {
            arrayList.addAll(getInstance().fetchTouristNotice());
        }
        sortDesc(arrayList);
        return arrayList;
    }

    private List<SessionNotice> filterIsNotToday(String str, List<SessionNotice> list) {
        long commonLongCache = SessionManager.getDefault().getCommonLongCache(str);
        SessionManager.getDefault().putCommonCache(str, System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        if (commonLongCache == 0) {
            arrayList.addAll(list);
            return arrayList;
        }
        for (SessionNotice sessionNotice : list) {
            if (sessionNotice.getEjectionMode() != 2) {
                arrayList.add(sessionNotice);
            } else if (!TimeUtils.isToday(commonLongCache)) {
                arrayList.add(sessionNotice);
            }
        }
        return arrayList;
    }

    public List<SessionNotice> sortDesc(List<SessionNotice> list) {
        if (ArrayUtils.isEmpty(list)) {
            return list;
        }
        Collections.sort(list, new Comparator<SessionNotice>() { // from class: com.seven.movie.ad.app.service.NoticeLoader.2
            public int compare(SessionNotice sessionNotice, SessionNotice sessionNotice2) {
                return sessionNotice.getIndex() - sessionNotice2.getIndex();
            }
        });
        return list;
    }

    public List<SessionNotice> getCommunityNotices() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.communityNotices);
        return arrayList;
    }
}
