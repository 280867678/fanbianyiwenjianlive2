package p477jc.mall.p483a;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.JCUITemplateUtil;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.model.JCMallData;
import java.util.List;
import p477jc.glide.Glide;
import p477jc.glide.RequestManager;
import p477jc.glide.request.RequestOptions;

/* renamed from: jc.mall.a.a */
/* loaded from: classes.dex */
public class C18967a extends BaseAdapter {

    /* renamed from: a */
    public List<JCMallData> f59576a;

    /* renamed from: b */
    public Context f59577b;

    /* renamed from: c */
    public LayoutInflater f59578c;

    /* renamed from: d */
    public boolean f59579d = false;

    public C18967a(List<JCMallData> list, Context context) {
        this.f59576a = list;
        this.f59577b = context;
        this.f59578c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f59579d) {
            return this.f59576a.size();
        }
        int size = this.f59576a.size();
        if (size > 3) {
            return 3;
        }
        return size;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f59576a.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        long j;
        if (view == null) {
            view = this.f59578c.inflate(C1528R.C1532layout.ui_item_goods_grid_item, (ViewGroup) null);
        }
        ((GradientDrawable) ((LinearLayout) view.findViewById(C1528R.C1531id.layout_item)).getBackground()).setStroke(1, JCUITemplateUtil.getInstance().gethomeGoodsGridBorderColor());
        ((LinearLayout) view.findViewById(C1528R.C1531id.layout_name)).setBackgroundColor(JCUITemplateUtil.getInstance().getHomeGoodsTitleBackgroundColor());
        TextView textView = (TextView) view.findViewById(C1528R.C1531id.tv_money);
        TextView textView2 = (TextView) view.findViewById(C1528R.C1531id.tv_name);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(C1528R.C1531id.iv_logo);
        JCMallData jCMallData = this.f59576a.get(i);
        textView2.setText(JCCoreHttpInterface.isNull(jCMallData.getName()) ? "/" : jCMallData.getName());
        view.findViewById(C1528R.C1531id.v_divider).setBackgroundColor(JCUITemplateUtil.getInstance().gethomeGoodsGridBorderColor());
        if (jCMallData.getOnlyOne() == 1 || jCMallData.getFixed() == 1) {
            j = jCMallData.getMoney();
        } else if (jCMallData.getList() == null || jCMallData.getList().size() <= 0) {
            textView.setText("/");
            textView.setTextColor(JCUITemplateUtil.getInstance().getHomeGoodsPriceTextColor());
            RequestManager with = Glide.with(this.f59577b);
            with.load("" + jCMallData.getLogo()).apply(new RequestOptions().placeholder(C1528R.C1530drawable.ui_bg_pictureloading_small).error(C1528R.C1530drawable.ui_bg_pictureloading_small)).into(roundedImageView);
            return view;
        } else {
            j = jCMallData.getList().get(0).getPrice();
        }
        textView.setText(JCCoreInterface.integer2Money(j));
        textView.setTextColor(JCUITemplateUtil.getInstance().getHomeGoodsPriceTextColor());
        RequestManager with2 = Glide.with(this.f59577b);
        with2.load("" + jCMallData.getLogo()).apply(new RequestOptions().placeholder(C1528R.C1530drawable.ui_bg_pictureloading_small).error(C1528R.C1530drawable.ui_bg_pictureloading_small)).into(roundedImageView);
        return view;
    }
}
