package com.seven.movie.commonres.utils;

import com.seven.movie.commonservice.content.bean.PVideoPage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class MovieDataHelper {
    private static MovieDataHelper movieDataHelper;

    public static MovieDataHelper getInstance() {
        MovieDataHelper movieDataHelper2 = movieDataHelper;
        if (movieDataHelper2 != null) {
            return movieDataHelper2;
        }
        MovieDataHelper movieDataHelper3 = new MovieDataHelper();
        movieDataHelper = movieDataHelper3;
        return movieDataHelper3;
    }

    public List<PVideoPage> getMovieDatas(List<PVideoPage> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null || list.size() == 0) {
            return new ArrayList();
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() != -1) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }
}
