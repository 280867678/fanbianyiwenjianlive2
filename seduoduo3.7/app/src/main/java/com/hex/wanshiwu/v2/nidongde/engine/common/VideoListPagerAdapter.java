package com.hex.wanshiwu.v2.nidongde.engine.common;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.hex.wanshiwu.v2.core.adapter.FragmentStateWithTitleAdapter;
import com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListFragmentV2;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.common.VideoListPagerAdapter */
/* loaded from: classes2.dex */
public class VideoListPagerAdapter extends FragmentStateWithTitleAdapter {

    /* renamed from: l */
    public final String f29602l = "";

    /* renamed from: m */
    public String f29603m;

    public VideoListPagerAdapter(@NonNull FragmentActivity fragmentActivity, List<Channel> list, String str) {
        super(fragmentActivity, list);
        this.f29603m = "";
        this.f29603m = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f29010k.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    /* renamed from: f */
    public Fragment mo9246f(int i) {
        return VideoListFragmentV2.m10761a(this.f29010k.get(i).m13794b(), this.f29010k.get(i).m13795a(), this.f29603m, 0, true, false, false, "", false);
    }
}
