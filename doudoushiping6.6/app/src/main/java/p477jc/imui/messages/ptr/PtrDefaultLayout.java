package p477jc.imui.messages.ptr;

import android.content.Context;
import android.util.AttributeSet;

/* renamed from: jc.imui.messages.ptr.PtrDefaultLayout */
/* loaded from: classes.dex */
public class PtrDefaultLayout extends PullToRefreshLayout {
    PtrDefaultHeader mPtrDefaultHeader;

    public PtrDefaultLayout(Context context) {
        super(context);
        initViews();
    }

    public PtrDefaultLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initViews();
    }

    public PtrDefaultLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initViews();
    }

    private void initViews() {
        this.mPtrDefaultHeader = new PtrDefaultHeader(getContext());
        setHeaderView(this.mPtrDefaultHeader);
        addPtrUIHandler(this.mPtrDefaultHeader);
    }

    public PtrDefaultHeader getHeader() {
        return this.mPtrDefaultHeader;
    }
}
