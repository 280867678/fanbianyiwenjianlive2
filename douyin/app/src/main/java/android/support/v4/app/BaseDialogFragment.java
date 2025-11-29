package android.support.v4.app;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.b;
import androidx.fragment.app.g;
import androidx.fragment.app.m;

/* loaded from: classes.dex */
public class BaseDialogFragment extends b {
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

    @Override // androidx.fragment.app.b
    public void show(g gVar, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        m a2 = gVar.a();
        a2.a(this, str);
        a2.g();
    }
}
