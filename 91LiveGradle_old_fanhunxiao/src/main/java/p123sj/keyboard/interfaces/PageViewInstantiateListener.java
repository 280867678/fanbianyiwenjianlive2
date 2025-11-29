package p123sj.keyboard.interfaces;

import android.view.View;
import android.view.ViewGroup;
import p123sj.keyboard.data.PageEntity;

/* renamed from: sj.keyboard.interfaces.PageViewInstantiateListener */
public interface PageViewInstantiateListener<T extends PageEntity> {
    View instantiateItem(ViewGroup viewGroup, int i, T t);
}
