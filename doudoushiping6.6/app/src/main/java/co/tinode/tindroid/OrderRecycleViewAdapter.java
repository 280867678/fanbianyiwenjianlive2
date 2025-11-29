package co.tinode.tindroid;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.FooterHolder;
import co.tinode.tinodesdk.basic.roundedimageview.RoundedImageView;
import co.tinode.tinodesdk.model.JCMyOrderData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class OrderRecycleViewAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f3812a;

    /* renamed from: b */
    public LayoutInflater f3813b;

    /* renamed from: c */
    public List<Object> f3814c = new ArrayList();

    /* renamed from: d */
    public OnCopyListener f3815d;

    /* renamed from: e */
    public OnWidgetsClickListener f3816e;

    /* renamed from: f */
    public OnWidgetsClickListener f3817f;

    /* renamed from: g */
    public OnWidgetsClickListener f3818g;

    /* renamed from: h */
    public FooterData f3819h;

    /* loaded from: classes2.dex */
    public interface OnCopyListener {
        void onCopy(String str);
    }

    /* loaded from: classes2.dex */
    public interface OnWidgetsClickListener {
        void onWidgetsClick(int i);
    }

    /* loaded from: classes2.dex */
    public class OrderViewHolder extends RecyclerView.ViewHolder {
        public RoundedImageView iv_logo;
        public LinearLayout layout_cancle;
        public LinearLayout layout_item;
        public TextView tv_cancle;
        public TextView tv_copy;
        public TextView tv_enter;
        public TextView tv_orderno;
        public TextView tv_payprice;
        public TextView tv_price;
        public TextView tv_status;
        public TextView tv_title;
        public TextView tv_unread;

        /* JADX WARN: Code restructure failed: missing block: B:14:0x00de, code lost:
            if ((r5 instanceof android.graphics.drawable.GradientDrawable) != false) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public OrderViewHolder(android.view.View r5) {
            /*
                Method dump skipped, instructions count: 249
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.OrderRecycleViewAdapter.OrderViewHolder.<init>(co.tinode.tindroid.OrderRecycleViewAdapter, android.view.View):void");
        }
    }

    public OrderRecycleViewAdapter(Context context) {
        this.f3812a = context;
        this.f3813b = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public Object m68524a(int i) {
        List<Object> list = this.f3814c;
        if (list != null && i <= list.size()) {
            try {
                return this.f3814c.get(i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m68523a(String str) {
        List<Object> list;
        if (!(JCCoreHttpInterface.isNull(str) || (list = this.f3814c) == null || list.size() < 1)) {
            for (int i = 0; i < this.f3814c.size(); i++) {
                if (str.equals("" + ((JCMyOrderData) this.f3814c.get(i)).getId())) {
                    notifyItemChanged(i);
                    return;
                }
            }
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.f3814c;
        int i = 0;
        if (list == null || list.size() < 1) {
            return 0;
        }
        int size = this.f3814c.size();
        if (this.f3819h != null) {
            i = 1;
        }
        return size + i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i < this.f3814c.size() ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ca  */
    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.p022v7.widget.RecyclerView.ViewHolder r11, int r12) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.OrderRecycleViewAdapter.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new OrderViewHolder(this.f3813b.inflate(C1528R.C1532layout.ui_item_order, viewGroup, false));
        }
        if (i != 1) {
            return null;
        }
        return new FooterHolder(this.f3813b.inflate(C1528R.C1532layout.ui_layout_footer, viewGroup, false));
    }
}
