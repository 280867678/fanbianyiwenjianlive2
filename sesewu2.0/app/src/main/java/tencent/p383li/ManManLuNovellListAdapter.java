package tencent.p383li;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuNovel;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.li.o */
/* loaded from: classes.dex */
public final class ManManLuNovellListAdapter extends BaseQuickAdapter<ManManLuNovel, BaseViewHolder> implements AbstractC0809c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManManLuNovellListAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, ManManLuNovel manManLuNovel) {
        ManManLuNovel manManLuNovel2 = manManLuNovel;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(manManLuNovel2, "item");
        baseViewHolder.setText(R.id.novel_title, manManLuNovel2.getTitle());
        baseViewHolder.setText(R.id.novel_desc, manManLuNovel2.getDesc());
    }
}
