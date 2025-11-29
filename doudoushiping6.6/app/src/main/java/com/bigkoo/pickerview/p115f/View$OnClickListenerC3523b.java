package com.bigkoo.pickerview.p115f;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.C3495R;
import com.bigkoo.pickerview.p112c.C3505a;
import java.util.List;

/* renamed from: com.bigkoo.pickerview.f.b */
/* loaded from: classes2.dex */
public class View$OnClickListenerC3523b<T> extends C3516a implements View.OnClickListener {

    /* renamed from: f */
    private static final String f10527f = "submit";

    /* renamed from: g */
    private static final String f10528g = "cancel";

    /* renamed from: e */
    private C3526d<T> f10529e;

    public View$OnClickListenerC3523b(C3505a aVar) {
        super(aVar.f10444S);
        this.f10506b = aVar;
        m60181a(aVar.f10444S);
    }

    /* renamed from: a */
    private void m60181a(Context context) {
        m60191h();
        m60210a();
        m60202b();
        m60197c();
        if (this.f10506b.f10473h == null) {
            LayoutInflater.from(context).inflate(this.f10506b.f10441P, this.f10505a);
            TextView textView = (TextView) m60209a(C3495R.C3498id.tvTitle);
            RelativeLayout relativeLayout = (RelativeLayout) m60209a(C3495R.C3498id.rv_topbar);
            Button button = (Button) m60209a(C3495R.C3498id.btnSubmit);
            Button button2 = (Button) m60209a(C3495R.C3498id.btnCancel);
            button.setTag(f10527f);
            button2.setTag("cancel");
            button.setOnClickListener(this);
            button2.setOnClickListener(this);
            button.setText(TextUtils.isEmpty(this.f10506b.f10445T) ? context.getResources().getString(C3495R.string.pickerview_submit) : this.f10506b.f10445T);
            button2.setText(TextUtils.isEmpty(this.f10506b.f10446U) ? context.getResources().getString(C3495R.string.pickerview_cancel) : this.f10506b.f10446U);
            textView.setText(TextUtils.isEmpty(this.f10506b.f10447V) ? "" : this.f10506b.f10447V);
            button.setTextColor(this.f10506b.f10448W);
            button2.setTextColor(this.f10506b.f10449X);
            textView.setTextColor(this.f10506b.f10450Y);
            relativeLayout.setBackgroundColor(this.f10506b.f10452aa);
            button.setTextSize(this.f10506b.f10453ab);
            button2.setTextSize(this.f10506b.f10453ab);
            textView.setTextSize(this.f10506b.f10454ac);
        } else {
            this.f10506b.f10473h.m60240a(LayoutInflater.from(context).inflate(this.f10506b.f10441P, this.f10505a));
        }
        LinearLayout linearLayout = (LinearLayout) m60209a(C3495R.C3498id.optionspicker);
        linearLayout.setBackgroundColor(this.f10506b.f10451Z);
        this.f10529e = new C3526d<>(linearLayout, this.f10506b.f10486u);
        if (this.f10506b.f10472g != null) {
            this.f10529e.setOptionsSelectChangeListener(this.f10506b.f10472g);
        }
        this.f10529e.m60156a(this.f10506b.f10455ad);
        this.f10529e.m60132e(this.f10506b.f10466ao);
        this.f10529e.m60133d(this.f10506b.f10467ap);
        this.f10529e.m60150a(this.f10506b.f10474i, this.f10506b.f10475j, this.f10506b.f10476k);
        this.f10529e.m60155a(this.f10506b.f10480o, this.f10506b.f10481p, this.f10506b.f10482q);
        this.f10529e.m60147a(this.f10506b.f10483r, this.f10506b.f10484s, this.f10506b.f10485t);
        this.f10529e.m60154a(this.f10506b.f10464am);
        m60196c(this.f10506b.f10462ak);
        this.f10529e.m60145b(this.f10506b.f10458ag);
        this.f10529e.m60151a(this.f10506b.f10465an);
        this.f10529e.m60157a(this.f10506b.f10460ai);
        this.f10529e.m60135d(this.f10506b.f10456ae);
        this.f10529e.m60139c(this.f10506b.f10457af);
        this.f10529e.m60141b(this.f10506b.f10463al);
    }

    /* renamed from: a */
    public void m60180a(String str) {
        TextView textView = (TextView) m60209a(C3495R.C3498id.tvTitle);
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* renamed from: b */
    public void m60176b(int i) {
        this.f10506b.f10477l = i;
        m60173n();
    }

    /* renamed from: a */
    public void m60183a(int i, int i2) {
        this.f10506b.f10477l = i;
        this.f10506b.f10478m = i2;
        m60173n();
    }

    /* renamed from: a */
    public void m60182a(int i, int i2, int i3) {
        this.f10506b.f10477l = i;
        this.f10506b.f10478m = i2;
        this.f10506b.f10479n = i3;
        m60173n();
    }

    /* renamed from: n */
    private void m60173n() {
        C3526d<T> dVar = this.f10529e;
        if (dVar != null) {
            dVar.m60144b(this.f10506b.f10477l, this.f10506b.f10478m, this.f10506b.f10479n);
        }
    }

    /* renamed from: a */
    public void m60179a(List<T> list) {
        m60177a(list, (List) null, (List) null);
    }

    /* renamed from: a */
    public void m60178a(List<T> list, List<List<T>> list2) {
        m60177a(list, list2, (List) null);
    }

    /* renamed from: a */
    public void m60177a(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f10529e.m60149a(list, list2, list3);
        m60173n();
    }

    /* renamed from: b */
    public void m60175b(List<T> list, List<T> list2, List<T> list3) {
        this.f10529e.m60136c(false);
        this.f10529e.m60142b(list, list2, list3);
        m60173n();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str = (String) view.getTag();
        if (str.equals(f10527f)) {
            m60174m();
        } else if (str.equals("cancel") && this.f10506b.f10470e != null) {
            this.f10506b.f10470e.onClick(view);
        }
        m60193f();
    }

    /* renamed from: m */
    public void m60174m() {
        if (this.f10506b.f10468c != null) {
            int[] b = this.f10529e.m60146b();
            this.f10506b.f10468c.onOptionsSelect(b[0], b[1], b[2], this.f10508d);
        }
    }

    @Override // com.bigkoo.pickerview.p115f.C3516a
    /* renamed from: l */
    public boolean mo60166l() {
        return this.f10506b.f10461aj;
    }
}
