package com.slzhibo.library.p018ui.fragment;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.ChatPreviewEntity;
import com.slzhibo.library.model.IconEntity;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.p018ui.adapter.WearCenterSpeakMedalListAdapter;
import com.slzhibo.library.p018ui.adapter.WearCenterSpeakPrefixListAdapter;
import com.slzhibo.library.p018ui.fragment.WearCenterSpeakMedalFragment;
import com.slzhibo.library.p018ui.view.custom.UserGradeView;
import com.slzhibo.library.p018ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerHorizontalLinear;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerWearCenterEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p067e.p099b.p100a.p102b.ConvertUtils;
import p067e.p099b.p100a.p102b.ImageUtils;
import p067e.p304t.p305a.p316h.p327e.WearCenterPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IWearCenterView;
import p067e.p304t.p305a.p316h.p328f.p342h.NetImageSpan;
import p067e.p304t.p305a.p316h.p328f.p342h.VerticalImageSpan;

/* renamed from: com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment */
/* loaded from: classes2.dex */
public class WearCenterSpeakMedalFragment extends BaseFragment<WearCenterPresenter> implements IWearCenterView {

    /* renamed from: A */
    public MedalEntity f5888A = null;

    /* renamed from: B */
    public MedalEntity f5889B = null;

    /* renamed from: b */
    public UserGradeView f5890b;

    /* renamed from: c */
    public TextView f5891c;

    /* renamed from: d */
    public TextView f5892d;

    /* renamed from: e */
    public TextView f5893e;

    /* renamed from: f */
    public TextView f5894f;

    /* renamed from: g */
    public TextView f5895g;

    /* renamed from: h */
    public TextView f5896h;

    /* renamed from: i */
    public TextView f5897i;

    /* renamed from: j */
    public TextView f5898j;

    /* renamed from: k */
    public TextView f5899k;

    /* renamed from: l */
    public TextView f5900l;

    /* renamed from: m */
    public TextView f5901m;

    /* renamed from: n */
    public TextView f5902n;

    /* renamed from: o */
    public TextView f5903o;

    /* renamed from: p */
    public RecyclerView f5904p;

    /* renamed from: q */
    public RecyclerView f5905q;

    /* renamed from: r */
    public ImageView f5906r;

    /* renamed from: s */
    public ImageView f5907s;

    /* renamed from: t */
    public WearCenterSpeakMedalListAdapter f5908t;

    /* renamed from: u */
    public WearCenterSpeakPrefixListAdapter f5909u;

    /* renamed from: v */
    public String f5910v;

    /* renamed from: w */
    public String f5911w;

    /* renamed from: x */
    public String f5912x;

    /* renamed from: y */
    public String f5913y;

    /* renamed from: z */
    public List<String> f5914z;

