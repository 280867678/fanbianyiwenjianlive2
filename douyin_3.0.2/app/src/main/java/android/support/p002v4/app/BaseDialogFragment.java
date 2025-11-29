package android.support.p002v4.app;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

/* renamed from: android.support.v4.app.BaseDialogFragment */
/* loaded from: classes.dex */
public class BaseDialogFragment extends DialogFragment {
    Context mContext;
    private boolean mDismissed;
    private boolean mShownByMe;
    View rootView;

    public View getRootView(ViewGroup viewGroup, int i) {
        this.mContext = getActivity();
        this.rootView = LayoutInflater.from(this.mContext).inflate(i, viewGroup, false);
        return this.rootView;
    }

    public <T extends View> T obtainView(int i) {
        View view = this.rootView;
        if (view == null) {
            return null;
        }
        return (T) view.findViewById(i);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        FragmentTransaction a = gVar.mo33999a();
        a.m33845a(this, str);
        a.mo33825h();
    }
}
