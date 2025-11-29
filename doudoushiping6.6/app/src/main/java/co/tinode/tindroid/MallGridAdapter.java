package co.tinode.tindroid;

import android.app.Activity;
import android.content.Intent;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import co.tinode.tindroid.bean.MallTypeModel;
import co.tinode.tindroid.listener.OnGoodsItemClickListener;
import co.tinode.tindroid.widgets.banner.CBViewHolderCreator;
import co.tinode.tindroid.widgets.banner.ConvenientBanner;
import co.tinode.tindroid.widgets.banner.LocalImageHolderView;
import co.tinode.tindroid.widgets.banner.OnItemClickListener;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.model.JCBannerData;
import java.util.ArrayList;
import java.util.List;
import p477jc.mall.p483a.C18967a;

/* loaded from: classes2.dex */
public class MallGridAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Activity f3639a;

    /* renamed from: b */
    public LayoutInflater f3640b;

    /* renamed from: d */
    public OnGoodsItemClickListener f3642d;

    /* renamed from: c */
    public List<Object> f3641c = new ArrayList();

    /* renamed from: e */
    public List<JCBannerData> f3643e = new ArrayList();

    /* renamed from: g */
    public CBViewHolderCreator f3645g = new CBViewHolderCreator() { // from class: co.tinode.tindroid.MallGridAdapter.3
        @Override // co.tinode.tindroid.widgets.banner.CBViewHolderCreator
        public LocalImageHolderView createHolder(View view) {
            LocalImageHolderView localImageHolderView = new LocalImageHolderView(MallGridAdapter.this.f3639a, view);
            localImageHolderView.setCornerTransformTop(40);
            return localImageHolderView;
        }

        @Override // co.tinode.tindroid.widgets.banner.CBViewHolderCreator
        public int getLayoutId() {
            return C1528R.C1532layout.ui_item_localimage;
        }
    };

    /* renamed from: f */
    public String f3644f = "";

    /* loaded from: classes2.dex */
    public class BannerViewHolder extends RecyclerView.ViewHolder {
        public ConvenientBanner convenientBanner;
        public ImageView iv_arrow;
        public LinearLayout layout_banner_bg;
        public TextView tv_desc;
        public TextView tv_spreadshrink;

        public BannerViewHolder(View view) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(C1528R.C1531id.iv_arrow);
            this.iv_arrow = imageView;
            imageView.setColorFilter(JCUITemplateUtil.getInstance().getThemeColor());
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C1528R.C1531id.layout_banner_bg);
            this.layout_banner_bg = linearLayout;
            linearLayout.setBackgroundColor(JCUITemplateUtil.getInstance().getHomeBannerBackgroundColor());
            this.tv_desc = (TextView) view.findViewById(C1528R.C1531id.tv_desc);
            this.tv_spreadshrink = (TextView) view.findViewById(C1528R.C1531id.tv_spreadshrink);
            ConvenientBanner convenientBanner = (ConvenientBanner) view.findViewById(C1528R.C1531id.convenientBanner);
            this.convenientBanner = convenientBanner;
            convenientBanner.setPageIndicator(new int[]{C1528R.C1530drawable.ui_shape_banner_indicator_template1_normal, C1528R.C1530drawable.ui_shape_banner_indicator_template1_focused});
            this.convenientBanner.setPages(MallGridAdapter.this.f3645g, new ArrayList());
            this.convenientBanner.setOnItemClickListener(new OnItemClickListener() { // from class: co.tinode.tindroid.MallGridAdapter.BannerViewHolder.1
                @Override // co.tinode.tindroid.widgets.banner.OnItemClickListener
                public void onItemClick(int i) {
                    List<JCBannerData> list = MallGridAdapter.this.f3643e;
                    if (list != null && i < list.size()) {
                        JCBannerData jCBannerData = MallGridAdapter.this.f3643e.get(i);
                        if (!JCCoreHttpInterface.isNull(jCBannerData.getRedirectUrl())) {
                            Intent intent = new Intent(MallGridAdapter.this.f3639a, WebActivity.class);
                            intent.putExtra("name", "广告详情页");
                            intent.putExtra("redirectUrl", "" + jCBannerData.getRedirectUrl());
                            MallGridAdapter.this.f3639a.startActivity(intent);
                        }
                    }
                }
            });
            this.tv_spreadshrink.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallGridAdapter.BannerViewHolder.2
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
    public class TPL1Holder extends RecyclerView.ViewHolder {
        public GridView gridview;
        public TextView tv_open;
        public TextView tv_typename;

        public TPL1Holder(View view) {
            super(view);
            this.gridview = (GridView) view.findViewById(C1528R.C1531id.gridview);
            this.tv_open = (TextView) view.findViewById(C1528R.C1531id.tv_open);
            this.tv_typename = (TextView) view.findViewById(C1528R.C1531id.tv_typename);
            this.tv_open.setTextColor(JCUITemplateUtil.getInstance().getHomeGoodsPriceTextColor());
        }
    }

    public MallGridAdapter(Activity activity, OnGoodsItemClickListener onGoodsItemClickListener) {
        this.f3639a = activity;
        this.f3642d = onGoodsItemClickListener;
        this.f3640b = LayoutInflater.from(activity);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f3641c.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 0;
        if (viewHolder instanceof BannerViewHolder) {
            BannerViewHolder bannerViewHolder = (BannerViewHolder) viewHolder;
            TextView textView = bannerViewHolder.tv_desc;
            textView.setText("" + this.f3644f);
            if (("" + this.f3644f).length() > 40) {
                bannerViewHolder.tv_spreadshrink.setVisibility(0);
                bannerViewHolder.tv_spreadshrink.setText("展开全部");
                bannerViewHolder.tv_desc.setMaxLines(2);
            } else {
                bannerViewHolder.tv_spreadshrink.setVisibility(8);
                bannerViewHolder.tv_spreadshrink.setText("收起内容");
                bannerViewHolder.tv_desc.setMaxLines(20);
            }
            List<JCBannerData> list = this.f3643e;
            if (list != null && list.size() >= 1) {
                bannerViewHolder.convenientBanner.update(this.f3643e);
                if (this.f3643e.size() < 2) {
                    bannerViewHolder.convenientBanner.setCanLoop(false);
                    bannerViewHolder.convenientBanner.stopTurning();
                } else {
                    bannerViewHolder.convenientBanner.setCanLoop(true);
                    if (!bannerViewHolder.convenientBanner.isTurning()) {
                        bannerViewHolder.convenientBanner.startTurning();
                    }
                }
                ConvenientBanner convenientBanner = bannerViewHolder.convenientBanner;
                if (this.f3643e.size() < 1) {
                    i2 = 8;
                }
                convenientBanner.setVisibility(i2);
            }
        } else if (viewHolder instanceof TPL1Holder) {
            final TPL1Holder tPL1Holder = (TPL1Holder) viewHolder;
            MallTypeModel mallTypeModel = (MallTypeModel) this.f3641c.get(i);
            TextView textView2 = tPL1Holder.tv_typename;
            textView2.setText("" + mallTypeModel.getName());
            final C18967a aVar = new C18967a(mallTypeModel.getList(), this.f3639a);
            tPL1Holder.gridview.setAdapter((ListAdapter) aVar);
            tPL1Holder.gridview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: co.tinode.tindroid.MallGridAdapter.1
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                    OnGoodsItemClickListener onGoodsItemClickListener = MallGridAdapter.this.f3642d;
                    if (onGoodsItemClickListener != null) {
                        onGoodsItemClickListener.onGoodsItemClickP(aVar.f59576a.get(i3));
                    }
                }
            });
            tPL1Holder.tv_open.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallGridAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C18967a aVar2 = aVar;
                    boolean z = !aVar2.f59579d;
                    aVar2.f59579d = z;
                    aVar2.notifyDataSetChanged();
                    tPL1Holder.tv_open.setText(z ? "收起" : "展开");
                }
            });
            tPL1Holder.tv_open.setText(aVar.f59579d ? "收起" : "展开");
            TextView textView3 = tPL1Holder.tv_open;
            if (mallTypeModel.getList().size() <= 3) {
                i2 = 4;
            }
            textView3.setVisibility(i2);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new BannerViewHolder(this.f3640b.inflate(C1528R.C1532layout.ui_item_mall_banner_template1, viewGroup, false));
        }
        if (i == 1) {
            return new TPL1Holder(this.f3640b.inflate(C1528R.C1532layout.ui_item_goods_grid, viewGroup, false));
        }
        return null;
    }
}
