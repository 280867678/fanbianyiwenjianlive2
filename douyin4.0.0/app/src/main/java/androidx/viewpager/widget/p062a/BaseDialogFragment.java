package androidx.viewpager.widget.p062a;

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
    View f9310a;

    /* renamed from: b */
    Context f9311b;

    /* renamed from: c */
    private boolean f9312c;

    /* renamed from: d */
    private boolean f9313d;

    /* renamed from: a */
    public View m35075a(ViewGroup viewGroup, int i) {
        this.f9311b = getActivity();
        this.f9310a = LayoutInflater.from(this.f9311b).inflate(i, viewGroup, false);
        return this.f9310a;
    }

    /* renamed from: a */
    public <T extends View> T m35076a(int i) {
        View view = this.f9310a;
        if (view == null) {
            return null;
        }
        return (T) view.findViewById(i);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        this.f9312c = false;
        this.f9313d = true;
        FragmentTransaction a = gVar.mo37677a();
        a.m37523a(this, str);
        a.mo37503h();
    }
}
