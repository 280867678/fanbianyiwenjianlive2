package com.wasai.apk.view.recycle;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.cjt2325.cameralibrary.p263c.ScreenUtils;
import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.open.SocialConstants;
import com.wasai.apk.R;
import com.wasai.apk.activity.CommonWebViewActivity;
import com.wasai.apk.activity.HelpCenterActivity;
import com.wasai.apk.activity.InviteEarnActivity;
import com.wasai.apk.activity.PhoneNaviActivity;
import com.wasai.apk.activity.RankActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.bean.BannerBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6042e;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.view.banner.BannerIndicator;
import com.wasai.apk.view.banner.BannerLayoutManager;
import com.wasai.apk.view.banner.BannerPager;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.wasai.apk.view.recycle.b */
/* loaded from: classes2.dex */
public class BannerHolder {

    /* renamed from: a */
    C6132a f23425a;

    /* renamed from: b */
    private BannerPager f23426b;

    /* renamed from: c */
    private List<BannerBean> f23427c;

    /* renamed from: d */
    private BannerIndicator f23428d;

    public BannerHolder(BannerPager bannerPager, BannerIndicator bannerIndicator) {
        this.f23426b = bannerPager;
        this.f23428d = bannerIndicator;
    }

    /* renamed from: a */
    public final void m3495a(Activity activity) {
        if (this.f23427c != null) {
            this.f23426b.setAutoRun(true);
        } else {
            m3491b(activity);
        }
    }

    /* renamed from: a */
    public final void m3496a() {
        this.f23426b.setAutoRun(false);
    }

