package com.one.cucumber.utils;

import com.one.cucumber.entity.AttentionRecommendBean;
import com.one.cucumber.entity.TagBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.utils.ai */
/* loaded from: classes4.dex */
public class C10628ai {

    /* renamed from: a */
    private static volatile C10628ai f36119a;

    private C10628ai() {
    }

    /* renamed from: a */
    public static C10628ai m36611a() {
        if (f36119a == null) {
            synchronized (C10628ai.class) {
                if (f36119a == null) {
                    f36119a = new C10628ai();
                }
            }
        }
        return f36119a;
    }

    /* renamed from: b */
    public List<TagBean> m36608b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m36610a(1, "丝袜"));
        arrayList.add(m36610a(2, "器大活好"));
        arrayList.add(m36610a(3, "主播"));
        arrayList.add(m36610a(4, "SM"));
        return arrayList;
    }

    /* renamed from: a */
    private TagBean m36610a(int i, String str) {
        TagBean tagBean = new TagBean();
        tagBean.setId(i);
        tagBean.setName(str);
        return tagBean;
    }

    /* renamed from: c */
    public List<AttentionRecommendBean> m36607c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m36609a("", "", "リ美人妻！", 1000, 1));
        arrayList.add(m36609a("", "", "小美女", 500, 3));
        arrayList.add(m36609a("", "", "大美女", 429, 1));
        arrayList.add(m36609a("", "", "大美女", 429, 2));
        return arrayList;
    }

    /* renamed from: a */
    private AttentionRecommendBean m36609a(String str, String str2, String str3, int i, int i2) {
        AttentionRecommendBean attentionRecommendBean = new AttentionRecommendBean();
        attentionRecommendBean.setMyInviteCode(str);
        attentionRecommendBean.setIcon(str2);
        attentionRecommendBean.setName(str3);
        attentionRecommendBean.setWorksCnt(i);
        attentionRecommendBean.setType(i2);
        return attentionRecommendBean;
    }
}
