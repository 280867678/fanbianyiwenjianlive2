package p477jc.chatinput.emoji.listener;

import android.view.View;
import android.view.ViewGroup;
import p477jc.chatinput.emoji.data.PageEntity;

/* renamed from: jc.chatinput.emoji.listener.PageViewInstantiateListener */
/* loaded from: classes.dex */
public interface PageViewInstantiateListener<T extends PageEntity> {
    View instantiateItem(ViewGroup viewGroup, int i, T t);
}
