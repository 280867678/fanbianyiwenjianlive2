package co.tinode.tindroid;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tindroid.bean.WalletInfoBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class WalletAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f3862a;

    /* renamed from: b */
    public LayoutInflater f3863b;

    /* renamed from: c */
    public List<WalletInfoBean> f3864c = new ArrayList();

    /* renamed from: d */
    public OnWidgetsClickListener f3865d;

    /* loaded from: classes2.dex */
    public class MyOrderViewHolder extends RecyclerView.ViewHolder {
        public LinearLayout layout_myorder;

        public MyOrderViewHolder(View view) {
            super(view);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C1528R.C1531id.layout_myorder);
            this.layout_myorder = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.WalletAdapter.MyOrderViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    MyOrderViewHolder myOrderViewHolder = MyOrderViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = WalletAdapter.this.f3865d;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.OnMyOrderListener(myOrderViewHolder.getAdapterPosition());
                    }
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public interface OnWidgetsClickListener {
        void OnMyOrderListener(int i);

        void OnRecordListener(int i);

        void OnTixianListener(int i);

        void OnZhuanhuanListener(int i);
    }

    /* loaded from: classes2.dex */
    public class YuerViewHolder extends RecyclerView.ViewHolder {
        public Button btn_bill;
        public Button btn_zhuanhuan;
        public LinearLayout layout_tixian;
        public TextView tv_balance;
        public TextView tv_name;
        public TextView tv_title;

        public YuerViewHolder(View view) {
            super(view);
            this.tv_title = (TextView) view.findViewById(C1528R.C1531id.tv_title);
            this.tv_name = (TextView) view.findViewById(C1528R.C1531id.tv_name);
            this.tv_balance = (TextView) view.findViewById(C1528R.C1531id.tv_balance);
            this.layout_tixian = (LinearLayout) view.findViewById(C1528R.C1531id.layout_tixian);
            this.btn_zhuanhuan = (Button) view.findViewById(C1528R.C1531id.btn_zhuanhuan);
            this.btn_bill = (Button) view.findViewById(C1528R.C1531id.btn_bill);
            this.layout_tixian.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.WalletAdapter.YuerViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    YuerViewHolder yuerViewHolder = YuerViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = WalletAdapter.this.f3865d;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.OnTixianListener(yuerViewHolder.getAdapterPosition());
                    }
                }
            });
            this.btn_zhuanhuan.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.WalletAdapter.YuerViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    YuerViewHolder yuerViewHolder = YuerViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = WalletAdapter.this.f3865d;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.OnZhuanhuanListener(yuerViewHolder.getAdapterPosition());
                    }
                }
            });
            this.btn_bill.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.WalletAdapter.YuerViewHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    YuerViewHolder yuerViewHolder = YuerViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = WalletAdapter.this.f3865d;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.OnRecordListener(yuerViewHolder.getAdapterPosition());
                    }
                }
            });
        }
    }

    public WalletAdapter(Context context, OnWidgetsClickListener onWidgetsClickListener) {
        this.f3862a = context;
        this.f3863b = LayoutInflater.from(context);
        this.f3865d = onWidgetsClickListener;
    }

    /* renamed from: a */
    public WalletInfoBean m68516a(int i) {
        List<WalletInfoBean> list = this.f3864c;
        if (list == null || i > list.size()) {
            return null;
        }
        return this.f3864c.get(i);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WalletInfoBean> list = this.f3864c;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f3864c.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0070, code lost:
        if ((r6 instanceof android.graphics.drawable.GradientDrawable) != false) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r5, int r6) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof co.tinode.tindroid.WalletAdapter.YuerViewHolder
            if (r0 == 0) goto Lc3
            co.tinode.tindroid.WalletAdapter$YuerViewHolder r5 = (co.tinode.tindroid.WalletAdapter.YuerViewHolder) r5
            if (r6 != 0) goto Lc
            android.widget.TextView r0 = r5.tv_title
            r1 = 0
            goto L10
        Lc:
            android.widget.TextView r0 = r5.tv_title
            r1 = 8
        L10:
            r0.setVisibility(r1)
            co.tinode.tindroid.bean.WalletInfoBean r6 = r4.m68516a(r6)
            android.widget.TextView r0 = r5.tv_name
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = ""
            r1.append(r2)
            java.lang.String r3 = r6.getName()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.setText(r1)
            java.lang.String r6 = r6.getBalance()
            long r0 = java.lang.Long.parseLong(r6)
            android.widget.TextView r6 = r5.tv_balance
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r0 = co.tinode.tinodesdk.JCCoreInterface.integer2Currency(r0)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r6.setText(r0)
            android.widget.LinearLayout r6 = r5.layout_tixian
            android.graphics.drawable.Drawable r6 = r6.getBackground()
            boolean r0 = r6 instanceof android.graphics.drawable.GradientDrawable
            r1 = 21
            if (r0 == 0) goto L5e
            goto L72
        L5e:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L80
            boolean r0 = r6 instanceof android.graphics.drawable.RippleDrawable
            if (r0 == 0) goto L80
            android.graphics.drawable.RippleDrawable r6 = (android.graphics.drawable.RippleDrawable) r6
            int r0 = co.tinode.tindroid.C1528R.C1531id.id_source
            android.graphics.drawable.Drawable r6 = r6.findDrawableByLayerId(r0)
            boolean r0 = r6 instanceof android.graphics.drawable.GradientDrawable
            if (r0 == 0) goto L80
        L72:
            android.graphics.drawable.GradientDrawable r6 = (android.graphics.drawable.GradientDrawable) r6
            co.tinode.tindroid.JCUITemplateUtil r0 = co.tinode.tindroid.JCUITemplateUtil.getInstance()
            int r0 = r0.getThemeColor()
            r2 = 2
            r6.setStroke(r2, r0)
        L80:
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 >= r1) goto Lc5
            android.widget.Button r6 = r5.btn_zhuanhuan
            co.tinode.tindroid.JCUITemplateUtil r0 = co.tinode.tindroid.JCUITemplateUtil.getInstance()
            int r0 = r0.getThemeButtonBg()
            r6.setBackgroundResource(r0)
            android.widget.Button r6 = r5.btn_zhuanhuan
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            r0 = 1108344832(0x42100000, float:36.0)
            if (r6 == 0) goto La4
            android.content.Context r1 = r4.f3862a
            float r1 = co.tinode.tinodesdk.basic.JCUtil.dp2px(r1, r0)
            int r1 = (int) r1
            r6.height = r1
        La4:
            android.widget.Button r6 = r5.btn_bill
            co.tinode.tindroid.JCUITemplateUtil r1 = co.tinode.tindroid.JCUITemplateUtil.getInstance()
            int r1 = r1.getThemeButtonBg()
            r6.setBackgroundResource(r1)
            android.widget.Button r5 = r5.btn_bill
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            if (r5 == 0) goto Lc5
            android.content.Context r6 = r4.f3862a
            float r6 = co.tinode.tinodesdk.basic.JCUtil.dp2px(r6, r0)
            int r6 = (int) r6
            r5.height = r6
            goto Lc5
        Lc3:
            boolean r5 = r5 instanceof co.tinode.tindroid.WalletAdapter.MyOrderViewHolder
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.WalletAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new YuerViewHolder(this.f3863b.inflate(C1528R.C1532layout.ui_item_yuer, viewGroup, false));
        }
        if (i != 1) {
            return null;
        }
        return new MyOrderViewHolder(this.f3863b.inflate(C1528R.C1532layout.ui_item_myorder, viewGroup, false));
    }
}
