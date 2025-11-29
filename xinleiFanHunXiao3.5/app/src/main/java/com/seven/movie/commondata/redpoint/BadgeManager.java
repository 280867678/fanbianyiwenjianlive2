package com.seven.movie.commondata.redpoint;

import com.common.use.util.ArrayUtils;
import com.common.use.util.GsonUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class BadgeManager {
    private static final String BADGE_CACHE_KEY = "badge_cache_key";

    public void addGroup(int i, int i2, int i3) {
        if (selectBadgeByGroupId(i) != null) {
            Timber.tag("TTT").mo18i("has badge group", new Object[0]);
            return;
        }
        Badge badge = new Badge();
        badge.setGroupId(i);
        badge.setCategory(i2);
        badge.setDisplayMode(i3);
        addBadge(badge);
    }

    public void addCategory(int i) {
        Badge badge = new Badge();
        badge.setCategory(i);
        badge.setGroupId(-1);
        addBadge(badge);
    }

    public void addCategoryByCount(int i, int i2) {
        if (i2 != 0) {
            if (i2 > 100) {
                i2 = 100;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                addCategory(i);
            }
        }
    }

    public void removeCategoryByCount(int i, int i2) {
        List<Badge> badgeList = badgeList();
        Iterator<Badge> it2 = badgeList.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            Badge next = it2.next();
            if (next.getCategory() == i && next.getGroupId() == -1) {
                it2.remove();
                i3++;
                continue;
            }
            if (i3 == i2) {
                break;
            }
        }
        saveBadge(badgeList);
    }

    public void removeGroup(int i) {
        deleteGroup(i);
    }

    public Badge countByGroup(int i) {
        List<Badge> badgeList = badgeList();
        Badge selectBadgeByGroupId = selectBadgeByGroupId(badgeList, i);
        selectCountByGroup(badgeList, selectBadgeByGroupId, i);
        return selectBadgeByGroupId;
    }

    public void clearBadge() {
        SessionManager.getDefault().putApiCache(BADGE_CACHE_KEY, "");
    }

    private Badge selectBadgeByGroupId(List<Badge> list, int i) {
        Badge badge = new Badge();
        for (Badge badge2 : list) {
            if (badge2.getGroupId() == i) {
                return badge2;
            }
        }
        return badge;
    }

    private Badge selectBadgeByGroupId(int i) {
        for (Badge badge : badgeList()) {
            if (badge.getGroupId() == i) {
                return badge;
            }
        }
        return null;
    }

    public void selectCountByGroup(List<Badge> list, Badge badge, int i) {
        ArrayList<Badge> arrayList = new ArrayList();
        int i2 = 0;
        for (Badge badge2 : list) {
            if (badge2.getCategory() == i && badge2.getGroupId() != i) {
                if (badge2.getGroupId() != -1) {
                    arrayList.add(badge2);
                } else {
                    i2++;
                }
            }
        }
        badge.setCount(i2 + badge.getCount());
        for (Badge badge3 : arrayList) {
            selectCountByGroup(list, badge, badge3.getGroupId());
        }
    }

    private void addBadge(Badge badge) {
        if (badge != null) {
            List<Badge> badgeList = badgeList();
            badgeList.add(badge);
            saveBadge(badgeList);
        }
    }

    private void saveBadge(List<Badge> list) {
        SessionManager.getDefault().putApiCache(BADGE_CACHE_KEY, GsonUtils.toJson(list));
    }

    private List<Badge> badgeList() {
        String apiCache = SessionManager.getDefault().getApiCache(BADGE_CACHE_KEY);
        if (StringUtils.isEmpty(apiCache)) {
            return new ArrayList();
        }
        List<Badge> list = (List) GsonUtils.fromJson(apiCache, GsonUtils.getListType(Badge.class));
        return ArrayUtils.isEmpty(list) ? new ArrayList() : list;
    }

    private void deleteGroup(int i) {
        ArrayList<Badge> arrayList = new ArrayList();
        List<Badge> badgeList = badgeList();
        Iterator<Badge> it2 = badgeList.iterator();
        while (it2.hasNext()) {
            Badge next = it2.next();
            if (next.getCategory() == i && next.getGroupId() != i) {
                if (next.getGroupId() != -1) {
                    arrayList.add(next);
                }
                it2.remove();
            }
        }
        saveBadge(badgeList);
        for (Badge badge : arrayList) {
            deleteGroup(badge.getGroupId());
        }
    }
}
