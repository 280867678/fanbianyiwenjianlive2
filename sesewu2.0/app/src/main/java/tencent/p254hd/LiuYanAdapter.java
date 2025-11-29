package tencent.p254hd;

import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.api.model.MsgContent;
import com.qq.ssw6.R;
import tencent.p077bq.TimeUtil;
import tencent.p182f3.BaseMultiItemQuickAdapter;
import tencent.p686vb.GlideUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.hd.n */
/* loaded from: classes.dex */
public final class LiuYanAdapter extends BaseMultiItemQuickAdapter<MsgContent, BaseViewHolder> {

    /* renamed from: r */
    public final Fragment f10241r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiuYanAdapter(Fragment mVar) {
        super(null, 1);
        C5964j.m2153e(mVar, "fragment");
        this.f10241r = mVar;
        m8749s(11, R.layout.msg_item_send);
        m8749s(12, R.layout.msg_item_receive);
        m8749s(10, R.layout.msg_item_img);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, Object obj) {
        MsgContent msgContent = (MsgContent) obj;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(msgContent, "item");
        switch (msgContent.getItemType()) {
            case 10:
                TimeUtil eVar = TimeUtil.f6192a;
                ((TextView) baseViewHolder.getView(R.id.msg_time)).setText(TimeUtil.m9643a(msgContent.getCreateAt()));
                GlideUtil.m2234a(this.f10241r, GlideUtil.f22554a, (ImageView) baseViewHolder.getView(R.id.msg_img), msgContent.getContent());
                return;
            case 11:
            case 12:
                TimeUtil eVar2 = TimeUtil.f6192a;
                ((TextView) baseViewHolder.getView(R.id.msg_time)).setText(TimeUtil.m9643a(msgContent.getCreateAt()));
                ((TextView) baseViewHolder.getView(R.id.msg)).setText(msgContent.getContent());
                return;
            default:
                return;
        }
    }
}
