package tencent.p302j;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* renamed from: tencent.j.b */
/* loaded from: classes.dex */
public class AlertController implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    public final /* synthetic */ androidx.appcompat.app.AlertController f11003a;
    public final /* synthetic */ AlertController.C0021b this$0;

    public AlertController(AlertController.C0021b bVar, androidx.appcompat.app.AlertController alertController) {
        this.this$0 = bVar;
        this.f11003a = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.this$0.f116l.onClick(this.f11003a.f78b, i);
        if (!this.this$0.f118n) {
            this.f11003a.f78b.dismiss();
        }
    }
}
