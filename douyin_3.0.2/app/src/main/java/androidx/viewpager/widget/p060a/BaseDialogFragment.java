package androidx.viewpager.widget.p060a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

/* renamed from: androidx.viewpager.widget.a.a */
/* loaded from: classes.dex */
public class BaseDialogFragment extends DialogFragment {

    /* renamed from: a */
    View f7924a;

    /* renamed from: b */
    Context f7925b;

    /* renamed from: c */
    private boolean f7926c;

    /* renamed from: d */
    private boolean f7927d;

    /* renamed from: a */
    public View m31090a(ViewGroup viewGroup, int i) {
        this.f7925b = getActivity();
        this.f7924a = LayoutInflater.from(this.f7925b).inflate(i, viewGroup, false);
        return this.f7924a;
    }

    /* renamed from: a */
    public <T extends View> T m31091a(int i) {
        View view = this.f7924a;
        if (view == null) {
            return null;
        }
        return (T) view.findViewById(i);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        this.f7926c = false;
        this.f7927d = true;
        FragmentTransaction a = gVar.mo33999a();
        a.m33845a(this, str);
        a.mo33825h();
    }
}
