package com.seven.movie.commonservice.utils;

import kotlin.Metadata;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/commonservice/utils/AdUtils;", "", "()V", "convertBootAdTargetType", "", "targetWay", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class AdUtils {
    public static final AdUtils INSTANCE = new AdUtils();

    public final int convertBootAdTargetType(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 20) {
            return 20;
        }
        if (i == 10) {
            return 10;
        }
        return (i == 22 || i == 21 || i == 25) ? i : i + 1;
    }

    private AdUtils() {
    }
}
