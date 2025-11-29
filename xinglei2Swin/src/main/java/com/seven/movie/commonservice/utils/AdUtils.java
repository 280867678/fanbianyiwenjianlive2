package com.seven.movie.commonservice.utils;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/commonservice/utils/AdUtils;", "", "()V", "convertBootAdTargetType", "", "targetWay", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class AdUtils {
    public static final AdUtils INSTANCE = new AdUtils();

    public final int convertBootAdTargetType(int i) {
        return i == 0 ? 2 : i == 1 ? 1 : i == 20 ? 20 : i == 10 ? 10 : (i == 22 || i == 21) ? i : i == 25 ? i : i + 1;
    }

    private AdUtils() {
    }
}
