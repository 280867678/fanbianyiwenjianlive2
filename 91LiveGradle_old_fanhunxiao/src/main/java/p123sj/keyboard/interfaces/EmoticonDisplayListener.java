package p123sj.keyboard.interfaces;

import android.view.ViewGroup;
import p123sj.keyboard.adpater.EmoticonsAdapter;

/* renamed from: sj.keyboard.interfaces.EmoticonDisplayListener */
public interface EmoticonDisplayListener<T> {
    void onBindView(int i, ViewGroup viewGroup, EmoticonsAdapter.ViewHolder viewHolder, T t, boolean z);
}
