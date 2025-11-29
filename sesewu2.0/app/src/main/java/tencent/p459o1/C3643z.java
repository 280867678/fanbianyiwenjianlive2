package tencent.p459o1;

import android.view.View;
import android.view.ViewGroup;
import com.qq.ssw6.R;
import java.util.ArrayList;

/* compiled from: Visibility.java */
/* renamed from: tencent.o1.z */
/* loaded from: classes.dex */
public class C3643z extends TransitionListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f15414a;

    /* renamed from: b */
    public final /* synthetic */ View f15415b;

    /* renamed from: c */
    public final /* synthetic */ View f15416c;
    public final /* synthetic */ Visibility this$0;

    public C3643z(Visibility a0Var, ViewGroup viewGroup, View view, View view2) {
        this.this$0 = a0Var;
        this.f15414a = viewGroup;
        this.f15415b = view;
        this.f15416c = view2;
    }

    @Override // tencent.p459o1.TransitionListenerAdapter, tencent.p459o1.AbstractC3628h.AbstractC3632d
    /* renamed from: c */
    public void mo6437c(AbstractC3628h hVar) {
        this.f15414a.getOverlay().remove(this.f15415b);
    }

    @Override // tencent.p459o1.TransitionListenerAdapter, tencent.p459o1.AbstractC3628h.AbstractC3632d
    /* renamed from: d */
    public void mo6436d(AbstractC3628h hVar) {
        if (this.f15415b.getParent() == null) {
            this.f15414a.getOverlay().add(this.f15415b);
            return;
        }
        Visibility a0Var = this.this$0;
        int size = a0Var.f15367m.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            a0Var.f15367m.get(size).cancel();
        }
        ArrayList<AbstractC3628h.AbstractC3632d> arrayList = a0Var.f15371q;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) a0Var.f15371q.clone();
            int size2 = arrayList2.size();
            for (int i = 0; i < size2; i++) {
                ((AbstractC3628h.AbstractC3632d) arrayList2.get(i)).mo6476b(a0Var);
            }
        }
    }

    @Override // tencent.p459o1.AbstractC3628h.AbstractC3632d
    /* renamed from: e */
    public void mo6435e(AbstractC3628h hVar) {
        this.f15416c.setTag(R.id.save_overlay_view, null);
        this.f15414a.getOverlay().remove(this.f15415b);
        hVar.mo6454v(this);
    }
}
