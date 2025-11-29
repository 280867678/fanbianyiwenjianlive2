package androidx.viewpager.widget.b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.b;
import androidx.fragment.app.g;
import androidx.fragment.app.m;

/* compiled from: BaseDialogFragment.java */
/* loaded from: classes.dex */
public class a extends b {
    View o0;
    Context p0;
    private boolean q0;
    private boolean r0;

    public View getRootView(ViewGroup viewGroup, int i) {
        this.p0 = getActivity();
        this.o0 = LayoutInflater.from(this.p0).inflate(i, viewGroup, false);
        return this.o0;
    }

    public <T extends View> T obtainView(int i) {
        View view = this.o0;
        if (view == null) {
            return null;
        }
        return (T) view.findViewById(i);
    }

    @Override // androidx.fragment.app.b
    public void show(g gVar, String str) {
        this.q0 = false;
        this.r0 = true;
        m a2 = gVar.a();
        a2.a(this, str);
        a2.g();
    }
}
