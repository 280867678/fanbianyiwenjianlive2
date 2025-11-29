package tencent.p191fc;

import android.view.View;

/* renamed from: tencent.fc.l */
/* loaded from: classes.dex */
public class SingleFragmentWithToolBarActivity implements View.OnClickListener {
    public final /* synthetic */ AbstractActivityC1951m this$0;

    public SingleFragmentWithToolBarActivity(AbstractActivityC1951m mVar) {
        this.this$0 = mVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.this$0.finish();
    }
}
