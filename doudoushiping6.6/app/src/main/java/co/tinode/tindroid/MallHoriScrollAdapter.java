package co.tinode.tindroid;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tindroid.bean.MallTypeModel;
import co.tinode.tindroid.listener.OnGoodsItemClickListener;
import co.tinode.tindroid.widgets.banner.CBViewHolderCreator;
import co.tinode.tindroid.widgets.banner.ConvenientBanner;
import co.tinode.tindroid.widgets.banner.LocalImageHolderView;
import co.tinode.tindroid.widgets.banner.OnItemClickListener;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.basic.JCUtil;
import co.tinode.tinodesdk.model.JCBannerData;
import java.util.ArrayList;
import java.util.List;
import p477jc.mall.p483a.C18968b;

/* loaded from: classes2.dex */
public class MallHoriScrollAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Activity f3659a;

    /* renamed from: b */
    public LayoutInflater f3660b;

    /* renamed from: d */
    public OnGoodsItemClickListener f3662d;

    /* renamed from: g */
    public int f3665g;

    /* renamed from: h */
    public int f3666h;

    /* renamed from: c */
    public List<Object> f3661c = new ArrayList();

    /* renamed from: e */
    public List<JCBannerData> f3663e = new ArrayList();

    /* renamed from: i */
    public CBViewHolderCreator f3667i = new CBViewHolderCreator() { // from class: co.tinode.tindroid.MallHoriScrollAdapter.2
        @Override // co.tinode.tindroid.widgets.banner.CBViewHolderCreator
        public LocalImageHolderView createHolder(View view) {
            LocalImageHolderView localImageHolderView = new LocalImageHolderView(MallHoriScrollAdapter.this.f3659a, view);
            localImageHolderView.setCornerTransform(40);
            return localImageHolderView;
        }

        @Override // co.tinode.tindroid.widgets.banner.CBViewHolderCreator
        public int getLayoutId() {
            return C1528R.C1532layout.ui_item_localimage;
        }
    };

    /* renamed from: f */
    public String f3664f = "";

    /* loaded from: classes2.dex */
    public class BannerViewHolder extends RecyclerView.ViewHolder {
        public ConvenientBanner convenientBanner;
        public ImageView iv_arrow;
        public RelativeLayout layout_banner_bg;
        public TextView tv_desc;
        public TextView tv_spreadshrink;

        public BannerViewHolder(View view) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(C1528R.C1531id.iv_arrow);
            this.iv_arrow = imageView;
            imageView.setColorFilter(JCUITemplateUtil.getInstance().getThemeColor());
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C1528R.C1531id.layout_banner_bg);
            this.layout_banner_bg = relativeLayout;
            relativeLayout.setBackgroundColor(JCUITemplateUtil.getInstance().getHomeBannerBackgroundColor());
            this.tv_desc = (TextView) view.findViewById(C1528R.C1531id.tv_desc);
            this.tv_spreadshrink = (TextView) view.findViewById(C1528R.C1531id.tv_spreadshrink);
            ConvenientBanner convenientBanner = (ConvenientBanner) view.findViewById(C1528R.C1531id.convenientBanner);
            this.convenientBanner = convenientBanner;
            convenientBanner.setPageIndicator(new int[]{C1528R.C1530drawable.ui_shape_banner_indicator_template3_normal, C1528R.C1530drawable.ui_shape_banner_indicator_template3_focused});
            this.convenientBanner.setPages(MallHoriScrollAdapter.this.f3667i, new ArrayList());
            this.convenientBanner.setOnItemClickListener(new OnItemClickListener() { // from class: co.tinode.tindroid.MallHoriScrollAdapter.BannerViewHolder.1
                @Override // co.tinode.tindroid.widgets.banner.OnItemClickListener
                public void onItemClick(int i) {
                    List<JCBannerData> list = MallHoriScrollAdapter.this.f3663e;
                    if (list != null && i < list.size()) {
                        JCBannerData jCBannerData = MallHoriScrollAdapter.this.f3663e.get(i);
                        if (!JCCoreHttpInterface.isNull(jCBannerData.getRedirectUrl())) {
                            Intent intent = new Intent(MallHoriScrollAdapter.this.f3659a, WebActivity.class);
                            intent.putExtra("name", "广告详情页");
                            intent.putExtra("redirectUrl", "" + jCBannerData.getRedirectUrl());
                            MallHoriScrollAdapter.this.f3659a.startActivity(intent);
                        }
                    }
                }
            });
            this.tv_spreadshrink.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallHoriScrollAdapter.BannerViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ImageView imageView2;
                    int i;
                    String trim = BannerViewHolder.this.tv_spreadshrink.getText().toString().trim();
                    if ("收起内容".equals(trim)) {
                        BannerViewHolder.this.tv_desc.setMaxLines(2);
                        BannerViewHolder.this.tv_spreadshrink.setText("展开全部");
                        imageView2 = BannerViewHolder.this.iv_arrow;
                        i = C1528R.C1530drawable.ui_icon_spread;
                    } else if ("展开全部".equals(trim)) {
                        BannerViewHolder.this.tv_desc.setMaxLines(20);
                        BannerViewHolder.this.tv_spreadshrink.setText("收起内容");
                        imageView2 = BannerViewHolder.this.iv_arrow;
                        i = C1528R.C1530drawable.ui_icon_shrink;
                    } else {
                        return;
                    }
                    imageView2.setImageResource(i);
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public class TPL3Holder extends RecyclerView.ViewHolder {
        public GridView gridview;
        public LinearLayout layout_horizontal;
        public TextView tv_typname;

        public TPL3Holder(View view) {
            super(view);
            this.gridview = (GridView) view.findViewById(C1528R.C1531id.gridview);
            this.layout_horizontal = (LinearLayout) view.findViewById(C1528R.C1531id.layout_horizontal);
            this.tv_typname = (TextView) view.findViewById(C1528R.C1531id.tv_typname);
            ((GradientDrawable) this.layout_horizontal.getBackground()).setColor(JCUITemplateUtil.getInstance().getHomeHoriScrollBackgroundColor());
        }
    }

    public MallHoriScrollAdapter(Activity activity, OnGoodsItemClickListener onGoodsItemClickListener) {
        this.f3665g = 1;
        this.f3666h = 0;
        this.f3659a = activity;
        this.f3662d = onGoodsItemClickListener;
        this.f3660b = LayoutInflater.from(activity);
        this.f3665g = (int) JCUtil.dp2px(activity, 1.0f);
        this.f3666h = JCUtil.getScreenWidth(activity);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f3661c.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof BannerViewHolder) {
            BannerViewHolder bannerViewHolder = (BannerViewHolder) viewHolder;
            TextView textView = bannerViewHolder.tv_desc;
            textView.setText("" + this.f3664f);
            int i2 = 8;
            if (("" + this.f3664f).length() > 40) {
                bannerViewHolder.tv_spreadshrink.setVisibility(0);
                bannerViewHolder.tv_spreadshrink.setText("展开全部");
                bannerViewHolder.tv_desc.setMaxLines(2);
            } else {
                bannerViewHolder.tv_spreadshrink.setVisibility(8);
                bannerViewHolder.tv_spreadshrink.setText("收起内容");
                bannerViewHolder.tv_desc.setMaxLines(20);
            }
            List<JCBannerData> list = this.f3663e;
            if (list != null && list.size() >= 1) {
                bannerViewHolder.convenientBanner.update(this.f3663e);
                if (this.f3663e.size() < 2) {
                    bannerViewHolder.convenientBanner.setCanLoop(false);
                    bannerViewHolder.convenientBanner.stopTurning();
                } else {
                    bannerViewHolder.convenientBanner.setCanLoop(true);
                    if (!bannerViewHolder.convenientBanner.isTurning()) {
                        bannerViewHolder.convenientBanner.startTurning();
                    }
                }
                ConvenientBanner convenientBanner = bannerViewHolder.convenientBanner;
                if (this.f3663e.size() >= 1) {
                    i2 = 0;
                }
                convenientBanner.setVisibility(i2);
            }
        } else if (viewHolder instanceof TPL3Holder) {
            TPL3Holder tPL3Holder = (TPL3Holder) viewHolder;
            MallTypeModel mallTypeModel = (MallTypeModel) this.f3661c.get(i);
            TextView textView2 = tPL3Holder.tv_typname;
            textView2.setText("" + mallTypeModel.getName());
            final C18968b bVar = new C18968b(mallTypeModel.getList(), this.f3659a);
            tPL3Holder.gridview.setAdapter((ListAdapter) bVar);
            tPL3Holder.gridview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: co.tinode.tindroid.MallHoriScrollAdapter.1
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                    OnGoodsItemClickListener onGoodsItemClickListener = MallHoriScrollAdapter.this.f3662d;
                    if (onGoodsItemClickListener != null) {
                        onGoodsItemClickListener.onGoodsItemClickP(bVar.f59580a.get(i3));
                    }
                }
            });
            int i3 = this.f3665g;
            int size = (mallTypeModel.getList().size() * 106 * i3) + (i3 * 40);
            int i4 = this.f3666h;
            if (size <= i4) {
                size = i4;
            }
            tPL3Holder.gridview.setLayoutParams(new LinearLayout.LayoutParams(size, -2));
            tPL3Holder.gridview.setColumnWidth(this.f3665g * 100);
            tPL3Holder.gridview.setHorizontalSpacing(this.f3665g * 6);
            tPL3Holder.gridview.setStretchMode(0);
            tPL3Holder.gridview.setNumColumns(mallTypeModel.getList().size());
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new BannerViewHolder(this.f3660b.inflate(C1528R.C1532layout.ui_item_mall_banner_template3, viewGroup, false));
        }
        if (i == 1) {
            return new TPL3Holder(this.f3660b.inflate(C1528R.C1532layout.ui_item_goods_horiscroll, viewGroup, false));
        }
        return null;
    }
}
