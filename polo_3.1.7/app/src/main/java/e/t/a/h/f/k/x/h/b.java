package e.t.a.h.f.k.x.h;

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
import e.t.a.h.f.k.x.c.a;
import e.t.a.h.f.k.x.d.e;
import java.util.List;

/* compiled from: OptionsPickerView.java */
/* loaded from: classes2.dex */
public class b<T> extends a implements View.OnClickListener {
    public d<T> r;

    public b(a aVar) {
        super(aVar.Q);
        this.f13699f = aVar;
        a(aVar.Q);
    }

    public final void a(Context context) {
        m();
        j();
        h();
        i();
        e.t.a.h.f.k.x.d.a aVar = this.f13699f.f13674f;
        if (aVar == null) {
            LayoutInflater.from(context).inflate(this.f13699f.N, this.f13696c);
            TextView textView = (TextView) a(R$id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) a(R$id.rv_topbar);
            Button button = (Button) a(R$id.btnSubmit);
            Button button2 = (Button) a(R$id.btnCancel);
            button.setTag("submit");
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            button.setText(TextUtils.isEmpty(this.f13699f.R) ? context.getResources().getString(R$string.fq_btn_sure) : this.f13699f.R);
            button2.setText(TextUtils.isEmpty(this.f13699f.S) ? context.getResources().getString(R$string.fq_btn_cancel) : this.f13699f.S);
            textView.setText(TextUtils.isEmpty(this.f13699f.T) ? "" : this.f13699f.T);
            button.setTextColor(this.f13699f.U);
            button2.setTextColor(this.f13699f.V);
            textView.setTextColor(this.f13699f.W);
            relativeLayout.setBackgroundColor(this.f13699f.Y);
            button.setTextSize(this.f13699f.Z);
            button2.setTextSize(this.f13699f.Z);
            textView.setTextSize(this.f13699f.a0);
        } else {
            aVar.a(LayoutInflater.from(context).inflate(this.f13699f.N, this.f13696c));
        }
        LinearLayout linearLayout = (LinearLayout) a(R$id.optionspicker);
        linearLayout.setBackgroundColor(this.f13699f.X);
        this.r = new d<>(linearLayout, this.f13699f.s);
        e eVar = this.f13699f.f13673e;
        if (eVar != null) {
            this.r.setOptionsSelectChangeListener(eVar);
        }
        this.r.e(this.f13699f.b0);
        this.r.b(this.f13699f.m0);
        this.r.b(this.f13699f.n0);
        d<T> dVar = this.r;
        a aVar2 = this.f13699f;
        dVar.a(aVar2.f13675g, aVar2.f13676h, aVar2.f13677i);
        d<T> dVar2 = this.r;
        a aVar3 = this.f13699f;
        dVar2.c(aVar3.m, aVar3.n, aVar3.o);
        d<T> dVar3 = this.r;
        a aVar4 = this.f13699f;
        dVar3.a(aVar4.p, aVar4.q, aVar4.r);
        this.r.a(this.f13699f.k0);
        b(this.f13699f.i0);
        this.r.a(this.f13699f.e0);
        this.r.a(this.f13699f.l0);
        this.r.a(this.f13699f.g0);
        this.r.d(this.f13699f.c0);
        this.r.c(this.f13699f.d0);
        this.r.a(this.f13699f.j0);
    }

    @Override // e.t.a.h.f.k.x.h.a
    public boolean k() {
        return this.f13699f.h0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            q();
        } else if (str.equals("cancel") && (onClickListener = this.f13699f.f13671c) != null) {
            onClickListener.onClick(view);
        }
        b();
    }

    public final void p() {
        d<T> dVar = this.r;
        if (dVar != null) {
            a aVar = this.f13699f;
            dVar.b(aVar.j, aVar.k, aVar.l);
        }
    }

    public void q() {
        if (this.f13699f.f13669a != null) {
            int[] a2 = this.r.a();
            this.f13699f.f13669a.a(a2[0], a2[1], a2[2], this.n);
        }
    }

    public void a(List<T> list) {
        a(list, null, null);
    }

    public void a(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.r.a(list, list2, list3);
        p();
    }
}
