package p477jc.chatinput.emoji.listener;

import android.view.ViewGroup;
import p477jc.chatinput.emoji.adapter.EmoticonsAdapter;

/* renamed from: jc.chatinput.emoji.listener.EmoticonDisplayListener */
/* loaded from: classes.dex */
public interface EmoticonDisplayListener<T> {
    void onBindView(int i, ViewGroup viewGroup, EmoticonsAdapter.ViewHolder viewHolder, T t, boolean z);
}
