package tencent.p379le;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p410me.ComicChapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.le.a */
/* loaded from: classes.dex */
public final class ComicChapterAdapter extends BaseQuickAdapter<ComicChapter, BaseViewHolder> implements AbstractC0809c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicChapterAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, ComicChapter aVar) {
        ComicChapter aVar2 = aVar;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(aVar2, "item");
        baseViewHolder.setText(R.id.comic_chapter_title, aVar2.f13748a);
    }
}
