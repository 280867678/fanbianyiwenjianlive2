package a.b.c;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class e implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f29b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f30c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AlertController f31d;

    public e(AlertController alertController, View view, View view2) {
        this.f31d = alertController;
        this.f29b = view;
        this.f30c = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.c(this.f31d.A, this.f29b, this.f30c);
    }
}
