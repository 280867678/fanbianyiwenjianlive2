package com.blmvl.blvl.fragment;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.PostVideoActivity;
import com.blmvl.blvl.activity.SearchActivity;
import com.blmvl.blvl.bean.BannerDataBean;
import com.blmvl.blvl.bean.FeaturedVideoBean;
import com.blmvl.blvl.bean.MainHotVideoCollectBean;
import com.blmvl.blvl.bean.MainVideoFeaturedBodyBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoRankBean;
import com.blmvl.blvl.bean.VideoRankItemBean;
import com.blmvl.blvl.fragment.MainVideoFeaturedFragment;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p107e.HotCollectVHDelegate;
import p067e.p103c.p104a.p107e.MainFeaturedVideoBodyVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBannerVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBodyTitleVHDelegate;
import p067e.p103c.p104a.p107e.VideoTopRankVHDelegate;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class MainVideoFeaturedFragment extends AbsLazyFragment {

    /* renamed from: e */
    public LinearLayout f1226e;

    /* renamed from: f */
    public LinearLayout f1227f;

    /* renamed from: g */
    public RecyclerViewHelper f1228g;

    /* renamed from: com.blmvl.blvl.fragment.MainVideoFeaturedFragment$a */
    /* loaded from: classes.dex */
    public class C0762a extends RecyclerViewHelper {
        public C0762a(Context context, View view) {
            super(context, view);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List mo9379a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                MainVideoFeaturedFragment.this.m20402b(str, arrayList);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return arrayList;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl mo9376b(int i) {
            if (i == 1) {
                return new MainVideoBannerVHDelegate();
            }
            if (i == 2) {
                return new VideoTopRankVHDelegate();
            }
            if (i == 3) {
                return new MainVideoBodyTitleVHDelegate();
            }
            if (i == 4 || i == 5 || i == 6) {
                return new MainFeaturedVideoBodyVHDelegate();
            }
            if (i == 7) {
                return new HotCollectVHDelegate();
            }
            return new MainFeaturedVideoBodyVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return "/api/mvnew/home";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: c */
        public int mo9374c() {
            return 0;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return "getFeaturedVideo";
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: v */
        public boolean mo9351v() {
            return false;
        }
    }

    public static MainVideoFeaturedFragment newInstance() {
        return new MainVideoFeaturedFragment();
    }

    /* renamed from: b */
    public final void m20403b(View view) {
        this.f1228g = new C0762a(getContext(), view);
    }

    /* renamed from: c */
    public /* synthetic */ void m20401c(View view) {
        PostVideoActivity.m20990a(getContext());
    }

    /* renamed from: d */
    public /* synthetic */ void m20400d(View view) {
        SearchActivity.m20900a(getContext());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        this.f1226e = (LinearLayout) view.findViewById(R.id.layout_search);
        this.f1227f = (LinearLayout) view.findViewById(R.id.layout_post);
        this.f1227f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MainVideoFeaturedFragment.this.m20401c(view2);
            }
        });
        this.f1226e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MainVideoFeaturedFragment.this.m20400d(view2);
            }
        });
        m20403b(view);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f1228g)) {
            this.f1228g.m9392C();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (ObjUtil.m9224a(this.f1228g)) {
            this.f1228g.m9390E();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_main_video;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0112, code lost:
        if (r9 == 1) goto L_0x0131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0114, code lost:
        if (r9 == 2) goto L_0x0117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0117, code lost:
        r8 = new com.blmvl.blvl.bean.FeaturedVideoBean();
        r8.setViewRenderType(5);
        r8.setItemList(r7.getItem().toJavaList(com.blmvl.blvl.bean.VideoBean.class));
        r14.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0131, code lost:
        r8 = new com.blmvl.blvl.bean.FeaturedVideoBean();
        r8.setViewRenderType(6);
        r8.setItemList(r7.getItem().toJavaList(com.blmvl.blvl.bean.VideoBean.class));
        r14.add(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8 A[Catch: Exception -> 0x0170, TryCatch #0 {Exception -> 0x0170, blocks: (B:3:0x0008, B:5:0x0013, B:7:0x001d, B:8:0x0031, B:10:0x0038, B:12:0x0042, B:13:0x0056, B:15:0x005e, B:17:0x0068, B:19:0x00a2, B:21:0x00a8, B:22:0x00b2, B:24:0x00b8, B:26:0x00d0, B:28:0x00da, B:35:0x00f3, B:38:0x00fd, B:41:0x0107, B:48:0x0117, B:49:0x0131, B:50:0x014b, B:52:0x0166), top: B:57:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m20402b(String str, List list) {
        MainVideoFeaturedBodyBean mainVideoFeaturedBodyBean;
        try {
            JSONObject parseObject = JSON.parseObject(str);
            if (parseObject.containsKey("banner")) {
                String string = parseObject.getString("banner");
                if (!TextUtils.isEmpty(string)) {
                    BannerDataBean bannerDataBean = new BannerDataBean();
                    bannerDataBean.setViewRenderType(1);
                    bannerDataBean.setAdBannerBeans(JSON.parseArray(string, AdBannerBean.class));
                    list.add(bannerDataBean);
                }
            }
            if (parseObject.containsKey("ranking")) {
                String string2 = parseObject.getString("ranking");
                if (!TextUtils.isEmpty(string2)) {
                    VideoRankBean videoRankBean = new VideoRankBean();
                    videoRankBean.setViewRenderType(2);
                    videoRankBean.setItemBeans(JSON.parseArray(string2, VideoRankItemBean.class));
                    list.add(videoRankBean);
                }
            }
            MainHotVideoCollectBean mainHotVideoCollectBean = null;
            if (parseObject.containsKey("hot_topic")) {
                String string3 = parseObject.getString("hot_topic");
                if (!TextUtils.isEmpty(string3)) {
                    mainHotVideoCollectBean = (MainHotVideoCollectBean) JSON.parseObject(string3, MainHotVideoCollectBean.class);
                    mainHotVideoCollectBean.setViewRenderType(7);
                    mainVideoFeaturedBodyBean = new MainVideoFeaturedBodyBean();
                    mainVideoFeaturedBodyBean.setSubName(mainHotVideoCollectBean.getSubName());
                    mainVideoFeaturedBodyBean.setName(mainHotVideoCollectBean.getName());
                    mainVideoFeaturedBodyBean.setIcon(mainHotVideoCollectBean.getIcon());
                    mainVideoFeaturedBodyBean.setType(mainHotVideoCollectBean.getType());
                    mainVideoFeaturedBodyBean.setDesc(mainHotVideoCollectBean.getDesc());
                    mainVideoFeaturedBodyBean.setViewRenderType(3);
                    if (!parseObject.containsKey("body")) {
                        JSONArray parseArray = JSON.parseArray(parseObject.getString("body"));
                        for (int i = 0; i < parseArray.size(); i++) {
                            MainVideoFeaturedBodyBean mainVideoFeaturedBodyBean2 = (MainVideoFeaturedBodyBean) parseArray.getJSONObject(i).toJavaObject((Class<Object>) MainVideoFeaturedBodyBean.class);
                            mainVideoFeaturedBodyBean2.setViewRenderType(3);
                            list.add(mainVideoFeaturedBodyBean2);
                            if (mainVideoFeaturedBodyBean2.getItem() != null && !mainVideoFeaturedBodyBean2.getItem().isEmpty()) {
                                String type = mainVideoFeaturedBodyBean2.getType();
                                char c = 65535;
                                int hashCode = type.hashCode();
                                if (hashCode != -1077891227) {
                                    if (hashCode != -376920941) {
                                        if (hashCode == 1844880608 && type.equals("dou_mai")) {
                                            c = 1;
                                        }
                                    } else if (type.equals("dou_xi_huan")) {
                                        c = 2;
                                    }
                                } else if (type.equals("mei_ri")) {
                                    c = 0;
                                }
                                FeaturedVideoBean featuredVideoBean = new FeaturedVideoBean();
                                featuredVideoBean.setViewRenderType(4);
                                featuredVideoBean.setItemList(mainVideoFeaturedBodyBean2.getItem().toJavaList(VideoBean.class));
                                list.add(featuredVideoBean);
                                if (mainVideoFeaturedBodyBean != null) {
                                    list.add(mainVideoFeaturedBodyBean);
                                    list.add(mainHotVideoCollectBean);
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
            }
            mainVideoFeaturedBodyBean = null;
            if (!parseObject.containsKey("body")) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
