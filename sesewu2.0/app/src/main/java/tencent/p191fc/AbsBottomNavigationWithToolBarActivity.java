package tencent.p191fc;

import android.view.View;

/* renamed from: tencent.fc.e */
/* loaded from: classes.dex */
public class AbsBottomNavigationWithToolBarActivity implements View.OnClickListener {
    public final /* synthetic */ AbstractActivityC1950f this$0;

    public AbsBottomNavigationWithToolBarActivity(AbstractActivityC1950f fVar) {
        this.this$0 = fVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.this$0.finish();
    }
}
