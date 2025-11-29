package android.support.v4.app;

public class InternalFragment extends DialogFragment {
    public int getContainerId() {
        return this.mContainerId;
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.DialogFragment
    public void dismissInternal(boolean z) {
        super.dismissInternal(z);
    }
}
