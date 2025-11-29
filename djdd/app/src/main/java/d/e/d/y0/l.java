package d.e.d.y0;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.duoduo.data.model.w;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.b;

/* compiled from: WithdrawCashListAdapter.java */
/* loaded from: classes.dex */
public class l extends b<w> {

    /* compiled from: WithdrawCashListAdapter.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        TextView f9290a;

        /* renamed from: b  reason: collision with root package name */
        TextView f9291b;

        /* renamed from: c  reason: collision with root package name */
        TextView f9292c;

        /* renamed from: d  reason: collision with root package name */
        TextView f9293d;

        /* renamed from: e  reason: collision with root package name */
        TextView f9294e;

        /* renamed from: f  reason: collision with root package name */
        TextView f9295f;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_withdraw_cash, viewGroup, false);
            aVar = new a();
            aVar.f9290a = (TextView) view.findViewById(R.id.list_wc_time);
            aVar.f9291b = (TextView) view.findViewById(R.id.list_wc_state);
            aVar.f9292c = (TextView) view.findViewById(R.id.list_wc_amount);
            aVar.f9293d = (TextView) view.findViewById(R.id.list_wc_real_amount);
            aVar.f9294e = (TextView) view.findViewById(R.id.list_wc_handling_fee);
            aVar.f9295f = (TextView) view.findViewById(R.id.list_wc_msg);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
        }
        aVar.f9295f.setVisibility(8);
        w item = getItem(i2);
        if (item == null) {
            return null;
        }
        aVar.f9290a.setText(item.f3733f);
        int i3 = item.f3736i;
        if (i3 == 0) {
            aVar.f9291b.setText("已到账");
        } else if (i3 == 1) {
            aVar.f9291b.setText("审核中");
        } else if (i3 == 2) {
            aVar.f9291b.setText("失败");
            aVar.f9295f.setVisibility(0);
            aVar.f9295f.setText(item.f3734g);
        }
        if (item.f3729b == 0) {
            item.f3729b = item.f3728a;
        }
        aVar.f9292c.setText(String.format(k0.b((int) R.string.withdraw_amount), Integer.valueOf(item.f3728a)));
        aVar.f9293d.setText(String.format(k0.b((int) R.string.withdraw_real_amount), Integer.valueOf(item.f3729b)));
        aVar.f9294e.setText(String.format(k0.b((int) R.string.withdraw_handling_fee), Integer.valueOf(item.f3730c)));
        return view;
    }
}
