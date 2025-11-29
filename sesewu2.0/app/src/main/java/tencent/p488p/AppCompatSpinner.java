package tencent.p488p;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.appcompat.widget.AppCompatSpinner;
import tencent.p457o.ShowableListMenu;

/* renamed from: tencent.p.m */
/* loaded from: classes.dex */
public class AppCompatSpinner extends ForwardingListener {

    /* renamed from: j */
    public final /* synthetic */ AppCompatSpinner.C0047d f16740j;
    public final /* synthetic */ androidx.appcompat.widget.AppCompatSpinner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatSpinner(androidx.appcompat.widget.AppCompatSpinner appCompatSpinner, View view, AppCompatSpinner.C0047d dVar) {
        super(view);
        this.this$0 = appCompatSpinner;
        this.f16740j = dVar;
    }

    @Override // tencent.p488p.ForwardingListener
    /* renamed from: b */
    public ShowableListMenu mo5075b() {
        return this.f16740j;
    }

    @Override // tencent.p488p.ForwardingListener
    @SuppressLint({"SyntheticAccessor"})
    /* renamed from: c */
    public boolean mo5074c() {
        if (this.this$0.getInternalPopup().isShowing()) {
            return true;
        }
        this.this$0.m12517b();
        return true;
    }
}
