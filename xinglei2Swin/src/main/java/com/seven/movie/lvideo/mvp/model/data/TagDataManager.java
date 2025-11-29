package com.seven.movie.lvideo.mvp.model.data;

import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import java.util.ArrayList;
import java.util.List;

public class TagDataManager {
    public static List<TagBean> getTagData(List<SearchTypep> list) {
        if (list != null) {
            if (list.size() != 0) {
                List<TagBean> arrayList = new ArrayList();
                for (int i = 0; i < list.size(); i++) {
                    TagBean tagBean = new TagBean();
                    tagBean.setName(((SearchTypep) list.get(i)).getName());
                    tagBean.setId(((SearchTypep) list.get(i)).getId());
                    arrayList.add(tagBean);
                }
                return arrayList;
            }
        }
        return new ArrayList();
    }

    public static List<TagBean> getFifteenBefore(List<TagBean> list) {
        if (list.size() <= 15) {
            return list;
        }
        List<TagBean> arrayList = new ArrayList();
        for (int i = 0; i < 15; i++) {
            arrayList.add(list.get(i));
        }
        return arrayList;
    }

    public static List<TagBean> getFifteenAfter(List<TagBean> list) {
        int i = 15;
        if (list.size() <= 15) {
            return new ArrayList();
        }
        List<TagBean> arrayList = new ArrayList();
        while (i < list.size()) {
            arrayList.add(list.get(i));
            i++;
        }
        return arrayList;
    }
}
