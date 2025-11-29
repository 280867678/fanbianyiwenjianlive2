package p477jc.chatinput.emoji.data;

import android.view.View;
import android.view.ViewGroup;
import p477jc.chatinput.emoji.data.PageEntity;
import p477jc.chatinput.emoji.listener.PageViewInstantiateListener;

/* renamed from: jc.chatinput.emoji.data.PageEntity */
/* loaded from: classes.dex */
public class PageEntity<T extends PageEntity> implements PageViewInstantiateListener<T> {
    protected PageViewInstantiateListener mPageViewInstantiateListener;
    protected View mRootView;

    public void setIPageViewInstantiateItem(PageViewInstantiateListener pageViewInstantiateListener) {
        this.mPageViewInstantiateListener = pageViewInstantiateListener;
    }

    public View getRootView() {
        return this.mRootView;
    }

    public void setRootView(View view) {
        this.mRootView = view;
    }

    public PageEntity() {
    }

    public PageEntity(View view) {
        this.mRootView = view;
    }

    @Override // p477jc.chatinput.emoji.listener.PageViewInstantiateListener
    public View instantiateItem(ViewGroup viewGroup, int i, T t) {
        PageViewInstantiateListener pageViewInstantiateListener = this.mPageViewInstantiateListener;
        if (pageViewInstantiateListener != null) {
            return pageViewInstantiateListener.instantiateItem(viewGroup, i, this);
        }
        return getRootView();
    }
}