    /* renamed from: com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2283a implements View.OnClickListener {
        public View$OnClickListenerC2283a() {
        }

        /* renamed from: a */
        public /* synthetic */ void m16620a(View view) {
            ((WearCenterPresenter) WearCenterSpeakMedalFragment.this.mPresenter).m3833a("MEDAL_TYPE", WearCenterSpeakMedalFragment.this.f5912x);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SureCancelDialog.m14654a(WearCenterSpeakMedalFragment.this.getString(R$string.fq_achieve_cancel_wear), WearCenterSpeakMedalFragment.this.getString(R$string.fq_achieve_sure_remove_medal), R$color.fq_text_black, new View.OnClickListener() { // from class: e.t.a.h.c.e1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WearCenterSpeakMedalFragment.View$OnClickListenerC2283a.this.m16620a(view2);
                }
            }).show(WearCenterSpeakMedalFragment.this.getChildFragmentManager());
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2284b implements View.OnClickListener {
        public View$OnClickListenerC2284b() {
        }

        /* renamed from: a */
        public /* synthetic */ void m16619a(View view) {
            ((WearCenterPresenter) WearCenterSpeakMedalFragment.this.mPresenter).m3833a("PREFIX_TYPE", WearCenterSpeakMedalFragment.this.f5913y);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SureCancelDialog.m14654a(WearCenterSpeakMedalFragment.this.getString(R$string.fq_achieve_cancel_wear), WearCenterSpeakMedalFragment.this.getString(R$string.fq_achieve_sure_remove_prefix), R$color.fq_text_black, new View.OnClickListener() { // from class: e.t.a.h.c.f1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WearCenterSpeakMedalFragment.View$OnClickListenerC2284b.this.m16619a(view2);
                }
            }).show(WearCenterSpeakMedalFragment.this.getChildFragmentManager());
        }
    }

    public static WearCenterSpeakMedalFragment newInstance() {
        Bundle bundle = new Bundle();
        WearCenterSpeakMedalFragment wearCenterSpeakMedalFragment = new WearCenterSpeakMedalFragment();
        wearCenterSpeakMedalFragment.setArguments(bundle);
        return wearCenterSpeakMedalFragment;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWearCenterView
    /* renamed from: Q */
    public void mo3153Q() {
        showToast(R$string.fq_achieve_drop_wear_fail);
    }

    /* renamed from: e */
    public final void m16626e(boolean z) {
        m16629c(z);
        if (!z) {
            this.f5894f.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "0")));
            return;
        }
        MedalEntity medalEntity = this.f5888A;
        if (medalEntity == null) {
            m16629c(false);
            this.f5894f.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "0")));
            return;
        }
        this.f5912x = medalEntity.markId;
        this.f5894f.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "1")));
        GlideUtils.loadImage(this.mContext, this.f5906r, this.f5888A.markUrl, R$drawable.fq_ic_placeholder_avatar);
        this.f5902n.setText(this.f5888A.desc);
        if (TextUtils.isEmpty(this.f5888A.getEndTimeStr())) {
            this.f5903o.setText(R$string.fq_achieve_get_achieve_forever_valid);
        } else {
            this.f5903o.setText(getString(R$string.fq_achieve_wear_center_end_time_2, this.f5888A.getEndTimeStr()));
        }
    }

    /* renamed from: g */
    public final void m16625g(boolean z) {
        m16627d(z);
        if (!z) {
            this.f5897i.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "0")));
            return;
        }
        MedalEntity medalEntity = this.f5889B;
        if (medalEntity == null) {
            m16627d(false);
            this.f5897i.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "0")));
            return;
        }
        this.f5913y = medalEntity.markId;
        this.f5897i.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "1")));
        GlideUtils.loadImage(this.mContext, this.f5907s, this.f5889B.markUrl, R$drawable.fq_shape_default_cover_bg);
        this.f5900l.setText(this.f5889B.desc);
        if (TextUtils.isEmpty(this.f5889B.getEndTimeStr())) {
            this.f5901m.setText(R$string.fq_achieve_get_achieve_forever_valid);
        } else {
            this.f5901m.setText(getString(R$string.fq_achieve_wear_center_end_time, this.f5889B.getEndTimeStr()));
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_achieve_fragment_speak_medal;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.k1
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                WearCenterSpeakMedalFragment.this.m16622t();
            }
        });
        this.f5906r.setOnClickListener(new View$OnClickListenerC2283a());
        this.f5907s.setOnClickListener(new View$OnClickListenerC2284b());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5892d = (TextView) view.findViewById(R$id.tv_achieve_speak_medal_tip);
        this.f5893e = (TextView) view.findViewById(R$id.tv_achieve_speak_prefix_tip);
        this.f5906r = (ImageView) view.findViewById(R$id.iv_achieve_wear_speak_medal);
        this.f5907s = (ImageView) view.findViewById(R$id.iv_achieve_wear_speak_prefix);
        this.f5898j = (TextView) view.findViewById(R$id.tv_empty_wear_medal);
        this.f5899k = (TextView) view.findViewById(R$id.tv_empty_wear_prefix);
        this.f5904p = (RecyclerView) view.findViewById(R$id.rv_achieve_speak_medal_list);
        this.f5905q = (RecyclerView) view.findViewById(R$id.rv_achieve_speak_prefix_list);
        this.f5894f = (TextView) view.findViewById(R$id.tv_achieve_wear_speak_medal);
        this.f5897i = (TextView) view.findViewById(R$id.tv_achieve_wear_speak_prefix);
        this.f5895g = (TextView) view.findViewById(R$id.tv_achieve_have_speak_medal);
        this.f5896h = (TextView) view.findViewById(R$id.tv_achieve_have_speak_prefix);
        this.f5891c = (TextView) view.findViewById(R$id.tv_chat_text);
        this.f5900l = (TextView) view.findViewById(R$id.tv_prefix_desc);
        this.f5901m = (TextView) view.findViewById(R$id.tv_prefix_endTime);
        this.f5902n = (TextView) view.findViewById(R$id.tv_medal_desc);
        this.f5903o = (TextView) view.findViewById(R$id.tv_medal_endTime);
        this.f5890b = (UserGradeView) view.findViewById(R$id.user_grade_view);
        this.f5890b.setVisibility(8);
        m16623r();
        m16624q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    /* renamed from: q */
    public final void m16624q() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        this.f5908t = new WearCenterSpeakMedalListAdapter(R$layout.fq_achieve_item_wear_center_speak_medal_icon);
        this.f5904p.setAdapter(this.f5908t);
        this.f5904p.setLayoutManager(linearLayoutManager);
        this.f5904p.addItemDecoration(new RVDividerHorizontalLinear(this.mContext, R$color.fq_colorWhite, 12.0f, false));
        this.f5908t.bindToRecyclerView(this.f5904p);
        this.f5908t.setEmptyView(new RecyclerWearCenterEmptyView(this.mContext, 47));
        this.f5908t.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.j1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WearCenterSpeakMedalFragment.this.m16636a(baseQuickAdapter, view, i);
            }
        });
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.mContext);
        linearLayoutManager2.setOrientation(1);
        this.f5909u = new WearCenterSpeakPrefixListAdapter(R$layout.fq_achieve_item_wear_center_speak_prefix_icon);
        this.f5905q.setAdapter(this.f5909u);
        this.f5905q.setLayoutManager(linearLayoutManager2);
        this.f5905q.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_colorWhite, 12.0f));
        this.f5909u.bindToRecyclerView(this.f5905q);
        this.f5909u.setEmptyView(new RecyclerWearCenterEmptyView(this.mContext, 48));
        this.f5909u.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.h1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                WearCenterSpeakMedalFragment.this.m16631b(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: r */
    public final void m16623r() {
        this.f5892d.setText(Html.fromHtml(getString(R$string.fq_achieve_speak_medal_tip)));
        this.f5893e.setText(Html.fromHtml(getString(R$string.fq_achieve_speak_prefix_tip)));
        ((WearCenterPresenter) this.mPresenter).m3835a(this.mStateView);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWearCenterView
    /* renamed from: s */
    public void mo3147s() {
    }

    /* renamed from: t */
    public /* synthetic */ void m16622t() {
        ((WearCenterPresenter) this.mPresenter).m3835a(this.mStateView);
    }

    /* renamed from: v */
    public final void m16621v() {
        IconEntity a = m16637a(this.f5890b);
        int length = a.value.length();
        int length2 = this.f5910v.length() + length + 3;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(a.value);
        stringBuffer.append(this.f5910v);
        stringBuffer.append(" : 山川异域，风月同天！");
        a.value = stringBuffer.toString();
        SpannableString spannableString = new SpannableString(a.value);
        m16640a(a, spannableString);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_audience_color)), length, length2, 33);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length2, a.value.length(), 33);
        this.f5891c.setText(spannableString);
    }

    /* renamed from: a */
    public /* synthetic */ void m16636a(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final MedalEntity medalEntity = (MedalEntity) baseQuickAdapter.getItem(i);
        if (medalEntity != null) {
            if (this.f5888A == null) {
                ((WearCenterPresenter) this.mPresenter).m3832a("MEDAL_TYPE", false, medalEntity, i);
            } else {
                SureCancelDialog.m14654a(getString(R$string.fq_achieve_replace_wear), getString(R$string.fq_achieve_sure_replace_medal), R$color.fq_text_black, new View.OnClickListener() { // from class: e.t.a.h.c.g1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        WearCenterSpeakMedalFragment.this.m16639a(medalEntity, i, view2);
                    }
                }).show(getChildFragmentManager());
            }
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m16631b(BaseQuickAdapter baseQuickAdapter, View view, final int i) {
        final MedalEntity medalEntity = (MedalEntity) baseQuickAdapter.getItem(i);
        if (medalEntity != null) {
            if (this.f5889B == null) {
                ((WearCenterPresenter) this.mPresenter).m3832a("PREFIX_TYPE", false, medalEntity, i);
            } else {
                SureCancelDialog.m14654a(getString(R$string.fq_achieve_replace_wear), getString(R$string.fq_achieve_sure_replace_prefix), R$color.fq_text_black, new View.OnClickListener() { // from class: e.t.a.h.c.i1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        WearCenterSpeakMedalFragment.this.m16633b(medalEntity, i, view2);
                    }
                }).show(getChildFragmentManager());
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWearCenterView
    /* renamed from: c */
    public void mo3148c(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -701111097) {
            if (hashCode == -35620958 && str.equals("MEDAL_TYPE")) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals("PREFIX_TYPE")) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            m16626e(false);
            MedalEntity medalEntity = this.f5888A;
            if (medalEntity != null) {
                this.f5908t.addData((WearCenterSpeakMedalListAdapter) medalEntity);
                this.f5895g.setText(getString(R$string.fq_achieve_already_have, String.valueOf(this.f5908t.getData().size())));
                this.f5888A = null;
            }
        } else if (c == 1) {
            m16625g(false);
            MedalEntity medalEntity2 = this.f5889B;
            if (medalEntity2 != null) {
                this.f5909u.addData((WearCenterSpeakPrefixListAdapter) medalEntity2);
                this.f5896h.setText(getString(R$string.fq_achieve_already_have, String.valueOf(this.f5909u.getData().size())));
                this.f5889B = null;
            }
        }
        ((WearCenterPresenter) this.mPresenter).m3824i();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public WearCenterPresenter createPresenter() {
        return new WearCenterPresenter(this.mContext, this);
    }

    /* renamed from: d */
    public void m16627d(boolean z) {
        int i = 8;
        this.f5899k.setVisibility(z ? 8 : 0);
        this.f5907s.setVisibility(z ? 0 : 8);
        this.f5900l.setVisibility(z ? 0 : 8);
        TextView textView = this.f5901m;
        if (z) {
            i = 0;
        }
        textView.setVisibility(i);
    }

    /* renamed from: a */
    public /* synthetic */ void m16639a(MedalEntity medalEntity, int i, View view) {
        ((WearCenterPresenter) this.mPresenter).m3832a("MEDAL_TYPE", true, medalEntity, i);
    }

    /* renamed from: b */
    public /* synthetic */ void m16633b(MedalEntity medalEntity, int i, View view) {
        ((WearCenterPresenter) this.mPresenter).m3832a("PREFIX_TYPE", true, medalEntity, i);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWearCenterView
    /* renamed from: a */
    public void mo3150a(Map<String, Object> map) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            char c = 65535;
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        c = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        c = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        c = 2;
                        break;
                    }
                    break;
                case 52:
                    if (str.equals("4")) {
                        c = 3;
                        break;
                    }
                    break;
                case 53:
                    if (str.equals("5")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c == 4 && (obj instanceof Collection)) {
                                m16634b(2, (List) obj);
                            }
                        } else if (obj instanceof Collection) {
                            m16634b(1, (List) obj);
                        }
                    } else if (obj instanceof Collection) {
                        m16643a(2, (List) obj);
                    }
                } else if (obj instanceof Collection) {
                    m16643a(1, (List) obj);
                }
            } else if (obj instanceof ChatPreviewEntity) {
                mo3152a((ChatPreviewEntity) obj);
            }
        }
    }

    /* renamed from: b */
    public void m16634b(int i, List<MedalEntity> list) {
        if (i != 1) {
            if (i == 2) {
                if (list == null) {
                    m16635b(2);
                    return;
                }
                this.f5896h.setText(getString(R$string.fq_achieve_already_have, String.valueOf(list.size())));
                this.f5909u.setNewData(list);
            }
        } else if (list == null || list.isEmpty()) {
            m16635b(1);
        } else {
            this.f5889B = list.get(0);
            m16625g(true);
        }
    }

    /* renamed from: c */
    public void m16629c(boolean z) {
        int i = 8;
        this.f5898j.setVisibility(z ? 8 : 0);
        this.f5906r.setVisibility(z ? 0 : 8);
        this.f5902n.setVisibility(z ? 0 : 8);
        TextView textView = this.f5903o;
        if (z) {
            i = 0;
        }
        textView.setVisibility(i);
    }

    /* renamed from: b */
    public void m16635b(int i) {
        if (i == 1) {
            m16625g(false);
        } else if (i == 2) {
            this.f5896h.setText(getString(R$string.fq_achieve_already_have, "0"));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWearCenterView
    /* renamed from: b */
    public void mo3149b(boolean z) {
        showToast(z ? R$string.fq_achieve_wear_replace_fail : R$string.fq_achieve_wear_fail);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWearCenterView
    /* renamed from: a */
    public void mo3152a(ChatPreviewEntity chatPreviewEntity) {
        this.f5910v = chatPreviewEntity.name;
        this.f5911w = chatPreviewEntity.expGrade;
        this.f5914z = chatPreviewEntity.markUrls;
        m16621v();
    }

    /* renamed from: a */
    public void m16643a(int i, List<MedalEntity> list) {
        if (i != 1) {
            if (i == 2) {
                if (list == null) {
                    m16644a(2);
                    return;
                }
                this.f5895g.setText(getString(R$string.fq_achieve_already_have, String.valueOf(list.size())));
                this.f5908t.setNewData(list);
            }
        } else if (list == null || list.isEmpty()) {
            m16644a(1);
        } else {
            this.f5888A = list.get(0);
            m16626e(true);
        }
    }

    /* renamed from: a */
    public void m16644a(int i) {
        if (i == 1) {
            m16626e(false);
        } else if (i == 2) {
            this.f5895g.setText(getString(R$string.fq_achieve_already_have, "0"));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IWearCenterView
    /* renamed from: a */
    public void mo3151a(String str, boolean z, MedalEntity medalEntity, int i) {
        MedalEntity medalEntity2;
        MedalEntity medalEntity3;
        showToast(z ? R$string.fq_achieve_wear_replace_success : R$string.fq_achieve_wear_success);
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -701111097) {
            if (hashCode == -35620958 && str.equals("MEDAL_TYPE")) {
                c = 0;
            }
        } else if (str.equals("PREFIX_TYPE")) {
            c = 1;
        }
        if (c == 0) {
            this.f5908t.remove(i);
            if (z && (medalEntity2 = this.f5888A) != null) {
                this.f5908t.addData((WearCenterSpeakMedalListAdapter) medalEntity2);
            }
            this.f5888A = medalEntity;
            m16626e(true);
            this.f5895g.setText(getString(R$string.fq_achieve_already_have, String.valueOf(this.f5908t.getData().size())));
        } else if (c == 1) {
            this.f5909u.remove(i);
            if (z && (medalEntity3 = this.f5889B) != null) {
                this.f5909u.addData((WearCenterSpeakPrefixListAdapter) medalEntity3);
            }
            this.f5889B = medalEntity;
            m16625g(true);
            this.f5896h.setText(getString(R$string.fq_achieve_already_have, String.valueOf(this.f5909u.getData().size())));
        }
        ((WearCenterPresenter) this.mPresenter).m3824i();
    }

    /* renamed from: a */
    public final void m16640a(IconEntity iconEntity, SpannableString spannableString) {
        List<String> list = iconEntity.urls;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = list.get(i2);
            int i3 = (i + 2) - 1;
            if (TextUtils.equals(str, ConstantUtils.EXP_GRADE_ICON_KEY)) {
                spannableString.setSpan(new VerticalImageSpan(iconEntity.userGradeDrawable), i, i3, 33);
            } else {
                TextView textView = this.f5891c;
                if (textView != null) {
                    NetImageSpan bVar = new NetImageSpan(textView);
                    bVar.m2950a(str);
                    bVar.m2955a(ConvertUtils.m10356a(22.0f));
                    spannableString.setSpan(bVar, i, i3, 33);
                }
            }
            i = i3 + 1;
        }
    }

    /* renamed from: a */
    public final Drawable m16642a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        return drawable;
    }

    /* renamed from: a */
    public final IconEntity m16637a(UserGradeView userGradeView) {
        IconEntity iconEntity = new IconEntity();
        iconEntity.urls = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < this.f5914z.size(); i++) {
            String str = this.f5914z.get(i);
            if (TextUtils.equals(str, ConstantUtils.EXP_GRADE_ICON_KEY)) {
                userGradeView.m16060a(this.f5911w, true);
                Bitmap a = m16641a((View) userGradeView);
                if (a != null) {
                    iconEntity.userGradeDrawable = m16642a(ImageUtils.m10344a(a));
                    if (iconEntity.userGradeDrawable != null) {
                        stringBuffer.append("  ");
                        iconEntity.urls.add(str);
                    }
                }
            } else if (!TextUtils.isEmpty(str)) {
                stringBuffer.append("  ");
                iconEntity.urls.add(str);
            }
        }
        iconEntity.value = stringBuffer.toString();
        return iconEntity;
    }

    /* renamed from: a */
    public final Bitmap m16641a(View view) {
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            return Bitmap.createBitmap(view.getDrawingCache());
        } catch (Exception unused) {
            return null;
        }
    }
}
