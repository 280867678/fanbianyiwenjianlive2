package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.model.Progress;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.VideoMidCoverVHDelegate;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class TagVideoListFragment extends AbsLazyFragment {

    /* renamed from: e */
    public String f1357e;

    /* renamed from: f */
    public String f1358f;

    /* renamed from: g */
    public RecyclerViewHelper f1359g;

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f1357e = arguments.getString(Progress.TAG, "");
            if (!TextUtils.isEmpty(this.f1357e)) {
                this.f1358f = arguments.getString("type", "newest");
                if (this.f1358f.equals("newest")) {
                    LogUtil.m9410a("BL_TAG_NEWEST_VIDEO_LIST_PAGE");
                } else if (this.f1358f.equals("hottest")) {
                    LogUtil.m9410a("BL_TAG_HOTTEST_VIDEO_LIST_PAGE");
                }
                this.f1359g = new C0779a(getContext(), view);
            }
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f1359g)) {
            this.f1359g.m9392C();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (ObjUtil.m9224a(this.f1359g)) {
            this.f1359g.m9390E();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.layout_abs_recyclerview_list;
    }

    /* renamed from: a */
    public static TagVideoListFragment m20300a(String str, String str2) {
        TagVideoListFragment tagVideoListFragment = new TagVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putString(Progress.TAG, str);
        bundle.putString("type", str2);
        tagVideoListFragment.setArguments(bundle);
        return tagVideoListFragment;
    }

    /* renamed from: com.blmvl.blvl.fragment.TagVideoListFragment$a */
    /* loaded from: classes.dex */
    public class C0779a extends RecyclerViewHelper {
        public C0779a(Context context, View view) {
            super(context, view);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List<VideoBean> mo9379a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return JSON.parseArray(str, VideoBean.class);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl<VideoBean> mo9376b(int i) {
            return new VideoMidCoverVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return "/api/mv/listOfTag";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: c */
        public int mo9374c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return TagVideoListFragment.this.f1358f;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public void mo9381a(HttpParams httpParams) {
            super.mo9381a(httpParams);
            httpParams.put(Progress.TAG, TagVideoListFragment.this.f1357e, new boolean[0]);
            httpParams.put("type", TagVideoListFragment.this.f1358f, new boolean[0]);
        }
    }
}
