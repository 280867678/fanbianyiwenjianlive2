package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.VideoCollectDetailActivity;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.fragment.PersonalVideoCollectListFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.lzy.okgo.model.HttpParams;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.PersonalVideoCollectListVHDelegate;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class PersonalVideoCollectListFragment extends AbsLazyListFragment<VideoCollectInfoBean> {

    /* renamed from: o */
    public String f1280o;

    /* renamed from: p */
    public int f1281p;

    /* renamed from: q */
    public int f1282q;

    /* renamed from: r */
    public String f1283r;

    /* renamed from: a */
    public static PersonalVideoCollectListFragment m20389a(int i, int i2) {
        PersonalVideoCollectListFragment personalVideoCollectListFragment = new PersonalVideoCollectListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_load_method", 1);
        bundle.putInt("key_type_collect", i);
        bundle.putInt("key_uid", i2);
        personalVideoCollectListFragment.setArguments(bundle);
        return personalVideoCollectListFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: I */
    public String mo20298I() {
        return this.f1280o;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: b */
    public VHDelegateImpl<VideoCollectInfoBean> mo20294b(int i) {
        return new PersonalVideoCollectListVHDelegate(this.f1281p);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: c */
    public void mo20292c(View view) {
        super.mo20292c(view);
        m20387d(view);
    }

    /* renamed from: d */
    public final void m20387d(View view) {
        this.f1121k.setOnItemClickListener(new BaseListViewAdapter.AbstractC0888a() { // from class: e.c.a.g.q
            @Override // com.comod.baselib.list.BaseListViewAdapter.AbstractC0888a
            /* renamed from: a */
            public final void mo9802a(View view2, Object obj, int i) {
                PersonalVideoCollectListFragment.this.m20388a(view2, (VideoCollectInfoBean) obj, i);
            }
        });
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: w */
    public String mo20289w() {
        return this.f1283r;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public void mo20310a(Bundle bundle) {
        super.mo20310a(bundle);
        this.f1281p = getArguments().getInt("key_type_collect");
        int i = this.f1281p;
        if (i == 1) {
            this.f1283r = "/api/usertopic/listOfTopic";
            this.f1280o = "get_video_collect_list";
            LogUtil.m9410a("BL_PERSONAL_VIDEO_COLLECT_LIST_PAGE");
        } else if (i == 2) {
            this.f1283r = "/api/usertopic/likeOfTopic";
            this.f1280o = "get_like_video_collect_list";
            LogUtil.m9410a("BL_PERSONAL_VIDEO_COLLECT_LIKE_LIST_PAGE");
        }
        this.f1282q = getArguments().getInt("key_uid");
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public List<VideoCollectInfoBean> mo20295a(String str) {
        List<VideoCollectInfoBean> arrayList = new ArrayList<>();
        try {
            if (!TextUtils.isEmpty(str)) {
                Object parse = JSON.parse(str);
                if (parse instanceof JSONObject) {
                    JSONObject parseObject = JSON.parseObject(str);
                    if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                        arrayList = JSON.parseArray(parseObject.getString(LitePalParser.NODE_LIST), VideoCollectInfoBean.class);
                    }
                } else if (parse instanceof JSONArray) {
                    arrayList = JSON.parseArray(str, VideoCollectInfoBean.class);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public void mo20309a(HttpParams httpParams) {
        super.mo20309a(httpParams);
        httpParams.put("uid", this.f1282q, new boolean[0]);
    }

    /* renamed from: a */
    public /* synthetic */ void m20388a(View view, VideoCollectInfoBean videoCollectInfoBean, int i) {
        if (videoCollectInfoBean != null) {
            try {
                VideoCollectDetailActivity.m20749a(getContext(), videoCollectInfoBean.getId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
