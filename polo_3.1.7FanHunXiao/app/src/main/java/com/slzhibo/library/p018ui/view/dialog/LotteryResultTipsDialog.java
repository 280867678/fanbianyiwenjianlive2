package com.slzhibo.library.p018ui.view.dialog;

import android.os.Bundle;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.p018ui.adapter.LotteryPrizeAdapter;
import com.slzhibo.library.p018ui.view.dialog.LotteryResultTipsDialog;
import com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLotteryResultGrid;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.p018ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import java.util.ArrayList;
import java.util.List;
import p067e.p304t.p305a.p312f.ResHotLoadManager;
import p067e.p304t.p305a.p432i.SvgaUtils;

/* renamed from: com.slzhibo.library.ui.view.dialog.LotteryResultTipsDialog */
/* loaded from: classes2.dex */
public class LotteryResultTipsDialog extends BaseDialogFragment {

    /* renamed from: b */
    public RelativeLayout f7082b;

    /* renamed from: c */
    public ImageView f7083c;

    /* renamed from: d */
    public TextView f7084d;

    /* renamed from: e */
    public TextView f7085e;

    /* renamed from: f */
    public TextView f7086f;

    /* renamed from: g */
    public TextView f7087g;

    /* renamed from: h */
    public SVGAImageView f7088h;

    /* renamed from: i */
    public RecyclerView f7089i;

    /* renamed from: j */
    public LotteryPrizeAdapter f7090j;

    /* renamed from: k */
    public View.OnClickListener f7091k;

    /* renamed from: l */
    public ArrayList<LotteryPrizeEntity> f7092l;

    /* renamed from: m */
    public View f7093m;

    /* renamed from: n */
    public SVGAParser f7094n;

    /* renamed from: a */
    public static LotteryResultTipsDialog m15305a(ArrayList<LotteryPrizeEntity> arrayList, View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        LotteryResultTipsDialog lotteryResultTipsDialog = new LotteryResultTipsDialog();
        bundle.putParcelableArrayList("itemValue", arrayList);
        lotteryResultTipsDialog.setArguments(bundle);
        lotteryResultTipsDialog.setOnStartListener(onClickListener);
        return lotteryResultTipsDialog;
    }

    /* renamed from: b */
    public /* synthetic */ void m15304b(View view) {
        if (this.f7091k != null) {
            dismiss();
            this.f7091k.onClick(view);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f7092l = bundle.getParcelableArrayList("itemValue");
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        int i = this.mHeightPixels;
        if (i <= 1280) {
            return 0.63d;
        }
        return (i <= 1280 || i > 1920) ? 0.53d : 0.61d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_lottery_result_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 1.0d;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryResultTipsDialog.this.m15306a(view2);
            }
        });
        view.findViewById(R$id.tv_start).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryResultTipsDialog.this.m15304b(view2);
            }
        });
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f7087g = (TextView) view.findViewById(R$id.tv_top_tips);
        this.f7082b = (RelativeLayout) view.findViewById(R$id.rl_single_prize_bg);
        this.f7093m = view.findViewById(R$id.ll_single_prize_bg);
        this.f7083c = (ImageView) view.findViewById(R$id.iv_single_prize);
        this.f7084d = (TextView) view.findViewById(R$id.tv_single_num);
        this.f7085e = (TextView) view.findViewById(R$id.tv_gift_name);
        this.f7086f = (TextView) view.findViewById(R$id.tv_gold);
        this.f7089i = (RecyclerView) view.findViewById(R$id.ry_multi);
        this.f7088h = (SVGAImageView) view.findViewById(R$id.iv_svga);
        this.f7094n = new SVGAParser(this.mContext);
        m15302q();
        AppUtils.setTextViewLeftDrawable(this.mContext, this.f7086f, R$drawable.fq_ic_placeholder_gold, 15, 15);
        ArrayList<LotteryPrizeEntity> arrayList = this.f7092l;
        if (arrayList == null || arrayList.isEmpty()) {
            this.f7082b.setVisibility(4);
            this.f7093m.setVisibility(4);
            this.f7089i.setVisibility(4);
        } else if (this.f7092l.size() == 1) {
            this.f7082b.setVisibility(0);
            this.f7093m.setVisibility(0);
            this.f7089i.setVisibility(4);
            LotteryPrizeEntity lotteryPrizeEntity = this.f7092l.get(0);
            GlideUtils.loadImage(this.mContext, this.f7083c, lotteryPrizeEntity.propUrl);
            this.f7084d.setText(lotteryPrizeEntity.getPropNumStr());
            this.f7085e.setText(lotteryPrizeEntity.propName);
            this.f7086f.setText(lotteryPrizeEntity.getPropGoldStr());
            m15303b(this.f7092l);
            if (lotteryPrizeEntity.isMaxPriceProp()) {
                m15301r();
            } else {
                this.f7088h.setVisibility(4);
            }
        } else if (this.f7092l.size() > 1) {
            this.f7088h.setVisibility(4);
            this.f7082b.setVisibility(4);
            this.f7093m.setVisibility(4);
            this.f7089i.setVisibility(0);
            m15303b(this.f7092l);
            this.f7090j.setNewData(this.f7092l);
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        SVGAImageView sVGAImageView = this.f7088h;
        if (sVGAImageView != null) {
            sVGAImageView.m13375a(true);
        }
    }

    /* renamed from: q */
    public final void m15302q() {
        this.f7090j = new LotteryPrizeAdapter(R$layout.fq_item_dialog_winnig);
        this.f7089i.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.f7089i.setHasFixedSize(true);
        this.f7089i.addItemDecoration(new RVDividerLotteryResultGrid(this.mContext, R$color.fq_color_transparent));
        this.f7089i.setAdapter(this.f7090j);
        this.f7090j.bindToRecyclerView(this.f7089i);
    }

    /* renamed from: r */
    public final void m15301r() {
        SvgaUtils.m1611b(ResHotLoadManager.m4344b().m4346a("lottery_anim_award.svga"), this.f7088h, this.f7094n);
    }

    public void setOnStartListener(View.OnClickListener onClickListener) {
        this.f7091k = onClickListener;
    }

    /* renamed from: b */
    public final void m15303b(List<LotteryPrizeEntity> list) {
        LotteryPrizeEntity lotteryPrizeEntity = list.get(0);
        if (lotteryPrizeEntity.isBroadcastScopeRoom()) {
            this.f7087g.setVisibility(0);
            this.f7087g.setText(Html.fromHtml(getString(R$string.fq_text_get_gift_tip, lotteryPrizeEntity.propName)));
        } else if (lotteryPrizeEntity.isBroadcastScopePlatform()) {
            this.f7087g.setVisibility(0);
            this.f7087g.setText(Html.fromHtml(getString(R$string.fq_text_get_gift_tip_2, lotteryPrizeEntity.propName)));
        } else {
            this.f7087g.setVisibility(4);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m15306a(View view) {
        dismiss();
    }
}
