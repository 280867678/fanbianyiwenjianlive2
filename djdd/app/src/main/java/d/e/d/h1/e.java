package d.e.d.h1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.dj.RootActivity;
import com.shoujiduoduo.dj.R;
import d.e.d.o;

/* compiled from: BasePageFragment.java */
/* loaded from: classes.dex */
public class e extends c {
    private View.OnClickListener A0 = new a();
    protected TextView v0;
    protected ImageView w0;
    protected ImageView x0;
    protected TextView y0;
    protected q z0;

    /* compiled from: BasePageFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.iv_left_btn) {
                e.this.C0();
            } else if (id == R.id.iv_right_btn || id == R.id.tv_right_btn) {
                e.this.D0();
            }
        }
    }

    private void e(View view) {
        this.v0 = (TextView) view.findViewById(R.id.tv_fragment_title);
        this.v0.setText(this.f0);
        this.w0 = (ImageView) view.findViewById(R.id.iv_left_btn);
        this.w0.setOnClickListener(this.A0);
        A0();
        this.x0 = (ImageView) view.findViewById(R.id.iv_right_btn);
        this.y0 = (TextView) view.findViewById(R.id.tv_right_btn);
        this.x0.setOnClickListener(this.A0);
        this.y0.setOnClickListener(this.A0);
        B0();
        s.a(view);
    }

    protected void A0() {
        this.w0.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void B0() {
    }

    protected void C0() {
        o.b(b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void D0() {
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(z0(), viewGroup, false);
        RootActivity.a(inflate);
        e(inflate);
        d(inflate);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d(View view) {
    }

    protected int z0() {
        return 0;
    }
}
