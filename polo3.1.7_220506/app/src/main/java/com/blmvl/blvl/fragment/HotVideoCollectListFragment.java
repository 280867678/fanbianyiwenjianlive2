package com.blmvl.blvl.fragment;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.HotVideoCollectListVHDelegate;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshHeader;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class HotVideoCollectListFragment extends AbsLazyFragment {

    /* renamed from: e */
    public RecyclerViewHelper f1198e;

    /* renamed from: com.blmvl.blvl.fragment.HotVideoCollectListFragment$a */
    /* loaded from: classes.dex */
    public class C0758a extends RecyclerViewHelper {
        public C0758a(Context context, View view) {
            super(context, view);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List mo9379a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                if (TextUtils.isEmpty(str)) {
                    return arrayList;
                }
                String string = JSON.parseObject(str).getString(LitePalParser.NODE_LIST);
                return !TextUtils.isEmpty(string) ? JSON.parseArray(string, VideoCollectInfoBean.class) : arrayList;
            } catch (Exception e) {
                e.printStackTrace();
                return arrayList;
            }
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl<VideoCollectInfoBean> mo9376b(int i) {
            return new HotVideoCollectListVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return "/api/usertopic/popular";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: c */
        public int mo9374c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: o */
        public RefreshHeader mo9358o() {
            return SmartRefreshLayoutUtil.m9580a(HotVideoCollectListFragment.this.getContext(), R.mipmap.icon_down_arrow_white, R.color.white, R.color.transparent);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return "get_hot_video_collect_list";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: v */
        public boolean mo9351v() {
            return false;
        }
    }

    public static HotVideoCollectListFragment newInstance() {
        return new HotVideoCollectListFragment();
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        this.f1198e = new C0758a(getContext(), view);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f1198e)) {
            this.f1198e.m9392C();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (ObjUtil.m9224a(this.f1198e)) {
            this.f1198e.m9390E();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.layout_abs_recyclerview_list;
    }
}
