package tencent.p731wp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw.v2.api.model.VipType;
import com.qq.ssw.v2.recharge.RechargeTypeView;
import com.qq.ssw6.R;
import java.util.List;
import tencent.p345kb.BaseAdapter;

/* renamed from: tencent.wp.z */
/* loaded from: classes.dex */
public class VipTypeListAdapter extends BaseAdapter<VipType> {

    /* renamed from: b */
    public Context f23926b;

    /* renamed from: c */
    public AbstractC6301a f23927c;

    /* compiled from: VipTypeListAdapter.java */
    /* renamed from: tencent.wp.z$a */
    /* loaded from: classes.dex */
    public interface AbstractC6301a {
        /* renamed from: b */
        void mo1742b(VipType vipType);
    }

    /* compiled from: VipTypeListAdapter.java */
    /* renamed from: tencent.wp.z$b */
    /* loaded from: classes.dex */
    public class C6302b extends RecyclerView.AbstractC0155d0 {

        /* renamed from: a */
        public RechargeTypeView f23928a;

        public C6302b(View view) {
            super(view);
            this.f23928a = (RechargeTypeView) view.findViewById(R.id.root);
        }
    }

    public VipTypeListAdapter(Context context, AbstractC6301a aVar) {
        this.f23926b = context;
        this.f23927c = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onBindViewHolder(RecyclerView.AbstractC0155d0 d0Var, int i) {
        final C6302b bVar = (C6302b) d0Var;
        final VipType vipType = (VipType) this.f12776a.get(i);
        bVar.f23928a.setRechargeTypeModel(vipType);
        bVar.f23928a.setSelected(vipType.isSelected());
        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: tencent.wp.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VipTypeListAdapter.C6302b bVar2 = VipTypeListAdapter.C6302b.this;
                VipType vipType2 = vipType;
                List<T> list = VipTypeListAdapter.this.f12776a;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (((VipType) list.get(i2)).getPayId() != vipType2.getPayId()) {
                        ((VipType) list.get(i2)).setSelected(false);
                    } else {
                        vipType2.setSelected(true);
                    }
                }
                VipTypeListAdapter.AbstractC6301a aVar = VipTypeListAdapter.this.f23927c;
                if (aVar != null) {
                    aVar.mo1742b(vipType2);
                }
                VipTypeListAdapter.this.notifyDataSetChanged();
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public RecyclerView.AbstractC0155d0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C6302b(LayoutInflater.from(this.f23926b).inflate(R.layout.recharge_item, viewGroup, false));
    }
}
