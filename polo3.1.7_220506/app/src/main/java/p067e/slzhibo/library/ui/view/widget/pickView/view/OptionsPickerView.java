package p067e.slzhibo.library.ui.view.widget.pickView.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.pickView.configure.PickerOptions;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.CustomListener;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.OnOptionsSelectChangeListener;

/* renamed from: e.t.a.h.f.k.x.h.b */
/* loaded from: classes2.dex */
public class OptionsPickerView<T> extends BasePickerView implements View.OnClickListener {

    /* renamed from: r */
    public WheelOptions<T> f19855r;

    public OptionsPickerView(PickerOptions aVar) {
        super(aVar.f19766Q);
        this.f19837f = aVar;
        m1901a(aVar.f19766Q);
    }

    /* renamed from: a */
    public final void m1901a(Context context) {
        m1904m();
        m1906j();
        m1908h();
        m1907i();
        CustomListener aVar = this.f19837f.f19786f;
        if (aVar == null) {
            LayoutInflater.from(context).inflate(this.f19837f.f19763N, this.f19834c);
            TextView textView = (TextView) m1922a(R$id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) m1922a(R$id.rv_topbar);
            Button button = (Button) m1922a(R$id.btnSubmit);
            Button button2 = (Button) m1922a(R$id.btnCancel);
            button.setTag("submit");
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            button.setText(TextUtils.isEmpty(this.f19837f.f19767R) ? context.getResources().getString(R$string.fq_btn_sure) : this.f19837f.f19767R);
            button2.setText(TextUtils.isEmpty(this.f19837f.f19768S) ? context.getResources().getString(R$string.fq_btn_cancel) : this.f19837f.f19768S);
            textView.setText(TextUtils.isEmpty(this.f19837f.f19769T) ? "" : this.f19837f.f19769T);
            button.setTextColor(this.f19837f.f19770U);
            button2.setTextColor(this.f19837f.f19771V);
            textView.setTextColor(this.f19837f.f19772W);
            relativeLayout.setBackgroundColor(this.f19837f.f19774Y);
            button.setTextSize(this.f19837f.f19775Z);
            button2.setTextSize(this.f19837f.f19775Z);
            textView.setTextSize(this.f19837f.f19777a0);
        } else {
            aVar.m1943a(LayoutInflater.from(context).inflate(this.f19837f.f19763N, this.f19834c));
        }
        LinearLayout linearLayout = (LinearLayout) m1922a(R$id.optionspicker);
        linearLayout.setBackgroundColor(this.f19837f.f19773X);
        this.f19855r = new WheelOptions<>(linearLayout, this.f19837f.f19808s);
        OnOptionsSelectChangeListener eVar = this.f19837f.f19784e;
        if (eVar != null) {
            this.f19855r.setOptionsSelectChangeListener(eVar);
        }
        this.f19855r.m1865e(this.f19837f.f19779b0);
        this.f19855r.m1874b(this.f19837f.f19801m0);
        this.f19855r.m1871b(this.f19837f.f19803n0);
        WheelOptions<T> dVar = this.f19855r;
        PickerOptions aVar2 = this.f19837f;
        dVar.m1878a(aVar2.f19788g, aVar2.f19790h, aVar2.f19792i);
        WheelOptions<T> dVar2 = this.f19855r;
        PickerOptions aVar3 = this.f19837f;
        dVar2.m1869c(aVar3.f19800m, aVar3.f19802n, aVar3.f19804o);
        WheelOptions<T> dVar3 = this.f19855r;
        PickerOptions aVar4 = this.f19837f;
        dVar3.m1875a(aVar4.f19805p, aVar4.f19806q, aVar4.f19807r);
        this.f19855r.m1881a(this.f19837f.f19797k0);
        m1914b(this.f19837f.f19793i0);
        this.f19855r.m1883a(this.f19837f.f19785e0);
        this.f19855r.m1880a(this.f19837f.f19799l0);
        this.f19855r.m1884a(this.f19837f.f19789g0);
        this.f19855r.m1867d(this.f19837f.f19781c0);
        this.f19855r.m1870c(this.f19837f.f19783d0);
        this.f19855r.m1876a(this.f19837f.f19795j0);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p414x.p422h.BasePickerView
    /* renamed from: k */
    public boolean mo1892k() {
        return this.f19837f.f19791h0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            m1897q();
        } else if (str.equals("cancel") && (onClickListener = this.f19837f.f19780c) != null) {
            onClickListener.onClick(view);
        }
        m1917b();
    }

    /* renamed from: p */
    public final void m1898p() {
        WheelOptions<T> dVar = this.f19855r;
        if (dVar != null) {
            PickerOptions aVar = this.f19837f;
            dVar.m1873b(aVar.f19794j, aVar.f19796k, aVar.f19798l);
        }
    }

    /* renamed from: q */
    public void m1897q() {
        if (this.f19837f.f19776a != null) {
            int[] a = this.f19855r.m1885a();
            this.f19837f.f19776a.mo1939a(a[0], a[1], a[2], this.f19845n);
        }
    }

    /* renamed from: a */
    public void m1900a(List<T> list) {
        m1899a(list, null, null);
    }

    /* renamed from: a */
    public void m1899a(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f19855r.m1877a(list, list2, list3);
        m1898p();
    }
}
