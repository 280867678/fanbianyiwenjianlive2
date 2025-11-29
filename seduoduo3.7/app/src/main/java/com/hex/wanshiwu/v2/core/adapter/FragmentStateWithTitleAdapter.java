package com.hex.wanshiwu.v2.core.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.hex.wanshiwu.v2.nidongde.engine.common.Channel;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.core.adapter.FragmentStateWithTitleAdapter */
/* loaded from: classes2.dex */
public abstract class FragmentStateWithTitleAdapter extends FragmentStateAdapter {

    /* renamed from: k */
    public List<Channel> f29010k;

    public FragmentStateWithTitleAdapter(@NonNull FragmentActivity fragmentActivity, List<Channel> list) {
        super(fragmentActivity);
        this.f29010k = list;
    }

    /* renamed from: i */
    public final String m14652i(int i) {
        return this.f29010k.get(i).m13794b();
    }
}
