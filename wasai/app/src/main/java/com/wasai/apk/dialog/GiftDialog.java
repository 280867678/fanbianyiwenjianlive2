package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.tencent.openqq.protocol.imsdk.im_common;
import com.wasai.apk.R;
import com.wasai.apk.activity.ChargeActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.BalanceBean;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.bean.GoldBean;
import com.wasai.apk.fragment.ActorInfoIntorductionFragment;
import com.wasai.apk.p426a.GiftViewPagerRecyclerAdapter;
import com.wasai.apk.p426a.GoldGridRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.recycle.AbstractC6135e;
import com.wasai.apk.view.recycle.ViewPagerLayoutManager;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* renamed from: com.wasai.apk.dialog.g */
/* loaded from: classes2.dex */
public class GiftDialog extends Dialog {

    /* renamed from: a */
    TextView f22212a;

    /* renamed from: b */
    ActorInfoIntorductionFragment f22213b;

    /* renamed from: c */
    private List<GiftBean> f22214c;

    /* renamed from: d */
    private Activity f22215d;

    /* renamed from: e */
    private int f22216e;

    /* renamed from: f */
    private int f22217f;

    /* renamed from: g */
    private View f22218g;

    public GiftDialog(Activity activity, int i) {
        super(activity, R.style.DialogStyle);
        this.f22215d = activity;
        this.f22216e = i;
    }

    public GiftDialog(Activity activity, int i, ActorInfoIntorductionFragment actorInfoIntorductionFragment) {
        super(activity, R.style.DialogStyle);
        this.f22215d = activity;
        this.f22216e = i;
        this.f22213b = actorInfoIntorductionFragment;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f22218g = LayoutInflater.from(getContext()).inflate(R.layout.dialog_gift_layout, (ViewGroup) null);
        setContentView(this.f22218g);
        setCanceledOnTouchOutside(true);
        getWindow().setGravity(80);
        getWindow().getAttributes().width = -1;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().getDecorView().setPadding(0, 0, 0, 0);
        m4243b();
    }

    /* renamed from: a */
    private String m4253a() {
        return AppManager.m4489h().m4491f().t_id + "";
    }

