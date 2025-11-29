package tencent.p160ed;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.qq.ssw.v2.api.model.GiftCard;
import com.qq.ssw6.R;
import java.util.Objects;
import tencent.p019a.AbstractC0809c;
import tencent.p182f3.BaseQuickAdapter;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ed.c */
/* loaded from: classes.dex */
public final class GiftCardAdapter extends BaseQuickAdapter<GiftCard, BaseViewHolder> implements AbstractC0809c {

    /* renamed from: q */
    public final Fragment f8461q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardAdapter(Fragment mVar, int i) {
        super(i, null);
        C5964j.m2153e(mVar, "fragment");
        this.f8461q = mVar;
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: c */
    public void mo51c(BaseViewHolder baseViewHolder, GiftCard giftCard) {
        final GiftCard giftCard2 = giftCard;
        C5964j.m2153e(baseViewHolder, "holder");
        C5964j.m2153e(giftCard2, "giftCard");
        baseViewHolder.setText(R.id.gift_card, giftCard2.getBuyCode());
        baseViewHolder.setText(R.id.gift_card_use_status, giftCard2.getStatus() == 0 ? "未使用" : "已使用");
        baseViewHolder.getView(R.id.btn_copy_gift_card).setOnClickListener(new View.OnClickListener() { // from class: tencent.ed.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftCardAdapter cVar = GiftCardAdapter.this;
                GiftCard giftCard3 = giftCard2;
                C5964j.m2153e(cVar, "this$0");
                C5964j.m2153e(giftCard3, "$giftCard");
                String buyCode = giftCard3.getBuyCode();
                Object systemService = cVar.f8461q.m950K0().getSystemService("clipboard");
                Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Label", buyCode));
                AnimatorSetCompat.m2317s0("链接复制成功");
            }
        });
    }
}
