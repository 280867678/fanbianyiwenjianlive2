package com.seven.movie.commonres.utils;

import com.seven.movie.commonservice.content.bean.PVideoPage;
import java.util.ArrayList;
import java.util.List;

public class MovieDataHelper {
    private static MovieDataHelper movieDataHelper;

    public static MovieDataHelper getInstance() {
        MovieDataHelper movieDataHelper = movieDataHelper;
        if (movieDataHelper != null) {
            return movieDataHelper;
        }
        movieDataHelper = new MovieDataHelper();
        movieDataHelper = movieDataHelper;
        return movieDataHelper;
    }

    public List<PVideoPage> getMovieDatas(List<PVideoPage> list) {
        List<PVideoPage> arrayList = new ArrayList();
        if (list != null) {
            if (list.size() != 0) {
                for (int i = 0; i < list.size(); i++) {
                    if (((PVideoPage) list.get(i)).getId() != -1) {
                        arrayList.add(list.get(i));
                    }
                }
                return arrayList;
            }
        }
        return new ArrayList();
    }
}
