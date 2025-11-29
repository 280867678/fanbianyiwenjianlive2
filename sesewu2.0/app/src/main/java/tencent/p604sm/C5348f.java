package tencent.p604sm;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;

/* compiled from: VideoDetailsActivityV2.java */
/* renamed from: tencent.sm.f */
/* loaded from: classes.dex */
public class C5348f extends RecyclerView.AbstractC0178t {

    /* renamed from: a */
    public final /* synthetic */ StaggeredGridLayoutManager f20358a;

    public C5348f(VideoDetailsActivityV2 videoDetailsActivityV2, StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f20358a = staggeredGridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0178t
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0178t
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f20358a;
        staggeredGridLayoutManager.f1079m.m12171b();
        staggeredGridLayoutManager.requestLayout();
    }
}
