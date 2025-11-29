package tencent.p290ii;

import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import com.qq.ssw6.R;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ii.m */
/* loaded from: classes.dex */
public final class ManManLuDetailChaptersAdapter extends BaseQuickAdapter<ManManLuComic, BaseViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManManLuDetailChaptersAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, ManManLuComic manManLuComic) {
        ManManLuComic manManLuComic2 = manManLuComic;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(manManLuComic2, "comic");
        TextView textView = (TextView) baseViewHolder.getView(R.id.comic_chapter_title);
        StringBuilder P = outline.m3650P((char) 31532);
        P.append(manManLuComic2.getChapter());
        P.append((char) 35805);
        textView.setText(P.toString());
        textView.setBackground(textView.getContext().getDrawable(R.drawable.comic_chapter_title_bg));
        textView.setTextColor(textView.getContext().getColor(R.color.fg_style_bg));
    }
}
