package co.tinode.tindroid;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tindroid.listener.OnGoodsItemClickListener;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.model.JCMallData;
import java.util.ArrayList;
import java.util.List;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;

/* loaded from: classes2.dex */
public class MallTabGoodAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f3696a;

    /* renamed from: b */
    public LayoutInflater f3697b;

    /* renamed from: c */
    public List<JCMallData> f3698c = new ArrayList();

    /* renamed from: d */
    public OnGoodsItemClickListener f3699d;

    /* loaded from: classes2.dex */
    public class GoodViewHolder extends RecyclerView.ViewHolder {
        public ImageView iv_arrow;
        public RoundedImageView iv_logo;
        public RelativeLayout layout_item;
        public TextView tv_name;
        public TextView tv_price;

        public GoodViewHolder(View view) {
            super(view);
            this.iv_logo = (RoundedImageView) view.findViewById(C1528R.C1531id.iv_logo);
            this.tv_name = (TextView) view.findViewById(C1528R.C1531id.tv_name);
            this.tv_price = (TextView) view.findViewById(C1528R.C1531id.tv_money);
            ImageView imageView = (ImageView) view.findViewById(C1528R.C1531id.iv_arrow);
            this.iv_arrow = imageView;
            imageView.setColorFilter(JCUITemplateUtil.getInstance().getThemeColor());
            this.tv_price.setTextColor(JCUITemplateUtil.getInstance().getThemeColor());
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C1528R.C1531id.layout_item);
            this.layout_item = relativeLayout;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.MallTabGoodAdapter.GoodViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    GoodViewHolder goodViewHolder = GoodViewHolder.this;
                    JCMallData jCMallData = MallTabGoodAdapter.this.f3698c.get(goodViewHolder.getAdapterPosition());
                    OnGoodsItemClickListener onGoodsItemClickListener = MallTabGoodAdapter.this.f3699d;
                    if (onGoodsItemClickListener != null) {
                        onGoodsItemClickListener.onGoodsItemClickP(jCMallData);
                    }
                }
            });
        }
    }

    public MallTabGoodAdapter(Context context, OnGoodsItemClickListener onGoodsItemClickListener) {
        this.f3696a = context;
        this.f3699d = onGoodsItemClickListener;
        this.f3697b = LayoutInflater.from(context);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<JCMallData> list = this.f3698c;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f3698c.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TextView textView;
        long j;
        if (viewHolder instanceof GoodViewHolder) {
            GoodViewHolder goodViewHolder = (GoodViewHolder) viewHolder;
            List<JCMallData> list = this.f3698c;
            JCMallData jCMallData = null;
            if (list != null && i <= list.size()) {
                try {
                    jCMallData = this.f3698c.get(i);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            goodViewHolder.tv_name.setText(JCCoreHttpInterface.isNull(jCMallData.getName()) ? "/" : jCMallData.getName());
            if (jCMallData.getOnlyOne() == 1 || jCMallData.getFixed() == 1) {
                textView = goodViewHolder.tv_price;
                j = jCMallData.getMoney();
            } else if (jCMallData.getList() == null || jCMallData.getList().size() <= 0) {
                goodViewHolder.tv_price.setText("/");
                RequestManager with = Glide.with(this.f3696a);
                with.load("" + jCMallData.getLogo()).apply(new RequestOptions().placeholder(C1528R.C1530drawable.ui_bg_pictureloading_small).error(C1528R.C1530drawable.ui_bg_pictureloading_small)).into(goodViewHolder.iv_logo);
            } else {
                textView = goodViewHolder.tv_price;
                j = jCMallData.getList().get(0).getPrice();
            }
            textView.setText(JCCoreInterface.integer2Money(j));
            RequestManager with2 = Glide.with(this.f3696a);
            with2.load("" + jCMallData.getLogo()).apply(new RequestOptions().placeholder(C1528R.C1530drawable.ui_bg_pictureloading_small).error(C1528R.C1530drawable.ui_bg_pictureloading_small)).into(goodViewHolder.iv_logo);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new GoodViewHolder(this.f3697b.inflate(C1528R.C1532layout.ui_item_template2_goods, viewGroup, false));
    }
}
