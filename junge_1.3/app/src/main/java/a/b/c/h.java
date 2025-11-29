package a.b.c;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class h implements AdapterView.OnItemClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AlertController f37b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AlertController.b f38c;

    public h(AlertController.b bVar, AlertController alertController) {
        this.f38c = bVar;
        this.f37b = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.f38c.n.onClick(this.f37b.f1562b, i);
        if (!this.f38c.o) {
            this.f37b.f1562b.dismiss();
        }
    }
}
