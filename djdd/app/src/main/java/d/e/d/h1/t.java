package d.e.d.h1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.shoujiduoduo.dj.R;

/* compiled from: SingleNetPage.java */
/* loaded from: classes.dex */
public class t extends m {
    private TextView S0;
    protected String T0;
    protected ImageView U0;
    protected ImageView V0;
    protected q W0;
    protected boolean X0 = true;
    private View.OnClickListener Y0 = new a();

    /* compiled from: SingleNetPage.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.iv_left_btn) {
                t.this.F0();
            } else if (id == R.id.iv_right_btn) {
                t.this.G0();
            }
        }
    }

    private void e(View view) {
        this.S0 = (TextView) view.findViewById(R.id.tv_fragment_title);
        this.S0.setText(this.T0);
        this.U0 = (ImageView) view.findViewById(R.id.iv_left_btn);
        this.U0.setOnClickListener(this.Y0);
        C0();
        this.V0 = (ImageView) view.findViewById(R.id.iv_right_btn);
        this.V0.setOnClickListener(this.Y0);
        D0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void C0() {
    }

    @Override // d.e.d.h1.m
    protected void D0() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void F0() {
    }

    @Override // d.e.d.h1.m
    protected void G0() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void c(String str) {
        this.S0.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void d(View view) {
        if (this.X0) {
            e(view);
        }
    }
}
