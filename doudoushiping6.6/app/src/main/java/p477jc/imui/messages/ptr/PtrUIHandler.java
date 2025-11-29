package p477jc.imui.messages.ptr;

/* renamed from: jc.imui.messages.ptr.PtrUIHandler */
/* loaded from: classes.dex */
public interface PtrUIHandler {
    void onUIPositionChange(PullToRefreshLayout pullToRefreshLayout, boolean z, byte b, PtrIndicator ptrIndicator);

    void onUIRefreshBegin(PullToRefreshLayout pullToRefreshLayout);

    void onUIRefreshComplete(PullToRefreshLayout pullToRefreshLayout);

    void onUIRefreshPrepare(PullToRefreshLayout pullToRefreshLayout);

    void onUIReset(PullToRefreshLayout pullToRefreshLayout);
}