    /* renamed from: b */
    private void m4243b() {
        if (this.f22214c != null) {
            m4251a(this.f22218g, this);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m4253a());
        OkHttpUtils.m387e().m380a(ChatApi.f21808ad).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<GiftBean>>() { // from class: com.wasai.apk.dialog.g.1
            /* renamed from: a */
            public void onResponse(BaseListResponse<GiftBean> baseListResponse, int i) {
                if (GiftDialog.this.isShowing()) {
                    if (baseListResponse == null || baseListResponse.m_istatus != 1) {
                        GiftDialog.this.m4238d();
                        return;
                    }
                    List<GiftBean> list = baseListResponse.m_object;
                    if (list == null || list.size() <= 0) {
                        GiftDialog.this.m4238d();
                        return;
                    }
                    GiftDialog.this.f22214c = list;
                    GiftDialog gVar = GiftDialog.this;
                    gVar.m4251a(gVar.f22218g, GiftDialog.this);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4251a(View view, final Dialog dialog) {
        final RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.gift_rv);
        final RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.red_rv);
        final LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.indicator_ll);
        final TextView textView = (TextView) view.findViewById(R.id.gift_tv);
        final TextView textView2 = (TextView) view.findViewById(R.id.red_tv);
        TextView textView3 = (TextView) view.findViewById(R.id.charge_tv);
        this.f22212a = (TextView) view.findViewById(R.id.reward_tv);
        textView.setSelected(true);
        int i = 0;
        textView2.setSelected(false);
        recyclerView.setVisibility(0);
        recyclerView2.setVisibility(8);
        linearLayout.setVisibility(0);
        m4250a((TextView) view.findViewById(R.id.gold_tv));
        ArrayList arrayList = new ArrayList();
        List<GiftBean> list = this.f22214c;
        if (list != null && list.size() > 0) {
            int size = this.f22214c.size() / 8;
            int size2 = this.f22214c.size() % 8;
            if (size > 0) {
                for (int i2 = 1; i2 <= size; i2++) {
                    int i3 = i2 - 1;
                    arrayList.add(i3, this.f22214c.subList(i3 * 8, i2 * 8));
                }
                if (size2 != 0) {
                    List<GiftBean> list2 = this.f22214c;
                    arrayList.add(size, list2.subList(size * 8, list2.size()));
                    i = 0;
                } else {
                    i = 0;
                }
            } else {
                i = 0;
                arrayList.add(0, this.f22214c);
            }
        }
        final ArrayList arrayList2 = new ArrayList();
        ViewPagerLayoutManager viewPagerLayoutManager = new ViewPagerLayoutManager(getContext(), i);
        recyclerView.setLayoutManager(viewPagerLayoutManager);
        final GiftViewPagerRecyclerAdapter sVar = new GiftViewPagerRecyclerAdapter(getContext());
        recyclerView.setAdapter(sVar);
        if (arrayList.size() > 0) {
            sVar.m4825a(arrayList);
            while (i < arrayList.size()) {
                ImageView imageView = new ImageView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DevicesUtil.m3873a(getContext(), 6.0f), DevicesUtil.m3873a(getContext(), 6.0f));
                layoutParams.leftMargin = 10;
                imageView.setLayoutParams(layoutParams);
                if (i == 0) {
                    imageView.setImageResource(R.drawable.shape_gift_indicator_white_back);
                } else {
                    imageView.setImageResource(R.drawable.shape_gift_indicator_gray_back);
                }
                arrayList2.add(imageView);
                linearLayout.addView(imageView);
                i++;
                arrayList = arrayList;
            }
        }
        viewPagerLayoutManager.m3511a(new AbstractC6135e() { // from class: com.wasai.apk.dialog.g.3
            @Override // com.wasai.apk.view.recycle.AbstractC6135e
            /* renamed from: a */
            public void mo3474a() {
            }

            @Override // com.wasai.apk.view.recycle.AbstractC6135e
            /* renamed from: a */
            public void mo3472a(View view2) {
            }

            @Override // com.wasai.apk.view.recycle.AbstractC6135e
            /* renamed from: a */
            public void mo3473a(int i4, boolean z) {
                if (arrayList2.size() > 0) {
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (i5 == i4) {
                            ((ImageView) arrayList2.get(i5)).setImageResource(R.drawable.shape_gift_indicator_white_back);
                        } else {
                            ((ImageView) arrayList2.get(i5)).setImageResource(R.drawable.shape_gift_indicator_gray_back);
                        }
                    }
                }
            }
        });
        recyclerView2.setLayoutManager(new GridLayoutManager(this.f22215d, 3));
        final GoldGridRecyclerAdapter tVar = new GoldGridRecyclerAdapter(this.f22215d);
        recyclerView2.setAdapter(tVar);
        tVar.m4821a(m4240c());
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.g.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!textView.isSelected()) {
                    textView.setSelected(true);
                    textView2.setSelected(false);
                    recyclerView.setVisibility(0);
                    recyclerView2.setVisibility(8);
                    linearLayout.setVisibility(0);
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.g.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!textView2.isSelected()) {
                    textView2.setSelected(true);
                    textView.setSelected(false);
                    recyclerView2.setVisibility(0);
                    recyclerView.setVisibility(8);
                    linearLayout.setVisibility(4);
                }
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.g.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                GiftDialog.this.f22215d.startActivity(new Intent(GiftDialog.this.f22215d, ChargeActivity.class));
                dialog.dismiss();
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.dialog.g.7
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (GiftDialog.this.f22214c != null && GiftDialog.this.f22214c.size() > 0) {
                    for (GiftBean giftBean : GiftDialog.this.f22214c) {
                        giftBean.isSelected = false;
                    }
                }
            }
        });
        this.f22212a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.g.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (textView.isSelected()) {
                    GiftBean a = sVar.m4827a();
                    if (a == null) {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.please_select_gift);
                    } else if (a.t_gift_gold > GiftDialog.this.f22217f) {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.gold_not_enough);
                    } else {
                        GiftDialog.this.m4249a(a);
                    }
                } else {
                    GoldBean a2 = tVar.m4823a();
                    if (a2 == null) {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.please_select_gold);
                    } else if (a2.goldNumber > GiftDialog.this.f22217f) {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.gold_not_enough);
                    } else {
                        GiftDialog.this.m4252a(a2.goldNumber);
                    }
                }
            }
        });
    }

    /* renamed from: c */
    private List<GoldBean> m4240c() {
        ArrayList arrayList = new ArrayList();
        GoldBean goldBean = new GoldBean();
        goldBean.resourceId = R.drawable.reward_gold_one;
        goldBean.goldNumber = 99;
        GoldBean goldBean2 = new GoldBean();
        goldBean2.resourceId = R.drawable.reward_gold_two;
        goldBean2.goldNumber = 188;
        GoldBean goldBean3 = new GoldBean();
        goldBean3.resourceId = R.drawable.reward_gold_three;
        goldBean3.goldNumber = im_common.BU_FRIEND;
        GoldBean goldBean4 = new GoldBean();
        goldBean4.resourceId = R.drawable.reward_gold_four;
        goldBean4.goldNumber = GLMapStaticValue.MAPRENDER_CAN_STOP_AND_FULLSCREEN_RENDEROVER;
        GoldBean goldBean5 = new GoldBean();
        goldBean5.resourceId = R.drawable.reward_gold_five;
        goldBean5.goldNumber = 1314;
        GoldBean goldBean6 = new GoldBean();
        goldBean6.resourceId = R.drawable.reward_gold_six;
        goldBean6.goldNumber = 8888;
        arrayList.add(0, goldBean);
        arrayList.add(1, goldBean2);
        arrayList.add(2, goldBean3);
        arrayList.add(3, goldBean4);
        arrayList.add(4, goldBean5);
        arrayList.add(5, goldBean6);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4249a(final GiftBean giftBean) {
        this.f22212a.setVisibility(8);
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m4253a());
        hashMap.put("coverConsumeUserId", String.valueOf(this.f22216e));
        hashMap.put("giftId", String.valueOf(giftBean.t_gift_id));
        hashMap.put("giftNum", "1");
        OkHttpUtils.m387e().m380a(ChatApi.f21809ae).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.dialog.g.9
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (GiftDialog.this.isShowing()) {
                    GiftDialog.this.f22212a.setVisibility(0);
                    if (baseResponse == null) {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.pay_fail);
                    } else if (baseResponse.m_istatus == 1) {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.reward_success);
                        GiftDialog.this.dismiss();
                        GiftDialog.this.mo3952a(giftBean, 0);
                    } else if (baseResponse.m_istatus == -1) {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.gold_not_enough);
                    } else {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.pay_fail);
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                if (GiftDialog.this.isShowing()) {
                    GiftDialog.this.f22212a.setVisibility(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4252a(final int i) {
        this.f22212a.setVisibility(8);
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m4253a());
        hashMap.put("coverConsumeUserId", String.valueOf(this.f22216e));
        hashMap.put("gold", String.valueOf(i));
        OkHttpUtils.m387e().m380a(ChatApi.f21807ac).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.dialog.g.10
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (GiftDialog.this.isShowing()) {
                    if (baseResponse == null) {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.pay_fail);
                    } else if (baseResponse.m_istatus == 1) {
                        GiftDialog.this.mo3952a((GiftBean) null, i);
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.reward_success);
                        GiftDialog.this.dismiss();
                    } else if (baseResponse.m_istatus == -1) {
                        ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.gold_not_enough);
                    } else {
                        GiftDialog.this.m4238d();
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                if (GiftDialog.this.isShowing()) {
                    super.onError(eVar, exc, i2);
                    ToastUtil.m3822a(GiftDialog.this.f22215d, (int) R.string.pay_fail);
                    GiftDialog.this.f22212a.setVisibility(0);
                }
            }
        });
    }

    /* renamed from: a */
    public void mo3952a(GiftBean giftBean, int i) {
        this.f22213b.getIntimateGift();
    }

    /* renamed from: a */
    private void m4250a(final TextView textView) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m4253a());
        OkHttpUtils.m387e().m380a(ChatApi.f21755D).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<BalanceBean>>() { // from class: com.wasai.apk.dialog.g.2
            /* renamed from: a */
            public void onResponse(BaseResponse<BalanceBean> baseResponse, int i) {
                if (GiftDialog.this.isShowing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        GiftDialog.this.m4238d();
                        return;
                    }
                    BalanceBean balanceBean = baseResponse.m_object;
                    if (balanceBean != null) {
                        GiftDialog.this.f22217f = balanceBean.amount;
                        textView.setText(GiftDialog.this.f22215d.getResources().getString(R.string.can_use_gold) + GiftDialog.this.f22217f);
                        textView.setVisibility(0);
                        return;
                    }
                    GiftDialog.this.m4238d();
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                if (GiftDialog.this.isShowing()) {
                    super.onError(eVar, exc, i);
                    GiftDialog.this.m4238d();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m4238d() {
        ToastUtil.m3822a(this.f22215d, (int) R.string.data_get_error);
        dismiss();
    }
}
