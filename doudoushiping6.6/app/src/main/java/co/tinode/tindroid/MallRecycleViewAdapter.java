package co.tinode.tindroid;

import android.app.Activity;
import android.content.Intent;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.widgets.banner.CBViewHolderCreator;
import co.tinode.tindroid.widgets.banner.ConvenientBanner;
import co.tinode.tindroid.widgets.banner.LocalImageHolderView;
import co.tinode.tindroid.widgets.banner.OnItemClickListener;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.model.JCBannerData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MallRecycleViewAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Activity f3668a;

    /* renamed from: b */
    public LayoutInflater f3669b;

    /* renamed from: g */
    public OnGoodsItemClickListener f3674g;

    /* renamed from: c */
    public List<Object> f3670c = new ArrayList();

    /* renamed from: d */
    public List<JCBannerData> f3671d = new ArrayList();

    /* renamed from: f */
    public CBViewHolderCreator f3673f = new CBViewHolderCreator() { // from class: co.tinode.tindroid.MallRecycleViewAdapter.1
        @Override // co.tinode.tindroid.widgets.banner.CBViewHolderCreator
        public LocalImageHolderView createHolder(View view) {
            return new LocalImageHolderView(MallRecycleViewAdapter.this.f3668a, view);
        }

        @Override // co.tinode.tindroid.widgets.banner.CBViewHolderCreator
        public int getLayoutId() {
            return C1528R.C1532layout.ui_item_localimage;
        }
    };

    /* renamed from: e */
    public String f3672e = "";

    /* loaded from: classes2.dex */
    public class BannerViewHolder extends RecyclerView.ViewHolder {
        public ConvenientBanner convenientBanner;
        public ImageView iv_arrow;
        public TextView tv_desc;
        public TextView tv_spreadshrink;

        public BannerViewHolder(View view) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(C1528R.C1531id.iv_arrow);
            this.iv_arrow = imageView;
            imageView.setColorFilter(JCUITemplateUtil.getInstance().getThemeColor());
            this.tv_desc = (TextView) view.findViewById(C1528R.C1531id.tv_desc);
            this.tv_spreadshrink = (TextView) view.findViewById(C1528R.C1531id.tv_spreadshrink);
            ConvenientBanner convenientBanner = (ConvenientBanner) view.findViewById(C1528R.C1531id.convenientBanner);
            this.convenientBanner = convenientBanner;
            convenientBanner.setPageIndicator(new int[]{C1528R.C1530drawable.ui_shape_banner_indicator_normal, C1528R.C1530drawable.ui_shape_banner_indicator_focused});
            this.convenientBanner.setPages(MallRecycleViewAdapter.this.f3673f, new ArrayList());
            this.convenientBanner.setOnItemClickListener(new OnItemClickListener() { // from class: co.tinode.tindroid.MallRecycleViewAdapter.BannerViewHolder.1
                @Override // co.tinode.tindroid.widgets.banner.OnItemClickListener
                public void onItemClick(int i) {
                    List<JCBannerData> list = MallRecycleViewAdapter.this.f3671d;
                    if (list != null && i < list.size()) {
                        JCBannerData jCBannerData = MallRecycleViewAdapter.this.f3671d.get(i);
                        if (!JCCoreHttpInterface.isNull(jCBannerData.getRedirectUrl())) {
                            Intent intent = new Intent(MallRecycleViewAdapter.this.f3668a, WebActivity.class);
                            intent.putExtra("name", "广告详情页");
                            intent.putExtra("redirectUrl", "" + jCBannerData.getRedirectUrl());
                            MallRecycleViewAdapter.this.f3668a.startActivity(intent);
                        }
                    }
                }
            });
            this.tv_spreadshrink.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallRecycleViewAdapter.BannerViewHolder.2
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
    public class GoodSViewHolder extends RecyclerView.ViewHolder {
        public ImageView iv_logo;
        public LinearLayout layout_item;
        public TextView tv_num;
        public TextView tv_price;
        public TextView tv_title;

        public GoodSViewHolder(View view) {
            super(view);
            this.tv_title = (TextView) view.findViewById(C1528R.C1531id.tv_title);
            this.tv_num = (TextView) view.findViewById(C1528R.C1531id.tv_num);
            this.tv_price = (TextView) view.findViewById(C1528R.C1531id.tv_price);
            this.iv_logo = (ImageView) view.findViewById(C1528R.C1531id.iv_logo);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C1528R.C1531id.layout_item);
            this.layout_item = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallRecycleViewAdapter.GoodSViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    GoodSViewHolder goodSViewHolder = GoodSViewHolder.this;
                    OnGoodsItemClickListener onGoodsItemClickListener = MallRecycleViewAdapter.this.f3674g;
                    if (onGoodsItemClickListener != null) {
                        onGoodsItemClickListener.onItemClick(view2, goodSViewHolder.getAdapterPosition());
                    }
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public interface OnGoodsItemClickListener {
        void onItemClick(View view, int i);
    }

    public MallRecycleViewAdapter(Activity activity) {
        this.f3668a = activity;
        this.f3669b = LayoutInflater.from(activity);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f3670c.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b2  */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r10, int r11) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.MallRecycleViewAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new BannerViewHolder(this.f3669b.inflate(C1528R.C1532layout.ui_item_mall_banner, viewGroup, false));
        }
        if (i == 1) {
            return new GoodSViewHolder(this.f3669b.inflate(C1528R.C1532layout.ui_item_goods, viewGroup, false));
        }
        return null;
    }
}
