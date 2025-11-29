package tencent.p191fc;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.qq.ssw6.R;

/* compiled from: SingleFragmentWithToolBarActivity.java */
/* renamed from: tencent.fc.m */
/* loaded from: classes.dex */
public abstract class AbstractActivityC1951m<T extends BaseFragment> extends SingleFragmentActivity<T> {

    /* renamed from: o */
    public ImageView f9203o;

    /* renamed from: p */
    public TextView f9204p;

    /* renamed from: q */
    public TextView f9205q;

    /* renamed from: r */
    public FrameLayout f9206r;

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: A */
    public int mo8579A() {
        return R.layout.activity_single_fragment_with_tool_bar;
    }

    /* renamed from: C */
    public abstract void mo8578C(FrameLayout frameLayout, ImageView imageView, TextView textView);

    /* renamed from: D */
    public String mo8577D() {
        return "";
    }

    @Override // tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.app_bar);
        this.f9206r = frameLayout;
        this.f9203o = (ImageView) frameLayout.findViewById(R.id.nav_back);
        this.f9204p = (TextView) this.f9206r.findViewById(R.id.nav_title);
        this.f9205q = (TextView) this.f9206r.findViewById(R.id.nav_title_right);
        this.f9203o.setOnClickListener(new SingleFragmentWithToolBarActivity(this));
        this.f9204p.setText(mo8577D());
        mo8578C(this.f9206r, this.f9203o, this.f9204p);
    }
}
