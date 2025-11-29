package tencent.p325jm;

import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw6.R;
import tencent.p019a.AbstractC0809c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p703vs.C5964j;

/* renamed from: tencent.jm.f */
/* loaded from: classes.dex */
public final class TJJStyleAdapter extends BaseQuickAdapter<String, BaseViewHolder> implements AbstractC0809c {
    public TJJStyleAdapter(int i) {
        super(i, null);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, String str) {
        String str2 = str;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(str2, "item");
        TextView textView = (TextView) baseViewHolder.getView(R.id.content);
        textView.setText(str2);
        textView.setBackground(AbstractApplicationC3661k.f15444c.getResources().getDrawable(R.drawable.tjj_style_content_bg));
    }
}
