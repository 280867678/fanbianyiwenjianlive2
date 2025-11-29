package p477jc.mall.p483a;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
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

/* renamed from: jc.mall.a.b */
/* loaded from: classes.dex */
public class C18968b extends BaseAdapter {

    /* renamed from: a */
    public List<JCMallData> f59580a;

    /* renamed from: b */
    public Context f59581b;

    /* renamed from: c */
    public LayoutInflater f59582c;

    public C18968b(List<JCMallData> list, Context context) {
        this.f59580a = list;
        this.f59581b = context;
        this.f59582c = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f59580a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.f59580a.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        long j;
        if (view == null) {
            view = this.f59582c.inflate(C1528R.C1532layout.ui_item_goods_horiscroll_item, (ViewGroup) null);
        }
        TextView textView = (TextView) view.findViewById(C1528R.C1531id.tv_title);
        TextView textView2 = (TextView) view.findViewById(C1528R.C1531id.tv_money);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(C1528R.C1531id.iv_logo);
        JCMallData jCMallData = this.f59580a.get(i);
        textView.setText(JCCoreHttpInterface.isNull(jCMallData.getName()) ? "/" : jCMallData.getName());
        if (jCMallData.getOnlyOne() == 1 || jCMallData.getFixed() == 1) {
            j = jCMallData.getMoney();
        } else if (jCMallData.getList() == null || jCMallData.getList().size() <= 0) {
            textView2.setText("/");
            ((GradientDrawable) textView2.getBackground()).setColor(JCUITemplateUtil.getInstance().getThemeColor());
            RequestManager with = Glide.with(this.f59581b);
            with.load("" + jCMallData.getLogo()).apply(new RequestOptions().placeholder(C1528R.C1530drawable.ui_bg_pictureloading_small).error(C1528R.C1530drawable.ui_bg_pictureloading_small)).into(roundedImageView);
            return view;
        } else {
            j = jCMallData.getList().get(0).getPrice();
        }
        textView2.setText(JCCoreInterface.integer2Money(j));
        ((GradientDrawable) textView2.getBackground()).setColor(JCUITemplateUtil.getInstance().getThemeColor());
        RequestManager with2 = Glide.with(this.f59581b);
        with2.load("" + jCMallData.getLogo()).apply(new RequestOptions().placeholder(C1528R.C1530drawable.ui_bg_pictureloading_small).error(C1528R.C1530drawable.ui_bg_pictureloading_small)).into(roundedImageView);
        return view;
    }
}
