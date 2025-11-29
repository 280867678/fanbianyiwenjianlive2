package com.seven.movie.common.adapter.multi;

import com.common.use.util.ArrayUtils;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class MultiTypePosterHelper {
    private int currentMultiType = -1;
    private int groupCount = 0;
    private int previousType = 10000;
    private LinkedList<MultiTypePoster> multiTypePosters = new LinkedList<>();

    public static int convertPosterType(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return (i == 3 || i == 4) ? 4 : 7;
            }
        }
        return i2;
    }

    public static int getAvatarArrangement() {
        return 3;
    }

    public static int getFilmArrangement(int i) {
        if (i != 1) {
            return i != 2 ? 12 : 6;
        }
        return 4;
    }

    public void addGroupPoster(Object obj) {
        PosterInfo posterInfo;
        if (obj != null && (posterInfo = (PosterInfo) obj) != null) {
            int convertPosterType = convertPosterType(posterInfo.getCoverType());
            if (this.currentMultiType == -1) {
                this.currentMultiType = convertPosterType;
            }
            if (this.currentMultiType == convertPosterType) {
                this.groupCount++;
            } else {
                this.currentMultiType = convertPosterType;
                this.groupCount = 1;
            }
            createMultiTypePoster(3, obj, this.groupCount, 10, false);
        }
    }

    public void addGroupAvatar(Object obj, int i, boolean z) {
        PosterInfo posterInfo;
        if (obj != null && (posterInfo = (PosterInfo) obj) != null) {
            int convertPosterType = convertPosterType(posterInfo.getCoverType());
            if (this.currentMultiType == -1) {
                this.currentMultiType = convertPosterType;
            }
            if (this.currentMultiType == convertPosterType) {
                this.groupCount++;
            } else {
                this.currentMultiType = convertPosterType;
                this.groupCount = 1;
            }
            createMultiTypePoster(4, obj, this.groupCount, i, z);
        }
    }

    public void addAd(PBootADs pBootADs) {
        this.currentMultiType = 3;
        createMultiTypePoster(3, pBootADs, 1, 11, false);
    }

    public void addGroupAd(Object obj) {
        this.currentMultiType = 3;
        createMultiTypePoster(3, obj, 1, 12, false);
    }

    public void addFlowAd(Object obj) {
        this.currentMultiType = 3;
        createMultiTypePoster(3, obj, 1, 13, false);
    }

    public void addBannerAd(Object obj) {
        this.currentMultiType = 3;
        createMultiTypePoster(1, obj, 1, 1000, false);
    }

    public void addHeader(Object obj, int i) {
        this.currentMultiType = 3;
        createMultiTypePoster(2, obj, 1, i, false);
    }

    private void createMultiTypePoster(int i, Object obj, int i2, int i3, boolean z) {
        if (obj != null) {
            MultiTypePoster multiTypePoster = new MultiTypePoster();
            multiTypePoster.setPosterType(i);
            multiTypePoster.setData(obj);
            multiTypePoster.setExtraType(i3);
            multiTypePoster.setGroupCount(i2);
            multiTypePoster.setLastLine(z);
            this.multiTypePosters.add(multiTypePoster);
        }
    }

    public void addGroupLine(int i, int i2) {
        this.currentMultiType = 5;
        createMultiTypePoster(5, Integer.valueOf(i), 1, i2, false);
    }

    public void addMultiGroupLine(int i) {
        int i2 = 16;
        if (i != 0) {
            if (i != 1) {
                if (!(i == 3 || i == 4)) {
                    switch (i) {
                        case 13:
                            i2 = 24;
                            break;
                    }
                }
            } else {
                i2 = 8;
            }
        }
        addGroupLine(i2, i);
    }

    public void convertMultiType() {
        if (!ArrayUtils.isEmpty(this.multiTypePosters)) {
            int size = this.multiTypePosters.size();
            for (int i = 0; i < size; i++) {
                MultiTypePoster multiTypePoster = this.multiTypePosters.get(i);
                if (i == 0) {
                    multiTypePoster.setPreviousType(this.previousType);
                } else if (i == size - 1) {
                    multiTypePoster.setPreviousType(10001);
                } else {
                    multiTypePoster.setPreviousType(this.previousType);
                }
                this.previousType = multiTypePoster.getPosterType();
            }
        }
    }

    public List<MultiTypePoster> getMultiTypePosters() {
        return this.multiTypePosters;
    }

    public int getLastItemType() {
        LinkedList<MultiTypePoster> linkedList = this.multiTypePosters;
        if (linkedList == null || linkedList.size() == 0) {
            return 0;
        }
        MultiTypePoster last = this.multiTypePosters.getLast();
        int posterType = last.getPosterType();
        int extraType = last.getExtraType();
        if (extraType == 11) {
            return 11;
        }
        if (extraType != 12) {
            return posterType;
        }
        return 12;
    }

    public void clearData() {
        if (!ArrayUtils.isEmpty(this.multiTypePosters)) {
            this.previousType = this.multiTypePosters.get(this.multiTypePosters.size() - 1).getPosterType();
            this.multiTypePosters.clear();
        }
    }

    public void initLoader() {
        this.groupCount = 0;
        this.previousType = 10000;
        clearData();
    }
}
