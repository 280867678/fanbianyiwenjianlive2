package com.seven.movie.common.utils;

import android.text.TextUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class NoticeUtils {
    public static boolean getTopNotice(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean isTopLoopNotice(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 1 && list.get(i).getEjectionMode() == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean currentTopShow(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 1 && list.get(i).getEjectionMode() == 2) {
                return !TimeUtils.isToday(SessionManager.getDefault().getTopLastTime());
            }
        }
        return false;
    }

    public static boolean isHaveCurrentTopShow(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 1 && list.get(i).getEjectionMode() == 2) {
                return true;
            }
        }
        return false;
    }

    public static boolean getNotice(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 2) {
                return true;
            }
        }
        return false;
    }

    public static boolean getTargetWay(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 2 && list.get(i).getTargetWay() == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean getTargetWay(SessionNotice sessionNotice) {
        return sessionNotice.getNoticeType() == 2 && sessionNotice.getTargetWay() == 1;
    }

    public static boolean isLoopNotice(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 2 && list.get(i).getEjectionMode() == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean currentShow(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 2 && list.get(i).getEjectionMode() == 2) {
                return !TimeUtils.isToday(SessionManager.getDefault().getPopLastTime());
            }
        }
        return false;
    }

    public static boolean isHaveCurrentPopShow(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 2 && list.get(i).getEjectionMode() == 2) {
                return true;
            }
        }
        return false;
    }

    public static List<SessionNotice> getPopList(List<SessionNotice> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 2) {
                if (list.get(i).getEjectionMode() == 2) {
                    if (!TimeUtils.isToday(SessionManager.getDefault().getPopLastTime())) {
                        arrayList.add(list.get(i));
                    }
                } else if (list.get(i).getEjectionMode() == 1) {
                    arrayList.add(list.get(i));
                }
            }
        }
        return arrayList;
    }

    public static boolean isTopShow(List<SessionNotice> list) {
        return getTopNotice(list) && (isTopLoopNotice(list) || currentTopShow(list));
    }

    public static boolean isShow(List<SessionNotice> list) {
        return getNotice(list) && (isLoopNotice(list) || currentShow(list));
    }

    public static String getUrl(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 2 && !TextUtils.isEmpty(list.get(i).getNoticeUrl())) {
                return list.get(i).getNoticeUrl();
            }
        }
        return "";
    }

    public static String getUrl(SessionNotice sessionNotice) {
        return (sessionNotice.getNoticeType() != 2 || TextUtils.isEmpty(sessionNotice.getNoticeUrl())) ? "" : sessionNotice.getNoticeUrl();
    }

    public static List<SessionNotice> getTopData(List<SessionNotice> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 1) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public static List<SessionNotice> getTopList(List<SessionNotice> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 1) {
                if (list.get(i).getEjectionMode() == 2) {
                    if (!TimeUtils.isToday(SessionManager.getDefault().getTopLastTime())) {
                        arrayList.add(list.get(i));
                    }
                } else if (list.get(i).getEjectionMode() == 1) {
                    arrayList.add(list.get(i));
                }
            }
        }
        return arrayList;
    }

    public static String getTopText(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 2 && !TextUtils.isEmpty(list.get(i).getFile())) {
                return list.get(i).getFile();
            }
        }
        return "";
    }

    public static List<SessionNotice> setCurrentTime(List<SessionNotice> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNoticeType() == 2) {
                list.get(i).setLastTime(System.currentTimeMillis());
            }
        }
        return list;
    }
}