    /* renamed from: b */
    public void m3491b(final Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
            OkHttpUtils.m387e().m380a(ChatApi.f21828ax).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<BannerBean>>() { // from class: com.wasai.apk.view.recycle.b.1
                /* renamed from: a */
                public void onResponse(BaseListResponse<BannerBean> baseListResponse, int i) {
                    if (!activity.isFinishing() && baseListResponse != null) {
                        try {
                            if (baseListResponse.m_istatus == 1 && baseListResponse.m_object != null && baseListResponse.m_object.size() > 0) {
                                BannerHolder.this.m3492a(baseListResponse.m_object);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3492a(List<BannerBean> list) {
        List<BannerBean> list2 = this.f23427c;
        if (list2 == null) {
            this.f23427c = list;
            this.f23425a = new C6132a(this.f23426b.getContext());
            this.f23425a.m3485a(this.f23427c);
            BannerPager bannerPager = this.f23426b;
            bannerPager.setLayoutManager(new BannerLayoutManager(bannerPager.getContext()));
            this.f23426b.setBannerAdapter(this.f23425a);
            this.f23426b.setAutoRun(true);
            BannerIndicator bannerIndicator = this.f23428d;
            if (bannerIndicator != null) {
                bannerIndicator.setIndicatorCount(this.f23425a.mo3488a());
                this.f23426b.m3619a(new BannerPager.AbstractC6112c() { // from class: com.wasai.apk.view.recycle.b.2
                    @Override // com.wasai.apk.view.banner.BannerPager.AbstractC6112c
                    /* renamed from: a */
                    public void mo3489a(int i) {
                        try {
                            BannerHolder.this.f23428d.setCurrentIndicator(i);
                        } catch (Exception unused) {
                        }
                    }
                });
                return;
            }
            return;
        }
        list2.clear();
        this.f23427c.addAll(list);
        this.f23425a.m3485a(this.f23427c);
        this.f23428d.setIndicatorCount(this.f23425a.mo3488a());
        this.f23426b.m3620a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BannerHolder.java */
    /* renamed from: com.wasai.apk.view.recycle.b$a */
    /* loaded from: classes2.dex */
    public static class C6132a extends BannerPager.AbstractC6110a<BannerPager.C6111b> {

        /* renamed from: a */
        List<BannerBean> f23432a;

        /* renamed from: b */
        Context f23433b;

        /* renamed from: c */
        int f23434c;

        /* renamed from: d */
        int f23435d;

        /* renamed from: e */
        BannerBean f23436e;

        private C6132a(Context context) {
            this.f23432a = new ArrayList();
            this.f23433b = context;
            this.f23434c = ScreenUtils.m10269b(context) - (((int) context.getResources().getDimension(R.dimen.item_space)) * 2);
            this.f23435d = C6042e.m3875a(context, 130.0f);
        }

        /* renamed from: a */
        public void m3485a(List<BannerBean> list) {
            this.f23432a.clear();
            if (list != null && !list.isEmpty()) {
                this.f23432a.addAll(list);
            }
        }

        @Override // com.wasai.apk.view.banner.BannerPager.AbstractC6110a
        /* renamed from: a */
        public int mo3488a() {
            return this.f23432a.size();
        }

        @Override // com.wasai.apk.view.banner.BannerPager.AbstractC6110a
        /* renamed from: a */
        public BannerPager.C6111b mo3487a(ViewGroup viewGroup, int i) {
            UrlImageView gVar = new UrlImageView(viewGroup.getContext());
            gVar.setLayoutParams(new RecyclerView.C0663j(-1, -1));
            BannerPager.C6111b bVar = new BannerPager.C6111b(gVar);
            bVar.setIsRecyclable(false);
            gVar.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.view.recycle.b.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UrlImageView gVar2 = (UrlImageView) view;
                    if (gVar2.f23446a != null) {
                        String str = gVar2.f23446a;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        if (str.contains("http")) {
                            Intent intent = new Intent(C6132a.this.f23433b, CommonWebViewActivity.class);
                            intent.putExtra("title", "哇塞");
                            intent.putExtra(SocialConstants.PARAM_URL, str);
                            C6132a.this.f23433b.startActivity(intent);
                        } else if (str.contains("InviteEarn")) {
                            C6132a.this.f23433b.startActivity(new Intent(C6132a.this.f23433b, InviteEarnActivity.class));
                        } else if (str.contains("PhoneNavi")) {
                            C6132a.this.f23433b.startActivity(new Intent(C6132a.this.f23433b, PhoneNaviActivity.class));
                        } else if (str.contains("HelpCenter")) {
                            C6132a.this.f23433b.startActivity(new Intent(C6132a.this.f23433b, HelpCenterActivity.class));
                        } else if (str.contains("Rank")) {
                            C6132a.this.f23433b.startActivity(new Intent(C6132a.this.f23433b, RankActivity.class));
                        } else if (str.startsWith("toAct:")) {
                            try {
                                String[] split = str.replace("toAct:", "").split(":");
                                Intent intent2 = new Intent(C6132a.this.f23433b, Class.forName(split[0]));
                                if (split.length > 1) {
                                    try {
                                        for (String str2 : split[1].split(",")) {
                                            try {
                                                String[] split2 = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
                                                if ("i".equals(split2[1])) {
                                                    intent2.putExtra(split2[0], Integer.parseInt(split2[2]));
                                                } else if ("l".equals(split2[1])) {
                                                    intent2.putExtra(split2[0], Long.parseLong(split2[2]));
                                                } else if ("f".equals(split2[1])) {
                                                    intent2.putExtra(split2[0], Float.parseFloat(split2[2]));
                                                } else if ("d".equals(split2[1])) {
                                                    intent2.putExtra(split2[0], Double.parseDouble(split2[2]));
                                                } else if (HmsInstanceIdEx.f15351a.equals(split2[1])) {
                                                    intent2.putExtra(split2[0], "true".equals(split2[2]));
                                                } else {
                                                    intent2.putExtra(split2[0], split2[2]);
                                                }
                                            } catch (Exception unused) {
                                            }
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                                C6132a.this.f23433b.startActivity(intent2);
                            } catch (ClassNotFoundException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                }
            });
            return bVar;
        }

        @Override // com.wasai.apk.view.banner.BannerPager.AbstractC6110a
        /* renamed from: a */
        public void mo3486a(BannerPager.C6111b bVar, int i) {
            this.f23436e = this.f23432a.get(i);
            ((UrlImageView) bVar.itemView).f23446a = this.f23436e.t_link_url;
            Glide.m11470b(this.f23433b).m11132a(this.f23436e.t_img_url).m11167a((ImageView) bVar.itemView);
            ImageLoadHelper.m4394a(this.f23433b, this.f23436e.t_img_url, (ImageView) bVar.itemView, 6, this.f23434c, this.f23435d);
        }
    }
}
