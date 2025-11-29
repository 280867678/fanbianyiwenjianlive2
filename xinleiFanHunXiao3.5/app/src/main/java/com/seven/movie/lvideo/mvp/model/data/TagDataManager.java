package com.seven.movie.lvideo.mvp.model.data;

import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class TagDataManager {
    public static List<TagBean> getTagData(List<SearchTypep> list) {
        if (list == null || list.size() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TagBean tagBean = new TagBean();
            tagBean.setName(list.get(i).getName());
            tagBean.setId(list.get(i).getId());
            arrayList.add(tagBean);
        }
        return arrayList;
    }

    public static List<TagBean> getFifteenBefore(List<TagBean> list) {
        if (list.size() <= 15) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 15; i++) {
            arrayList.add(list.get(i));
        }
        return arrayList;
    }

    public static List<TagBean> getFifteenAfter(List<TagBean> list) {
        if (list.size() <= 15) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 15; i < list.size(); i++) {
            arrayList.add(list.get(i));
        }
        return arrayList;
    }
}
