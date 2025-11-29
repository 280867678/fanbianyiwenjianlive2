package a.b.c;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class g implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f34b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f35c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AlertController f36d;

    public g(AlertController alertController, View view, View view2) {
        this.f36d = alertController;
        this.f34b = view;
        this.f35c = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.c(this.f36d.f1567g, this.f34b, this.f35c);
    }
}
